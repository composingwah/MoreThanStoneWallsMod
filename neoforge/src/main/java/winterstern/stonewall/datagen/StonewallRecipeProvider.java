package winterstern.stonewall.datagen;

import com.google.common.collect.ImmutableMap;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.BlockFamily.Variant;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;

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

    private static final Map<Variant, ModFamilyRecipeProvider> SHAPE_BUILDERS = ImmutableMap.<Variant, ModFamilyRecipeProvider>builder()
            .put(Variant.BUTTON, (ModFamilyRecipeProvider)(context, result, base) -> context.buttonBuilder(result, Ingredient.of(base)))
            .put(Variant.CHISELED, (ModFamilyRecipeProvider)(context, result, base) -> context.chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.CUT, (ModFamilyRecipeProvider)(context, result, base) -> context.cutBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.DOOR, (ModFamilyRecipeProvider)(context, result, base) -> context.doorBuilder(result, Ingredient.of(base)))
            .put(Variant.CUSTOM_FENCE, (ModFamilyRecipeProvider)(context, result, base) -> context.fenceBuilder(result, Ingredient.of(base)))
            .put(Variant.FENCE, (ModFamilyRecipeProvider)(context, result, base) -> context.fenceBuilder(result, Ingredient.of(base)))
            .put(Variant.CUSTOM_FENCE_GATE, (ModFamilyRecipeProvider)(context, result, base) -> context.fenceGateBuilder(result, Ingredient.of(base)))
            .put(Variant.FENCE_GATE, (ModFamilyRecipeProvider)(context, result, base) -> context.fenceGateBuilder(result, Ingredient.of(base)))
            .put(Variant.SIGN, (ModFamilyRecipeProvider)(context, result, base) -> context.signBuilder(result, Ingredient.of(base)))
            .put(Variant.SLAB, (ModFamilyRecipeProvider)(context, result, base) -> context.slabBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.STAIRS, (ModFamilyRecipeProvider)(context, result, base) -> context.stairBuilder(result, Ingredient.of(base)))
            .put(Variant.PRESSURE_PLATE, (ModFamilyRecipeProvider)(context, result, base) -> context.pressurePlateBuilder(RecipeCategory.REDSTONE, result, Ingredient.of(base)))
            .put(Variant.POLISHED, (ModFamilyRecipeProvider)(context, result, base) -> context.polishedBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.TRAPDOOR, (ModFamilyRecipeProvider)(context, result, base) -> context.trapdoorBuilder(result, Ingredient.of(base)))
            .put(Variant.WALL, (ModFamilyRecipeProvider)(context, result, base) -> context.wallBuilder(RecipeCategory.DECORATIONS, result, Ingredient.of(base)))
            .build();

    @Override
    protected void generateRecipes(final BlockFamily family, final FeatureFlagSet flagSet) {
        family.getVariants().forEach((variant, result) -> {
            if (result.requiredFeatures().isSubsetOf(flagSet)) {
                ModFamilyRecipeProvider recipeFunction = (ModFamilyRecipeProvider)SHAPE_BUILDERS.get(variant);
                ItemLike base = this.getBaseBlockForCrafting(family, variant);
                if (recipeFunction != null) {
                    RecipeBuilder builder = recipeFunction.create(this, result, base);
                    family.getRecipeGroupPrefix().ifPresent(prefix -> builder.group(prefix + (variant == Variant.CUT ? "" : "_" + variant.getRecipeGroup())));
                    builder.unlockedBy((String)family.getRecipeUnlockedBy().orElseGet(() -> getHasName(base)), this.has(base));
                    builder.save(this.output);
                }

                if (variant == Variant.CRACKED) {
                    this.smeltingResultFromBase(result, base);
                }
                if (family.shouldGenerateStonecutterRecipe()) {
                    if (variant == Variant.SLAB) {
                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 2);
                    }
                    else if (variant == Variant.WALL || variant ==Variant.STAIRS || variant == Variant.CUT || variant == Variant.BRICKS || variant == Variant.CHISELED || variant == Variant.POLISHED || variant == Variant.COBBLED || variant == Variant.MOSAIC || variant == Variant.TILES) {
                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base);
                    }
                }
            }
        });
    }

    protected void button(ItemLike result, ItemLike base) {
        this.buttonBuilder(result, Ingredient.of(base)).unlockedBy(getHasName(base), this.has(base)).save(this.output);
    }

    protected void stairs(ItemLike result, ItemLike base) {
        this.stairBuilder(result, Ingredient.of(base)).unlockedBy(getHasName(base), this.has(base)).save(this.output);
    }

    protected void buildRecipes() {

        generateForEnabledBlockFamilies(FeatureFlagSet.of(FeatureFlags.VANILLA));

        //Granite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_GRANITE_WALL.item().get(), Blocks.GRANITE);

        //Diorite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_DIORITE_WALL.item().get(), Blocks.DIORITE);

        //Andesite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_ANDESITE_WALL.item().get(), Blocks.ANDESITE);

        //Sandstone Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_SANDSTONE_STAIRS.item().get(), Blocks.SANDSTONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_SANDSTONE_WALL.item().get(), Blocks.SANDSTONE);

        //Red Sandstone Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_RED_SANDSTONE_STAIRS.item().get(), Blocks.RED_SANDSTONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_RED_SANDSTONE_WALL.item().get(), Blocks.RED_SANDSTONE);

        //Quartz Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZ_BRICK_SLAB.item().get(), Blocks.QUARTZ_BLOCK, 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZ_BRICK_STAIRS.item().get(), Blocks.QUARTZ_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZ_BRICK_WALL.item().get(), Blocks.QUARTZ_BLOCK);

        //Malachite Set
        List<ItemLike> malachiteOres = List.of(ModBlocks.MALACHITE_ORE.item().get(), ModBlocks.DEEPSLATE_MALACHITE_ORE.item().get());
        oreSmelting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(),
                1.0F, 200, "malachite");
        oreBlasting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(),
                1.0F, 100, "malachite");
        smeltingResultFromBase(Items.COPPER_NUGGET, ModItems.MALACHITE.get());
        oneToOneConversionRecipe(Items.CYAN_DYE, ModItems.MALACHITE.get(), "malachite");
    }

    @Override
    protected void generateForEnabledBlockFamilies(FeatureFlagSet enabledFeatures) {
        winterstern.stonewall.init.ModBlockFamilies.getAllFamilies()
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
