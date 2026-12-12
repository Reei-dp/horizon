//! Profile-head I/O stays on workers; every account surface shares the same pixel-sharp cache.
use super::*;
use gpui::RenderImage;
use std::{
    cell::RefCell,
    path::PathBuf,
    sync::Arc,
    time::{Duration, Instant},
};

/// How long a head that fell back to the default skin waits before the real one is fetched again.
const RETRY: Duration = Duration::from_secs(60);

#[derive(Default)]
pub(super) struct Heads(HashMap<String, Head>);

struct Head {
    url: Option<String>,
    pending: bool,
    face: Option<Vec<[u8; 4]>>,
    /// Set while `face` is a fallback because the skin download failed.
    retry_at: Option<Instant>,
    images: RefCell<HashMap<(u32, u32), Arc<RenderImage>>>,
}

impl Heads {
    /// Asks for the heads of `accounts`; forgets the others.
    pub fn request(&mut self, accounts: &[account::Account], resources: PathBuf, tx: &Sender<Msg>) {
        self.0
            .retain(|uuid, _| accounts.iter().any(|a| &a.uuid == uuid));
        for account in accounts {
            let url = account.skin.as_ref().map(|s| s.0.clone());
            if self.0.get(&account.uuid).is_some_and(|h| {
                h.url == url
                    && (h.pending
                        || h.face.is_some() && h.retry_at.is_none_or(|t| Instant::now() < t))
            }) {
                continue;
            }
            let previous = self.0.remove(&account.uuid).and_then(|h| h.face);
            self.0.insert(
                account.uuid.clone(),
                Head {
                    url: url.clone(),
                    pending: true,
                    face: previous,
                    retry_at: None,
                    images: RefCell::default(),
                },
            );
            let (account, resources, tx) = (account.clone(), resources.clone(), tx.clone());
            std::thread::spawn(move || {
                let (face, failed) = horizon_launcher::heads::profile_face(
                    &account,
                    &backend::data_dir().join("profile-heads"),
                    &resources,
                );
                let _ = tx.send(Msg::AccountHead(account.uuid, url, face, failed));
            });
        }
    }

    pub fn loaded(
        &mut self,
        uuid: &str,
        url: &Option<String>,
        face: Option<Vec<[u8; 4]>>,
        failed: bool,
    ) {
        if let Some(head) = self.0.get_mut(uuid).filter(|h| &h.url == url) {
            head.pending = false;
            head.retry_at = failed.then(|| Instant::now() + RETRY);
            if face.is_some() {
                head.face = face;
            }
            head.images.get_mut().clear();
        }
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn stale_skin_results_are_ignored() {
        let mut heads = Heads::default();
        let current = Some("current-skin".to_string());
        heads.0.insert(
            "player".into(),
            Head {
                url: current.clone(),
                pending: true,
                face: None,
                retry_at: None,
                images: RefCell::default(),
            },
        );
        heads.loaded(
            "player",
            &Some("old-skin".into()),
            Some(vec![[255, 0, 0, 255]; 64]),
            false,
        );
        assert!(heads.0["player"].face.is_none());
        heads.loaded("player", &current, Some(vec![[0, 0, 255, 255]; 64]), true);
        assert!(
            heads.0["player"].retry_at.is_some(),
            "a fallback face is fetched again later"
        );
        heads.loaded("player", &current, Some(vec![[0, 255, 0, 255]; 64]), false);
        assert!(heads.0["player"].retry_at.is_none());
    }
}
