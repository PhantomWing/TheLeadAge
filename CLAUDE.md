@~/Documents/Projects/Minecraft/MinecraftDeveloperPortal/.claude/profiles/architectury.md

# The Lead Age - `version/26.4`

**This file describes the `version/26.4` line**: Minecraft 26.4 and 26.4.1, Fabric and NeoForge.
One jar for 26.4 and 26.4.1 (a hotfix of 2026-12-17). It builds on 26.4.1 and asks only for what it was first built and checked with on 26.4, through the `*_min_version` properties.
Built with Architectury Loom without remapping (`loom-no-remap`): Minecraft 26.x ships unobfuscated, so there are no mappings and `shadowJar` is the shipped jar.

It belongs to whichever folder has this branch checked out - the main `TheLeadAge` folder or a worktree
under `TheLeadAge/.worktrees/`. A session started in a worktree also loads the main folder's CLAUDE.md,
which describes another line; for this folder, this file is the one that applies. Confirm with
`git branch --show-current`. `MinecraftDeveloperPortal/data/mods.json` lists every line of the mod.

A vanilla-friendly expansion that adds lead, a new metal resource. Mod ID `theleadage`. A
sister mod to The Silver Age.

## Tests

The game tests are split so that nothing version-specific reaches a test body: the test classes and
`GameTests` (one entry per test) are the same on every line, `GameTestRegistration` changes only
with registration, and `TestCompat` holds each call whose shape differs between versions.
Porting a test is its body plus its `GameTests` entry, copied as-is; see `verification.md`.

`scenarios/` holds the play scenarios the portal's Play scenarios check runs as a player. They are
plain JSON and copy across lines unchanged. `scenarios/server` holds those its Play scenarios on a server check
plays on the line's dedicated server, which `scenarios/server/<loader>/config` gives a `lead_water_range` of 2
against the client's 6, so the tint shows whose setting the client draws by.

The bodies are the same on every line, imports included: a mob a test spawns, an id and a trim are held in a `var`,
since their classes moved package or were renamed (1.21.2's trims, 1.21.11's mobs and `Identifier`), and every call
whose shape differs goes through `TestCompat`. A test of something a line doesn't have skips itself through
`TestCompat`: `nautilus_armor_fits_the_nautilus` and `lead_spear_is_a_spear` where `leadNautilusArmor()` and
`leadSpear()` are empty, before 1.21.11; `leaded_glass_shatters_only_under_a_player` where `shownAs` is, before 26.3,
whose `Level#destroyBlock` first reaches the glass's destroy hook with no breaker; and
`lead_knife_fallback_keeps_sword_properties` where Farmer's Delight is loaded. The gear tests take the spear and the
nautilus armour from `newerGear()`, empty before 1.21.11. `smith_pools_include_lead_trade` and
`armorers_buy_lead_in_rebalanced_worlds` ask `TestCompat` about the trades, listings in `VillagerTrades` up to 1.21.11
and trade sets from 26.1; the vein tests read the veins through `leadVeins` and their place in a chunk's generation
through `leadVeinsOutOfPlace`, a NoiseChunk's fillers up to 26.2 and the noise settings' material rule from 26.3; on
26.4 it builds the rule with a `ChunkTerrainBuilder`, as a chunk does, and reads the compiled rule out of it, and it
also asks whether the level's own `RandomState` has the veins bound. So the gametest folder, `TestCompat` aside, diffs
clean against every other line's.

`trimPalette` reads the armour's equipment asset here, since 26.3 moved the darker palette for lead trim on lead armour
into its `trim_overrides`. A mock player can be made at once from 26.3 (`entitiesLoadedAroundSpawn` returns true).
`textureDiffuseColor` reads 26.4's `CommonColors.TEXTURE_TINT_COLORS`, `reloaded` asks the reporter `hasAnyProblems`,
and `randomState` is `RandomState.createForTesting`. `drops` hands `Block.getDrops` no breaker and an empty tool,
`stainedGlassColor` asks `LeadedGlassDyes.colorOf`, since `getColor` is the beacon's tint, and `fallingWater` is flowing
water of the full amount, `getFlowing` taking the amount alone.

## This line

- Java 25, no mappings and no Parchment (Mojang names are the runtime names). `org.gradle.java.home` is pinned in `gradle.properties` to a JDK on this machine; if the daemon fails to start, check that path first.
- Built with NeoForge 26.4.1.8-beta and Architectury API 23.3.6, which move as a pair, Fabric API 0.170.1+26.4.1, Fabric Loader 0.20.1 and Cloth Config 26.4.173. The manifests ask for less, so the jar loads on 26.4 too: NeoForge from 26.4.0.0-beta (a range from `26.4` leaves the beta out), Architectury API from `architectury_min_version`, since its 23.3 is for 26.4.1 alone, and Fabric API from `fabric_api_min_version`. The config registers as `ModConfig.Type.LOCAL` under its old name, `theleadage-common.toml`. The dev runs pass Mojang's JVM arguments (`-XX:StackShadowPages=32`), which 26.4's manifest still has, from `build.gradle`.
- The Ice Caves have a lead feature of their own (`ice_cave_ore_lead`), in place of the overworld's: their walls are ice,
  which no overworld ore replaces, so a lump of stone comes first, as vanilla's do (`ModFeatures`).
- Datagen: `:neoforge:runData`. Output: `common/src/generated/resources`, never hand-edited. NeoForge changed its data generation within 26.4: from 26.4.1's builds a provider is added by its constructor alone (`event.addProvider(ModBlockTagsProvider::new)`), the mod's id comes from the output, and registry entries are gathered in `GatherDataRegistryEntriesEvent`. Recipes, loot tables and advancements go in a pack of their own (`event.subpack` in `DataGenerators`), written for `minecraft` too: the registry set every mod shares holds NeoForge's overrides of vanilla's recipes and takes no recipe twice, so the mod's override of one of those stops datagen there ("Duplicate registration"). The block sound sets and the Lead Weight's dispense list are world data from 26.4, in `ModDatapackProvider`.
- Game tests in `common/src/gametest`, run on both loaders: `:neoforge:runGameTest` and `:fabric:runGameTest`. Laid out with the test shim above; each loader's `GameTestRegistration` and `TestLoader` are in its own `src/test` (`architectury.md`, "Game tests on Fabric too"). Fabric's `GameTestRegistration` is the test mod's `main` entrypoint and registers into vanilla's test registries itself, the instances from Fabric's `DynamicRegistrySetupCallback`; its test environment is a `TestEnvironmentDefinition<?>` from 26.1. NeoForge's registers wherever `RegisterGameTestsEvent` comes, the dedicated server included. Fabric's game-test world runs with the Villager Trade Rebalance experiment on, NeoForge's without. NeoForge's test source set also has the dev-only `/leadvein` command.
- 15 play scenarios in `scenarios/`, one of them Fabric's alone, and 1 in `scenarios/server`.
- Entities and block entities save through 1.21.6's `ValueOutput` and read through `ValueInput`. A leaded glass design's colours go through `LeadedGlassConfig.putColors` and `getColors`, a list of dye names that also reads 1.1's array of numbers; `TestCompat.reloaded` saves and loads an entity the same way.
- Particles are 1.21.9's: the mod's own (`LeadSpeckParticle`) are `SingleQuadParticle`s given their sprite as they are made, and only a `SingleQuadParticle` takes a colour, so the purple smoke and fumes tint those. Fabric API registers their providers through `ParticleProviderRegistry` from 26.1.
- Sprites the mod makes as an atlas loads (`MurkyWater`, `LeadWaterParticles`) are `SpriteSource.DiscardableLoader`s, and a made `SpriteContents` takes the source's texture section besides its animation. Contaminated water's textures are added to the blocks atlas (`atlases/blocks.json`).
- Trims are 26.3's: the lead `TrimMaterial` is a palette id and a name, its palettes are under `textures/palettes/trim/`, the item icons' sprites come from the items atlas (`atlases/items.json`, keyed on `minecraft:trim_base`), and the darker palette for lead trim on lead armour is the equipment asset's `trim_overrides` (`equipment/lead.json`).
- Large lead veins are data (`LeadVeins`): density functions under `theleadage:overworld/lead_vein/` and the material rule `theleadage:overworld/lead_ore_vein`, vanilla's `ore_vein` rule over them. From 26.3 vanilla's own veins are rules of the noise settings' material rule, so each loader's `ChunkTerrainBuilderMixin` adds the lead veins right after vanilla's iron vein wherever a rule has it, as 26.4's `ChunkTerrainBuilder` compiles the chunk's rule in its constructor (`MaterialRule#compile`; 26.3's `MaterialSystem.buildSurface` and `topMaterial` are gone), once `ChunkMapMixin` has bound the level's rule to its `RandomState` (`RandomState.createForGenerator` from 26.4). Both mixins are `require = 0`, so a target 26.x renames leaves the world without veins and says nothing; `chunks_get_lead_veins_after_vanillas` is what notices. Carvers cut them as anything but `#uncarvable`, so they need no carver tag.
- 26.1 draws a fluid from a `FluidModel`, one for all the water, so contaminated water gets its murky textures from each loader's `FluidRendererMixin`, which swaps the model `FluidRenderer.tesselate` looks up for a copy with the murky sprites; NeoForge's `FluidModel` carries a tint source and a custom renderer of its own, so each loader makes the copy itself. Its tint still comes through `BiomeColors.getAverageWaterColor` (`BiomeColorsMixin`), and the murk under water through `FogRendererMixin`, which writes into the fog colour `computeFogColor` is handed from 26.1. Fabric registers no water render handler of its own, which up to 1.21.11 made Sodium blend the tint: 26.1's Fabric API takes a model with one. Sodium draws fluids itself, and this line has no Sodium in its run folders, so neither the murky textures nor the tint's blending has been seen under Sodium or Iris on 26.x.
- Villager trades are data (`ModVillagerTradeProvider`): the lead trade per smith, gated by `enable_villager_trades`, in each smith's `minecraft:<smith>/level_2` tag. The Villager Trade Rebalance experiment's datapack replaces `minecraft:armorer/level_2` after every mod's data, so the armorer's level 2 trade set (`data/minecraft/trade_set/armorer/level_2.json`, vanilla's but for its tag) draws from `theleadage:armorer/level_2`, the vanilla tag and the lead trade.
- 1.21.11 content of its own: the Lead Spear (dismount threshold 9.0, as 26.x's netherite spear) and the Lead Nautilus Armor (with their recipes, tags, loot and nugget smelting), spears in the mob gear and chest swaps, parched in `can_wear_lead_armor`, and the `c:armors/horse` and `c:armors/nautilus` tags. 26.3's own: lead in the abandoned camp's secret chest (ingots and gear).
- 26.2 moved the entity type constants to `EntityTypes`, gathered the copper blocks into `WeatheringCopperCollection`s and the dyed variants into `ColorCollection`s (`Items.DYE.pick(DyeColor.RED)`), and dropped the `ItemTags` constants of the tags mirroring a block family; the tests reach those through `TestCompat`, and datagen's tag providers add values through `ValueAppender`, since a `TagAppender` takes a `ResourceKey` from 26.2. `LevelRenderer`'s dirty marking (`allChanged`, `setBlocksDirty`, `blockChanged`) is `LevelExtractor`'s (`Minecraft.levelExtractor`) from 26.2, and a block change reaches it without its states, so the water around raw lead is drawn again from each loader's `ClientLevelMixin`, at the head of `ClientLevel.sendBlockUpdated`.
- 26.3 removed the block codecs, `AxeItem`, `ShovelItem` and `HoeItem` (the lead tools are `Item`s with `Item.Properties#axe` and friends), renamed the `PushReaction` constants, made `playerDestroy` server-only, and gave level event 2001 the name `PARTICLES_AND_SOUND_DESTROY_BLOCK`: `LeadedGlassShatter` sends it by that name, or broken leaded glass makes no sound. `Level#destroyBlock` (`/setblock` and `/fill` with destroy, a Wither) runs the destroy hook with no breaker, so only a player shatters leaded glass (`shownAs`). `BlockPos.findClosestMatch` is gone: `AvoidRepellentBlockGoal` walks the same box with `withinBoxByManhattanDistance`, not `withinClippedManhattan`, which stops 8 steps out. A model element left unshaded says `"shade_direction_override": "up"` (`lead_weight_hanging.json`'s chain), since 26.3 no longer reads `"shade": false`.
- 26.4 made a block's sounds world data: a `BlockSoundSet` (`ModBlockSoundSets`: lead's, the grate's, the Lead Weight's
  and the bulb's, vanilla's sounds at lead's lower pitch, written by datagen under `block_sound_set/`), which a block's
  properties name by key and `BlockState#getSounds(level)` reads; `ModBlockSetTypes` are records with no name. A
  dispenser's behaviour is data too: the Lead Weight's item names `theleadage:lead_weight`, a list of the mod's
  `theleadage:place_lead_weight` (`ModDispenserBehaviors`), vanilla's block placing that unhangs a weight placed facing
  down. A dye's colours are tables, `CommonColors.TEXTURE_TINT_COLORS` and `MapColor.DYE_TO_DEFAULT_COLOR`
  (`LeadedGlassDyes.tintOf`, `mapColorOf`), that list vanilla's sixteen alone, so a dye mod's colour of leaded glass is
  tinted and mapped as white here; `StainedGlassBlock#getColor` and the pane's are the beacon's tint, so the stained
  glass's dye is read from its widened `color` field (`LeadedGlassDyes.colorOf`), and Fabric's beacon mixin wraps
  `BeaconBeamBlock#getColor()I`. Vanilla's `StainedGlassBlock#getColor` picks from a table of the sixteen that throws
  on any other dye, so `StainedLeadedGlassBlock` overrides it with `tintOf`, or a beacon under a dye mod's leaded glass
  would crash the game. 26.4 builds the stonecutter's recipe list from buttons, resolving each preview once as it
  makes them (`initButtons`, again as the input changes), so `StonecutterScreenMixin` colours them there, which
  `dyed-pane-recipes-show-their-colour-in-the-stonecutter` checks; it is `require = 0`, and its target has moved at
  1.21.4, 26.1 and 26.4. `BlockEntityType`'s constructor is public, so the wideners leave it alone. The client's renderers, special model renderers, particle providers and sprite
  sources are client registry entries: NeoForge registers them through `RegisterEvent` (`ModColorHandlersNeoForge`,
  `ModEntityRenderers`, `MurkyWaterNeoForge`), Fabric with `Registry.register` into `BuiltInClientRegistries`
  (`TheLeadAgeFabricClient`, `LeadedGlassItemModels.registerTypes`, `MurkyWaterFabric`); Fabric's particles still go
  through `ParticleProviderRegistry`. Also: falling water is `FluidState#isFalling` (`LeadWater`), the knife's tool is a
  `delayedComponent`, a block entity's update tag takes a `HolderGetter.Provider`, `Mth.clamp` is `Math.clamp`, the
  veins' density functions are `linearUpscale`d as vanilla's are, the camera's fog is `Camera#getFogType`, and
  `/leadvein` asks `CommandPermissionLevels.LEVEL_GAMEMASTERS`. The built-in packs give 26.4's resource format, 104.
- 1.3 here: lead items go in vanilla's creative tabs too (`VanillaTabs`), each after the last of copper's families
  (`Items.COPPER_CHAIN.waxed().oxidized()`, `COPPER_LANTERN`'s, `COPPER_BULB`'s) or beside iron's, through
  `CreativeTabPlatform` (NeoForge's mod bus, a Fabric phase after the default one), with `enable_creative_tab` and
  `enable_vanilla_creative_tabs`; the knife in Farmer's Delight's tab and the sheet in Create's where those exist.
  `enable_lead_gear` gates the gear's recipes (condition), loot, mob gear and creative tabs (`ModItems.isLeadGear`).
  Subtitles of the mod's own (`ModSounds`): the bulb (`LeadBulbBlock`), armour, Lead Weight and leaded glass panes. The
  armour material is a memoized `Supplier` (`ModArmorMaterials.LEAD_ARMOR_MATERIAL`), since its equip sound's holder
  exists only once the sound is registered (Architectury 21), so `ModSounds` registers before the items. Sulfur Cubes
  swallow lead's blocks as copper's (`#minecraft:sulfur_cube_archetype/slow_flat`), Better Combat swings the spear as a
  spear (`weapon_attributes`), and Yori3o's Grappling Hooks gets the Lead Grappling Hook on both loaders (data in
  `common/src/main/resources`; its `items/` definitions in each loader's `resourcepacks/lead_grappling_hook`, a pack
  registered only with the mod, `GrapplingHookPackHandler` on NeoForge). YACL's 26.3 NeoForge build (3.9.7) writes
  `[26.2,26.3)` in its `neoforge.mods.toml`, but under the quoted key `[["dependencies.yet_another_config_lib_v3"]]`,
  which TOML reads as one key with a dot in it rather than FML's `dependencies.<modid>` table, so the range is never
  enforced and it loads on 26.3 with Grappling Hooks 5.4.0, as their authors ship them. Neither has a 26.4 build (2026-12-09), so `enable_grappling_hooks`
  is off here and the hook's data waits behind its load conditions. NeoForge's server scenarios leave
  the pair out: with them the dev client quick-playing into the server never left the title screen. NeoForge's Create, Mekanism, EMI, Backported Spears and Vanilla Backport have nothing
  for 26.3 or 26.4, and the spear, nautilus armour, their loot and mob spears and the bars, chains and lanterns tags are
  vanilla's here. The 1.21.1 Create recipes datagen never deletes (`pressing/lead_sheet`, `splashing/crushed_raw_lead`)
  are gone from `common/src/generated`. Each optional dev-run mod has a switch in `gradle.properties`.
- **Create Fly** (Fabric's Create, mod id `create`) gets 1.21.1's Create recipes in its own format, which isn't Create's
  (one `ingredient`, a `results` list): `neoforge/.../datagen/CreateFlyRecipeProvider` writes them as JSON into
  `fabric/src/generated/resources`, which only the Fabric jar carries (`fabric/build.gradle`'s `main` resources; the data
  run passes the folder as `theleadage.datagen.fabricOutput`), each under `fabric:load_conditions` alone: the Press makes
  Lead Sheets, Crushed Raw Lead (`create:crushed_raw_lead`) is washed into 9 nuggets and smelted or blasted into an
  ingot, and the ore, raw lead and its block are crushed, which Create Fly leaves out. Their unlock advancements take
  26.3's `recipes`. Create Fly has no 26.4 build (2027-01-01), so 1.3.0's changelog here leaves it out - it goes in the update after one is out - and `enable_create_fly` is off here and the recipes wait
  behind their conditions; on 26.3 the Fabric dev runs load Create Fly 26.3-6.0.9-2, a beta and its first 26.3 build
  (2026-11-07), the game tests too, but for the portal's server scenarios (`fabric/build.gradle` knows them by
  their init scripts). Its own recipes are 26.2's to the byte, and it ships none of lead, so nothing clashes with these.
- JEI's plugin (`compat/jei`) shows the leaded glass recipes, info entries and, through `LeadedGlassSubtypes`, each design as its own stack; JEI runs in the dev client but not in the game tests or datagen. EMI has no build past 1.21.1. With JEI 31.10 and Create Fly 26.3-6.0.9-2 the Fabric client died at start: JEI's key mappings call `KeyMapping.resetMapping`, whose loop Create Fly's `KeyMappingMixin` wraps with a read of `PonderKeybinds.PONDER`, and that class's first load registers a key mapping mid-loop (`ConcurrentModificationException`). JEI 31.23 starts beside it clean, and the Fabric dev runs load REI instead wherever they load Create Fly, which has no 26.4 build yet. JEI's artifact ids take `jei_minecraft_version` rather than `minecraft_version`, so a rung JEI has no build for yet can compile against the last one's common API, which only JEI ever loads, with `enable_jei=false`, as this line did from its migration until JEI 32.2 (2026-12-10). JEI 32's plugin API is 31's: the plugin was unchanged.
- Fabric's config screen opens from Mod Menu (`TheLeadAgeModMenu`, through Cloth Config's `AutoConfigClient` from 26.1), compiled against Mod Menu 22.0.0-rc.1, its newest for 26.4. The Lead Knife compiles against Farmer's Delight Refabricated (26.4-3.6.32, compile-only), which the Fabric dev runs load but the game tests don't.
- Published with `publishMods` from `fabric/build.gradle` and `neoforge/build.gradle`, with the `-PpublishDryRun` flag. Uploads are tagged from `supported_minecraft_versions`.
- The Lead Bars and Lead Chain keep vanilla's hardness, 5, as copper's keep iron's though copper's blocks are 3, and
  lead's blast resistance for open blocks, 10; every other lead block is 3, since lead is soft. A helper's 3 over them
  had them break faster than iron's until 2026-11-13, as The Silver Age's and The Tin Age's did
  (`lead_fittings_are_as_hard_as_vanillas`).
- GitHub Actions: `release.yml`.
- Hand-authored access wideners and transformers: `common/src/main/resources/theleadage.accesswidener` and `neoforge/src/main/resources/META-INF/accesstransformer.cfg`. A first suspect when a port fails to load.
