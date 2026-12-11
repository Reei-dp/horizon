//! The launcher look's part of `settings.json`: the effects and reduced motion, each dropped
//! alone when it isn't one, and an old light appearance saved back as dark.
use super::{Appearance, Settings};
use serde_json::{Map, Value};

/// Drops the look's fields that aren't what they say, each alone, before the rest is read.
pub(super) fn tidy(fields: &mut Map<String, Value>) {
    // Effects keep their flags that are true or false; one that isn't stays on.
    match fields.get_mut("effects") {
        Some(Value::Object(flags)) => flags.retain(|_, v| v.is_boolean()),
        Some(_) => {
            fields.remove("effects");
        }
        None => {}
    }
    if fields
        .get("reduce_motion")
        .is_some_and(|v| !v.is_boolean() && !v.is_null())
    {
        fields.remove("reduce_motion");
    }
}

/// One look now: a saved light appearance opens dark. Saved back as dark, so this runs once.
pub(super) fn settle(settings: &mut Settings) {
    settings.appearance = Appearance::Dark;
}

#[cfg(test)]
mod tests {
    use super::Settings;

    /// A motion choice that isn't one loses only itself.
    #[test]
    fn motion_survives_bad_entries() {
        let s = Settings::parse(r#"{"reduce_motion": "yes", "game_args": "--x"}"#);
        assert_eq!(s.game_args, "--x");
        assert_eq!(s.reduce_motion, None);
        let s = Settings::parse(r#"{"reduce_motion": true}"#);
        assert_eq!(s.reduce_motion, Some(true));
        let saved = serde_json::to_string(&Settings::default()).unwrap();
        assert!(!saved.contains("reduce_motion"));
    }

    #[test]
    fn effects_keep_their_good_flags_and_a_bad_effects_loses_nothing_else() {
        let s =
            Settings::parse(r#"{"effects": {"glow": false, "sheen": "no"}, "game_args": "--x"}"#);
        assert_eq!(s.game_args, "--x");
        assert!(!s.effects.glow && s.effects.gradients && s.effects.sheen);
        let s = Settings::parse(r#"{"effects": 3, "game_args": "--x"}"#);
        assert_eq!(
            (s.game_args.as_str(), s.effects),
            ("--x", crate::effects::Effects::ALL)
        );
    }
}
