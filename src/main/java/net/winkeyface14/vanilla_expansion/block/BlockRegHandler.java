package net.winkeyface14.vanilla_expansion.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.winkeyface14.vanilla_expansion.VanillaExpansion;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public class BlockRegHandler {
    public static final Map<DyeColor, Block> DYED_TERRACOTTA_STAIRS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Block> DYED_TERRACOTTA_SLAB = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Block> DYED_TERRACOTTA_WALL = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Block> DYED_WOOL_WALL = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Block> DYED_CONCRETE_WALL = new EnumMap<>(DyeColor.class);

    // Full Blocks
    public static final Block CHARCOAL_BLOCK = registerBlock("charcoal_block", properties -> new Block(properties
            .strength(5.0f, 6.0f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block EMPOWERED_NETHERITE_BLOCK = registerBlock("empowered_netherite_block", properties -> new Block(properties
            .strength(50.0f,1200.0f)
            .sound(BlockSoundSets.NETHERITE_BLOCK)
            .requiresCorrectToolForDrops()));
    public static final Block BARREL_OF_APPLES_BLOCK = registerBlock("barrel_of_apples", properties -> new RotatedPillarBlock(properties
            .strength(1.0f, 4.0f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BARREL_OF_POTATOES_BLOCK = registerBlock("barrel_of_potatoes", properties -> new RotatedPillarBlock(properties
            .strength(1.0f, 4.0f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BARREL_OF_CARROTS_BLOCK = registerBlock("barrel_of_carrots", properties -> new RotatedPillarBlock(properties
            .strength(1.0f, 4.0f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BARREL_OF_CHORUS_BLOCK = registerBlock("barrel_of_chorus_fruits", properties -> new RotatedPillarBlock(properties
            .strength(1.0f, 4.0f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BARREL_OF_SWEETBERRIES_BLOCK = registerBlock("barrel_of_sweet_berries", properties -> new RotatedPillarBlock(properties
            .strength(1.0f, 4.0f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BARREL_OF_BEETROOTS_BLOCK = registerBlock("barrel_of_beetroots", properties -> new RotatedPillarBlock(properties
            .strength(1.0f, 4.0f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BUNDLED_STICKS_BLOCK = registerBlock("block_of_bundled_sticks", properties -> new RotatedPillarBlock(properties
            .strength(0.5f, 4.0f)
            .sound(BlockSoundSets.WOOD)));

    //Fired Bricks
    public static final Block FIRED_BRICKS = registerBlock("fired_bricks", properties -> new Block(properties
            .strength(2.0f, 6.0f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block FIRED_BRICK_STAIRS = registerBlock("fired_brick_stairs", properties -> new StairBlock(BlockRegHandler.FIRED_BRICKS.defaultBlockState(),
            properties.strength(2.0f, 6.0f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block FIRED_BRICK_SLAB = registerBlock("fired_brick_slab", properties -> new SlabBlock(properties.strength(2.0f, 6.0f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block FIRED_BRICK_WALL = registerBlock("fired_brick_wall", properties -> new WallBlock(properties
            .strength(2.0f, 6.0f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Smooth Stone
    public static final Block SMOOTH_STONE_STAIRS = registerBlock("smooth_stone_stairs", properties -> new StairBlock(Blocks.QUARTZ_BRICKS.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_STONE_WALL = registerBlock("smooth_stone_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Smooth Sandstone
    public static final Block SMOOTH_SANDSTONE_WALL = registerBlock("smooth_sandstone_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_RED_SANDSTONE_WALL = registerBlock("smooth_red_sandstone_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Cut Sandstone
    public static final Block CUT_SANDSTONE_STAIRS = registerBlock("cut_sandstone_stairs", properties -> new StairBlock(Blocks.QUARTZ_BRICKS.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block CUT_SANDSTONE_WALL = registerBlock("cut_sandstone_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Cut Red Sandstone
    public static final Block CUT_RED_SANDSTONE_STAIRS = registerBlock("cut_red_sandstone_stairs", properties -> new StairBlock(Blocks.QUARTZ_BRICKS.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block CUT_RED_SANDSTONE_WALL = registerBlock("cut_red_sandstone_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Regular Quartz
    public static final Block QUARTZ_BRICK_STAIRS = registerBlock("quartz_brick_stairs", properties -> new StairBlock(Blocks.QUARTZ_BRICKS.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));

    public static final Block QUARTZ_BRICK_SLAB = registerBlock("quartz_brick_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    public static final Block QUARTZ_WALL = registerBlock("quartz_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_QUARTZ_WALL = registerBlock("smooth_quartz_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block QUARTZ_BRICK_WALL = registerBlock("quartz_brick_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Smoked Quartz
    public static final Block SMOKED_QUARTZ_BLOCK = registerBlock("smoked_quartz_block", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_SMOKED_QUARTZ = registerBlock("smooth_smoked_quartz", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOKED_QUARTZ_BRICKS = registerBlock("smoked_quartz_bricks", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOKED_QUARTZ_PILLAR = registerBlock("smoked_quartz_pillar", properties -> new RotatedPillarBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block CHISELED_SMOKED_QUARTZ_BLOCK = registerBlock("chiseled_smoked_quartz_block", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    public static final Block SMOKED_QUARTZ_STAIRS = registerBlock("smoked_quartz_stairs", properties -> new StairBlock(BlockRegHandler.SMOKED_QUARTZ_BLOCK.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_SMOKED_QUARTZ_STAIRS = registerBlock("smooth_smoked_quartz_stairs", properties -> new StairBlock(BlockRegHandler.SMOOTH_SMOKED_QUARTZ.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block SMOKED_QUARTZ_BRICK_STAIRS = registerBlock("smoked_quartz_brick_stairs", properties -> new StairBlock(BlockRegHandler.SMOKED_QUARTZ_BRICKS.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));

    public static final Block SMOKED_QUARTZ_SLAB = registerBlock("smoked_quartz_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_SMOKED_QUARTZ_SLAB = registerBlock("smooth_smoked_quartz_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOKED_QUARTZ_BRICK_SLAB = registerBlock("smoked_quartz_brick_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    public static final Block SMOKED_QUARTZ_WALL = registerBlock("smoked_quartz_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOKED_QUARTZ_BRICK_WALL = registerBlock("smoked_quartz_brick_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_SMOKED_QUARTZ_WALL = registerBlock("smooth_smoked_quartz_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Burned Quartz
    public static final Block BURNT_QUARTZ_BLOCK = registerBlock("burnt_quartz_block", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_PILLAR = registerBlock("burnt_quartz_pillar", properties -> new RotatedPillarBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_BURNT_QUARTZ = registerBlock("smooth_burnt_quartz", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_BRICKS = registerBlock("burnt_quartz_bricks", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block CHISELED_BURNT_QUARTZ_BLOCK = registerBlock("chiseled_burnt_quartz_block", properties -> new Block(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_STAIRS = registerBlock("burnt_quartz_stairs", properties -> new StairBlock(BlockRegHandler.BURNT_QUARTZ_BLOCK.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_BURNT_QUARTZ_STAIRS = registerBlock("smooth_burnt_quartz_stairs", properties -> new StairBlock(BlockRegHandler.SMOOTH_BURNT_QUARTZ.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_BRICK_STAIRS = registerBlock("burnt_quartz_brick_stairs", properties -> new StairBlock(BlockRegHandler.BURNT_QUARTZ_BRICKS.defaultBlockState(),
            properties.strength(0.8f,0.8f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_SLAB = registerBlock("burnt_quartz_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_BURNT_QUARTZ_SLAB = registerBlock("smooth_burnt_quartz_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_BRICK_SLAB = registerBlock("burnt_quartz_brick_slab", properties -> new SlabBlock(properties.strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_WALL = registerBlock("burnt_quartz_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block BURNT_QUARTZ_BRICK_WALL = registerBlock("burnt_quartz_brick_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_BURNT_QUARTZ_WALL = registerBlock("smooth_burnt_quartz_wall", properties -> new WallBlock(properties
            .strength(0.8f,0.8f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Wood Sets
    public static final Block OAK_WOOD_SLAB = registerBlock("oak_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block OAK_WOOD_STAIRS = registerBlock("oak_wood_stairs", properties -> new StairBlock(Blocks.OAK_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block OAK_WOOD_FENCE = registerBlock("oak_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block SPRUCE_WOOD_SLAB = registerBlock("spruce_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block SPRUCE_WOOD_STAIRS = registerBlock("spruce_wood_stairs", properties -> new StairBlock(Blocks.SPRUCE_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block SPRUCE_WOOD_FENCE = registerBlock("spruce_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block BIRCH_WOOD_SLAB = registerBlock("birch_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block BIRCH_WOOD_STAIRS = registerBlock("birch_wood_stairs", properties -> new StairBlock(Blocks.BIRCH_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block BIRCH_WOOD_FENCE = registerBlock("birch_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block JUNGLE_WOOD_SLAB = registerBlock("jungle_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block JUNGLE_WOOD_STAIRS = registerBlock("jungle_wood_stairs", properties -> new StairBlock(Blocks.JUNGLE_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block JUNGLE_WOOD_FENCE = registerBlock("jungle_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block ACACIA_WOOD_SLAB = registerBlock("acacia_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block ACACIA_WOOD_STAIRS = registerBlock("acacia_wood_stairs", properties -> new StairBlock(Blocks.ACACIA_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block ACACIA_WOOD_FENCE = registerBlock("acacia_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block DARK_OAK_WOOD_SLAB = registerBlock("dark_oak_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block DARK_OAK_WOOD_STAIRS = registerBlock("dark_oak_wood_stairs", properties -> new StairBlock(Blocks.DARK_OAK_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block DARK_OAK_WOOD_FENCE = registerBlock("dark_oak_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block MANGROVE_WOOD_SLAB = registerBlock("mangrove_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block MANGROVE_WOOD_STAIRS = registerBlock("mangrove_wood_stairs", properties -> new StairBlock(Blocks.MANGROVE_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block MANGROVE_WOOD_FENCE = registerBlock("mangrove_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block CHERRY_WOOD_SLAB = registerBlock("cherry_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block CHERRY_WOOD_STAIRS = registerBlock("cherry_wood_stairs", properties -> new StairBlock(Blocks.CHERRY_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.CHERRY_WOOD)));
    public static final Block CHERRY_WOOD_FENCE = registerBlock("cherry_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block PALE_OAK_WOOD_SLAB = registerBlock("pale_oak_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block PALE_OAK_WOOD_STAIRS = registerBlock("pale_oak_wood_stairs", properties -> new StairBlock(Blocks.PALE_OAK_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block PALE_OAK_WOOD_FENCE = registerBlock("pale_oak_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block CRIMSON_HYPHAE_SLAB = registerBlock("crimson_hyphae_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));
    public static final Block CRIMSON_HYPHAE_STAIRS = registerBlock("crimson_hyphae_stairs", properties -> new StairBlock(Blocks.CRIMSON_HYPHAE.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.STEM)));
    public static final Block CRIMSON_HYPHAE_FENCE = registerBlock("crimson_hyphae_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));

    public static final Block WARPED_HYPHAE_SLAB = registerBlock("warped_hyphae_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));
    public static final Block WARPED_HYPHAE_STAIRS = registerBlock("warped_hyphae_stairs", properties -> new StairBlock(Blocks.WARPED_HYPHAE.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.STEM)));
    public static final Block WARPED_HYPHAE_FENCE = registerBlock("warped_hyphae_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));

    public static final Block POPLAR_WOOD_SLAB = registerBlock("poplar_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block POPLAR_WOOD_STAIRS = registerBlock("poplar_wood_stairs", properties -> new StairBlock(Blocks.POPLAR_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block POPLAR_WOOD_FENCE = registerBlock("poplar_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    //Stripped Wood
    public static final Block STRIPPED_OAK_WOOD_SLAB = registerBlock("stripped_oak_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_OAK_WOOD_STAIRS = registerBlock("stripped_oak_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_OAK_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_OAK_WOOD_FENCE = registerBlock("stripped_oak_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_SPRUCE_WOOD_SLAB = registerBlock("stripped_spruce_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_SPRUCE_WOOD_STAIRS = registerBlock("stripped_spruce_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_SPRUCE_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_SPRUCE_WOOD_FENCE = registerBlock("stripped_spruce_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_BIRCH_WOOD_SLAB = registerBlock("stripped_birch_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_BIRCH_WOOD_STAIRS = registerBlock("stripped_birch_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_BIRCH_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_BIRCH_WOOD_FENCE = registerBlock("stripped_birch_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_JUNGLE_WOOD_SLAB = registerBlock("stripped_jungle_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_JUNGLE_WOOD_STAIRS = registerBlock("stripped_jungle_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_JUNGLE_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_JUNGLE_WOOD_FENCE = registerBlock("stripped_jungle_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_ACACIA_WOOD_SLAB = registerBlock("stripped_acacia_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_ACACIA_WOOD_STAIRS = registerBlock("stripped_acacia_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_ACACIA_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_ACACIA_WOOD_FENCE = registerBlock("stripped_acacia_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_DARK_OAK_WOOD_SLAB = registerBlock("stripped_dark_oak_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_DARK_OAK_WOOD_STAIRS = registerBlock("stripped_dark_oak_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_DARK_OAK_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_DARK_OAK_WOOD_FENCE = registerBlock("stripped_dark_oak_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_MANGROVE_WOOD_SLAB = registerBlock("stripped_mangrove_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_MANGROVE_WOOD_STAIRS = registerBlock("stripped_mangrove_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_MANGROVE_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_MANGROVE_WOOD_FENCE = registerBlock("stripped_mangrove_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_CHERRY_WOOD_SLAB = registerBlock("stripped_cherry_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_CHERRY_WOOD_STAIRS = registerBlock("stripped_cherry_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_CHERRY_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.CHERRY_WOOD)));
    public static final Block STRIPPED_CHERRY_WOOD_FENCE = registerBlock("stripped_cherry_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_PALE_OAK_WOOD_SLAB = registerBlock("stripped_pale_oak_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_PALE_OAK_WOOD_STAIRS = registerBlock("stripped_pale_oak_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_PALE_OAK_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_PALE_OAK_WOOD_FENCE = registerBlock("stripped_pale_oak_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    public static final Block STRIPPED_CRIMSON_HYPHAE_SLAB = registerBlock("stripped_crimson_hyphae_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));
    public static final Block STRIPPED_CRIMSON_HYPHAE_STAIRS = registerBlock("stripped_crimson_hyphae_stairs", properties -> new StairBlock(Blocks.STRIPPED_CRIMSON_HYPHAE.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.STEM)));
    public static final Block STRIPPED_CRIMSON_HYPHAE_FENCE = registerBlock("stripped_crimson_hyphae_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));

    public static final Block STRIPPED_WARPED_HYPHAE_SLAB = registerBlock("stripped_warped_hyphae_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));
    public static final Block STRIPPED_WARPED_HYPHAE_STAIRS = registerBlock("stripped_warped_hyphae_stairs", properties -> new StairBlock(Blocks.STRIPPED_WARPED_HYPHAE.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.STEM)));
    public static final Block STRIPPED_WARPED_HYPHAE_FENCE = registerBlock("stripped_warped_hyphae_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.STEM)));

    public static final Block STRIPPED_POPLAR_WOOD_SLAB = registerBlock("stripped_poplar_wood_slab", properties -> new SlabBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_POPLAR_WOOD_STAIRS = registerBlock("stripped_poplar_wood_stairs", properties -> new StairBlock(Blocks.STRIPPED_POPLAR_WOOD.defaultBlockState(),
            properties.strength(2f,2f)
                    .sound(BlockSoundSets.WOOD)));
    public static final Block STRIPPED_POPLAR_WOOD_FENCE = registerBlock("stripped_poplar_wood_fence", properties -> new FenceBlock(properties.strength(2f,2f)
            .sound(BlockSoundSets.WOOD)));

    //Dyed Blocks
    //Terracotta
    public static final Block TERRACOTTA_STAIRS = registerBlock("terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties
            .strength(1.25f,4.2f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    public static void registerDyedStairs() {
        for (DyeColor color : DyeColor.values()) {
            String blockTerracotta = color.getName() + "_terracotta_stairs";
            String blockWool = color.getName() + "_wool_stairs";
            String blockConcrete = color.getName() + "_concrete_stairs";

            Block baseTerracotta = BuiltInRegistries.BLOCK.getValue(
                    Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_terracotta")
            );
            Block baseWool = BuiltInRegistries.BLOCK.getValue(
                    Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_wool")
            );
            Block baseConcrete = BuiltInRegistries.BLOCK.getValue(
                    Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_concrete")
            );

            Block stairsTerracotta = registerBlock(blockTerracotta, properties ->
                    new StairBlock(baseTerracotta.defaultBlockState(), properties
                            .strength(1.25f, 4.2f)
                            .sound(BlockSoundSets.STONE)
                            .requiresCorrectToolForDrops())
            );

            DYED_TERRACOTTA_STAIRS.put(color, stairsTerracotta);
        }
    }

    public static final Block TERRACOTTA_SLAB = registerBlock("terracotta_slab", properties -> new SlabBlock(properties
            .strength(1.25f,4.2f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    public static void registerDyedSlabs() {
        for (DyeColor color : DyeColor.values()) {
            String blockTerracotta = color.getName() + "_terracotta_slab";
            String blockWool = color.getName() + "_wool_slab";
            String blockConcrete = color.getName() + "_concrete_slab";

            Block slabTerracotta = registerBlock(blockTerracotta, properties ->
                    new SlabBlock(properties
                            .strength(1.25f, 4.2f)
                            .sound(BlockSoundSets.STONE)
                            .requiresCorrectToolForDrops())
            );

            DYED_TERRACOTTA_SLAB.put(color, slabTerracotta);
        }
    }

    public static final Block TERRACOTTA_WALL = registerBlock("terracotta_wall", properties -> new WallBlock(properties
            .strength(1.25f,4.2f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    public static void registerDyedWall() {
        for (DyeColor color : DyeColor.values()) {
            String blockTerracotta = color.getName() + "_terracotta_wall";
            String blockWool = color.getName() + "_wool_wall";
            String blockConcrete = color.getName() + "_concrete_wall";

            Block wallTerracotta = registerBlock(blockTerracotta, properties ->
                    new WallBlock(properties
                            .strength(1.25f, 4.2f)
                            .sound(BlockSoundSets.STONE)
                            .requiresCorrectToolForDrops())
            );
            Block wallWool = registerBlock(blockWool, properties ->
                    new WallBlock(properties
                            .strength(0.8f, 0.8f)
                            .sound(BlockSoundSets.WOOL)
                            .requiresCorrectToolForDrops())
            );
            Block wallConcrete = registerBlock(blockConcrete, properties ->
                    new WallBlock(properties
                            .strength(1.8f, 1.8f)
                            .sound(BlockSoundSets.STONE)
                            .requiresCorrectToolForDrops())
            );

            DYED_TERRACOTTA_WALL.put(color, wallTerracotta);
            DYED_WOOL_WALL.put(color, wallWool);
            DYED_CONCRETE_WALL.put(color, wallConcrete);
        }
    }

    //0.4.x Additions
    //Snow Block Sets
    public static final Block SNOW_STAIRS = registerBlock("snow_stairs", properties -> new StairBlock(Blocks.SNOW.defaultBlockState(),
            properties.strength(0.2f, 0.2f)
                    .sound(BlockSoundSets.SNOW)
                    .requiresCorrectToolForDrops()));
    public static final Block SNOW_SLAB = registerBlock("snow_slab", properties -> new SlabBlock(properties.strength(0.2f, 0.2f)
            .sound(BlockSoundSets.SNOW)
            .requiresCorrectToolForDrops()));
    public static final Block SNOW_WALL = registerBlock("snow_wall", properties -> new WallBlock(properties
            .strength(0.2f, 0.2f)
            .sound(BlockSoundSets.SNOW)
            .requiresCorrectToolForDrops()));

    //Smooth Basalt Block Sets
    public static final Block SMOOTH_BASALT_STAIRS = registerBlock("smooth_basalt_stairs", properties -> new StairBlock(Blocks.SMOOTH_BASALT.defaultBlockState(),
            properties.strength(1.25f, 4.2f)
                    .sound(BlockSoundSets.BASALT)
                    .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_BASALT_SLAB = registerBlock("smooth_basalt_slab", properties -> new SlabBlock(properties.strength(1.25f, 4.2f)
            .sound(BlockSoundSets.BASALT)
            .requiresCorrectToolForDrops()));
    public static final Block SMOOTH_BASALT_WALL = registerBlock("smooth_basalt_wall", properties -> new WallBlock(properties
            .strength(1.25f, 4.2f)
            .sound(BlockSoundSets.BASALT)
            .requiresCorrectToolForDrops()));

    //Dirt Block Sets
    public static final Block DIRT_STAIRS = registerBlock("dirt_stairs", properties -> new StairBlock(Blocks.DIRT.defaultBlockState(),
            properties.strength(0.5f, 0.5f)
                    .sound(BlockSoundSets.GRAVEL)
                    .requiresCorrectToolForDrops()));
    public static final Block DIRT_SLAB = registerBlock("dirt_slab", properties -> new SlabBlock(properties.strength(0.5f, 0.5f)
            .sound(BlockSoundSets.GRAVEL)
            .requiresCorrectToolForDrops()));
    public static final Block DIRT_WALL = registerBlock("dirt_wall", properties -> new WallBlock(properties
            .strength(0.5f, 0.5f)
            .sound(BlockSoundSets.GRAVEL)
            .requiresCorrectToolForDrops()));

    //Coarse Dirt Block Sets
    public static final Block COARSE_DIRT_STAIRS = registerBlock("coarse_dirt_stairs", properties -> new StairBlock(Blocks.COARSE_DIRT.defaultBlockState(),
            properties.strength(0.5f, 0.5f)
                    .sound(BlockSoundSets.GRAVEL)
                    .requiresCorrectToolForDrops()));
    public static final Block COARSE_DIRT_SLAB = registerBlock("coarse_dirt_slab", properties -> new SlabBlock(properties.strength(0.5f, 0.5f)
            .sound(BlockSoundSets.GRAVEL)
            .requiresCorrectToolForDrops()));
    public static final Block COARSE_DIRT_WALL = registerBlock("coarse_dirt_wall", properties -> new WallBlock(properties
            .strength(0.5f, 0.5f)
            .sound(BlockSoundSets.GRAVEL)
            .requiresCorrectToolForDrops()));

    //Rooted Dirt Block Sets
    public static final Block ROOTED_DIRT_STAIRS = registerBlock("rooted_dirt_stairs", properties -> new StairBlock(Blocks.ROOTED_DIRT.defaultBlockState(),
            properties.strength(0.5f, 0.5f)
                    .sound(BlockSoundSets.ROOTED_DIRT)
                    .requiresCorrectToolForDrops()));
    public static final Block ROOTED_DIRT_SLAB = registerBlock("rooted_dirt_slab", properties -> new SlabBlock(properties.strength(0.5f, 0.5f)
            .sound(BlockSoundSets.ROOTED_DIRT)
            .requiresCorrectToolForDrops()));
    public static final Block ROOTED_DIRT_WALL = registerBlock("rooted_dirt_wall", properties -> new WallBlock(properties
            .strength(0.5f, 0.5f)
            .sound(BlockSoundSets.ROOTED_DIRT)
            .requiresCorrectToolForDrops()));

    //Stone Wall
    public static final Block STONE_WALL = registerBlock("stone_wall", properties -> new WallBlock(properties
            .strength(1.5f, 6f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));

    //Cracked Stone Bricks Block Sets
    public static final Block CRACKED_STONE_BRICKS_STAIRS = registerBlock("cracked_stone_brick_stairs", properties -> new StairBlock(Blocks.CRACKED_STONE_BRICKS.defaultBlockState(),
            properties.strength(1.5f, 6f)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()));
    public static final Block CRACKED_STONE_BRICKS_SLAB = registerBlock("cracked_stone_brick_slab", properties -> new SlabBlock(properties.strength(1.5f, 6f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));
    public static final Block CRACKED_STONE_BRICKS_WALL = registerBlock("cracked_stone_brick_wall", properties -> new WallBlock(properties
            .strength(1.5f, 6f)
            .sound(BlockSoundSets.STONE)
            .requiresCorrectToolForDrops()));


    //Functional Stuff
    public static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function){
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(VanillaExpansion.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(VanillaExpansion.MOD_ID, name), toRegister);
    }

    public static void registerBlockItem(String name, Block block){
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(VanillaExpansion.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(VanillaExpansion.MOD_ID, name)))));
    }

    public static void registerModBlocks(){
        VanillaExpansion.LOGGER.info("Registering Blocks for " + VanillaExpansion.MOD_ID);

        registerDyedStairs();
        registerDyedSlabs();
        registerDyedWall();
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }
}
