package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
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

        //Gilded Blackstone Set

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_BLACKSTONE_SLAB.item().get(), Blocks.GILDED_BLACKSTONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_BLACKSTONE_SLAB.item().get(),  Blocks.GILDED_BLACKSTONE, 2);
        stairs(ModBlocks.GILDED_BLACKSTONE_STAIRS.item().get(), Blocks.GILDED_BLACKSTONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_BLACKSTONE_STAIRS.item().get(),  Blocks.GILDED_BLACKSTONE);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_BLACKSTONE_WALL.item().get(), Blocks.GILDED_BLACKSTONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_BLACKSTONE_WALL.item().get(),  Blocks.GILDED_BLACKSTONE);

        //Tuff Set
        button(ModBlocks.POLISHED_TUFF_BUTTON.item().get(), Blocks.POLISHED_TUFF);
        pressurePlate(ModBlocks.POLISHED_TUFF_PRESSURE_PLATE.item().get(), Blocks.POLISHED_TUFF);

        //Granite Set
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_GRANITE_WALL.item().get(), Blocks.POLISHED_GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_GRANITE_WALL.item().get(), Blocks.POLISHED_GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_GRANITE_WALL.item().get(), Blocks.GRANITE);
        button(ModBlocks.POLISHED_GRANITE_BUTTON.item().get(), Blocks.POLISHED_GRANITE);
        pressurePlate(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE.item().get(), Blocks.POLISHED_GRANITE);

        //Diorite Set
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_DIORITE_WALL.item().get(), Blocks.POLISHED_DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_DIORITE_WALL.item().get(), Blocks.POLISHED_DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_DIORITE_WALL.item().get(), Blocks.DIORITE);
        button(ModBlocks.POLISHED_DIORITE_BUTTON.item().get(), Blocks.POLISHED_DIORITE);
        pressurePlate(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE.item().get(), Blocks.POLISHED_DIORITE);

        //Andesite Set
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_ANDESITE_WALL.item().get(), Blocks.POLISHED_ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_ANDESITE_WALL.item().get(), Blocks.POLISHED_ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POlISHED_ANDESITE_WALL.item().get(), Blocks.ANDESITE);
        button(ModBlocks.POLISHED_ANDESITE_BUTTON.item().get(), Blocks.POLISHED_ANDESITE);
        pressurePlate(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.item().get(), Blocks.POLISHED_ANDESITE);

        //Dripstone Set
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SLAB.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SLAB.item().get(), Blocks.DRIPSTONE_BLOCK, 2);
        stairs(ModBlocks.DRIPSTONE_STAIRS.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_STAIRS.item().get(), Blocks.DRIPSTONE_BLOCK);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_WALL.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_WALL.item().get(), Blocks.DRIPSTONE_BLOCK);

        //Calcite Set
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_SLAB.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_SLAB.item().get(), Blocks.CALCITE, 2);
        stairs(ModBlocks.CALCITE_STAIRS.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_STAIRS.item().get(), Blocks.CALCITE);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_WALL.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_WALL.item().get(), Blocks.CALCITE);

        //End Stone Set
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_SLAB.item().get(), Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_SLAB.item().get(), Blocks.END_STONE, 2);
        stairs(ModBlocks.END_STONE_STAIRS.item().get(), Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_STAIRS.item().get(), Blocks.END_STONE);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_WALL.item().get(), Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_STONE_WALL.item().get(), Blocks.END_STONE);

        //Netherrack Set
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERRACK_SLAB.item().get(), Blocks.NETHERRACK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERRACK_SLAB.item().get(), Blocks.NETHERRACK, 2);
        stairs(ModBlocks.NETHERRACK_STAIRS.item().get(), Blocks.NETHERRACK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERRACK_STAIRS.item().get(), Blocks.NETHERRACK);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERRACK_WALL.item().get(), Blocks.NETHERRACK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERRACK_WALL.item().get(), Blocks.NETHERRACK);

        //Packed Mud Set
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_MUD_SLAB.item().get(), Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_MUD_SLAB.item().get(), Blocks.PACKED_MUD, 2);
        stairs(ModBlocks.PACKED_MUD_STAIRS.item().get(), Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_MUD_STAIRS.item().get(), Blocks.PACKED_MUD);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_MUD_WALL.item().get(), Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_MUD_WALL.item().get(), Blocks.PACKED_MUD);

        //Malachite Set
        List<ItemLike> malachiteOres = List.of(ModBlocks.MALACHITE_ORE.item().get(), ModBlocks.MALACHITE_DEEPSLATE_ORE.item().get());
        oreSmelting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(),
                1.0F, 200, "malachite");
        oreBlasting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.MALACHITE.get(),
                1.0F, 100, "malachite");
        smeltingResultFromBase(Items.COPPER_NUGGET, ModItems.MALACHITE.get());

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
        protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider provider, @NonNull RecipeOutput recipeOutput) {
            return new StonewallRecipeProvider(provider, recipeOutput);
        }

        @Override
        public @NonNull String getName() {
            return Constants.MOD_ID + " Recipes";
        }
    }
}
