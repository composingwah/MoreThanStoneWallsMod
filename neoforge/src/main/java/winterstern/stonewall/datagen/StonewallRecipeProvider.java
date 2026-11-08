package winterstern.stonewall.datagen;

import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.item.BOPItems;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.BlockFamily.Variant;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.NeoForgeConditions;
import net.rebel459.drops_backport.registry.DBBlocks;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.ModBlockFamilies;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItemTags;
import winterstern.stonewall.init.registry.ModItems;
import winterstern.stonewall.init.registry.compat.BOP.ModBOPBlockFamilies;
import winterstern.stonewall.init.registry.compat.BOP.ModBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.ModDBBlockFamilies;
import winterstern.stonewall.init.registry.compat.DropsBackport.ModDBBlocks;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlockFamilies;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlocks;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class StonewallRecipeProvider extends RecipeProvider {
    @FunctionalInterface
    interface ModFamilyRecipeProvider {
        RecipeBuilder create(StonewallRecipeProvider var1, ItemLike var2, ItemLike var3);
    }

    protected StonewallRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    protected RecipeOutput outputIfRegistered(ItemLike result) {
        return this.output.withConditions(
                NeoForgeConditions.itemRegistered(BuiltInRegistries.ITEM.getKey(result.asItem()))
        );
    }
    protected RecipeOutput outputIfRegistered(ItemLike result, ItemLike resource) {
        return this.output.withConditions(
                NeoForgeConditions.itemRegistered(BuiltInRegistries.ITEM.getKey(result.asItem())),
                NeoForgeConditions.itemRegistered(BuiltInRegistries.ITEM.getKey(resource.asItem()))
        );
    }

    private static final Map<Variant, ModFamilyRecipeProvider> SHAPE_BUILDERS = ImmutableMap.<Variant, ModFamilyRecipeProvider>builder()
            .put(Variant.BUTTON, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.buttonBuilder(result, Ingredient.of(base)))
            .put(Variant.CHISELED, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.CUT, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.cutBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.DOOR, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.doorBuilder(result, Ingredient.of(base)))
            .put(Variant.CUSTOM_FENCE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceBuilder(result, Ingredient.of(base)))
            .put(Variant.FENCE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceBuilder(result, Ingredient.of(base)))
            .put(Variant.CUSTOM_FENCE_GATE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceGateBuilder(result, Ingredient.of(base)))
            .put(Variant.FENCE_GATE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceGateBuilder(result, Ingredient.of(base)))
            .put(Variant.SIGN, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.signBuilder(result, Ingredient.of(base)))
            .put(Variant.SLAB, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.slabBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.STAIRS, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.stairBuilder(result, Ingredient.of(base)))
            .put(Variant.PRESSURE_PLATE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.pressurePlateBuilder(RecipeCategory.REDSTONE, result, Ingredient.of(base)))
            .put(Variant.POLISHED, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.polishedBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.TRAPDOOR, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.trapdoorBuilder(result, Ingredient.of(base)))
            .put(Variant.WALL, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.wallBuilder(RecipeCategory.DECORATIONS, result, Ingredient.of(base)))
            .build();

    @Override
    protected void generateRecipes(final BlockFamily family, final @NonNull FeatureFlagSet flagSet) { // Generates reasonable recipes for each block in all blockFamilies
        family.getVariants().forEach((variant, result) -> {
                    if (result.requiredFeatures().isSubsetOf(flagSet)) {
                        ModFamilyRecipeProvider recipeFunction = (ModFamilyRecipeProvider) SHAPE_BUILDERS.get(variant);
                        ItemLike base = this.getBaseBlockForCrafting(family, variant);
                        if (variant != Variant.FENCE && variant != Variant.FENCE_GATE && variant != Variant.CUSTOM_FENCE && variant != Variant.CUSTOM_FENCE_GATE) {
                            // Fence and Fence Gate Recipes are generated manually
                            if (recipeFunction != null) {
                                RecipeBuilder builder = recipeFunction.create(this, result, base);
                                family.getRecipeGroupPrefix().ifPresent(prefix -> builder.group(prefix + (variant == Variant.CUT ? "" : "_" + variant.getRecipeGroup())));
                                builder.unlockedBy((String) family.getRecipeUnlockedBy().orElseGet(() -> getHasName(base)), this.has(base));
                                builder.save(this.outputIfRegistered(result));
                            }
                        }

                        if (variant == Variant.CRACKED) {
                            this.smeltingResultFromBase(result, base);
                        }
                        if (variant == Variant.BRICKS) {
                            this.polished(RecipeCategory.BUILDING_BLOCKS, result, base);
                        }
                        if (family.shouldGenerateStonecutterRecipe()) {
                            // Generates Stonecutter Recipes for reasonable variants
                            if (variant == Variant.SLAB
                                    || variant == Variant.STAIRS
                                    || variant == Variant.WALL
                                    || variant == Variant.CUT
                                    || variant == Variant.BRICKS
                                    || variant == Variant.POLISHED
                                    || variant == Variant.COBBLED
                                    || variant == Variant.MOSAIC
                                    || variant == Variant.TILES
                                    || variant == Variant.CHISELED) {
                                int count = variant == Variant.SLAB ? 2 : 1;
                                if (variant == Variant.CHISELED) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, this.getBaseBlockForCrafting(family, Variant.SLAB));
                                } else {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, count);
                                }
                                // Generates stonecutter recipes also from other, less pricessed materials
                                if (family == ModBlockFamilies.STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.STONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COBBLESTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.STONE_BRICKS, count);
                                } else if (family == ModBlockFamilies.MOSSY_STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_STONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MOSSY_COBBLESTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MOSSY_STONE_BRICKS, count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_DEEPSLATE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_DEEPSLATE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_DEEPSLATE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_DEEPSLATE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DEEPSLATE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.BLACKSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BLACKSTONE_BRICKS, count);
                                } else if (family == ModBlockFamilies.POLISHED_GILDED_BLACKSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                } else if (family == ModBlockFamilies.GILDED_BLACKSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), count);
                                } else if (family == ModBlockFamilies.GILDED_BLACKSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.GILDED_BLACKSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.TUFF_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF_BRICKS, count);
                                } else if (family == ModBlockFamilies.COBBLED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF_BRICKS, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.TUFF_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_TUFF_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_TUFF_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_TUFF_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.GRANITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                } else if (family == ModBlockFamilies.GRANITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.GRANITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.COBBLED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.GRANITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.GRANITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_GRANITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_GRANITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_GRANITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.DIORITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                } else if (family == ModBlockFamilies.DIORITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.DIORITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.COBBLED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.DIORITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.DIORITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_DIORITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_DIORITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DIORITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.ANDESITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                } else if (family == ModBlockFamilies.ANDESITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.ANDESITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.COBBLED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.ANDESITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.ANDESITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_ANDESITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_ANDESITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_ANDESITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                } else if (family == ModBlockFamilies.CALCITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_CALCITE.item().get(), count);
                                } else if (family == ModBlockFamilies.CALCITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CALCITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.COBBLED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CALCITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CALCITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_CALCITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_CALCITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_CALCITE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                } else if (family == ModBlockFamilies.DRIPSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                } else if (family == ModBlockFamilies.DRIPSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.DRIPSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.COBBLED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.DRIPSTONE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.DRIPSTONE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_POLISHED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_DRIPSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_DRIPSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MOSSY_COBBLED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MOSSY_DRIPSTONE_TILES.item().get(), count);
                                } else if (family == ModBlockFamilies.END_STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.END_STONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.END_STONE_BRICKS, count);
                                } else if (family == ModBlockFamilies.POLISHED_NETHERRACK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                } else if (family == ModBlockFamilies.NETHERRACK_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_NETHERRACK.item().get(), count);
                                } else if (family == ModBlockFamilies.NETHERRACK_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_NETHERRACK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.NETHERRACK_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_MAGMA) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                } else if (family == ModBlockFamilies.MAGMA_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_MAGMA_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.MAGMA_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_MAGMA_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MAGMA_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.MUD_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_MUD, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MUD_BRICKS, count);
                                } else if (family == ModBlockFamilies.BASALT) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                } else if (family == ModBlockFamilies.POLISHED_BASALT) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                } else if (family == ModBlockFamilies.BASALT_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BASALT, count);
                                } else if (family == ModBlockFamilies.BASALT_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.BASALT_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.CUT_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                } else if (family == ModBlockFamilies.SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_SANDSTONE, count);
                                } else if (family == ModBlockFamilies.SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.CUT_RED_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                } else if (family == ModBlockFamilies.RED_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_RED_SANDSTONE, count);
                                } else if (family == ModBlockFamilies.RED_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.RED_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.CUT_SOUL_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SOUL_SANDSTONE.item().get(), count);
                                } else if (family == ModBlockFamilies.SOUL_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CUT_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), count);
                                } else if (family == ModBlockFamilies.SOUL_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CUT_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.SOUL_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_PRISMARINE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PRISMARINE, count);
                                } else if (family == ModBlockFamilies.PRISMARINE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PRISMARINE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_PRISMARINE.block().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                } else if (family == ModBlockFamilies.OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_OBSIDIAN.item().get(), count);
                                } else if (family == ModBlockFamilies.OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_CRYING_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                } else if (family == ModBlockFamilies.CRYING_OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), count);
                                } else if (family == ModBlockFamilies.CRYING_OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CRYING_OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.QUARTZ_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.QUARTZ_BLOCK, count);
                                } else if (family == ModBlockFamilies.LAPIS_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.LAPIS_BLOCK, count);
                                } else if (family == ModBlockFamilies.POLISHED_COAL) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COAL_BLOCK, count);
                                } else if (family == ModBlockFamilies.POLISHED_COAL_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COAL_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_COAL_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_REDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.REDSTONE_BLOCK, count);
                                } else if (family == ModBlockFamilies.POLISHED_REDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.REDSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_REDSTONE_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.MALACHITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.MALACHITE_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.POLISHED_AMETHYST) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.AMETHYST_BLOCK, count);
                                } else if (family == ModBlockFamilies.POLISHED_AMETHYST_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.AMETHYST_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.POLISHED_AMETHYST_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.HARDENED_RESIN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.HARDENED_RESIN_BLOCK.item().get(), count);
                                } else if (family == ModBlockFamilies.BONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.BONE_MOSAIC.item().get(), count);
                                } else if (family == ModBlockFamilies.BONE_MOSAIC) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.BONE_BRICKS.item().get(), count);
                                } else if (family == ModBlockFamilies.CUT_PACKED_ICE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_ICE, count);
                                } else if (family == ModBlockFamilies.PACKED_ICE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_ICE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CUT_PACKED_ICE.item().get(), count);
                                } else if (family == ModBlockFamilies.CUT_BLUE_ICE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLUE_ICE, count);
                                } else if (family == ModBlockFamilies.BLUE_ICE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLUE_ICE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CUT_BLUE_ICE.item().get(), count);
                                } else if (family == ModBlockFamilies.CUT_PACKED_SNOW) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.PACKED_SNOW.item().get(), count);
                                } else if (family == ModBlockFamilies.PACKED_SNOW_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.PACKED_SNOW.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBlocks.CUT_PACKED_SNOW.item().get(), count);

                                    //BOP Compat

                                } else if (family == ModBOPBlockFamilies.CUT_WHITE_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                } else if (family == ModBOPBlockFamilies.WHITE_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_WHITE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_WHITE_SANDSTONE, count);
                                } else if (family == ModBOPBlockFamilies.WHITE_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_WHITE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_WHITE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBOPBlocks.WHITE_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBOPBlockFamilies.CUT_ORANGE_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                } else if (family == ModBOPBlockFamilies.ORANGE_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_ORANGE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_ORANGE_SANDSTONE, count);
                                } else if (family == ModBOPBlockFamilies.ORANGE_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_ORANGE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_ORANGE_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBOPBlockFamilies.CUT_BLACK_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                } else if (family == ModBOPBlockFamilies.BLACK_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_BLACK_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_BLACK_SANDSTONE, count);
                                } else if (family == ModBOPBlockFamilies.BLACK_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_BLACK_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_BLACK_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBOPBlocks.BLACK_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == ModBOPBlockFamilies.BRIMSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get(), count);
                                } else if (family == ModBOPBlockFamilies.BRIMSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BRIMSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BRIMSTONE_BRICKS, count);
                                } else if (family == ModBOPBlockFamilies.POLISHED_ROSE_QUARTZ) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ROSE_QUARTZ_BLOCK, count);
                                } else if (family == ModBOPBlockFamilies.POLISHED_ROSE_QUARTZ_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ROSE_QUARTZ_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), count);
                                } else if (family == ModRUBlockFamilies.POLISHED_CHALK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                } else if (family == ModRUBlockFamilies.CHALK_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                } else if (family == ModRUBlockFamilies.CHALK_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK_BRICKS.get());
                                } else if (family == ModRUBlockFamilies.COBBLED_CHALK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK_BRICKS.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.CHALK_TILES.item().get());
                                } else if (family == ModRUBlockFamilies.MOSSY_POLISHED_CHALK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK.item().get(), count);
                                } else if (family == ModRUBlockFamilies.MOSSY_CHALK_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                } else if (family == ModRUBlockFamilies.MOSSY_CHALK_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK_BRICKS.item().get(), count);
                                } else if (family == ModRUBlockFamilies.MOSSY_COBBLED_CHALK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_CHALK_TILES.item().get(), count);
                                } else if (family == ModRUBlockFamilies.POLISHED_ARGILLITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                } else if (family == ModRUBlockFamilies.ARGILLITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.POLISHED_ARGILLITE.item().get());
                                } else if (family == ModRUBlockFamilies.ARGILLITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.POLISHED_ARGILLITE.item().get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.ARGILLITE_BRICKS.item().get());
                                } else if (family == ModRUBlockFamilies.COBBLED_ARGILLITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.POLISHED_ARGILLITE.item().get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.ARGILLITE_BRICKS.item().get());
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.ARGILLITE_TILES.item().get());
                                } else if (family == ModRUBlockFamilies.MOSSY_POLISHED_ARGILLITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                } else if (family == ModRUBlockFamilies.MOSSY_ARGILLITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                } else if (family == ModRUBlockFamilies.MOSSY_ARGILLITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), count);
                                } else if (family == ModRUBlockFamilies.MOSSY_COBBLED_ARGILLITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), count);
                                } else if (family == ModRUBlockFamilies.POLISHED_COBALT_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                } else if (family == ModRUBlockFamilies.COBALT_OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.POLISHED_COBALT_OBSIDIAN.item().get(), count);
                                } else if (family == ModRUBlockFamilies.COBALT_OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.POLISHED_COBALT_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, ModRUBlocks.COBALT_OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == ModDBBlockFamilies.SULFUR_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.SULFUR.getBase().asItem(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.POLISHED_SULFUR.getBase().asItem(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.SULFUR_BRICKS.getBase().asItem(), count);
                                } else if (family == ModDBBlockFamilies.CINNABAR_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.CINNABAR.getBase().asItem(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.POLISHED_CINNABAR.getBase().asItem(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.CINNABAR_BRICKS.getBase().asItem(), count);
                                }
                            }
                        }
                    }
                }
        );
    }

    protected void mossy(ItemLike result, ItemLike base) { // Crafting recipe for mossy blocks like mossy cobblestone
        this.shapeless(RecipeCategory.BUILDING_BLOCKS, result)
                .requires(Blocks.STONE).requires(Ingredient.of(Blocks.MOSS_BLOCK, Blocks.VINE))
                .group("making_mossy")
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base), result.asItem().getDescriptionId() + "_from_moss");
    }

    protected void button(ItemLike result, ItemLike base) {
        this.buttonBuilder(result, Ingredient.of(base)).unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base));
    }

    protected void stairs(ItemLike result, ItemLike base) {
        this.stairBuilder(result, Ingredient.of(base)).unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base));
    }

    protected void adornedBricks(ItemLike result, ItemLike material) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
                .define('b', Tags.Items.BRICKS_NORMAL).define('m', material)
                .pattern("bm").pattern("mb").group("adorned_bricks")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void adornedBricks(ItemLike result, TagKey<Item> material) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
                .define('b', Tags.Items.BRICKS_NORMAL).define('m', material)
                .pattern("bm").pattern("mb").group("adorned_bricks")
                .unlockedBy("has" + material.toString(), this.has(material))
                .save(this.outputIfRegistered(result));
    }

    protected void fence(ItemLike result, ItemLike material, ItemLike stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("msm").pattern("msm").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void fence(ItemLike result, ItemLike material, TagKey<Item> stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("msm").pattern("msm").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void fenceGate(ItemLike result, ItemLike material, ItemLike stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("sms").pattern("sms").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void fenceGate(ItemLike result, ItemLike material, TagKey<Item> stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("sms").pattern("sms").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void smelting(ItemLike result, ItemLike material, RecipeCategory category, CookingBookCategory cookingCategory, float experience, int cookingTime) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(material), category, cookingCategory, result, experience, cookingTime)
                .group("misc")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void smelting(ItemLike result, ItemLike material, RecipeCategory category, CookingBookCategory cookingCategory, float experience, int cookingTime, ItemLike unlockedBy) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(material), category, cookingCategory, result, experience, cookingTime)
                .group("misc")
                .unlockedBy(getHasName(unlockedBy), this.has(unlockedBy))
                .save(this.outputIfRegistered(result, material));
    }

    protected void blasting(ItemLike result, ItemLike material, RecipeCategory category, CookingBookCategory cookingCategory, float experience, int cookingTime) {
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(material), category, cookingCategory, result, experience, cookingTime)
                .group("misc")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material));
    }

    protected void horizontalPane(ItemLike result, ItemLike pane, ItemLike unlockedBy) {
        this.shaped(RecipeCategory.DECORATIONS, result, 3)
                .define('p', pane)
                .pattern("ppp").group("horizontal_panes")
                .unlockedBy(getHasName(unlockedBy), this.has(unlockedBy))
                .save(this.outputIfRegistered(result, pane));
        this.shaped(RecipeCategory.DECORATIONS, pane, 3)
                .define('p', result)
                .pattern("p").pattern("p").pattern("p").group("horizontal_panes_reverse")
                .unlockedBy(getHasName(unlockedBy), this.has(unlockedBy))
                .save(this.outputIfRegistered(result, pane));
    }

    protected void coloredLamps(ItemLike result, TagKey<Item> itemTag, ItemLike dye) {
        this.shapeless(RecipeCategory.DECORATIONS, result)
                .requires(dye)
                .requires(itemTag)
                .group("lamp_dyeing")
                .unlockedBy(getHasName(Blocks.REDSTONE_LAMP), this.has(ModItemTags.LAMPS))
                .save(this.outputIfRegistered(result), result.toString() + "_from_dyeing");
    }

    protected void coloredWool(ItemLike result, TagKey<Item> itemTag, ItemLike dye) {
        this.shapeless(RecipeCategory.DECORATIONS, result)
                .requires(dye)
                .requires(itemTag)
                .group("wool_dyeing")
                .unlockedBy(getHasName(Blocks.WHITE_WOOL), this.has(ItemTags.WOOL))
                .save(this.outputIfRegistered(result), result.toString() + "_from_dyeing");
    }

    protected void prideColor(ItemLike result, ItemLike uncolored) { // Custom crafting Recipe for blocks like pride bricks
        this.shaped(RecipeCategory.DECORATIONS, result)
                .define('p', Items.PINK_DYE)
                .define('r', Items.RED_DYE)
                .define('o', Items.ORANGE_DYE)
                .define('y', Items.YELLOW_DYE)
                .define('g', Items.GREEN_DYE)
                .define('c', Items.CYAN_DYE)
                .define('b', Items.BLUE_DYE)
                .define('v', Items.PURPLE_DYE)
                .define('a', uncolored)
                .pattern("roy")
                .pattern("pag")
                .pattern("vbc")
                .unlockedBy(getHasName(Blocks.BRICKS), this.has(Blocks.BRICKS))
                .save(this.outputIfRegistered(result, uncolored), result.toString() + "_from_coloring");
    }

    protected void pillar(ItemLike pillar, ItemLike base) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, pillar)
                .define('b', base)
                .pattern("b")
                .pattern("b")
                .group("pillars")
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(pillar, base));
    }

    protected void smeltingResultFromBase(ItemLike result, ItemLike base) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(base), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, result, 0.1F, 200)
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base));
    }

    protected void polished(RecipeCategory category, ItemLike result, ItemLike base) {
        this.polishedBuilder(category, result, Ingredient.of(base))
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base));
    }

    protected void oreSmelting(List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group) {
        this.oreCooking(SmeltingRecipe::new, smeltables, craftingCategory, cookingCategory, result, experience, cookingTime, group, "_from_smelting");
    }

    protected void oreBlasting(List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group) {
        this.oreCooking(BlastingRecipe::new, smeltables, craftingCategory, cookingCategory, result, experience, cookingTime, group, "_from_blasting");
    }

    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike item : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(item), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group)
                    .unlockedBy(getHasName(item), this.has(item))
                    .save(this.outputIfRegistered(result, item), getItemName(result) + fromDesc + "_" + getItemName(item));
        }
    }

    protected void oneToOneConversionRecipe(ItemLike product, ItemLike resource, @Nullable String group) {
        this.oneToOneConversionRecipe(product, resource, group, 1);
    }

    protected void oneToOneConversionRecipe(ItemLike product, ItemLike resource, @Nullable String group, int productCount) {
        this.shapeless(RecipeCategory.MISC, product, productCount).requires(resource).group(group)
                .unlockedBy(getHasName(resource), this.has(resource))
                .save(this.outputIfRegistered(product, resource), getConversionRecipeName(product, resource));
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike material, int count) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(material), category, result, count)
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material),
                        getConversionRecipeName(result, material) + "_stonecutting");
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike material) {
        stonecutterResultFromBase(category, result, material, 1);
    }

    protected void buildRecipes() {

        generateForEnabledBlockFamilies(FeatureFlagSet.of(FeatureFlags.VANILLA)); // Auto-generate crafting recipes for blocks in blockfamilies

        // Manually generate custom crafting recipes:

        //Stone Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_TILES.item().get(), Blocks.COBBLESTONE);
        fence(ModBlocks.STONE_TILE_FENCE.item().get(), ModBlocks.STONE_TILES.item().get(), Tags.Items.COBBLESTONES_NORMAL, 6);
        fenceGate(ModBlocks.STONE_TILE_FENCE_GATE.item().get(), ModBlocks.STONE_TILES.item().get(), Tags.Items.COBBLESTONES_NORMAL, 2);

        //Mossy Stone Set
        mossy(ModBlocks.MOSSY_STONE.item().get(), Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE, ModBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_SLAB, ModBlocks.MOSSY_STONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_STAIRS, ModBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_WALL, ModBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICKS, ModBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_SLAB, ModBlocks.MOSSY_STONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_STAIRS, ModBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_WALL, ModBlocks.MOSSY_STONE.item().get());
        mossy(ModBlocks.MOSSY_SMOOTH_STONE.item().get(), Blocks.SMOOTH_STONE);
        mossy(ModBlocks.MOSSY_STONE_TILES.item().get(), ModBlocks.STONE_TILES.item().get());
        fence(ModBlocks.MOSSY_STONE_TILE_FENCE.item().get(), ModBlocks.MOSSY_STONE_TILES.item().get(), Tags.Items.COBBLESTONES_MOSSY, 6);
        fenceGate(ModBlocks.MOSSY_STONE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_STONE_TILES.item().get(), Tags.Items.COBBLESTONES_MOSSY, 2);

        //Deepslate Set
        fence(ModBlocks.DEEPSLATE_TILE_FENCE.item().get(), Blocks.DEEPSLATE_TILES, Tags.Items.COBBLESTONES_DEEPSLATE, 6);
        fenceGate(ModBlocks.DEEPSLATE_TILE_FENCE_GATE.item().get(), Blocks.DEEPSLATE_TILES, Tags.Items.COBBLESTONES_DEEPSLATE, 2);

        //Mossy Deepslate Set

        mossy(ModBlocks.MOSSY_DEEPSLATE.item().get(), Blocks.DEEPSLATE);
        mossy(ModBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), Blocks.COBBLED_DEEPSLATE);
        mossy(ModBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), Blocks.POLISHED_DEEPSLATE);
        mossy(ModBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), Blocks.DEEPSLATE_BRICKS);
        mossy(ModBlocks.MOSSY_DEEPSLATE_TILES.item().get(), Blocks.DEEPSLATE_TILES);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), ModBlocks.MOSSY_DEEPSLATE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), ModBlocks.MOSSY_POLISHED_DEEPSLATE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), ModBlocks.MOSSY_DEEPSLATE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), ModBlocks.MOSSY_DEEPSLATE_TILES.item().get());
        smelting(ModBlocks.MOSSY_DEEPSLATE.item().get(), ModBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_DEEPSLATE_TILE_FENCE.item().get(), ModBlocks.MOSSY_DEEPSLATE_TILES.item().get(), ModBlocks.MOSSY_DEEPSLATE.item().get(), 6);
        fence(ModBlocks.MOSSY_DEEPSLATE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_DEEPSLATE_TILES.item().get(), ModBlocks.MOSSY_DEEPSLATE.item().get(), 2);

        //Blackstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACKSTONE_TILES.item().get(), Blocks.POLISHED_BLACKSTONE_BRICKS);
        fence(ModBlocks.BLACKSTONE_TILE_FENCE.item().get(), ModBlocks.BLACKSTONE_TILES.item().get(), Blocks.BLACKSTONE, 6);
        fenceGate(ModBlocks.BLACKSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.BLACKSTONE_TILES.item().get(), Blocks.BLACKSTONE, 2);

        //Gilded Blackstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), Blocks.GILDED_BLACKSTONE);
        fence(ModBlocks.GILDED_BLACKSTONE_TILE_FENCE.item().get(), ModBlocks.GILDED_BLACKSTONE_TILES.item().get(), Blocks.GILDED_BLACKSTONE, 6);
        fenceGate(ModBlocks.GILDED_BLACKSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.GILDED_BLACKSTONE_TILES.item().get(), Blocks.GILDED_BLACKSTONE, 2);

        //Tuff Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_TUFF.item().get(), Blocks.TUFF);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_TUFF.item().get(), Blocks.POLISHED_TUFF);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_TUFF.item().get(), Blocks.TUFF_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_TUFF.item().get(), ModBlocks.TUFF_TILES.item().get());
        smelting(Blocks.TUFF, ModBlocks.COBBLED_TUFF.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUFF_TILES.item().get(), Blocks.TUFF_BRICKS);
        fence(ModBlocks.TUFF_TILE_FENCE.item().get(), ModBlocks.TUFF_TILES.item().get(), Blocks.TUFF, 6);
        fenceGate(ModBlocks.TUFF_TILE_FENCE_GATE.item().get(), ModBlocks.TUFF_TILES.item().get(), Blocks.TUFF, 2);

        //Mossy Tuff Set

        mossy(ModBlocks.MOSSY_TUFF.item().get(), Blocks.TUFF);
        mossy(ModBlocks.MOSSY_COBBLED_TUFF.item().get(), ModBlocks.COBBLED_TUFF.item().get());
        mossy(ModBlocks.MOSSY_POLISHED_TUFF.item().get(), Blocks.POLISHED_TUFF);
        mossy(ModBlocks.MOSSY_TUFF_BRICKS.item().get(), Blocks.TUFF_BRICKS);
        mossy(ModBlocks.MOSSY_TUFF_TILES.item().get(), ModBlocks.TUFF_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_TUFF.item().get(), ModBlocks.MOSSY_TUFF.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_TUFF.item().get(), ModBlocks.MOSSY_POLISHED_TUFF.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_TUFF.item().get(), ModBlocks.MOSSY_TUFF_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_TUFF.item().get(), ModBlocks.MOSSY_TUFF_TILES.item().get());
        smelting(ModBlocks.MOSSY_TUFF.item().get(), ModBlocks.MOSSY_COBBLED_TUFF.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_TUFF_TILE_FENCE.item().get(), ModBlocks.MOSSY_TUFF_TILES.item().get(), ModBlocks.MOSSY_TUFF.item().get(), 6);
        fence(ModBlocks.MOSSY_TUFF_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_TUFF_TILES.item().get(), ModBlocks.MOSSY_TUFF.item().get(), 2);

        //Granite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_GRANITE.item().get(), Blocks.GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_GRANITE.item().get(), Blocks.POLISHED_GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_GRANITE.item().get(), ModBlocks.GRANITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_GRANITE.item().get(), ModBlocks.GRANITE_TILES.item().get());
        smelting(Blocks.GRANITE, ModBlocks.COBBLED_GRANITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_GRANITE_WALL.item().get(), Blocks.GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRANITE_BRICKS.item().get(), Blocks.GRANITE);
        fence(ModBlocks.GRANITE_TILE_FENCE.item().get(), ModBlocks.GRANITE_TILES.item().get(), Blocks.GRANITE, 6);
        fenceGate(ModBlocks.GRANITE_TILE_FENCE_GATE.item().get(), ModBlocks.GRANITE_TILES.item().get(), Blocks.GRANITE, 2);

        //Mossy Granite Set

        mossy(ModBlocks.MOSSY_GRANITE.item().get(), Blocks.GRANITE);
        mossy(ModBlocks.MOSSY_COBBLED_GRANITE.item().get(), ModBlocks.COBBLED_GRANITE.item().get());
        mossy(ModBlocks.MOSSY_POLISHED_GRANITE.item().get(), Blocks.POLISHED_GRANITE);
        mossy(ModBlocks.MOSSY_GRANITE_BRICKS.item().get(), ModBlocks.GRANITE_BRICKS.item().get());
        mossy(ModBlocks.MOSSY_GRANITE_TILES.item().get(), ModBlocks.GRANITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_GRANITE.item().get(), ModBlocks.MOSSY_GRANITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_GRANITE.item().get(), ModBlocks.MOSSY_POLISHED_GRANITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_GRANITE.item().get(), ModBlocks.MOSSY_GRANITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_GRANITE.item().get(), ModBlocks.MOSSY_GRANITE_TILES.item().get());
        smelting(ModBlocks.MOSSY_GRANITE.item().get(), ModBlocks.MOSSY_COBBLED_GRANITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_GRANITE_TILE_FENCE.item().get(), ModBlocks.MOSSY_GRANITE_TILES.item().get(), ModBlocks.MOSSY_GRANITE.item().get(), 6);
        fence(ModBlocks.MOSSY_GRANITE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_GRANITE_TILES.item().get(), ModBlocks.MOSSY_GRANITE.item().get(), 2);

        //Diorite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DIORITE.item().get(), Blocks.DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DIORITE.item().get(), Blocks.POLISHED_DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DIORITE.item().get(), ModBlocks.DIORITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DIORITE.item().get(), ModBlocks.DIORITE_TILES.item().get());
        smelting(Blocks.DIORITE, ModBlocks.COBBLED_DIORITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_DIORITE_WALL.item().get(), Blocks.DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DIORITE_BRICKS.item().get(), Blocks.DIORITE);
        fence(ModBlocks.DIORITE_TILE_FENCE.item().get(), ModBlocks.DIORITE_TILES.item().get(), Blocks.DIORITE, 6);
        fenceGate(ModBlocks.DIORITE_TILE_FENCE_GATE.item().get(), ModBlocks.DIORITE_TILES.item().get(), Blocks.DIORITE, 2);

        //Mossy Diorite Set

        mossy(ModBlocks.MOSSY_DIORITE.item().get(), Blocks.DIORITE);
        mossy(ModBlocks.MOSSY_COBBLED_DIORITE.item().get(), ModBlocks.COBBLED_DIORITE.item().get());
        mossy(ModBlocks.MOSSY_POLISHED_DIORITE.item().get(), Blocks.POLISHED_DIORITE);
        mossy(ModBlocks.MOSSY_DIORITE_BRICKS.item().get(), ModBlocks.DIORITE_BRICKS.item().get());
        mossy(ModBlocks.MOSSY_DIORITE_TILES.item().get(), ModBlocks.DIORITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DIORITE.item().get(), ModBlocks.MOSSY_DIORITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DIORITE.item().get(), ModBlocks.MOSSY_POLISHED_DIORITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DIORITE.item().get(), ModBlocks.MOSSY_DIORITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DIORITE.item().get(), ModBlocks.MOSSY_DIORITE_TILES.item().get());
        smelting(ModBlocks.MOSSY_DIORITE.item().get(), ModBlocks.MOSSY_COBBLED_DIORITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_DIORITE_TILE_FENCE.item().get(), ModBlocks.MOSSY_DIORITE_TILES.item().get(), ModBlocks.MOSSY_DIORITE.item().get(), 6);
        fence(ModBlocks.MOSSY_DIORITE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_DIORITE_TILES.item().get(), ModBlocks.MOSSY_DIORITE.item().get(), 2);

        //Andesite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_ANDESITE.item().get(), Blocks.ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_ANDESITE.item().get(), Blocks.POLISHED_ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_ANDESITE.item().get(), ModBlocks.ANDESITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_ANDESITE.item().get(), ModBlocks.ANDESITE_TILES.item().get());
        smelting(Blocks.ANDESITE, ModBlocks.COBBLED_ANDESITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_ANDESITE_WALL.item().get(), Blocks.ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_BRICKS.item().get(), Blocks.ANDESITE);
        fence(ModBlocks.ANDESITE_TILE_FENCE.item().get(), ModBlocks.ANDESITE_TILES.item().get(), Blocks.ANDESITE, 6);
        fenceGate(ModBlocks.ANDESITE_TILE_FENCE_GATE.item().get(), ModBlocks.ANDESITE_TILES.item().get(), Blocks.ANDESITE, 2);

        //Mossy Andesite Set

        mossy(ModBlocks.MOSSY_ANDESITE.item().get(), Blocks.ANDESITE);
        mossy(ModBlocks.MOSSY_COBBLED_ANDESITE.item().get(), ModBlocks.COBBLED_ANDESITE.item().get());
        mossy(ModBlocks.MOSSY_POLISHED_ANDESITE.item().get(), Blocks.POLISHED_ANDESITE);
        mossy(ModBlocks.MOSSY_ANDESITE_BRICKS.item().get(), ModBlocks.ANDESITE_BRICKS.item().get());
        mossy(ModBlocks.MOSSY_ANDESITE_TILES.item().get(), ModBlocks.ANDESITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_ANDESITE.item().get(), ModBlocks.MOSSY_ANDESITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_ANDESITE.item().get(), ModBlocks.MOSSY_POLISHED_ANDESITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_ANDESITE.item().get(), ModBlocks.MOSSY_ANDESITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_ANDESITE.item().get(), ModBlocks.MOSSY_ANDESITE_TILES.item().get());
        smelting(ModBlocks.MOSSY_ANDESITE.item().get(), ModBlocks.MOSSY_COBBLED_ANDESITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_ANDESITE_TILE_FENCE.item().get(), ModBlocks.MOSSY_ANDESITE_TILES.item().get(), ModBlocks.MOSSY_ANDESITE.item().get(), 6);
        fence(ModBlocks.MOSSY_ANDESITE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_ANDESITE_TILES.item().get(), ModBlocks.MOSSY_ANDESITE.item().get(), 2);

        //Calcite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_CALCITE.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_CALCITE.item().get(), ModBlocks.POLISHED_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_CALCITE.item().get(), ModBlocks.CALCITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_CALCITE.item().get(), ModBlocks.CALCITE_TILES.item().get());
        smelting(Blocks.CALCITE, ModBlocks.COBBLED_CALCITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE.item().get(), Blocks.CALCITE);
        fence(ModBlocks.CALCITE_TILE_FENCE.item().get(), ModBlocks.CALCITE_TILES.item().get(), Blocks.CALCITE, 6);
        fenceGate(ModBlocks.CALCITE_TILE_FENCE_GATE.item().get(), ModBlocks.CALCITE_TILES.item().get(), Blocks.CALCITE, 2);

        //Mossy Calcite Set

        mossy(ModBlocks.MOSSY_CALCITE.item().get(), Blocks.CALCITE);
        mossy(ModBlocks.MOSSY_COBBLED_CALCITE.item().get(), ModBlocks.COBBLED_CALCITE.item().get());
        mossy(ModBlocks.MOSSY_POLISHED_CALCITE.item().get(), ModBlocks.POLISHED_CALCITE.item().get());
        mossy(ModBlocks.MOSSY_CALCITE_BRICKS.item().get(), ModBlocks.CALCITE_BRICKS.item().get());
        mossy(ModBlocks.MOSSY_CALCITE_TILES.item().get(), ModBlocks.CALCITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_CALCITE.item().get(), ModBlocks.MOSSY_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_CALCITE.item().get(), ModBlocks.MOSSY_POLISHED_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_CALCITE.item().get(), ModBlocks.MOSSY_CALCITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_CALCITE.item().get(), ModBlocks.MOSSY_CALCITE_TILES.item().get());
        smelting(ModBlocks.MOSSY_CALCITE.item().get(), ModBlocks.MOSSY_COBBLED_CALCITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_CALCITE_TILE_FENCE.item().get(), ModBlocks.MOSSY_CALCITE_TILES.item().get(), ModBlocks.MOSSY_CALCITE.item().get(), 6);
        fence(ModBlocks.MOSSY_CALCITE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_CALCITE_TILES.item().get(), ModBlocks.MOSSY_CALCITE.item().get(), 2);

        //Dripstone Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DRIPSTONE.item().get(), ModBlocks.POLISHED_DRIPSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DRIPSTONE.item().get(), ModBlocks.DRIPSTONE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DRIPSTONE.item().get(), ModBlocks.DRIPSTONE_TILES.item().get());
        smelting(Blocks.DRIPSTONE_BLOCK, ModBlocks.COBBLED_DRIPSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        fence(ModBlocks.DRIPSTONE_TILE_FENCE.item().get(), ModBlocks.DRIPSTONE_TILES.item().get(), Blocks.DRIPSTONE_BLOCK, 6);
        fenceGate(ModBlocks.DRIPSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.DRIPSTONE_TILES.item().get(), Blocks.DRIPSTONE_BLOCK, 2);

        //Mossy Dripstone Set

        mossy(ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), Blocks.DRIPSTONE_BLOCK);
        mossy(ModBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), ModBlocks.COBBLED_DRIPSTONE.item().get());
        mossy(ModBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), ModBlocks.POLISHED_DRIPSTONE.item().get());
        mossy(ModBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), ModBlocks.DRIPSTONE_BRICKS.item().get());
        mossy(ModBlocks.MOSSY_DRIPSTONE_TILES.item().get(), ModBlocks.DRIPSTONE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), ModBlocks.MOSSY_POLISHED_DRIPSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), ModBlocks.MOSSY_DRIPSTONE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), ModBlocks.MOSSY_DRIPSTONE_TILES.item().get());
        smelting(ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), ModBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModBlocks.MOSSY_DRIPSTONE_TILE_FENCE.item().get(), ModBlocks.MOSSY_DRIPSTONE_TILES.item().get(), ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), 6);
        fence(ModBlocks.MOSSY_DRIPSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.MOSSY_DRIPSTONE_TILES.item().get(), ModBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), 2);

        //Endstone Set
        smelting(ModBlocks.SMOOTH_END_STONE.item().get(), Blocks.END_STONE, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE_BRICKS);
        fence(ModBlocks.END_STONE_TILE_FENCE.item().get(), ModBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE, 6);
        fenceGate(ModBlocks.END_STONE_TILE_FENCE_GATE.item().get(), ModBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE, 2);

        //Netherrack Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERRACK.item().get(), Blocks.NETHERRACK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERRACK.item().get(), Blocks.NETHERRACK);
        fence(ModBlocks.NETHERRACK_TILE_FENCE.item().get(), ModBlocks.NETHERRACK_TILES.item().get(), Blocks.NETHERRACK, 6);
        fenceGate(ModBlocks.NETHERRACK_TILE_FENCE_GATE.item().get(), ModBlocks.NETHERRACK_TILES.item().get(), Blocks.NETHERRACK, 2);

        //Magma Set
        fence(ModBlocks.MAGMA_TILE_FENCE.item().get(), ModBlocks.MAGMA_TILES.item().get(), Blocks.MAGMA_BLOCK, 6);
        fenceGate(ModBlocks.MAGMA_TILE_FENCE_GATE.item().get(), ModBlocks.MAGMA_TILES.item().get(), Blocks.MAGMA_BLOCK, 2);

        //Packed Mud Set
        smelting(ModBlocks.FIRED_MUD_BLOCK.item().get(), Blocks.PACKED_MUD, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MUD_TILES.item().get(), Blocks.MUD_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MUD_TILES.item().get(), Blocks.MUD_BRICKS);
        fence(ModBlocks.MUD_TILE_FENCE.item().get(), ModBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD, 6);
        fenceGate(ModBlocks.MUD_TILE_FENCE_GATE.item().get(), ModBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD, 2);

        //Basalt Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.BASALT, Blocks.SMOOTH_BASALT);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_BASALT, Blocks.SMOOTH_BASALT);
        fence(ModBlocks.BASALT_TILE_FENCE.item().get(), ModBlocks.BASALT_TILES.item().get(), Blocks.BASALT, 4);
        fenceGate(ModBlocks.BASALT_TILE_FENCE_GATE.item().get(), ModBlocks.BASALT_TILES.item().get(), Blocks.BASALT, 2);

        //Sandstone Set
        fence(ModBlocks.SANDSTONE_TILE_FENCE.item().get(), ModBlocks.SANDSTONE_TILES.item().get(), Blocks.SANDSTONE, 6);
        fenceGate(ModBlocks.SANDSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.SANDSTONE_TILES.item().get(), Blocks.SANDSTONE, 2);

        //Red Sandstone Set
        fence(ModBlocks.RED_SANDSTONE_TILE_FENCE.item().get(), ModBlocks.RED_SANDSTONE_TILES.item().get(), Blocks.RED_SANDSTONE, 6);
        fenceGate(ModBlocks.RED_SANDSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.RED_SANDSTONE_TILES.item().get(), Blocks.RED_SANDSTONE, 2);

        //Soul Sandstone Set
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOUL_SANDSTONE.item().get(), 1)
                .define('s', Ingredient.of(Blocks.SOUL_SAND, Blocks.SOUL_SOIL))
                .pattern("ss").pattern("ss")
                .group("soul_sand").unlockedBy(getHasName(Blocks.SOUL_SAND), this.has(Blocks.SOUL_SAND))
                .save(outputIfRegistered(ModBlocks.SOUL_SANDSTONE.item().get()));
        smelting(ModBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), ModBlocks.SOUL_SANDSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS,
                0.5F, 200);
        fence(ModBlocks.SOUL_SANDSTONE_TILE_FENCE.item().get(), ModBlocks.SOUL_SANDSTONE_TILES.item().get(), ModBlocks.SOUL_SANDSTONE.item().get(), 6);
        fenceGate(ModBlocks.SOUL_SANDSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.SOUL_SANDSTONE_TILES.item().get(), ModBlocks.SOUL_SANDSTONE.item().get(), 2);

        //Prismarine
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PRISMARINE.item().get(), Blocks.PRISMARINE);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRISMARINE_TILES.item().get(), ModBlocks.POLISHED_PRISMARINE.item().get());
        fence(ModBlocks.PRISMARINE_TILE_FENCE.item().get(), ModBlocks.PRISMARINE_TILES.item().get(), Items.PRISMARINE_SHARD, 6);
        fenceGate(ModBlocks.PRISMARINE_TILE_FENCE_GATE.item().get(), ModBlocks.PRISMARINE_TILES.item().get(), Items.PRISMARINE_SHARD, 2);

        //Obsidian
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN.item().get(), Blocks.OBSIDIAN);
        fence(ModBlocks.OBSIDIAN_TILE_FENCE.item().get(), ModBlocks.OBSIDIAN_TILES.item().get(), Blocks.OBSIDIAN, 6);
        fenceGate(ModBlocks.OBSIDIAN_TILE_FENCE_GATE.item().get(), ModBlocks.OBSIDIAN_TILES.item().get(), Blocks.OBSIDIAN, 2);

        //Crying Obsidian
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), Blocks.CRYING_OBSIDIAN);
        fence(ModBlocks.CRYING_OBSIDIAN_TILE_FENCE.item().get(), ModBlocks.CRYING_OBSIDIAN_TILES.item().get(), Blocks.CRYING_OBSIDIAN, 6);
        fenceGate(ModBlocks.CRYING_OBSIDIAN_TILE_FENCE_GATE.item().get(), ModBlocks.CRYING_OBSIDIAN_TILES.item().get(), Blocks.CRYING_OBSIDIAN, 2);

        //Bricks Set
        fence(ModBlocks.BRICK_FENCE.item().get(), Blocks.BRICKS, Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.BRICK_FENCE_GATE.item().get(), Blocks.BRICKS, Tags.Items.BRICKS_NORMAL, 2);

        //Pride Bricks Set
        prideColor(ModBlocks.PRIDE_BRICKS.item().get(), Blocks.BRICKS);
        prideColor(ModBlocks.PRIDE_BRICK_SLAB.item().get(), Blocks.BRICK_SLAB);
        prideColor(ModBlocks.PRIDE_BRICK_STAIRS.item().get(), Blocks.BRICK_STAIRS);
        prideColor(ModBlocks.PRIDE_BRICK_WALL.item().get(), Blocks.BRICK_WALL);
        prideColor(ModBlocks.PRIDE_BRICK_FENCE.item().get(), ModBlocks.BRICK_FENCE.item().get());
        prideColor(ModBlocks.PRIDE_BRICK_FENCE_GATE.item().get(), ModBlocks.BRICK_FENCE_GATE.item().get());
        fence(ModBlocks.PRIDE_BRICK_FENCE.item().get(), ModBlocks.PRIDE_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.PRIDE_BRICK_FENCE_GATE.item().get(), ModBlocks.PRIDE_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Resin Set

        smelting(ModBlocks.HARDENED_RESIN_BLOCK.item().get(), Blocks.RESIN_BLOCK, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);

        fence(ModBlocks.HARDENED_RESIN_FENCE.item().get(), ModBlocks.HARDENED_RESIN_BLOCK.item().get(), Items.RESIN_CLUMP, 6);
        fence(ModBlocks.HARDENED_RESIN_FENCE_GATE.item().get(), ModBlocks.HARDENED_RESIN_BLOCK.item().get(), Items.RESIN_CLUMP, 2);

        fence(ModBlocks.RESIN_BRICK_FENCE.item().get(), Blocks.RESIN_BRICKS, Tags.Items.BRICKS_RESIN, 6);
        fenceGate(ModBlocks.RESIN_BRICK_FENCE_GATE.item().get(), Blocks.RESIN_BRICKS, Tags.Items.BRICKS_RESIN, 2);

        //Nether Bricks Set
        fenceGate(ModBlocks.NETHER_BRICK_FENCE_GATE.item().get(), Blocks.NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 2);

        //Red Nether Bricks Set
        fence(ModBlocks.RED_NETHER_BRICK_FENCE.item().get(), Blocks.RED_NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 6);
        fenceGate(ModBlocks.RED_NETHER_BRICK_FENCE_GATE.item().get(), Blocks.RED_NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 2);

        //Purpur Set
        fence(ModBlocks.PURPUR_FENCE.item().get(), Blocks.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 6);
        fenceGate(ModBlocks.PURPUR_FENCE_GATE.item().get(), Blocks.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 2);

        //Quartz Set
        fence(ModBlocks.QUARTZ_FENCE.item().get(), Blocks.QUARTZ_BLOCK, Tags.Items.GEMS_QUARTZ, 6);
        fenceGate(ModBlocks.QUARTZ_FENCE_GATE.item().get(), Blocks.QUARTZ_BLOCK, Tags.Items.GEMS_QUARTZ, 2);

        adornedBricks(ModBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_QUARTZ);
        fence(ModBlocks.QUARTZ_ADORNED_BRICK_FENCE.item().get(), ModBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.QUARTZ_ADORNED_BRICK_FENCE_GATE.item().get(), ModBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Lapis Set
        fence(ModBlocks.LAPIS_FENCE.item().get(), Blocks.LAPIS_BLOCK, Tags.Items.GEMS_LAPIS, 6);
        fenceGate(ModBlocks.LAPIS_FENCE_GATE.item().get(), Blocks.LAPIS_BLOCK, Tags.Items.GEMS_LAPIS, 2);

        adornedBricks(ModBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_LAPIS);
        fence(ModBlocks.LAPIS_ADORNED_BRICK_FENCE.item().get(), ModBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.LAPIS_ADORNED_BRICK_FENCE_GATE.item().get(), ModBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Redstone Set
        polished(RecipeCategory.REDSTONE, ModBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Blocks.REDSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.REDSTONE, ModBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Blocks.REDSTONE_BLOCK);
        fence(ModBlocks.POLISHED_REDSTONE_FENCE.item().get(), ModBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Tags.Items.DUSTS_REDSTONE, 6);
        fenceGate(ModBlocks.POLISHED_REDSTONE_FENCE_GATE.item().get(), ModBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Tags.Items.DUSTS_REDSTONE, 2);

        adornedBricks(ModBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.DUSTS_REDSTONE);
        fence(ModBlocks.REDSTONE_ADORNED_BRICK_FENCE.item().get(), ModBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.REDSTONE_ADORNED_BRICK_FENCE_GATE.item().get(), ModBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Coal Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_COAL_BLOCK.item().get(), Blocks.COAL_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_COAL_BLOCK.item().get(), Blocks.COAL_BLOCK);
        fence(ModBlocks.POLISHED_COAL_FENCE.item().get(), ModBlocks.POLISHED_COAL_BLOCK.item().get(), Items.COAL, 6);
        fenceGate(ModBlocks.POLISHED_COAL_FENCE_GATE.item().get(), ModBlocks.POLISHED_COAL_BLOCK.item().get(), Items.COAL, 2);

        adornedBricks(ModBlocks.COAL_ADORNED_BRICKS.item().get(), ItemTags.COALS);
        fence(ModBlocks.COAL_ADORNED_BRICK_FENCE.item().get(), ModBlocks.COAL_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.COAL_ADORNED_BRICK_FENCE_GATE.item().get(), ModBlocks.COAL_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Amethyst Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Blocks.AMETHYST_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Blocks.AMETHYST_BLOCK);
        fence(ModBlocks.POLISHED_AMETHYST_FENCE.item().get(), ModBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Tags.Items.GEMS_AMETHYST, 6);
        fenceGate(ModBlocks.POLISHED_AMETHYST_FENCE_GATE.item().get(), ModBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Tags.Items.GEMS_AMETHYST, 2);

        adornedBricks(ModBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_AMETHYST);
        fence(ModBlocks.AMETHYST_ADORNED_BRICK_FENCE.item().get(), ModBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.AMETHYST_ADORNED_BRICK_FENCE_GATE.item().get(), ModBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Glowstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GLOWSTONE.item().get(), Blocks.GLOWSTONE);
        fence(ModBlocks.GLOWSTONE_TILE_FENCE.item().get(), ModBlocks.GLOWSTONE_TILES.item().get(), Tags.Items.DUSTS_GLOWSTONE, 6);
        fenceGate(ModBlocks.GLOWSTONE_TILE_FENCE_GATE.item().get(), ModBlocks.GLOWSTONE_TILES.item().get(), Tags.Items.DUSTS_GLOWSTONE, 2);

        //Bone Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BONE_BRICKS.item().get(), Items.BONE);
        fence(ModBlocks.BONE_FENCE.item().get(), ModBlocks.BONE_BRICKS.item().get(), Items.BONE, 6);
        fenceGate(ModBlocks.BONE_FENCE_GATE.item().get(), ModBlocks.BONE_BRICKS.item().get(), Items.BONE, 2);
        shapeless(RecipeCategory.MISC, Items.BONE, 4)
                .requires(Ingredient.of(ModBlocks.BONE_BRICKS.item().get(), ModBlocks.BONE_MOSAIC.item().get()))
                .group("bone_bricks")
                .unlockedBy(getHasName(Items.BONE), this.has(Items.BONE))
                .save(outputIfRegistered(ModBlocks.BONE_BRICKS.item().get()));

        //Ice and Snow Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_PACKED_ICE.item().get(), Blocks.PACKED_ICE);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_BLUE_ICE.item().get(), Blocks.BLUE_ICE);
        twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW.item().get(), Blocks.SNOW_BLOCK);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_PACKED_SNOW.item().get(), ModBlocks.PACKED_SNOW.item().get());

        //Ore Smelting
        List<ItemLike> coalOres = List.of(ModBlocks.TUFF_COAL_ORE.item().get(), ModBlocks.GRANITE_COAL_ORE.item().get(), ModBlocks.DIORITE_COAL_ORE.item().get(),
                ModBlocks.ANDESITE_COAL_ORE.item().get(), ModBlocks.DRIPSTONE_COAL_ORE.item().get(), ModBlocks.CALCITE_COAL_ORE.item().get(),
                ModBlocks.BASALT_COAL_ORE.item().get(), ModRUBlocks.CHALK_COAL_ORE.item().get(), ModRUBlocks.ARGILLITE_COAL_ORE.item().get());
        oreSmelting(coalOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COAL, 0.1F, 200, "coal_ores_smelting");
        oreBlasting(coalOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COAL, 0.1F, 100, "coal_ores_blasting");
        List<ItemLike> ironOres = List.of(ModBlocks.TUFF_IRON_ORE.item().get(), ModBlocks.GRANITE_IRON_ORE.item().get(), ModBlocks.DIORITE_IRON_ORE.item().get(),
                ModBlocks.ANDESITE_IRON_ORE.item().get(), ModBlocks.DRIPSTONE_IRON_ORE.item().get(), ModBlocks.CALCITE_IRON_ORE.item().get(),
                ModBlocks.BASALT_IRON_ORE.item().get(), ModRUBlocks.CHALK_IRON_ORE.item().get(), ModRUBlocks.ARGILLITE_IRON_ORE.item().get());
        oreSmelting(ironOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.7F, 200, "iron_ores_smelting");
        oreBlasting(ironOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.7F, 100, "iron_ores_blasting");
        List<ItemLike> copperOres = List.of(ModBlocks.TUFF_COPPER_ORE.item().get(), ModBlocks.GRANITE_COPPER_ORE.item().get(), ModBlocks.DIORITE_COPPER_ORE.item().get(),
                ModBlocks.ANDESITE_COPPER_ORE.item().get(), ModBlocks.DRIPSTONE_COPPER_ORE.item().get(), ModBlocks.CALCITE_COPPER_ORE.item().get(),
                ModBlocks.BASALT_COPPER_ORE.item().get(), ModRUBlocks.CHALK_COPPER_ORE.item().get(), ModRUBlocks.ARGILLITE_COPPER_ORE.item().get());
        oreSmelting(copperOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.7F, 200, "copper_ores_smelting");
        oreBlasting(copperOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.7F, 100, "copper_ores_blasting");
        List<ItemLike> goldOres = List.of(ModBlocks.TUFF_GOLD_ORE.item().get(), ModBlocks.GRANITE_GOLD_ORE.item().get(), ModBlocks.DIORITE_GOLD_ORE.item().get(),
                ModBlocks.ANDESITE_GOLD_ORE.item().get(), ModBlocks.DRIPSTONE_GOLD_ORE.item().get(), ModBlocks.CALCITE_GOLD_ORE.item().get(),
                ModBlocks.BASALT_GOLD_ORE.item().get(), ModRUBlocks.CHALK_GOLD_ORE.item().get(), ModRUBlocks.ARGILLITE_GOLD_ORE.item().get());
        oreSmelting(goldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 1F, 200, "gold_ores_smelting");
        oreBlasting(goldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 1F, 100, "gold_ores_blasting");
        List<ItemLike> redstoneOres = List.of(ModBlocks.TUFF_REDSTONE_ORE.item().get(), ModBlocks.GRANITE_REDSTONE_ORE.item().get(), ModBlocks.DIORITE_REDSTONE_ORE.item().get(),
                ModBlocks.ANDESITE_REDSTONE_ORE.item().get(), ModBlocks.DRIPSTONE_REDSTONE_ORE.item().get(), ModBlocks.CALCITE_REDSTONE_ORE.item().get(),
                ModBlocks.BASALT_REDSTONE_ORE.item().get(), ModRUBlocks.CHALK_REDSTONE_ORE.item().get(), ModRUBlocks.ARGILLITE_REDSTONE_ORE.item().get());
        oreSmelting(redstoneOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.7F, 200, "redstone_ores_smelting");
        oreBlasting(redstoneOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.7F, 100, "redstone_ores_blasting");
        List<ItemLike> emeraldOres = List.of(ModBlocks.TUFF_EMERALD_ORE.item().get(), ModBlocks.GRANITE_EMERALD_ORE.item().get(), ModBlocks.DIORITE_EMERALD_ORE.item().get(),
                ModBlocks.ANDESITE_EMERALD_ORE.item().get(), ModBlocks.DRIPSTONE_EMERALD_ORE.item().get(), ModBlocks.CALCITE_EMERALD_ORE.item().get(),
                ModBlocks.BASALT_EMERALD_ORE.item().get(), ModRUBlocks.CHALK_EMERALD_ORE.item().get(), ModRUBlocks.ARGILLITE_EMERALD_ORE.item().get());
        oreSmelting(emeraldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 1F, 200, "emerald_ores_smelting");
        oreBlasting(emeraldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 1F, 100, "emerald_ores_blasting");
        List<ItemLike> lapisOres = List.of(ModBlocks.TUFF_LAPIS_ORE.item().get(), ModBlocks.GRANITE_LAPIS_ORE.item().get(), ModBlocks.DIORITE_LAPIS_ORE.item().get(),
                ModBlocks.ANDESITE_LAPIS_ORE.item().get(), ModBlocks.DRIPSTONE_LAPIS_ORE.item().get(), ModBlocks.CALCITE_LAPIS_ORE.item().get(),
                ModBlocks.BASALT_LAPIS_ORE.item().get(), ModRUBlocks.CHALK_LAPIS_ORE.item().get(), ModRUBlocks.ARGILLITE_LAPIS_ORE.item().get());
        oreSmelting(lapisOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0F, 200, "lapis_ores_smelting");
        oreBlasting(lapisOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0F, 100, "lapis_ores_blasting");
        List<ItemLike> diamondOres = List.of(ModBlocks.TUFF_DIAMOND_ORE.item().get(), ModBlocks.GRANITE_DIAMOND_ORE.item().get(), ModBlocks.DIORITE_DIAMOND_ORE.item().get(),
                ModBlocks.ANDESITE_DIAMOND_ORE.item().get(), ModBlocks.DRIPSTONE_DIAMOND_ORE.item().get(), ModBlocks.CALCITE_DIAMOND_ORE.item().get(),
                ModBlocks.BASALT_DIAMOND_ORE.item().get(), ModRUBlocks.CHALK_DIAMOND_ORE.item().get(), ModRUBlocks.ARGILLITE_DIAMOND_ORE.item().get());
        oreSmelting(diamondOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 1F, 200, "diamond_ores_smelting");
        oreBlasting(diamondOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 1F, 100, "diamond_ores_blasting");
        List<ItemLike> malachiteOres = List.of(ModBlocks.MALACHITE_ORE.item().get(), ModBlocks.DEEPSLATE_MALACHITE_ORE.item().get(),
                ModBlocks.TUFF_MALACHITE_ORE.item().get(), ModBlocks.GRANITE_MALACHITE_ORE.item().get(), ModBlocks.DIORITE_MALACHITE_ORE.item().get(),
                ModBlocks.ANDESITE_MALACHITE_ORE.item().get(), ModBlocks.DRIPSTONE_MALACHITE_ORE.item().get(), ModBlocks.CALCITE_MALACHITE_ORE.item().get(),
                ModBlocks.BASALT_MALACHITE_ORE.item().get(), ModRUBlocks.CHALK_MALACHITE_ORE.item().get(), ModRUBlocks.ARGILLITE_MALACHITE_ORE.item().get());
        oreSmelting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(), 0.1F, 200, "malachite_ores_smelting");
        oreBlasting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(), 0.1F, 100, "malachite_ores_blasting");

        //Malachite Set
        oreSmelting(List.of(ModItems.MALACHITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_NUGGET,
                0.2F, 100, "malachite");
        oreBlasting(List.of(ModItems.MALACHITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_NUGGET,
                0.2F, 50, "malachite");

        oneToOneConversionRecipe(Items.GREEN_DYE, ModItems.MALACHITE.get(), "malachite");

        fence(ModBlocks.MALACHITE_FENCE.item().get(), ModBlocks.MALACHITE_BLOCK.item().get(), ModItemTags.C_MALACHITE, 6);
        fenceGate(ModBlocks.MALACHITE_FENCE_GATE.item().get(), ModBlocks.MALACHITE_BLOCK.item().get(), ModItemTags.C_MALACHITE, 2);

        adornedBricks(ModBlocks.MALACHITE_ADORNED_BRICKS.item().get(), ModItemTags.C_MALACHITE);
        fence(ModBlocks.MALACHITE_ADORNED_BRICK_FENCE.item().get(), ModBlocks.MALACHITE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBlocks.MALACHITE_ADORNED_BRICK_FENCE_GATE.item().get(), ModBlocks.MALACHITE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Wool Stairs & Slabs

        coloredWool(ModBlocks.WHITE_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.WHITE_DYE);
        coloredWool(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.LIGHT_GRAY_DYE);
        coloredWool(ModBlocks.GRAY_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.GRAY_DYE);
        coloredWool(ModBlocks.BLACK_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.BLACK_DYE);
        coloredWool(ModBlocks.BROWN_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.BROWN_DYE);
        coloredWool(ModBlocks.RED_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.RED_DYE);
        coloredWool(ModBlocks.ORANGE_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.ORANGE_DYE);
        coloredWool(ModBlocks.YELLOW_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.YELLOW_DYE);
        coloredWool(ModBlocks.LIME_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.LIME_DYE);
        coloredWool(ModBlocks.GREEN_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.GREEN_DYE);
        coloredWool(ModBlocks.CYAN_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.CYAN_DYE);
        coloredWool(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.LIGHT_BLUE_DYE);
        coloredWool(ModBlocks.BLUE_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.BLUE_DYE);
        coloredWool(ModBlocks.PURPLE_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.PURPLE_DYE);
        coloredWool(ModBlocks.MAGENTA_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.MAGENTA_DYE);
        coloredWool(ModBlocks.PINK_WOOL_STAIRS.item().get(), ModItemTags.WOOL_STAIRS, Items.PINK_DYE);

        coloredWool(ModBlocks.WHITE_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.WHITE_DYE);
        coloredWool(ModBlocks.LIGHT_GRAY_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.LIGHT_GRAY_DYE);
        coloredWool(ModBlocks.GRAY_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.GRAY_DYE);
        coloredWool(ModBlocks.BLACK_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.BLACK_DYE);
        coloredWool(ModBlocks.BROWN_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.BROWN_DYE);
        coloredWool(ModBlocks.RED_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.RED_DYE);
        coloredWool(ModBlocks.ORANGE_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.ORANGE_DYE);
        coloredWool(ModBlocks.YELLOW_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.YELLOW_DYE);
        coloredWool(ModBlocks.LIME_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.LIME_DYE);
        coloredWool(ModBlocks.GREEN_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.GREEN_DYE);
        coloredWool(ModBlocks.CYAN_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.CYAN_DYE);
        coloredWool(ModBlocks.LIGHT_BLUE_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.LIGHT_BLUE_DYE);
        coloredWool(ModBlocks.BLUE_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.BLUE_DYE);
        coloredWool(ModBlocks.PURPLE_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.PURPLE_DYE);
        coloredWool(ModBlocks.MAGENTA_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.MAGENTA_DYE);
        coloredWool(ModBlocks.PINK_WOOL_SLAB.item().get(), ModItemTags.WOOL_SLABS, Items.PINK_DYE);

        //Horizontal Panes

        horizontalPane(ModBlocks.HORIZONTAL_GLASS_PANE.item().get(), Blocks.GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.WHITE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.WHITE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIGHT_GRAY_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.GRAY_HORIZONTAL_GLASS_PANE.item().get(), Blocks.GRAY_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.BLACK_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BLACK_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.BROWN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BROWN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.RED_HORIZONTAL_GLASS_PANE.item().get(), Blocks.RED_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.ORANGE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.ORANGE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.YELLOW_HORIZONTAL_GLASS_PANE.item().get(), Blocks.YELLOW_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.LIME_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIME_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.GREEN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.GREEN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.CYAN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.CYAN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIGHT_BLUE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.BLUE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BLUE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.PURPLE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.PURPLE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.item().get(), Blocks.MAGENTA_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(ModBlocks.PINK_HORIZONTAL_GLASS_PANE.item().get(), Blocks.PINK_STAINED_GLASS_PANE, Blocks.GLASS);

        //Colored Lamps

        coloredLamps(ModBlocks.WHITE_LAMP.item().get(), ModItemTags.LAMPS, Items.WHITE_DYE);
        coloredLamps(ModBlocks.LIGHT_GRAY_LAMP.item().get(), ModItemTags.LAMPS, Items.LIGHT_GRAY_DYE);
        coloredLamps(ModBlocks.GRAY_LAMP.item().get(), ModItemTags.LAMPS, Items.GRAY_DYE);
        coloredLamps(ModBlocks.BLACK_LAMP.item().get(), ModItemTags.LAMPS, Items.BLACK_DYE);
        coloredLamps(ModBlocks.BROWN_LAMP.item().get(), ModItemTags.LAMPS, Items.BROWN_DYE);
        coloredLamps(ModBlocks.RED_LAMP.item().get(), ModItemTags.LAMPS, Items.RED_DYE);
        coloredLamps(ModBlocks.ORANGE_LAMP.item().get(), ModItemTags.LAMPS, Items.ORANGE_DYE);
        coloredLamps(ModBlocks.YELLOW_LAMP.item().get(), ModItemTags.LAMPS, Items.YELLOW_DYE);
        coloredLamps(ModBlocks.LIME_LAMP.item().get(), ModItemTags.LAMPS, Items.LIME_DYE);
        coloredLamps(ModBlocks.GREEN_LAMP.item().get(), ModItemTags.LAMPS, Items.GREEN_DYE);
        coloredLamps(ModBlocks.CYAN_LAMP.item().get(), ModItemTags.LAMPS, Items.CYAN_DYE);
        coloredLamps(ModBlocks.LIGHT_BLUE_LAMP.item().get(), ModItemTags.LAMPS, Items.LIGHT_BLUE_DYE);
        coloredLamps(ModBlocks.BLUE_LAMP.item().get(), ModItemTags.LAMPS, Items.BLUE_DYE);
        coloredLamps(ModBlocks.PURPLE_LAMP.item().get(), ModItemTags.LAMPS, Items.PURPLE_DYE);
        coloredLamps(ModBlocks.MAGENTA_LAMP.item().get(), ModItemTags.LAMPS, Items.MAGENTA_DYE);
        coloredLamps(ModBlocks.PINK_LAMP.item().get(), ModItemTags.LAMPS, Items.PINK_DYE);

        coloredLamps(ModBlocks.WHITE_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.WHITE_DYE);
        coloredLamps(ModBlocks.LIGHT_GRAY_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.LIGHT_GRAY_DYE);
        coloredLamps(ModBlocks.GRAY_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.GRAY_DYE);
        coloredLamps(ModBlocks.BLACK_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.BLACK_DYE);
        coloredLamps(ModBlocks.BROWN_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.BROWN_DYE);
        coloredLamps(ModBlocks.RED_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.RED_DYE);
        coloredLamps(ModBlocks.ORANGE_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.ORANGE_DYE);
        coloredLamps(ModBlocks.YELLOW_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.YELLOW_DYE);
        coloredLamps(ModBlocks.LIME_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.LIME_DYE);
        coloredLamps(ModBlocks.GREEN_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.GREEN_DYE);
        coloredLamps(ModBlocks.CYAN_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.CYAN_DYE);
        coloredLamps(ModBlocks.LIGHT_BLUE_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.LIGHT_BLUE_DYE);
        coloredLamps(ModBlocks.BLUE_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.BLUE_DYE);
        coloredLamps(ModBlocks.PURPLE_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.PURPLE_DYE);
        coloredLamps(ModBlocks.MAGENTA_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.MAGENTA_DYE);
        coloredLamps(ModBlocks.PINK_LAMP_STAIRS.item().get(), ModItemTags.LAMP_STAIRS, Items.PINK_DYE);

        coloredLamps(ModBlocks.WHITE_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.WHITE_DYE);
        coloredLamps(ModBlocks.LIGHT_GRAY_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.LIGHT_GRAY_DYE);
        coloredLamps(ModBlocks.GRAY_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.GRAY_DYE);
        coloredLamps(ModBlocks.BLACK_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.BLACK_DYE);
        coloredLamps(ModBlocks.BROWN_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.BROWN_DYE);
        coloredLamps(ModBlocks.RED_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.RED_DYE);
        coloredLamps(ModBlocks.ORANGE_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.ORANGE_DYE);
        coloredLamps(ModBlocks.YELLOW_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.YELLOW_DYE);
        coloredLamps(ModBlocks.LIME_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.LIME_DYE);
        coloredLamps(ModBlocks.GREEN_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.GREEN_DYE);
        coloredLamps(ModBlocks.CYAN_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.CYAN_DYE);
        coloredLamps(ModBlocks.LIGHT_BLUE_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.LIGHT_BLUE_DYE);
        coloredLamps(ModBlocks.BLUE_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.BLUE_DYE);
        coloredLamps(ModBlocks.PURPLE_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.PURPLE_DYE);
        coloredLamps(ModBlocks.MAGENTA_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.MAGENTA_DYE);
        coloredLamps(ModBlocks.PINK_LAMP_SLAB.item().get(), ModItemTags.LAMP_SLABS, Items.PINK_DYE);

        //Biome Staff
        shaped(RecipeCategory.TOOLS, ModItems.BIOME_CRYSTAL.get())
                .define('e', Items.ENDER_PEARL).define('o', Tags.Items.OBSIDIANS_NORMAL).define('l', ItemTags.LEAVES)
                .pattern("lol")
                .pattern("oeo")
                .pattern("lol")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(ModItems.BIOME_CRYSTAL.get()));
        shaped(RecipeCategory.TOOLS, ModItems.BASIC_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_IRON).define('a', Tags.Items.GEMS_LAPIS)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(ModItems.BASIC_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, ModItems.BASIC_BIOME_STAFF.get())
                .define('b', ModItems.BASIC_BIOME_STAFF_BASE.get()).define('c', ModItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(ModItems.ADVANCED_BIOME_STAFF.get()));
        shaped(RecipeCategory.TOOLS, ModItems.ADVANCED_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_GOLD).define('a', Tags.Items.GEMS_EMERALD)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(ModItems.ADVANCED_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, ModItems.ADVANCED_BIOME_STAFF.get())
                .define('b', ModItems.ADVANCED_BIOME_STAFF_BASE.get()).define('c', ModItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(ModItems.ADVANCED_BIOME_STAFF.get()));
        shaped(RecipeCategory.TOOLS, ModItems.GREATER_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_NETHERITE).define('a', Tags.Items.GEMS_AMETHYST)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(ModItems.GREATER_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, ModItems.GREATER_BIOME_STAFF.get())
                .define('b', ModItems.GREATER_BIOME_STAFF_BASE.get()).define('c', ModItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), this.has(Tags.Items.INGOTS_NETHERITE))
                .save(outputIfRegistered(ModItems.GREATER_BIOME_STAFF.get()));
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(Blocks.CRYING_OBSIDIAN.asItem()),
                Ingredient.of(ModItems.GREATER_BIOME_STAFF.get()),
                Ingredient.of(Items.AMETHYST_SHARD),
                RecipeCategory.TOOLS,
                ModItems.LEGENDARY_BIOME_STAFF.get())
                .unlocks(getHasName(ModItems.GREATER_BIOME_STAFF.get()), this.has(ModItems.GREATER_BIOME_STAFF.get()))
                .save(outputIfRegistered(ModItems.LEGENDARY_BIOME_STAFF.get()), ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(
                        Constants.MOD_ID, ModItems.GREATER_BIOME_STAFF.get().getDescriptionId() + "_from_smithing")));
        shapeless(RecipeCategory.MISC, ModItems.POWDERED_BIOME_CATALYST.get())
                .requires(Items.CLAY_BALL)
                .requires(ModItems.MALACHITE.get(), 4)
                .requires(Items.CHORUS_FRUIT, 4)
                .unlockedBy(getHasName(Items.CHORUS_FRUIT), this.has(Items.CHORUS_FRUIT))
                .save(outputIfRegistered(ModItems.POWDERED_BIOME_CATALYST.get()));
        smelting(ModItems.BIOME_CATALYST.get(), ModItems.POWDERED_BIOME_CATALYST.get(), RecipeCategory.MISC, CookingBookCategory.MISC, 1.0F, 200, Items.NETHERITE_INGOT);

        //BOPCompat

        //White Sandstone Set
        fence(ModBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.item().get(), ModBOPBlocks.WHITE_SANDSTONE_TILES.item().get(), BOPBlocks.WHITE_SANDSTONE, 6);
        fenceGate(ModBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.item().get(), ModBOPBlocks.WHITE_SANDSTONE_TILES.item().get(), BOPBlocks.WHITE_SANDSTONE, 2);

        //Orange Sandstone Set
        fence(ModBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.item().get(), ModBOPBlocks.ORANGE_SANDSTONE_TILES.item().get(), BOPBlocks.ORANGE_SANDSTONE, 6);
        fenceGate(ModBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.item().get(), ModBOPBlocks.ORANGE_SANDSTONE_TILES.item().get(), BOPBlocks.ORANGE_SANDSTONE, 2);

        //Black Sandstone Set
        fence(ModBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.item().get(), ModBOPBlocks.BLACK_SANDSTONE_TILES.item().get(), BOPBlocks.BLACK_SANDSTONE, 6);
        fenceGate(ModBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.item().get(), ModBOPBlocks.BLACK_SANDSTONE_TILES.item().get(), BOPBlocks.BLACK_SANDSTONE, 2);

        //Brimstone Set
        smelting(ModBOPBlocks.SMOOTH_BRIMSTONE.item().get(), BOPBlocks.BRIMSTONE, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200, BOPBlocks.BRIMSTONE);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE_BRICKS);
        fence(ModBOPBlocks.BRIMSTONE_TILE_FENCE.item().get(), ModBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE, 6);
        fenceGate(ModBOPBlocks.BRIMSTONE_TILE_FENCE_GATE.item().get(), ModBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE, 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICKS, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICK_STAIRS, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICK_SLAB, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.CHISELED_BRIMSTONE_BRICKS, ModBOPBlocks.SMOOTH_BRIMSTONE.item().get());

        //Rose Quartz Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPBlocks.ROSE_QUARTZ_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPBlocks.ROSE_QUARTZ_BLOCK);
        fence(ModBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.item().get(), ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPItems.ROSE_QUARTZ_CHUNK, 6);
        fenceGate(ModBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.item().get(), ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPItems.ROSE_QUARTZ_CHUNK, 2);

        adornedBricks(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), BOPItems.ROSE_QUARTZ_CHUNK);
        fence(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.item().get(), ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.item().get(), ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //RU Compat

        //Chalk Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.POLISHED_CHALK.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_CHALK.item().get(), ModRUBlocks.CHALK_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK_PILLAR.get());
        smelting(RUBlocks.CHALK.get(), ModRUBlocks.COBBLED_CHALK.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModRUBlocks.CHALK_TILE_FENCE.item().get(), ModRUBlocks.CHALK_TILES.item().get(), RUBlocks.CHALK.get(), 6);
        fenceGate(ModRUBlocks.CHALK_TILE_FENCE_GATE.item().get(), ModRUBlocks.CHALK_TILES.item().get(), RUBlocks.CHALK.get(), 2);

        //Mossy Chalk Set

        mossy(ModRUBlocks.MOSSY_CHALK.item().get(), RUBlocks.CHALK.get());
        mossy(ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), ModRUBlocks.COBBLED_CHALK.item().get());
        mossy(ModRUBlocks.MOSSY_POLISHED_CHALK.item().get(), RUBlocks.POLISHED_CHALK.get());
        mossy(ModRUBlocks.MOSSY_CHALK_BRICKS.item().get(), RUBlocks.CHALK_BRICKS.get());
        mossy(ModRUBlocks.MOSSY_CHALK_TILES.item().get(), ModRUBlocks.CHALK_TILES.item().get());
        pillar(ModRUBlocks.MOSSY_CHALK_PILLAR.item().get(), ModRUBlocks.MOSSY_CHALK.item().get());
        mossy(ModRUBlocks.MOSSY_CHALK_PILLAR.item().get(), RUBlocks.CHALK_PILLAR.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), ModRUBlocks.MOSSY_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), ModRUBlocks.MOSSY_POLISHED_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), ModRUBlocks.MOSSY_CHALK_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), ModRUBlocks.MOSSY_CHALK_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), ModRUBlocks.MOSSY_CHALK_PILLAR.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_CHALK_PILLAR.item().get(), ModRUBlocks.MOSSY_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_CHALK_PILLAR.item().get(), ModRUBlocks.MOSSY_POLISHED_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_CHALK_PILLAR.item().get(), ModRUBlocks.MOSSY_CHALK_BRICKS.item().get());
        smelting(ModRUBlocks.MOSSY_CHALK.item().get(), ModRUBlocks.MOSSY_COBBLED_CHALK.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModRUBlocks.MOSSY_CHALK_TILE_FENCE.item().get(), ModRUBlocks.MOSSY_CHALK_TILES.item().get(), ModRUBlocks.MOSSY_CHALK.item().get(), 6);
        fence(ModRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.item().get(), ModRUBlocks.MOSSY_CHALK_TILES.item().get(), ModRUBlocks.MOSSY_CHALK.item().get(), 2);

        //Argillite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_ARGILLITE.item().get(), RUBlocks.ARGILLITE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_ARGILLITE.item().get(), ModRUBlocks.POLISHED_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_ARGILLITE.item().get(), ModRUBlocks.ARGILLITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.COBBLED_ARGILLITE.item().get(), ModRUBlocks.ARGILLITE_TILES.item().get());
        smelting(RUBlocks.ARGILLITE.get(), ModRUBlocks.COBBLED_ARGILLITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModRUBlocks.ARGILLITE_TILE_FENCE.item().get(), ModRUBlocks.ARGILLITE_TILES.item().get(), RUBlocks.ARGILLITE.get(), 6);
        fenceGate(ModRUBlocks.ARGILLITE_TILE_FENCE_GATE.item().get(), ModRUBlocks.ARGILLITE_TILES.item().get(), RUBlocks.ARGILLITE.get(), 2);

        //Mossy Argillite Set

        mossy(ModRUBlocks.MOSSY_ARGILLITE.item().get(), RUBlocks.ARGILLITE.get());
        mossy(ModRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), ModRUBlocks.COBBLED_ARGILLITE.item().get());
        mossy(ModRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), ModRUBlocks.POLISHED_ARGILLITE.item().get());
        mossy(ModRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), ModRUBlocks.ARGILLITE_BRICKS.item().get());
        mossy(ModRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), ModRUBlocks.ARGILLITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), ModRUBlocks.MOSSY_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), ModRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), ModRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), ModRUBlocks.MOSSY_ARGILLITE_TILES.item().get());
        smelting(ModRUBlocks.MOSSY_ARGILLITE.item().get(), ModRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(ModRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.item().get(), ModRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), ModRUBlocks.MOSSY_ARGILLITE.item().get(), 6);
        fence(ModRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.item().get(), ModRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), ModRUBlocks.MOSSY_ARGILLITE.item().get(), 2);

        //Cobalt Obsidian Set
        fence(ModRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.item().get(), ModRUBlocks.COBALT_OBSIDIAN_TILES.item().get(), RUBlocks.COBALT_OBSIDIAN.get(), 6);
        fenceGate(ModRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.item().get(), ModRUBlocks.COBALT_OBSIDIAN_TILES.item().get(), RUBlocks.COBALT_OBSIDIAN.get(), 2);

        //Drops Backport Compat

        //Sulfur Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR_BRICKS.getBase().asItem());
        fence(ModDBBlocks.SULFUR_TILE_FENCE.item().get(), ModDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR.getBase().asItem(), 6);
        fenceGate(ModDBBlocks.SULFUR_TILE_FENCE_GATE.item().get(), ModDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR.getBase().asItem(), 2);

        //Cinnabar Set
        polished(RecipeCategory.BUILDING_BLOCKS, ModDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR_BRICKS.getBase().asItem());
        fence(ModDBBlocks.CINNABAR_TILE_FENCE.item().get(), ModDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR.getBase().asItem(), 6);
        fenceGate(ModDBBlocks.CINNABAR_TILE_FENCE_GATE.item().get(), ModDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR.getBase().asItem(), 2);
    }

    @Override
    protected void generateForEnabledBlockFamilies(FeatureFlagSet enabledFeatures) {
        winterstern.stonewall.init.ModBlockFamilies.getAllFamilies()
                .filter(
                        BlockFamily::shouldGenerateCraftingRecipe
                ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        ModBOPBlockFamilies.getAllFamilies()
                .filter(
                        BlockFamily::shouldGenerateCraftingRecipe
                ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        ModRUBlockFamilies.getAllFamilies()
                .filter(
                        BlockFamily::shouldGenerateCraftingRecipe
                ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        ModDBBlockFamilies.getAllFamilies()
                .filter(
                        BlockFamily::shouldGenerateCraftingRecipe
                ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider provider, @NonNull RecipeOutput recipeOutput) {
            return new StonewallRecipeProvider(provider, recipeOutput);
        }

        @Override
        public @NonNull String getName() {
            return Constants.MOD_ID + " Recipes";
        }
    }
}
