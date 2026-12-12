//! The launcher's frame (`Render for Launcher`) and its opening.
use super::*;

impl Render for Launcher {
    fn render(&mut self, window: &mut Window, cx: &mut Context<Self>) -> impl IntoElement {
        let t = self.theme;
        if specimen::wanted() {
            return div()
                .flex()
                .flex_col()
                .size_full()
                .bg(t.side)
                .children(titlebar::render(&t, window))
                .child(specimen::render(&t));
        }
        if std::mem::take(&mut self.restyle) {
            self.theme = self.settings_theme(window);
            // Settings > Appearance pins the window's own light or dark (`titlebar::apply_appearance`
            // also runs at start-up); a change made here has to pin it again.
            titlebar::apply_appearance(window, self.settings.appearance);
        }
        glass_ui::set_on(self.theme.glass);
        glass_ui::set_light(!self.theme.dark);
        glass::set_light(!self.theme.dark);
        self.look = self.theme.look;
        glass_ui::set_look(self.look);
        glass_ui::set_effects(self.settings.effects);
        glass::set_look(self.look);
        // The mockup tints the scene with any accent but its violet.
        let tint = (self.theme.dark && self.look.accent != horizon_theme::glass::ACCENT)
            .then(|| horizon_theme::glass::mix_oklab(self.look.accent, 0x767676, 0.58));
        let blur = self.look.blur;
        let performance = self.settings.performance();
        // Performance mode's plates are solid: no glass, no blur, nothing sampled from the scene.
        // So are an OLED theme's, over its own black sky.
        let sunset = self.theme.glass && self.theme.dark && self.theme.scene;
        glass::set_plain(
            performance || (self.theme.dark && !self.theme.scene),
            self.theme.edge,
        );
        // A frame per wheel notch's step is what Performance mode saves: notches jump there.
        glide::set_on(!performance);
        // Reduced motion (the player's or the system's) holds GPUI's own animations too.
        sky::set_preference(self.settings.reduce_motion);
        cx.set_reduce_motion(motion::still());
        let blur = if performance { 0. } else { blur };
        // Hypr Neon's night rains, except in performance mode.
        let rains = self.theme.dark && self.theme.edge.is_some() && !performance;
        let accent = self.look.accent;
        self.scale = window.scale_factor();
        self.perf.frame();
        if self.bench.as_ref().is_some_and(perf::Bench::scrolling) {
            self.bench_scroll(window);
        }
        self.servers.note_focus(window, cx);
        self.mods.note_focus(window);
        let size = window.viewport_size();
        self.window_width = f32::from(size.width);
        self.window_long_side = f32::from(size.width).max(f32::from(size.height));
        self.scale_factor = window.scale_factor();
        let (reveal, held) = self.opening_phase(window);
        // The opening's plate is opaque until its reveal starts, so the page behind it is
        // invisible: laying that tree out on every frame is what made the wordmark stutter.
        let covered = self.opening.is_some() && reveal == 0.;
        let content: AnyElement = if covered {
            div().flex_1().min_w_0().into_any_element()
        } else {
            let page = match self.page {
                Page::Home => self.profile_page(cx),
                Page::Logs => self.logs_page(cx),
                Page::Shaders => self.shaders_page(cx),
                Page::Settings => self.settings_page(cx),
            };
            // The new page fades in and rises a few pixels, as the website's tabs do (`hzl-pop`).
            div()
                .relative()
                .w_full()
                // Let the page shrink inside the padded flex row so long notices can wrap.
                .min_w_0()
                .child(page)
                .with_animation(
                    ElementId::named_usize("page", self.switches),
                    motion::eased(motion::PAGE),
                    |d, p| d.opacity(p).top(px(motion::PAGE_RISE * (1. - p))),
                )
                .into_any_element()
        };
        let ui = ease_out_cubic((reveal - 0.3) / 0.7);
        if self.opening.is_none() && window.focused(cx).is_none() {
            window.focus(&self.root_focus, cx);
        }
        // The glass look draws the new design's scene in the dark appearance; the light look and
        // the blocky looks keep the baked sky. The sky is tiles that don't depend on the
        // window's size, so a resize costs no rebake.
        glass::begin_build(window);
        let painted = (!sunset).then(|| {
            let (night, size) = (t.night, (size.width.into(), size.height.into()));
            // A new blur, size or theme is blurred on a worker; the plates keep the last one
            // until it is ready, so dragging Blur never holds a frame.
            if let Some(job) = sky::frost_later(&night, size) {
                cx.spawn(async move |this, cx| {
                    let done = cx.background_spawn(async move { job() }).await;
                    glass::frost_done(done);
                    let _ = this.update(cx, |_, cx| cx.notify());
                })
                .detach();
            }
            (night, size, window.scale_factor())
        });
        // What is behind the launcher, handed to its views only when it changed: reading them
        // on every frame would make each sky frame draw the launcher again too.
        let keep = frame::keep_clear(size.width.into(), size.height.into());
        let pushed = Pushed {
            keep,
            performance,
            tint,
            blur,
            // The rain falls behind the opaque opening: taking it out of the tree while the
            // plate covers the window stops it painting frames nobody sees.
            rains: rains && !covered,
            accent,
            painted,
            back: window_root::Back {
                side: t.side,
                sunset,
                rains,
                dim: sunset,
            },
        };
        if self.pushed != Some(pushed) {
            self.pushed = Some(pushed);
            self.scene.update(cx, |scene, cx| {
                scene.set_performance(performance, cx);
                scene.set_look(tint, blur, cx);
            });
            self.rain
                .update(cx, |rain, cx| rain.set(rains, accent, keep, cx));
            if let Some((night, size, scale)) = painted {
                self.sky
                    .update(cx, |sky, cx| sky.set(night, size, scale, keep, cx));
            }
            self.backdrop.update(cx, |b, cx| b.set(pushed.back, cx));
        }
        // Dark: the glass rail over the scene; Light keeps the blocky top bar.
        let rail = t.glass.then(|| self.glass_rail(window, cx));
        let page = self
            .content_scroll
            .wrap(
                div()
                    .id("content")
                    .relative()
                    .flex_1()
                    .min_h_0()
                    .overflow_y_scroll()
                    // A scrolled page is drawn from its layer, not
                    // rendered: the Mods page's card asks, once the
                    // offset has moved, whether it must follow.
                    .on_scroll(cx.listener(|this, _: &gpui::ScrollEvent, window, cx| {
                        if this.page != Page::Shaders {
                            return;
                        }
                        cx.on_next_frame(window, |this, _, cx| {
                            if this.mods_sticky.moved(&this.content_scroll.handle) {
                                cx.notify();
                            }
                        });
                    }))
                    .child(
                        div()
                            .flex()
                            .w_full()
                            .min_w_0()
                            .px(px(theme::PAGE_GUTTER))
                            // The glass look's page heads hold their
                            // own 40 px above the title.
                            .pt(px(if t.glass { 0. } else { 28. }))
                            .pb(px(48.))
                            .child(content),
                    ),
                &t,
            )
            .flex_1()
            .min_h_0()
            .when(t.glass, |d| d.mt(px(crate::glass::CONTENT_INSET)));
        let mut root = div()
            .id("root")
            .track_focus(&self.root_focus)
            .capture_key_down(cx.listener(|this, ev: &KeyDownEvent, _, cx| {
                if ev.keystroke.key == "escape" && this.pending_consent.is_some() {
                    this.cancel_native_consent();
                    cx.stop_propagation();
                    cx.notify();
                }
            }))
            .on_key_down(cx.listener(|this, ev: &KeyDownEvent, window, cx| {
                let k = &ev.keystroke;
                match k.key.as_str() {
                    "tab" => {
                        KEYBOARD.store(true, Ordering::Relaxed);
                        if k.modifiers.shift {
                            window.focus_prev(cx);
                        } else {
                            window.focus_next(cx);
                        }
                    }
                    "escape" if this.native_log_escape() => {}
                    _ => return,
                }
                cx.stop_propagation();
                cx.notify();
            }))
            .capture_any_mouse_down(|_, _, _| KEYBOARD.store(false, Ordering::Relaxed))
            .on_mouse_move(cx.listener(|this, ev: &gpui::MouseMoveEvent, window, cx| {
                let size = window.viewport_size();
                this.scene
                    .update(cx, |scene, cx| scene.point(ev.position, size, cx));
                this.rain.update(cx, |rain, cx| rain.poke(cx));
            }))
            .relative()
            .flex()
            .flex_col()
            .size_full()
            .font_family(theme::FONT)
            .text_color(t.ink)
            .overflow_hidden()
            // First, so it takes a wheel notch before any scroll area does.
            .child(glide::wheel())
            .child(if let Some(rail) = rail {
                div()
                    .relative()
                    .flex()
                    .flex_row()
                    .size_full()
                    .opacity(ui)
                    .top(px(theme::RISE * (1. - ui)))
                    .child(rail)
                    .child(
                        div()
                            .relative()
                            .flex()
                            .flex_1()
                            .min_h_0()
                            .min_w_0()
                            .child(page),
                    )
            } else {
                div()
                    .relative()
                    .flex()
                    .flex_col()
                    .size_full()
                    .opacity(ui)
                    .top(px(theme::RISE * (1. - ui)))
                    .child(self.topbar(cx))
                    .child(page)
            });
        root = self.import_drop_target(root, cx);
        root = root.children(self.import_note(cx));
        if let Some(panel) = self.native_log_panel(cx) {
            root = root.child(panel);
        }
        if self.pending_consent.is_some() {
            root = root.child(self.native_consent(cx));
        }
        if self.asking_owner() {
            root = root.child(self.owner_screen(cx));
        }
        root = root.children(self.toast_float());
        if let Some(opening) = &self.opening {
            // The wordmark arrives letter by letter, then gives way to the launcher; a click or
            // a key skips ahead.
            let gone = 1. - ease_out_cubic(reveal / 0.6);
            let word = div()
                .flex()
                .font_family(theme::PIXEL)
                .text_size(px(theme::WORDMARK.px * 0.5))
                .line_height(px(theme::WORDMARK.px * 0.5))
                .font_weight(FontWeight::BOLD)
                .text_color(t.ink)
                .children("LOLIRUST".chars().enumerate().map(|(i, c)| {
                    let at = held - i as f32 * theme::STAGGER.as_secs_f32() * 1.5;
                    let p = ease_out_cubic(at / theme::ENTER.as_secs_f32());
                    div()
                        .relative()
                        .opacity(p)
                        .top(px(theme::RISE * 2. * (1. - p)))
                        .child(c.to_string())
                }));
            root = root.child(
                div()
                    .id("opening")
                    .track_focus(&opening.focus)
                    .absolute()
                    .top_0()
                    .left_0()
                    .size_full()
                    .flex()
                    .items_center()
                    .justify_center()
                    .bg(t.page.opacity(gone))
                    .when(reveal == 0., |d| d.cursor_pointer())
                    .child(
                        div()
                            .relative()
                            .top(px(-24. * (1. - gone)))
                            .opacity(gone)
                            .child(word),
                    )
                    .when(reveal == 0., |d| {
                        d.on_click(cx.listener(|this, _: &ClickEvent, _, cx| {
                            this.skip_opening();
                            cx.notify();
                        }))
                        .on_key_down(cx.listener(
                            |this, _: &KeyDownEvent, _, cx| {
                                this.skip_opening();
                                cx.notify();
                            },
                        ))
                    }),
            );
        }
        div()
            .flex()
            .flex_col()
            .relative()
            .size_full()
            .children(titlebar::render(&t, window))
            .children(self.settings_save_notice(cx))
            .child(root.flex_1().min_h_0())
            .children(titlebar::resize_handles(window))
    }
}

/// What the launcher's frame hands the views behind it (the scene, the rain, the painted sky).
#[derive(Clone, Copy, PartialEq)]
pub(crate) struct Pushed {
    keep: rain::Keep,
    performance: bool,
    tint: Option<u32>,
    blur: f32,
    rains: bool,
    accent: u32,
    painted: Option<(horizon_theme::night::Night, (f32, f32), f32)>,
    back: window_root::Back,
}

impl Launcher {
    /// Where the opening is: the reveal's progress (1 when there is no opening) and how long
    /// the wordmark has been showing, in seconds.
    pub(crate) fn opening_phase(&mut self, window: &mut Window) -> (f32, f32) {
        // Reduced motion: the wordmark's arrival and the reveal are all motion, so no opening.
        if motion::still() {
            self.opening = None;
        }
        let loaded = !matches!(self.releases, Load::Loading);
        let Some(opening) = &mut self.opening else {
            return (1., 10.);
        };
        let held = opening.started.get_or_insert_with(Instant::now).elapsed();
        if opening.reveal.is_none() && ((held >= OPENING_HOLD && loaded) || held >= OPENING_MAX) {
            opening.reveal = Some(Instant::now());
        }
        let reveal = opening.reveal.map_or(0., |at| {
            at.elapsed().as_secs_f32() / OPENING_REVEAL.as_secs_f32()
        });
        if reveal >= 1. {
            self.opening = None;
            return (1., 10.);
        }
        window.request_animation_frame();
        (reveal, held.as_secs_f32())
    }

    /// `horizon-launcher benchmark`: scroll the page a little on every frame, back to the top at
    /// the bottom, so the frame times measure scrolling.
    pub(crate) fn bench_scroll(&mut self, window: &mut Window) {
        let handle = &self.content_scroll.handle;
        let mut offset = handle.offset();
        offset.y -= px(24.);
        if -offset.y > handle.max_offset().y {
            offset.y = px(0.);
        }
        handle.set_offset(offset);
        window.request_animation_frame();
    }

    pub(crate) fn skip_opening(&mut self) {
        if let Some(opening) = &mut self.opening {
            opening.reveal.get_or_insert_with(Instant::now);
        }
    }
}
