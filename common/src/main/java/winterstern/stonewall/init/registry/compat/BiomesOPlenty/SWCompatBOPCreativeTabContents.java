package winterstern.stonewall.init.registry.compat.BiomesOPlenty;


import biomesoplenty.api.item.BOPItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import winterstern.stonewall.Constants;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.types.IRegistryHelper;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

public final class SWCompatBOPCreativeTabContents {
    private SWCompatBOPCreativeTabContents() {
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
    }
    static ResourceKey<CreativeModeTab> modTab(String modID, String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(modID, name));
    }

    public static final ResourceKey<CreativeModeTab> BUILDING_BLOCKS = vanillaTab("building_blocks");
    public static final ResourceKey<CreativeModeTab> COLORED_BLOCKS = vanillaTab("colored_blocks");
    public static final ResourceKey<CreativeModeTab> NATURAL_BLOCKS = vanillaTab("natural_blocks");
    public static final ResourceKey<CreativeModeTab> FUNCTIONAL_BLOCKS = vanillaTab("functional_blocks");
    public static final ResourceKey<CreativeModeTab> REDSTONE_BLOCKS = vanillaTab("redstone_blocks");
    public static final ResourceKey<CreativeModeTab> TOOLS_UTILITIES = vanillaTab("tools_and_utilities");
    public static final ResourceKey<CreativeModeTab> COMBAT = vanillaTab("combat");
    public static final ResourceKey<CreativeModeTab> FOOD_AND_DRINKS = vanillaTab("food_and_drinks");
    public static final ResourceKey<CreativeModeTab> INGREDIENTS = vanillaTab("ingredients");
    public static final ResourceKey<CreativeModeTab> SPAWN_EGGS = vanillaTab("spawn_eggs");


    public static final ResourceKey<CreativeModeTab> BIOMES_O_PLENTY = modTab(Constants.BOP_ID, "main");


    private static void addBeforeToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.BEFORE, anchor, entries);
    }
    private static void addAfterToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.AFTER, anchor, entries.reversed());
    }
    private static void addToStartOfTab(ResourceKey<CreativeModeTab> tab, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.PREPEND, () -> new ItemStack(Items.STONE), entries.reversed());
    }
    private static void addToEndOfTab(ResourceKey<CreativeModeTab> tab, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.APPEND, () -> new ItemStack(Items.STONE), entries);
    }

    public static void modifyTabs() {

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_WHITE_SANDSTONE), List.of(
                SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_WHITE_SANDSTONE_SLAB), List.of(
                SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_WALL.item(),
                SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_PRESSURE_PLATE.item(),
                SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_BUTTON.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.SMOOTH_WHITE_SANDSTONE_SLAB), List.of(
                SWCompatBOPBlocks.SMOOTH_WHITE_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(BOPItems.WHITE_SANDSTONE_WALL), List.of(
                SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.item(),
                SWCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_BRICKS.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_BRICK_STAIRS.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_BRICK_SLAB.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_BRICK_WALL.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.item(),
                SWCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_TILES.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_STAIRS.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_SLAB.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_WALL.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.item(),
                SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_ORANGE_SANDSTONE), List.of(
                SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_ORANGE_SANDSTONE_SLAB), List.of(
                SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_WALL.item(),
                SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_PRESSURE_PLATE.item(),
                SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_BUTTON.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.SMOOTH_ORANGE_SANDSTONE_SLAB), List.of(
                SWCompatBOPBlocks.SMOOTH_ORANGE_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(BOPItems.ORANGE_SANDSTONE_WALL), List.of(
                SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.item(),
                SWCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_BRICKS.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_STAIRS.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_SLAB.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_WALL.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.item(),
                SWCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_TILES.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_STAIRS.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_SLAB.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_WALL.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.item(),
                SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_BLACK_SANDSTONE), List.of(
                SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_BLACK_SANDSTONE_SLAB), List.of(
                SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_WALL.item(),
                SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_PRESSURE_PLATE.item(),
                SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_BUTTON.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.SMOOTH_BLACK_SANDSTONE_SLAB), List.of(
                SWCompatBOPBlocks.SMOOTH_BLACK_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.BLACK_SANDSTONE_WALL), List.of(
                SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.item(),
                SWCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_BRICKS.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_BRICK_STAIRS.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_BRICK_SLAB.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_BRICK_WALL.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.item(),
                SWCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_TILES.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_STAIRS.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_SLAB.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_WALL.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.item(),
                SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.BRIMSTONE), List.of(
                SWCompatBOPBlocks.BRIMSTONE_STAIRS.item(),
                SWCompatBOPBlocks.BRIMSTONE_SLAB.item(),
                SWCompatBOPBlocks.BRIMSTONE_WALL.item(),
                SWCompatBOPBlocks.SMOOTH_BRIMSTONE.item(),
                SWCompatBOPBlocks.SMOOTH_BRIMSTONE_STAIRS.item(),
                SWCompatBOPBlocks.SMOOTH_BRIMSTONE_SLAB.item(),
                SWCompatBOPBlocks.SMOOTH_BRIMSTONE_WALL.item(),
                SWCompatBOPBlocks.SMOOTH_BRIMSTONE_PRESSURE_PLATE.item(),
                SWCompatBOPBlocks.SMOOTH_BRIMSTONE_BUTTON.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CHISELED_BRIMSTONE_BRICKS), List.of(
                SWCompatBOPBlocks.BRIMSTONE_TILES.item(),
                SWCompatBOPBlocks.BRIMSTONE_TILE_STAIRS.item(),
                SWCompatBOPBlocks.BRIMSTONE_TILE_SLAB.item(),
                SWCompatBOPBlocks.BRIMSTONE_TILE_WALL.item(),
                SWCompatBOPBlocks.BRIMSTONE_TILE_FENCE.item(),
                SWCompatBOPBlocks.BRIMSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.ROSE_QUARTZ_BLOCK), List.of(
                SWCompatBOPBlocks.ROSE_QUARTZ_STAIRS.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_SLAB.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_WALL.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_STAIRS.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_SLAB.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_WALL.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_PRESSURE_PLATE.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BUTTON.item(),
                SWCompatBOPBlocks.CHISELED_ROSE_QUARTZ_BLOCK.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_STAIRS.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_SLAB.item(),
                SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_WALL.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_STAIRS.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_SLAB.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_WALL.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.item(),
                SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.item()
        ));
    }
}
