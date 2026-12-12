//! The Mods tab's build card and the per-mod route chips (docs/modding/src/how-to/native-mods.md).
//! The card picks the build mode, shows where a build is (a percentage, one pill per stage) and
//! cancels it. A chip on each native mod says how it reaches the game; its menu gives the reason
//! and the actions.
use super::*;
use crate::glass_ui as ui;
use native_mods::{Profile, Stage};
use native_status::State;
use std::rc::Rc;

/// Build status for one fingerprint. The status and unbuilt ids arrive together.
#[derive(Default)]
pub(super) struct NativeStateMemo {
    // Each cache miss allocates its own key, even when revisiting a fingerprint.
    key: Rc<str>,
    pub(super) state: Option<State>,
    pub(super) unbuilt: Vec<String>,
}

impl NativeStateMemo {
    fn finish(&mut self, key: &Rc<str>, state: State, unbuilt: Vec<String>) -> bool {
        if !Rc::ptr_eq(&self.key, key) {
            return false;
        }
        self.state = Some(state);
        self.unbuilt = unbuilt;
        true
    }
}

/// The update check for one instance and newer game, while it runs (`None`) and once it ended.
pub(super) struct UpdateMemo {
    key: String,
    result: Option<Result<native_mods::UpdateCheck, String>>,
}

/// The colours a card or chip draws with, in either look.
#[derive(Clone, Copy)]
struct Pal {
    ink: Hsla,
    muted: Hsla,
    faint: Hsla,
    accent: Hsla,
    success: Hsla,
    warn: Hsla,
    danger: Hsla,
}

impl Pal {
    fn of(t: &Theme) -> Self {
        if t.glass {
            Self {
                ink: ui::white(1.),
                muted: ui::white(0.6),
                faint: ui::white(0.07),
                accent: t.accent,
                success: ui::live(),
                warn: ui::warn(),
                danger: ui::danger(),
            }
        } else {
            Self {
                ink: t.ink,
                muted: t.muted,
                faint: t.well,
                accent: t.accent,
                success: t.success,
                warn: t.warn,
                danger: t.danger,
            }
        }
    }
}

/// The share of a whole build each stage covers, for the one percentage the card and the Play
/// button both show.
pub(super) fn percent(progress: Option<native_mods::Progress>) -> u32 {
    let Some(p) = progress else { return 0 };
    let (from, span) = match p.stage {
        Stage::Prepare => (0., 0.15),
        Stage::Compile => (0.15, 0.8),
        Stage::Install => (0.95, 0.05),
    };
    ((from + span * p.fraction.unwrap_or(0.).clamp(0., 1.)) * 100.).round() as u32
}

impl Launcher {
    /// The worlds stop of the instance on screen, if one is pending: its choice row is the only
    /// way on, so the panel's Build and the menu's Build now wait for it.
    fn worlds_stop(&self, mine: bool) -> Option<&native_mods::AtStake> {
        self.native_worlds.as_ref().filter(|_| mine)
    }

    /// Whether the worlds stop on screen is about mod `mod_id`: its switch and its menu's Turn
    /// off wait for the choice, which backs up the worlds that hold its content.
    pub(super) fn stop_names(&self, mod_id: &str) -> bool {
        let here = self
            .selected_instance()
            .map(|instance| instance.id.as_str());
        self.native_for.as_deref() == here
            && self
                .worlds_stop(true)
                .is_some_and(|stake| stake.mods.iter().any(|id| id == mod_id))
    }

    /// A build stopped for worlds at stake: the choice is shown, and the mods that failed to
    /// compile stay marked past it.
    pub(super) fn keep_stop(&mut self, stake: &native_mods::AtStake) {
        self.native_worlds = Some(stake.clone());
        self.mods.unbuilt = self
            .native_for
            .clone()
            .map(|instance| (instance, stake.unbuilt.clone()));
    }

    /// The mods the selected instance's native build left out, as the build recorded them.
    pub(super) fn native_left_out(&self) -> Vec<native_mods::LeftOut> {
        self.selected_instance()
            .and_then(|instance| self.version_of(instance))
            .and_then(|version| self.native_build_of(version))
            .map(|build| build.left_out)
            .unwrap_or_default()
    }

    /// The selected instance's build card: the build mode, and the build under way or its end.
    pub(super) fn native_build(&self, cx: &mut Context<Self>) -> Option<Div> {
        let t = self.theme;
        let pal = Pal::of(&t);
        let instance = self.selected_instance()?;
        let state = self.native_state_of(instance, cx)?;
        let mine = self.native_for.as_deref() == Some(instance.id.as_str());
        let building = self.native_step.as_ref().filter(|_| mine);
        let error = self.native_error.as_ref().filter(|_| mine);
        let update = (building.is_none() && error.is_none() && state != State::NoMods)
            .then(|| self.update_card(instance, pal, cx))
            .flatten();
        let mut card = div().flex().flex_col().gap(px(12.)).child(self.mode_head(
            state,
            error,
            mine,
            update.is_some(),
            pal,
            cx,
        ));
        card = match building {
            Some(step) => card.child(self.panel().child(self.building_card(step, pal, cx))),
            None => card.child(self.mode_status(error, mine, pal, cx)),
        };
        Some(card.children(update))
    }

    /// Before an update of an instance with native mods (design-fit §10.1): when a newer release
    /// or Nightly is installed, every mod is checked against it first, and the card says how
    /// many fit and which will be switched off. Update builds on it; staying changes nothing.
    /// When worlds were saved with a mod it switches off, staying is the default and the other
    /// choice backs those worlds up first.
    fn update_card(
        &self,
        instance: &instances::Instance,
        pal: Pal,
        cx: &mut Context<Self>,
    ) -> Option<Div> {
        if self.native_step.is_some() || self.settings.native_mods_allowed_at.is_none() {
            return None;
        }
        let plays = self.version_of(instance)?.clone();
        let to = native_mods::update_for(&plays, &self.installed)?;
        let home = self.mods.home();
        let key = format!(
            "{}{to}",
            native_status::fingerprint(&home, Some(to.as_str()))
        );
        if self.mods.update_stayed.borrow().as_deref() == Some(key.as_str()) {
            return None;
        }
        let mut memo = self.mods.native_update.borrow_mut();
        if let Some(previous) = memo.as_ref().filter(|previous| previous.key == key) {
            // While it runs, nothing; a check that failed leaves it to the build to say why.
            let check = previous.result.as_ref()?.as_ref().ok()?.clone();
            drop(memo);
            return Some(self.update_panel(check, &plays, key, pal, cx));
        }
        *memo = Some(UpdateMemo {
            key: key.clone(),
            result: None,
        });
        drop(memo);
        let work = cx
            .background_executor()
            .spawn(async move { native_mods::update_check(&home, &to).map_err(String::from) });
        cx.spawn(async move |this, cx| {
            let result = work.await;
            let _ = this.update(cx, |this, cx| {
                *this.mods.native_update.borrow_mut() = Some(UpdateMemo {
                    key,
                    result: Some(result),
                });
                cx.notify();
            });
        })
        .detach();
        None
    }

    /// The update's summary and its two choices.
    fn update_panel(
        &self,
        check: native_mods::UpdateCheck,
        plays: &str,
        key: String,
        pal: Pal,
        cx: &mut Context<Self>,
    ) -> Div {
        let t = self.theme;
        let current = native_mods::about(plays).map_or_else(|| plays.to_owned(), |a| a.base);
        // Two updates of one day share a name: the button then says it keeps what is played.
        let same_name = horizon_launcher::nightly::update_name(&current).is_some()
            && horizon_launcher::nightly::update_name(&current)
                == horizon_launcher::nightly::update_name(&check.to);
        let stay = button(
            "native-update-stay",
            match same_name {
                true => tr("Keep the version you have").to_string(),
                false => native_mods::fit::stay(&current),
            },
            if check.worlds.is_empty() {
                Kind::Secondary
            } else {
                Kind::Primary
            },
            &t,
        )
        .on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
            *this.mods.update_stayed.borrow_mut() = Some(key.clone());
            cx.notify();
        }));
        let to = check.to.clone();
        let back_up = !check.worlds.is_empty();
        let take = button(
            "native-update-take",
            if back_up {
                native_mods::fit::back_up_and_update(check.worlds.len())
            } else {
                native_mods::fit::update()
            },
            if back_up {
                Kind::Secondary
            } else {
                Kind::Primary
            },
            &t,
        )
        .on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
            this.build_native_on(Some(to.clone()), back_up);
            cx.notify();
        }));
        let mut body = div()
            .flex()
            .flex_col()
            .gap(px(8.))
            .child(text_in(13., pal.ink).child(check.summary.clone()));
        if back_up {
            body = body.child(
                text_in(13., pal.warn).child(native_mods::fit::update_worlds(&check.worlds)),
            );
        }
        // The default choice first.
        let choices = div().flex().flex_wrap().gap(px(8.));
        let choices = if back_up {
            choices.child(stay).child(take)
        } else {
            choices.child(take).child(stay)
        };
        self.panel().child(body.child(choices))
    }

    /// Where the instance's native mods stand, read again only when what it depends on changes.
    pub(super) fn native_state_of(
        &self,
        instance: &instances::Instance,
        cx: &mut Context<Self>,
    ) -> Option<State> {
        let version = self.version_of(instance).cloned();
        let home = self.mods.home();
        let profile = Profile::Optimized;
        let key = format!(
            "{}{profile:?}",
            native_status::fingerprint(&home, version.as_deref())
        );
        let mut memo = self.mods.native_state.borrow_mut();
        if let Some(previous) = memo.as_ref().filter(|m| m.key.as_ref() == key) {
            return previous.state;
        }
        let key = Rc::<str>::from(key);
        *memo = Some(NativeStateMemo {
            key: key.clone(),
            ..NativeStateMemo::default()
        });
        let work = cx.background_executor().spawn(async move {
            let built = version.as_deref().and_then(native_status::built);
            let enabled = native_status::enabled(&home);
            let state = native_status::in_mode(
                native_status::state(&enabled, built.as_deref()),
                version.as_deref().and_then(native_status::built_profile),
                profile,
            );
            // A build in another mode rebuilds every mod; otherwise only the changed ones.
            let unbuilt = match state {
                State::NotBuilt => enabled.into_iter().map(|m| m.0).collect(),
                _ => native_status::unbuilt(&enabled, built.as_deref()),
            };
            (state, unbuilt)
        });
        cx.spawn(async move |this, cx| {
            let (state, unbuilt) = work.await;
            let _ = this.update(cx, |this, cx| {
                let mut memo = this.mods.native_state.borrow_mut();
                if memo
                    .as_mut()
                    .is_some_and(|m| m.finish(&key, state, unbuilt))
                {
                    cx.notify();
                }
            });
        })
        .detach();
        None
    }

    /// Whether native mod `id` of the selected instance waits for a build.
    /// A bordered panel, as the build card and its warning sit on the page.
    pub(super) fn panel(&self) -> Div {
        let t = self.theme;
        div()
            .flex()
            .flex_col()
            .gap(px(12.))
            .p(px(16.))
            .when(t.glass, |d| {
                d.rounded(px(horizon_theme::glass::radius::LARGE))
                    .bg(ui::white(0.04))
            })
            .when(!t.glass, |d| {
                d.bg(t.well).border_2().border_color(t.outline)
            })
    }

    /// "Build mode", and what the build needs next with its Build button.
    fn mode_head(
        &self,
        state: State,
        error: Option<&String>,
        mine: bool,
        asking: bool,
        pal: Pal,
        cx: &mut Context<Self>,
    ) -> Div {
        let t = self.theme;
        // Before permission the rows say "Needs permission": the header says the same.
        let allowed = self.settings.native_mods_allowed_at.is_some();
        let needs = match state {
            State::NoMods | State::UpToDate => None,
            _ if !allowed => Some(tr("Needs permission")),
            State::NotBuilt => Some(tr("Not built")),
            State::Outdated => Some(tr("Needs build")),
        };
        // A failure, not the worlds question (which stopped to ask, and failed nothing).
        let failed = error.is_some() && mine && self.worlds_stop(mine).is_none();
        // Its card offers its own way on (Switch off, Try again, Change version, Report).
        let way_on = error.and_then(|e| native_mods::sdk_cache::way_on(e));
        let remedy = failed && (!self.native_failed_mods.is_empty() || way_on.is_some());
        // The card's Try again is this same Build: one button for it.
        let retry_in_card = failed && way_on == Some(native_mods::sdk_cache::WayOn::Retry);
        let can_build = self.pending_consent.is_none()
            && !(self.native_step.is_some() && mine)
            // While worlds are at stake the choice row below is the only decision.
            && self.worlds_stop(mine).is_none()
            && !retry_in_card
            && (error.is_some() || needs.is_some());
        let mut right = div().flex().items_center().gap(px(8.));
        if self.native_step.is_none() {
            // A failed build says so; its card below holds the way on.
            if failed {
                right = right.child(blocks::badge(tr("Build failed"), pal.danger, &t));
            } else if let Some(label) = needs {
                right = right.child(blocks::badge(label, pal.warn, &t));
            } else if state == State::UpToDate && !asking {
                // Not beside an open question about updating, where it would read as "no update".
                right = right.child(blocks::badge(tr("Up to date"), pal.success, &t));
            }
        }
        if can_build && self.native_step.is_none() {
            // Build is where permission is asked for, so it says so until it was given.
            let label = match self.settings.native_mods_allowed_at {
                Some(_) => tr("Build"),
                None => tr("Allow and build"),
            };
            // Under a failure with its own way on, that is the main action: Build steps back.
            let kind = match remedy {
                true => Kind::Secondary,
                false => Kind::Primary,
            };
            right = right.child(
                button("native-build", label, kind, &t).on_click(cx.listener(
                    |this, _: &ClickEvent, _, cx| {
                        if this.settings.native_mods_allowed_at.is_some() {
                            this.build_native();
                        } else {
                            this.request_native_build_consent();
                        }
                        cx.notify();
                    },
                )),
            );
        }
        // On the list's 12 px inset, like the count and Find mods above it.
        div()
            .flex()
            .items_center()
            .justify_between()
            .gap(px(12.))
            .px(px(12.))
            .child(
                text_in(14., pal.ink)
                    .font_weight(FontWeight::SEMIBOLD)
                    .child(tr("Mod build")),
            )
            .child(right)
    }

    /// Under the cards, when no build runs: a failed build's error, how the last one ended, and
    /// another instance's build holding this one.
    fn mode_status(
        &self,
        error: Option<&String>,
        mine: bool,
        pal: Pal,
        cx: &mut Context<Self>,
    ) -> Div {
        let t = self.theme;
        let other = self.native_step.is_some() && !mine;
        let mut card = div().flex().flex_col().gap(px(10.));
        // Each message sits in the same card as the update question, its actions inside it.
        if let Some(e) = error {
            // An icon in the message's colour, the words in body ink, the actions under them.
            let tone = match self.worlds_stop(mine) {
                Some(_) => pal.warn,
                None => pal.danger,
            };
            let mut message = self.panel().child(
                div()
                    .flex()
                    .flex_col()
                    .gap(px(10.))
                    .child(
                        div()
                            .flex()
                            .items_start()
                            .gap(px(10.))
                            .child(blocks::icon("info-box", 16., tone).mt(px(2.)))
                            .child(text_in(13., pal.ink).flex_1().min_w_0().child(e.clone())),
                    )
                    .child(
                        div()
                            .flex()
                            .flex_wrap()
                            .gap(px(8.))
                            .children(
                                self.native_failed_mods
                                    .iter()
                                    .filter(|id| mine && !self.stop_names(id))
                                    .map(|id| self.switch_off_button(id, cx)),
                            )
                            .children(self.refusal_button(e, cx))
                            .child(
                                button("native-show-log", tr("Show log"), Kind::Ghost, &t)
                                    .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                                        this.native_log_open();
                                        cx.notify();
                                    })),
                            ),
                    ),
            );
            if let Some(stake) = self.worlds_stop(mine) {
                message = message.child(self.worlds_choice(stake, pal, cx));
            }
            card = card.child(message);
        }
        if let Some(done) = self.native_done.as_ref().filter(|_| mine) {
            card = card.child(
                self.panel()
                    .child(text_in(13., pal.muted).child(done.clone())),
            );
        }
        if other {
            let name = self
                .native_for
                .as_deref()
                .and_then(|id| self.instances.list.iter().find(|i| i.id == id))
                .map_or("", |i| i.name.as_str());
            card = card.child(self.panel().child(text_in(13., pal.muted).child(trf(
                "{instance} is building: one build at a time.",
                &[("instance", name)],
            ))));
        }
        card
    }

    /// The button for the way on a refused build offers: another game build, a report, or
    /// another try once the connection is back.
    fn refusal_button(&self, error: &str, cx: &mut Context<Self>) -> Option<Stateful<Div>> {
        let t = self.theme;
        match native_mods::sdk_cache::way_on(error)? {
            native_mods::sdk_cache::WayOn::OtherBuild => None,
            native_mods::sdk_cache::WayOn::Report => Some(
                button("native-report", tr("Report"), Kind::Primary, &t)
                    .on_click(|_, _, cx| cx.open_url(&backend::issues_url())),
            ),
            native_mods::sdk_cache::WayOn::Retry => Some(
                button("native-retry", tr("Try again"), Kind::Primary, &t).on_click(cx.listener(
                    |this, _: &ClickEvent, _, cx| {
                        this.build_native();
                        cx.notify();
                    },
                )),
            ),
        }
    }

    /// The button that switches a mod that stopped the build off, as its row's menu does.
    fn switch_off_button(&self, id: &str, cx: &mut Context<Self>) -> Stateful<Div> {
        let mod_id = id.to_owned();
        button(
            SharedString::from(format!("native-off-{id}")),
            trf("Switch off {mod}", &[("mod", id)]),
            Kind::Primary,
            &self.theme,
        )
        .on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
            this.mods.message =
                horizon_launcher::browser::java::set_enabled(&this.mods.home(), &mod_id, false)
                    .err()
                    .map(Err);
            this.native_error = None;
            this.native_failed_mods.clear();
            cx.notify();
        }))
    }

    /// The choice when the build would switch off mods that worlds were saved with (the error
    /// above names them): staying is the default and changes nothing; the other choice backs
    /// those worlds up, where it says, then builds without the mods.
    fn worlds_choice(&self, stake: &native_mods::AtStake, pal: Pal, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        // The same build again: on the base it stopped on, the worlds backed up first.
        let base = stake.base.clone();
        let stay = native_mods::fit::dont_build().to_string();
        div()
            .flex()
            .flex_col()
            .gap(px(8.))
            .child(text_in(13., pal.muted).child(trf(
                "Backups go to {path}, one zip per world.",
                &[("path", &short(&stake.backups))],
            )))
            .child(
                div()
                    .flex()
                    .flex_wrap()
                    .gap(px(8.))
                    .child(
                        button("native-worlds-stay", stay, Kind::Primary, &t).on_click(
                            cx.listener(|this, _: &ClickEvent, _, cx| {
                                this.native_worlds = None;
                                this.native_error = None;
                                cx.notify();
                            }),
                        ),
                    )
                    .child(
                        button(
                            "native-worlds-back-up",
                            native_mods::fit::back_up_and_build(
                                stake.worlds.len(),
                                stake.mods.len(),
                                stake.unbuilt.len(),
                            ),
                            Kind::Secondary,
                            &t,
                        )
                        .on_click(cx.listener(
                            move |this, _: &ClickEvent, _, cx| {
                                this.build_native_on(Some(base.clone()), true);
                                cx.notify();
                            },
                        )),
                    ),
            )
    }

    /// The card while a build runs: a large percentage, a bar, a pill per stage, and the log and
    /// cancel buttons.
    fn building_card(&self, step: &str, pal: Pal, cx: &mut Context<Self>) -> Div {
        let t = self.theme;
        let progress = self.native_progress;
        let percent = percent(progress);
        let stage = progress.map(|p| p.stage);
        let pills = div()
            .flex()
            .items_center()
            .gap(px(6.))
            .children(Stage::ALL.map(|s| {
                let (color, glyph) = match stage {
                    Some(now) if now == s => (pal.accent, None),
                    Some(now) if now > s => (pal.success, Some("tick-02")),
                    _ => (pal.muted, None),
                };
                div()
                    .flex()
                    .items_center()
                    .gap(px(5.))
                    .h(px(24.))
                    .px(px(10.))
                    .rounded_full()
                    .bg(color.opacity(if stage == Some(s) { 0.18 } else { 0.1 }))
                    .children(glyph.map(|g| ui::icon(g, 12., color)))
                    .child(text_in(12., color).child(s.label()))
            }));
        let radius = horizon_theme::glass::radius::CONTROL;
        let icons = div()
            .flex()
            .items_center()
            .gap(px(6.))
            .child(
                ui::icon_button(
                    "native-build-log",
                    "computer-terminal-01",
                    32.,
                    16.,
                    radius,
                    false,
                    &t,
                )
                .tooltip(ui::tip(tr("Mod build log")))
                .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                    this.native_log_open();
                    cx.notify();
                })),
            )
            .child({
                let stop =
                    ui::icon_button("native-build-cancel", "stop", 32., 16., radius, false, &t);
                match self.native_stopping {
                    true => stop.opacity(0.4).cursor_default(),
                    false => stop
                        .tooltip(ui::tip(tr("Stop the build")))
                        .on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                            this.stop_native_build();
                            cx.notify();
                        })),
                }
            });
        let bar = div()
            .h(px(6.))
            .w_full()
            .rounded_full()
            .overflow_hidden()
            .bg(pal.faint)
            .child(
                div()
                    .h_full()
                    .rounded_full()
                    .w(gpui::relative(percent as f32 / 100.))
                    .bg(pal.accent),
            );
        div()
            .flex()
            .flex_col()
            .gap(px(12.))
            .child(
                div()
                    .flex()
                    .items_center()
                    .justify_between()
                    .gap(px(12.))
                    .child(
                        div()
                            .flex()
                            .items_center()
                            .gap(px(12.))
                            .child(
                                text_in(34., pal.ink)
                                    .line_height(px(36.))
                                    .font_weight(FontWeight::SEMIBOLD)
                                    .child(format!("{percent}%")),
                            )
                            .child(pills),
                    )
                    .child(icons),
            )
            .child(bar)
            .child(text_in(13., pal.muted).truncate().child(step.to_owned()))
            .children(self.first_build.map(|bytes| {
                text_in(13., pal.muted).child(trf(
                    "First time only: LoliRust downloads a compiler ({size}) and the mod tools for this game. Later builds take seconds.",
                    &[("size", &storage::format_bytes(bytes))],
                ))
            }))
    }
}

/// Text at `size` px in `color`, in the look's face.
fn text_in(size: f32, color: Hsla) -> Div {
    div()
        .font_family(horizon_theme::glass::FONT)
        .text_size(px(size))
        .line_height(px((size * 1.4).round()))
        .text_color(color)
}

#[cfg(test)]
mod native_state_tests {
    use super::*;

    #[test]
    fn a_late_build_status_cannot_replace_the_selected_instances_status() {
        let current = Rc::<str>::from("second");
        let mut memo = NativeStateMemo {
            key: current.clone(),
            ..Default::default()
        };
        assert!(!memo.finish(&"first".into(), State::NotBuilt, vec!["old-mod".into()]));
        assert_eq!(memo.state, None);
        assert!(memo.unbuilt.is_empty());
        assert!(memo.finish(&current, State::UpToDate, vec![]));
        assert_eq!(memo.state, Some(State::UpToDate));
    }

    #[test]
    fn a_late_scan_cannot_replace_a_new_scan_of_the_same_fingerprint() {
        let old = Rc::<str>::from("same");
        let current = Rc::<str>::from("same");
        let mut memo = NativeStateMemo {
            key: current.clone(),
            ..Default::default()
        };
        assert!(memo.finish(&current, State::NotBuilt, vec!["mod".into()]));
        assert!(!memo.finish(&old, State::UpToDate, vec![]));
        assert_eq!(memo.state, Some(State::NotBuilt));
    }
}
