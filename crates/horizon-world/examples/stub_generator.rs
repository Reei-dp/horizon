//! Generate `facts.json`, `block-behaviours.json` and `gameplay-facts.json`
//! for resources whose Java oracle exports were skipped (the obfuscated 1.7.10
//! client): `stub_generator GENERATOR FACTS.json`. With GENERATOR, write the
//! three files for that generator; otherwise print the block-state counts and
//! the contiguous block-name groups of an existing facts.json.
use horizon_core::nbt::{Compound, JavaString, NamedTag, Tag, write_named, Limits};
use std::collections::BTreeMap;
use horizon_world::registry::{BlockRegistry, BlockStateId};
use std::fmt::Write;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let mut args = std::env::args().skip(1);
    let first = args.next().expect("`counts <facts>` or `<generator> <facts>`");
    match first.as_str() {
        "counts" => counts(&args.next().expect("facts.json argument")),
        "1.7.10" => write_stubs(&args.next().expect("facts.json argument")),
        other => panic!("unknown generator {other:?} (expected `1.7.10` or `counts`)"),
    }
}

fn counts(path: &str) -> Result<(), Box<dyn std::error::Error>> {
    let bytes = std::fs::read(path)?;
    let (registry, _) = BlockRegistry::from_facts_json_bytes(&bytes)?;
    println!("states={}", registry.len());
    let mut blocks = 0usize;
    let mut current: Option<(&str, usize)> = None;
    for id in 0..registry.len() {
        let state = registry.state(BlockStateId(id as u32)).expect("state");
        match &mut current {
            Some((name, count)) if *name == state.name.as_str() => *count += 1,
            _ => {
                if let Some((name, count)) = current.take() {
                    println!("block {name} states={count}");
                }
                current = Some((state.name.as_str(), 1));
                blocks += 1;
            }
        }
    }
    if let Some((name, count)) = current {
        println!("block {name} states={count}");
    }
    println!("blocks={blocks}");
    Ok(())
}

/// The registry's blocks, in registry order: `Named::resolve` looks up a fixed
/// list of blocks, so every one of them must exist even if a resource set lacks
/// it. Air first, then the 1.7.10 list, then the missing `Named` blocks, then
/// every block the worldgen bundle's block tags name.
fn blocks_for_extra(extra: &[String]) -> Vec<&'static str> {
    let mut names: Vec<&'static str> = vec!["minecraft:air"];
    names.extend(GENERATOR_1_7_10.iter().copied());
    names.extend(MISSING_NAMED.iter().copied());
    for name in extra {
        names.push(Box::leak(name.clone().into_boxed_str()));
    }
    names
}

/// Every block the worldgen bundle's `block_tags.json` names, in tag-value
/// order, deduplicated. A `#tag` reference is a tag id, not a block, so it is
/// skipped; a `{"id": ...}` entry names its block.
fn worldgen_tag_blocks(resources: &std::path::Path) -> Vec<String> {
    let path = resources.join("worldgen").join("block_tags.json");
    let Ok(text) = std::fs::read_to_string(&path) else {
        return Vec::new();
    };
    let Ok(tags) = serde_json::from_str::<serde_json::Map<String, serde_json::Value>>(&text)
    else {
        return Vec::new();
    };
    let mut blocks: Vec<String> = Vec::new();
    let mut seen: std::collections::BTreeSet<String> = std::collections::BTreeSet::new();
    for value in tags.values() {
        let Some(inner) = value.as_str() else { continue };
        let Ok(file) = serde_json::from_str::<serde_json::Value>(inner) else {
            continue;
        };
        let Some(values) = file.get("values").and_then(|v| v.as_array()) else {
            continue;
        };
        for entry in values {
            let name = match entry {
                serde_json::Value::String(s) if !s.starts_with('#') => s.clone(),
                serde_json::Value::Object(o) => match o.get("id").and_then(|i| i.as_str()) {
                    Some(id) if !id.starts_with('#') => id.to_string(),
                    _ => continue,
                },
                _ => continue,
            };
            if seen.insert(name.clone()) {
                blocks.push(name);
            }
        }
    }
    blocks
}

/// A registry state: its name and its properties (currently only a liquid
/// `level`; other blocks carry none).
#[derive(Clone, Copy)]
struct State {
    name: &'static str,
    level: Option<&'static str>,
    /// Extra `name` -> `value` properties the block's states define.
    props: &'static [(&'static str, &'static str)],
}

/// The registry's states: every block, then the water and lava levels the
/// `FluidBlockBindings` needs (16 each, level 0 source through 15). The four
/// liquid blocks in [`GENERATOR_1_7_10`] carry only their source/flowing level;
/// the full set replaces them, so each block's states stay contiguous (the
/// `StateTable` requires it) and every level exists. Built from the given block
/// list, so the worldgen tag blocks join it before the states are made.
fn states_for_blocks(names: &[&'static str]) -> Vec<State> {
    let mut states: Vec<State> = Vec::new();
    for name in names.iter().copied() {
        // `pale_moss_carpet` carries the bottom and four side properties the
        // placement reader indexes: it demands one state per combination
        // (2 * 3^4), so the stub expands the whole grid.
        if name == "minecraft:pale_moss_carpet" {
            // The registry keys properties alphabetically and the state table
            // derives each property's cycle from that order, so the loops
            // nest bottom, east, north, south, west — slowest to fastest.
            for bottom in ["false", "true"] {
                for east in ["none", "low", "tall"] {
                    for north in ["none", "low", "tall"] {
                        for south in ["none", "low", "tall"] {
                            for west in ["none", "low", "tall"] {
                                let props: &'static [(&'static str, &'static str)] = Box::leak(
                                    vec![
                                        ("bottom", bottom),
                                        ("east", east),
                                        ("north", north),
                                        ("south", south),
                                        ("west", west),
                                    ]
                                    .into_boxed_slice(),
                                );
                                states.push(State { name, level: None, props });
                            }
                        }
                    }
                }
            }
            continue;
        }
        let (level, props) = match name {
            "minecraft:water" | "minecraft:lava" => (Some("8"), &[][..]),
            "minecraft:flowing_water" | "minecraft:flowing_lava" => (Some("1"), &[][..]),
            "minecraft:bamboo" => (None, BAMBOO_PROPS),
            "minecraft:pointed_dripstone" | "minecraft:sulfur_spike" => (None, DRIPSTONE_PROPS),
            "minecraft:scaffolding" => (None, SCAFFOLDING_PROPS),
            "minecraft:powder_snow" => (None, POWDER_SNOW_PROPS),
            "minecraft:moving_piston" => (None, MOVING_PISTON_PROPS),
            "minecraft:piston" | "minecraft:sticky_piston" => (None, PISTON_PROPS),
            "minecraft:oak_leaves" => (None, OAK_LEAVES_PROPS),
            n if n.starts_with("minecraft:shulker") || n.ends_with("_shulker_box") => {
                (None, SHULKER_PROPS)
            }
            "minecraft:oak_stairs" => (None, OAK_STAIRS_PROPS),
            "minecraft:stone_slab" => (None, STONE_SLAB_PROPS),
            "minecraft:anvil" => (None, ANVIL_PROPS),
            "minecraft:oak_fence" => (None, OAK_FENCE_PROPS),
            "minecraft:oak_fence_gate" => (None, OAK_FENCE_GATE_PROPS),
            "minecraft:iron_bars" => (None, IRON_BARS_PROPS),
            "minecraft:grindstone" => (None, GRINDSTONE_PROPS),
            "minecraft:ladder" => (None, LADDER_PROPS),
            "minecraft:amethyst_cluster" => (None, AMETHYST_CLUSTER_PROPS),
            _ => (None, &[][..]),
        };
        states.push(State { name, level, props });
    }
    // Replace the four liquid blocks with their full 0..16 level sets, then
    // deduplicate: the flowing rows (level 1) and the source row (level 8) of
    // the generator list collide with the appended levels, so keep the first.
    for name in ["minecraft:water", "minecraft:lava"] {
        states.retain(|s| s.name != name);
        for level in 0..16u32 {
            let owned: &'static str = Box::leak(level.to_string().into_boxed_str());
            states.push(State { name, level: Some(owned), props: &[] });
        }
    }
    let mut seen: Vec<(String, Option<String>, String)> = Vec::with_capacity(states.len());
    states.retain(|state| {
        let key = (
            state.name.to_string(),
            state.level.map(str::to_string),
            state
                .props
                .iter()
                .map(|(k, v)| format!("{k}={v}"))
                .collect::<Vec<_>>()
                .join(","),
        );
        if seen.contains(&key) {
            false
        } else {
            seen.push(key);
            true
        }
    });
    states
}

const BAMBOO_PROPS: &[(&str, &str)] = &[("leaves", "0"), ("age", "0")];
const DRIPSTONE_PROPS: &[(&str, &str)] = &[
    ("vertical_direction", "up"),
    ("thickness", "tip"),
];
const SCAFFOLDING_PROPS: &[(&str, &str)] = &[("distance", "1"), ("bottom", "false")];
const POWDER_SNOW_PROPS: &[(&str, &str)] = &[("freezing", "4"), ("height", "0")];
const MOVING_PISTON_PROPS: &[(&str, &str)] = &[("type", "normal"), ("facing", "north")];
/// Piston and sticky piston: the suffocation registry's `NotExtendedPiston`
/// rule reads their `extended` property (a retracted piston suffocates, an
/// extended one does not), so the stub gives each a single unextended state.
const PISTON_PROPS: &[(&str, &str)] = &[("extended", "false"), ("facing", "north")];
/// Oak leaves: `TestTerrain::new` resolves them with the three properties the
/// 26.3 leaves block carries (fast-foliage distance, persistent, waterlogged).
const OAK_LEAVES_PROPS: &[(&str, &str)] =
    &[("distance", "1"), ("persistent", "false"), ("waterlogged", "false")];
const SHULKER_PROPS: &[(&str, &str)] = &[("facing", "north")];
/// The gallery blocks' properties, so `models::prepare` can resolve them; the
/// generator gives each one a single state with the listed properties.
const OAK_STAIRS_PROPS: &[(&str, &str)] = &[("facing", "north"), ("half", "top"), ("shape", "inner_left")];
const STONE_SLAB_PROPS: &[(&str, &str)] = &[("type", "top")];
const ANVIL_PROPS: &[(&str, &str)] = &[("facing", "east")];
const OAK_FENCE_PROPS: &[(&str, &str)] = &[("north", "true"), ("east", "true")];
const OAK_FENCE_GATE_PROPS: &[(&str, &str)] = &[("facing", "west"), ("open", "true")];
const IRON_BARS_PROPS: &[(&str, &str)] = &[("north", "true"), ("south", "true")];
const GRINDSTONE_PROPS: &[(&str, &str)] = &[("face", "wall"), ("facing", "west")];
const LADDER_PROPS: &[(&str, &str)] = &[("facing", "west")];
const AMETHYST_CLUSTER_PROPS: &[(&str, &str)] = &[("facing", "east")];

/// `facts.json` rows: `[name, air, fluid, description, {name, properties}]`.
fn write_stubs(path: &str) -> Result<(), Box<dyn std::error::Error>> {
    let resources = std::path::Path::new(path)
        .parent()
        .expect("resource directory")
        .to_path_buf();
    let states = states_for_blocks(&blocks_for_extra(&worldgen_tag_blocks(&resources)));
    write_facts(path, &states)?;
    write_behaviours(path, &states)?;
    write_block_tags(&resources, &states)?;
    write_attributes(path)?;
    write_damage_catalog(path)?;
    write_player_float_ids(path)?;
    write_nbt_tables(path, &states)?;
    write_sequence_files(path, &states)?;
    write_worldgen_blocks(&resources)
}

/// `worldgen/blocks/`: the generator's block-behaviour bundle, which the
/// feature codecs read for placement (survival, support, collision, occlusion).
/// An obfuscated version's Java exports wait for their ports, so the stub
/// copies the root's per-state tables and synthesizes the two definition files
/// with empty sets — the shape the generator's own tests pin as valid.
fn write_worldgen_blocks(resources: &std::path::Path) -> Result<(), Box<dyn std::error::Error>> {
    let blocks = resources.join("worldgen").join("blocks");
    std::fs::create_dir_all(&blocks)?;
    for name in [
        "block-properties.nbt",
        "cached-collision.nbt",
        "cached-support.nbt",
        "survival-rules.json",
    ] {
        std::fs::copy(resources.join(name), blocks.join(name))?;
    }
    std::fs::write(
        blocks.join("survival-extra-definitions.json"),
        "{\"fence_gates\":[],\"ignition_odds\":{}}",
    )?;
    std::fs::write(
        blocks.join("placement-definitions.json"),
        "{\"double_plants\":[],\"mossy_carpets\":[]}",
    )?;
    Ok(())
}

/// `player-float-ids.json`: the entity-data ids of the player's synchronized
/// health and absorption. Vanilla 1.7.10 exports none, so the 26.3 accessor
/// ids the client's `PlayerFloatIds` reads are pinned here: health is
/// `LivingEntity.DATA_HEALTH_ID` (9) and absorption is
/// `Player.DATA_PLAYER_ABSORPTION_ID` (17), the same ids the client's own
/// entity-data packets use (`remote_mob_data.rs` health, `apply_packet.rs`
/// absorption, and the 1.21.8-to-current adapter's `15 => 17` absorption step).
fn write_player_float_ids(path: &str) -> Result<(), Box<dyn std::error::Error>> {
    let dir = std::path::Path::new(path).parent().expect("resource directory");
    std::fs::write(dir.join("player-float-ids.json"), "{\"health\":9,\"absorption\":17}")?;
    Ok(())
}

/// `damage-catalog.json`: the damage-type catalog the health resources need.
/// Vanilla 1.7.10 exports none, so the three types the client reads (fall,
/// stalagmite, starve) are synthesized here with their message ids.
fn write_damage_catalog(path: &str) -> Result<(), Box<dyn std::error::Error>> {
    let dir = std::path::Path::new(path).parent().expect("resource directory");
    let mut catalog = String::from("{\"data_version\":");
    write!(
        catalog,
        "{},\"types\":[",
        horizon_world::DATA_VERSION
    )?;
    for (index, (id, message, scaling, effects, death)) in [
        ("minecraft:fall", "fall", "always", "hurt", "default"),
        ("minecraft:stalagmite", "stalagmite", "never", "hurt", "default"),
        ("minecraft:starve", "starve", "never", "hurt", "default"),
    ]
    .iter()
    .enumerate()
    {
        if index > 0 {
            catalog.push(',');
        }
        write!(
            catalog,
            "{{\"id\":\"{id}\",\"message_id\":\"{message}\",\"exhaustion\":\"00000000\",\"scaling\":\"{scaling}\",\"effects\":\"{effects}\",\"death_message_type\":\"{death}\"}}",
        )?;
    }
    catalog.push_str("]}");
    std::fs::write(dir.join("damage-catalog.json"), catalog)?;
    Ok(())
}

/// The remaining stub files the client reads: `landing-definitions.json` (a
/// map, empty when no block overrides its landing), `block_flags.json` (an
/// array of `[is_air, has_fluid]` per state) and `survival-rules.json` (an
/// empty map). Vanilla 1.7.10 ships none, so the generator synthesizes them.
fn write_sequence_files(path: &str, states: &[State]) -> Result<(), Box<dyn std::error::Error>> {
    let dir = std::path::Path::new(path).parent().expect("resource directory");
    // `landing-definitions.json` needs one row per block (the landing registry
    // requires every state to have a definition); every stub block falls like
    // an ordinary block.
    let mut landing = String::from("{");
    let mut last: Option<&'static str> = None;
    for state in states {
        if last == Some(state.name) {
            continue;
        }
        if last.is_some() {
            landing.push(',');
        }
        write!(
            landing,
            "\"{name}\":{{\"fall\":\"Block\",\"bounce\":false}}",
            name = state.name,
        )?;
        last = Some(state.name);
    }
    landing.push('}');
    std::fs::write(dir.join("landing-definitions.json"), landing)?;
    let mut flags = String::from("[");
    for (id, state) in states.iter().enumerate() {
        if id > 0 {
            flags.push(',');
        }
        let air = state.name == "minecraft:air";
        let fluid = state.name == "minecraft:water" || state.name == "minecraft:flowing_water"
            || state.name == "minecraft:lava"
            || state.name == "minecraft:flowing_lava";
        write!(flags, "[{air},{fluid}]")?;
    }
    flags.push(']');
    std::fs::write(dir.join("block_flags.json"), flags.clone())?;
    // The generator reads the worldgen copy, which prepare derives from
    // facts.json; a stub run rewrites facts, so it rewrites the copy too.
    std::fs::write(dir.join("worldgen").join("block_flags.json"), flags)?;
    std::fs::write(dir.join("survival-rules.json"), "{}")?;
    write_render_definitions(dir, states)?;
    Ok(())
}

/// `render-definitions.json`: one entry per block (the face visibility
/// registry requires a definition for every state's block name). Vanilla 1.7.10
/// ships none, so the generator synthesizes them: every stub block occludes
/// like an ordinary solid and is not a bars tag, with the `never` rule (the
/// occlusion geometry, not the rule, decides what is drawn).
fn write_render_definitions(
    dir: &std::path::Path,
    states: &[State],
) -> Result<(), Box<dyn std::error::Error>> {
    let mut definitions = String::from("{");
    let mut last: Option<&'static str> = None;
    for state in states {
        if last == Some(state.name) {
            continue;
        }
        if last.is_some() {
            definitions.push(',');
        }
        write!(
            definitions,
            "\"{name}\":{{\"rule\":\"never\",\"can_occlude\":true,\"bars_tag\":false}}",
            name = state.name,
        )?;
        last = Some(state.name);
    }
    definitions.push('}');
    std::fs::write(dir.join("render-definitions.json"), definitions)?;
    Ok(())
}

/// `attributes.json`: the entity attribute catalog. Vanilla 1.7.10 exports none,
/// so the catalog the client's mobs and motion need is synthesized here: one
/// row per attribute the engine reads, ranged where vanilla bounds it.
fn write_attributes(path: &str) -> Result<(), Box<dyn std::error::Error>> {
    let bits = |n: f64| format!("{:016x}", n.to_bits());
    let mut attributes = String::from("{\"data_version\":");
    write!(attributes, "{},\"attributes\":[", horizon_world::DATA_VERSION)?;
    // `(id, default, min, max, syncable)`; a `None` bound leaves the attribute
    // unbounded (a basic attribute).
    for (index, (attr_id, (default, min, max, syncable))) in [
        ("minecraft:max_health", (20.0, Some(1.0), Some(1024.0), true)),
        ("minecraft:movement_speed", (0.1, Some(0.0), Some(1024.0), true)),
        ("minecraft:follow_range", (32.0, Some(0.0), Some(2048.0), false)),
        ("minecraft:attack_damage", (1.0, Some(0.0), Some(1024.0), true)),
        ("minecraft:knockback_resistance", (0.0, Some(0.0), Some(1.0), true)),
        ("minecraft:spawn_reinforcements", (0.1, None, None, false)),
        ("minecraft:jump_strength", (0.42, Some(0.0), Some(32.0), true)),
        ("minecraft:armor", (0.0, Some(0.0), Some(30.0), true)),
        ("minecraft:armor_toughness", (0.0, Some(0.0), Some(20.0), true)),
        ("minecraft:luck", (0.0, Some(-1024.0), Some(1024.0), true)),
        ("minecraft:burning_time", (8.0, Some(0.0), Some(65536.0), true)),
        ("minecraft:flying_speed", (0.1, None, None, false)),
        ("minecraft:max_absorption", (0.0, Some(0.0), Some(1024.0), true)),
        ("minecraft:gravity", (0.08, Some(0.0), Some(32.0), true)),
        ("minecraft:scale", (1.0, None, None, true)),
        ("minecraft:step_height", (0.6, None, None, true)),
    ]
    .iter()
    .enumerate()
    {
        if index > 0 {
            attributes.push(',');
        }
        write!(
            attributes,
            "{{\"id\":\"{attr_id}\",\"default\":\"{}\",\"syncable\":{syncable}",
            bits(*default),
        )?;
        if let (Some(min), Some(max)) = (min, max) {
            write!(attributes, ",\"min\":\"{}\",\"max\":\"{}\"", bits(*min), bits(*max))?;
        }
        attributes.push('}');
    }
    attributes.push_str("],\"entities\":{}}");
    let dir = std::path::Path::new(path).parent().expect("resource directory");
    std::fs::write(dir.join("attributes.json"), attributes)?;
    Ok(())
}

/// `facts.json` rows: `[name, air, fluid, description, {name, properties}]`.
fn write_facts(path: &str, states: &[State]) -> Result<(), Box<dyn std::error::Error>> {
    let mut facts = String::from("{\"states\":[");
    for (id, state) in states.iter().enumerate() {
        if id > 0 {
            facts.push(',');
        }
        let air = state.name == "minecraft:air";
        let fluid = state.name == "minecraft:water" || state.name == "minecraft:flowing_water"
            || state.name == "minecraft:lava"
            || state.name == "minecraft:flowing_lava";
        let mut properties = String::from("{");
        let mut first = true;
        if let Some(level) = state.level {
            properties.push_str(&format!("\"level\":\"{level}\""));
            first = false;
        }
        for (key, value) in state.props {
            if !first {
                properties.push(',');
            }
            properties.push_str(&format!("\"{key}\":\"{value}\""));
            first = false;
        }
        properties.push('}');
        write!(
            &mut facts,
            "[\"{name}\",{air},{fluid},\"\",{{\"id\":\"{name}\",\"properties\":{properties}}}]",
            name = state.name,
        )?;
    }
    facts.push_str("],\"defaults\":{");
    for (id, state) in states.iter().enumerate() {
        let separator = if id == 0 { "" } else { "," };
        write!(&mut facts, "{separator}\"{name}\":{id}", name = state.name)?;
    }
    facts.push_str("}}");
    std::fs::write(path, facts)?;
    Ok(())
}

/// `block-behaviours.json` and `gameplay-facts.json`, which share the registry
/// row order.
fn write_behaviours(path: &str, states: &[State]) -> Result<(), Box<dyn std::error::Error>> {
    let count = states.len();
    let mut behaviour = String::new();
    write!(&mut behaviour, "{{\"fluids\":[")?;
    for (id, name) in [
        "minecraft:empty",
        "minecraft:flowing_water",
        "minecraft:water",
        "minecraft:flowing_lava",
        "minecraft:lava",
    ]
    .iter()
    .enumerate()
    {
        write!(&mut behaviour, "{}\"{name}\"", if id == 0 { "" } else { "," })?;
    }
    write!(
        &mut behaviour,
        "],\"fluid_state_definitions\":{{\"minecraft:empty\":{{\"properties\":{{}},\"default\":{{\"id\":\"minecraft:empty\"}}}},\
         \"minecraft:flowing_water\":{{\"properties\":{{\"falling\":[\"true\",\"false\"],\"level\":[\"1\",\"2\",\"3\",\"4\",\"5\",\"6\",\"7\",\"8\"]}},\
         \"default\":{{\"id\":\"minecraft:flowing_water\",\"properties\":{{\"falling\":\"true\",\"level\":\"1\"}}}}}},\
         \"minecraft:water\":{{\"properties\":{{\"falling\":[\"true\",\"false\"]}},\
         \"default\":{{\"id\":\"minecraft:water\",\"properties\":{{\"falling\":\"true\"}}}}}},\
         \"minecraft:flowing_lava\":{{\"properties\":{{\"falling\":[\"true\",\"false\"],\"level\":[\"1\",\"2\",\"3\",\"4\",\"5\",\"6\",\"7\",\"8\"]}},\
         \"default\":{{\"id\":\"minecraft:flowing_lava\",\"properties\":{{\"falling\":\"true\",\"level\":\"1\"}}}}}},\
         \"minecraft:lava\":{{\"properties\":{{\"falling\":[\"true\",\"false\"]}},\
         \"default\":{{\"id\":\"minecraft:lava\",\"properties\":{{\"falling\":\"true\"}}}}}}}},\"blocks\":["
    )?;
    // The blocks list carries one row per block, in the registry's block order
    // (each block's first state); the states list carries one row per state.
    let mut last: Option<&'static str> = None;
    for state in states {
        if last == Some(state.name) {
            continue;
        }
        let first = last != Some(state.name);
        let _ = first;
        if last.is_some() {
            write!(behaviour, ",")?;
        }
        write!(
            &mut behaviour,
            "{{\"name\":\"{name}\",\"class\":[\"Block\"],\"interfaces\":[],\"fields\":{{}},\"dynamic_shape\":false,\"item\":\"{name}\"}}",
            name = state.name,
        )?;
        last = Some(state.name);
    }
    write!(&mut behaviour, "],\"states\":[")?;
    // Column 2 is the fluid-kind index (0 = empty), column 3 the fluid amount
    // and column 4 the falling flag; a stub block holds no fluid.
    for id in 0..count {
        write!(
            &mut behaviour,
            "{}[0,2,0,false,\"HARP\",0,0,0,0]",
            if id == 0 { "" } else { "," }
        )?;
    }
    write!(&mut behaviour, "],\"fire\":{{\"igniteOdds\":{{}},\"burnOdds\":{{}}}},\"items\":{{}}}}")?;
    let dir = std::path::Path::new(path).parent().expect("resource directory");
    std::fs::write(dir.join("block-behaviours.json"), behaviour)?;

    let mut gameplay = String::from("{\"states\":[");
    for id in 0..count {
        write!(
            &mut gameplay,
            "{}{{\"id\":{id},\"hardness\":1.0,\"push\":\"PUSH\"}}",
            if id == 0 { "" } else { "," }
        )?;
    }
    gameplay.push_str("]}");
    std::fs::write(dir.join("gameplay-facts.json"), gameplay)?;
    Ok(())
}

/// `block-tags.json`: vanilla 1.7.10 ships no block-tag files, so the tags the
/// renderer needs (motion + fluid flow) are synthesized here. Every member must
/// resolve against the stub registry, so all tags list the full stub set.
fn write_block_tags(
    dir: &std::path::Path,
    states: &[State],
) -> Result<(), Box<dyn std::error::Error>> {
    let mut tags = String::from("{");
    for (id, tag) in [
        "minecraft:blocks_motion_in_heightmap",
        "minecraft:blocks_motion_in_heightmap_no_leaves",
        "minecraft:blocks_fluid_flow",
        "minecraft:climbable",
        "minecraft:can_glide_through",
        "minecraft:fences",
        "minecraft:walls",
        "minecraft:suppresses_bounce",
        "minecraft:causes_suffocation",
        "minecraft:soul_speed_blocks",
        "minecraft:fall_damage_resetting",
        "minecraft:inside_step_sound_blocks",
        "minecraft:combination_step_sound_blocks",
        "minecraft:crystal_sound_blocks",
    ]
    .iter()
    .enumerate()
    {
        if id > 0 {
            tags.push(',');
        }
        let mut file = String::from("{\"values\":[");
        for (member, state) in states.iter().enumerate() {
            write!(
                &mut file,
                "{}\"{name}\"",
                if member == 0 { "" } else { "," },
                name = state.name,
            )?;
        }
        file.push_str("]}");
        write!(tags, "\"{tag}\":\"{}\"", file.replace('"', "\\\""))?;
    }
    tags.push('}');
    // The bundle maps tag names to the tag-file *text*, not the file's JSON.
    std::fs::write(dir.join("block-tags.json"), tags)?;
    Ok(())
}

/// The per-state NBT tables. `BlockTableFile` reads each file's `states` list
/// against the registry, so every stub table carries the same per-state rows;
/// each table's key holds one empty shape.
fn write_nbt_tables(path: &str, states: &[State]) -> Result<(), Box<dyn std::error::Error>> {
    let dir = std::path::Path::new(path).parent().expect("resource directory");
    // Each row's properties must match the registry's, which `from_facts_json`
    // built from `facts.json`: liquids carry a level, the rest none.
    let state_tags = Tag::List(
        states
            .iter()
            .map(|state| {
                let mut map: BTreeMap<JavaString, Tag> = vec![(
                    "id".into(),
                    Tag::String(state.name.to_string().as_str().into()),
                )]
                .into_iter()
                .collect();
                let mut props: Vec<(String, String)> = Vec::new();
                if let Some(level) = state.level {
                    props.push(("level".into(), level.to_string()));
                }
                for (key, value) in state.props {
                    props.push((key.to_string(), value.to_string()));
                }
                if !props.is_empty() {
                    props.sort_by(|a, b| a.0.cmp(&b.0));
                    map.insert(
                        "properties".into(),
                        Tag::Compound(
                            props
                                .into_iter()
                                .map(|(k, v)| (k.as_str().into(), Tag::String(v.as_str().into())))
                                .collect(),
                        ),
                    );
                }
                Tag::Compound(Compound::from(map))
            })
            .collect(),
    );
    // One empty voxel shape, the grid form the collision reader decodes:
    // one cell, unoccupied.
    let empty = {
        let zero = 0.0f64.to_bits() as i64;
        let one = 1.0f64.to_bits() as i64;
        let coords = Tag::LongArray(vec![zero, one]);
        Tag::Compound(Compound::from([
            ("canonical".into(), Tag::Byte(0)),
            ("x".into(), coords.clone()),
            ("y".into(), coords.clone()),
            ("z".into(), coords.clone()),
            ("occupied".into(), Tag::ByteArray(vec![0])),
            ("cube_axes".into(), Tag::Byte(0)),
            ("discrete_min".into(), Tag::IntArray(vec![0; 3])),
            ("discrete_max".into(), Tag::IntArray(vec![0; 3])),
            ("cube".into(), Tag::Byte(0)),
            ("outline".into(), Tag::List(vec![])),
            ("interaction".into(), Tag::List(vec![])),
        ]))
    };
    let collision = Tag::Compound(Compound::from([
        ("DataVersion".into(), Tag::Int(horizon_world::DATA_VERSION)),
        ("states".into(), state_tags.clone()),
        ("shapes".into(), Tag::List(vec![empty.clone()])),
        (
            "cached_shapes".into(),
            Tag::IntArray(vec![-1; states.len()]),
        ),
    ]));
    let bytes = write_named(
        &NamedTag {
            name: JavaString::default(),
            tag: collision,
        },
        Limits::tables(),
    )?;
    std::fs::write(dir.join("cached-collision.nbt"), bytes)?;

    // A per-block name table: `name -> flags/coefficients` for the block-property
    // and movement readers, which key on the block name rather than a state id.
    let block_names: Vec<&'static str> = {
        let mut seen: Vec<&str> = Vec::new();
        for state in states {
            if !seen.contains(&state.name) {
                seen.push(state.name);
            }
        }
        seen
    };

    // `block-properties.nbt`: a `blocks` compound of per-block flag bytes plus a
    // nested `occlusion` collision table.
    let mut blocks = BTreeMap::new();
    for name in &block_names {
        blocks.insert(
            (*name).into(),
            Tag::Byte(16), // can_occlude
        );
    }
    // The occlusion table's shapes point at the one empty shape (id 0), like
    // `occlusion.nbt`: a missing shape (`-1`) fails the face visibility read.
    let occlusion_table = Tag::Compound(Compound::from([
        ("DataVersion".into(), Tag::Int(horizon_world::DATA_VERSION)),
        ("states".into(), state_tags.clone()),
        ("shapes".into(), Tag::List(vec![empty.clone()])),
        ("cached_shapes".into(), Tag::IntArray(vec![0; states.len()])),
    ]));
    let block_properties = Tag::Compound(Compound::from([
        ("DataVersion".into(), Tag::Int(horizon_world::DATA_VERSION)),
        ("states".into(), state_tags.clone()),
        ("blocks".into(), Tag::Compound(blocks)),
        ("occlusion".into(), occlusion_table),
    ]));
    std::fs::write(
        dir.join("block-properties.nbt"),
        write_named(
            &NamedTag {
                name: JavaString::default(),
                tag: block_properties,
            },
            Limits::tables(),
        )?,
    )?;

    // `cached-support.nbt`: a `Kind` marker plus the collision-table fields.
    let support = Tag::Compound(Compound::from([
        ("DataVersion".into(), Tag::Int(horizon_world::DATA_VERSION)),
        ("states".into(), state_tags.clone()),
        ("Kind".into(), Tag::String("block_support".into())),
        ("shapes".into(), Tag::List(vec![empty.clone()])),
        ("cached_shapes".into(), Tag::IntArray(vec![-1; states.len()])),
    ]));
    std::fs::write(
        dir.join("cached-support.nbt"),
        write_named(
            &NamedTag {
                name: JavaString::default(),
                tag: support,
            },
            Limits::tables(),
        )?,
    )?;

    // `movement-properties.nbt`: a `blocks` compound of per-block movement
    // coefficients (floats the reader decodes from their bit patterns).
    let float = |n: f32| Tag::Float(n.to_bits());
    let mut movement_blocks = BTreeMap::new();
    for name in &block_names {
        movement_blocks.insert(
            (*name).into(),
            Tag::Compound(Compound::from([
                ("friction".into(), float(0.6)),
                ("speedFactor".into(), float(1.0)),
                ("jumpFactor".into(), float(1.0)),
                ("bounceRestitution".into(), float(0.0)),
                ("fallDistanceReduction".into(), float(0.0)),
                ("fenceGate".into(), Tag::Byte(0)),
            ])),
        );
    }
    let movement = Tag::Compound(Compound::from([
        ("DataVersion".into(), Tag::Int(horizon_world::DATA_VERSION)),
        ("states".into(), state_tags.clone()),
        ("blocks".into(), Tag::Compound(movement_blocks)),
    ]));
    std::fs::write(
        dir.join("movement-properties.nbt"),
        write_named(
            &NamedTag {
                name: JavaString::default(),
                tag: movement,
            },
            Limits::tables(),
        )?,
    )?;

    // `occlusion.nbt`: read as a collision table (a `shapes` list and
    // `cached_shapes` beside its `states`). The face visibility registry needs
    // a shape for every state, so each points at the one empty shape (id 0);
    // an empty shape draws no occluded face, which is what a stub block does.
    let occlusion = Tag::Compound(Compound::from([
        ("DataVersion".into(), Tag::Int(horizon_world::DATA_VERSION)),
        ("states".into(), state_tags.clone()),
        ("shapes".into(), Tag::List(vec![empty.clone()])),
        ("cached_shapes".into(), Tag::IntArray(vec![0; states.len()])),
    ]));
    std::fs::write(
        dir.join("occlusion.nbt"),
        write_named(
            &NamedTag {
                name: JavaString::default(),
                tag: occlusion,
            },
            Limits::tables(),
        )?,
    )?;
    Ok(())
}


/// 1.7.10 blocks in `Block`-registry order (Mojang's client order, minus air,
/// which the generator prepends), plus the three 1.7.10-only blocks that
/// reuse an existing model name.
const GENERATOR_1_7_10: [&str; 94] = [
    "minecraft:stone",
    "minecraft:grass_block",
    "minecraft:dirt",
    "minecraft:stone_bricks",
    "minecraft:mossy_stone_bricks",
    "minecraft:bedrock",
    "minecraft:sand",
    "minecraft:gravel",
    "minecraft:gold_ore",
    "minecraft:iron_ore",
    "minecraft:coal_ore",
    "minecraft:oak_log",
    "minecraft:oak_planks",
    "minecraft:spruce_log",
    "minecraft:spruce_planks",
    "minecraft:birch_log",
    "minecraft:birch_planks",
    "minecraft:jungle_log",
    "minecraft:jungle_planks",
    "minecraft:sandstone",
    "minecraft:note_block",
    "minecraft:wooden_slab",
    "minecraft:spruce_slab",
    "minecraft:birch_slab",
    "minecraft:jungle_slab",
    "minecraft:stained_hardened_clay",
    "minecraft:glass",
    "minecraft:stained_glass",
    "minecraft:lime_stained_glass",
    "minecraft:lapis_ore",
    "minecraft:lapis_block",
    "minecraft:dispenser",
    "minecraft:sandstone_stairs",
    "minecraft:dropper",
    "minecraft:sandstone_slab",
    "minecraft:stained_glass_pane",
    "minecraft:spruce_fence_gate",
    "minecraft:birch_fence_gate",
    "minecraft:jungle_fence_gate",
    "minecraft:red_sandstone",
    "minecraft:red_sandstone_stairs",
    "minecraft:gold_block",
    "minecraft:iron_block",
    "minecraft:double_stone_slab",
    "minecraft:double_wooden_slab",
    "minecraft:smooth_stone_slab",
    "minecraft:sandstone_slab2",
    "minecraft:red_sandstone_slab",
    "minecraft:purpur_block",
    "minecraft:purpur_pillar",
    "minecraft:purpur_stairs",
    "minecraft:purpur_slab",
    "minecraft:snow_block",
    "minecraft:carrots",
    "minecraft:potatoes",
    "minecraft:oak_fence_gate",
    "minecraft:spruce_fence",
    "minecraft:birch_fence",
    "minecraft:jungle_fence",
    "minecraft:pumpkin",
    "minecraft:netherrack",
    "minecraft:soul_sand",
    "minecraft:glowstone",
    "minecraft:portal",
    "minecraft:lit_pumpkin",
    "minecraft:stained_glass_pane2",
    "minecraft:trapdoor",
    "minecraft:iron_trapdoor",
    "minecraft:open_trapdoor",
    "minecraft:iron_bars",
    "minecraft:brick_block",
    "minecraft:brick_stairs",
    "minecraft:stone_brick_stairs",
    "minecraft:mycelium",
    "minecraft:lily_pad",
    "minecraft:nether_brick",
    "minecraft:nether_brick_fence",
    "minecraft:nether_brick_stairs",
    "minecraft:enchanting_table",
    "minecraft:brewing_stand",
    "minecraft:cauldron",
    "minecraft:end_portal_frame",
    "minecraft:end_stone",
    "minecraft:dragon_egg",
    "minecraft:redstone_lamp",
    "minecraft:dropper2",
    "minecraft:snow_layer",
    "minecraft:ice",
    "minecraft:packed_ice",
    "minecraft:fire",
    "minecraft:water",
    "minecraft:flowing_water",
    "minecraft:lava",
    "minecraft:flowing_lava",
];

/// `Named::resolve` blocks the 1.7.10 list lacks: the generator appends the
/// missing ones so a stub registry carries every block vanilla code names.
const MISSING_NAMED: [&str; 119] = [

    "minecraft:oak_leaves",
    "minecraft:cave_air",
    "minecraft:void_air",
    "minecraft:cobblestone",
    "minecraft:obsidian",
    "minecraft:basalt",
    "minecraft:soul_soil",
    "minecraft:blue_ice",
    "minecraft:frosted_ice",
    "minecraft:snow",
    "minecraft:powder_snow",
    "minecraft:podzol",
    "minecraft:farmland",
    "minecraft:dirt_path",
    "minecraft:mud",
    "minecraft:clay",
    "minecraft:sponge",
    "minecraft:wet_sponge",
    "minecraft:soul_fire",
    "minecraft:redstone_wire",
    "minecraft:comparator",
    "minecraft:repeater",
    "minecraft:redstone_torch",
    "minecraft:redstone_wall_torch",
    "minecraft:redstone_block",
    "minecraft:observer",
    "minecraft:piston",
    "minecraft:sticky_piston",
    "minecraft:piston_head",
    "minecraft:moving_piston",
    "minecraft:tnt",
    "minecraft:magma_block",
    "minecraft:bubble_column",
    "minecraft:kelp",
    "minecraft:kelp_plant",
    "minecraft:seagrass",
    "minecraft:tall_seagrass",
    "minecraft:cactus",
    "minecraft:cactus_flower",
    "minecraft:sugar_cane",
    "minecraft:bamboo",
    "minecraft:bamboo_sapling",
    "minecraft:scaffolding",
    "minecraft:melon",
    "minecraft:carved_pumpkin",
    "minecraft:jack_o_lantern",
    "minecraft:barrier",
    "minecraft:cake",
    "minecraft:flower_pot",
    "minecraft:water_cauldron",
    "minecraft:lava_cauldron",
    "minecraft:powder_snow_cauldron",
    "minecraft:tripwire",
    "minecraft:tripwire_hook",
    "minecraft:slime_block",
    "minecraft:honey_block",
    "minecraft:hopper",
    "minecraft:chorus_plant",
    "minecraft:chorus_flower",
    "minecraft:vine",
    "minecraft:small_dripleaf",
    "minecraft:big_dripleaf_stem",
    "minecraft:pointed_dripstone",
    "minecraft:ladder",
    "minecraft:sweet_berry_bush",
    "minecraft:torchflower",
    "minecraft:pitcher_plant",
    "minecraft:pitcher_crop",
    "minecraft:short_grass",
    "minecraft:tall_grass",
    "minecraft:fern",
    "minecraft:large_fern",
    "minecraft:dead_bush",
    "minecraft:soul_campfire",
    "minecraft:campfire",
    "minecraft:light",
    "minecraft:sculk_sensor",
    "minecraft:calibrated_sculk_sensor",
    "minecraft:sculk_shrieker",
    "minecraft:sculk_catalyst",
    "minecraft:sculk",
    "minecraft:sculk_vein",
    "minecraft:lectern",
    "minecraft:target",
    "minecraft:daylight_detector",
    "minecraft:lever",
    "minecraft:beehive",
    "minecraft:bee_nest",
    "minecraft:composter",
    "minecraft:respawn_anchor",
    "minecraft:crafter",
    "minecraft:copper_bulb",
    "minecraft:glow_lichen",
    "minecraft:hanging_roots",
    "minecraft:mangrove_roots",
    "minecraft:big_dripleaf",
    "minecraft:nether_portal",
    "minecraft:chain_command_block",
    "minecraft:frogspawn",
    "minecraft:turtle_egg",
    "minecraft:sniffer_egg",
    "minecraft:sea_pickle",
    "minecraft:coarse_dirt",
    "minecraft:rooted_dirt",
    "minecraft:crimson_nylium",
    "minecraft:warped_nylium",
    "minecraft:bricks",
    "minecraft:oak_stairs",
    "minecraft:stone_slab",
    "minecraft:anvil",
    "minecraft:torch",
    "minecraft:lantern",
    "minecraft:oak_fence",
    "minecraft:oak_fence_gate",
    "minecraft:iron_bars",
    "minecraft:cobweb",
    "minecraft:grindstone",
    "minecraft:ladder",
    "minecraft:amethyst_cluster"
];