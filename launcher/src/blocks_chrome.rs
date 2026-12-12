//! The blocky look's top bar, sidebar and instance picker.
use super::*;

impl Launcher {
    /// The top bar: the pages with their icons, then Settings. No plate: the sky shows through,
    /// under a 1 px rule.
    pub(crate) fn topbar(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let n = t.night;
        let mut nav = div()
            .flex()
            .flex_1()
            .min_w_0()
            .flex_wrap()
            .items_center()
            .gap(px(4.));
        for (page, label, _) in Page::in_nav() {
            nav = nav.child(
                shell::tab(format!("nav-{label}"), tr(label), self.page == page, &t).on_click(
                    cx.listener(move |this, _: &ClickEvent, _, cx| {
                        this.go(page);
                        cx.notify();
                    }),
                ),
            );
        }
        // The last native build's log, when there is one (`native_log_page`).
        let build_log = self.native_log.available.then(|| {
            tab_action("topbar-native-log", "Build log", &t).on_click(cx.listener(
                |this, _: &ClickEvent, _, cx| {
                    this.native_log_open();
                    cx.notify();
                },
            ))
        });
        div()
            .flex()
            .flex_none()
            .items_center()
            .min_h(px(theme::TOPBAR))
            .py(px(8.))
            .flex_wrap()
            .min_w_0()
            .pl(px(theme::PAGE_GUTTER - 14.))
            .pr(px(12.))
            .border_b_1()
            .border_color(plate::alpha(n.stroke, n.rule_alpha))
            .child(nav)
            .child(
                div()
                    .ml_auto()
                    .flex()
                    .flex_none()
                    .items_center()
                    .gap(px(8.))
                    .children(build_log),
            )
    }

    /// Whether `event` is the press that just closed a menu from outside it (on the menu's
    /// own button): the button then leaves the menu closed instead of opening it again.
    pub(crate) fn closed_by_this_press(&mut self, event: &ClickEvent) -> bool {
        closed_by_press(self.menu_closed_at.take(), event)
    }
}
