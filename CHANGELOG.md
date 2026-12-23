# The Vanilla Expansion Changelog

## 0.4.0-beta-26.4.x-fabric
**Added**

Blocks:
- Snow Stairs, Slabs, and Wall
- Smooth Basalt Stairs, Slabs, and Wall
- Dirt Stairs, Slab, and Wall
- Coarse Dirt Stairs, Slab, and Wall
- Rooted Dirt Stairs, Slab, and Wall
- Cracked Stone Bricks Stairs, Slab, and Wall
- Stone Wall

Recipes:
- Moss Carpet to Moss Blocks

**Other Changes**
- Updated to Minecraft 26.4.x
  - Should work for any minor releases of 26.4
  - Due to changes from 26.3 to 26.4, there's a very small chance of me backporting features released on this version of the mod.
- Updated description for Wool and Concrete Wall toggle in config screen
- Bumped minimum Fabric Loader version

## 0.3.1-beta-26.3-fabric
**Added**

Blocks:
- Poplar Wood and Stripped Wood Stairs, Slabs, and Walls

**Removed**

Blocks:
- Wool Stairs and Slabs (added to Vanilla in 26.3)
- Concrete Slabs and Stairs (added to Vanilla in 26.3)

**Other Changes**
- Updated to Minecraft 26.3
- Added Fuel Values for Wood and Stripped Wood Stairs, Slabs, and Walls, and Wool Walls (will not be backported to 26.2, sorry I'm that lazy...)

## 0.3.0-beta-26.2-fabric
**Added**

Blocks:
- Wool Walls, Stairs and Slabs
- Terracotta Slabs, Stairs, and Walls
- Concrete Slabs, Stairs, and Walls
- Wood and Stripped Wood Stairs, Slabs, and Walls (Oak, Spruce, Birch, Jungle, Acacia, Dark Oak, Mangrove, Cherry, Pale Oak)

Recipes:
- Stonecutter Recipes for Wooden Planks Slabs and Stairs

**Other Changes**
- Cleaned up a lot of the code for easier future additions


## 0.2.0-beta-26.2-fabric
**Added**

Blocks:
- Smooth Stone Stairs and Wall
- Smooth Sandstone Wall 
- Smooth Red Sandstone Wall 
- Cut Sandstone Stairs and Wall 
- Cut Red Sandstone Stairs and Wall

Items:
- Quartz Tool and Weapon Heads 
- Smoked Quartz Tool and Weapon Heads 
- Burnt Quartz Tool and Weapon Heads 
- Lapis Lazuli Tool and Weapons

Armor:
- Armadillo Scute Armor Set 
- Reinforced Leather Armor Set

**Fixes**
- Baby Armor Textures for Emerald, Empowered Netherite, and Lapis Lazuli

**Other Changes**
- Implemented config files using MidnightLib, that is built in with the mod. This gives you a way to customize which features are enabled when this mod is installed. Works well with Mod Menu. 
  - This should work for client and servers, please report any issues you may encounter with the config system 
  - As the mod is still in beta, I’m open for feedback for the config layout or addition customization you may 
- Improved and cleaned up code to make it easier to add blocks and items in future releases 
- Updated Emerald Armor Texture 
- Updated version naming to better align with the beta label, last release should’ve been 0.1.0-beta but I have goofed up and kept the alpha naming scheme

## 0.0.12-beta-26.2-fabric (0.1.0-beta)
**Ported from 1.16.5 Forge to 26.2 Fabric**

Moved this release to beta. Everything is still subject to change, but features implemented are close to its final form.

**Added**

Items:
- Base Template
- Spear Tips
- Copper Tool and Weapon Heads
- Emerald Tools and Weapons
- Emerald Tool and Weapon Heads
- Lapis Lazuli Tools and Weapons

Blocks:
- Quartz Brick Wall and Stairs
- Smooth Quartz Wall
- Barrel of Beetroots

**Removed**
- Netherite Tool and Weapon Heads (doesn’t really makes sense, might come back if requested)

**Other Changes**
- Changed recipe for Raw Reinforced Leather
- Reworked Tool and Weapon Heads to align with the new smithing system
    - Made any tool and weapon heads to work on their respective tool and weapon
    - Note: Wooden Tool and Weapon Heads are off the table right now, who wants to downgrade to wood? (unless someone does)
- Reworked recipes for Tool and Weapon Heads
- Rebalanced Armor, Tool, and Weapon stats added by the mod
- Empowered Netherite Block now works with activating a Beacon
- Code changes and clean up for easier additions of items and blocks in the future

## 0.0.11a - 1.16.5
**Added**

Items:
- Empowered Netherite Scrap
- Empowered Netherite Ingot
- Empowered Netherite Axe, Sword, Shovel, Hoe, Pickaxe
- Empowered Netherite Armor
    - (Empowered Netherite Tools are slightly faster than the Normal Netherite tool set, but not as fast as the Redstone tool set. The armor are the set are the same as the Normal Netherite set.)

Blocks:
- Barrel of Sweet Berries
- Empowered Netherite Block

**Other Changes**
- Recipe for Reinforced Leather

## 0.0.10a - 1.16.3/4
Updated the mod to work for 1.16.3 and 1.16.4 (Forge 34.0.0 or higher)

Updated the naming scheme of the mod file to be a bit easier to understand:
(Mod Name)_ (Lowest MC Version Compatible)_ (Mod Version)
* a = Alpha
* b = Beta
* r = Release

**Added**

Blocks:
- Fired Bricks Stairs, Walls, Slabs

**Fixes**
- Fired Bricks texture bug
- Multiple blocks with missing loot table

**Mod author's note:**
College is still piling me up, just had a week of semestral break, took some time to add something for this mod to be updated. Planning to add more in the coming months!

## 0.0.9a_alpha 1.16.2
**Added**

Items:
- Raw Reinforced Leather
- Reinforced Leather
- Pile of Paper


Blocks:
- Fired Brick
- Fired Bricks

**Fixes**
- Fixed multiple recipes issues

**KNOWN ISSUE**
- Fired Bricks not rendering when placed

**Mod Author's note:**
College is piling up on me, so mod development will slow down. I will still occasionally update the mod but expect less

## 0.0.9_alpha 1.16.2
I just added loot tables for the blocks that lack of it, well most of it had no loot tables... soooo yeah!

## 0.0.8_alpha 1.16.2
**Added**

Items:
- Smoked Quartz Tools and Sword
- Burnt Quartz Tools and Sword
- Golden Tool Heads and Sword Blade
- Diamond Tool Heads and Sword Blade
- Netherite Tool Heads and Sword Blade


Recipes:
- Smoked and Burnt Quartz Tools and Sword
- Golden, Diamond, and Netherite Tool Heads and Sword Blade
- Golden, Diamond, and Netherite Tools and Sword through Smithing using appropriate Heads and Blades

**Other Changes**
- Reverted Stonecutter to original name
- Tweaked Repair Material for Quartz tools and sword
- Tweaked Lapis Lazuli Durability and Armor Values

## 0.0.7_alpha 1.16.2
**Added**

Items:
- Lapis Lazuli Armor


Recipes:
- Lapis Lazuli Armor
- Quartz Whole form from Quartz Shards

**Other Changes**
- Updated to 1.16.2 Forge

## 0.0.6a_alpha 1.16.1
**Added**

Items:
- Iron Pickaxe, Axe, Shovel, and Hoe Heads
- Iron Sword Blade

Recipes:
- Upgrade Wooden Tools and Sword to Stone using the respective Tool Heads or Sword Blade
- Upgrade Wooden, Stone, Golden and Redstone Tools and Sword to Iron using the respective Tool Heads or Sword Blade

**Other Changes**
- Fixed Smoked and Burnt Quartz recipes
- Updated logo.png

## 0.0.6_alpha 1.16.1
**Added**

Blocks:
- Burnt Quartz Block, Slab, Stairs, Wall
- Chiseled Burnt Quartz
- Burnt Quartz Pillar
- Burnt Quartz Bricks, Slab
- Burnt Smoked Quartz, Slab, Stairs

## 0.0.5 _alpha 1.16.1
**Added**

Items:
  - Coal Chunk
  - Charcoal Chunk
  - Bundle of Sticks
  - Emerald Shard
  - Diamond Shard
  - Stone Pickaxe, Axe, Shovel, and Hoe Heads
  - Stone Sword Blade
  - Smoked Nether Quartz
  - Burnt Nether Quartz
  - Nether Quartz Shard
  - Smoked Nether Quartz Shard
  - Burnt Nether Quartz Shard
  - Emerald Sword, Pickaxe, Axe, Shovel, Hoe, Helmet, Chestplate, Leggings, Boots
  - Redstone Sword, Pickaxe, Axe, Shovel, Hoe

Blocks:
  - Block of Bundled Sticks
  - Barrel of Apples, Potatoes, Carrots, Chorus Fruits
  - Charcoal Block
  - Smoked Quartz Block, Slab, Stairs, Wall
  - Chiseled Smoked Quartz
  - Smoked Quartz Pillar
  - Smoked Quartz Bricks, Slab
  - Smooth Smoked Quartz, Slab, Stairs
  - Quartz Wall
  - Quartz Bricks Slab

Other Changes:
  - Renamed Shears to Iron Shears
  - Renamed Stone Cutter to Block Cutter