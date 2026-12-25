# Changelog

## v1.3.2 — Complete Race Localization & Menu Details

This release completes the race localization set across all supported languages and makes race, Guild, stat, and Guide details visible in the menus.

### Added
- **Complete race localization** — Added `BREEZEBORN`, `CREAKINGBORN`, and `PALEBLOOM` descriptions and passive skills to all 13 language files.
- **Localized stat descriptions** — Stat cards now show the localized explanation for each stat.
- **Race descriptions in the UI** — Race entries now display their localized description before passive skills and combat bonuses.
- **Guide detail coverage** — Guide pages continue to use localized explanations for grinding, Stat Points, fragments, races, Guilds, classes, and leaderboard features.

### Changed
- **Guild lore layout** — Guild cards now separate permanent stat bonuses, Guild descriptions, and abilities so `SULFUR_ORDER` is shown consistently with the rest of the Guild data.
- **Version metadata** — Maven, Gradle, and `plugin.yml` now report version `1.3.2`.

## v1.3.1 — Guild Menu, Localization & Progress UI

This release refines the Guild interface, improves localized descriptions, and updates the progress bar while preserving familiar English names for common stats and menu items.

### Added
- **Guild menu resource** — Renamed the canonical menu resource from `menu/Clan.yml` to `menu/Guild.yml`.
- **Guild menu migration** — Existing customized `menu/Clan.yml` files are copied to `menu/Guild.yml` automatically when the new file does not exist.
- **Guild detail lore** — Guild entries now show rarity, chance, stat bonuses, description lines, and ability/passive lines.
- **Sulfur Order details** — Added description and ability lore for `SULFUR_ORDER`, including Damage +3%, Health +3%, Defense +2%, and Potion Healing +2%.
- **Localized Guide lore** — Guide explanations for leveling, Stat Points, fragments, races, Guilds, classes, and the leaderboard now use language files.

### Changed
- **Progress bar** — The Main menu progress bar now appears at the bottom of the profile lore and uses fourteen Unicode `▛` segments with separate active and inactive colors.
- **Localization fallback** — English locale values are loaded as the base, then the selected language overrides available keys without leaving missing text blank.
- **Common names remain English** — Common stat names such as `Power`, `Defense`, `Health`, `Alchemy`, `Fighting`, and `Archery`, along with common menu/item names, remain in English. Explanations, descriptions, lore, and system messages can still be translated.
- **Version metadata** — Maven, Gradle, and `plugin.yml` now report version `1.3.1`.

### Compatibility
- Existing `Clan.yml` menu customizations are preserved during the first startup after upgrading.
- Legacy Clan commands, placeholders, and internal compatibility paths remain available.
- The plugin remains compiled for Java 21 and Paper API 1.21.1.

## v1.3.0 — Cross-Version Grinding, Races & Guilds

This release expands the grinding system and adds new identities while keeping the plugin compiled against the Paper 1.21.1 API for broad server compatibility.

### v1.2.2 → v1.3.0

| Area | v1.2.2 | v1.3.0 |
| :-- | :-- | :-- |
| Grinding | Existing activity and mob/block EXP sources | Expanded source tables, including newer sulfur/cinnabar/Sulfur Cube identifiers |
| Version support | Existing 1.21.x compatibility | Newer content is optional; unknown names are ignored instead of breaking older servers |
| Races | 14 races | 19 races, adding `SULFURKIN`, `BOGWITCH`, `BREEZEBORN`, `CREAKINGBORN`, and `PALEBLOOM` |
| Clan identity | 14 clans and `/clan` as the public command | 15 guilds, `/guild` as the primary command, with `/clan` retained as a legacy alias |
| Skills | Existing race and clan effects | Five new race/guild identities with separate configuration values and distinct combat skills |
| Build | `OrbitSkills-1.2.2.jar` | `OrbitSkills-1.3.0.jar` |

### Added
- **Cross-version grinding entries** — Grinding is not limited to mob kills. It covers mob kills, player kills, mining, woodcutting, farming, digging, fishing, combat damage, archery, brewing, enchanting, smelting, breeding, taming, shearing, honey harvesting, advancements, and raid wins.
- **New mob EXP sources** — Added `CREAKING` for Pale Garden and retained `BOGGED` and `BREEZE` entries for newer 1.21 content. Unknown entity names are ignored on older servers.
- **Pale Garden material EXP sources** — Added configurable values for Pale Oak logs/wood, Pale Moss, Pale Hanging Moss, Resin blocks and variants, Resin Clumps, and Eyeblossom. Older servers simply never produce names they do not know.
- **Sulfur-related EXP sources** — Added configurable entries for sulfur, cinnabar, and Sulfur Cube-related identifiers, including slabs, stairs, walls, bricks, polished variants, spikes, and chiseled blocks.
- **`SULFURKIN` race** — A new sulfur-themed race with its own configured passive and combat effects.
- **Four mob-inspired races** — Added Bogged, Breeze, Creaking, and Pale Garden identities with separate stats and combat skills.
- **`SULFUR_ORDER` guild** — A new guild identity with separate configured bonuses and defensive/offensive effects.
- **Unique identity skills** — Sulfurkin and Sulfur Order use distinct skill logic rather than sharing a generic effect with an existing race or guild.
- **`/guild` command** — Added as the primary player-facing guild command.

### New Race Details

Only races introduced in v1.3.0 are detailed here. Stat modifiers are relative percentage bonuses from `source/Races.yml`; combat values are configurable under `race-effects`.

| Race | Rarity | Stats | Skills |
| :-- | :-- | :-- | :-- |
| `SULFURKIN` | Mythic | Damage +12%, Health +8%, Defense +4% | Sulfur Eruption adds melee damage, deals configurable splash damage, applies Slowness, and has a 9-second cooldown |
| `BOGWITCH` | Mythic | Damage +6%, Health +4%, Defense +2%, Archery +12% | Toxic Arrow adds 3 ranged damage, applies Poison for 70 ticks, and has a 6.5-second cooldown |
| `BREEZEBORN` | Mythic | Damage +8%, Health -2%, Defense +4%, Archery +4% | Gust Strike adds 2.5 melee damage, launches the target, grants Speed II, and has a 7-second cooldown |
| `CREAKINGBORN` | Mythic | Damage +5%, Health +10%, Defense +10% | Creaking Guard reduces incoming damage by 28%, blinds the attacker for 35 ticks, and has a 7-second cooldown |
| `PALEBLOOM` | Epic | Damage +3%, Health +5%, Defense +3%, Alchemy +10% | Eyeblossom Mark adds 2 melee damage, applies Glowing and Weakness for 55 ticks, and restores 4% of final damage as health |

The normal stat system remains separate from race modifiers: at the default endgame allocation, Archery targets 105 raw damage, Fighting 120, Power 130, Defense reaches a 40% effective cap, and Health/Alchemy follow their configured curves. Race percentages are layered on top of those configured values.

### New Guild Details

`SULFUR_ORDER` is a Mythic guild with `damage-percent: +3%`, `health-percent: +3%`, `defense-percent: +2%`, and `alchemy-percent: +2%`. Its **Sulfur Order Pulse** adds 3 bonus melee damage, hits nearby enemies within 4 blocks for 1.5 splash damage, applies Weakness II for 55 ticks, and has a 12-second cooldown. The values are configurable under `clan-effects.sulfur-order-*`.

### Changed
- **Guild terminology** — Help text, command usage, and tab completion now use guild terminology. Internal legacy names such as `ClanService`, `Clans.yml`, and clan placeholders remain available for compatibility.
- **Version metadata** — Maven, Gradle, and `plugin.yml` now report version `1.3.0`.
- **API compatibility** — New effects use enums available in the 1.21.1 compile API, while newer game content is resolved by configurable names at runtime.

### Compatibility
- The plugin remains compiled for Java 21 and Paper API 1.21.1.
- `/clan` and legacy `/os ... clan` forms continue to work.
- Existing configuration values are preserved by additive YAML updates.

## v1.2.2 — Heart Display Compatibility

### Fixed
- **Phantom hit when equipping or removing armor that carries max health** — A locked heart bar draws current health divided by max health. Armor with a max-health bonus raises the divisor and leaves current health untouched, so the value the client is told to draw falls even though nothing hurt the player — and a falling health value is the only thing the client needs to play the hurt flash. That is why it fired in creative, where damage is impossible. Health now keeps the same share of the bar across the change, so there is no fall to react to. Set `settings.health-display-keep-ratio` to `false` to go back to armor visibly lowering your filled hearts.
- **Alchemy healing barely doing anything at high Alchemy** — The bonus was worked out from Minecraft's own heal amount, which for food regeneration is a single point, so even a maxed build added well under one heart. Healing now scales off max health instead, and applies to food as well as potions, so the reward is the same share of the bar whether the player has 100 HP or 4000. `stats.alchemy.max-health-heal-per-100-percent` moves from `0.45` to `4.0`; servers still on the old default are migrated, customised values are left alone.
- **Alchemy healing shrinking the vanilla heal** — The bonus is calculated in RPG health while the amount Minecraft passes in is already in Minecraft's own scale, but both were converted down together, so every potion and food heal returned less than it should have. Only the bonus is converted now.
- **Phantom hit and wrong hearts whenever a stat changed** — Max health was rewritten from scratch on every stat refresh, even when nothing about the player's health had changed. Each rewrite briefly dropped max health before restoring it, which the client draws as a hit, and it also erased max-health contributions from other plugins. OrbitSkills now adds only its own share as a named modifier and leaves it alone when the value has not moved, so an unchanged stat sends nothing at all.
- **Extra hearts on non-Paper software** — On forks such as UniverseSpigot, getting hit could briefly draw a long row of hearts instead of the fixed 10-heart row before snapping back. The heart bar lock is now re-applied after damage, healing, respawn, world change, and join, so the display stays at the configured size.
- **Extra hearts from armor and armor enchants** — Equipping, swapping, damaging, or breaking armor resends the player's health, which dropped the heart bar lock on the same forks. Armor changes, durability loss, and item breaks now refresh the lock. Health Boost and Absorption are covered too, since both change max health directly.
- **Phantom hit when equipping or removing armor** — The client plays the hurt flash and sound whenever a health packet reports less health than it is currently drawing; it never checks whether damage actually happened, which is why the effect fired even in creative. Refreshing the heart bar was sending two health packets where one was needed, and the extra one landed mid-change as a dip. The refresh now sends a single packet, and the periodic safety net skips players whose bar is already locked instead of resending to everyone.
- **Phantom hit effect when healing, gaining health, or eating** — Same cause as the armor case above: an extra health packet reporting a momentary dip. Alchemy healing showed it most clearly, since it raises health the most at once, and eating was affected because a health packet carries food and saturation as well.
- **Heart bar showing values one step behind** — Damage and healing events fire before the server applies their result, so refreshing during the event sent the health the player had a moment ago. Refreshes now run on the following tick, when the real values are settled.
- **Clan skills never firing** — Effects were matched against the player's race only, so the eleven clan-only skills (Assassin, Shadow, Phoenix, Plague, Oni, Stormcaller, Raikage, Blazefury, Wardenborn, Astral, Necromancer) could never trigger, and the defensive Celestial, Aether, and Voidwalker effects were unreachable as well. Race and guild clan are now both checked.
- **Clan skills ignoring the clan module** — Clan effects were gated behind `modules.race`, so disabling races also disabled every clan skill while leaving race skills gated correctly. Each identity now respects its own module toggle.
- **Actionbar notices being wiped instantly** — The persistent HP/EXP bar rewrites every second, which was fast enough to erase a notice before it could be read. Alchemy heal, EXP gain, Shadow Thunder, and Necromancer messages now hold the slot for a moment before the bar returns.

### Added
- **MythicMobs support** — Custom mobs can now be worth their own EXP instead of whatever their base entity is worth, so a scripted boss built on a zombie no longer pays out like a zombie. Set each mob by its internal name under `exp-sources.mob-kill.mythic` in `source/Grinding.yml`. Mobs left unlisted keep the vanilla amount.
- **`exp-sources.mob-kill.mythic-exp-percent-per-level`** — Extra EXP per MythicMobs level, so a high-level mob is worth more than a low-level one of the same kind without needing its own entry. Defaults to `0` (off).
- **MMOItems support** — MMOItems weapons are now scored by the type their author gave them rather than by material. A custom staff or dagger built on a stick used to read as an empty hand and score as an unarmed Power hit; it now counts as the weapon it is. The mapping lives in `hooks.MMOItems.weapon-stats` and covers the common types out of the box.
- **`hooks.MythicMobs.enabled` / `hooks.MMOItems.enabled`** — Turn either integration off without uninstalling anything.
- **`settings.health-display-keep-ratio`** — Keeps the heart bar still when something changes max health. Defaults to `true`. Set `false` if you would rather armor visibly lower your filled hearts.
- **`settings.actionbar-notice-ms`** — How long a one-off actionbar notice holds the slot before the persistent HP/EXP bar resumes. Defaults to `2500`. Set `0` to restore the old behaviour where notices are overwritten immediately.
- **`settings.health-display-scaling`** — Turns the fixed heart bar on or off. Set it to `false` when another plugin already controls the heart display.
- **`settings.health-display-hearts`** — Number of hearts the locked bar shows. Defaults to `20.0`, the vanilla row. Accepted range is 2 to 40.
- **`settings.health-display-refresh-ticks`** — How often the lock is re-applied, in ticks. Defaults to `40` (2 seconds). Set `0` to disable the repeating refresh, or raise it to refresh less often.

### Notes
- MythicMobs and MMOItems support is optional and adds no dependency to the plugin. Each one is used only when that plugin is installed, and OrbitSkills keeps its own stats and leveling either way — no stat values are read from either plugin, only which mob or item something is.
- Paper servers are unaffected in behaviour; the refresh only re-applies the existing heart scale.
- Armor tracking uses Paper's `PlayerArmorChangeEvent`. On server software without it, the listener is skipped safely and the repeating refresh keeps the heart bar correct.
- Missing keys are added automatically on update, and existing customized values are preserved.

## v1.2.1 — Progression & Balance Overhaul

### Added
- **Food-based Alchemy healing** — Alchemy now boosts healing from full-hunger regeneration in addition to instant-heal potions. Food healing efficiency is configurable through `stats.alchemy.food-heal-efficiency-percent`.
- **Emergency Alchemy regeneration** — Taking damage at low health can trigger tiered Regeneration with configurable health thresholds, duration, amplifier, and cooldown.
- **Progressive SP rewards** — SP gained per level now increases gradually. With the default curve, players gain about 50 SP in early levels, 100 SP around level 50, and 150 SP at level 100.
- **Per-stat damage targets** — Archery, Fighting, and Power now have independent `raw-damage-per-100-percent` values for clearer combat specialization.
- **Expanded Fighting tool support** — Fighting applies to swords, axes, pickaxes, shovels, hoes, maces, tridents, and shears. Power remains focused on unarmed and non-tool attacks.
- **Placeholder aliases** — Added common stat aliases including `fight`, `fighting_point`, `archery_point`, `health_point`, `defense_point`, and `alchemy_point`.

### Changed
- **Level cap redesigned** — The default maximum level changed from 1,000 to 100 so every level is more meaningful and easier to understand.
- **Total SP redesigned** — The default total SP changed from 100,000 to 10,000. Stat strength remains equivalent because all per-point values were rescaled accordingly.
- **Balanced SP milestone** — An even endgame allocation is about 1,667 SP per stat, equal to approximately 100% base stat power before class, race, and clan bonuses.
- **Long-term EXP curve** — Reaching level 100 now requires approximately 30 million total EXP. Early levels remain accessible while late levels become progressively more demanding.
- **Default combat balance** — At an even rank-F allocation, Fighting targets about 120 damage, Archery 105 damage, Power 130 damage, and Defense is capped at 40% reduction before external systems.
- **Health progression** — Health grows strongly before its main milestone, then continues at 20% overflow efficiency instead of stopping completely.
- **Soft-cap scaling** — Damage stats use 25% overflow efficiency, Health 20%, Defense 15%, and Alchemy 12%, allowing specialist builds without unrestricted linear scaling.
- **Config formatting** — Inline YAML maps were expanded into consistent readable sections.
- **Enchant compatibility preserved** — OrbitSkills adds its RPG damage on top of the existing Paper damage pipeline without limiting vanilla or custom enchant levels.

### Fixed
- **Stat bonuses returning zero** — Restored required `stats.*` defaults so damage, healing, Defense, and related placeholders calculate correctly.
- **Fighting placeholder returning zero** — `%orbitskills_fight%` now resolves correctly instead of falling through to `0`.
- **Health using outdated fallback values** — Health now reads the current configured curve rather than legacy defaults that produced unexpectedly low values.
- **Defense reaching 100% too early** — Removed the old effective scaling where roughly 1,000 points could already display maximum Defense.
- **Config values overwritten at startup** — Removed runtime balance code that replaced customized server values whenever the plugin started.
- **Unsafe legacy migration logic** — Removed duplicated and misplaced balance migrations from YAML merge helpers.
- **EXP migration not being saved** — Level-curve migrations now save correctly to `level.yml`.
- **Race/Clan migration side effects** — YAML merging is now strictly additive and no longer executes unrelated balance changes.

### Configuration and Migration
- `settings.balance-version` is now `51`.
- `settings.max-level` defaults to `100`.
- `settings.max-total-stat-points` defaults to `10000`.
- `settings.stat-point-curve-linear-weight` controls progressive SP distribution.
- `level.yml` uses EXP balance version `12`, power `1.5`, and multiplier `759.2195` by default.
- Missing YAML keys are added automatically.
- Existing customized values are preserved.
- Exact previous default values are migrated safely to the new balance.
- Existing player totals above the new SP cap are normalized by the player-data safety logic.

### Technical
- Removed obsolete `applyRuntimeDefaults`, `runtimeStat`, and legacy `migrateBalanceConfig` code.
- Simplified YAML merging to additive-only behavior.
- Cleaned duplicate migration helpers and unused imports.
- Verified Java 21/Paper 1.21.1 compilation with Maven.

## v1.2.0

**BBCode for forum post:**

```
[HEADING=2]v1.2.0[/HEADING]

[HEADING=3][COLOR=#4CAF50]Added[/COLOR][/HEADING]
[LIST]
[*][B]Priority system[/B] — Items now have a [ICODE]priority[/ICODE] field. Filler defaults to [ICODE]0[/ICODE], items to [ICODE]1[/ICODE]. Higher priority always wins. Customizable per item.
[*][B]Open Command[/B] — Menu items support [ICODE]open-command[/ICODE]. Clicking runs any player command. Example: [ICODE]open-command: "race"[/ICODE], [ICODE]open-command: "warp pvp"[/ICODE], [ICODE]open-command: "os class"[/ICODE].
[*][B]Show/Hide items[/B] — [ICODE]visible: true/false[/ICODE] to fully hide items. [ICODE]module: race|clan|class|stats[/ICODE] auto-hides items when the module is disabled ([ICODE]/os disable race[/ICODE]).
[*][B]Filler slot ranges[/B] — [ICODE]slots[/ICODE] in filler now supports ranges: [ICODE]["0-8", 17, "27-35"][/ICODE].
[/LIST]

[HEADING=3][COLOR=#F44336]Fixed[/COLOR][/HEADING]
[LIST]
[*][B]Enchantment glint not showing on MC 1.20.5+[/B] — Replaced [ICODE]enchanted: true[/ICODE] with [ICODE]enchantment_glint_override: true[/ICODE]. Automatic fallback for older versions.
[*][B]Menu items could not be moved to different slots[/B] — All positions are now config-driven: [ICODE]entry-slots[/ICODE], [ICODE]level-slots[/ICODE], [ICODE]minus-slots[/ICODE], [ICODE]plus-slots[/ICODE], [ICODE]prev-slot[/ICODE], [ICODE]next-slot[/ICODE], [ICODE]back-slot[/ICODE], [ICODE]current-slot[/ICODE], [ICODE]info-slot[/ICODE], [ICODE]progress-slot[/ICODE]. Editable via [ICODE]menu/*.yml[/ICODE].
[*][B]Deleted items appeared as stone[/B] — Removed or hidden items now fully disappear instead of showing as stone blocks.
[*][B]Filler format was inconsistent[/B] — Filler now uses the same expanded format as other items.
[/LIST]

---

[HEADING=2]v1.1.0[/HEADING]
[LIST]
[*]Leveling system with configurable EXP sources
[*]StatsPoint system (Archery, Fighting, Power, Defense, Health, Alchemy)
[*]Race reroll with weighted rarity and Mythic pity
[*]Clan/guild stat bonuses
[*]Stats Class reroll from F to SSS
[*]GUI menus (levels, stats, races, classes, guide, leaderboard)
[*]PlaceholderAPI support
[*]Additive YAML updates (merge missing keys)
[/LIST]
```

---

## v1.2.0

### Added
- **Priority system** — Items now have a `priority` field. Filler defaults to `0`, items to `1`. Higher priority always wins. Customizable per item.
- **Open Command** — Menu items support `open-command`. Clicking runs any player command. Example: `open-command: "race"`, `open-command: "warp pvp"`, `open-command: "os class"`.
- **Show/Hide items** — `visible: true/false` to fully hide items. `module: race|clan|class|stats` auto-hides items when the module is disabled (`/os disable race`).
- **Filler slot ranges** — `slots` in filler now supports ranges: `["0-8", 17, "27-35"]`.

### Fixed
- **Enchantment glint not showing on MC 1.20.5+** — Replaced `enchanted: true` with `enchantment_glint_override: true`. Automatic fallback for older versions.
- **Menu items could not be moved to different slots** — All positions are now config-driven: `entry-slots`, `level-slots`, `minus-slots`, `plus-slots`, `prev-slot`, `next-slot`, `back-slot`, `current-slot`, `info-slot`, `progress-slot`. Editable via `menu/*.yml`.
- **Deleted items appeared as stone** — Removed or hidden items now fully disappear instead of showing as stone blocks.
- **Filler format was inconsistent** — Filler now uses the same expanded format as other items.

---

## v1.1.0
- Leveling system with configurable EXP sources
- StatsPoint system (Archery, Fighting, Power, Defense, Health, Alchemy)
- Race reroll with weighted rarity and Mythic pity
- Clan/guild stat bonuses
- Stats Class reroll from F to SSS
- GUI menus (levels, stats, races, classes, guide, leaderboard)
- PlaceholderAPI support
- Additive YAML updates (merge missing keys)
