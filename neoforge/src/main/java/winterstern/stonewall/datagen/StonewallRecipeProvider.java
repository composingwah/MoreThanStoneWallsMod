package winterstern.stonewall.datagen;

import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.item.BOPItems;
import com.google.common.collect.ImmutableMap;
import net.hibiscus.naturespirit.registration.NSBlocks;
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
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.SWBlockFamilies;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.SWItemTags;
import winterstern.stonewall.init.registry.SWItems;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlockFamilies;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBBlockFamilies;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWReplacedBlockFamilies;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWReplacedBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlockFamilies;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlockFamilies;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;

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
                                // Generates stonecutter recipes also from other, less processed materials
                                if (family == SWBlockFamilies.STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.STONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COBBLESTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.STONE_BRICKS, count);
                                } else if (family == SWBlockFamilies.MOSSY_STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_STONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MOSSY_COBBLESTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MOSSY_STONE_BRICKS, count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_DEEPSLATE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_DEEPSLATE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_DEEPSLATE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_DEEPSLATE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DEEPSLATE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.BLACKSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BLACKSTONE_BRICKS, count);
                                } else if (family == SWBlockFamilies.POLISHED_GILDED_BLACKSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                } else if (family == SWBlockFamilies.GILDED_BLACKSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), count);
                                } else if (family == SWBlockFamilies.GILDED_BLACKSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.GILDED_BLACKSTONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.TUFF_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF_BRICKS, count);
                                } else if (family == SWBlockFamilies.COBBLED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF_BRICKS, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.TUFF_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_TUFF_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_TUFF_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_TUFF_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.GRANITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                } else if (family == SWBlockFamilies.GRANITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.GRANITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.COBBLED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.GRANITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.GRANITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_GRANITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_GRANITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_GRANITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.DIORITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                } else if (family == SWBlockFamilies.DIORITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.DIORITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.COBBLED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.DIORITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.DIORITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_DIORITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_DIORITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DIORITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.ANDESITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                } else if (family == SWBlockFamilies.ANDESITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.ANDESITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.COBBLED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.ANDESITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.ANDESITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_ANDESITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_ANDESITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_ANDESITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                } else if (family == SWBlockFamilies.CALCITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_CALCITE.item().get(), count);
                                } else if (family == SWBlockFamilies.CALCITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CALCITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.COBBLED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CALCITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CALCITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_CALCITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_CALCITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_CALCITE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                } else if (family == SWBlockFamilies.DRIPSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                } else if (family == SWBlockFamilies.DRIPSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.DRIPSTONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.COBBLED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.DRIPSTONE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.DRIPSTONE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_POLISHED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_DRIPSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_DRIPSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MOSSY_COBBLED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MOSSY_DRIPSTONE_TILES.item().get(), count);
                                } else if (family == SWBlockFamilies.END_STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.END_STONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.END_STONE_BRICKS, count);
                                } else if (family == SWBlockFamilies.POLISHED_NETHERRACK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                } else if (family == SWBlockFamilies.NETHERRACK_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_NETHERRACK.item().get(), count);
                                } else if (family == SWBlockFamilies.NETHERRACK_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_NETHERRACK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.NETHERRACK_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_MAGMA) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                } else if (family == SWBlockFamilies.MAGMA_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_MAGMA_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.MAGMA_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_MAGMA_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MAGMA_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.MUD_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_MUD, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MUD_BRICKS, count);
                                } else if (family == SWBlockFamilies.BASALT) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                } else if (family == SWBlockFamilies.POLISHED_BASALT) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                } else if (family == SWBlockFamilies.BASALT_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BASALT, count);
                                } else if (family == SWBlockFamilies.BASALT_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.BASALT_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.CUT_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                } else if (family == SWBlockFamilies.SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_SANDSTONE, count);
                                } else if (family == SWBlockFamilies.SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.CUT_RED_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                } else if (family == SWBlockFamilies.RED_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_RED_SANDSTONE, count);
                                } else if (family == SWBlockFamilies.RED_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.RED_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.CUT_SOUL_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SOUL_SANDSTONE.item().get(), count);
                                } else if (family == SWBlockFamilies.SOUL_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CUT_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), count);
                                } else if (family == SWBlockFamilies.SOUL_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CUT_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.SOUL_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_PRISMARINE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PRISMARINE, count);
                                } else if (family == SWBlockFamilies.PRISMARINE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PRISMARINE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_PRISMARINE.block().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                } else if (family == SWBlockFamilies.OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_OBSIDIAN.item().get(), count);
                                } else if (family == SWBlockFamilies.OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_CRYING_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                } else if (family == SWBlockFamilies.CRYING_OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), count);
                                } else if (family == SWBlockFamilies.CRYING_OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CRYING_OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.QUARTZ_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.QUARTZ_BLOCK, count);
                                } else if (family == SWBlockFamilies.LAPIS_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.LAPIS_BLOCK, count);
                                } else if (family == SWBlockFamilies.POLISHED_COAL) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COAL_BLOCK, count);
                                } else if (family == SWBlockFamilies.POLISHED_COAL_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COAL_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_COAL_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_REDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.REDSTONE_BLOCK, count);
                                } else if (family == SWBlockFamilies.POLISHED_REDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.REDSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_REDSTONE_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.MALACHITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.MALACHITE_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_AMETHYST) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.AMETHYST_BLOCK, count);
                                } else if (family == SWBlockFamilies.POLISHED_AMETHYST_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.AMETHYST_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_AMETHYST_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_CITRINE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CITRINE_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_CITRINE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CITRINE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_CITRINE_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_EMERALD) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.RAW_EMERALD.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_EMERALD_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.RAW_EMERALD.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_EMERALD.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_PRISMARINE_CRYSTAL) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.POLISHED_PRISMARINE_CRYSTAL_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.HARDENED_RESIN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.HARDENED_RESIN_BLOCK.item().get(), count);
                                } else if (family == SWBlockFamilies.BONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.BONE_MOSAIC.item().get(), count);
                                } else if (family == SWBlockFamilies.BONE_MOSAIC) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.BONE_BRICKS.item().get(), count);
                                } else if (family == SWBlockFamilies.CUT_PACKED_ICE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_ICE, count);
                                } else if (family == SWBlockFamilies.PACKED_ICE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_ICE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CUT_PACKED_ICE.item().get(), count);
                                } else if (family == SWBlockFamilies.CUT_BLUE_ICE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLUE_ICE, count);
                                } else if (family == SWBlockFamilies.BLUE_ICE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLUE_ICE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CUT_BLUE_ICE.item().get(), count);
                                } else if (family == SWBlockFamilies.CUT_PACKED_SNOW) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.PACKED_SNOW.item().get(), count);
                                } else if (family == SWBlockFamilies.PACKED_SNOW_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.PACKED_SNOW.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWBlocks.CUT_PACKED_SNOW.item().get(), count);
                                }
                                if (SWConfigAccess.bopCompat()) { //BOP Compat
                                    if (family == SWCompatBOPBlockFamilies.CUT_WHITE_SANDSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                    } else if (family == SWCompatBOPBlockFamilies.WHITE_SANDSTONE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_WHITE_SANDSTONE, count);
                                    } else if (family == SWCompatBOPBlockFamilies.WHITE_SANDSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.item().get(), count);
                                    } else if (family == SWCompatBOPBlockFamilies.CUT_ORANGE_SANDSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                    } else if (family == SWCompatBOPBlockFamilies.ORANGE_SANDSTONE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_ORANGE_SANDSTONE, count);
                                    } else if (family == SWCompatBOPBlockFamilies.ORANGE_SANDSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.item().get(), count);
                                    } else if (family == SWCompatBOPBlockFamilies.CUT_BLACK_SANDSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                    } else if (family == SWCompatBOPBlockFamilies.BLACK_SANDSTONE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_BLACK_SANDSTONE, count);
                                    } else if (family == SWCompatBOPBlockFamilies.BLACK_SANDSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.item().get(), count);
                                    } else if (family == SWCompatBOPBlockFamilies.BRIMSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), count);
                                    } else if (family == SWCompatBOPBlockFamilies.BRIMSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BRIMSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BRIMSTONE_BRICKS, count);
                                    } else if (family == SWCompatBOPBlockFamilies.POLISHED_ROSE_QUARTZ) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ROSE_QUARTZ_BLOCK, count);
                                    } else if (family == SWCompatBOPBlockFamilies.POLISHED_ROSE_QUARTZ_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ROSE_QUARTZ_BLOCK, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), count);
                                    }
                                }
                                if (SWConfigAccess.ruCompat()) {
                                    if (family == SWCompatRUBlockFamilies.POLISHED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                    } else if (family == SWCompatRUBlockFamilies.CHALK_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                    } else if (family == SWCompatRUBlockFamilies.CHALK_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK_BRICKS.get());
                                    } else if (family == SWCompatRUBlockFamilies.COBBLED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK_BRICKS.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.CHALK_TILES.item().get());
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_POLISHED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_CHALK_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_CHALK_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_COBBLED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.POLISHED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                    } else if (family == SWCompatRUBlockFamilies.ARGILLITE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.POLISHED_ARGILLITE.item().get());
                                    } else if (family == SWCompatRUBlockFamilies.ARGILLITE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.POLISHED_ARGILLITE.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.ARGILLITE_BRICKS.item().get());
                                    } else if (family == SWCompatRUBlockFamilies.COBBLED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.POLISHED_ARGILLITE.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.ARGILLITE_BRICKS.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.ARGILLITE_TILES.item().get());
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_POLISHED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_ARGILLITE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_ARGILLITE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.MOSSY_COBBLED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.POLISHED_COBALT_OBSIDIAN) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.COBALT_OBSIDIAN_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.item().get(), count);
                                    } else if (family == SWCompatRUBlockFamilies.COBALT_OBSIDIAN_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.item().get(), count);
                                    }
                                }
                                if (SWConfigAccess.dbpCompat()) {
                                    if (family == SWCompatDBBlockFamilies.SULFUR_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.SULFUR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.POLISHED_SULFUR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.SULFUR_BRICKS.getBase().asItem(), count);
                                    } else if (family == SWCompatDBBlockFamilies.CINNABAR_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.CINNABAR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.POLISHED_CINNABAR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.CINNABAR_BRICKS.getBase().asItem(), count);
                                    }
                                }
                                if (SWConfigAccess.naturesSpiritCompat()) {
                                    if (family == SWCompatNSBlockFamilies.MOSSY_POLISHED_TRAVERTINE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), count);
                                    } else if (family == SWCompatNSBlockFamilies.MOSSY_TRAVERTINE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.TRAVERTINE.getMossyBricks().asItem(), count);
                                    } else if (family == SWCompatNSBlockFamilies.COBBLED_CHERT) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getChiseled().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getPolished().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getBricks().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getCrackedBricks().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getTiles().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getCrackedTiles().asItem(), count);
                                    } else if (family == SWCompatNSBlockFamilies.MOSSY_COBBLED_CHERT) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT_TILES.item().get());
                                    } else if (family == SWCompatNSBlockFamilies.MOSSY_POLISHED_CHERT) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT.item().get());
                                    } else if (family == SWCompatNSBlockFamilies.MOSSY_CHERT_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
                                    } else if (family == SWCompatNSBlockFamilies.MOSSY_CHERT_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, SWCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get());
                                    }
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
                .unlockedBy(getHasName(Blocks.REDSTONE_LAMP), this.has(SWItemTags.LAMPS))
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
    
    protected void resourceDecrafting(ItemLike product, TagKey<Item> fullblocks, TagKey<Item> slabs, ItemLike base, int fullCount, int slabCount) {
        this.shapeless(RecipeCategory.MISC, product, fullCount)
                .requires(fullblocks)
                .unlockedBy(getHasName(base), this.has(fullblocks))
                .save(this.outputIfRegistered(product, base), getItemName(product) + "_from_decrafting_blocks");
        this.shapeless(RecipeCategory.MISC, product, slabCount)
                .requires(slabs)
                .unlockedBy(getHasName(base), this.has(slabs))
                .save(this.outputIfRegistered(product, base), getItemName(product) + "_from_decrafting_slabs");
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
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.STONE_TILES.item().get(), Blocks.COBBLESTONE);
        fence(SWBlocks.STONE_TILE_FENCE.item().get(), SWBlocks.STONE_TILES.item().get(), Tags.Items.COBBLESTONES_NORMAL, 6);
        fenceGate(SWBlocks.STONE_TILE_FENCE_GATE.item().get(), SWBlocks.STONE_TILES.item().get(), Tags.Items.COBBLESTONES_NORMAL, 2);

        //Mossy Stone Set
        mossy(SWBlocks.MOSSY_STONE.item().get(), Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE, SWBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_SLAB, SWBlocks.MOSSY_STONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_STAIRS, SWBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_WALL, SWBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICKS, SWBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_SLAB, SWBlocks.MOSSY_STONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_STAIRS, SWBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_WALL, SWBlocks.MOSSY_STONE.item().get());
        mossy(SWBlocks.MOSSY_SMOOTH_STONE.item().get(), Blocks.SMOOTH_STONE);
        mossy(SWBlocks.MOSSY_STONE_TILES.item().get(), SWBlocks.STONE_TILES.item().get());
        fence(SWBlocks.MOSSY_STONE_TILE_FENCE.item().get(), SWBlocks.MOSSY_STONE_TILES.item().get(), Tags.Items.COBBLESTONES_MOSSY, 6);
        fenceGate(SWBlocks.MOSSY_STONE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_STONE_TILES.item().get(), Tags.Items.COBBLESTONES_MOSSY, 2);

        //Deepslate Set
        fence(SWBlocks.DEEPSLATE_TILE_FENCE.item().get(), Blocks.DEEPSLATE_TILES, Tags.Items.COBBLESTONES_DEEPSLATE, 6);
        fenceGate(SWBlocks.DEEPSLATE_TILE_FENCE_GATE.item().get(), Blocks.DEEPSLATE_TILES, Tags.Items.COBBLESTONES_DEEPSLATE, 2);

        //Mossy Deepslate Set

        mossy(SWBlocks.MOSSY_DEEPSLATE.item().get(), Blocks.DEEPSLATE);
        mossy(SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), Blocks.COBBLED_DEEPSLATE);
        mossy(SWBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), Blocks.POLISHED_DEEPSLATE);
        mossy(SWBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), Blocks.DEEPSLATE_BRICKS);
        mossy(SWBlocks.MOSSY_DEEPSLATE_TILES.item().get(), Blocks.DEEPSLATE_TILES);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), SWBlocks.MOSSY_DEEPSLATE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), SWBlocks.MOSSY_POLISHED_DEEPSLATE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), SWBlocks.MOSSY_DEEPSLATE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), SWBlocks.MOSSY_DEEPSLATE_TILES.item().get());
        smelting(SWBlocks.MOSSY_DEEPSLATE.item().get(), SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_DEEPSLATE_TILE_FENCE.item().get(), SWBlocks.MOSSY_DEEPSLATE_TILES.item().get(), SWBlocks.MOSSY_DEEPSLATE.item().get(), 6);
        fence(SWBlocks.MOSSY_DEEPSLATE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_DEEPSLATE_TILES.item().get(), SWBlocks.MOSSY_DEEPSLATE.item().get(), 2);

        //Blackstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.BLACKSTONE_TILES.item().get(), Blocks.POLISHED_BLACKSTONE_BRICKS);
        fence(SWBlocks.BLACKSTONE_TILE_FENCE.item().get(), SWBlocks.BLACKSTONE_TILES.item().get(), Blocks.BLACKSTONE, 6);
        fenceGate(SWBlocks.BLACKSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.BLACKSTONE_TILES.item().get(), Blocks.BLACKSTONE, 2);

        //Gilded Blackstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), Blocks.GILDED_BLACKSTONE);
        fence(SWBlocks.GILDED_BLACKSTONE_TILE_FENCE.item().get(), SWBlocks.GILDED_BLACKSTONE_TILES.item().get(), Blocks.GILDED_BLACKSTONE, 6);
        fenceGate(SWBlocks.GILDED_BLACKSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.GILDED_BLACKSTONE_TILES.item().get(), Blocks.GILDED_BLACKSTONE, 2);

        //Tuff Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_TUFF.item().get(), Blocks.TUFF);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_TUFF.item().get(), Blocks.POLISHED_TUFF);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_TUFF.item().get(), Blocks.TUFF_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_TUFF.item().get(), SWBlocks.TUFF_TILES.item().get());
        smelting(Blocks.TUFF, SWBlocks.COBBLED_TUFF.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.TUFF_TILES.item().get(), Blocks.TUFF_BRICKS);
        fence(SWBlocks.TUFF_TILE_FENCE.item().get(), SWBlocks.TUFF_TILES.item().get(), Blocks.TUFF, 6);
        fenceGate(SWBlocks.TUFF_TILE_FENCE_GATE.item().get(), SWBlocks.TUFF_TILES.item().get(), Blocks.TUFF, 2);

        //Mossy Tuff Set

        mossy(SWBlocks.MOSSY_TUFF.item().get(), Blocks.TUFF);
        mossy(SWBlocks.MOSSY_COBBLED_TUFF.item().get(), SWBlocks.COBBLED_TUFF.item().get());
        mossy(SWBlocks.MOSSY_POLISHED_TUFF.item().get(), Blocks.POLISHED_TUFF);
        mossy(SWBlocks.MOSSY_TUFF_BRICKS.item().get(), Blocks.TUFF_BRICKS);
        mossy(SWBlocks.MOSSY_TUFF_TILES.item().get(), SWBlocks.TUFF_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_TUFF.item().get(), SWBlocks.MOSSY_TUFF.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_TUFF.item().get(), SWBlocks.MOSSY_POLISHED_TUFF.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_TUFF.item().get(), SWBlocks.MOSSY_TUFF_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_TUFF.item().get(), SWBlocks.MOSSY_TUFF_TILES.item().get());
        smelting(SWBlocks.MOSSY_TUFF.item().get(), SWBlocks.MOSSY_COBBLED_TUFF.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_TUFF_TILE_FENCE.item().get(), SWBlocks.MOSSY_TUFF_TILES.item().get(), SWBlocks.MOSSY_TUFF.item().get(), 6);
        fence(SWBlocks.MOSSY_TUFF_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_TUFF_TILES.item().get(), SWBlocks.MOSSY_TUFF.item().get(), 2);

        //Granite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_GRANITE.item().get(), Blocks.GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_GRANITE.item().get(), Blocks.POLISHED_GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_GRANITE.item().get(), SWBlocks.GRANITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_GRANITE.item().get(), SWBlocks.GRANITE_TILES.item().get());
        smelting(Blocks.GRANITE, SWBlocks.COBBLED_GRANITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POlISHED_GRANITE_WALL.item().get(), Blocks.GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.GRANITE_BRICKS.item().get(), Blocks.GRANITE);
        fence(SWBlocks.GRANITE_TILE_FENCE.item().get(), SWBlocks.GRANITE_TILES.item().get(), Blocks.GRANITE, 6);
        fenceGate(SWBlocks.GRANITE_TILE_FENCE_GATE.item().get(), SWBlocks.GRANITE_TILES.item().get(), Blocks.GRANITE, 2);

        //Mossy Granite Set

        mossy(SWBlocks.MOSSY_GRANITE.item().get(), Blocks.GRANITE);
        mossy(SWBlocks.MOSSY_COBBLED_GRANITE.item().get(), SWBlocks.COBBLED_GRANITE.item().get());
        mossy(SWBlocks.MOSSY_POLISHED_GRANITE.item().get(), Blocks.POLISHED_GRANITE);
        mossy(SWBlocks.MOSSY_GRANITE_BRICKS.item().get(), SWBlocks.GRANITE_BRICKS.item().get());
        mossy(SWBlocks.MOSSY_GRANITE_TILES.item().get(), SWBlocks.GRANITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_GRANITE.item().get(), SWBlocks.MOSSY_GRANITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_GRANITE.item().get(), SWBlocks.MOSSY_POLISHED_GRANITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_GRANITE.item().get(), SWBlocks.MOSSY_GRANITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_GRANITE.item().get(), SWBlocks.MOSSY_GRANITE_TILES.item().get());
        smelting(SWBlocks.MOSSY_GRANITE.item().get(), SWBlocks.MOSSY_COBBLED_GRANITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_GRANITE_TILE_FENCE.item().get(), SWBlocks.MOSSY_GRANITE_TILES.item().get(), SWBlocks.MOSSY_GRANITE.item().get(), 6);
        fence(SWBlocks.MOSSY_GRANITE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_GRANITE_TILES.item().get(), SWBlocks.MOSSY_GRANITE.item().get(), 2);

        //Diorite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DIORITE.item().get(), Blocks.DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DIORITE.item().get(), Blocks.POLISHED_DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DIORITE.item().get(), SWBlocks.DIORITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DIORITE.item().get(), SWBlocks.DIORITE_TILES.item().get());
        smelting(Blocks.DIORITE, SWBlocks.COBBLED_DIORITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POlISHED_DIORITE_WALL.item().get(), Blocks.DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.DIORITE_BRICKS.item().get(), Blocks.DIORITE);
        fence(SWBlocks.DIORITE_TILE_FENCE.item().get(), SWBlocks.DIORITE_TILES.item().get(), Blocks.DIORITE, 6);
        fenceGate(SWBlocks.DIORITE_TILE_FENCE_GATE.item().get(), SWBlocks.DIORITE_TILES.item().get(), Blocks.DIORITE, 2);

        //Mossy Diorite Set

        mossy(SWBlocks.MOSSY_DIORITE.item().get(), Blocks.DIORITE);
        mossy(SWBlocks.MOSSY_COBBLED_DIORITE.item().get(), SWBlocks.COBBLED_DIORITE.item().get());
        mossy(SWBlocks.MOSSY_POLISHED_DIORITE.item().get(), Blocks.POLISHED_DIORITE);
        mossy(SWBlocks.MOSSY_DIORITE_BRICKS.item().get(), SWBlocks.DIORITE_BRICKS.item().get());
        mossy(SWBlocks.MOSSY_DIORITE_TILES.item().get(), SWBlocks.DIORITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DIORITE.item().get(), SWBlocks.MOSSY_DIORITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DIORITE.item().get(), SWBlocks.MOSSY_POLISHED_DIORITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DIORITE.item().get(), SWBlocks.MOSSY_DIORITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DIORITE.item().get(), SWBlocks.MOSSY_DIORITE_TILES.item().get());
        smelting(SWBlocks.MOSSY_DIORITE.item().get(), SWBlocks.MOSSY_COBBLED_DIORITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_DIORITE_TILE_FENCE.item().get(), SWBlocks.MOSSY_DIORITE_TILES.item().get(), SWBlocks.MOSSY_DIORITE.item().get(), 6);
        fence(SWBlocks.MOSSY_DIORITE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_DIORITE_TILES.item().get(), SWBlocks.MOSSY_DIORITE.item().get(), 2);

        //Andesite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_ANDESITE.item().get(), Blocks.ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_ANDESITE.item().get(), Blocks.POLISHED_ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_ANDESITE.item().get(), SWBlocks.ANDESITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_ANDESITE.item().get(), SWBlocks.ANDESITE_TILES.item().get());
        smelting(Blocks.ANDESITE, SWBlocks.COBBLED_ANDESITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POlISHED_ANDESITE_WALL.item().get(), Blocks.ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.ANDESITE_BRICKS.item().get(), Blocks.ANDESITE);
        fence(SWBlocks.ANDESITE_TILE_FENCE.item().get(), SWBlocks.ANDESITE_TILES.item().get(), Blocks.ANDESITE, 6);
        fenceGate(SWBlocks.ANDESITE_TILE_FENCE_GATE.item().get(), SWBlocks.ANDESITE_TILES.item().get(), Blocks.ANDESITE, 2);

        //Mossy Andesite Set

        mossy(SWBlocks.MOSSY_ANDESITE.item().get(), Blocks.ANDESITE);
        mossy(SWBlocks.MOSSY_COBBLED_ANDESITE.item().get(), SWBlocks.COBBLED_ANDESITE.item().get());
        mossy(SWBlocks.MOSSY_POLISHED_ANDESITE.item().get(), Blocks.POLISHED_ANDESITE);
        mossy(SWBlocks.MOSSY_ANDESITE_BRICKS.item().get(), SWBlocks.ANDESITE_BRICKS.item().get());
        mossy(SWBlocks.MOSSY_ANDESITE_TILES.item().get(), SWBlocks.ANDESITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_ANDESITE.item().get(), SWBlocks.MOSSY_ANDESITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_ANDESITE.item().get(), SWBlocks.MOSSY_POLISHED_ANDESITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_ANDESITE.item().get(), SWBlocks.MOSSY_ANDESITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_ANDESITE.item().get(), SWBlocks.MOSSY_ANDESITE_TILES.item().get());
        smelting(SWBlocks.MOSSY_ANDESITE.item().get(), SWBlocks.MOSSY_COBBLED_ANDESITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_ANDESITE_TILE_FENCE.item().get(), SWBlocks.MOSSY_ANDESITE_TILES.item().get(), SWBlocks.MOSSY_ANDESITE.item().get(), 6);
        fence(SWBlocks.MOSSY_ANDESITE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_ANDESITE_TILES.item().get(), SWBlocks.MOSSY_ANDESITE.item().get(), 2);

        //Calcite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_CALCITE.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_CALCITE.item().get(), SWBlocks.POLISHED_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_CALCITE.item().get(), SWBlocks.CALCITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_CALCITE.item().get(), SWBlocks.CALCITE_TILES.item().get());
        smelting(Blocks.CALCITE, SWBlocks.COBBLED_CALCITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_CALCITE.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_CALCITE.item().get(), Blocks.CALCITE);
        fence(SWBlocks.CALCITE_TILE_FENCE.item().get(), SWBlocks.CALCITE_TILES.item().get(), Blocks.CALCITE, 6);
        fenceGate(SWBlocks.CALCITE_TILE_FENCE_GATE.item().get(), SWBlocks.CALCITE_TILES.item().get(), Blocks.CALCITE, 2);

        //Mossy Calcite Set

        mossy(SWBlocks.MOSSY_CALCITE.item().get(), Blocks.CALCITE);
        mossy(SWBlocks.MOSSY_COBBLED_CALCITE.item().get(), SWBlocks.COBBLED_CALCITE.item().get());
        mossy(SWBlocks.MOSSY_POLISHED_CALCITE.item().get(), SWBlocks.POLISHED_CALCITE.item().get());
        mossy(SWBlocks.MOSSY_CALCITE_BRICKS.item().get(), SWBlocks.CALCITE_BRICKS.item().get());
        mossy(SWBlocks.MOSSY_CALCITE_TILES.item().get(), SWBlocks.CALCITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_CALCITE.item().get(), SWBlocks.MOSSY_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_CALCITE.item().get(), SWBlocks.MOSSY_POLISHED_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_CALCITE.item().get(), SWBlocks.MOSSY_CALCITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_CALCITE.item().get(), SWBlocks.MOSSY_CALCITE_TILES.item().get());
        smelting(SWBlocks.MOSSY_CALCITE.item().get(), SWBlocks.MOSSY_COBBLED_CALCITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_CALCITE_TILE_FENCE.item().get(), SWBlocks.MOSSY_CALCITE_TILES.item().get(), SWBlocks.MOSSY_CALCITE.item().get(), 6);
        fence(SWBlocks.MOSSY_CALCITE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_CALCITE_TILES.item().get(), SWBlocks.MOSSY_CALCITE.item().get(), 2);

        //Dripstone Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DRIPSTONE.item().get(), SWBlocks.POLISHED_DRIPSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DRIPSTONE.item().get(), SWBlocks.DRIPSTONE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.COBBLED_DRIPSTONE.item().get(), SWBlocks.DRIPSTONE_TILES.item().get());
        smelting(Blocks.DRIPSTONE_BLOCK, SWBlocks.COBBLED_DRIPSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        fence(SWBlocks.DRIPSTONE_TILE_FENCE.item().get(), SWBlocks.DRIPSTONE_TILES.item().get(), Blocks.DRIPSTONE_BLOCK, 6);
        fenceGate(SWBlocks.DRIPSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.DRIPSTONE_TILES.item().get(), Blocks.DRIPSTONE_BLOCK, 2);

        //Mossy Dripstone Set

        mossy(SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), Blocks.DRIPSTONE_BLOCK);
        mossy(SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), SWBlocks.COBBLED_DRIPSTONE.item().get());
        mossy(SWBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), SWBlocks.POLISHED_DRIPSTONE.item().get());
        mossy(SWBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), SWBlocks.DRIPSTONE_BRICKS.item().get());
        mossy(SWBlocks.MOSSY_DRIPSTONE_TILES.item().get(), SWBlocks.DRIPSTONE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), SWBlocks.MOSSY_POLISHED_DRIPSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), SWBlocks.MOSSY_DRIPSTONE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), SWBlocks.MOSSY_DRIPSTONE_TILES.item().get());
        smelting(SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWBlocks.MOSSY_DRIPSTONE_TILE_FENCE.item().get(), SWBlocks.MOSSY_DRIPSTONE_TILES.item().get(), SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), 6);
        fence(SWBlocks.MOSSY_DRIPSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.MOSSY_DRIPSTONE_TILES.item().get(), SWBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), 2);

        //Endstone Set
        smelting(SWBlocks.SMOOTH_END_STONE.item().get(), Blocks.END_STONE, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE_BRICKS);
        fence(SWBlocks.END_STONE_TILE_FENCE.item().get(), SWBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE, 6);
        fenceGate(SWBlocks.END_STONE_TILE_FENCE_GATE.item().get(), SWBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE, 2);

        //Netherrack Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_NETHERRACK.item().get(), Blocks.NETHERRACK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_NETHERRACK.item().get(), Blocks.NETHERRACK);
        fence(SWBlocks.NETHERRACK_TILE_FENCE.item().get(), SWBlocks.NETHERRACK_TILES.item().get(), Blocks.NETHERRACK, 6);
        fenceGate(SWBlocks.NETHERRACK_TILE_FENCE_GATE.item().get(), SWBlocks.NETHERRACK_TILES.item().get(), Blocks.NETHERRACK, 2);

        //Magma Set
        fence(SWBlocks.MAGMA_TILE_FENCE.item().get(), SWBlocks.MAGMA_TILES.item().get(), Blocks.MAGMA_BLOCK, 6);
        fenceGate(SWBlocks.MAGMA_TILE_FENCE_GATE.item().get(), SWBlocks.MAGMA_TILES.item().get(), Blocks.MAGMA_BLOCK, 2);

        //Packed Mud Set
        smelting(SWBlocks.FIRED_MUD_BLOCK.item().get(), Blocks.PACKED_MUD, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MUD_TILES.item().get(), Blocks.MUD_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MUD_TILES.item().get(), Blocks.MUD_BRICKS);
        fence(SWBlocks.MUD_TILE_FENCE.item().get(), SWBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD, 6);
        fenceGate(SWBlocks.MUD_TILE_FENCE_GATE.item().get(), SWBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD, 2);

        //Basalt Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.BASALT, Blocks.SMOOTH_BASALT);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_BASALT, Blocks.SMOOTH_BASALT);
        fence(SWBlocks.BASALT_TILE_FENCE.item().get(), SWBlocks.BASALT_TILES.item().get(), Blocks.BASALT, 4);
        fenceGate(SWBlocks.BASALT_TILE_FENCE_GATE.item().get(), SWBlocks.BASALT_TILES.item().get(), Blocks.BASALT, 2);

        //Sandstone Set
        fence(SWBlocks.SANDSTONE_TILE_FENCE.item().get(), SWBlocks.SANDSTONE_TILES.item().get(), Blocks.SANDSTONE, 6);
        fenceGate(SWBlocks.SANDSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.SANDSTONE_TILES.item().get(), Blocks.SANDSTONE, 2);

        //Red Sandstone Set
        fence(SWBlocks.RED_SANDSTONE_TILE_FENCE.item().get(), SWBlocks.RED_SANDSTONE_TILES.item().get(), Blocks.RED_SANDSTONE, 6);
        fenceGate(SWBlocks.RED_SANDSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.RED_SANDSTONE_TILES.item().get(), Blocks.RED_SANDSTONE, 2);

        //Soul Sandstone Set
        shaped(RecipeCategory.BUILDING_BLOCKS, SWBlocks.SOUL_SANDSTONE.item().get(), 1)
                .define('s', Ingredient.of(Blocks.SOUL_SAND, Blocks.SOUL_SOIL))
                .pattern("ss").pattern("ss")
                .group("soul_sand").unlockedBy(getHasName(Blocks.SOUL_SAND), this.has(Blocks.SOUL_SAND))
                .save(outputIfRegistered(SWBlocks.SOUL_SANDSTONE.item().get()));
        smelting(SWBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), SWBlocks.SOUL_SANDSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS,
                0.5F, 200);
        fence(SWBlocks.SOUL_SANDSTONE_TILE_FENCE.item().get(), SWBlocks.SOUL_SANDSTONE_TILES.item().get(), SWBlocks.SOUL_SANDSTONE.item().get(), 6);
        fenceGate(SWBlocks.SOUL_SANDSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.SOUL_SANDSTONE_TILES.item().get(), SWBlocks.SOUL_SANDSTONE.item().get(), 2);

        //Prismarine
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_PRISMARINE.item().get(), Blocks.PRISMARINE);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.PRISMARINE_TILES.item().get(), SWBlocks.POLISHED_PRISMARINE.item().get());
        fence(SWBlocks.PRISMARINE_TILE_FENCE.item().get(), SWBlocks.PRISMARINE_TILES.item().get(), Items.PRISMARINE_SHARD, 6);
        fenceGate(SWBlocks.PRISMARINE_TILE_FENCE_GATE.item().get(), SWBlocks.PRISMARINE_TILES.item().get(), Items.PRISMARINE_SHARD, 2);

        //Obsidian
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_OBSIDIAN.item().get(), Blocks.OBSIDIAN);
        fence(SWBlocks.OBSIDIAN_TILE_FENCE.item().get(), SWBlocks.OBSIDIAN_TILES.item().get(), Blocks.OBSIDIAN, 6);
        fenceGate(SWBlocks.OBSIDIAN_TILE_FENCE_GATE.item().get(), SWBlocks.OBSIDIAN_TILES.item().get(), Blocks.OBSIDIAN, 2);

        //Crying Obsidian
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), Blocks.CRYING_OBSIDIAN);
        fence(SWBlocks.CRYING_OBSIDIAN_TILE_FENCE.item().get(), SWBlocks.CRYING_OBSIDIAN_TILES.item().get(), Blocks.CRYING_OBSIDIAN, 6);
        fenceGate(SWBlocks.CRYING_OBSIDIAN_TILE_FENCE_GATE.item().get(), SWBlocks.CRYING_OBSIDIAN_TILES.item().get(), Blocks.CRYING_OBSIDIAN, 2);

        //Bricks Set
        fence(SWBlocks.BRICK_FENCE.item().get(), Blocks.BRICKS, Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.BRICK_FENCE_GATE.item().get(), Blocks.BRICKS, Tags.Items.BRICKS_NORMAL, 2);

        //Pride Bricks Set
        prideColor(SWBlocks.PRIDE_BRICKS.item().get(), Blocks.BRICKS);
        prideColor(SWBlocks.PRIDE_BRICK_SLAB.item().get(), Blocks.BRICK_SLAB);
        prideColor(SWBlocks.PRIDE_BRICK_STAIRS.item().get(), Blocks.BRICK_STAIRS);
        prideColor(SWBlocks.PRIDE_BRICK_WALL.item().get(), Blocks.BRICK_WALL);
        prideColor(SWBlocks.PRIDE_BRICK_FENCE.item().get(), SWBlocks.BRICK_FENCE.item().get());
        prideColor(SWBlocks.PRIDE_BRICK_FENCE_GATE.item().get(), SWBlocks.BRICK_FENCE_GATE.item().get());
        fence(SWBlocks.PRIDE_BRICK_FENCE.item().get(), SWBlocks.PRIDE_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.PRIDE_BRICK_FENCE_GATE.item().get(), SWBlocks.PRIDE_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Resin Set

        smelting(SWBlocks.HARDENED_RESIN_BLOCK.item().get(), Blocks.RESIN_BLOCK, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);

        fence(SWBlocks.HARDENED_RESIN_FENCE.item().get(), SWBlocks.HARDENED_RESIN_BLOCK.item().get(), Items.RESIN_CLUMP, 6);
        fence(SWBlocks.HARDENED_RESIN_FENCE_GATE.item().get(), SWBlocks.HARDENED_RESIN_BLOCK.item().get(), Items.RESIN_CLUMP, 2);

        fence(SWBlocks.RESIN_BRICK_FENCE.item().get(), Blocks.RESIN_BRICKS, Tags.Items.BRICKS_RESIN, 6);
        fenceGate(SWBlocks.RESIN_BRICK_FENCE_GATE.item().get(), Blocks.RESIN_BRICKS, Tags.Items.BRICKS_RESIN, 2);

        //Nether Bricks Set
        fenceGate(SWBlocks.NETHER_BRICK_FENCE_GATE.item().get(), Blocks.NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 2);

        //Red Nether Bricks Set
        fence(SWBlocks.RED_NETHER_BRICK_FENCE.item().get(), Blocks.RED_NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 6);
        fenceGate(SWBlocks.RED_NETHER_BRICK_FENCE_GATE.item().get(), Blocks.RED_NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 2);

        //Purpur Set
        fence(SWBlocks.PURPUR_FENCE.item().get(), Blocks.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 6);
        fenceGate(SWBlocks.PURPUR_FENCE_GATE.item().get(), Blocks.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 2);

        //Quartz Set
        fence(SWBlocks.QUARTZ_FENCE.item().get(), Blocks.QUARTZ_BLOCK, Tags.Items.GEMS_QUARTZ, 6);
        fenceGate(SWBlocks.QUARTZ_FENCE_GATE.item().get(), Blocks.QUARTZ_BLOCK, Tags.Items.GEMS_QUARTZ, 2);
        
        resourceDecrafting(Items.QUARTZ, SWItemTags.QUARTZ_BLOCKS, SWItemTags.QUARTZ_SLABS, SWBlocks.QUARTZ_WALL.item().get(), 4, 2);

        adornedBricks(SWBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_QUARTZ);
        fence(SWBlocks.QUARTZ_ADORNED_BRICK_FENCE.item().get(), SWBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.QUARTZ_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Lapis Set
        fence(SWBlocks.LAPIS_FENCE.item().get(), Blocks.LAPIS_BLOCK, Tags.Items.GEMS_LAPIS, 6);
        fenceGate(SWBlocks.LAPIS_FENCE_GATE.item().get(), Blocks.LAPIS_BLOCK, Tags.Items.GEMS_LAPIS, 2);
        
        resourceDecrafting(Items.LAPIS_LAZULI, SWItemTags.LAPIS_BLOCKS, SWItemTags.LAPIS_SLABS, SWBlocks.CHISELED_LAPIS_BLOCK.item().get(), 8, 4);

        adornedBricks(SWBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_LAPIS);
        fence(SWBlocks.LAPIS_ADORNED_BRICK_FENCE.item().get(), SWBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.LAPIS_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Redstone Set
        polished(RecipeCategory.REDSTONE, SWBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Blocks.REDSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.REDSTONE, SWBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Blocks.REDSTONE_BLOCK);
        fence(SWBlocks.POLISHED_REDSTONE_FENCE.item().get(), SWBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Tags.Items.DUSTS_REDSTONE, 6);
        fenceGate(SWBlocks.POLISHED_REDSTONE_FENCE_GATE.item().get(), SWBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Tags.Items.DUSTS_REDSTONE, 2);
        
        resourceDecrafting(Items.REDSTONE, SWItemTags.REDSTONE_BLOCKS, SWItemTags.REDSTONE_SLABS, SWBlocks.POLISHED_REDSTONE_BLOCK.item().get(), 8, 4);

        adornedBricks(SWBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.DUSTS_REDSTONE);
        fence(SWBlocks.REDSTONE_ADORNED_BRICK_FENCE.item().get(), SWBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.REDSTONE_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Coal Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_COAL_BLOCK.item().get(), Blocks.COAL_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_COAL_BLOCK.item().get(), Blocks.COAL_BLOCK);
        fence(SWBlocks.POLISHED_COAL_FENCE.item().get(), SWBlocks.POLISHED_COAL_BLOCK.item().get(), Items.COAL, 6);
        fenceGate(SWBlocks.POLISHED_COAL_FENCE_GATE.item().get(), SWBlocks.POLISHED_COAL_BLOCK.item().get(), Items.COAL, 2);
        
        resourceDecrafting(Items.COAL, SWItemTags.COAL_BLOCKS, SWItemTags.COAL_SLABS, SWBlocks.POLISHED_COAL_BLOCK.item().get(), 8, 4);

        adornedBricks(SWBlocks.COAL_ADORNED_BRICKS.item().get(), ItemTags.COALS);
        fence(SWBlocks.COAL_ADORNED_BRICK_FENCE.item().get(), SWBlocks.COAL_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.COAL_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.COAL_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Amethyst Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Blocks.AMETHYST_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Blocks.AMETHYST_BLOCK);
        fence(SWBlocks.POLISHED_AMETHYST_FENCE.item().get(), SWBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Tags.Items.GEMS_AMETHYST, 6);
        fenceGate(SWBlocks.POLISHED_AMETHYST_FENCE_GATE.item().get(), SWBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Tags.Items.GEMS_AMETHYST, 2);

        resourceDecrafting(Items.AMETHYST_SHARD, SWItemTags.AMETHYST_BLOCKS, SWItemTags.AMETHYST_SLABS, SWBlocks.POLISHED_AMETHYST_BLOCK.item().get(), 4, 2);

        adornedBricks(SWBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_AMETHYST);
        fence(SWBlocks.AMETHYST_ADORNED_BRICK_FENCE.item().get(), SWBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.AMETHYST_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Citrine Set
        shaped(RecipeCategory.BUILDING_BLOCKS, SWBlocks.CITRINE_BLOCK.item().get(), 1)
                .define('c', Ingredient.of(SWItems.CITRINE_SHARD.get()))
                .pattern("cc").pattern("cc")
                .group("citrine").unlockedBy(getHasName(SWItems.CITRINE_SHARD.get()), this.has(SWItems.CITRINE_SHARD.get()))
                .save(outputIfRegistered(SWBlocks.CITRINE_BLOCK.item().get(), SWItems.CITRINE_SHARD.get()));
        smelting(SWItems.CITRINE_SHARD.get(), Items.AMETHYST_SHARD, RecipeCategory.MISC, CookingBookCategory.MISC, 0.05F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_CITRINE_BLOCK.item().get(), SWBlocks.CITRINE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_CITRINE_BLOCK.item().get(), SWBlocks.CITRINE_BLOCK.item().get());
        fence(SWBlocks.POLISHED_CITRINE_FENCE.item().get(), SWBlocks.POLISHED_CITRINE_BLOCK.item().get(), SWItemTags.C_CITRINE, 6);
        fenceGate(SWBlocks.POLISHED_CITRINE_FENCE_GATE.item().get(), SWBlocks.POLISHED_CITRINE_BLOCK.item().get(), SWItemTags.C_CITRINE, 2);
        
        resourceDecrafting(SWItems.CITRINE_SHARD.get(), SWItemTags.CITRINE_BLOCKS, SWItemTags.CITRINE_SLABS, SWBlocks.POLISHED_CITRINE_BLOCK.item().get(), 4, 2);

        adornedBricks(SWBlocks.CITRINE_ADORNED_BRICKS.item().get(), SWItemTags.C_CITRINE);
        fence(SWBlocks.CITRINE_ADORNED_BRICK_FENCE.item().get(), SWBlocks.CITRINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.CITRINE_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.CITRINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Emerald Set
        shaped(RecipeCategory.BUILDING_BLOCKS, SWBlocks.RAW_EMERALD.item().get(), 1)
                .define('e', Tags.Items.GEMS_EMERALD)
                .pattern("ee").pattern("ee")
                .group("emerald").unlockedBy(getHasName(Items.EMERALD), this.has(Tags.Items.GEMS_EMERALD))
                .save(outputIfRegistered(SWBlocks.RAW_EMERALD.item().get()));
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_EMERALD.item().get(), SWBlocks.RAW_EMERALD.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_EMERALD.item().get(), SWBlocks.RAW_EMERALD.item().get());
        fence(SWBlocks.POLISHED_EMERALD_FENCE.item().get(), SWBlocks.POLISHED_EMERALD.item().get(), Tags.Items.GEMS_EMERALD, 6);
        fenceGate(SWBlocks.POLISHED_EMERALD_FENCE_GATE.item().get(), SWBlocks.POLISHED_EMERALD.item().get(), Tags.Items.GEMS_EMERALD, 2);
        
        resourceDecrafting(Items.EMERALD, SWItemTags.EMERALD_BLOCKS, SWItemTags.EMERALD_SLABS, SWBlocks.POLISHED_EMERALD.item().get(), 4, 2);

        adornedBricks(SWBlocks.EMERALD_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_EMERALD);
        fence(SWBlocks.EMERALD_ADORNED_BRICK_FENCE.item().get(), SWBlocks.EMERALD_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.EMERALD_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.EMERALD_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Prismarine Crystal Set
        shaped(RecipeCategory.BUILDING_BLOCKS, SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get(), 1)
                .define('c', Ingredient.of(Items.PRISMARINE_CRYSTALS))
                .pattern("cc").pattern("cc")
                .group("prismarine crystal").unlockedBy(getHasName(Items.PRISMARINE_CRYSTALS), this.has(Items.PRISMARINE_CRYSTALS))
                .save(outputIfRegistered(SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get()));
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get());
        fence(SWBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE.item().get(), SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), Items.PRISMARINE_CRYSTALS, 6);
        fenceGate(SWBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE_GATE.item().get(), SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), Items.PRISMARINE_CRYSTALS, 2);

        resourceDecrafting(Items.PRISMARINE_CRYSTALS, SWItemTags.PRISMARINE_CRYSTAL_BLOCKS, SWItemTags.PRISMARINE_CRYSTAL_SLABS, SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), 4, 2);

        adornedBricks(SWBlocks.PRISMARINE_ADORNED_BRICKS.item().get(), Items.PRISMARINE_CRYSTALS);
        fence(SWBlocks.PRISMARINE_ADORNED_BRICK_FENCE.item().get(), SWBlocks.PRISMARINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.PRISMARINE_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.PRISMARINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Glowstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.POLISHED_GLOWSTONE.item().get(), Blocks.GLOWSTONE);
        fence(SWBlocks.GLOWSTONE_TILE_FENCE.item().get(), SWBlocks.GLOWSTONE_TILES.item().get(), Tags.Items.DUSTS_GLOWSTONE, 6);
        fenceGate(SWBlocks.GLOWSTONE_TILE_FENCE_GATE.item().get(), SWBlocks.GLOWSTONE_TILES.item().get(), Tags.Items.DUSTS_GLOWSTONE, 2);

        //Bone Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.BONE_BRICKS.item().get(), Items.BONE);
        fence(SWBlocks.BONE_FENCE.item().get(), SWBlocks.BONE_BRICKS.item().get(), Items.BONE, 6);
        fenceGate(SWBlocks.BONE_FENCE_GATE.item().get(), SWBlocks.BONE_BRICKS.item().get(), Items.BONE, 2);
        shapeless(RecipeCategory.MISC, Items.BONE, 4)
                .requires(Ingredient.of(SWBlocks.BONE_BRICKS.item().get(), SWBlocks.BONE_MOSAIC.item().get()))
                .group("bone_bricks")
                .unlockedBy(getHasName(Items.BONE), this.has(Items.BONE))
                .save(outputIfRegistered(SWBlocks.BONE_BRICKS.item().get()));

        //Ice and Snow Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.CUT_PACKED_ICE.item().get(), Blocks.PACKED_ICE);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.CUT_BLUE_ICE.item().get(), Blocks.BLUE_ICE);
        twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, SWBlocks.PACKED_SNOW.item().get(), Blocks.SNOW_BLOCK);
        polished(RecipeCategory.BUILDING_BLOCKS, SWBlocks.CUT_PACKED_SNOW.item().get(), SWBlocks.PACKED_SNOW.item().get());

        //Ore Smelting
        List<ItemLike> coalOres = List.of(SWBlocks.TUFF_COAL_ORE.item().get(), SWBlocks.GRANITE_COAL_ORE.item().get(), SWBlocks.DIORITE_COAL_ORE.item().get(),
                SWBlocks.ANDESITE_COAL_ORE.item().get(), SWBlocks.DRIPSTONE_COAL_ORE.item().get(), SWBlocks.CALCITE_COAL_ORE.item().get(),
                SWBlocks.BASALT_COAL_ORE.item().get(), SWCompatRUBlocks.CHALK_COAL_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_COAL_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_COAL_ORE.item().get());
        oreSmelting(coalOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COAL, 0.1F, 200, "coal_ores_smelting");
        oreBlasting(coalOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COAL, 0.1F, 100, "coal_ores_blasting");
        List<ItemLike> ironOres = List.of(SWBlocks.TUFF_IRON_ORE.item().get(), SWBlocks.GRANITE_IRON_ORE.item().get(), SWBlocks.DIORITE_IRON_ORE.item().get(),
                SWBlocks.ANDESITE_IRON_ORE.item().get(), SWBlocks.DRIPSTONE_IRON_ORE.item().get(), SWBlocks.CALCITE_IRON_ORE.item().get(),
                SWBlocks.BASALT_IRON_ORE.item().get(), SWCompatRUBlocks.CHALK_IRON_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_IRON_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_IRON_ORE.item().get());
        oreSmelting(ironOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.7F, 200, "iron_ores_smelting");
        oreBlasting(ironOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.7F, 100, "iron_ores_blasting");
        List<ItemLike> copperOres = List.of(SWBlocks.TUFF_COPPER_ORE.item().get(), SWBlocks.GRANITE_COPPER_ORE.item().get(), SWBlocks.DIORITE_COPPER_ORE.item().get(),
                SWBlocks.ANDESITE_COPPER_ORE.item().get(), SWBlocks.DRIPSTONE_COPPER_ORE.item().get(), SWBlocks.CALCITE_COPPER_ORE.item().get(),
                SWBlocks.BASALT_COPPER_ORE.item().get(), SWCompatRUBlocks.CHALK_COPPER_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_COPPER_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_COPPER_ORE.item().get());
        oreSmelting(copperOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.7F, 200, "copper_ores_smelting");
        oreBlasting(copperOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.7F, 100, "copper_ores_blasting");
        List<ItemLike> goldOres = List.of(SWBlocks.TUFF_GOLD_ORE.item().get(), SWBlocks.GRANITE_GOLD_ORE.item().get(), SWBlocks.DIORITE_GOLD_ORE.item().get(),
                SWBlocks.ANDESITE_GOLD_ORE.item().get(), SWBlocks.DRIPSTONE_GOLD_ORE.item().get(), SWBlocks.CALCITE_GOLD_ORE.item().get(),
                SWBlocks.BASALT_GOLD_ORE.item().get(), SWCompatRUBlocks.CHALK_GOLD_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_GOLD_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_GOLD_ORE.item().get());
        oreSmelting(goldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 1F, 200, "gold_ores_smelting");
        oreBlasting(goldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 1F, 100, "gold_ores_blasting");
        List<ItemLike> redstoneOres = List.of(SWBlocks.TUFF_REDSTONE_ORE.item().get(), SWBlocks.GRANITE_REDSTONE_ORE.item().get(), SWBlocks.DIORITE_REDSTONE_ORE.item().get(),
                SWBlocks.ANDESITE_REDSTONE_ORE.item().get(), SWBlocks.DRIPSTONE_REDSTONE_ORE.item().get(), SWBlocks.CALCITE_REDSTONE_ORE.item().get(),
                SWBlocks.BASALT_REDSTONE_ORE.item().get(), SWCompatRUBlocks.CHALK_REDSTONE_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_REDSTONE_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.item().get());
        oreSmelting(redstoneOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.7F, 200, "redstone_ores_smelting");
        oreBlasting(redstoneOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.7F, 100, "redstone_ores_blasting");
        List<ItemLike> emeraldOres = List.of(SWBlocks.TUFF_EMERALD_ORE.item().get(), SWBlocks.GRANITE_EMERALD_ORE.item().get(), SWBlocks.DIORITE_EMERALD_ORE.item().get(),
                SWBlocks.ANDESITE_EMERALD_ORE.item().get(), SWBlocks.DRIPSTONE_EMERALD_ORE.item().get(), SWBlocks.CALCITE_EMERALD_ORE.item().get(),
                SWBlocks.BASALT_EMERALD_ORE.item().get(), SWCompatRUBlocks.CHALK_EMERALD_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_EMERALD_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_EMERALD_ORE.item().get());
        oreSmelting(emeraldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 1F, 200, "emerald_ores_smelting");
        oreBlasting(emeraldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 1F, 100, "emerald_ores_blasting");
        List<ItemLike> lapisOres = List.of(SWBlocks.TUFF_LAPIS_ORE.item().get(), SWBlocks.GRANITE_LAPIS_ORE.item().get(), SWBlocks.DIORITE_LAPIS_ORE.item().get(),
                SWBlocks.ANDESITE_LAPIS_ORE.item().get(), SWBlocks.DRIPSTONE_LAPIS_ORE.item().get(), SWBlocks.CALCITE_LAPIS_ORE.item().get(),
                SWBlocks.BASALT_LAPIS_ORE.item().get(), SWCompatRUBlocks.CHALK_LAPIS_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_LAPIS_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_LAPIS_ORE.item().get());
        oreSmelting(lapisOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0F, 200, "lapis_ores_smelting");
        oreBlasting(lapisOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0F, 100, "lapis_ores_blasting");
        List<ItemLike> diamondOres = List.of(SWBlocks.TUFF_DIAMOND_ORE.item().get(), SWBlocks.GRANITE_DIAMOND_ORE.item().get(), SWBlocks.DIORITE_DIAMOND_ORE.item().get(),
                SWBlocks.ANDESITE_DIAMOND_ORE.item().get(), SWBlocks.DRIPSTONE_DIAMOND_ORE.item().get(), SWBlocks.CALCITE_DIAMOND_ORE.item().get(),
                SWBlocks.BASALT_DIAMOND_ORE.item().get(), SWCompatRUBlocks.CHALK_DIAMOND_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_DIAMOND_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.item().get());
        oreSmelting(diamondOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 1F, 200, "diamond_ores_smelting");
        oreBlasting(diamondOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 1F, 100, "diamond_ores_blasting");
        List<ItemLike> malachiteOres = List.of(SWBlocks.MALACHITE_ORE.item().get(), SWBlocks.DEEPSLATE_MALACHITE_ORE.item().get(),
                SWBlocks.TUFF_MALACHITE_ORE.item().get(), SWBlocks.GRANITE_MALACHITE_ORE.item().get(), SWBlocks.DIORITE_MALACHITE_ORE.item().get(),
                SWBlocks.ANDESITE_MALACHITE_ORE.item().get(), SWBlocks.DRIPSTONE_MALACHITE_ORE.item().get(), SWBlocks.CALCITE_MALACHITE_ORE.item().get(),
                SWBlocks.BASALT_MALACHITE_ORE.item().get(), SWCompatRUBlocks.CHALK_MALACHITE_ORE.item().get(), SWCompatRUBlocks.ARGILLITE_MALACHITE_ORE.item().get(),
                SWCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.item().get(), SWCompatNSBlocks.CHERT_MALACHITE_ORE.item().get());
        oreSmelting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, SWItems.MALACHITE.get(), 0.1F, 200, "malachite_ores_smelting");
        oreBlasting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, SWItems.MALACHITE.get(), 0.1F, 100, "malachite_ores_blasting");

        //Malachite Set
        oreSmelting(List.of(SWItems.MALACHITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_NUGGET,
                0.2F, 100, "malachite");
        oreBlasting(List.of(SWItems.MALACHITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_NUGGET,
                0.2F, 50, "malachite");

        oneToOneConversionRecipe(Items.GREEN_DYE, SWItems.MALACHITE.get(), "malachite");

        shapeless(RecipeCategory.BUILDING_BLOCKS, SWBlocks.MALACHITE_BLOCK.item().get())
                .requires(SWItems.MALACHITE.get(), 9)
                .group("malachite")
                .unlockedBy(getHasName(SWItems.MALACHITE.get()), has(SWItems.MALACHITE.get()))
                .save(outputIfRegistered(SWItems.MALACHITE.get(), SWBlocks.MALACHITE_BLOCK.item().get()));
        oneToOneConversionRecipe(SWItems.MALACHITE.get(), SWBlocks.MALACHITE_BLOCK.item().get(), "malachite", 9);

        fence(SWBlocks.MALACHITE_FENCE.item().get(), SWBlocks.MALACHITE_BLOCK.item().get(), SWItemTags.C_MALACHITE, 6);
        fenceGate(SWBlocks.MALACHITE_FENCE_GATE.item().get(), SWBlocks.MALACHITE_BLOCK.item().get(), SWItemTags.C_MALACHITE, 2);
        
        resourceDecrafting(SWItems.MALACHITE.get(), SWItemTags.MALACHITE_BLOCKS, SWItemTags.MALACHITE_SLABS, SWBlocks.CHISELED_MALACHITE_BLOCK.item().get(), 8, 4);

        adornedBricks(SWBlocks.MALACHITE_ADORNED_BRICKS.item().get(), SWItemTags.C_MALACHITE);
        fence(SWBlocks.MALACHITE_ADORNED_BRICK_FENCE.item().get(), SWBlocks.MALACHITE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWBlocks.MALACHITE_ADORNED_BRICK_FENCE_GATE.item().get(), SWBlocks.MALACHITE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Wool Stairs & Slabs

        coloredWool(SWReplacedBlocks.WHITE_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.WHITE_DYE);
        coloredWool(SWReplacedBlocks.LIGHT_GRAY_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.LIGHT_GRAY_DYE);
        coloredWool(SWReplacedBlocks.GRAY_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.GRAY_DYE);
        coloredWool(SWReplacedBlocks.BLACK_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.BLACK_DYE);
        coloredWool(SWReplacedBlocks.BROWN_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.BROWN_DYE);
        coloredWool(SWReplacedBlocks.RED_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.RED_DYE);
        coloredWool(SWReplacedBlocks.ORANGE_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.ORANGE_DYE);
        coloredWool(SWReplacedBlocks.YELLOW_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.YELLOW_DYE);
        coloredWool(SWReplacedBlocks.LIME_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.LIME_DYE);
        coloredWool(SWReplacedBlocks.GREEN_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.GREEN_DYE);
        coloredWool(SWReplacedBlocks.CYAN_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.CYAN_DYE);
        coloredWool(SWReplacedBlocks.LIGHT_BLUE_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.LIGHT_BLUE_DYE);
        coloredWool(SWReplacedBlocks.BLUE_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.BLUE_DYE);
        coloredWool(SWReplacedBlocks.PURPLE_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.PURPLE_DYE);
        coloredWool(SWReplacedBlocks.MAGENTA_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.MAGENTA_DYE);
        coloredWool(SWReplacedBlocks.PINK_WOOL_STAIRS.item().get(), SWItemTags.WOOL_STAIRS, Items.PINK_DYE);

        coloredWool(SWReplacedBlocks.WHITE_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.WHITE_DYE);
        coloredWool(SWReplacedBlocks.LIGHT_GRAY_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.LIGHT_GRAY_DYE);
        coloredWool(SWReplacedBlocks.GRAY_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.GRAY_DYE);
        coloredWool(SWReplacedBlocks.BLACK_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.BLACK_DYE);
        coloredWool(SWReplacedBlocks.BROWN_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.BROWN_DYE);
        coloredWool(SWReplacedBlocks.RED_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.RED_DYE);
        coloredWool(SWReplacedBlocks.ORANGE_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.ORANGE_DYE);
        coloredWool(SWReplacedBlocks.YELLOW_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.YELLOW_DYE);
        coloredWool(SWReplacedBlocks.LIME_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.LIME_DYE);
        coloredWool(SWReplacedBlocks.GREEN_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.GREEN_DYE);
        coloredWool(SWReplacedBlocks.CYAN_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.CYAN_DYE);
        coloredWool(SWReplacedBlocks.LIGHT_BLUE_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.LIGHT_BLUE_DYE);
        coloredWool(SWReplacedBlocks.BLUE_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.BLUE_DYE);
        coloredWool(SWReplacedBlocks.PURPLE_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.PURPLE_DYE);
        coloredWool(SWReplacedBlocks.MAGENTA_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.MAGENTA_DYE);
        coloredWool(SWReplacedBlocks.PINK_WOOL_SLAB.item().get(), SWItemTags.WOOL_SLABS, Items.PINK_DYE);

        //Horizontal Panes

        horizontalPane(SWBlocks.HORIZONTAL_GLASS_PANE.item().get(), Blocks.GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.WHITE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.WHITE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIGHT_GRAY_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.GRAY_HORIZONTAL_GLASS_PANE.item().get(), Blocks.GRAY_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.BLACK_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BLACK_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.BROWN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BROWN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.RED_HORIZONTAL_GLASS_PANE.item().get(), Blocks.RED_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.ORANGE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.ORANGE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.YELLOW_HORIZONTAL_GLASS_PANE.item().get(), Blocks.YELLOW_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.LIME_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIME_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.GREEN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.GREEN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.CYAN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.CYAN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIGHT_BLUE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.BLUE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BLUE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.PURPLE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.PURPLE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.item().get(), Blocks.MAGENTA_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(SWBlocks.PINK_HORIZONTAL_GLASS_PANE.item().get(), Blocks.PINK_STAINED_GLASS_PANE, Blocks.GLASS);

        //Colored Lamps

        coloredLamps(SWBlocks.WHITE_LAMP.item().get(), SWItemTags.LAMPS, Items.WHITE_DYE);
        coloredLamps(SWBlocks.LIGHT_GRAY_LAMP.item().get(), SWItemTags.LAMPS, Items.LIGHT_GRAY_DYE);
        coloredLamps(SWBlocks.GRAY_LAMP.item().get(), SWItemTags.LAMPS, Items.GRAY_DYE);
        coloredLamps(SWBlocks.BLACK_LAMP.item().get(), SWItemTags.LAMPS, Items.BLACK_DYE);
        coloredLamps(SWBlocks.BROWN_LAMP.item().get(), SWItemTags.LAMPS, Items.BROWN_DYE);
        coloredLamps(SWBlocks.RED_LAMP.item().get(), SWItemTags.LAMPS, Items.RED_DYE);
        coloredLamps(SWBlocks.ORANGE_LAMP.item().get(), SWItemTags.LAMPS, Items.ORANGE_DYE);
        coloredLamps(SWBlocks.YELLOW_LAMP.item().get(), SWItemTags.LAMPS, Items.YELLOW_DYE);
        coloredLamps(SWBlocks.LIME_LAMP.item().get(), SWItemTags.LAMPS, Items.LIME_DYE);
        coloredLamps(SWBlocks.GREEN_LAMP.item().get(), SWItemTags.LAMPS, Items.GREEN_DYE);
        coloredLamps(SWBlocks.CYAN_LAMP.item().get(), SWItemTags.LAMPS, Items.CYAN_DYE);
        coloredLamps(SWBlocks.LIGHT_BLUE_LAMP.item().get(), SWItemTags.LAMPS, Items.LIGHT_BLUE_DYE);
        coloredLamps(SWBlocks.BLUE_LAMP.item().get(), SWItemTags.LAMPS, Items.BLUE_DYE);
        coloredLamps(SWBlocks.PURPLE_LAMP.item().get(), SWItemTags.LAMPS, Items.PURPLE_DYE);
        coloredLamps(SWBlocks.MAGENTA_LAMP.item().get(), SWItemTags.LAMPS, Items.MAGENTA_DYE);
        coloredLamps(SWBlocks.PINK_LAMP.item().get(), SWItemTags.LAMPS, Items.PINK_DYE);

        coloredLamps(SWBlocks.WHITE_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.WHITE_DYE);
        coloredLamps(SWBlocks.LIGHT_GRAY_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.LIGHT_GRAY_DYE);
        coloredLamps(SWBlocks.GRAY_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.GRAY_DYE);
        coloredLamps(SWBlocks.BLACK_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.BLACK_DYE);
        coloredLamps(SWBlocks.BROWN_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.BROWN_DYE);
        coloredLamps(SWBlocks.RED_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.RED_DYE);
        coloredLamps(SWBlocks.ORANGE_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.ORANGE_DYE);
        coloredLamps(SWBlocks.YELLOW_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.YELLOW_DYE);
        coloredLamps(SWBlocks.LIME_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.LIME_DYE);
        coloredLamps(SWBlocks.GREEN_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.GREEN_DYE);
        coloredLamps(SWBlocks.CYAN_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.CYAN_DYE);
        coloredLamps(SWBlocks.LIGHT_BLUE_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.LIGHT_BLUE_DYE);
        coloredLamps(SWBlocks.BLUE_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.BLUE_DYE);
        coloredLamps(SWBlocks.PURPLE_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.PURPLE_DYE);
        coloredLamps(SWBlocks.MAGENTA_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.MAGENTA_DYE);
        coloredLamps(SWBlocks.PINK_LAMP_STAIRS.item().get(), SWItemTags.LAMP_STAIRS, Items.PINK_DYE);

        coloredLamps(SWBlocks.WHITE_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.WHITE_DYE);
        coloredLamps(SWBlocks.LIGHT_GRAY_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.LIGHT_GRAY_DYE);
        coloredLamps(SWBlocks.GRAY_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.GRAY_DYE);
        coloredLamps(SWBlocks.BLACK_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.BLACK_DYE);
        coloredLamps(SWBlocks.BROWN_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.BROWN_DYE);
        coloredLamps(SWBlocks.RED_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.RED_DYE);
        coloredLamps(SWBlocks.ORANGE_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.ORANGE_DYE);
        coloredLamps(SWBlocks.YELLOW_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.YELLOW_DYE);
        coloredLamps(SWBlocks.LIME_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.LIME_DYE);
        coloredLamps(SWBlocks.GREEN_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.GREEN_DYE);
        coloredLamps(SWBlocks.CYAN_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.CYAN_DYE);
        coloredLamps(SWBlocks.LIGHT_BLUE_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.LIGHT_BLUE_DYE);
        coloredLamps(SWBlocks.BLUE_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.BLUE_DYE);
        coloredLamps(SWBlocks.PURPLE_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.PURPLE_DYE);
        coloredLamps(SWBlocks.MAGENTA_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.MAGENTA_DYE);
        coloredLamps(SWBlocks.PINK_LAMP_SLAB.item().get(), SWItemTags.LAMP_SLABS, Items.PINK_DYE);

        //Biome Staff
        shaped(RecipeCategory.TOOLS, SWItems.BIOME_CRYSTAL.get())
                .define('e', Items.ENDER_PEARL).define('o', Tags.Items.OBSIDIANS_NORMAL).define('l', ItemTags.LEAVES)
                .pattern("lol")
                .pattern("oeo")
                .pattern("lol")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(SWItems.BIOME_CRYSTAL.get()));
        shaped(RecipeCategory.TOOLS, SWItems.BASIC_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_IRON).define('a', Tags.Items.GEMS_LAPIS)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(SWItems.BASIC_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, SWItems.BASIC_BIOME_STAFF.get())
                .define('b', SWItems.BASIC_BIOME_STAFF_BASE.get()).define('c', SWItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(SWItems.ADVANCED_BIOME_STAFF.get()));
        shaped(RecipeCategory.TOOLS, SWItems.ADVANCED_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_GOLD).define('a', Tags.Items.GEMS_EMERALD)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(SWItems.ADVANCED_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, SWItems.ADVANCED_BIOME_STAFF.get())
                .define('b', SWItems.ADVANCED_BIOME_STAFF_BASE.get()).define('c', SWItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(SWItems.ADVANCED_BIOME_STAFF.get()));
        shaped(RecipeCategory.TOOLS, SWItems.GREATER_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_NETHERITE).define('a', Tags.Items.GEMS_AMETHYST)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(SWItems.GREATER_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, SWItems.GREATER_BIOME_STAFF.get())
                .define('b', SWItems.GREATER_BIOME_STAFF_BASE.get()).define('c', SWItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), this.has(Tags.Items.INGOTS_NETHERITE))
                .save(outputIfRegistered(SWItems.GREATER_BIOME_STAFF.get()));
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(Blocks.CRYING_OBSIDIAN.asItem()),
                Ingredient.of(SWItems.GREATER_BIOME_STAFF.get()),
                Ingredient.of(Items.AMETHYST_SHARD),
                RecipeCategory.TOOLS,
                SWItems.LEGENDARY_BIOME_STAFF.get())
                .unlocks(getHasName(SWItems.GREATER_BIOME_STAFF.get()), this.has(SWItems.GREATER_BIOME_STAFF.get()))
                .save(outputIfRegistered(SWItems.LEGENDARY_BIOME_STAFF.get()), ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(
                        Constants.MOD_ID, SWItems.GREATER_BIOME_STAFF.get().getDescriptionId() + "_from_smithing")));
        shapeless(RecipeCategory.MISC, SWItems.POWDERED_BIOME_CATALYST.get())
                .requires(Items.CLAY_BALL)
                .requires(SWItems.MALACHITE.get(), 4)
                .requires(Items.CHORUS_FRUIT, 4)
                .unlockedBy(getHasName(Items.CHORUS_FRUIT), this.has(Items.CHORUS_FRUIT))
                .save(outputIfRegistered(SWItems.POWDERED_BIOME_CATALYST.get()));
        smelting(SWItems.BIOME_CATALYST.get(), SWItems.POWDERED_BIOME_CATALYST.get(), RecipeCategory.MISC, CookingBookCategory.MISC, 1.0F, 200, Items.NETHERITE_INGOT);

        //BOPCompat

        //White Sandstone Set
        fence(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.item().get(), SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.item().get(), BOPBlocks.WHITE_SANDSTONE, 6);
        fenceGate(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.item().get(), SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.item().get(), BOPBlocks.WHITE_SANDSTONE, 2);

        //Orange Sandstone Set
        fence(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.item().get(), SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.item().get(), BOPBlocks.ORANGE_SANDSTONE, 6);
        fenceGate(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.item().get(), SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.item().get(), BOPBlocks.ORANGE_SANDSTONE, 2);

        //Black Sandstone Set
        fence(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.item().get(), SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.item().get(), BOPBlocks.BLACK_SANDSTONE, 6);
        fenceGate(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.item().get(), SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.item().get(), BOPBlocks.BLACK_SANDSTONE, 2);

        //Brimstone Set
        smelting(SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), BOPBlocks.BRIMSTONE, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200, BOPBlocks.BRIMSTONE);
        polished(RecipeCategory.BUILDING_BLOCKS, SWCompatBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE_BRICKS);
        fence(SWCompatBOPBlocks.BRIMSTONE_TILE_FENCE.item().get(), SWCompatBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE, 6);
        fenceGate(SWCompatBOPBlocks.BRIMSTONE_TILE_FENCE_GATE.item().get(), SWCompatBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE, 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICKS, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICK_STAIRS, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICK_SLAB, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.CHISELED_BRIMSTONE_BRICKS, SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());

        //Rose Quartz Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPBlocks.ROSE_QUARTZ_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPBlocks.ROSE_QUARTZ_BLOCK);
        fence(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.item().get(), SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPItems.ROSE_QUARTZ_CHUNK, 6);
        fenceGate(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.item().get(), SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPItems.ROSE_QUARTZ_CHUNK, 2);
        
        resourceDecrafting(BOPItems.ROSE_QUARTZ_CHUNK, SWItemTags.ROSE_QUARTZ_BLOCKS, SWItemTags.ROSE_QUARTZ_SLABS, SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), 4, 2);

        adornedBricks(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), BOPItems.ROSE_QUARTZ_CHUNK);
        fence(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.item().get(), SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.item().get(), SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //RU Compat

        //Chalk Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.POLISHED_CHALK.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_CHALK.item().get(), SWCompatRUBlocks.CHALK_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK_PILLAR.get());
        smelting(RUBlocks.CHALK.get(), SWCompatRUBlocks.COBBLED_CHALK.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatRUBlocks.CHALK_TILE_FENCE.item().get(), SWCompatRUBlocks.CHALK_TILES.item().get(), RUBlocks.CHALK.get(), 6);
        fenceGate(SWCompatRUBlocks.CHALK_TILE_FENCE_GATE.item().get(), SWCompatRUBlocks.CHALK_TILES.item().get(), RUBlocks.CHALK.get(), 2);

        //Mossy Chalk Set

        mossy(SWCompatRUBlocks.MOSSY_CHALK.item().get(), RUBlocks.CHALK.get());
        mossy(SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), SWCompatRUBlocks.COBBLED_CHALK.item().get());
        mossy(SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), RUBlocks.POLISHED_CHALK.get());
        mossy(SWCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get(), RUBlocks.CHALK_BRICKS.get());
        mossy(SWCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), SWCompatRUBlocks.CHALK_TILES.item().get());
        pillar(SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), SWCompatRUBlocks.MOSSY_CHALK.item().get());
        mossy(SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), RUBlocks.CHALK_PILLAR.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), SWCompatRUBlocks.MOSSY_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), SWCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), SWCompatRUBlocks.MOSSY_CHALK_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), SWCompatRUBlocks.MOSSY_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), SWCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get());
        smelting(SWCompatRUBlocks.MOSSY_CHALK.item().get(), SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatRUBlocks.MOSSY_CHALK_TILE_FENCE.item().get(), SWCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), SWCompatRUBlocks.MOSSY_CHALK.item().get(), 6);
        fence(SWCompatRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.item().get(), SWCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), SWCompatRUBlocks.MOSSY_CHALK.item().get(), 2);

        //Argillite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_ARGILLITE.item().get(), RUBlocks.ARGILLITE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.POLISHED_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.ARGILLITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.ARGILLITE_TILES.item().get());
        smelting(RUBlocks.ARGILLITE.get(), SWCompatRUBlocks.COBBLED_ARGILLITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatRUBlocks.ARGILLITE_TILE_FENCE.item().get(), SWCompatRUBlocks.ARGILLITE_TILES.item().get(), RUBlocks.ARGILLITE.get(), 6);
        fenceGate(SWCompatRUBlocks.ARGILLITE_TILE_FENCE_GATE.item().get(), SWCompatRUBlocks.ARGILLITE_TILES.item().get(), RUBlocks.ARGILLITE.get(), 2);

        //Mossy Argillite Set

        mossy(SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), RUBlocks.ARGILLITE.get());
        mossy(SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.COBBLED_ARGILLITE.item().get());
        mossy(SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), SWCompatRUBlocks.POLISHED_ARGILLITE.item().get());
        mossy(SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), SWCompatRUBlocks.ARGILLITE_BRICKS.item().get());
        mossy(SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), SWCompatRUBlocks.ARGILLITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get());
        smelting(SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), 6);
        fence(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), SWCompatRUBlocks.MOSSY_ARGILLITE.item().get(), 2);

        //Cobalt Obsidian Set
        fence(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.item().get(), SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.item().get(), RUBlocks.COBALT_OBSIDIAN.get(), 6);
        fenceGate(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.item().get(), SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.item().get(), RUBlocks.COBALT_OBSIDIAN.get(), 2);

        //Drops Backport Compat

        //Sulfur Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWCompatDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR_BRICKS.getBase().asItem());
        fence(SWCompatDBBlocks.SULFUR_TILE_FENCE.item().get(), SWCompatDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR.getBase().asItem(), 6);
        fenceGate(SWCompatDBBlocks.SULFUR_TILE_FENCE_GATE.item().get(), SWCompatDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR.getBase().asItem(), 2);

        //Cinnabar Set
        polished(RecipeCategory.BUILDING_BLOCKS, SWCompatDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR_BRICKS.getBase().asItem());
        fence(SWCompatDBBlocks.CINNABAR_TILE_FENCE.item().get(), SWCompatDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR.getBase().asItem(), 6);
        fenceGate(SWCompatDBBlocks.CINNABAR_TILE_FENCE_GATE.item().get(), SWCompatDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR.getBase().asItem(), 2);

        //Travertine
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getBase().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getBase().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getBase().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getBase().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem());
        fence(SWCompatNSBlocks.TRAVERTINE_TILE_FENCE.item().get(), NSBlocks.TRAVERTINE.getTiles().asItem(), NSBlocks.TRAVERTINE.getBase().asItem(), 6);
        fenceGate(SWCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.item().get(), NSBlocks.TRAVERTINE.getTiles().asItem(), NSBlocks.TRAVERTINE.getBase().asItem(), 2);

        //Mossy Travertine
        mossy(SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), NSBlocks.TRAVERTINE.getBase().asItem());
        mossy(NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), NSBlocks.TRAVERTINE.getCobbled().asItem());
        mossy(SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get(), NSBlocks.TRAVERTINE.getPolished().asItem());
        mossy(NSBlocks.TRAVERTINE.getMossyBricks().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        mossy(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), NSBlocks.TRAVERTINE.getMossyBricks());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getMossyBricks());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getMossyBricks(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), NSBlocks.TRAVERTINE.getMossyBricks());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get());
        smelting(SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.item().get(), SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), 6);
        fenceGate(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.item().get(), SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), SWCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), 2);
        
        //Chert
        smelting(NSBlocks.CHERT.getBase().asItem(), SWCompatNSBlocks.COBBLED_CHERT.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatNSBlocks.CHERT_TILE_FENCE.item().get(), NSBlocks.CHERT.getTiles().asItem(), NSBlocks.CHERT.getBase().asItem(), 6);
        fenceGate(SWCompatNSBlocks.CHERT_TILE_FENCE_GATE.item().get(), NSBlocks.CHERT.getTiles().asItem(), NSBlocks.CHERT.getBase().asItem(), 2);

        //Mossy Chert
        mossy(SWCompatNSBlocks.MOSSY_CHERT.item().get(), NSBlocks.CHERT.getBase().asItem());
        mossy(SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), SWCompatNSBlocks.COBBLED_CHERT.item().get());
        mossy(SWCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get(), NSBlocks.CHERT.getPolished().asItem());
        mossy(SWCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get(), NSBlocks.CHERT.getBricks().asItem());
        mossy(SWCompatNSBlocks.MOSSY_CHERT_TILES.item().get(), NSBlocks.CHERT.getTiles().asItem());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), SWCompatNSBlocks.MOSSY_CHERT.item().get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), SWCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), SWCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), SWCompatNSBlocks.MOSSY_CHERT_TILES.item().get());
        smelting(SWCompatNSBlocks.MOSSY_CHERT.item().get(), SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.item().get(), SWCompatNSBlocks.MOSSY_CHERT_TILES.item().get(), SWCompatNSBlocks.MOSSY_CHERT.item().get(), 6);
        fenceGate(SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.item().get(), SWCompatNSBlocks.MOSSY_CHERT_TILES.item().get(), SWCompatNSBlocks.MOSSY_CHERT.item().get(), 2);

        //Pink Sandstone
        fence(SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.item().get(), SWCompatNSBlocks.PINK_SANDSTONE_TILES.item().get(), NSBlocks.PINK_SANDSTONE.asItem(), 6);
        fenceGate(SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.item().get(), SWCompatNSBlocks.PINK_SANDSTONE_TILES.item().get(), NSBlocks.PINK_SANDSTONE.asItem(), 2);

    }

    @Override
    protected void generateForEnabledBlockFamilies(FeatureFlagSet enabledFeatures) {
        SWBlockFamilies.getAllFamilies()
                .filter(
                        BlockFamily::shouldGenerateCraftingRecipe
                ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        if (SWConfigAccess.dbpCompat()) {
            SWCompatDBBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        } else {
            SWReplacedBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
        if (SWConfigAccess.bopCompat()) {
            SWCompatBOPBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
        if (SWConfigAccess.naturesSpiritCompat()) {
            SWCompatNSBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
        if (SWConfigAccess.ruCompat()) {
            SWCompatRUBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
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
