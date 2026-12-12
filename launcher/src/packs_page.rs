//! The selected instance's resource and shader packs (`horizon_launcher::packs`): the list is
//! read off the UI thread when it goes stale.
use super::*;

#[derive(Default)]
pub(super) struct Packs {
    /// The list's read on a thread: decoding and shrinking each `pack.png` is too slow to do
    /// while drawing.
    reads: modpacks_page::PackReads,
}

impl Packs {
    pub(super) fn stale(&mut self) {
        self.reads.changed();
    }
}
