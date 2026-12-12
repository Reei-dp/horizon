//! The Profile page: the player and how the game starts (`backend::Profile`). Three cards —
//! Player, Game, Server — each a heading over its rows, saved to `settings.json` as they are
//! typed (there is no Play button: nothing else waits for one).
use super::*;
use crate::glass_ui as ui;
use crate::line_edit::{self, Key, LineEdit};
use horizon_launcher::browser::Kind as PackKind;

/// One row of a profile card: the name and its note on the left, the field on the right.
fn profile_row(title: &'static str, note: Option<&'static str>, control: AnyElement) -> Div {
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
                .children(note.map(|n| {
                    ui::text(13., FontWeight::NORMAL, 0.6)
                        .line_height(px(19.5))
                        .child(tr(n))
                })),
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

/// A profile card: its heading, then the rows under it separated by hairlines.
fn profile_card(heading: &'static str, rows: Vec<Div>) -> Div {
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

/// A field of the profile.
#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub(super) enum ProfileField {
    Nickname,
    ClientMemory,
    ServerHost,
    ServerPort,
    ServerMemory,
    WindowWidth,
    WindowHeight,
}

/// The Profile page's form: one line edit per field, kept in sync with `Settings::profile`.
#[derive(Default)]
pub(super) struct ProfileForm {
    texts: HashMap<ProfileField, LineEdit>,
    focus: HashMap<ProfileField, FocusHandle>,
    focused: Option<ProfileField>,
    /// Whether the fields were filled from `Settings::profile` already.
    loaded: bool,
}

impl ProfileForm {
    fn text(&mut self, f: ProfileField) -> &mut LineEdit {
        self.texts.entry(f).or_default()
    }

    fn value(&self, f: ProfileField) -> String {
        self.texts
            .get(&f)
            .map_or_else(String::new, |e| e.text().to_owned())
    }

    fn num(&self, f: ProfileField) -> Option<u32> {
        let s = self.value(f);
        let s = s.trim();
        (!s.is_empty()).then(|| s.parse().ok()).flatten()
    }

    /// Fill the fields from a saved profile.
    fn load(&mut self, p: &backend::Profile) {
        let set = |this: &mut Self, f, n: Option<u32>| {
            this.text(f)
                .set(n.map(|n| n.to_string()).unwrap_or_default())
        };
        self.text(ProfileField::Nickname).set(p.nickname.clone());
        set(self, ProfileField::ClientMemory, p.client_memory_mb);
        self.text(ProfileField::ServerHost)
            .set(p.server_host.clone().unwrap_or_default());
        self.text(ProfileField::ServerPort)
            .set(p.server_port.map(|n| n.to_string()).unwrap_or_default());
        set(self, ProfileField::ServerMemory, p.server_memory_mb);
        set(self, ProfileField::WindowWidth, p.window_width);
        set(self, ProfileField::WindowHeight, p.window_height);
    }

    /// Read the fields into a profile.
    fn save(&self) -> backend::Profile {
        let host = self.value(ProfileField::ServerHost);
        let host = host.trim();
        backend::Profile {
            nickname: self.value(ProfileField::Nickname).trim().to_owned(),
            client_memory_mb: self.num(ProfileField::ClientMemory).filter(|n| *n > 0),
            server_host: (!host.is_empty()).then(|| host.to_owned()),
            server_port: self
                .num(ProfileField::ServerPort)
                .and_then(|n| u16::try_from(n).ok()),
            server_memory_mb: self.num(ProfileField::ServerMemory).filter(|n| *n > 0),
            window_width: self.num(ProfileField::WindowWidth).filter(|n| *n > 0),
            window_height: self.num(ProfileField::WindowHeight).filter(|n| *n > 0),
        }
    }
}

impl Launcher {
    fn profile_focus(&mut self, f: ProfileField, cx: &mut Context<Self>) -> FocusHandle {
        self.profile_form
            .focus
            .entry(f)
            .or_insert_with(|| cx.focus_handle().tab_index(0).tab_stop(true))
            .clone()
    }

    /// Read the form into `Settings::profile` and save it.
    pub(super) fn apply_profile(&mut self) {
        self.settings.profile = self.profile_form.save();
        let _ = self.settings.save();
    }

    fn profile_field(
        &mut self,
        f: ProfileField,
        placeholder: &'static str,
        width: f32,
        cx: &mut Context<Self>,
    ) -> Stateful<Div> {
        let t = self.theme;
        let handle = self.profile_focus(f, cx);
        let focused = self.profile_form.focused == Some(f);
        let base = if t.glass {
            ui::field(focused, false)
        } else {
            div()
                .flex()
                .items_center()
                .h(px(theme::FIELD))
                .px(px(12.))
                .overflow_hidden()
                .rounded(px(theme::RADIUS))
                .border_1()
                .border_color(if focused { t.accent } else { t.rule })
                .bg(t.surface)
                .text_size(px(theme::UI.px))
        };
        base.id(SharedString::from(format!("profile-{f:?}")))
            .track_focus(&handle)
            .child(crate::pad_nav::field(&handle))
            .w(px(width))
            .cursor_text()
            .child(line_edit::content(
                self.profile_form.text(f),
                &t,
                focused,
                false,
                false,
                placeholder,
            ))
            .on_click(cx.listener(move |this, _: &ClickEvent, window, cx| {
                this.profile_form.focused = Some(f);
                if let Some(h) = this.profile_form.focus.get(&f) {
                    window.focus(h, cx);
                }
                cx.notify();
            }))
            .on_key_down(cx.listener(move |this, ev: &KeyDownEvent, _window, cx| {
                this.profile_form.focused = Some(f);
                match line_edit::handle(this.profile_form.text(f), ev, cx) {
                    Key::Pass => {}
                    // Saved as typed: the form has no button to press.
                    _ => this.apply_profile(),
                }
                cx.notify();
            }))
    }

    /// The Player, Game and Server cards: the profile form, which Settings owns.
    pub(super) fn profile_cards(&mut self, cx: &mut Context<Self>) -> Vec<Div> {
        if !self.profile_form.loaded {
            self.profile_form.load(&self.settings.profile);
            self.profile_form.loaded = true;
        }
        let nickname = self.profile_field(ProfileField::Nickname, "Player123", 320., cx);
        let memory = self.profile_field(ProfileField::ClientMemory, "4096", 132., cx);
        let window_width = self.profile_field(ProfileField::WindowWidth, "1280", 96., cx);
        let window_height = self.profile_field(ProfileField::WindowHeight, "720", 96., cx);
        let server_host =
            self.profile_field(ProfileField::ServerHost, "play.example.org", 252., cx);
        let server_port = self.profile_field(ProfileField::ServerPort, "25565", 96., cx);
        let server_memory = self.profile_field(ProfileField::ServerMemory, "2048", 132., cx);
        let player = profile_card(
            "Player",
            vec![profile_row(
                "Nickname",
                Some("Who plays; empty picks an account or the offline name."),
                nickname.into_any_element(),
            )],
        );
        let game = profile_card(
            "Game",
            vec![
                profile_row(
                    "Client memory",
                    Some("MiB the game may use."),
                    memory.into_any_element(),
                ),
                profile_row(
                    "Window size",
                    Some("The game window's size, in pixels."),
                    div()
                        .flex()
                        .items_center()
                        .gap(px(8.))
                        .child(window_width.into_any_element())
                        .child(ui::text(13., FontWeight::NORMAL, 0.5).child(tr("×")))
                        .child(window_height.into_any_element())
                        .into_any_element(),
                ),
            ],
        );
        let server = profile_card(
            "Server",
            vec![
                profile_row(
                    "Server",
                    Some("Address and port to join; empty plays a world."),
                    div()
                        .flex()
                        .items_center()
                        .gap(px(8.))
                        .child(server_host.into_any_element())
                        .child(server_port.into_any_element())
                        .into_any_element(),
                ),
                profile_row(
                    "Server memory",
                    Some("MiB a local server may use."),
                    server_memory.into_any_element(),
                ),
            ],
        );
        vec![player, game, server]
    }

    /// Home: the play page — who plays, where, what the game may use, and the one button.
    pub(crate) fn profile_page(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let p = self.settings.profile.clone();
        let name = {
            let n = p.nickname.trim();
            if n.is_empty() {
                tr("An offline name").to_string()
            } else {
                n.to_owned()
            }
        };
        let server = match (p.server_host.as_deref(), p.server_port) {
            (Some(host), Some(port)) => format!("{host}:{port}"),
            (Some(host), None) => host.to_owned(),
            (None, _) => tr("Singleplayer world").to_string(),
        };
        let memory = p
            .client_memory_mb
            .map(|mb| format!("{mb} MiB of memory"))
            .unwrap_or_else(|| tr("Default memory").to_string());
        let window = match (p.window_width, p.window_height) {
            (Some(w), Some(h)) => format!("{w} × {h} window"),
            _ => tr("Default window").to_string(),
        };
        let play = ui::button(
            SharedString::from("home-play"),
            SharedString::from(tr("Play")),
            Kind::Primary,
            &t,
        )
        .w(px(180.))
        .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
            this.apply_profile();
            cx.notify();
        }));
        let hero = div()
            .w_full()
            .max_w(px(680.))
            .rounded(px(14.))
            .bg(ui::white(0.04))
            .border_1()
            .border_color(ui::white(0.08))
            .p(px(20.))
            .flex()
            .flex_col()
            .gap(px(8.))
            .child(ui::card_heading(tr("Ready to play")))
            .child(ui::text(20., FontWeight::SEMIBOLD, 1.0).child(name))
            .child(ui::text(13., FontWeight::NORMAL, 0.6).child(server))
            .child(ui::text(13., FontWeight::NORMAL, 0.6).child(trf(
                "{memory} · {window}",
                &[("memory", &memory), ("window", &window)],
            )))
            .child(div().pt(px(8.)).child(play));
        div()
            .flex()
            .flex_col()
            .gap(px(16.))
            .pt(px(28.))
            .pb(px(40.))
            .child(page_header(
                "Home",
                "Who plays, and how the game starts.",
                &t,
            ))
            .child(hero)
    }

    /// The Logs page: the game's console (`glass_console`), live and from the last run.
    pub(crate) fn logs_page(&mut self, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let header = page_header(
            "Logs",
            "The game's output, as it runs and from the last run.",
            &t,
        );
        let console = self.glass_console(cx);
        div()
            .flex()
            .flex_col()
            .gap(px(24.))
            .pt(px(28.))
            .child(header)
            .child(console.unwrap_or_else(|| {
                div().child(
                    text(theme::CAPTION)
                        .text_color(t.muted)
                        .child(tr("No log yet.")),
                )
            }))
    }

    /// The Shaders page: the pack browser showing shader packs.
    pub(crate) fn shaders_page(&mut self, cx: &mut Context<Self>) -> Div {
        self.mods_set_kind(PackKind::Shader);
        self.mods_page(cx)
    }
}
