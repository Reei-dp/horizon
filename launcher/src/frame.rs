//! The glass look's frame: the left rail with the mark above, the pages under it and Settings at
//! the foot. Dark appearance only for now (`docs/design-system.md`, "Glass").
use super::*;
use crate::glass_ui as ui;

/// The rail's width: its icons and labels together.
pub const RAIL_W: f32 = 216.;
/// The window widths the glass layout adapts at: the browser's mod cards lay out beside their
/// list at `SIDE_BY_SIDE` and wider.
pub(super) const SIDE_BY_SIDE: f32 = 1200.;
/// What drifting particles keep clear of in a window of `w` by `h`: the rail (chrome) and the
/// page beside it.
pub fn keep_clear(w: f32, h: f32) -> rain::Keep {
    rain::Keep([
        [0., 0., RAIL_W, h],
        [RAIL_W, 0., (w - RAIL_W).max(0.), h],
        [0., 0., 0., 0.],
        [0., 0., 0., 0.],
        [0., 0., 0., 0.],
    ])
}

impl Launcher {
    /// One rail entry: its icon and label, the current page's raised.
    fn rail_item(
        &self,
        page: Page,
        label: &'static str,
        icon: &'static str,
        cx: &mut Context<Self>,
    ) -> Stateful<Div> {
        let t = self.theme;
        let current = self.page == page;
        let ink = if current { 1.0 } else { 0.7 };
        div()
            .id(SharedString::from(format!("rail-{label}")))
            .flex()
            .items_center()
            .gap(px(10.))
            .h(px(40.))
            .px(px(12.))
            .rounded(px(10.))
            .when(current, |d| d.bg(ui::white(0.10)))
            .when(!current, |d| d.hover(|s| s.bg(ui::white(0.05))))
            .cursor_pointer()
            .child(crate::glass_ui::icon(
                icon,
                18.,
                if current { t.ink } else { t.muted },
            ))
            .child(
                ui::text(14., FontWeight::MEDIUM, ink)
                    .truncate()
                    .child(tr(label)),
            )
            .on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
                this.go(page);
                cx.notify();
            }))
    }

    /// The glass rail: the mark above, the pages under it, Settings at the foot.
    pub(super) fn glass_rail(&mut self, _window: &mut Window, cx: &mut Context<Self>) -> Div {
        // The client's own gear-and-cube mark; the grass block only if it is missing.
        let image = self.lolorust_mark(30.).or_else(|| self.grass_mark(30.));
        let mark = match image {
            Some(image) => {
                crate::instance_icons::centred(image, 30., self.scale).into_any_element()
            }
            None => div().size(px(30.)).flex_none().into_any_element(),
        };
        let mark = div()
            .flex()
            .items_center()
            .gap(px(10.))
            .px(px(12.))
            .h(px(48.))
            .flex_none()
            .child(mark)
            .child(ui::text(16., FontWeight::SEMIBOLD, 1.0).child(tr("LoliRust")));
        let mut nav = div().flex().flex_col().gap(px(4.)).flex_1().min_h_0();
        for (page, label, icon) in Page::in_nav() {
            nav = nav.child(self.rail_item(page, label, icon, cx));
        }
        div()
            .flex()
            .flex_col()
            .flex_none()
            .w(px(RAIL_W))
            .h_full()
            .px(px(10.))
            .pt(px(10.))
            .pb(px(10.))
            .gap(px(8.))
            .child(mark)
            .child(nav)
            .child(
                div()
                    .flex()
                    .flex_col()
                    .gap(px(4.))
                    .pt(px(10.))
                    .border_t_1()
                    .border_color(ui::white(0.08))
                    .child(self.rail_item(Page::Settings, "Settings", "sliders-horizontal", cx)),
            )
    }
}
