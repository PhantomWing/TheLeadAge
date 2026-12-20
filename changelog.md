# 1.3.1

### Additions
- Added the Lead Sword and Lead Axe to the `c:tools/melee_weapon` tag and the Lead Pickaxe to `c:tools/mining_tool`, as NeoForge lists vanilla's

### Fixes
- Fixed the Lead Spear sometimes being a plain item on Fabric with Backported Spears
- Fixed Lead Bars and Lead Chain breaking faster than iron's
- Fixed furnaces and Create's fans having two recipes for Crushed Raw Lead with Mekanism, Thermal, Oreganized or Immersive Engineering installed
- Fixed the `c:armors/nautilus` tag having no name in JEI and EMI
- Fixed the Lead Grappling Hook and Lead Hook still showing in the Grappling Hooks tab with `enable_lead_gear` off


# 1.3.0

### Additions
- Lead items now also show up in the vanilla creative tabs, beside their vanilla counterparts
  - The Lead Knife shows up in Farmer's Delight's tab, and the Lead Sheet in Create's
  - `enable_creative_tab` and `enable_vanilla_creative_tabs` choose which tabs lead items show up in
- Added `enable_lead_gear`: turned off, lead tools, weapons and armor (horse and nautilus armor too) can't be crafted, found or worn by mobs, and are hidden from the creative tabs, for modpacks where another mod's lead gear takes their place
- Added compatibility with Backported Spears: the Lead Spear, crafted like other spears
- Added compatibility with Vanilla Backport
  - The Lead Spear, crafted like other spears
  - Lead Nautilus Armor, found in ocean chests in place of Iron Nautilus Armor
  - Lead Spears can be found in buried treasure and weaponsmith chests, and zombies can spawn holding one
  - Sulfur Cubes can swallow lead blocks, ores and bulbs, like copper's
  - Parched can spawn with lead armor
  - Lead Bars, Chains and Lanterns are in the tags it uses for copper's
- Added compatibility with Copper Age Backport: Lead Bars, Chains and Lanterns are in the tags it uses for copper's
- Added compatibility with Better Combat: the Lead Spear swings like a spear
- Added compatibility with Yori3o's Grappling Hooks: the Lead Grappling Hook, with a range of 10 blocks
- Added compatibility with Mekanism: a resource pack that shows Mekanism's lead in The Lead Age's colors
- Added compatibility with JEI and EMI: Lead Pressure Plates, Lead Torches and Lead Lanterns have an info page
- Added Brazilian Portuguese translation

### Changes
- Lead Bulbs, lead armor, Lead Weights and leaded glass panes now have their own subtitles
- The Fabric version now also supports Minecraft 1.21
- Lead Ore is less common
- Lead blocks now play the bass drum on a note block

### Fixes
- Fixed a typo in a config tooltip
- Block of Lead now uses the same sounds as the other lead blocks
- Fixed players being disconnected from servers with mods like Open Elevators and Waystones
- Lead Chain, Lead Bars and Lead Lantern can now be mined with any pickaxe, like vanilla's


# 1.2.2

### Fixes
- Fixed names in every language to match vanilla's
- Fixed the config screen's tooltips not being translated


# 1.2.1

### Fixes
- Fixed several Japanese names to match vanilla's, thanks to HayaKoh-WeldyAlin


# 1.2.0

### Additions
- Added Lead Pressure Plate (weighted, can only be pressed by mobs and players)
- Added large lead ore veins (similar to copper and iron veins)
- Block of Raw Lead is now toxic
  - Standing on it gives Lead Sickness
  - Mining it releases lead fumes (except with Silk Touch)
  - Placing it in water contaminates the water around it, giving Lead Sickness to players and mobs swimming in it
  - Contaminated water turns purple and murky, follows the current, fades away once the raw lead is removed and kills coral
  - Mobs keep out of contaminated water when they can (except undead mobs)
  - Placing a campfire on it releases lead fumes (put a hay bale in between for a signal fire)
  - Lead fumes from a campfire make bees sick instead of calming them
- Added recipes to smelt lead tools and armor into Lead Nuggets
- Added recipe to dye 8 Leaded Glass Panes at once
- Added support for dye mods like Dye Depot and Delicate Dyes (leaded glass in all their colors)
- Dyed Leaded Glass Panes now tint beacon beams
- Zombies, husks, zombie villagers and vindicators can now spawn with lead weapons and tools
- Lead tools and armor can now be found in chests
- Trial chamber vaults can now give Lead Ingots
- Added an advancement for swimming in contaminated water
- Added translations for all tags (shown in recipe viewers like JEI and EMI)
- Added config options for the water contamination range, mobs avoiding contaminated water, lead ore veins and mobs spawning with lead gear
- Added a config screen on Fabric (opened from Mod Menu)
- Updated tags for better compatibility with vanilla and other mods
  - Added husks to the `theleadage:can_wear_lead_armor` tag
  - Added Lead Ore to the `minecraft:snaps_goat_horn` tag
  - Added Leaded Glass Door to the `minecraft:mob_interactable_doors` tag
  - Added Lead Pickaxe to the `minecraft:cluster_max_harvestables` tag
  - Added Lead Weight damage to the `minecraft:damages_helmet` and `minecraft:bypasses_shield` tags
  - Added leaded glass to the `c:glass_blocks` and `c:dyed` tags
  - Added Lead Chain to the `c:chains` tag
  - Added lead ore to the `c:ores_in_ground` tags
  - Added lead ore and Block of Raw Lead to the `minecraft:overworld_carver_replaceables` tag

### Changes
- Lead fumes are now purple and spread out wider
- Lead Torch smoke is now the same color as a normal torch's
- Lead Sickness now affects mobs too (except undead mobs)
- Dyed Leaded Glass is now tinted by its dye
- Recipes now use the `c:ingots/lead` and `c:nuggets/lead` tags, so lead from other mods can be used
- The Fishing Rod recipe now uses the `c:strings` and `c:rods/wooden` tags
- Lead Trapdoors are now crafted from 4 Lead Ingots, like iron trapdoors
- Lead Bricks are now crafted from 4 Cut Lead
- Improved performance of creepers and pillagers avoiding lead torches
- Improved performance of lead armor on servers
- The lead fumes sound now only plays when Lead Sickness gets worse

### Fixes
- Fixed Lead Bars and Lead Trapdoor sharing a recipe
- Fixed the Fishing Rod recipe with a Lead Nugget not replacing the vanilla one on NeoForge
- Fixed armor trims not showing on lead armor in the inventory
- Fixed dyed leaded glass names in several languages
- Fixed a crash when breaking leaded glass in a color from a dye mod
- Fixed the lead fumes subtitle saying "Fire extinguished"
- Fixed leaded glass door designs being mirrored on one door of a double door, and when the door is opened or placed facing another way
- Fixed mobs wearing lead armor not being slowed by it
- Fixed a falling Lead Weight dealing the wrong damage after reloading the world
- Fixed a falling Lead Weight not hurting small mobs it lands on
- Fixed a dispenser facing down hanging Lead Weights instead of dropping them
- Fixed Lead Weights being usable in adventure mode and inside spawn protection
- Fixed projectiles snapping Lead Weight chains when mob griefing is off
- Fixed Lead Weight death messages not naming who threw it
- Fixed Lead Brick Stairs and Cut Lead Stairs being weaker against explosions than other lead blocks
- Fixed Lead Wall Torch dropping a normal torch on Fabric
- Fixed creepers and pillagers not avoiding lead torches after reloading the world on Fabric
- Fixed potions and other effects making Lead Sickness worse
- Fixed mobs trying to walk through leaded glass panes
- Fixed leaded glass panes not rotating with structures
- Fixed explosions always dropping leaded glass panes
- Fixed leaded glass designs being changeable in adventure mode
- Fixed grid and lattice leaded glass panes showing white cells when placed with commands or structures
- Fixed the Leaded Glass Trapdoor item looking flat in the inventory
- Fixed JEI and EMI not telling leaded glass panes of different colors and patterns apart
- Fixed Create's Mechanical Saw turning colored leaded glass panes clear
- Fixed lead trims on worn lead armor using the wrong color on Fabric
- Fixed trims from other mods showing as lead on lead armor in the inventory
- Fixed mobs losing their armor trims and names when their armor turns into lead armor
- Fixed armorers not buying Lead Ingots with the Villager Trade Rebalance experiment on NeoForge
- Fixed the Fabric config not reloading with /reload
- Fixed the mod icon using the old Lead Ingot colors
- Fixed leaded glass panes flashing white for a moment when dyed
- Fixed leaded glass in a color from a removed dye mod turning white


# 1.1.2

### Fixes
- Fixed leaded glass panes placed on the floor or ceiling showing their design mirrored and rotated.
- Fixed leaded glass door designs appearing mirrored depending on the hinge side and whether the door is open.


# 1.1.1

### Fixes
- Fixed a crash on NeoForge when a Lead Weight started to fall.
- Fixed a crash on NeoForge when wearing lead armor underwater.
- Fixed the EMI integration failing to load, which hid all leaded glass recipes and in-world interactions.


# 1.1.0

### Additions
- Lead tools and armor release toxic fumes when they break, dosing players standing nearby.
- Added **Lead Bulb** (variant of the Copper Bulb)

### Changes
- Lead blocks now shield against explosions (except charged creepers).
- Lead and raw lead blocks are softer to mine, matching the rest of the lead set.
- Leaded glass and its panes now visibly shatter when broken without a pickaxe.
- Lead Weight can now be placed by a dispenser.

### Fixes
- Fixed Toolsmiths and Weaponsmiths being able to offer the same lead ingot trade twice on Fabric


# 1.0.0
First release. A vanilla-friendly expansion that adds lead — a heavy, toxic new metal. Sister mod to The Silver Age.

### Additions
- Lead ore generates throughout the Overworld in iron-like veins, with richer deposits in swamps. Smelts into Lead Ingots.
- A full lead tools & armor set — a "glass cannon" with netherite-level power but the lowest durability of any tier. Lead armor also weighs the wearer down.
- Lead Horse Armor
- **Leaded Glass**, in clear and all 16 dye colors, plus glass panes in ten came patterns (grid, diamond, lattice, cross, bars and more).
  - Customize placed panes in-world: right-click a region with a dye to color it, shears to make it clear again, sneak-right-click to rotate the pattern.
  - Leaded glass doors and trapdoors carry their own glass design — dyeable and shearable directly, and re-glazable with a pane in hand.
- **Lead Weight** — a falling block that crushes what's under it, hangs from chains, and gets damaged on each hard landing.
- **Lead Sickness** — mining lead ore or lingering by a Lead Torch releases toxic fumes (Hunger → Weakness → Poison + Nausea).
- Creepers and pillagers keep their distance from lead torches & lanterns.
- A full decorative lead set: bricks, slabs, stairs, walls, chiseled lead, pillars, grates, bars, chains, doors, trapdoors, torches and lanterns.
- Solid lead blocks are too heavy for pistons to push, and block sculk vibrations. They're also impermeable to water and lava.
- Lead ingots appear in structure loot, and armorer / toolsmith / weaponsmith villagers buy them.
- The Fishing Rod is crafted with a lead nugget for weight; the Heavy Core is optionally craftable from lead + netherite.
- Advancements, and full localization in 17 languages (auto-translated — corrections welcome).
- Configuration options for ore generation, lead sickness, and more.

### Compatibility
- **Create** — crush lead ore into Crushed Raw Lead (and smelt/wash it back into ingots and nuggets), and press ingots into Lead Sheets.
- **Sable (Create: Aeronautics)** — every lead block is weighted; lead is heavy.
- **Farmer's Delight** — adds the Lead Knife.
- **JEI** and **EMI** — full recipe support, including the in-world pane dyeing, shearing and rotating.
