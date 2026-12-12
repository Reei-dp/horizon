//! The launcher's marks: the client's own gear-and-cube icon and vanilla's grass block. Each is
//! decoded once per size and kept in `Instances::icons`.
use super::*;
use gpui::RenderImage;
use horizon_launcher::browser::images;
use std::sync::Arc;

/// Vanilla's mark: our own grass block (`tools/launcher_grass_block.py`), not Mojang's art.
pub(super) const GRASS: &[u8] = include_bytes!("../assets/logos/grass-block.png");
/// The client's own mark: the gear-and-cube icon the desktop entry ships.
const LOLIRUST: &[u8] = include_bytes!("../assets/logos/lolorust.jpg");

impl Launcher {
    /// Vanilla's grass block, `size` points square.
    pub(super) fn grass_mark(&mut self, size: f32) -> Option<Arc<RenderImage>> {
        self.icon_image("mark:grass".into(), size, false, || Some(GRASS.to_vec()))
    }

    /// The client's mark, `size` points square.
    pub(super) fn lolorust_mark(&mut self, size: f32) -> Option<Arc<RenderImage>> {
        self.icon_image("mark:lolorust".into(), size, false, || {
            Some(LOLIRUST.to_vec())
        })
    }

    /// The image under `key` at `size` points, made from `bytes` the first time. A missing one is
    /// remembered only when `remember_missing` (a file that may never exist); else it is asked
    /// again next frame (a logo still downloading).
    pub(super) fn icon_image(
        &mut self,
        key: String,
        size: f32,
        remember_missing: bool,
        bytes: impl FnOnce() -> Option<Vec<u8>>,
    ) -> Option<Arc<RenderImage>> {
        let key = (key, (size * self.scale) as u32);
        if let Some(image) = self.instances.icons.get(&key) {
            return image.clone();
        }
        let image = bytes().and_then(|b| fitted(b, size, self.scale));
        if image.is_some() || remember_missing {
            self.instances.icons.insert(key, image.clone());
        }
        image
    }
}

/// An image file's bytes drawn at most `size` points square: scaled down smoothly when larger,
/// up by whole device pixels when smaller, so pixel-art logos stay sharp.
fn fitted(bytes: Vec<u8>, size: f32, scale: f32) -> Option<Arc<RenderImage>> {
    let side = (size * scale).round().max(1.) as u32;
    let png = images::fit_png(bytes, side, 4096, 64 << 20)?;
    let image = image::load_from_memory(&png).ok()?.to_rgba8();
    let (w, h) = (image.width() as usize, image.height() as usize);
    let texels: Vec<[u8; 4]> = image.pixels().map(|p| p.0).collect();
    let whole = (side as usize / w.max(h)).max(1) as f32;
    Some(art::bake(&texels, w, h, whole / scale, scale))
}

/// The app icon's corners: 22 % of the side (`docs/design-system.md`, "The mark": Windows and
/// Linux use the full square with 22 % corners).
const CORNER: f32 = 0.22;

/// An image made by [`fitted`], centred in a `size` points square and cut to the app icon's
/// rounded corners, so a mark's square art reads as an icon beside the rail's rounded rows.
pub(super) fn centred(image: Arc<RenderImage>, size: f32, scale: f32) -> Div {
    let dim = image.size(0);
    div()
        .flex()
        .flex_none()
        .items_center()
        .justify_center()
        .size(px(size))
        .child(
            gpui::img(image)
                .w(px(dim.width.0 as f32 / scale))
                .h(px(dim.height.0 as f32 / scale))
                .rounded(px(size * CORNER)),
        )
}
