package net.winkeyface14.vanilla_expansion.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.winkeyface14.vanilla_expansion.block.BlockRegHandler;
import net.winkeyface14.vanilla_expansion.item.ItemRegHandler;
import net.winkeyface14.vanilla_expansion.util.FeatureEnabledCondition;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.world.item.Items.*;
import static net.winkeyface14.vanilla_expansion.block.BlockRegHandler.*;
import static net.winkeyface14.vanilla_expansion.item.ItemRegHandler.*;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull BootstrapContext<Recipe<?>> recipeOutput, @NonNull BootstrapContext<Advancement> advancementOutput) {
        return new RecipeProvider(recipeOutput, advancementOutput) {
            @Override
            public void buildRecipes() {
                RecipeOutput bundledSticksOutput = withConditions(output, new FeatureEnabledCondition("bundled_sticks"));
                RecipeOutput paperPileOutput = withConditions(output, new FeatureEnabledCondition("pile_of_paper"));
                RecipeOutput firedBrickOutput = withConditions(output, new FeatureEnabledCondition("fired_brick"));
                RecipeOutput reinforcedLeatherOutput = withConditions(output, new FeatureEnabledCondition("reinforced_leather"));
                RecipeOutput coalChunkOutput = withConditions(output, new FeatureEnabledCondition("coal_chunk"));
                RecipeOutput charcoalChunkOutput = withConditions(output, new FeatureEnabledCondition("charcoal_chunk"));
                RecipeOutput emeraldShardOutput = withConditions(output, new FeatureEnabledCondition("emerald_shard"));
                RecipeOutput diamondShardOutput = withConditions(output, new FeatureEnabledCondition("diamond_shard"));
                RecipeOutput quartzShardOutput = withConditions(output, new FeatureEnabledCondition("quartz_shard"));

                RecipeOutput smokedQuartzOutput = withConditions(output, new FeatureEnabledCondition("smoked_quartz"));
                RecipeOutput smokedQuartzShardOutput = withConditions(output, new FeatureEnabledCondition("smoked_quartz_shard"));

                RecipeOutput burntQuartzOutput = withConditions(output, new FeatureEnabledCondition("burnt_quartz"));
                RecipeOutput burntQuartzShardOutput = withConditions(output, new FeatureEnabledCondition("burnt_quartz_shard"));

                RecipeOutput empoweredNetheriteOutput = withConditions(output, new FeatureEnabledCondition("empowered_netherite"));
                RecipeOutput empoweredNetheriteToolsOutput = withConditions(output, new FeatureEnabledCondition("empowered_netherite_tools"));
                RecipeOutput empoweredNetheriteArmorOutput = withConditions(output, new FeatureEnabledCondition("empowered_netherite_armor"));

                RecipeOutput baseTemplateOutput = withConditions(output, new FeatureEnabledCondition("base_template"));
                RecipeOutput stoneHeadsOutput = withConditions(output, new FeatureEnabledCondition("stone_heads"));
                RecipeOutput copperHeadsOutput = withConditions(output, new FeatureEnabledCondition("copper_heads"));
                RecipeOutput ironHeadsOutput = withConditions(output, new FeatureEnabledCondition("iron_heads"));
                RecipeOutput goldenHeadsOutput = withConditions(output, new FeatureEnabledCondition("golden_heads"));
                RecipeOutput diamondHeadsOutput = withConditions(output, new FeatureEnabledCondition("diamond_heads"));

                RecipeOutput emeraldToolsOutput = withConditions(output, new FeatureEnabledCondition("emerald_tools"));
                RecipeOutput emeraldHeadsOutput = withConditions(output, new FeatureEnabledCondition("emerald_heads"));
                RecipeOutput emeraldArmorOutput = withConditions(output, new FeatureEnabledCondition("emerald_armor"));

                RecipeOutput lapisToolsOutput = withConditions(output, new FeatureEnabledCondition("lapis_lazuli_tools"));
                RecipeOutput lapisArmorOutput = withConditions(output, new FeatureEnabledCondition("lapis_lazuli_armor"));
                RecipeOutput lapisHeadsOutput = withConditions(output, new FeatureEnabledCondition("lapis_lazuli_heads"));

                RecipeOutput redstoneToolsOutput = withConditions(output, new FeatureEnabledCondition("redstone_tools"));
                RecipeOutput redstoneHeadsOutput = withConditions(output, new FeatureEnabledCondition("redstone_heads"));

                RecipeOutput quartzToolsOutput = withConditions(output, new FeatureEnabledCondition("quartz_tools"));
                RecipeOutput quartzHeadsOutput = withConditions(output, new FeatureEnabledCondition("quartz_heads"));

                RecipeOutput smokedQuartzToolsOutput = withConditions(output, new FeatureEnabledCondition("smoked_quartz_tools"));
                RecipeOutput smokedQuartzHeadsOutput = withConditions(output, new FeatureEnabledCondition("smoked_quartz_heads"));

                RecipeOutput burntQuartzToolsOutput = withConditions(output, new FeatureEnabledCondition("burnt_quartz_tools"));
                RecipeOutput burntQuartzHeadsOutput = withConditions(output, new FeatureEnabledCondition("burnt_quartz_heads"));

                RecipeOutput reinforcedLeatherArmorOutput = withConditions(output, new FeatureEnabledCondition("reinforced_leather_armor"));
                RecipeOutput armadilloScuteArmorOutput = withConditions(output, new FeatureEnabledCondition("armadillo_scute_armor"));

                RecipeOutput compactCropBlocksOutput = withConditions(output, new FeatureEnabledCondition("compact_crop_blocks"));
                RecipeOutput blockBundledSticksOutput = withConditions(output, new FeatureEnabledCondition("block_of_bundled_sticks"));
                RecipeOutput charcoalBlockOutput = withConditions(output, new FeatureEnabledCondition("charcoal_block"));
                RecipeOutput firedBricksBlockSetOutput = withConditions(output, new FeatureEnabledCondition("fired_bricks_block_set"));
                RecipeOutput smokedQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("smoked_quartz_block_set"));
                RecipeOutput burntQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("burnt_quartz_block_set"));

                RecipeOutput addQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_quartz_block_set"));
                RecipeOutput addSmoothStoneBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_smooth_stone_block_set"));
                RecipeOutput addSmoothSandstoneQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_smooth_sandstone_block_set"));
                RecipeOutput addSmoothRedSandstoneQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_smooth_red_sandstone_block_set"));
                RecipeOutput addCutSandstoneQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_cut_sandstone_block_set"));
                RecipeOutput addCutRedSandstoneQuartzBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_cut_red_sandstone_block_set"));
                RecipeOutput addTerracottaBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_terracotta_block_set"));
                RecipeOutput addWoolBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_wool_block_set"));
                RecipeOutput addConcreteBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_concrete_block_set"));
                RecipeOutput addWoodBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_wood_block_set"));
                RecipeOutput addWoodStonecutterRecipe = withConditions(output, new FeatureEnabledCondition("add_wood_stonecutter_recipe"));
                RecipeOutput addSnowBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_snow_block_set"));
                RecipeOutput addSmoothBasaltBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_smooth_basalt_block_set"));
                RecipeOutput addDirtBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_dirt_block_set"));
                RecipeOutput addCoarseDirtBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_coarse_dirt_block_set"));
                RecipeOutput addRootedDirtBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_rooted_dirt_block_set"));
                RecipeOutput addStoneWallOutput = withConditions(output, new FeatureEnabledCondition("add_stone_wall"));
                RecipeOutput addCrackedStoneBricksBlockSetOutput = withConditions(output, new FeatureEnabledCondition("add_cracked_stone_bricks_block_set"));

                //Vanilla Recipe+
                RecipeOutput mossCarpetToBlockOutput = withConditions(output, new FeatureEnabledCondition("add_moss_carpet_to_block_recipe"));

                List<ItemLike> REINFORCED_LEATHER_BLASTABLE = List.of(RAW_REINFORCED_LEATHER);
                List<ItemLike> BRICK_SMELTABLE = List.of(BRICK);
                List<ItemLike> BRICK_BLOCK_SMELTABLE = List.of(BRICKS);

                //Coal and Charcoal
                CustomNineBlockStorageRecipes(CHARCOAL, CHARCOAL_BLOCK.asItem(), charcoalBlockOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC);

                this.shapeless(RecipeCategory.MISC, COAL_CHUNK, 8)
                        .requires(COAL)
                        .unlockedBy(getHasName(COAL), has(COAL))
                        .group("coal_chunk")
                        .save(coalChunkOutput);
                this.shapeless(RecipeCategory.MISC, CHARCOAL_CHUNK, 8)
                        .requires(CHARCOAL)
                        .unlockedBy(getHasName(CHARCOAL), has(CHARCOAL))
                        .group("charcoal_chunk")
                        .save(charcoalChunkOutput);
                this.shapeless(RecipeCategory.MISC, COAL)
                        .requires(COAL_CHUNK, 8)
                        .unlockedBy(getHasName(COAL_CHUNK), has(COAL_CHUNK))
                        .group("coal_from_chunk")
                        .save(coalChunkOutput);
                this.shapeless(RecipeCategory.MISC, CHARCOAL)
                        .requires(CHARCOAL_CHUNK, 8)
                        .unlockedBy(getHasName(CHARCOAL_CHUNK), has(CHARCOAL_CHUNK))
                        .group("charcoal")
                        .save(charcoalChunkOutput, "charcoal_from_chunk");

                //Reinforced Leather
                this.shaped(RecipeCategory.MISC, RAW_REINFORCED_LEATHER, 4)
                        .pattern("xyx")
                        .pattern("yzy")
                        .pattern("xyx")
                        .define('x', IRON_NUGGET)
                        .define('y', LEATHER)
                        .define('z', STRING)
                        .unlockedBy(getHasName(IRON_INGOT), has(IRON_INGOT))
                        .save(reinforcedLeatherOutput);
                SimpleCookingRecipeBuilder.smelting(Ingredient.of(ItemRegHandler.RAW_REINFORCED_LEATHER), RecipeCategory.MISC, CookingBookCategory.MISC, REINFORCED_LEATHER, 0.7f, 200)
                        .unlockedBy(getHasName(RAW_REINFORCED_LEATHER), has(RAW_REINFORCED_LEATHER))
                        .group("reinforced_leather")
                        .save(reinforcedLeatherOutput, "reinforced_leather_smelting");
                SimpleCookingRecipeBuilder.blasting(Ingredient.of(ItemRegHandler.RAW_REINFORCED_LEATHER), RecipeCategory.MISC, CookingBookCategory.MISC, REINFORCED_LEATHER, 0.7f, 100)
                        .unlockedBy(getHasName(RAW_REINFORCED_LEATHER), has(RAW_REINFORCED_LEATHER))
                        .group("reinforced_leather")
                        .save(reinforcedLeatherOutput, "reinforced_leather_blasting");

                //Stick Compacting
                CustomNineBlockStorageRecipes(STICK, BUNDLED_STICKS, bundledSticksOutput, RecipeCategory.MISC, RecipeCategory.MISC);
                CustomNineBlockStorageRecipes(BUNDLED_STICKS, BUNDLED_STICKS_BLOCK.asItem(), blockBundledSticksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC);

                //Paper Compacting
                CustomNineBlockStorageRecipes(PAPER, PAPER_PILE, paperPileOutput, RecipeCategory.MISC, RecipeCategory.MISC);
                //this.nineBlockStorageRecipes(RecipeCategory.MISC, PAPER, RecipeCategory.MISC, PAPER_PILE);

                //Crops Block
                CustomNineBlockStorageRecipes(APPLE, BARREL_OF_APPLES_BLOCK.asItem(), compactCropBlocksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.FOOD);
                CustomNineBlockStorageRecipes(CARROT, BARREL_OF_CARROTS_BLOCK.asItem(), compactCropBlocksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.FOOD);
                CustomNineBlockStorageRecipes(POTATO, BARREL_OF_POTATOES_BLOCK.asItem(), compactCropBlocksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.FOOD);
                CustomNineBlockStorageRecipes(BEETROOT, BARREL_OF_BEETROOTS_BLOCK.asItem(), compactCropBlocksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.FOOD);
                CustomNineBlockStorageRecipes(SWEET_BERRIES, BARREL_OF_SWEETBERRIES_BLOCK.asItem(), compactCropBlocksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.FOOD);
                CustomNineBlockStorageRecipes(CHORUS_FRUIT, BARREL_OF_CHORUS_BLOCK.asItem(), compactCropBlocksOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.FOOD);

                //Quartz
                Custom2x2StorageRecipes(QUARTZ_SHARD, QUARTZ, quartzShardOutput, RecipeCategory.MISC, RecipeCategory.MISC);

                registerBlockSetRecipes(
                        Blocks.QUARTZ_BLOCK.asItem(),
                        null,
                        null,
                        QUARTZ_WALL.asItem(),
                        null,
                        addQuartzBlockSetOutput);

                registerBlockSetRecipes(
                        Blocks.QUARTZ_BRICKS.asItem(),
                        QUARTZ_BRICK_SLAB.asItem(),
                        QUARTZ_BRICK_STAIRS.asItem(),
                        QUARTZ_BRICK_WALL.asItem(),
                        null,
                        addQuartzBlockSetOutput);

                registerBlockSetRecipes(
                        Blocks.SMOOTH_QUARTZ.asItem(),
                        null,
                        null,
                        SMOOTH_QUARTZ_WALL.asItem(),
                        null,
                        addQuartzBlockSetOutput);


                //Smoked Quartz
                Custom2x2StorageRecipes(SMOKED_QUARTZ_SHARD, SMOKED_QUARTZ, smokedQuartzShardOutput, RecipeCategory.MISC, RecipeCategory.MISC);

                SimpleCookingRecipeBuilder.smoking(Ingredient.of(QUARTZ), RecipeCategory.MISC, SMOKED_QUARTZ, 0.7f, 100)
                        .unlockedBy(getHasName(QUARTZ), has(QUARTZ))
                        .group("smoked_quartz")
                        .save(smokedQuartzOutput, "smoked_quartz_smoker");
                SimpleCookingRecipeBuilder.smoking(Ingredient.of(Blocks.QUARTZ_BLOCK), RecipeCategory.MISC, SMOKED_QUARTZ_BLOCK, 0.7f, 100)
                        .unlockedBy(getHasName(Blocks.QUARTZ_BLOCK), has(Blocks.QUARTZ_BLOCK))
                        .group("smoked_quartz_block")
                        .save(smokedQuartzBlockSetOutput, "smoked_quartz_block_smoker");

                Custom2x2PackingRecipes(SMOKED_QUARTZ, SMOKED_QUARTZ_BLOCK.asItem(), smokedQuartzBlockSetOutput, RecipeCategory.BUILDING_BLOCKS);

                //Base
                registerBlockSetRecipes(
                        SMOKED_QUARTZ_BLOCK.asItem(),
                        SMOKED_QUARTZ_SLAB.asItem(),
                        SMOKED_QUARTZ_STAIRS.asItem(),
                        SMOKED_QUARTZ_WALL.asItem(),
                        null,
                        smokedQuartzBlockSetOutput);

                //Smooth
                registerBlockSetRecipes(
                        SMOOTH_SMOKED_QUARTZ.asItem(),
                        SMOOTH_SMOKED_QUARTZ_SLAB.asItem(),
                        SMOOTH_SMOKED_QUARTZ_STAIRS.asItem(),
                        SMOOTH_SMOKED_QUARTZ_WALL.asItem(),
                        null,
                        smokedQuartzBlockSetOutput);

                //Bricks
                registerBlockSetRecipes(
                        SMOKED_QUARTZ_BRICKS.asItem(),
                        SMOKED_QUARTZ_BRICK_SLAB.asItem(),
                        SMOKED_QUARTZ_BRICK_STAIRS.asItem(),
                        SMOKED_QUARTZ_BRICK_WALL.asItem(),
                        null,
                        smokedQuartzBlockSetOutput);

                registerBlockVariantRecipes(
                        SMOKED_QUARTZ_BLOCK.asItem(),
                        SMOKED_QUARTZ_SLAB.asItem(),
                        SMOKED_QUARTZ_BRICKS.asItem(),
                        SMOKED_QUARTZ_PILLAR.asItem(),
                        CHISELED_SMOKED_QUARTZ_BLOCK.asItem(),
                        null,
                        smokedQuartzBlockSetOutput);

                //Burnt Quartz
                Custom2x2StorageRecipes(BURNT_QUARTZ_SHARD, BURNT_QUARTZ, burntQuartzShardOutput, RecipeCategory.MISC, RecipeCategory.MISC);

                SimpleCookingRecipeBuilder.blasting(Ingredient.of(QUARTZ), RecipeCategory.MISC, CookingBookCategory.MISC, BURNT_QUARTZ, 0.7f, 100)
                        .unlockedBy(getHasName(QUARTZ), has(QUARTZ))
                        .group("burnt_quartz")
                        .save(burntQuartzOutput, "burnt_quartz_blasting");
                SimpleCookingRecipeBuilder.blasting(Ingredient.of(Blocks.QUARTZ_BLOCK), RecipeCategory.MISC, CookingBookCategory.MISC, BURNT_QUARTZ_BLOCK, 0.7f, 100)
                        .unlockedBy(getHasName(Blocks.QUARTZ_BLOCK), has(Blocks.QUARTZ_BLOCK))
                        .group("burnt_quartz_block")
                        .save(burntQuartzBlockSetOutput, "burnt_quartz_block_blasting");

                Custom2x2PackingRecipes(BURNT_QUARTZ, BURNT_QUARTZ_BLOCK.asItem(), burntQuartzBlockSetOutput, RecipeCategory.BUILDING_BLOCKS);

                //Base
                registerBlockSetRecipes(
                        BURNT_QUARTZ_BLOCK.asItem(),
                        BURNT_QUARTZ_SLAB.asItem(),
                        BURNT_QUARTZ_STAIRS.asItem(),
                        BURNT_QUARTZ_WALL.asItem(),
                        null,
                        burntQuartzBlockSetOutput);

                //Smooth
                registerBlockSetRecipes(
                        SMOOTH_BURNT_QUARTZ.asItem(),
                        SMOOTH_BURNT_QUARTZ_SLAB.asItem(),
                        SMOOTH_BURNT_QUARTZ_STAIRS.asItem(),
                        SMOOTH_BURNT_QUARTZ_WALL.asItem(),
                        null,
                        burntQuartzBlockSetOutput);

                //Bricks
                registerBlockSetRecipes(
                        BURNT_QUARTZ_BRICKS.asItem(),
                        BURNT_QUARTZ_BRICK_SLAB.asItem(),
                        BURNT_QUARTZ_BRICK_STAIRS.asItem(),
                        BURNT_QUARTZ_BRICK_WALL.asItem(),
                        null,
                        burntQuartzBlockSetOutput);

                registerBlockVariantRecipes(
                        BURNT_QUARTZ_BLOCK.asItem(),
                        BURNT_QUARTZ_SLAB.asItem(),
                        BURNT_QUARTZ_BRICKS.asItem(),
                        BURNT_QUARTZ_PILLAR.asItem(),
                        CHISELED_BURNT_QUARTZ_BLOCK.asItem(),
                        null,
                        burntQuartzBlockSetOutput);

                //Fired Bricks
                SimpleCookingRecipeBuilder.smelting(Ingredient.of(BRICK), RecipeCategory.MISC, CookingBookCategory.MISC, FIRED_BRICK, 0.7f, 100)
                        .unlockedBy(getHasName(QUARTZ), has(QUARTZ))
                        .group("fired_brick")
                        .save(firedBrickOutput);
                SimpleCookingRecipeBuilder.smelting(Ingredient.of(BRICKS), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, FIRED_BRICKS, 0.7f, 100)
                        .unlockedBy(getHasName(QUARTZ), has(QUARTZ))
                        .group("fired_bricks")
                        .save(firedBricksBlockSetOutput);

                Custom2x2PackingRecipes(FIRED_BRICK, FIRED_BRICKS.asItem(), firedBricksBlockSetOutput, RecipeCategory.BUILDING_BLOCKS);

                registerBlockSetRecipes(
                        FIRED_BRICKS.asItem(),
                        FIRED_BRICK_SLAB.asItem(),
                        FIRED_BRICK_STAIRS.asItem(),
                        FIRED_BRICK_WALL.asItem(),
                        null,
                        firedBricksBlockSetOutput);

                //Smooth Stone
                registerBlockSetRecipes(
                        SMOOTH_STONE.asItem(),
                        null,
                        SMOOTH_STONE_STAIRS.asItem(),
                        SMOOTH_STONE_WALL.asItem(),
                        null,
                        addSmoothStoneBlockSetOutput);

                //Smooth Sandstone
                registerBlockSetRecipes(
                        SMOOTH_SANDSTONE,
                        null,
                        null,
                        SMOOTH_SANDSTONE_WALL.asItem(),
                        null,
                        addSmoothSandstoneQuartzBlockSetOutput);

                //Smooth Red Sandstone
                registerBlockSetRecipes(
                        SMOOTH_RED_SANDSTONE,
                        null,
                        null,
                        SMOOTH_RED_SANDSTONE_WALL.asItem(),
                        null,
                        addSmoothRedSandstoneQuartzBlockSetOutput);

                //Cut Sandstone
                registerBlockSetRecipes(
                        CUT_SANDSTONE,
                        null,
                        CUT_SANDSTONE_STAIRS.asItem(),
                        CUT_SANDSTONE_WALL.asItem(),
                        null,
                        addCutSandstoneQuartzBlockSetOutput);

                //Cut Red Sandstone
                registerBlockSetRecipes(
                        CUT_RED_SANDSTONE,
                        null,
                        CUT_RED_SANDSTONE_STAIRS.asItem(),
                        CUT_RED_SANDSTONE_WALL.asItem(),
                        null,
                        addCutRedSandstoneQuartzBlockSetOutput);

                //Terracotta Base Set
                registerBlockSetRecipes(
                        TERRACOTTA,
                        TERRACOTTA_SLAB.asItem(),
                        TERRACOTTA_STAIRS.asItem(),
                        TERRACOTTA_WALL.asItem(),
                        null,
                        addTerracottaBlockSetOutput);

                //Snow Block
                registerBlockSetRecipes(
                        SNOW_BLOCK,
                        SNOW_SLAB.asItem(),
                        SNOW_STAIRS.asItem(),
                        SNOW_WALL.asItem(),
                        null,
                        addSnowBlockSetOutput);

                //Smooth Basalt
                registerBlockSetRecipes(
                        SMOOTH_BASALT,
                        SMOOTH_BASALT_SLAB.asItem(),
                        SMOOTH_BASALT_STAIRS.asItem(),
                        SMOOTH_BASALT_WALL.asItem(),
                        null,
                        addSmoothBasaltBlockSetOutput);

                //Dirt
                registerBlockSetRecipes(
                        DIRT,
                        DIRT_SLAB.asItem(),
                        DIRT_STAIRS.asItem(),
                        DIRT_WALL.asItem(),
                        null,
                        addDirtBlockSetOutput);

                //Coarse Dirt
                registerBlockSetRecipes(
                        COARSE_DIRT,
                        COARSE_DIRT_SLAB.asItem(),
                        COARSE_DIRT_STAIRS.asItem(),
                        COARSE_DIRT_WALL.asItem(),
                        null,
                        addCoarseDirtBlockSetOutput);

                //Rooted Dirt
                registerBlockSetRecipes(
                        ROOTED_DIRT,
                        ROOTED_DIRT_SLAB.asItem(),
                        ROOTED_DIRT_STAIRS.asItem(),
                        ROOTED_DIRT_WALL.asItem(),
                        null,
                        addRootedDirtBlockSetOutput);

                //Stone Wall
                registerBlockSetRecipes(
                        STONE,
                        null,
                        null,
                        STONE_WALL.asItem(),
                        null,
                        addStoneWallOutput);

                //Cracked Stone Bricks
                registerBlockSetRecipes(
                        CRACKED_STONE_BRICKS,
                        CRACKED_STONE_BRICKS_SLAB.asItem(),
                        CRACKED_STONE_BRICKS_STAIRS.asItem(),
                        CRACKED_STONE_BRICKS_WALL.asItem(),
                        null,
                        addCrackedStoneBricksBlockSetOutput);

                //Dyed Blocks Set
                registerDyedTerracottaSetRecipes(addTerracottaBlockSetOutput);
                registerDyedWoolSetRecipes(addWoolBlockSetOutput);
                registerDyedConcreteSetRecipes(addConcreteBlockSetOutput);

                //Wood Sets
                registerBlockSetRecipes(OAK_WOOD, OAK_WOOD_SLAB.asItem(), OAK_WOOD_STAIRS.asItem(), null, OAK_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(SPRUCE_WOOD, SPRUCE_WOOD_SLAB.asItem(), SPRUCE_WOOD_STAIRS.asItem(), null, SPRUCE_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(BIRCH_WOOD, BIRCH_WOOD_SLAB.asItem(), BIRCH_WOOD_STAIRS.asItem(), null, BIRCH_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(JUNGLE_WOOD, JUNGLE_WOOD_SLAB.asItem(), JUNGLE_WOOD_STAIRS.asItem(), null, JUNGLE_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(ACACIA_WOOD, ACACIA_WOOD_SLAB.asItem(), ACACIA_WOOD_STAIRS.asItem(), null, ACACIA_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(DARK_OAK_WOOD, DARK_OAK_WOOD_SLAB.asItem(), DARK_OAK_WOOD_STAIRS.asItem(), null, DARK_OAK_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(MANGROVE_WOOD, MANGROVE_WOOD_SLAB.asItem(), MANGROVE_WOOD_STAIRS.asItem(), null, MANGROVE_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(CHERRY_WOOD, CHERRY_WOOD_SLAB.asItem(), CHERRY_WOOD_STAIRS.asItem(), null, CHERRY_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(PALE_OAK_WOOD, PALE_OAK_WOOD_SLAB.asItem(), PALE_OAK_WOOD_STAIRS.asItem(), null, PALE_OAK_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(CRIMSON_HYPHAE, CRIMSON_HYPHAE_SLAB.asItem(), CRIMSON_HYPHAE_STAIRS.asItem(), null, CRIMSON_HYPHAE_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(WARPED_HYPHAE, WARPED_HYPHAE_SLAB.asItem(), WARPED_HYPHAE_STAIRS.asItem(), null, WARPED_HYPHAE_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(POPLAR_WOOD, POPLAR_WOOD_SLAB.asItem(), POPLAR_WOOD_STAIRS.asItem(), null, POPLAR_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                //Stripped Wood Sets
                registerBlockSetRecipes(STRIPPED_OAK_WOOD, STRIPPED_OAK_WOOD_SLAB.asItem(), STRIPPED_OAK_WOOD_STAIRS.asItem(), null, STRIPPED_OAK_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_SPRUCE_WOOD, STRIPPED_SPRUCE_WOOD_SLAB.asItem(), STRIPPED_SPRUCE_WOOD_STAIRS.asItem(), null, STRIPPED_SPRUCE_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_BIRCH_WOOD, STRIPPED_BIRCH_WOOD_SLAB.asItem(), STRIPPED_BIRCH_WOOD_STAIRS.asItem(), null, STRIPPED_BIRCH_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_JUNGLE_WOOD, STRIPPED_JUNGLE_WOOD_SLAB.asItem(), STRIPPED_JUNGLE_WOOD_STAIRS.asItem(), null, STRIPPED_JUNGLE_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_ACACIA_WOOD, STRIPPED_ACACIA_WOOD_SLAB.asItem(), STRIPPED_ACACIA_WOOD_STAIRS.asItem(), null, STRIPPED_ACACIA_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_DARK_OAK_WOOD, STRIPPED_DARK_OAK_WOOD_SLAB.asItem(), STRIPPED_DARK_OAK_WOOD_STAIRS.asItem(), null, STRIPPED_DARK_OAK_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_MANGROVE_WOOD, STRIPPED_MANGROVE_WOOD_SLAB.asItem(), STRIPPED_MANGROVE_WOOD_STAIRS.asItem(), null, STRIPPED_MANGROVE_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_CHERRY_WOOD, STRIPPED_CHERRY_WOOD_SLAB.asItem(), STRIPPED_CHERRY_WOOD_STAIRS.asItem(), null, STRIPPED_CHERRY_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_PALE_OAK_WOOD, STRIPPED_PALE_OAK_WOOD_SLAB.asItem(), STRIPPED_PALE_OAK_WOOD_STAIRS.asItem(), null, STRIPPED_PALE_OAK_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_CRIMSON_HYPHAE, STRIPPED_CRIMSON_HYPHAE_SLAB.asItem(), STRIPPED_CRIMSON_HYPHAE_STAIRS.asItem(), null, STRIPPED_CRIMSON_HYPHAE_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_WARPED_HYPHAE, STRIPPED_WARPED_HYPHAE_SLAB.asItem(), STRIPPED_WARPED_HYPHAE_STAIRS.asItem(), null, STRIPPED_WARPED_HYPHAE_FENCE.asItem(), addWoodBlockSetOutput);

                registerBlockSetRecipes(STRIPPED_POPLAR_WOOD, STRIPPED_POPLAR_WOOD_SLAB.asItem(), STRIPPED_POPLAR_WOOD_STAIRS.asItem(), null, STRIPPED_POPLAR_WOOD_FENCE.asItem(), addWoodBlockSetOutput);

                //Vanilla Wood Set Stonecutter Recipes
                registerVanillaStonecutterRecipes(OAK_PLANKS, OAK_SLAB, OAK_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(SPRUCE_PLANKS, SPRUCE_SLAB, SPRUCE_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(BIRCH_PLANKS, BIRCH_SLAB, BIRCH_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(JUNGLE_PLANKS, JUNGLE_SLAB, JUNGLE_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(ACACIA_PLANKS, ACACIA_SLAB, ACACIA_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(DARK_OAK_PLANKS, DARK_OAK_SLAB, DARK_OAK_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(MANGROVE_PLANKS, MANGROVE_SLAB, MANGROVE_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(CHERRY_PLANKS, CHERRY_SLAB, CHERRY_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(PALE_OAK_PLANKS, PALE_OAK_SLAB, PALE_OAK_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(POPLAR_PLANKS, POPLAR_SLAB, POPLAR_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(CRIMSON_PLANKS, CRIMSON_SLAB, CRIMSON_STAIRS, null, null, addWoodStonecutterRecipe);

                registerVanillaStonecutterRecipes(WARPED_PLANKS, WARPED_SLAB, WARPED_STAIRS, null, null, addWoodStonecutterRecipe);

                //*Items*
                //Empowered Netherite
                this.shapeless(RecipeCategory.MISC, EMPOWERED_NETHERITE)
                        .requires(GOLD_INGOT, 4)
                        .requires(EMPOWERED_NETHERITE_SCRAP, 4)
                        .group("empowered_netherite")
                        .unlockedBy(getHasName(EMPOWERED_NETHERITE_SCRAP), has(EMPOWERED_NETHERITE_SCRAP))
                        .save(empoweredNetheriteOutput, "empowered_netherite_ingot_from_scrap");
                this.shaped(RecipeCategory.MISC, EMPOWERED_NETHERITE_SCRAP, 4)
                        .pattern("xyx")
                        .pattern("yxy")
                        .pattern("xyx")
                        .define('x', REDSTONE_BLOCK)
                        .define('y', NETHERITE_SCRAP)
                        .unlockedBy(getHasName(NETHERITE_SCRAP), has(NETHERITE_SCRAP))
                        .save(empoweredNetheriteOutput);
                this.nineBlockStorageRecipes(RecipeCategory.MISC, EMPOWERED_NETHERITE, RecipeCategory.DECORATIONS, EMPOWERED_NETHERITE_BLOCK, "empowered_netherite_block", "empowered_netherite_block", "empowered_netherite_ingot", "empowered_netherite_ingot");
                CustomNineBlockStorageRecipes(EMPOWERED_NETHERITE, EMPOWERED_NETHERITE_BLOCK.asItem(), empoweredNetheriteOutput, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC);

                //Diamond
                CustomNineBlockStorageRecipes(DIAMOND, DIAMOND_SHARD, diamondShardOutput, RecipeCategory.MISC, RecipeCategory.MISC);
                //this.nineBlockStorageRecipes(RecipeCategory.MISC, DIAMOND_SHARD, RecipeCategory.MISC, DIAMOND);

                //Emerald Tools
                CustomNineBlockStorageRecipes(EMERALD, EMERALD_SHARD, emeraldShardOutput, RecipeCategory.MISC, RecipeCategory.MISC);
                //this.nineBlockStorageRecipes(RecipeCategory.MISC, EMERALD_SHARD, RecipeCategory.MISC, EMERALD);
                registerCustomToolSetRecipes(emeraldToolsOutput, EMERALD, EMERALD_SWORD, EMERALD_SHOVEL, EMERALD_PICKAXE, EMERALD_AXE, EMERALD_HOE, EMERALD_SPEAR);

                //Lapis Lazuli Tools
                registerCustomToolSetRecipes(lapisToolsOutput, LAPIS_LAZULI, LAPIS_LAZULI_SWORD, LAPIS_LAZULI_SHOVEL, LAPIS_LAZULI_PICKAXE, LAPIS_LAZULI_AXE, LAPIS_LAZULI_HOE, LAPIS_LAZULI_SPEAR);

                //Redstone Tools
                registerCustomToolSetRecipes(redstoneToolsOutput, REDSTONE_BLOCK, REDSTONE_SWORD, REDSTONE_SHOVEL, REDSTONE_PICKAXE, REDSTONE_AXE, REDSTONE_HOE, REDSTONE_SPEAR);

                //Quartz Tools
                registerCustomToolSetRecipes(quartzToolsOutput, QUARTZ, QUARTZ_SWORD, QUARTZ_SHOVEL, QUARTZ_PICKAXE, QUARTZ_AXE, QUARTZ_HOE, QUARTZ_SPEAR);

                //Smoked Quartz Tools
                registerCustomToolSetRecipes(smokedQuartzToolsOutput, SMOKED_QUARTZ, SMOKED_QUARTZ_SWORD, SMOKED_QUARTZ_SHOVEL, SMOKED_QUARTZ_PICKAXE, SMOKED_QUARTZ_AXE, SMOKED_QUARTZ_HOE, SMOKED_QUARTZ_SPEAR);

                //Burnt Quartz Tools
                registerCustomToolSetRecipes(burntQuartzToolsOutput, BURNT_QUARTZ, BURNT_QUARTZ_SWORD, BURNT_QUARTZ_SHOVEL, BURNT_QUARTZ_PICKAXE, BURNT_QUARTZ_AXE, BURNT_QUARTZ_HOE, BURNT_QUARTZ_SPEAR);

                //Emerald Armor
                registerCustomArmorSetRecipes(emeraldArmorOutput, EMERALD, EMERALD_HELMET, EMERALD_CHESTPLATE, EMERALD_LEGGINGS, EMERALD_BOOTS);

                //Lapis Lazuli Armor
                registerCustomArmorSetRecipes(lapisArmorOutput, LAPIS_LAZULI, LAPIS_LAZULI_HELMET, LAPIS_LAZULI_CHESTPLATE, LAPIS_LAZULI_LEGGINGS, LAPIS_LAZULI_BOOTS);

                //Reinforced Leather Armor
                registerCustomArmorSetRecipes(reinforcedLeatherArmorOutput, REINFORCED_LEATHER, REINFORCED_LEATHER_HELMET, REINFORCED_LEATHER_CHESTPLATE, REINFORCED_LEATHER_LEGGINGS, REINFORCED_LEATHER_BOOTS);

                //Armadillo Scute Armor
                registerCustomArmorSetRecipes(armadilloScuteArmorOutput, ARMADILLO_SCUTE, ARMADILLO_SCUTE_HELMET, ARMADILLO_SCUTE_CHESTPLATE, ARMADILLO_SCUTE_LEGGINGS, ARMADILLO_SCUTE_BOOTS);

                //Template Recipes
                this.shaped(RecipeCategory.MISC, BASE_TEMPLATE, 8)
                        .pattern("xy")
                        .pattern("yx")
                        .define('x', ItemTags.PLANKS)
                        .define('y', FLINT)
                        .unlockedBy(getHasName(FLINT), has(FLINT))
                        .save(baseTemplateOutput);

                //Tool and Weapon Heads
                registerToolHeadsRecipe(ironHeadsOutput, IRON_INGOT, IRON_SWORD_BLADE, IRON_SPEAR_TIP, IRON_PICKAXE_HEAD, IRON_AXE_HEAD, IRON_SHOVEL_HEAD, IRON_HOE_HEAD);
                registerToolHeadsRecipe(copperHeadsOutput, COPPER_INGOT, COPPER_SWORD_BLADE, COPPER_SPEAR_TIP, COPPER_PICKAXE_HEAD, COPPER_AXE_HEAD, COPPER_SHOVEL_HEAD, COPPER_HOE_HEAD);
                registerToolHeadsRecipe(goldenHeadsOutput, GOLD_INGOT, GOLD_SWORD_BLADE, GOLD_SPEAR_TIP, GOLD_PICKAXE_HEAD, GOLD_AXE_HEAD, GOLD_SHOVEL_HEAD, GOLD_HOE_HEAD);
                registerToolHeadsRecipe(diamondHeadsOutput, DIAMOND, DIAMOND_SWORD_BLADE, DIAMOND_SPEAR_TIP, DIAMOND_PICKAXE_HEAD, DIAMOND_AXE_HEAD, DIAMOND_SHOVEL_HEAD, DIAMOND_HOE_HEAD);
                registerToolHeadsRecipe(emeraldHeadsOutput, EMERALD, EMERALD_SWORD_BLADE, EMERALD_SPEAR_TIP, EMERALD_PICKAXE_HEAD, EMERALD_AXE_HEAD, EMERALD_SHOVEL_HEAD, EMERALD_HOE_HEAD);
                registerToolHeadsRecipe(redstoneHeadsOutput, REDSTONE_BLOCK, REDSTONE_SWORD_BLADE, REDSTONE_SPEAR_TIP, REDSTONE_PICKAXE_HEAD, REDSTONE_AXE_HEAD, REDSTONE_SHOVEL_HEAD, REDSTONE_HOE_HEAD);
                registerToolHeadsRecipe(lapisHeadsOutput, LAPIS_LAZULI, LAPIS_LAZULI_SWORD_BLADE, LAPIS_LAZULI_SPEAR_TIP, LAPIS_LAZULI_PICKAXE_HEAD, LAPIS_LAZULI_AXE_HEAD, LAPIS_LAZULI_SHOVEL_HEAD, LAPIS_LAZULI_HOE_HEAD);
                registerToolHeadsRecipe(quartzHeadsOutput, QUARTZ, QUARTZ_SWORD_BLADE, QUARTZ_SPEAR_TIP, QUARTZ_PICKAXE_HEAD, QUARTZ_AXE_HEAD, QUARTZ_SHOVEL_HEAD, QUARTZ_HOE_HEAD);
                registerToolHeadsRecipe(smokedQuartzHeadsOutput, SMOKED_QUARTZ, SMOKED_QUARTZ_SWORD_BLADE, SMOKED_QUARTZ_SPEAR_TIP, SMOKED_QUARTZ_PICKAXE_HEAD, SMOKED_QUARTZ_AXE_HEAD, SMOKED_QUARTZ_SHOVEL_HEAD, SMOKED_QUARTZ_HOE_HEAD);
                registerToolHeadsRecipe(burntQuartzHeadsOutput, BURNT_QUARTZ, BURNT_QUARTZ_SWORD_BLADE, BURNT_QUARTZ_SPEAR_TIP, BURNT_QUARTZ_PICKAXE_HEAD, BURNT_QUARTZ_AXE_HEAD, BURNT_QUARTZ_SHOVEL_HEAD, BURNT_QUARTZ_HOE_HEAD);

                //Blade Recipes
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC, STONE_SWORD_BLADE)
                        .pattern("x")
                        .pattern("x")
                        .pattern("y")
                        .define('x', ItemTags.STONE_TOOL_MATERIALS)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(stoneHeadsOutput);

                //Pickaxe Head Recipes
                this.shaped(RecipeCategory.MISC, STONE_PICKAXE_HEAD)
                        .pattern("xxx")
                        .pattern(" y ")
                        .define('x', ItemTags.STONE_TOOL_MATERIALS)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(stoneHeadsOutput);

                //Axe Head Recipes
                this.shaped(RecipeCategory.MISC, STONE_AXE_HEAD)
                        .pattern("xx")
                        .pattern("xy")
                        .define('x', ItemTags.STONE_TOOL_MATERIALS)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(stoneHeadsOutput);

                //Shovel Head Recipes
                this.shaped(RecipeCategory.MISC, STONE_SHOVEL_HEAD)
                        .pattern("x")
                        .pattern("y")
                        .define('x', ItemTags.STONE_TOOL_MATERIALS)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(stoneHeadsOutput);

                //Hoe Head Recipes
                this.shaped(RecipeCategory.MISC, STONE_HOE_HEAD)
                        .pattern("xx")
                        .pattern(" y")
                        .define('x', ItemTags.STONE_TOOL_MATERIALS)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(stoneHeadsOutput);

                //Spear Tip Recipes
                this.shaped(RecipeCategory.MISC, STONE_SPEAR_TIP)
                        .pattern("  x")
                        .pattern(" x ")
                        .pattern("y  ")
                        .define('x', ItemTags.STONE_TOOL_MATERIALS)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(stoneHeadsOutput);


                //Smithing Recipes
                //Empowered Netherite Tool and Armor Set
                registerCustomNetheriteUpgrade(empoweredNetheriteToolsOutput, EMPOWERED_NETHERITE, DIAMOND_SWORD, EMPOWERED_NETHERITE_SWORD, RecipeCategory.COMBAT);
                registerCustomNetheriteUpgrade(empoweredNetheriteToolsOutput, EMPOWERED_NETHERITE, DIAMOND_SPEAR, EMPOWERED_NETHERITE_SPEAR, RecipeCategory.COMBAT);
                registerCustomNetheriteUpgrade(empoweredNetheriteToolsOutput, EMPOWERED_NETHERITE, DIAMOND_PICKAXE, EMPOWERED_NETHERITE_PICKAXE, RecipeCategory.TOOLS);
                registerCustomNetheriteUpgrade(empoweredNetheriteToolsOutput, EMPOWERED_NETHERITE, DIAMOND_AXE, EMPOWERED_NETHERITE_AXE, RecipeCategory.TOOLS);
                registerCustomNetheriteUpgrade(empoweredNetheriteToolsOutput, EMPOWERED_NETHERITE, DIAMOND_SHOVEL, EMPOWERED_NETHERITE_SHOVEL, RecipeCategory.TOOLS);
                registerCustomNetheriteUpgrade(empoweredNetheriteToolsOutput, EMPOWERED_NETHERITE, DIAMOND_HOE, EMPOWERED_NETHERITE_HOE, RecipeCategory.TOOLS);

                registerCustomNetheriteUpgrade(empoweredNetheriteArmorOutput, EMPOWERED_NETHERITE, DIAMOND_HELMET, EMPOWERED_NETHERITE_HELMET, RecipeCategory.COMBAT);
                registerCustomNetheriteUpgrade(empoweredNetheriteArmorOutput, EMPOWERED_NETHERITE, DIAMOND_CHESTPLATE, EMPOWERED_NETHERITE_CHESTPLATE, RecipeCategory.COMBAT);
                registerCustomNetheriteUpgrade(empoweredNetheriteArmorOutput, EMPOWERED_NETHERITE, DIAMOND_LEGGINGS, EMPOWERED_NETHERITE_LEGGINGS, RecipeCategory.COMBAT);
                registerCustomNetheriteUpgrade(empoweredNetheriteArmorOutput, EMPOWERED_NETHERITE, DIAMOND_BOOTS, EMPOWERED_NETHERITE_BOOTS, RecipeCategory.COMBAT);

                registerCustomToolSetUpgrade(stoneHeadsOutput,
                        STONE_SWORD_BLADE, STONE_SWORD,
                        STONE_SPEAR_TIP, STONE_SPEAR,
                        STONE_PICKAXE_HEAD, STONE_PICKAXE,
                        STONE_AXE_HEAD, STONE_AXE,
                        STONE_SHOVEL_HEAD, STONE_SHOVEL,
                        STONE_HOE_HEAD, STONE_HOE);
                registerCustomToolSetUpgrade(ironHeadsOutput,
                        IRON_SWORD_BLADE, IRON_SWORD,
                        IRON_SPEAR_TIP, IRON_SPEAR,
                        IRON_PICKAXE_HEAD, IRON_PICKAXE,
                        IRON_AXE_HEAD, IRON_AXE,
                        IRON_SHOVEL_HEAD, IRON_SHOVEL,
                        IRON_HOE_HEAD, IRON_HOE);
                registerCustomToolSetUpgrade(copperHeadsOutput,
                        COPPER_SWORD_BLADE, COPPER_SWORD,
                        COPPER_SPEAR_TIP, COPPER_SPEAR,
                        COPPER_PICKAXE_HEAD, COPPER_PICKAXE,
                        COPPER_AXE_HEAD, COPPER_AXE,
                        COPPER_SHOVEL_HEAD, COPPER_SHOVEL,
                        COPPER_HOE_HEAD, COPPER_HOE);
                registerCustomToolSetUpgrade(goldenHeadsOutput,
                        GOLD_SWORD_BLADE, GOLDEN_SWORD,
                        GOLD_SPEAR_TIP, GOLDEN_SPEAR,
                        GOLD_PICKAXE_HEAD, GOLDEN_PICKAXE,
                        GOLD_AXE_HEAD, GOLDEN_AXE,
                        GOLD_SHOVEL_HEAD, GOLDEN_SHOVEL,
                        GOLD_HOE_HEAD, GOLDEN_HOE);
                registerCustomToolSetUpgrade(diamondHeadsOutput,
                        DIAMOND_SWORD_BLADE, DIAMOND_SWORD,
                        DIAMOND_SPEAR_TIP, DIAMOND_SPEAR,
                        DIAMOND_PICKAXE_HEAD, DIAMOND_PICKAXE,
                        DIAMOND_AXE_HEAD, DIAMOND_AXE,
                        DIAMOND_SHOVEL_HEAD, DIAMOND_SHOVEL,
                        DIAMOND_HOE_HEAD, DIAMOND_HOE);
                registerCustomToolSetUpgrade(emeraldToolsOutput,
                        EMERALD_SWORD_BLADE, EMERALD_SWORD,
                        EMERALD_SPEAR_TIP, EMERALD_SPEAR,
                        EMERALD_PICKAXE_HEAD, EMERALD_PICKAXE,
                        EMERALD_AXE_HEAD, EMERALD_AXE,
                        EMERALD_SHOVEL_HEAD, EMERALD_SHOVEL,
                        EMERALD_HOE_HEAD, EMERALD_HOE);
                registerCustomToolSetUpgrade(redstoneHeadsOutput,
                        REDSTONE_SWORD_BLADE, REDSTONE_SWORD,
                        REDSTONE_SPEAR_TIP, REDSTONE_SPEAR,
                        REDSTONE_PICKAXE_HEAD, REDSTONE_PICKAXE,
                        REDSTONE_AXE_HEAD, REDSTONE_AXE,
                        REDSTONE_SHOVEL_HEAD, REDSTONE_SHOVEL,
                        REDSTONE_HOE_HEAD, REDSTONE_HOE);
                registerCustomToolSetUpgrade(lapisHeadsOutput,
                        LAPIS_LAZULI_SWORD_BLADE, LAPIS_LAZULI_SWORD,
                        LAPIS_LAZULI_SPEAR_TIP, LAPIS_LAZULI_SPEAR,
                        LAPIS_LAZULI_PICKAXE_HEAD, LAPIS_LAZULI_PICKAXE,
                        LAPIS_LAZULI_AXE_HEAD, LAPIS_LAZULI_AXE,
                        LAPIS_LAZULI_SHOVEL_HEAD, LAPIS_LAZULI_SHOVEL,
                        LAPIS_LAZULI_HOE_HEAD, LAPIS_LAZULI_HOE);
                registerCustomToolSetUpgrade(quartzHeadsOutput,
                        QUARTZ_SWORD_BLADE, QUARTZ_SWORD,
                        QUARTZ_SPEAR_TIP, QUARTZ_SPEAR,
                        QUARTZ_PICKAXE_HEAD, QUARTZ_PICKAXE,
                        QUARTZ_AXE_HEAD, QUARTZ_AXE,
                        QUARTZ_SHOVEL_HEAD, QUARTZ_SHOVEL,
                        QUARTZ_HOE_HEAD, QUARTZ_HOE);
                registerCustomToolSetUpgrade(smokedQuartzHeadsOutput,
                        SMOKED_QUARTZ_SWORD_BLADE, SMOKED_QUARTZ_SWORD,
                        SMOKED_QUARTZ_SPEAR_TIP, SMOKED_QUARTZ_SPEAR,
                        SMOKED_QUARTZ_PICKAXE_HEAD, SMOKED_QUARTZ_PICKAXE,
                        SMOKED_QUARTZ_AXE_HEAD, SMOKED_QUARTZ_AXE,
                        SMOKED_QUARTZ_SHOVEL_HEAD, SMOKED_QUARTZ_SHOVEL,
                        SMOKED_QUARTZ_HOE_HEAD, SMOKED_QUARTZ_HOE);
                registerCustomToolSetUpgrade(burntQuartzHeadsOutput,
                        BURNT_QUARTZ_SWORD_BLADE, BURNT_QUARTZ_SWORD,
                        BURNT_QUARTZ_SPEAR_TIP, BURNT_QUARTZ_SPEAR,
                        BURNT_QUARTZ_PICKAXE_HEAD, BURNT_QUARTZ_PICKAXE,
                        BURNT_QUARTZ_AXE_HEAD, BURNT_QUARTZ_AXE,
                        BURNT_QUARTZ_SHOVEL_HEAD, BURNT_QUARTZ_SHOVEL,
                        BURNT_QUARTZ_HOE_HEAD, BURNT_QUARTZ_HOE);

            //Vanilla Recipe Additions
            // Moss Carpet to Block Recipes
            this.shaped(RecipeCategory.MISC, MOSS_BLOCK, 2)
                .pattern("xxx")
                .define('x', MOSS_CARPET)
                .unlockedBy(getHasName(MOSS_CARPET), has(MOSS_CARPET))
                .save(mossCarpetToBlockOutput);

            // Pale Moss Carpet to Block Recipes
            this.shaped(RecipeCategory.MISC, PALE_MOSS_BLOCK, 2)
                .pattern("xxx")
                .define('x', PALE_MOSS_CARPET)
                .unlockedBy(getHasName(PALE_MOSS_CARPET), has(PALE_MOSS_CARPET))
                .save(mossCarpetToBlockOutput);
        }



            //Custom Methods
            private class ConditionalRecipeHelper {
                private final RecipeOutput out;

                ConditionalRecipeHelper(RecipeOutput out) {
                    this.out = out;
                }

                void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike base) {
                    stonecutterResultFromBase(category, result, base, 1);
                }

                void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike base, int count) {
                    SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), category, result, count)
                            .unlockedBy(getHasName(base), has(base))
                            .save(out, getItemName(result) + "_from_" + getItemName(base) + "_stonecutting");
                }
            }

            private void registerCustomToolUpgrade(RecipeOutput outputType, Item template, TagKey<Item> baseItem, Item upgradedResult, RecipeCategory category) {
                SmithingTransformRecipeBuilder.smithing(
                                Ingredient.of(template),
                                this.tag(baseItem),
                                Ingredient.of(FLINT),
                                category,
                                upgradedResult
                        )
                        .unlocks("has_" + getItemName(template), has(template))
                        .save(outputType, getItemName(upgradedResult) + "_from_smithing");
            }

            private void registerCustomToolSetUpgrade(RecipeOutput outputType, Item headSword, Item resultSword, Item headSpear, Item resultSpear, Item headPickaxe, Item resultPickaxe, Item headAxe, Item resultAxe, Item headShovel, Item resultShovel, Item headHoe, Item resultHoe){
                //Sword
                registerCustomToolUpgrade(outputType, headSword, ItemTags.SWORDS, resultSword, RecipeCategory.COMBAT);
                //Spear
                registerCustomToolUpgrade(outputType, headSpear, ItemTags.SPEARS, resultSpear, RecipeCategory.COMBAT);
                //Pickaxe
                registerCustomToolUpgrade(outputType, headPickaxe, ItemTags.PICKAXES, resultPickaxe, RecipeCategory.TOOLS);
                //Axe
                registerCustomToolUpgrade(outputType, headAxe, ItemTags.AXES, resultAxe, RecipeCategory.TOOLS);
                //Shovel
                registerCustomToolUpgrade(outputType, headShovel, ItemTags.SHOVELS, resultShovel, RecipeCategory.TOOLS);
                //Hoe
                registerCustomToolUpgrade(outputType, headHoe, ItemTags.HOES, resultHoe, RecipeCategory.TOOLS);
            }

            private void registerCustomNetheriteUpgrade(RecipeOutput outputType, Item material, Item baseItem, Item upgradedResult, RecipeCategory category) {
                SmithingTransformRecipeBuilder.smithing(
                                Ingredient.of(NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                                Ingredient.of(baseItem),
                                Ingredient.of(material),
                                category,
                                upgradedResult
                        )
                        .unlocks("has_" + getItemName(NETHERITE_UPGRADE_SMITHING_TEMPLATE), has(NETHERITE_UPGRADE_SMITHING_TEMPLATE))
                        .save(outputType, getItemName(upgradedResult) + "_from_smithing_with_" + getItemName(baseItem));
            }

            private void registerCustomToolSetRecipes(RecipeOutput outputType, Item materialItem, Item resultSword, Item resultShovel, Item resultPickaxe, Item resultAxe, Item resultHoe, Item resultSpear) {
                this.shaped(RecipeCategory.COMBAT,resultSword)
                        .pattern("x")
                        .pattern("x")
                        .pattern("y")
                        .define('x', materialItem)
                        .define('y', STICK)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.TOOLS,resultShovel)
                        .pattern("x")
                        .pattern("y")
                        .pattern("y")
                        .define('x', materialItem)
                        .define('y', STICK)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.TOOLS,resultPickaxe)
                        .pattern("xxx")
                        .pattern(" y ")
                        .pattern(" y ")
                        .define('x', materialItem)
                        .define('y', STICK)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.TOOLS,resultAxe)
                        .pattern("xx")
                        .pattern("xy")
                        .pattern(" y")
                        .define('x', materialItem)
                        .define('y', STICK)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.TOOLS,resultHoe)
                        .pattern("xx")
                        .pattern(" y")
                        .pattern(" y")
                        .define('x', materialItem)
                        .define('y', STICK)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.COMBAT,resultSpear)
                        .pattern("  x")
                        .pattern(" y ")
                        .pattern("y  ")
                        .define('x', materialItem)
                        .define('y', STICK)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
            }

            private void registerCustomArmorSetRecipes(RecipeOutput outputType, Item materialItem, Item resultHelmet, Item resultChestplate, Item resultLeggings, Item resultBoots) {
                this.shaped(RecipeCategory.COMBAT,resultHelmet)
                        .pattern("xxx")
                        .pattern("x x")
                        .define('x', materialItem)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.COMBAT,resultChestplate)
                        .pattern("x x")
                        .pattern("xxx")
                        .pattern("xxx")
                        .define('x', materialItem)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.COMBAT,resultLeggings)
                        .pattern("xxx")
                        .pattern("x x")
                        .pattern("x x")
                        .define('x', materialItem)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
                this.shaped(RecipeCategory.COMBAT,resultBoots)
                        .pattern("x x")
                        .pattern("x x")
                        .define('x', materialItem)
                        .unlockedBy(getHasName(materialItem), has(materialItem))
                        .save(outputType);
            }

            private void registerToolHeadsRecipe(RecipeOutput outputType,Item materialItem, Item resultSword, Item resultSpear, Item resultPickaxe, Item resultAxe, Item resultShovel, Item resultHoe) {
                registerCustomSwordBladeRecipe(materialItem, resultSword, outputType);
                registerCustomSpearTipRecipe(materialItem, resultSpear, outputType);
                registerCustomPickaxeHeadRecipe(materialItem, resultPickaxe, outputType);
                registerCustomAxeHeadRecipe(materialItem, resultAxe, outputType);
                registerCustomShovelHeadRecipe(materialItem, resultShovel, outputType);
                registerCustomHoeHeadRecipe(materialItem, resultHoe, outputType);
            }

            private void registerCustomSwordBladeRecipe(Item materialItem, Item resultItem, RecipeOutput outputType) {
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC,resultItem)
                        .pattern("x")
                        .pattern("x")
                        .pattern("y")
                        .define('x', materialItem)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(outputType);
            }

            private void registerCustomPickaxeHeadRecipe(Item materialItem, Item resultItem, RecipeOutput outputType) {
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC,resultItem)
                        .pattern("xxx")
                        .pattern(" y ")
                        .define('x', materialItem)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(outputType);
            }

            private void registerCustomAxeHeadRecipe(Item materialItem, Item resultItem, RecipeOutput outputType) {
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC,resultItem)
                        .pattern("xx")
                        .pattern("xy")
                        .define('x', materialItem)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(outputType);
            }

            private void registerCustomShovelHeadRecipe(Item materialItem, Item resultItem, RecipeOutput outputType) {
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC,resultItem)
                        .pattern("x")
                        .pattern("y")
                        .define('x', materialItem)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(outputType);
            }

            private void registerCustomHoeHeadRecipe(Item materialItem, Item resultItem, RecipeOutput outputType) {
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC,resultItem)
                        .pattern("xx")
                        .pattern(" y")
                        .define('x', materialItem)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(outputType);
            }

            private void registerCustomSpearTipRecipe(Item materialItem, Item resultItem, RecipeOutput outputType) {
                Item base_template = BASE_TEMPLATE;
                this.shaped(RecipeCategory.MISC,resultItem)
                        .pattern(" x")
                        .pattern("y ")
                        .define('x', materialItem)
                        .define('y', base_template)
                        .unlockedBy(getHasName(base_template), has(base_template))
                        .save(outputType);
            }

            private void registerBlockSetRecipes(Item baseItem, Item resultSlab, Item resultStairs, Item resultWall, Item resultFence, RecipeOutput outputType) {
                RecipeCategory categoryBuilding = RecipeCategory.BUILDING_BLOCKS;

                ConditionalRecipeHelper helper = new ConditionalRecipeHelper(outputType);

                //Slab
                if(resultSlab != null){
                    helper.stonecutterResultFromBase(categoryBuilding, resultSlab, baseItem, 2);
                    this.slabBuilder(categoryBuilding, resultSlab, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultSlab))
                            .save(outputType);
                }

                //Stairs
                if(resultStairs != null){
                    helper.stonecutterResultFromBase(categoryBuilding,resultStairs, baseItem, 1);
                    this.stairBuilder(resultStairs, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultStairs))
                            .save(outputType);
                }

                //Wall
                if(resultWall != null){
                    helper.stonecutterResultFromBase(categoryBuilding,resultWall, baseItem, 1);
                    this.wallBuilder(categoryBuilding, resultWall, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultWall))
                            .save(outputType);
                }

                //Fence
                if(resultFence != null){
                    //helper.stonecutterResultFromBase(categoryBuilding,resultFence, baseItem, 1);
                    this.fenceBuilder(resultFence, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultFence))
                            .save(outputType);
                }
            }

            private void registerDyedTerracottaSetRecipes(RecipeOutput outputType) {
                RecipeCategory categoryBuilding = RecipeCategory.BUILDING_BLOCKS;
                ConditionalRecipeHelper helper = new ConditionalRecipeHelper(outputType);

                for (net.minecraft.world.item.DyeColor color : net.minecraft.world.item.DyeColor.values()) {

                    Block baseBlock = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(
                            net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_terracotta")
                    );

                    Block resultSlab = BlockRegHandler.DYED_TERRACOTTA_SLAB.get(color);
                    Block resultStairs = BlockRegHandler.DYED_TERRACOTTA_STAIRS.get(color);
                    Block resultWall = BlockRegHandler.DYED_TERRACOTTA_WALL.get(color);

                    // Slab
                    if (resultSlab != null) {
                        helper.stonecutterResultFromBase(categoryBuilding, resultSlab, baseBlock, 2);
                        this.slabBuilder(categoryBuilding, resultSlab, Ingredient.of(baseBlock))
                                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                                .group(getItemName(resultSlab))
                                .save(outputType);
                    }

                    // Stairs
                    if (resultStairs != null) {
                        helper.stonecutterResultFromBase(categoryBuilding, resultStairs, baseBlock, 1);
                        this.stairBuilder(resultStairs, Ingredient.of(baseBlock))
                                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                                .group(getItemName(resultStairs))
                                .save(outputType);
                    }

                    // Wall
                    if (resultWall != null) {
                        helper.stonecutterResultFromBase(categoryBuilding, resultWall, baseBlock, 1);
                        this.wallBuilder(categoryBuilding, resultWall, Ingredient.of(baseBlock))
                                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                                .group(getItemName(resultWall))
                                .save(outputType);
                    }
                }
            }

            private void registerDyedWoolSetRecipes(RecipeOutput outputType) {
                RecipeCategory categoryBuilding = RecipeCategory.BUILDING_BLOCKS;
                ConditionalRecipeHelper helper = new ConditionalRecipeHelper(outputType);

                for (net.minecraft.world.item.DyeColor color : net.minecraft.world.item.DyeColor.values()) {

                    Block baseBlock = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(
                            net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_wool")
                    );

                    Block resultWall = BlockRegHandler.DYED_WOOL_WALL.get(color);

                    // Wall
                    if (resultWall != null) {
                        helper.stonecutterResultFromBase(categoryBuilding, resultWall, baseBlock, 1);
                        this.wallBuilder(categoryBuilding, resultWall, Ingredient.of(baseBlock))
                                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                                .group(getItemName(resultWall))
                                .save(outputType);
                    }
                }
            }

            private void registerDyedConcreteSetRecipes(RecipeOutput outputType) {
                RecipeCategory categoryBuilding = RecipeCategory.BUILDING_BLOCKS;
                ConditionalRecipeHelper helper = new ConditionalRecipeHelper(outputType);

                for (net.minecraft.world.item.DyeColor color : net.minecraft.world.item.DyeColor.values()) {

                    Block baseBlock = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(
                            net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", color.getName() + "_concrete")
                    );

                    Block resultWall = BlockRegHandler.DYED_CONCRETE_WALL.get(color);

                    // Wall
                    if (resultWall != null) {
                        helper.stonecutterResultFromBase(categoryBuilding, resultWall, baseBlock, 1);
                        this.wallBuilder(categoryBuilding, resultWall, Ingredient.of(baseBlock))
                                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                                .group(getItemName(resultWall))
                                .save(outputType);
                    }
                }
            }

            private void registerBlockVariantRecipes(Item baseItem, Item baseSlab, Item resultBricks, Item resultPillar, Item resultChiseled, Item resultPolished, RecipeOutput outputType) {
                RecipeCategory categoryBuilding = RecipeCategory.BUILDING_BLOCKS;

                ConditionalRecipeHelper helper = new ConditionalRecipeHelper(outputType);

                //Bricks
                if(resultBricks != null){
                    helper.stonecutterResultFromBase(categoryBuilding,resultBricks, baseItem);
                    this.bricksBuilder(categoryBuilding, resultBricks, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultBricks))
                            .save(outputType);
                }

                //Pillar
                if(resultPillar != null){
                    helper.stonecutterResultFromBase(categoryBuilding, resultPillar, baseItem);
                    this.pillarBuilder(categoryBuilding, resultPillar, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultPillar))
                            .save(outputType);
                }

                //Chiseled
                if(resultChiseled != null){
                    helper.stonecutterResultFromBase(categoryBuilding,resultChiseled, baseItem);
                    this.chiseledBuilder(categoryBuilding, resultChiseled, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultChiseled))
                            .save(outputType);
                }

                //Polished
                if(resultPolished != null){
                    helper.stonecutterResultFromBase(categoryBuilding,resultPolished, baseItem);
                    this.polishedBuilder(categoryBuilding, resultPolished, Ingredient.of(baseItem))
                            .unlockedBy(getHasName(baseItem), has(baseItem))
                            .group(getItemName(resultPolished))
                            .save(outputType);
                }
            }

            private void registerVanillaStonecutterRecipes(Item baseItem, Item resultSlab, Item resultStairs, Item resultFence, Item resultFenceGate, RecipeOutput outputType) {
                RecipeCategory categoryBuilding = RecipeCategory.BUILDING_BLOCKS;

                ConditionalRecipeHelper helper = new ConditionalRecipeHelper(outputType);

                //Slab
                if(resultSlab != null){
                    helper.stonecutterResultFromBase(categoryBuilding, resultSlab, baseItem, 2);
                }

                //Stairs
                if(resultStairs != null){
                    helper.stonecutterResultFromBase(categoryBuilding, resultStairs, baseItem, 1);
                }

                //Fence
                if(resultFenceGate != null){
                    helper.stonecutterResultFromBase(categoryBuilding, resultFence, baseItem, 1);
                }

                //Fence
                if(resultFenceGate != null){
                    helper.stonecutterResultFromBase(categoryBuilding, resultFenceGate, baseItem, 1);
                }
            }

            private void CustomNineBlockStorageRecipes(Item baseItem, Item compactedItem, RecipeOutput outputType, RecipeCategory compressCategory, RecipeCategory decompressCategory){
                this.shapeless(compressCategory, compactedItem)
                        .requires(baseItem, 9)
                        .unlockedBy(getHasName(baseItem), has(baseItem))
                        .group("crop_blocks")
                        .save(outputType, getItemName(compactedItem) + "_from_" + getItemName(baseItem));
                this.shapeless(decompressCategory, baseItem, 9)
                        .requires(compactedItem, 1)
                        .unlockedBy(getHasName(compactedItem), has(compactedItem))
                        .group("crop_from_blocks")
                        .save(outputType, getItemName(baseItem) + "_from_" + getItemName(compactedItem));
            }

            private void Custom2x2StorageRecipes(Item baseItem, Item compactedItem, RecipeOutput outputType, RecipeCategory compressCategory, RecipeCategory decompressCategory){
                this.shapeless(compressCategory, compactedItem)
                        .requires(baseItem, 4)
                        .unlockedBy(getHasName(baseItem), has(baseItem))
                        .group("crop_blocks")
                        .save(outputType, getItemName(compactedItem) + "_from_" + getItemName(baseItem));
                this.shapeless(decompressCategory, baseItem, 4)
                        .requires(compactedItem, 1)
                        .unlockedBy(getHasName(compactedItem), has(compactedItem))
                        .group("crop_from_blocks")
                        .save(outputType, getItemName(baseItem) + "_from_" + getItemName(baseItem));
            }

            private void Custom2x2PackingRecipes(Item baseItem, Item packedItem, RecipeOutput outputType, RecipeCategory compressCategory){
                this.shaped(compressCategory, packedItem)
                        .pattern("xx")
                        .pattern("xx")
                        .define('x', baseItem)
                        .unlockedBy(getHasName(baseItem), has(baseItem))
                        .group("crop_blocks")
                        .save(outputType, getItemName(packedItem) + "_from_" + getItemName(baseItem));

            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "The Vanilla Expansion Recipes";
    }
}
