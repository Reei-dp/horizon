# План разработки: LoliClient — клиент MC 1.7.10 с модами

## Context

LoliClient — форк [horizon-rust/horizon](https://github.com/horizon-rust/horizon) (Minecraft: Java Edition 26.3
на Rust/wgpu, «ваниль — спецификация»). Цель — **свой клиент для 1.7.10** и перенос пака **LoliSkyDuo**.

Решения:
- Порт движка на 1.7.10 (трек B), не Java-инстанс.
- **Чистый Rust**: JVM в рантайме нет, Java-мост не нужен.
- Моды **переписываются на Rust** (нативные `.hmod`), чтобы работали быстро.
- Приоритет — паритет с ванильным 1.7.10.

Пак лежит на Windows-машине: `C:\Users\PC\LoliSkyDuo-client` (ssh `win` = pc@192.168.1.4,
DESKTOP-14N5CTT, default shell cmd). Сервер — `LoliSkyDuo-server` там же, `79.111.15.24:25565`.

## Что за пак (инвентаризация)

- **Forge 7.99.40.1614 / MC 1.7.10**, Java 25 + LWJGL3ify + OptiFine (твики в `latest.log`).
- **~90 модов** в `client/mods/` (+ `mods/1.7.10/` — Baubles, CodeChickenLib, bspkrsCore).
- **Своё**: семейство `Loli*` (13 jar), HookLib/XHookLoader (керномоды `loliland.forge.hooks`),
  AssetManager, RecipeProbe, guides, wiki, HUDIntegration, LanguagePatcher, EventHelper, ContainerWarden,
  personalization (wings/pets/masks), chat-стикеры, шрифты Ubuntu.
- **Сторонние крупняки**: Thaumcraft 4.2.3.5 (+ThaumicTinkerer, Thaumcraft4Tweaks, thaumcraftneiplugin),
  TConstruct 1.8.8 (+ExtraTiC, Mantle), AE2 rv3-beta-6, Botania, BloodMagic (+BloodArsenal), IC2 2.2.827,
  Forestry (+Gendustry, MagicBees), Binnie, ForbiddenMagic, Tainted Magic, Avaritia, ExtraUtilities,
  CoFH/Thermal, Draconic Evolution, RedPower, Witchery*.
- **QoL/клиент**: NEI (GTNH-сборка), Waila, JourneyMap, InventoryTweaks, MouseTweaks, ItemPhysicLite,
  FastInventories, ArmorStatusHUD, tcinventoryscan, Treecapitator.
- **Скрипты/квесты**: CraftTweaker, ModTweaker2, MCTags, IC2Tweaker; BetterQuesting (+`questdump/*.json`).
- **Перф**: spark, MinecraftPerformancePrimitives.
- **Ассеты**: `lolimod-resources/` (chat smiles/stickers, fonts/Ubuntu, personalization-модели),
  `lang/assets/` (21 перевод мода: alfheim, Automagy, avaritia, betterquesting, bloodarsenal, botania,
  dragonsradiomod, forbidden, Gadomancy, gendustry, magicbees, taintedmagic, thaumicdyes,
  ThaumicExploration, ThaumicHorizons, Witchery, WitchingGadgets, ztones, …), `assets/objects` (Mojang),
  `resourcepacks/` и `shaderpacks/` — пусты.
- Свой Swing-лаунчер `launcher.jar` (ник/сервер/память → «Играть»).

\* часть модов имеет `lang/`, но не видит своего jar в `mods/` — точный список даст инвентаризация (шаг 0).

## Шаг 0. Инвентаризация пака через port-pack (день)

Прогнать `horizon-port-pack check PACK` (или launcher «Import modpack») по `LoliSkyDuo-client`:
import → inventory → classify. На выходе — по каждому моду: класс (content/library/integration/
client-ui/performance/server-only) и тир (data/logic/machines/deep/client). Это реальный список портов
и оценка объёма. Пайплайн уже парсит паки 1.7.10 (`horizon-port-pack/src/import.rs`,
`jar.rs` знает Forge 1.7.10).

**Зачем первым:** определяет фазу 6 целиком; дёшево; не требует движка.

## Шаг 1. Ре-пин + экспорты 1.7.10 (неделя+)

- `research-lock.json` + `crates/horizon-core/src/version.rs` → 1.7.10 (протокол 5, world data ~121,
  Java 8). `tools/version_port.py prepare 1.7.10` + `diff 26.3 1.7.10` → ранжированный отчёт.
- **Свои Java-экспорты** вместо датагена (у 1.7.10 его нет): факты блоков/предметов, рецепты, loot,
  blockstates, модели — в `mods/horizon/src/test/java/.../parity/`. `horizon-prepare` собирает
  `.local/horizon-client/1.7.10`.

## Шаг 2. Протокол 1.7.10 + чанки (недели)

- Адаптер `v1_7_10` в `crates/horizon-protocol/src/adapter/` (по образцу `v1_20_2_ids.rs`): старые
  чанки id/metadata, предметы id+meta+NBT, старая metadata сущностей, старый handshake.
- Кодек чанков 1.7.10 (секции не паллеттированы).
- Проверка: `protocol_probe` против `79.111.15.24:25565`.
- **Первый визуальный рубеж:** свой сервер виден в Rust-клиенте.

## Шаг 3. Worldgen 1.7.10 (недели)

Перт-генератор 1.7.10 вместо density functions; паритет с декомпилом (Vineflower по 1.7.10-джару).
Самый большой одиночный rewrite (`crates/horizon-world/src/worldgen/`).

## Шаг 4. Семантика геймплея (недели+)

Бой 1.7.10 (нет кулдауна/sweep, другой knockback), движение/прыжок, старые GUI (инвентарь, ànvil,
зачарывание, зельеварение), старая звуковая система, нюансы редстона. Parity-harness'ы против 1.7.10.
→ **После этого играбельна ваниль 1.7.10 на движке Horizon.**

## Шаг 5. Маппинг Forge 1.7.10 → Horizon hooks (дни)

Заметка маппинга: события/`TileEntity`/GUI/`ItemStack`-meta модели 1.7.10 Forge → хуки `mod_api`
( hooked-каталог в `crates/horizon-mod-vocab/src/hooks/`, таблица `docs/modding/src/reference/fml-loader-apis.md`
— там NeoForge 26.3; нужна своя для 1.7.10). HookLib/XHookLoader — свой керномод, маппится на те же хуки.

## Шаг 6. Порты модов — по волнам

| Волна | Что | Почему так |
|---|---|---|
| **1. Своё** | HookLib/LoliHooks → `mod_api`; LoliMod, LoliUtility, LoliWeCUI; personalization (wings/pets/masks), chat-стикеры, шрифты | Свой код, знают его; задаёт форму API для остальных |
| **2. QoL/клиент** | NEI, Waila, JourneyMap, InventoryTweaks, MouseTweaks, ItemPhysicLite, FastInventories, ArmorStatusHUD, tcinventoryscan, Treecapitator | Дёшевы (частично carry-over/легкий port), сразу дают комфорт |
| **3. Библиотеки** | Mantle, CodeChickenLib/Lib, bdlib, BrandonsCore, GeckoLib, WanionLib, CreativeCore, MMLib, msw, bspkrsCore, Baubles, DecorativeAPI, EventHelper | Картатся в свои код-пути или нативные моды; нужны для 4-й |
| **4. Big content** | AE2, Thaumcraft (+аддоны), TConstruct (+ExtraTiC), Botania, BloodMagic (+BloodArsenal), IC2, Forestry (+Gendustry, MagicBees), Binnie, ForbiddenMagic, Tainted Magic, Avaritia, ExtraUtilities, CoFH/Thermal, Draconic Evolution, RedPower, Witchery | Глубокая логика — agent-port, основная масса работы |
| **5. Скрипты/квесты** | CraftTweaker, ModTweaker2, MCTags, IC2Tweaker; BetterQuesting (+`questdump`) | CraftTweaker — целый скриптовый движок, оценить отдельно; квесты — данные + движок |
| **Carry-over** | Ассеты/текстуры/языки (`lang/assets/*`, `resourcepacks/`) через port-pack carry-over | Данные, не логика |

Каждый мод: carry-over (данные) и/или agent-port (логика → Rust-крейт), harness против Java-оригинала
(`tools/mod_port_harness.py`).

## Шаг 7. Parity-корпус 1.7.10

Harness'ы `tools/test_*_parity.py` против декомпила 1.7.10, `tools/parity.py`, отчёт покрытия
(`docs/status.md`). Корпус меньше 26.3-шного (нет датафиксов/компонентов).

## Риски и открытые вопросы

- **Какая сборка точно** — LoliSkyDuo (этот пак) или другая? План написан под LoliSkyDuo.
- **CraftTweaker/ModTweaker2** — port скриптового движка или свой путь (KubeJS-подобный)? Решить в шаге 5.
- **Лаунчер**: свой Swing `launcher.jar` vs Horizon GPUI-лаунчер. Для нативных модов и port-pack нужен
  Horizon-лаунчер (компиляция rustc на машине игрока); Swing-лаунчер остаётся для Java-игры.
- **Сохранения 1.7.10** — нижние datafix-фиксеры или старт с новых миров.
- **SRG/mcp-имена** 1.7.10-классов ломают name-based classify в port-pack — нужна мапа mcp-имён.
- **Моды с lang без jar** (Witchery, Gadomancy, alfheim…) — уточнить в шаге 0.

## Верификация

- `python3 tools/version_port.py diff 26.3 1.7.10` — отчёт расхождений.
- `python3 tools/parity.py <harness>` — паритет против декомпила 1.7.10.
- `cargo run -p horizon-protocol --example protocol_probe -- 79.111.15.24:25565 20` — свой сервер.
- `target/fast/horizon-ctl launch --world W --offscreen --wait` + `screenshot` — сравнение с ванильным 1.7.10.
- `cargo run -p horizon-port-pack-cli -- check PACK` — инвентарь/классификация пака.
- `cargo horizon-mod run` — запуск нативного мода в игре.