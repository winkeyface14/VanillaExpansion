package net.winkeyface14.vanilla_expansion.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.winkeyface14.vanilla_expansion.item.ArmorMaterialBase;
import net.winkeyface14.vanilla_expansion.block.BlockRegHandler;
import net.winkeyface14.vanilla_expansion.item.ItemRegHandler;

import java.util.Map;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        boolean barrelModelGen = true;
        boolean quartzSetModelGen = true;

        TexturedModel.Provider wallCubeProvider = TexturedModel.createDefault(
                block -> TextureMapping.cube(block).put(TextureSlot.WALL, TextureMapping.getBlockTexture(block)),
                ModelTemplates.CUBE_ALL
        );

        blockModelGenerators.createTrivialCube(BlockRegHandler.EMPOWERED_NETHERITE_BLOCK);
        blockModelGenerators.createTrivialCube(BlockRegHandler.CHARCOAL_BLOCK);

        blockModelGenerators.createAxisAlignedPillarBlock(BlockRegHandler.BUNDLED_STICKS_BLOCK, TexturedModel.COLUMN);

        if (barrelModelGen) {
            cropBarrelDataGen(BlockRegHandler.BARREL_OF_APPLES_BLOCK,  blockModelGenerators);
            cropBarrelDataGen(BlockRegHandler.BARREL_OF_POTATOES_BLOCK,  blockModelGenerators);
            cropBarrelDataGen(BlockRegHandler.BARREL_OF_CARROTS_BLOCK,  blockModelGenerators);
            cropBarrelDataGen(BlockRegHandler.BARREL_OF_SWEETBERRIES_BLOCK,  blockModelGenerators);
            cropBarrelDataGen(BlockRegHandler.BARREL_OF_BEETROOTS_BLOCK,  blockModelGenerators);
            cropBarrelDataGen(BlockRegHandler.BARREL_OF_CHORUS_BLOCK,  blockModelGenerators);
        }

        //Quartz
        customWallModelGen(Blocks.QUARTZ_BLOCK, BlockRegHandler.QUARTZ_WALL, "_side", blockModelGenerators);
        customWallModelGen(Blocks.QUARTZ_BLOCK, BlockRegHandler.SMOOTH_QUARTZ_WALL, "_bottom", blockModelGenerators);
        customWallModelGen(Blocks.QUARTZ_BRICKS, BlockRegHandler.QUARTZ_BRICK_WALL, "", blockModelGenerators);

        customStairsModelGen(Blocks.QUARTZ_BRICKS, BlockRegHandler.QUARTZ_BRICK_STAIRS, "", blockModelGenerators);

        customSlabModelGen(Blocks.QUARTZ_BRICKS, BlockRegHandler.QUARTZ_BRICK_SLAB, "", blockModelGenerators);

        //Smooth Stone
        customStairsModelGen(Blocks.SMOOTH_STONE, BlockRegHandler.SMOOTH_STONE_STAIRS, "", blockModelGenerators);
        customWallModelGen(Blocks.SMOOTH_STONE, BlockRegHandler.SMOOTH_STONE_WALL, "", blockModelGenerators);

        //Smooth Sandstone
        customWallModelGen(Blocks.SANDSTONE,BlockRegHandler.SMOOTH_SANDSTONE_WALL, "_top", blockModelGenerators);

        //Smooth Red Sandstone
        customWallModelGen(Blocks.RED_SANDSTONE,BlockRegHandler.SMOOTH_RED_SANDSTONE_WALL, "_top", blockModelGenerators);

        //Cut Sandstone
        customCutSandstoneStairsModelGen(Blocks.CUT_SANDSTONE,Blocks.SANDSTONE, Blocks.SANDSTONE, BlockRegHandler.CUT_SANDSTONE_STAIRS, "_top", "_bottom", blockModelGenerators);
        customWallModelGen(Blocks.CUT_SANDSTONE, BlockRegHandler.CUT_SANDSTONE_WALL, "", blockModelGenerators);

        //Cut Red Sandstone
        customCutSandstoneStairsModelGen(Blocks.CUT_RED_SANDSTONE,Blocks.RED_SANDSTONE, Blocks.RED_SANDSTONE, BlockRegHandler.CUT_RED_SANDSTONE_STAIRS, "_top", "_bottom", blockModelGenerators);
        customWallModelGen(Blocks.CUT_RED_SANDSTONE, BlockRegHandler.CUT_RED_SANDSTONE_WALL, "", blockModelGenerators);

        blockModelGenerators.family(BlockRegHandler.FIRED_BRICKS)
                .stairs(BlockRegHandler.FIRED_BRICK_STAIRS)
                .slab(BlockRegHandler.FIRED_BRICK_SLAB)
                .wall(BlockRegHandler.FIRED_BRICK_WALL);

        blockModelGenerators.family(BlockRegHandler.SMOKED_QUARTZ_BLOCK)
                .stairs(BlockRegHandler.SMOKED_QUARTZ_STAIRS)
                .slab(BlockRegHandler.SMOKED_QUARTZ_SLAB)
                .wall(BlockRegHandler.SMOKED_QUARTZ_WALL);
        blockModelGenerators.family(BlockRegHandler.SMOOTH_SMOKED_QUARTZ)
                .stairs(BlockRegHandler.SMOOTH_SMOKED_QUARTZ_STAIRS)
                .slab(BlockRegHandler.SMOOTH_SMOKED_QUARTZ_SLAB)
                .wall(BlockRegHandler.SMOOTH_SMOKED_QUARTZ_WALL);
        blockModelGenerators.family(BlockRegHandler.SMOKED_QUARTZ_BRICKS)
                .stairs(BlockRegHandler.SMOKED_QUARTZ_BRICK_STAIRS)
                .slab(BlockRegHandler.SMOKED_QUARTZ_BRICK_SLAB)
                .wall(BlockRegHandler.SMOKED_QUARTZ_BRICK_WALL);
        blockModelGenerators.createTrivialBlock(BlockRegHandler.CHISELED_SMOKED_QUARTZ_BLOCK,TexturedModel.COLUMN);
        blockModelGenerators.createAxisAlignedPillarBlock(BlockRegHandler.SMOKED_QUARTZ_PILLAR, TexturedModel.COLUMN);

        blockModelGenerators.family(BlockRegHandler.BURNT_QUARTZ_BLOCK)
                .stairs(BlockRegHandler.BURNT_QUARTZ_STAIRS)
                .slab(BlockRegHandler.BURNT_QUARTZ_SLAB)
                .wall(BlockRegHandler.BURNT_QUARTZ_WALL);
        blockModelGenerators.family(BlockRegHandler.SMOOTH_BURNT_QUARTZ)
                .stairs(BlockRegHandler.SMOOTH_BURNT_QUARTZ_STAIRS)
                .slab(BlockRegHandler.SMOOTH_BURNT_QUARTZ_SLAB)
                .wall(BlockRegHandler.SMOOTH_BURNT_QUARTZ_WALL);
        blockModelGenerators.family(BlockRegHandler.BURNT_QUARTZ_BRICKS)
                .stairs(BlockRegHandler.BURNT_QUARTZ_BRICK_STAIRS)
                .slab(BlockRegHandler.BURNT_QUARTZ_BRICK_SLAB)
                .wall(BlockRegHandler.BURNT_QUARTZ_BRICK_WALL);
        blockModelGenerators.createTrivialBlock(BlockRegHandler.CHISELED_BURNT_QUARTZ_BLOCK,
                TexturedModel.COLUMN
        );
        blockModelGenerators.createAxisAlignedPillarBlock(BlockRegHandler.BURNT_QUARTZ_PILLAR, TexturedModel.COLUMN);

        //Terracotta Block Sets
        customBlockSetModelGen(Blocks.TERRACOTTA, BlockRegHandler.TERRACOTTA_STAIRS, BlockRegHandler.TERRACOTTA_SLAB, BlockRegHandler.TERRACOTTA_WALL, "", blockModelGenerators);

        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = BuiltInRegistries.BLOCK.getValue(
                    Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_terracotta")
            );

            Block stairs = BlockRegHandler.DYED_TERRACOTTA_STAIRS.get(color);
            Block slab = BlockRegHandler.DYED_TERRACOTTA_SLAB.get(color);
            Block wall = BlockRegHandler.DYED_TERRACOTTA_WALL.get(color);

            if (stairs != null && slab != null && wall != null) {
                customBlockSetModelGen(baseBlock, stairs, slab, wall, "", blockModelGenerators);
            }
        }

        //Wool Block Sets
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = BuiltInRegistries.BLOCK.getValue(
                    Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_wool")
            );

            Block wall = BlockRegHandler.DYED_WOOL_WALL.get(color);

            if (wall != null) {
                customBlockSetModelGen(baseBlock, null, null, wall, "", blockModelGenerators);
            }
        }

        //Concrete Block Sets
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = BuiltInRegistries.BLOCK.getValue(
                    Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_concrete")
            );

            Block wall = BlockRegHandler.DYED_CONCRETE_WALL.get(color);

            if (wall != null) {
                customBlockSetModelGen(baseBlock, null, null, wall, "", blockModelGenerators);
            }
        }

        //Wood Set
        customWoodenSetModelGen(Blocks.OAK_WOOD, BlockRegHandler.OAK_WOOD_STAIRS, BlockRegHandler.OAK_WOOD_SLAB, BlockRegHandler.OAK_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.SPRUCE_WOOD, BlockRegHandler.SPRUCE_WOOD_STAIRS, BlockRegHandler.SPRUCE_WOOD_SLAB, BlockRegHandler.SPRUCE_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.BIRCH_WOOD, BlockRegHandler.BIRCH_WOOD_STAIRS, BlockRegHandler.BIRCH_WOOD_SLAB, BlockRegHandler.BIRCH_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.JUNGLE_WOOD, BlockRegHandler.JUNGLE_WOOD_STAIRS, BlockRegHandler.JUNGLE_WOOD_SLAB, BlockRegHandler.JUNGLE_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.ACACIA_WOOD, BlockRegHandler.ACACIA_WOOD_STAIRS, BlockRegHandler.ACACIA_WOOD_SLAB, BlockRegHandler.ACACIA_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.DARK_OAK_WOOD, BlockRegHandler.DARK_OAK_WOOD_STAIRS, BlockRegHandler.DARK_OAK_WOOD_SLAB, BlockRegHandler.DARK_OAK_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.MANGROVE_WOOD, BlockRegHandler.MANGROVE_WOOD_STAIRS, BlockRegHandler.MANGROVE_WOOD_SLAB, BlockRegHandler.MANGROVE_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.CHERRY_WOOD, BlockRegHandler.CHERRY_WOOD_STAIRS, BlockRegHandler.CHERRY_WOOD_SLAB, BlockRegHandler.CHERRY_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.PALE_OAK_WOOD, BlockRegHandler.PALE_OAK_WOOD_STAIRS, BlockRegHandler.PALE_OAK_WOOD_SLAB, BlockRegHandler.PALE_OAK_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.CRIMSON_HYPHAE, BlockRegHandler.CRIMSON_HYPHAE_STAIRS, BlockRegHandler.CRIMSON_HYPHAE_SLAB, BlockRegHandler.CRIMSON_HYPHAE_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.WARPED_HYPHAE, BlockRegHandler.WARPED_HYPHAE_STAIRS, BlockRegHandler.WARPED_HYPHAE_SLAB, BlockRegHandler.WARPED_HYPHAE_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.POPLAR_WOOD, BlockRegHandler.POPLAR_WOOD_STAIRS, BlockRegHandler.POPLAR_WOOD_SLAB, BlockRegHandler.POPLAR_WOOD_FENCE,"",  blockModelGenerators);

        // Stripped Wood
        customWoodenSetModelGen(Blocks.STRIPPED_OAK_WOOD, BlockRegHandler.STRIPPED_OAK_WOOD_STAIRS, BlockRegHandler.STRIPPED_OAK_WOOD_SLAB, BlockRegHandler.STRIPPED_OAK_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_SPRUCE_WOOD, BlockRegHandler.STRIPPED_SPRUCE_WOOD_STAIRS, BlockRegHandler.STRIPPED_SPRUCE_WOOD_SLAB, BlockRegHandler.STRIPPED_SPRUCE_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_BIRCH_WOOD, BlockRegHandler.STRIPPED_BIRCH_WOOD_STAIRS, BlockRegHandler.STRIPPED_BIRCH_WOOD_SLAB, BlockRegHandler.STRIPPED_BIRCH_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_JUNGLE_WOOD, BlockRegHandler.STRIPPED_JUNGLE_WOOD_STAIRS, BlockRegHandler.STRIPPED_JUNGLE_WOOD_SLAB, BlockRegHandler.STRIPPED_JUNGLE_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_ACACIA_WOOD, BlockRegHandler.STRIPPED_ACACIA_WOOD_STAIRS, BlockRegHandler.STRIPPED_ACACIA_WOOD_SLAB, BlockRegHandler.STRIPPED_ACACIA_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_DARK_OAK_WOOD, BlockRegHandler.STRIPPED_DARK_OAK_WOOD_STAIRS, BlockRegHandler.STRIPPED_DARK_OAK_WOOD_SLAB, BlockRegHandler.STRIPPED_DARK_OAK_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_MANGROVE_WOOD, BlockRegHandler.STRIPPED_MANGROVE_WOOD_STAIRS, BlockRegHandler.STRIPPED_MANGROVE_WOOD_SLAB, BlockRegHandler.STRIPPED_MANGROVE_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_CHERRY_WOOD, BlockRegHandler.STRIPPED_CHERRY_WOOD_STAIRS, BlockRegHandler.STRIPPED_CHERRY_WOOD_SLAB, BlockRegHandler.STRIPPED_CHERRY_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_PALE_OAK_WOOD, BlockRegHandler.STRIPPED_PALE_OAK_WOOD_STAIRS, BlockRegHandler.STRIPPED_PALE_OAK_WOOD_SLAB, BlockRegHandler.STRIPPED_PALE_OAK_WOOD_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_CRIMSON_HYPHAE, BlockRegHandler.STRIPPED_CRIMSON_HYPHAE_STAIRS, BlockRegHandler.STRIPPED_CRIMSON_HYPHAE_SLAB, BlockRegHandler.STRIPPED_CRIMSON_HYPHAE_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_WARPED_HYPHAE, BlockRegHandler.STRIPPED_WARPED_HYPHAE_STAIRS, BlockRegHandler.STRIPPED_WARPED_HYPHAE_SLAB, BlockRegHandler.STRIPPED_WARPED_HYPHAE_FENCE,"",  blockModelGenerators);

        customWoodenSetModelGen(Blocks.STRIPPED_POPLAR_WOOD, BlockRegHandler.STRIPPED_POPLAR_WOOD_STAIRS, BlockRegHandler.STRIPPED_POPLAR_WOOD_SLAB, BlockRegHandler.STRIPPED_POPLAR_WOOD_FENCE,"",  blockModelGenerators);

        //Snow Block Set
        blockModelGenerators.family(Blocks.SNOW)
                .stairs(BlockRegHandler.SNOW_STAIRS)
                .slab(BlockRegHandler.SNOW_SLAB)
                .wall(BlockRegHandler.SNOW_WALL);

        //Smooth Basalt Block Set
        blockModelGenerators.family(Blocks.SMOOTH_BASALT)
                .stairs(BlockRegHandler.SMOOTH_BASALT_STAIRS)
                .slab(BlockRegHandler.SMOOTH_BASALT_SLAB)
                .wall(BlockRegHandler.SMOOTH_BASALT_WALL);

        //Dirt Block Set
        blockModelGenerators.family(Blocks.DIRT)
                .stairs(BlockRegHandler.DIRT_STAIRS)
                .slab(BlockRegHandler.DIRT_SLAB)
                .wall(BlockRegHandler.DIRT_WALL);

        //Coarse Dirt Block Set
        blockModelGenerators.family(Blocks.COARSE_DIRT)
                .stairs(BlockRegHandler.COARSE_DIRT_STAIRS)
                .slab(BlockRegHandler.COARSE_DIRT_SLAB)
                .wall(BlockRegHandler.COARSE_DIRT_WALL);

        //Rooted Block Set
        blockModelGenerators.family(Blocks.ROOTED_DIRT)
                .stairs(BlockRegHandler.ROOTED_DIRT_STAIRS)
                .slab(BlockRegHandler.ROOTED_DIRT_SLAB)
                .wall(BlockRegHandler.ROOTED_DIRT_WALL);

        //Stone Wall
        blockModelGenerators.family(Blocks.STONE)
                .wall(BlockRegHandler.STONE_WALL);

        //Cracked Stone Bricks Set
        blockModelGenerators.family(Blocks.CRACKED_STONE_BRICKS)
                .stairs(BlockRegHandler.CRACKED_STONE_BRICKS_STAIRS)
                .slab(BlockRegHandler.CRACKED_STONE_BRICKS_SLAB)
                .wall(BlockRegHandler.CRACKED_STONE_BRICKS_WALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ItemRegHandler.COAL_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.CHARCOAL_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.BUNDLED_STICKS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.PAPER_PILE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.RAW_REINFORCED_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.REINFORCED_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.FIRED_BRICK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.QUARTZ_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.SMOKED_QUARTZ_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.BURNT_QUARTZ_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.SMOKED_QUARTZ, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.BURNT_QUARTZ, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.DIAMOND_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.EMERALD_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.EMPOWERED_NETHERITE_SCRAP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ItemRegHandler.EMPOWERED_NETHERITE, ModelTemplates.FLAT_ITEM);

        //Tool and Weapon Heads
        Item[] flatTips = {
                ItemRegHandler.STONE_SWORD_BLADE,
                ItemRegHandler.STONE_SPEAR_TIP,
                ItemRegHandler.STONE_SHOVEL_HEAD,
                ItemRegHandler.STONE_PICKAXE_HEAD,
                ItemRegHandler.STONE_AXE_HEAD,
                ItemRegHandler.STONE_HOE_HEAD,

                ItemRegHandler.COPPER_SWORD_BLADE,
                ItemRegHandler.COPPER_SPEAR_TIP,
                ItemRegHandler.COPPER_SHOVEL_HEAD,
                ItemRegHandler.COPPER_PICKAXE_HEAD,
                ItemRegHandler.COPPER_AXE_HEAD,
                ItemRegHandler.COPPER_HOE_HEAD,

                ItemRegHandler.IRON_SWORD_BLADE,
                ItemRegHandler.IRON_SPEAR_TIP,
                ItemRegHandler.IRON_SHOVEL_HEAD,
                ItemRegHandler.IRON_PICKAXE_HEAD,
                ItemRegHandler.IRON_AXE_HEAD,
                ItemRegHandler.IRON_HOE_HEAD,

                ItemRegHandler.GOLD_SWORD_BLADE,
                ItemRegHandler.GOLD_SPEAR_TIP,
                ItemRegHandler.GOLD_SHOVEL_HEAD,
                ItemRegHandler.GOLD_PICKAXE_HEAD,
                ItemRegHandler.GOLD_AXE_HEAD,
                ItemRegHandler.GOLD_HOE_HEAD,

                ItemRegHandler.DIAMOND_SWORD_BLADE,
                ItemRegHandler.DIAMOND_SPEAR_TIP,
                ItemRegHandler.DIAMOND_SHOVEL_HEAD,
                ItemRegHandler.DIAMOND_PICKAXE_HEAD,
                ItemRegHandler.DIAMOND_AXE_HEAD,
                ItemRegHandler.DIAMOND_HOE_HEAD,

                ItemRegHandler.LAPIS_LAZULI_SWORD_BLADE,
                ItemRegHandler.LAPIS_LAZULI_SPEAR_TIP,
                ItemRegHandler.LAPIS_LAZULI_SHOVEL_HEAD,
                ItemRegHandler.LAPIS_LAZULI_PICKAXE_HEAD,
                ItemRegHandler.LAPIS_LAZULI_AXE_HEAD,
                ItemRegHandler.LAPIS_LAZULI_HOE_HEAD,

                ItemRegHandler.REDSTONE_SWORD_BLADE,
                ItemRegHandler.REDSTONE_SPEAR_TIP,
                ItemRegHandler.REDSTONE_SHOVEL_HEAD,
                ItemRegHandler.REDSTONE_PICKAXE_HEAD,
                ItemRegHandler.REDSTONE_AXE_HEAD,
                ItemRegHandler.REDSTONE_HOE_HEAD,

                ItemRegHandler.EMERALD_SWORD_BLADE,
                ItemRegHandler.EMERALD_SPEAR_TIP,
                ItemRegHandler.EMERALD_SHOVEL_HEAD,
                ItemRegHandler.EMERALD_PICKAXE_HEAD,
                ItemRegHandler.EMERALD_AXE_HEAD,
                ItemRegHandler.EMERALD_HOE_HEAD,

                ItemRegHandler.QUARTZ_SWORD_BLADE,
                ItemRegHandler.QUARTZ_SPEAR_TIP,
                ItemRegHandler.QUARTZ_SHOVEL_HEAD,
                ItemRegHandler.QUARTZ_PICKAXE_HEAD,
                ItemRegHandler.QUARTZ_AXE_HEAD,
                ItemRegHandler.QUARTZ_HOE_HEAD,

                ItemRegHandler.SMOKED_QUARTZ_SWORD_BLADE,
                ItemRegHandler.SMOKED_QUARTZ_SPEAR_TIP,
                ItemRegHandler.SMOKED_QUARTZ_SHOVEL_HEAD,
                ItemRegHandler.SMOKED_QUARTZ_PICKAXE_HEAD,
                ItemRegHandler.SMOKED_QUARTZ_AXE_HEAD,
                ItemRegHandler.SMOKED_QUARTZ_HOE_HEAD,

                ItemRegHandler.BURNT_QUARTZ_SWORD_BLADE,
                ItemRegHandler.BURNT_QUARTZ_SPEAR_TIP,
                ItemRegHandler.BURNT_QUARTZ_SHOVEL_HEAD,
                ItemRegHandler.BURNT_QUARTZ_PICKAXE_HEAD,
                ItemRegHandler.BURNT_QUARTZ_AXE_HEAD,
                ItemRegHandler.BURNT_QUARTZ_HOE_HEAD,
        };

        for (Item item : flatTips) {
            itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }

        //Tool Upgrade Template
        itemModelGenerators.generateFlatItem(ItemRegHandler.BASE_TEMPLATE, ModelTemplates.FLAT_ITEM);

        Item[] flatToolWeapon = {
                //Sword
                ItemRegHandler.EMERALD_SWORD,
                ItemRegHandler.LAPIS_LAZULI_SWORD,
                ItemRegHandler.REDSTONE_SWORD,
                ItemRegHandler.QUARTZ_SWORD,
                ItemRegHandler.SMOKED_QUARTZ_SWORD,
                ItemRegHandler.BURNT_QUARTZ_SWORD,
                ItemRegHandler.EMPOWERED_NETHERITE_SWORD,

                //Shovel
                ItemRegHandler.EMERALD_SHOVEL,
                ItemRegHandler.LAPIS_LAZULI_SHOVEL,
                ItemRegHandler.REDSTONE_SHOVEL,
                ItemRegHandler.QUARTZ_SHOVEL,
                ItemRegHandler.SMOKED_QUARTZ_SHOVEL,
                ItemRegHandler.BURNT_QUARTZ_SHOVEL,
                ItemRegHandler.EMPOWERED_NETHERITE_SHOVEL,

                //Pickaxe
                ItemRegHandler.EMERALD_PICKAXE,
                ItemRegHandler.LAPIS_LAZULI_PICKAXE,
                ItemRegHandler.REDSTONE_PICKAXE,
                ItemRegHandler.QUARTZ_PICKAXE,
                ItemRegHandler.SMOKED_QUARTZ_PICKAXE,
                ItemRegHandler.BURNT_QUARTZ_PICKAXE,
                ItemRegHandler.EMPOWERED_NETHERITE_PICKAXE,

                //Axe
                ItemRegHandler.EMERALD_AXE,
                ItemRegHandler.LAPIS_LAZULI_AXE,
                ItemRegHandler.REDSTONE_AXE,
                ItemRegHandler.QUARTZ_AXE,
                ItemRegHandler.SMOKED_QUARTZ_AXE,
                ItemRegHandler.BURNT_QUARTZ_AXE,
                ItemRegHandler.EMPOWERED_NETHERITE_AXE,

                //Hoes
                ItemRegHandler.EMERALD_HOE,
                ItemRegHandler.LAPIS_LAZULI_HOE,
                ItemRegHandler.REDSTONE_HOE,
                ItemRegHandler.QUARTZ_HOE,
                ItemRegHandler.SMOKED_QUARTZ_HOE,
                ItemRegHandler.BURNT_QUARTZ_HOE,
                ItemRegHandler.EMPOWERED_NETHERITE_HOE,
        };

        for (Item item : flatToolWeapon) {
            itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }

        Item[] flatSpearWeapon = {
            //Spears
            ItemRegHandler.EMERALD_SPEAR,
            ItemRegHandler.LAPIS_LAZULI_SPEAR,
            ItemRegHandler.REDSTONE_SPEAR,
            ItemRegHandler.QUARTZ_SPEAR,
            ItemRegHandler.SMOKED_QUARTZ_SPEAR,
            ItemRegHandler.BURNT_QUARTZ_SPEAR,
            ItemRegHandler.EMPOWERED_NETHERITE_SPEAR,
        };

        for (Item item : flatSpearWeapon) {
            itemModelGenerators.generateSpear(item);
        }

        //Helmet
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMERALD_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.LAPIS_LAZULI_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.ARMADILLO_SCUTE_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMPOWERED_NETHERITE_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.REINFORCED_LEATHER_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());

        //Chestplate
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMERALD_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.LAPIS_LAZULI_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.ARMADILLO_SCUTE_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMPOWERED_NETHERITE_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.REINFORCED_LEATHER_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());

        //Leggings
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMERALD_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.LAPIS_LAZULI_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.ARMADILLO_SCUTE_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMPOWERED_NETHERITE_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.REINFORCED_LEATHER_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());

        //Boots
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMERALD_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.LAPIS_LAZULI_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.ARMADILLO_SCUTE_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.EMPOWERED_NETHERITE_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
        itemModelGenerators.generateTrimmableItem(ItemRegHandler.REINFORCED_LEATHER_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
    }

    public void customBlockSetModelGen (Block blockBase, Block stairsResult, Block slabResult, Block wallResult, String textureSuffix, BlockModelGenerators blockModelGenerators){
        if (stairsResult != null) {
            customStairsModelGen(blockBase, stairsResult, textureSuffix, blockModelGenerators);
        }
        if (slabResult != null) {
            customSlabModelGen(blockBase, slabResult, textureSuffix, blockModelGenerators);
        }
        if (wallResult != null) {
            customWallModelGen(blockBase, wallResult, textureSuffix, blockModelGenerators);
        }
    }

    public void customWoodenSetModelGen (Block blockBase, Block stairsResult, Block slabResult, Block wallResult, String textureSuffix, BlockModelGenerators blockModelGenerators){
        customStairsModelGen(blockBase, stairsResult, textureSuffix, blockModelGenerators);
        customSlabModelGen(blockBase, slabResult, textureSuffix, blockModelGenerators);
        customFenceModelGen(blockBase, wallResult, textureSuffix, blockModelGenerators);
    }

    public void customFenceModelGen (Block blockBase, Block blockResult, String textureSuffix, BlockModelGenerators blockModelGenerators){
        Identifier blockId = ModelLocationUtils.getModelLocation(blockBase);

        String updatedPath = blockId.getPath().replace("_wood", "_log");
        updatedPath = updatedPath.replace("_hyphae", "_stem");

        Identifier updatedBlockId = Identifier.fromNamespaceAndPath(blockId.getNamespace(), updatedPath);

        Material blockTexture = new Material(updatedBlockId);

        TextureMapping fenceTextures = new TextureMapping()
                .put(TextureSlot.TEXTURE, blockTexture)
                .put(TextureSlot.PARTICLE, blockTexture);

        Identifier post = ModelTemplates.FENCE_POST.create(blockResult, fenceTextures, blockModelGenerators.modelOutput);
        Identifier side = ModelTemplates.FENCE_SIDE.create(blockResult, fenceTextures, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(
                BlockModelGenerators.createFence(
                        blockResult,
                        BlockModelGenerators.plainVariant(post),
                        BlockModelGenerators.plainVariant(side)
                )
        );

        ModelTemplates.FENCE_INVENTORY.create(
                ModelLocationUtils.getModelLocation(blockResult),
                fenceTextures,
                blockModelGenerators.modelOutput
        );
    }

    public void customWallModelGen (Block blockBase, Block blockResult, String textureSuffix, BlockModelGenerators blockModelGenerators){
        Material blockTexture = TextureMapping.getBlockTexture(blockBase, textureSuffix);

        TextureMapping wallTextures = new TextureMapping()
                .put(TextureSlot.WALL, blockTexture)
                .put(TextureSlot.PARTICLE, blockTexture);


        Identifier post = ModelTemplates.WALL_POST.create(blockResult, wallTextures, blockModelGenerators.modelOutput);
        Identifier low  = ModelTemplates.WALL_LOW_SIDE.create(blockResult, wallTextures, blockModelGenerators.modelOutput);
        Identifier tall = ModelTemplates.WALL_TALL_SIDE.create(blockResult, wallTextures, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(
                BlockModelGenerators.createWall(
                        blockResult,
                        BlockModelGenerators.plainVariant(post),
                        BlockModelGenerators.plainVariant(low),
                        BlockModelGenerators.plainVariant(tall)
                )
        );

        ModelTemplates.WALL_INVENTORY.create(
                ModelLocationUtils.getModelLocation(blockResult),
                wallTextures,
                blockModelGenerators.modelOutput
        );
    }

    public void customStairsModelGen(Block blockBase, Block blockResult, String textureSuffix, BlockModelGenerators blockModelGenerators) {
        Identifier blockId = ModelLocationUtils.getModelLocation(blockBase);

        String updatedPath = blockId.getPath().replace("_wood", "_log");
        updatedPath = updatedPath.replace("_hyphae", "_stem");

        Identifier updatedBlockId = Identifier.fromNamespaceAndPath(blockId.getNamespace(), updatedPath);

        Material blockTexture = new Material(updatedBlockId);

        TextureMapping stairTextures = new TextureMapping()
                .put(TextureSlot.BOTTOM, blockTexture)
                .put(TextureSlot.TOP, blockTexture)
                .put(TextureSlot.SIDE, blockTexture)
                .put(TextureSlot.PARTICLE, blockTexture);

        Identifier straight = ModelTemplates.STAIRS_STRAIGHT.create(blockResult, stairTextures, blockModelGenerators.modelOutput);
        Identifier inner    = ModelTemplates.STAIRS_INNER.create(blockResult, stairTextures, blockModelGenerators.modelOutput);
        Identifier outer    = ModelTemplates.STAIRS_OUTER.create(blockResult, stairTextures, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(
                BlockModelGenerators.createStairs(
                        blockResult,
                        BlockModelGenerators.plainVariant(inner),
                        BlockModelGenerators.plainVariant(straight),
                        BlockModelGenerators.plainVariant(outer))
        );
    }

    public void customSlabModelGen(Block blockBase, Block blockResult, String textureSuffix, BlockModelGenerators blockModelGenerators) {
        Identifier blockId = ModelLocationUtils.getModelLocation(blockBase);

        String updatedPath = blockId.getPath().replace("_wood", "_log");
        updatedPath = updatedPath.replace("_hyphae", "_stem");

        Identifier updatedBlockId = Identifier.fromNamespaceAndPath(blockId.getNamespace(), updatedPath);

        Material blockTexture = new Material(updatedBlockId);

        TextureMapping slabTextures = new TextureMapping()
                .put(TextureSlot.BOTTOM, blockTexture)
                .put(TextureSlot.TOP, blockTexture)
                .put(TextureSlot.SIDE, blockTexture)
                .put(TextureSlot.PARTICLE, blockTexture);

        Identifier bottom = ModelTemplates.SLAB_BOTTOM.create(blockResult, slabTextures, blockModelGenerators.modelOutput);
        Identifier top    = ModelTemplates.SLAB_TOP.create(blockResult, slabTextures, blockModelGenerators.modelOutput);

        Identifier doubleSlab = ModelLocationUtils.getModelLocation(blockBase);

        blockModelGenerators.blockStateOutput.accept(
                BlockModelGenerators.createSlab(
                        blockResult,
                        BlockModelGenerators.plainVariant(bottom),
                        BlockModelGenerators.plainVariant(top),
                        BlockModelGenerators.plainVariant(doubleSlab)
                )
        );
    }

    public void cropBarrelDataGen(Block blockResult, BlockModelGenerators blockModelGenerators){
        blockModelGenerators.createTrivialBlock(blockResult, TexturedModel.createDefault(
                block -> new TextureMapping()
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(Blocks.BARREL, "_bottom"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side")),
                ModelTemplates.CUBE_BOTTOM_TOP
        ));
    }

    public void customCutSandstoneStairsModelGen(Block blockSide, Block blockTop, Block blockBottom, Block blockResult, String topSuffix, String bottomSuffix, BlockModelGenerators blockModelGenerators) {
        Material blockTexture = TextureMapping.getBlockTexture(blockSide);
        Material topTexture = TextureMapping.getBlockTexture(blockTop, topSuffix);
        Material bottomTexture = TextureMapping.getBlockTexture(blockBottom, bottomSuffix);

        TextureMapping stairTextures = new TextureMapping()
                .put(TextureSlot.BOTTOM, bottomTexture)
                .put(TextureSlot.TOP, topTexture)
                .put(TextureSlot.SIDE, blockTexture)
                .put(TextureSlot.PARTICLE, blockTexture);

        Identifier straight = ModelTemplates.STAIRS_STRAIGHT.create(blockResult, stairTextures, blockModelGenerators.modelOutput);
        Identifier inner    = ModelTemplates.STAIRS_INNER.create(blockResult, stairTextures, blockModelGenerators.modelOutput);
        Identifier outer    = ModelTemplates.STAIRS_OUTER.create(blockResult, stairTextures, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(
                BlockModelGenerators.createStairs(
                        blockResult,
                        BlockModelGenerators.plainVariant(inner),
                        BlockModelGenerators.plainVariant(straight),
                        BlockModelGenerators.plainVariant(outer))
        );
    }

}
