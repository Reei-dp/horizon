//! The Settings page: the launcher's own look, the data it keeps, and the language it speaks.
//! Three cards in the Profile page's language (`profile_page`), and every control is saved to
//! `settings.json` as it is pressed — the page has no Save button.
use super::*;
use crate::glass_ui as ui;
use horizon_launcher::effects::Effects;
use horizon_launcher::i18n::Language;
use horizon_theme::glass::{ink, radius};

/// A row's note: 13 px, white at 60 %, one line under the row's name.
fn note(text: impl IntoElement) -> Div {
    ui::text(13., FontWeight::NORMAL, 0.6)
        .line_height(px(19.5))
        .child(text)
}

/// One row of a Settings card: the name and its note on the left, the control on the right.
fn row(title: &'static str, note: Option<Div>, control: AnyElement) -> Div {
    div()
        .flex()
        .items_center()
        .gap_x(px(24.))
        .px(px(16.))
        .py(px(12.))
        .child(
            div()
                .flex()
                .flex_1()
                .min_w_0()
                .flex_col()
                .gap(px(2.))
                .child(
                    ui::text(14.5, FontWeight::SEMIBOLD, 1.0)
                        .line_height(px(20.))
                        .child(tr(title)),
                )
                .children(note),
        )
        .child(
            div()
                .flex()
                .flex_none()
                .items_center()
                .gap(px(8.))
                .child(control),
        )
}

/// A Settings card: its heading, then the rows under it separated by hairlines.
fn card(heading: &'static str, rows: Vec<Div>) -> Div {
    let mut card = div()
        .w_full()
        .max_w(px(680.))
        .rounded(px(14.))
        .bg(ui::white(0.04))
        .border_1()
        .border_color(ui::white(0.08))
        .overflow_hidden()
        .child(
            ui::card_heading(tr(heading))
                .px(px(16.))
                .pt(px(12.))
                .pb(px(4.)),
        );
    for (i, row) in rows.into_iter().enumerate() {
        card = card.child(if i == 0 {
            row
        } else {
            row.border_t_1().border_color(ui::white(0.07))
        });
    }
    card
}

/// One of the Look card's two numbers: how much white the plates take, and how much they blur.
#[derive(Clone, Copy, PartialEq, Eq)]
enum Look {
    Glass,
    Blur,
}

/// A row's number, the range it steps in, and what follows it on the row.
#[derive(Clone, Copy)]
struct Number {
    /// Which of the two it writes (`Look`).
    field: Look,
    /// Where the row stands now.
    value: i32,
    /// The lowest and the highest a press can step to.
    min: i32,
    max: i32,
    /// One press's step.
    step: i32,
    /// What follows the number: `%`, or ` px`.
    unit: &'static str,
}

/// The flourishes as the player picks them in Settings: every one on, or none. A hand-written
/// mix of the two reads as Rich; pressing Rich is what makes one of them.
#[derive(Clone, Copy, PartialEq, Eq)]
enum Flourish {
    Rich,
    Calm,
}

impl Launcher {
    /// Writes one of the Look card's numbers, and works the look out again: the plates' white
    /// and blur are read when the theme is (`theme::from_settings`).
    fn set_look(&mut self, field: Look, value: i32) {
        match field {
            Look::Glass => self.settings.glass = Some(value as f32),
            Look::Blur => self.settings.blur = Some(value as f32),
        }
        self.restyle = true;
        self.save_settings();
    }

    /// One of a number's `−` and `+` buttons, dimmed and unpressed at the ends of its range.
    fn step_button(
        &self,
        id: SharedString,
        name: &'static str,
        tip: &'static str,
        can: bool,
    ) -> Stateful<Div> {
        let t = self.theme;
        let button = ui::icon_button(id, name, 28., 14., radius::CONTROL, false, &t)
            .tooltip(ui::tip(tr(tip)));
        if can {
            button
        } else {
            button.opacity(theme::DISABLED).cursor_default()
        }
    }

    /// A row's number: `−`, the value, `+`. Each press steps by [`Number::step`] and stays
    /// inside its range; the value shows with [`Number::unit`] after it.
    fn stepper(&mut self, id: &'static str, number: Number, cx: &mut Context<Self>) -> Div {
        let Number {
            field,
            value,
            min,
            max,
            step,
            unit,
        } = number;
        let down = (value - step).clamp(min, max);
        let up = (value + step).clamp(min, max);
        let less = self.step_button(
            SharedString::from(format!("{id}-less")),
            "minus-sign",
            "Less",
            value > min,
        );
        let less = if value > min {
            less.on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
                this.set_look(field, down);
                cx.notify();
            }))
            .into_any_element()
        } else {
            less.into_any_element()
        };
        let more = self.step_button(
            SharedString::from(format!("{id}-more")),
            "plus-sign",
            "More",
            value < max,
        );
        let more = if value < max {
            more.on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
                this.set_look(field, up);
                cx.notify();
            }))
            .into_any_element()
        } else {
            more.into_any_element()
        };
        div()
            .flex()
            .flex_none()
            .items_center()
            .gap(px(4.))
            .child(less)
            .child(
                div()
                    .flex()
                    .items_center()
                    .justify_center()
                    .w(px(58.))
                    .child(ui::text(14., FontWeight::MEDIUM, 1.0).child(format!("{value}{unit}"))),
            )
            .child(more)
    }

    /// The Look card: the appearance, the flourishes, Performance mode, and the plates' white
    /// and blur.
    fn look_card(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let entity = cx.entity().downgrade();
        let looks = [
            (backend::Appearance::System, "System"),
            (backend::Appearance::Dark, "Dark"),
            (backend::Appearance::Light, "Light"),
        ];
        let appearance = segments(
            "settings-appearance",
            &looks,
            self.settings.appearance,
            &t,
            move |choice, _, cx| {
                let _ = entity.update(cx, |this, cx| {
                    this.settings.appearance = choice;
                    this.restyle = true;
                    this.save_settings();
                    cx.notify();
                });
            },
        );
        let entity = cx.entity().downgrade();
        let calm = self.settings.effects == Effects::CALM;
        let flourishes = [(Flourish::Rich, "Rich"), (Flourish::Calm, "Fewer effects")];
        let effects = segments(
            "settings-effects",
            &flourishes,
            if calm { Flourish::Calm } else { Flourish::Rich },
            &t,
            move |pick, _, cx| {
                let _ = entity.update(cx, |this, cx| {
                    this.settings.effects = match pick {
                        Flourish::Rich => Effects::ALL,
                        Flourish::Calm => Effects::CALM,
                    };
                    this.save_settings();
                    cx.notify();
                });
            },
        );
        let performance = switch("settings-performance", self.settings.performance(), &t).on_click(
            cx.listener(|this, _: &ClickEvent, _, cx| {
                this.settings.performance = Some(!this.settings.performance());
                // Performance mode's plates are solid and its sky plainer (`theme::from_settings`).
                this.restyle = true;
                this.save_settings();
                cx.notify();
            }),
        );
        // The saved number, or the mockup's: 6 % of white and 24 px of blur.
        let tint = self
            .settings
            .glass
            .unwrap_or(horizon_theme::glass::TINT * 100.)
            .round() as i32;
        let blur = self
            .settings
            .blur
            .unwrap_or(horizon_theme::glass::BLUR)
            .round() as i32;
        let glass_tint = self.stepper(
            "settings-glass",
            Number {
                field: Look::Glass,
                value: tint,
                min: 0,
                max: 16,
                step: 1,
                unit: "%",
            },
            cx,
        );
        let glass_blur = self.stepper(
            "settings-blur",
            Number {
                field: Look::Blur,
                value: blur,
                min: 0,
                max: 48,
                step: 2,
                unit: " px",
            },
            cx,
        );
        card(
            "Look",
            vec![
                row(
                    "Appearance",
                    Some(note(tr("Dark, Light, or following your desktop."))),
                    appearance.into_any_element(),
                ),
                row(
                    "Effects",
                    Some(note(tr("Glow, gradients, and the shine that passes over a button."))),
                    effects.into_any_element(),
                ),
                row(
                    "Performance mode",
                    Some(note(tr(
                        "The cheaper scene for older computers: a lower-resolution sky, solid plates and less motion.",
                    ))),
                    performance.into_any_element(),
                ),
                row(
                    "Glass tint",
                    Some(note(tr("How much white the plates take, in percent."))),
                    glass_tint.into_any_element(),
                ),
                row(
                    "Blur",
                    Some(note(tr("How much the plates blur what is behind them, in pixels."))),
                    glass_blur.into_any_element(),
                ),
            ],
        )
    }

    /// The Data card: the "I'm playing" ping, and the switches of what the launcher keeps. All
    /// off until a switch is turned on, and nothing asks for it at launch.
    fn data_card(&mut self, cx: &mut Context<Self>) -> Div {
        let ping = self.ping_switch("settings-ping", cx);
        let mut rows = vec![row(
            telemetry::PING_NAME,
            Some(note(tr(telemetry::PING_SUMMARY))),
            ping.into_any_element(),
        )];
        for (kind, name, summary, what) in telemetry::SWITCHES {
            rows.push(row(
                name,
                Some(
                    self.sent_detail(name, summary, what, cx)
                        .text_size(px(theme::CAPTION.px))
                        .text_color(self.theme.muted),
                ),
                self.data_switch(kind, cx).into_any_element(),
            ));
        }
        card("Data", rows)
    }

    /// Shows the launcher in the language just picked, and keeps it.
    fn pick_language(&mut self) {
        i18n::set(self.settings.language());
        self.save_settings();
        self.language_menu = false;
    }

    /// Every language the launcher has, beside System: the list the Language row opens.
    fn language_list(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let picked = self.settings.language;
        let mut list = div()
            .id("settings-language-list")
            .flex()
            .flex_col()
            .gap(px(2.))
            .px(px(16.))
            .pb(px(12.))
            .max_h(px(320.))
            .overflow_y_scroll()
            .child(
                ui::pick_row(
                    "settings-language-system",
                    tr("System"),
                    picked.is_none(),
                    &t,
                )
                .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                    this.settings.language = None;
                    this.pick_language();
                    cx.notify();
                })),
            );
        for language in Language::ALL {
            let pick = ui::pick_row(
                SharedString::from(format!("settings-language-{}", language.code())),
                language.name(),
                picked == Some(language),
                &t,
            )
            .on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
                this.settings.language = Some(language);
                this.pick_language();
                cx.notify();
            }));
            list = list.child(pick);
        }
        // The list scrolls on its own id, so it is a `Stateful<Div>`; the card's rows are Divs.
        div().child(list)
    }

    /// The Language card: the language the launcher's own words are shown in, and the list that
    /// picks it.
    fn language_card(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let now = self.settings.language.map_or_else(
            || tr("System").to_string(),
            |language| language.name().to_string(),
        );
        let open = self.language_menu;
        let language = ui::quiet(SharedString::from("settings-language"), now, 36., &t)
            .child(ui::icon("arrow-down-01", 15., ui::white(ink::MUTED)).relative())
            .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                this.language_menu = !this.language_menu;
                cx.notify();
            }));
        let mut rows = vec![row(
            "Language",
            Some(note(tr(
                "The launcher's own words. System follows your desktop.",
            ))),
            language.into_any_element(),
        )];
        if open {
            rows.push(self.language_list(cx));
        }
        card("Language", rows)
    }

    /// The Settings page: the launcher's look, its data and its language.
    pub(crate) fn settings_page(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        div()
            .flex()
            .flex_col()
            .gap(px(16.))
            .pt(px(28.))
            .pb(px(40.))
            .child(page_header(
                "Settings",
                "Who plays, the launcher's look, the data it keeps and its language.",
                &t,
            ))
            .children(self.profile_cards(cx))
            .child(self.look_card(cx))
            .child(self.data_card(cx))
            .child(self.language_card(cx))
    }
}
