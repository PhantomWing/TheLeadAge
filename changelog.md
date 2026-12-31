# 1.3.0

### Additions
- Lead items now also show up in the vanilla creative tabs, beside their vanilla counterparts
  - The Lead Knife shows up in Farmer's Delight's tab, and the Lead Sheet in Create's
  - `enable_creative_tab` and `enable_vanilla_creative_tabs` choose which tabs lead items show up in
- Added `enable_lead_gear`: turned off, lead tools, weapons and armor (horse and nautilus armor too) can't be crafted, found or worn by mobs, and are hidden from the creative tabs, for modpacks where another mod's lead gear takes their place
- Added compatibility with Create Fly on Fabric
  - Pressing Lead Sheets and crushing and washing Raw Lead work as with Create
- Sulfur Cubes can swallow lead blocks, ores and bulbs, like copper's
- Added compatibility with Better Combat: the Lead Spear swings like a spear
- Added compatibility with Yori3o's Grappling Hooks: the Lead Grappling Hook, with a range of 10 blocks
- Added compatibility with JEI: Lead Pressure Plates, Lead Torches and Lead Lanterns have an info page
- Added the Lead Sword and Lead Axe to the `c:tools/melee_weapon` tag and the Lead Pickaxe to `c:tools/mining_tool`, as NeoForge lists vanilla's
- Ported to Minecraft 26.4 and 26.4.1
- Lead ores also generate in the walls of Ice Caves

### Changes
- Lead Bulbs, lead armor, Lead Weights and leaded glass panes now have their own subtitles

### Fixes
- Fixed Lead Doors dropping nothing when broken without a pickaxe
- Fixed Lead Bars and Lead Chain breaking faster than iron's
- Fixed the `c:armors/nautilus` tag having no name in JEI and EMI
- Fixed lead ores, raw lead and lead gear blasting in half of iron's time in a Blast Furnace
- Fixed a crash on startup with unofficial NeoForge ports of Farmer's Delight
- Fixed rain, snow and lightning falling through lead blocks, leaded glass and Lead Weights
- Fixed water not washing away Lead Torches
- Fixed lead ores not generating in tuff


# 1.2.1

### Fixes
- Fixed names in every language to match vanilla's
- Fixed the config screen's tooltips not being translated
- Fixed a typo in a config tooltip
- Block of Lead now uses the same sounds as the other lead blocks
- Fixed players being disconnected from servers with mods like Open Elevators and Waystones
- Lead Chain, Lead Bars and Lead Lantern can now be mined with any pickaxe, like vanilla's

### Changes
- Lead Ore is less common
- Lead blocks now play the bass drum on a note block

### Additions
- Added Brazilian Portuguese translation


# 1.2.0

### Additions
- Added Lead Spear (charges like a netherite spear, but swings slower and wears out faster, like the rest of the lead set)
- Added Lead Nautilus Armor (sometimes replaces iron nautilus armor in shipwrecks, buried treasure and ocean ruins)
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
- Abandoned camp secret chests can now give Lead Ingots
- Added an advancement for swimming in contaminated water
- Added translations for all tags (shown in recipe viewers like JEI and EMI)
- Added config options for the water contamination range, mobs avoiding contaminated water, lead ore veins and mobs spawning with lead gear
- Added a config screen on Fabric (opened from Mod Menu)
- Updated tags for better compatibility with vanilla and other mods
  - Added husks to the `theleadage:can_wear_lead_armor` tag
  - Added parched to the `theleadage:can_wear_lead_armor` tag
  - Added Lead Ore to the `minecraft:snaps_goat_horn` tag
  - Added Leaded Glass Door to the `minecraft:mob_interactable_doors` tag
  - Added Lead Pickaxe to the `minecraft:cluster_max_harvestables` tag
  - Added Lead Weight damage to the `minecraft:damages_helmet` and `minecraft:bypasses_shield` tags
  - Added leaded glass to the `c:glass_blocks` and `c:dyed` tags
  - Added Lead Chain to the `c:chains` tag
  - Added Lead Chain, Lead Lantern and Lead Bars to the `minecraft:chains`, `minecraft:lanterns` and `minecraft:bars` tags
  - Added Lead Horse Armor and Lead Nautilus Armor to the `c:armors/horse` and `c:armors/nautilus` tags
  - Added lead ore to the `c:ores_in_ground` tags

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
- Fixed dyed leaded glass names in several languages
- Fixed a crash when breaking leaded glass in a color from a dye mod
- Fixed the lead fumes subtitle saying "Fire extinguished"
- Fixed leaded glass door designs being mirrored on one door of a double door, and when the door is opened or placed facing another way
- Fixed a falling Lead Weight dealing the wrong damage after reloading the world
- Fixed a falling Lead Weight not hurting small mobs it lands on
- Fixed a dispenser facing down hanging Lead Weights instead of dropping them
- Fixed Lead Weights being usable in adventure mode and inside spawn protection
- Fixed projectiles snapping Lead Weight chains when mob griefing is off
- Fixed Lead Weight death messages not naming who threw it
- Fixed Lead Brick Stairs and Cut Lead Stairs being weaker against explosions than other lead blocks
- Fixed creepers and pillagers not avoiding lead torches after reloading the world on Fabric
- Fixed potions and other effects making Lead Sickness worse
- Fixed mobs trying to walk through leaded glass panes
- Fixed leaded glass panes not rotating with structures
- Fixed explosions always dropping leaded glass panes
- Fixed leaded glass designs being changeable in adventure mode
- Fixed grid and lattice leaded glass panes showing white cells when placed with commands or structures
- Fixed JEI not telling leaded glass panes of different colors and patterns apart
- Fixed mobs losing their armor trims and names when their armor turns into lead armor
- Fixed armorers not buying Lead Ingots with the Villager Trade Rebalance experiment
- Fixed the Fabric config not reloading with /reload
- Fixed the mod icon using the old Lead Ingot colors
- Fixed leaded glass panes flashing white for a moment when dyed
- Fixed leaded glass in a color from a removed dye mod turning white
- Fixed Lead Weights dropped by a player not knocking back Sulfur Cubes that hold a block
- Fixed the mod not loading on NeoForge 26.3.0.37 and newer (it now needs NeoForge 26.3.0.48 and Architectury API 22.0.4 or newer, and keeps your settings)
- Fixed leaded glass making no sound when broken
- Fixed several Japanese names to match vanilla's, thanks to HayaKoh-WeldyAlin
- Fixed creepers and pillagers only avoiding lead torches up close
- Fixed hanging Lead Weight chains being shaded differently from vanilla chains
- Fixed leaded glass breaking like plain glass when destroyed by commands or the Wither
- Fixed lead torches on walls being named Torch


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
- Fixed leaded glass door designs appearing mirrored depending on the hinge side and whether the door is open.
- Fixed lead armor trims not rendering on worn armor.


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
