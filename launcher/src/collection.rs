//! Data collection in the window: the switches of Settings' Data card. Nothing is collected
//! until the player turns a switch on there — the question the launcher used to ask once, over
//! everything on first launch, is gone. Everything goes through `horizon_launcher::telemetry`.
use super::*;
use horizon_launcher::telemetry;
use horizon_telemetry::{Consent, Kind as DataKind};

/// What the window keeps about data collection.
pub(crate) struct Collection {
    pub consent: Consent,
    /// The switches (by name) whose "What's sent?" is open, in Settings.
    sent_open: Vec<&'static str>,
}

impl Collection {
    pub fn load() -> Self {
        Self {
            consent: telemetry::consent(),
            sent_open: Vec::new(),
        }
    }
}

fn kind_id(kind: DataKind) -> &'static str {
    match kind {
        DataKind::Perf => "data-perf",
        DataKind::Crash => "data-crash",
        DataKind::Bug => "data-bug",
        DataKind::Benchmark => "data-benchmark",
    }
}

impl Launcher {
    /// A switch's one plain sentence, with "What's sent?" opening the full list of what it sends.
    pub(crate) fn sent_detail(
        &self,
        name: &'static str,
        summary: &'static str,
        full: &'static str,
        cx: &mut Context<Self>,
    ) -> Div {
        let t = self.theme;
        let open = self.collection.sent_open.contains(&name);
        div()
            .flex()
            .flex_col()
            .gap(px(4.))
            .child(div().child(tr(summary)))
            .child(
                div()
                    .id(name)
                    .text_color(t.accent)
                    .cursor_pointer()
                    .hover(|s| s.opacity(0.8))
                    .child(tr(if open {
                        "Hide what's sent"
                    } else {
                        "What's sent?"
                    }))
                    .on_click(cx.listener(move |this, _: &ClickEvent, _, cx| {
                        let list = &mut this.collection.sent_open;
                        match list.iter().position(|n| *n == name) {
                            Some(i) => drop(list.remove(i)),
                            None => list.push(name),
                        }
                        cx.notify();
                    })),
            )
            .children(open.then(|| div().child(tr(full))))
    }

    /// The "I'm playing" ping's switch (`Settings::ping_off`), on by default.
    pub(crate) fn ping_switch(&self, id: &'static str, cx: &mut Context<Self>) -> Stateful<Div> {
        switch(id, !self.settings.ping_off, &self.theme).on_click(cx.listener(
            |this, _: &ClickEvent, _, cx| {
                this.settings.ping_off = !this.settings.ping_off;
                this.save_settings();
                cx.notify();
            },
        ))
    }

    /// One switch of the Data card: turns `kind` on or off, keeping the others as they are. A
    /// consent that was never answered reads as all off, so the first switch turned on answers
    /// it and makes the install ID.
    pub(crate) fn data_switch(&self, kind: DataKind, cx: &mut Context<Self>) -> Stateful<Div> {
        let on = self.collection.consent.choices.allows(kind);
        switch(kind_id(kind), on, &self.theme).on_click(cx.listener(
            move |this, _: &ClickEvent, _, cx| {
                match telemetry::set(&[kind], !on) {
                    Ok(consent) => this.collection.consent = consent,
                    Err(error) => glass_toast::say(trf(
                        "Could not save your choice: {error}",
                        &[("error", &error)],
                    )),
                }
                cx.notify();
            },
        ))
    }
}
