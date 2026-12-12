//! Instances in the window (`horizon_launcher::instances`): the list the launcher selects and
//! plays, and their icons as images, kept between frames.
use super::*;
use gpui::RenderImage;
use horizon_launcher::instances::{self, Instance, Kind as InstanceKind};
use std::collections::HashMap;
use std::sync::Arc;

/// The instances and their icons as images, kept between frames.
#[derive(Default)]
pub(super) struct Instances {
    pub(super) list: Vec<Instance>,
    /// Textures, pictures and marks as images, by name and size in device pixels.
    pub(super) icons: HashMap<(String, u32), Option<Arc<RenderImage>>>,
}

impl Launcher {
    pub(super) fn reload_instances(&mut self) {
        self.instances.list = instances::list();
        // A picture may have come or gone with the change.
        self.instances
            .icons
            .retain(|(key, _), _| !key.starts_with("picture:"));
    }

    /// The instance Play starts.
    pub(super) fn selected_instance(&self) -> Option<&Instance> {
        let id = self
            .settings
            .instance
            .as_deref()
            .unwrap_or(instances::DEFAULT);
        let list = &self.instances.list;
        list.iter().find(|i| i.id == id).or(list.first())
    }

    /// The installed build this instance plays.
    pub(super) fn version_of(&self, instance: &Instance) -> Option<&String> {
        let tag = instance.installed_version(&self.installed, self.settings.selected.as_deref())?;
        self.installed.iter().find(|installed| **installed == tag)
    }

    /// Version `tag` as the launcher titles it: its publication date when it is a nightly, the
    /// tag itself otherwise.
    pub(super) fn version_name(&self, tag: &str) -> String {
        match horizon_launcher::nightly::published(tag) {
            Some((date, time)) => {
                let day = horizon_launcher::nightly::day(&date);
                match time {
                    Some(time) if !time.is_empty() => trf(
                        "{day}, {time} UTC",
                        &[("day", &day), ("time", time.as_str())],
                    ),
                    _ => day,
                }
            }
            None => tag.to_owned(),
        }
    }

    pub(super) fn select_instance(&mut self, instance: &Instance) {
        // A native build's warning names the mods of the instance it was opened for.
        self.pending_consent = None;
        self.settings.instance =
            (instance.kind != InstanceKind::Default).then(|| instance.id.clone());
        self.save_settings();
    }
}
