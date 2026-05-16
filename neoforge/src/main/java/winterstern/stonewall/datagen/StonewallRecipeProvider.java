package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class StonewallRecipeProvider extends RecipeProvider {
    protected StonewallRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    protected void button(ItemLike result, ItemLike base) {
        this.buttonBuilder(result, Ingredient.of(base)).unlockedBy(getHasName(base), this.has(base)).save(this.output);
    }

    protected void stairs(ItemLike result, ItemLike base) {
        this.stairBuilder(result, Ingredient.of(base)).unlockedBy(getHasName(base), this.has(base)).save(this.output);
    }

    @Override
    protected void buildRecipes() {

        //Stone Set
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_WALL.item().get(), Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_WALL.item().get(), Blocks.STONE);
        stairs(ModBlocks.SMOOTH_STONE_STAIRS.item().get(), Blocks.SMOOTH_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_STAIRS.item().get(), Blocks.SMOOTH_STONE);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_WALL.item().get(), Blocks.SMOOTH_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_WALL.item().get(), Blocks.SMOOTH_STONE);
        button(ModBlocks.SMOOTH_STONE_BUTTON.item().get(), Blocks.SMOOTH_STONE);
        pressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.item().get(), Blocks.SMOOTH_STONE);

        //Deepslate Set
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_SLAB.item().get(), Blocks.DEEPSLATE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_SLAB.item().get(), Blocks.DEEPSLATE, 2);
        stairs(ModBlocks.DEEPSLATE_STAIRS.item().get(), Blocks.DEEPSLATE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_STAIRS.item().get(), Blocks.DEEPSLATE);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_WALL.item().get(), Blocks.DEEPSLATE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_WALL.item().get(), Blocks.DEEPSLATE);
        button(ModBlocks.POLISHED_DEEPSLATE_BUTTON.item().get(), Blocks.POLISHED_DEEPSLATE);
        pressurePlate(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.item().get(), Blocks.POLISHED_DEEPSLATE);

        //Malachite Set
        List<ItemLike> malachiteOres = List.of(ModBlocks.MALACHITE_ORE.item().get(), ModBlocks.MALACHITE_DEEPSLATE_ORE.item().get());
        oreSmelting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(),
                1.0F, 200, "malachite");
        oreBlasting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(),
                1.0F, 100, "malachite");

        twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BLOCK.item().get(), ModItems.MALACHITE.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_WALL.item().get(), ModBlocks.MALACHITE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_WALL.item().get(), ModBlocks.MALACHITE_BLOCK.item().get());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_SLAB.item().get(), ModBlocks.MALACHITE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_SLAB.item().get(), ModBlocks.MALACHITE_BLOCK.item().get(), 2);
        stairs(ModBlocks.MAlACHITE_STAIRS.item().get(), ModBlocks.MALACHITE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAlACHITE_STAIRS.item().get(), ModBlocks.MALACHITE_BLOCK.item().get());


    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider provider, @NonNull RecipeOutput recipeOutput) {
            return new StonewallRecipeProvider(provider, recipeOutput);
        }

        @Override
        public @NonNull String getName() {
            return Constants.MOD_ID + " Recipes";
        }
    }
}
