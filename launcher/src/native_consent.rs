//! One deferred native-code action. Declining never invokes its installer or builder.
use super::*;
use horizon_launcher::{
    backend::Settings,
    browser::{installed::Entry, java},
};
use std::path::{Path, PathBuf};

pub(super) enum PendingConsent {
    /// Consent to build the named mods in `home`: the instance the build was asked for,
    /// carried with the request so allowing or cancelling can never land on the instance
    /// selected by the time the prompt is answered.
    Build(Vec<String>, PathBuf),
    Toggle(Box<Entry>),
    Install(crate::mods_page::InstallRequest),
}

impl PendingConsent {
    pub(super) fn name(&self) -> String {
        match self {
            Self::Build(ids, _) => ids.join(", "),
            Self::Toggle(entry) => entry.title.clone(),
            Self::Install(request) => request.item().1.to_owned(),
        }
    }
}

/// Consume exactly one request. Permission is persisted before returning an action to execute.
/// Cancel and Escape both use `allow = false`, and cannot return an executable action.
pub(super) fn resolve(
    pending: &mut Option<PendingConsent>,
    allow: bool,
    supported: bool,
    settings: &mut Settings,
    home: &Path,
) -> Result<Option<PendingConsent>, String> {
    if pending.is_none() {
        return Ok(None);
    }
    if allow {
        if !supported {
            return Err(crate::i18n::tr("Unavailable on this platform").into());
        }
        // Consent binds to the named mods as they now stand, where their files can be read
        // here: a build's mods, a turned-on mod. An install being consented to is recorded
        // when its build is asked about, once it is on disk.
        let consented = pending
            .as_ref()
            .map_or_else(Vec::new, |action| match action {
                PendingConsent::Build(ids, build_home) => {
                    horizon_launcher::native_status::enabled_consents(build_home)
                        .into_iter()
                        .filter(|(id, digest)| ids.contains(id) && digest.is_some())
                        .map(|(id, digest)| (id, digest.expect("filtered above")))
                        .collect()
                }
                PendingConsent::Toggle(entry) => horizon_launcher::browser::horizon::mod_id(entry)
                    .and_then(|id| {
                        horizon_launcher::native_status::digest_of_archive(&home.join(&entry.file))
                            .map(|digest| (id.to_owned(), digest))
                    })
                    .into_iter()
                    .collect(),
                PendingConsent::Install(..) => Vec::new(),
            });
        if consented.is_empty() {
            settings.allow_native_mods()?;
        } else {
            settings.record_native_mod_consents(&consented)?;
        }
        return Ok(pending.take());
    }
    if let Some(action) = pending.take() {
        match action {
            PendingConsent::Build(ids, build_home) => {
                // One rewrite, in the build's own instance: a failure can never leave some
                // declined mods on, and none in another instance is turned off.
                let ids: Vec<&str> = ids.iter().map(String::as_str).collect();
                java::set_all_enabled(&build_home, &ids, false)?;
            }
            PendingConsent::Toggle(entry) => {
                if let Some(id) = horizon_launcher::browser::horizon::mod_id(&entry) {
                    java::set_enabled(home, id, false)?;
                }
            }
            PendingConsent::Install(..) => {}
        }
    }
    Ok(None)
}

use super::Launcher;

impl Launcher {
    /// Cancel and Escape share the transition; neither can execute a pending action.
    pub(crate) fn cancel_native_consent(&mut self) {
        self.play_after_build = None;
        self.native_consent_build = None;
        if let Err(error) = resolve(
            &mut self.pending_consent,
            false,
            true,
            &mut self.settings,
            &self.mods.home(),
        ) {
            self.mods.message = Some(Err(error));
        }
        self.consent_error = None;
    }

    pub(crate) fn native_consent(&self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        // The mods asked about, when known (a build with none enabled names none).
        let name = self
            .pending_consent
            .as_ref()
            .map(PendingConsent::name)
            .filter(|name| !name.is_empty());
        let build = matches!(self.pending_consent, Some(PendingConsent::Build(..)));
        let bytes = horizon_launcher::rust_toolchain::host().map(|host| host.download_bytes());
        let size = bytes
            .map(storage::format_bytes)
            .unwrap_or_else(|| tr("Unavailable on this platform").into());
        div()
            .absolute()
            .inset_0()
            .occlude()
            .flex()
            .items_center()
            .justify_center()
            .bg(crate::glass_ui::scrim())
            .child(
                plate(&t)
                    .w(px(520.))
                    .p(px(28.))
                    .bg(t.surface)
                    .rounded(px(16.))
                    .border_1()
                    .border_color(t.rule)
                    .shadow_lg()
                    .flex()
                    .flex_col()
                    .gap(px(18.))
                    .child(
                        div()
                            .size(px(48.))
                            .rounded(px(12.))
                            .bg(t.warn.opacity(0.12))
                            .flex()
                            .items_center()
                            .justify_center()
                            .child(crate::glass_ui::icon(
                                "information-circle",
                                26.,
                                t.warn,
                            )),
                    )
                    .child(
                        div()
                            .text_size(px(24.))
                            .font_weight(FontWeight::BOLD)
                            .child(tr("Allow native mods?")),
                    )
                    .children(name.map(|name| div().font_weight(FontWeight::BOLD).child(name)))
                    .child(tr("These mods are programs that run inside your game. Like any program you install, they can read and change your files. Allow them only if you trust who made them."))
                    .children(horizon_launcher::rust_toolchain::installed().is_none().then(|| trf("LoliRust will first download a compiler ({size}) to build them.", &[("size", &size)])))
                    .children(bytes.is_some().then(|| {
                        div()
                            .flex()
                            .flex_wrap()
                            .items_baseline()
                            .gap(px(6.))
                            .child(tr("Build data"))
                            .child(
                                div()
                                    .min_w_0()
                                    .font_family(theme::MONO)
                                    .child(backend::build_dir().display().to_string()),
                            )
                    }))
                    .child(tr("You can take this permission back in the launcher's storage settings."))
                    .children(self.consent_error.clone().map(|error| div().text_color(t.danger).child(error)))
                    .children(bytes.is_none().then(|| div().text_color(t.danger).child(tr("Native mods can't be built on this computer, so they can't be allowed here."))))
                    .child(
                        div()
                            .flex()
                            .justify_end()
                            .gap(px(12.))
                            .child(
                                button("native-cancel", "Cancel", Kind::Secondary, &t)
                                    .w(px(120.))
                                    .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                                        this.cancel_native_consent();
                                        cx.notify();
                                    })),
                            )
                            .child({
                                let allow = button(
                                    "native-allow",
                                    if build { tr("Allow and build") } else { tr("Allow") },
                                    Kind::Primary,
                                    &t,
                                )
                                .w(px(160.));
                                if bytes.is_none() {
                                    disabled(allow)
                                } else {
                                    allow.on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
                                        match resolve(
                                            &mut this.pending_consent,
                                            true,
                                            true,
                                            &mut this.settings,
                                            &this.mods.home(),
                                        ) {
                                            Err(error) => this.consent_error = Some(error),
                                            Ok(Some(action)) => {
                                                this.consent_error = None;
                                                match action {
                                                    PendingConsent::Build(..) => {
                                                        let (base, back_up) = this
                                                            .native_consent_build
                                                            .take()
                                                            .unwrap_or_default();
                                                        this.build_native_on(base, back_up)
                                                    }
                                                    PendingConsent::Toggle(entry) => {
                                                        this.mods_switch(&entry)
                                                    }
                                                    PendingConsent::Install(request) => {
                                                        this.mods_install(request)
                                                    }
                                                }
                                            }
                                            Ok(None) => {}
                                        }
                                        cx.notify();
                                    }))
                                }
                            }),
                    ),
            )
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    /// A registry entry whose file names `id`, so [`PendingConsent::Toggle`] means that mod.
    fn entry(id: &str) -> Entry {
        use horizon_launcher::browser::{Kind, SourceId};
        Entry {
            source: SourceId::Horizon,
            project: id.into(),
            slug: id.into(),
            title: id.into(),
            kind: Kind::Mod,
            version: "1.0.0".into(),
            number: "1".into(),
            file: format!("{}/{}.hmod", horizon_launcher::native_mods::INSTALLED, id),
            checksum: String::new(),
            page: String::new(),
            dependency: false,
            verdict: None,
            skipped: Vec::new(),
            namespaces: Vec::new(),
        }
    }

    #[test]
    fn cancel_escape_and_allow_consume_only_the_pending_toggle() {
        // Settings is process-global: exercise this transition in its own isolated process.
        if std::env::var_os("HORIZON_CONSENT_TEST_CHILD").is_none() {
            let home = tempfile::tempdir().unwrap();
            let status = std::process::Command::new(std::env::current_exe().unwrap())
                .args(["--include-ignored", "--exact", "native_consent::tests::cancel_escape_and_allow_consume_only_the_pending_toggle"])
                .env("HORIZON_CONSENT_TEST_CHILD", "1")
                .env("HORIZON_LAUNCHER_HOME", home.path())
                .env("HORIZON_HOME", home.path())
                .status().unwrap();
            assert!(status.success());
            return;
        }
        let home = tempfile::tempdir().unwrap();
        let mut settings = Settings::default();
        // Decline returns no dispatchable action: no installer or builder can run.
        // The build layer separately tests its HTTP backstop with a mock proxy.
        for _ in ["Cancel", "Escape"] {
            let mut pending = Some(PendingConsent::Toggle(Box::new(entry("sample"))));
            assert!(
                resolve(&mut pending, false, true, &mut settings, home.path())
                    .unwrap()
                    .is_none()
            );
            assert!(pending.is_none());
            assert!(!java::is_enabled(home.path(), "sample"));
            assert!(settings.native_mods_allowed_at.is_none());
        }
        java::set_enabled(home.path(), "sample", true).unwrap();
        java::set_enabled(home.path(), "second", true).unwrap();
        java::set_enabled(home.path(), "unrelated", true).unwrap();
        let mut pending = Some(PendingConsent::Build(
            vec!["sample".into(), "second".into()],
            home.path().to_path_buf(),
        ));
        resolve(&mut pending, false, true, &mut settings, home.path()).unwrap();
        assert!(
            !java::is_enabled(home.path(), "sample") && !java::is_enabled(home.path(), "second"),
            "NoConsent cancellation turns every one of the build's mods off"
        );
        assert!(java::is_enabled(home.path(), "unrelated"));
        let mut unsupported = Some(PendingConsent::Toggle(Box::new(entry("sample"))));
        assert!(resolve(&mut unsupported, true, false, &mut settings, home.path()).is_err());
        assert!(unsupported.is_some());
        assert!(Settings::load().native_mods_allowed_at.is_none());
        if horizon_launcher::rust_toolchain::host().is_some() {
            let mut pending = Some(PendingConsent::Toggle(Box::new(entry("sample"))));
            let action = resolve(&mut pending, true, true, &mut settings, home.path())
                .unwrap()
                .unwrap();
            assert!(Settings::load().native_mods_allowed_at.is_some());
            match action {
                PendingConsent::Toggle(entry) => {
                    let id = horizon_launcher::browser::horizon::mod_id(&entry).unwrap();
                    java::set_enabled(home.path(), id, true).unwrap();
                }
                _ => panic!("wrong pending action"),
            }
            assert!(java::is_enabled(home.path(), "sample"));
            assert!(
                resolve(&mut pending, true, true, &mut settings, home.path())
                    .unwrap()
                    .is_none(),
                "the action cannot execute twice"
            );
        }
    }
}
