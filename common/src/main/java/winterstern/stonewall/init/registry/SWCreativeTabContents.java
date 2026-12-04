package winterstern.stonewall.init.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPCreativeTabContents;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBCreativeTabContents;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWReplacedCreativeTabContents;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSCreativeTabContents;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUCreativeTabContents;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.types.IRegistryHelper;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

public final class SWCreativeTabContents {
    private SWCreativeTabContents() {
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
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

        // Building Blocks

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.STONE_SLAB), List.of(
                SWBlocks.STONE_WALL.item()));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.STONE_BUTTON), List.of(
                SWBlocks.MOSSY_STONE.item(),
                SWBlocks.MOSSY_STONE_STAIRS.item(),
                SWBlocks.MOSSY_STONE_SLAB.item(),
                SWBlocks.MOSSY_STONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_STONE), List.of(
                SWBlocks.SMOOTH_STONE_STAIRS.item()));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_STONE_SLAB), List.of(
                SWBlocks.SMOOTH_STONE_WALL.item(),
                SWBlocks.SMOOTH_STONE_PRESSURE_PLATE.item(),
                SWBlocks.SMOOTH_STONE_BUTTON.item(),
                SWBlocks.MOSSY_SMOOTH_STONE.item(),
                SWBlocks.MOSSY_SMOOTH_STONE_STAIRS.item(),
                SWBlocks.MOSSY_SMOOTH_STONE_SLAB.item(),
                SWBlocks.MOSSY_SMOOTH_STONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.MOSSY_STONE_BRICK_WALL), List.of(
                SWBlocks.STONE_TILES.item(),
                SWBlocks.CRACKED_STONE_TILES.item(),
                SWBlocks.STONE_TILE_STAIRS.item(),
                SWBlocks.STONE_TILE_SLAB.item(),
                SWBlocks.STONE_TILE_WALL.item(),
                SWBlocks.STONE_TILE_FENCE.item(),
                SWBlocks.STONE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_STONE_TILES.item(),
                SWBlocks.MOSSY_STONE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_STONE_TILE_SLAB.item(),
                SWBlocks.MOSSY_STONE_TILE_WALL.item(),
                SWBlocks.MOSSY_STONE_TILE_FENCE.item(),
                SWBlocks.MOSSY_STONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.GRANITE_WALL), List.of(
                SWBlocks.MOSSY_GRANITE.item(),
                SWBlocks.MOSSY_GRANITE_STAIRS.item(),
                SWBlocks.MOSSY_GRANITE_SLAB.item(),
                SWBlocks.MOSSY_GRANITE_WALL.item(),
                SWBlocks.COBBLED_GRANITE.item(),
                SWBlocks.COBBLED_GRANITE_STAIRS.item(),
                SWBlocks.COBBLED_GRANITE_SLAB.item(),
                SWBlocks.COBBLED_GRANITE_WALL.item(),
                SWBlocks.MOSSY_COBBLED_GRANITE.item(),
                SWBlocks.MOSSY_COBBLED_GRANITE_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_GRANITE_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_GRANITE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_GRANITE_SLAB), List.of(
                SWBlocks.POlISHED_GRANITE_WALL.item(),
                SWBlocks.POLISHED_GRANITE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_GRANITE_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_GRANITE.item(),
                SWBlocks.MOSSY_POLISHED_GRANITE_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_GRANITE_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_GRANITE_WALL.item(),
                SWBlocks.GRANITE_BRICKS.item(),
                SWBlocks.CRACKED_GRANITE_BRICKS.item(),
                SWBlocks.GRANITE_BRICK_STAIRS.item(),
                SWBlocks.GRANITE_BRICK_SLAB.item(),
                SWBlocks.GRANITE_BRICK_WALL.item(),
                SWBlocks.MOSSY_GRANITE_BRICKS.item(),
                SWBlocks.MOSSY_GRANITE_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_GRANITE_BRICK_SLAB.item(),
                SWBlocks.MOSSY_GRANITE_BRICK_WALL.item(),
                SWBlocks.GRANITE_TILES.item(),
                SWBlocks.CRACKED_GRANITE_TILES.item(),
                SWBlocks.GRANITE_TILE_STAIRS.item(),
                SWBlocks.GRANITE_TILE_SLAB.item(),
                SWBlocks.GRANITE_TILE_WALL.item(),
                SWBlocks.GRANITE_TILE_FENCE.item(),
                SWBlocks.GRANITE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_GRANITE_TILES.item(),
                SWBlocks.MOSSY_GRANITE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_GRANITE_TILE_SLAB.item(),
                SWBlocks.MOSSY_GRANITE_TILE_WALL.item(),
                SWBlocks.MOSSY_GRANITE_TILE_FENCE.item(),
                SWBlocks.MOSSY_GRANITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DIORITE_WALL), List.of(
                SWBlocks.MOSSY_DIORITE.item(),
                SWBlocks.MOSSY_DIORITE_STAIRS.item(),
                SWBlocks.MOSSY_DIORITE_SLAB.item(),
                SWBlocks.MOSSY_DIORITE_WALL.item(),
                SWBlocks.COBBLED_DIORITE.item(),
                SWBlocks.COBBLED_DIORITE_STAIRS.item(),
                SWBlocks.COBBLED_DIORITE_SLAB.item(),
                SWBlocks.COBBLED_DIORITE_WALL.item(),
                SWBlocks.MOSSY_COBBLED_DIORITE.item(),
                SWBlocks.MOSSY_COBBLED_DIORITE_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_DIORITE_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_DIORITE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_DIORITE_SLAB), List.of(
                SWBlocks.POlISHED_DIORITE_WALL.item(),
                SWBlocks.POLISHED_DIORITE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_DIORITE_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_DIORITE.item(),
                SWBlocks.MOSSY_POLISHED_DIORITE_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_DIORITE_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_DIORITE_WALL.item(),
                SWBlocks.DIORITE_BRICKS.item(),
                SWBlocks.CRACKED_DIORITE_BRICKS.item(),
                SWBlocks.DIORITE_BRICK_STAIRS.item(),
                SWBlocks.DIORITE_BRICK_SLAB.item(),
                SWBlocks.DIORITE_BRICK_WALL.item(),
                SWBlocks.MOSSY_DIORITE_BRICKS.item(),
                SWBlocks.MOSSY_DIORITE_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_DIORITE_BRICK_SLAB.item(),
                SWBlocks.MOSSY_DIORITE_BRICK_WALL.item(),
                SWBlocks.DIORITE_TILES.item(),
                SWBlocks.CRACKED_DIORITE_TILES.item(),
                SWBlocks.DIORITE_TILE_STAIRS.item(),
                SWBlocks.DIORITE_TILE_SLAB.item(),
                SWBlocks.DIORITE_TILE_WALL.item(),
                SWBlocks.DIORITE_TILE_FENCE.item(),
                SWBlocks.DIORITE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_DIORITE_TILES.item(),
                SWBlocks.MOSSY_DIORITE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_DIORITE_TILE_SLAB.item(),
                SWBlocks.MOSSY_DIORITE_TILE_WALL.item(),
                SWBlocks.MOSSY_DIORITE_TILE_FENCE.item(),
                SWBlocks.MOSSY_DIORITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.ANDESITE_WALL), List.of(
                SWBlocks.MOSSY_ANDESITE.item(),
                SWBlocks.MOSSY_ANDESITE_STAIRS.item(),
                SWBlocks.MOSSY_ANDESITE_SLAB.item(),
                SWBlocks.MOSSY_ANDESITE_WALL.item(),
                SWBlocks.COBBLED_ANDESITE.item(),
                SWBlocks.COBBLED_ANDESITE_STAIRS.item(),
                SWBlocks.COBBLED_ANDESITE_SLAB.item(),
                SWBlocks.COBBLED_ANDESITE_WALL.item(),
                SWBlocks.MOSSY_COBBLED_ANDESITE.item(),
                SWBlocks.MOSSY_COBBLED_ANDESITE_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_ANDESITE_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_ANDESITE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_ANDESITE_SLAB), List.of(
                SWBlocks.POlISHED_ANDESITE_WALL.item(),
                SWBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_ANDESITE_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_ANDESITE.item(),
                SWBlocks.MOSSY_POLISHED_ANDESITE_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_ANDESITE_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_ANDESITE_WALL.item(),
                SWBlocks.ANDESITE_BRICKS.item(),
                SWBlocks.CRACKED_ANDESITE_BRICKS.item(),
                SWBlocks.ANDESITE_BRICK_STAIRS.item(),
                SWBlocks.ANDESITE_BRICK_SLAB.item(),
                SWBlocks.ANDESITE_BRICK_WALL.item(),
                SWBlocks.MOSSY_ANDESITE_BRICKS.item(),
                SWBlocks.MOSSY_ANDESITE_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_ANDESITE_BRICK_SLAB.item(),
                SWBlocks.MOSSY_ANDESITE_BRICK_WALL.item(),
                SWBlocks.ANDESITE_TILES.item(),
                SWBlocks.CRACKED_ANDESITE_TILES.item(),
                SWBlocks.ANDESITE_TILE_STAIRS.item(),
                SWBlocks.ANDESITE_TILE_SLAB.item(),
                SWBlocks.ANDESITE_TILE_WALL.item(),
                SWBlocks.ANDESITE_TILE_FENCE.item(),
                SWBlocks.ANDESITE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_ANDESITE_TILES.item(),
                SWBlocks.MOSSY_ANDESITE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_ANDESITE_TILE_SLAB.item(),
                SWBlocks.MOSSY_ANDESITE_TILE_WALL.item(),
                SWBlocks.MOSSY_ANDESITE_TILE_FENCE.item(),
                SWBlocks.MOSSY_ANDESITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DEEPSLATE), List.of(
                SWBlocks.DEEPSLATE_STAIRS.item(),
                SWBlocks.DEEPSLATE_SLAB.item(),
                SWBlocks.DEEPSLATE_WALL.item(),
                SWBlocks.MOSSY_DEEPSLATE.item(),
                SWBlocks.MOSSY_DEEPSLATE_STAIRS.item(),
                SWBlocks.MOSSY_DEEPSLATE_SLAB.item(),
                SWBlocks.MOSSY_DEEPSLATE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.COBBLED_DEEPSLATE_WALL), List.of(
                SWBlocks.MOSSY_COBBLED_DEEPSLATE.item(),
                SWBlocks.MOSSY_COBBLED_DEEPSLATE_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_DEEPSLATE_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_DEEPSLATE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_DEEPSLATE_WALL), List.of(
                SWBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_DEEPSLATE_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_DEEPSLATE.item(),
                SWBlocks.MOSSY_POLISHED_DEEPSLATE_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_DEEPSLATE_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_DEEPSLATE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_BRICK_WALL), List.of(
                SWBlocks.MOSSY_DEEPSLATE_BRICKS.item(),
                SWBlocks.MOSSY_DEEPSLATE_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_DEEPSLATE_BRICK_SLAB.item(),
                SWBlocks.MOSSY_DEEPSLATE_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_TILE_WALL), List.of(
                SWBlocks.DEEPSLATE_TILE_FENCE.item(),
                SWBlocks.DEEPSLATE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_DEEPSLATE_TILES.item(),
                SWBlocks.MOSSY_DEEPSLATE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_DEEPSLATE_TILE_SLAB.item(),
                SWBlocks.MOSSY_DEEPSLATE_TILE_WALL.item(),
                SWBlocks.MOSSY_DEEPSLATE_TILE_FENCE.item(),
                SWBlocks.MOSSY_DEEPSLATE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CHISELED_TUFF), List.of(
                SWBlocks.MOSSY_TUFF.item(),
                SWBlocks.MOSSY_TUFF_STAIRS.item(),
                SWBlocks.MOSSY_TUFF_SLAB.item(),
                SWBlocks.MOSSY_TUFF_WALL.item(),
                SWBlocks.COBBLED_TUFF.item(),
                SWBlocks.COBBLED_TUFF_STAIRS.item(),
                SWBlocks.COBBLED_TUFF_SLAB.item(),
                SWBlocks.COBBLED_TUFF_WALL.item(),
                SWBlocks.MOSSY_COBBLED_TUFF.item(),
                SWBlocks.MOSSY_COBBLED_TUFF_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_TUFF_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_TUFF_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_TUFF_WALL), List.of(
                SWBlocks.POLISHED_TUFF_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_TUFF_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_TUFF.item(),
                SWBlocks.MOSSY_POLISHED_TUFF_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_TUFF_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_TUFF_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CHISELED_TUFF_BRICKS), List.of(
                SWBlocks.MOSSY_TUFF_BRICKS.item(),
                SWBlocks.MOSSY_TUFF_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_TUFF_BRICK_SLAB.item(),
                SWBlocks.MOSSY_TUFF_BRICK_WALL.item(),
                SWBlocks.TUFF_TILES.item(),
                SWBlocks.CRACKED_TUFF_TILES.item(),
                SWBlocks.TUFF_TILE_STAIRS.item(),
                SWBlocks.TUFF_TILE_SLAB.item(),
                SWBlocks.TUFF_TILE_WALL.item(),
                SWBlocks.TUFF_TILE_FENCE.item(),
                SWBlocks.TUFF_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_TUFF_TILES.item(),
                SWBlocks.MOSSY_TUFF_TILE_STAIRS.item(),
                SWBlocks.MOSSY_TUFF_TILE_SLAB.item(),
                SWBlocks.MOSSY_TUFF_TILE_WALL.item(),
                SWBlocks.MOSSY_TUFF_TILE_FENCE.item(),
                SWBlocks.MOSSY_TUFF_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.BRICKS), List.of(
                () -> new ItemStack(Items.CALCITE),
                () -> new ItemStack(Items.DRIPSTONE_BLOCK)
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CALCITE), List.of(
                SWBlocks.CALCITE_STAIRS.item(),
                SWBlocks.CALCITE_SLAB.item(),
                SWBlocks.CALCITE_WALL.item(),
                SWBlocks.MOSSY_CALCITE.item(),
                SWBlocks.MOSSY_CALCITE_STAIRS.item(),
                SWBlocks.MOSSY_CALCITE_SLAB.item(),
                SWBlocks.MOSSY_CALCITE_WALL.item(),
                SWBlocks.COBBLED_CALCITE.item(),
                SWBlocks.COBBLED_CALCITE_STAIRS.item(),
                SWBlocks.COBBLED_CALCITE_SLAB.item(),
                SWBlocks.COBBLED_CALCITE_WALL.item(),
                SWBlocks.MOSSY_COBBLED_CALCITE.item(),
                SWBlocks.MOSSY_COBBLED_CALCITE_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_CALCITE_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_CALCITE_WALL.item(),
                SWBlocks.POLISHED_CALCITE.item(),
                SWBlocks.POLISHED_CALCITE_STAIRS.item(),
                SWBlocks.POLISHED_CALCITE_SLAB.item(),
                SWBlocks.POLISHED_CALCITE_WALL.item(),
                SWBlocks.POLISHED_CALCITE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_CALCITE_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_CALCITE.item(),
                SWBlocks.MOSSY_POLISHED_CALCITE_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_CALCITE_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_CALCITE_WALL.item(),
                SWBlocks.CALCITE_BRICKS.item(),
                SWBlocks.CRACKED_CALCITE_BRICKS.item(),
                SWBlocks.CALCITE_BRICK_STAIRS.item(),
                SWBlocks.CALCITE_BRICK_SLAB.item(),
                SWBlocks.CALCITE_BRICK_WALL.item(),
                SWBlocks.MOSSY_CALCITE_BRICKS.item(),
                SWBlocks.MOSSY_CALCITE_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_CALCITE_BRICK_SLAB.item(),
                SWBlocks.MOSSY_CALCITE_BRICK_WALL.item(),
                SWBlocks.CALCITE_TILES.item(),
                SWBlocks.CRACKED_CALCITE_TILES.item(),
                SWBlocks.CALCITE_TILE_STAIRS.item(),
                SWBlocks.CALCITE_TILE_SLAB.item(),
                SWBlocks.CALCITE_TILE_WALL.item(),
                SWBlocks.CALCITE_TILE_FENCE.item(),
                SWBlocks.CALCITE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_CALCITE_TILES.item(),
                SWBlocks.MOSSY_CALCITE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_CALCITE_TILE_SLAB.item(),
                SWBlocks.MOSSY_CALCITE_TILE_WALL.item(),
                SWBlocks.MOSSY_CALCITE_TILE_FENCE.item(),
                SWBlocks.MOSSY_CALCITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DRIPSTONE_BLOCK), List.of(
                SWBlocks.DRIPSTONE_STAIRS.item(),
                SWBlocks.DRIPSTONE_SLAB.item(),
                SWBlocks.DRIPSTONE_WALL.item(),
                SWBlocks.MOSSY_DRIPSTONE_BLOCK.item(),
                SWBlocks.MOSSY_DRIPSTONE_STAIRS.item(),
                SWBlocks.MOSSY_DRIPSTONE_SLAB.item(),
                SWBlocks.MOSSY_DRIPSTONE_WALL.item(),
                SWBlocks.COBBLED_DRIPSTONE.item(),
                SWBlocks.COBBLED_DRIPSTONE_STAIRS.item(),
                SWBlocks.COBBLED_DRIPSTONE_SLAB.item(),
                SWBlocks.COBBLED_DRIPSTONE_WALL.item(),
                SWBlocks.MOSSY_COBBLED_DRIPSTONE.item(),
                SWBlocks.MOSSY_COBBLED_DRIPSTONE_STAIRS.item(),
                SWBlocks.MOSSY_COBBLED_DRIPSTONE_SLAB.item(),
                SWBlocks.MOSSY_COBBLED_DRIPSTONE_WALL.item(),
                SWBlocks.POLISHED_DRIPSTONE.item(),
                SWBlocks.POLISHED_DRIPSTONE_STAIRS.item(),
                SWBlocks.POLISHED_DRIPSTONE_SLAB.item(),
                SWBlocks.POLISHED_DRIPSTONE_WALL.item(),
                SWBlocks.POLISHED_DRIPSTONE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_DRIPSTONE_BUTTON.item(),
                SWBlocks.MOSSY_POLISHED_DRIPSTONE.item(),
                SWBlocks.MOSSY_POLISHED_DRIPSTONE_STAIRS.item(),
                SWBlocks.MOSSY_POLISHED_DRIPSTONE_SLAB.item(),
                SWBlocks.MOSSY_POLISHED_DRIPSTONE_WALL.item(),
                SWBlocks.DRIPSTONE_BRICKS.item(),
                SWBlocks.CRACKED_DRIPSTONE_BRICKS.item(),
                SWBlocks.DRIPSTONE_BRICK_STAIRS.item(),
                SWBlocks.DRIPSTONE_BRICK_SLAB.item(),
                SWBlocks.DRIPSTONE_BRICK_WALL.item(),
                SWBlocks.MOSSY_DRIPSTONE_BRICKS.item(),
                SWBlocks.MOSSY_DRIPSTONE_BRICK_STAIRS.item(),
                SWBlocks.MOSSY_DRIPSTONE_BRICK_SLAB.item(),
                SWBlocks.MOSSY_DRIPSTONE_BRICK_WALL.item(),
                SWBlocks.DRIPSTONE_TILES.item(),
                SWBlocks.CRACKED_DRIPSTONE_TILES.item(),
                SWBlocks.DRIPSTONE_TILE_STAIRS.item(),
                SWBlocks.DRIPSTONE_TILE_SLAB.item(),
                SWBlocks.DRIPSTONE_TILE_WALL.item(),
                SWBlocks.DRIPSTONE_TILE_FENCE.item(),
                SWBlocks.DRIPSTONE_TILE_FENCE_GATE.item(),
                SWBlocks.MOSSY_DRIPSTONE_TILES.item(),
                SWBlocks.MOSSY_DRIPSTONE_TILE_STAIRS.item(),
                SWBlocks.MOSSY_DRIPSTONE_TILE_SLAB.item(),
                SWBlocks.MOSSY_DRIPSTONE_TILE_WALL.item(),
                SWBlocks.MOSSY_DRIPSTONE_TILE_FENCE.item(),
                SWBlocks.MOSSY_DRIPSTONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BRICKS), List.of(
                SWBlocks.BRICK_FENCE.item(),
                SWBlocks.BRICK_FENCE_GATE.item(),
                SWBlocks.PRIDE_BRICKS.item(),
                SWBlocks.PRIDE_BRICK_STAIRS.item(),
                SWBlocks.PRIDE_BRICK_SLAB.item(),
                SWBlocks.PRIDE_BRICK_WALL.item(),
                SWBlocks.PRIDE_BRICK_FENCE.item(),
                SWBlocks.PRIDE_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PACKED_MUD), List.of(
                SWBlocks.PACKED_MUD_STAIRS.item(),
                SWBlocks.PACKED_MUD_SLAB.item(),
                SWBlocks.PACKED_MUD_WALL.item(),
                SWBlocks.FIRED_MUD_BLOCK.item(),
                SWBlocks.FIRED_MUD_STAIRS.item(),
                SWBlocks.FIRED_MUD_SLAB.item(),
                SWBlocks.FIRED_MUD_WALL.item(),
                SWBlocks.FIRED_MUD_PRESSURE_PLATE.item(),
                SWBlocks.FIRED_MUD_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.MUD_BRICK_WALL), List.of(
                SWBlocks.MUD_TILES.item(),
                SWBlocks.MUD_TILE_STAIRS.item(),
                SWBlocks.MUD_TILE_SLAB.item(),
                SWBlocks.MUD_TILE_WALL.item(),
                SWBlocks.MUD_TILE_FENCE.item(),
                SWBlocks.MUD_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.RESIN_BRICKS), List.of(
                () -> new ItemStack(Items.RESIN_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RESIN_BLOCK), List.of(
                SWBlocks.RESIN_STAIRS.item(),
                SWBlocks.RESIN_STAIRS.item(),
                SWBlocks.RESIN_WALL.item(),
                SWBlocks.HARDENED_RESIN_BLOCK.item(),
                SWBlocks.HARDENED_RESIN_STAIRS.item(),
                SWBlocks.HARDENED_RESIN_SLAB.item(),
                SWBlocks.HARDENED_RESIN_WALL.item(),
                SWBlocks.HARDENED_RESIN_FENCE.item(),
                SWBlocks.HARDENED_RESIN_FENCE_GATE.item(),
                SWBlocks.HARDENED_RESIN_PRESSURE_PLATE.item(),
                SWBlocks.HARDENED_RESIN_BUTTON.item(),
                SWBlocks.HARDENED_RESIN_BRICKS.item(),
                SWBlocks.HARDENED_RESIN_BRICK_STAIRS.item(),
                SWBlocks.HARDENED_RESIN_BRICK_SLAB.item(),
                SWBlocks.HARDENED_RESIN_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RESIN_BRICK_SLAB), List.of(
                SWBlocks.RESIN_BRICK_FENCE.item(),
                SWBlocks.RESIN_BRICK_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_SANDSTONE_SLAB), List.of(
                SWBlocks.SMOOTH_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_SANDSTONE), List.of(
                SWBlocks.CUT_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_STANDSTONE_SLAB), List.of(
                SWBlocks.CUT_SANDSTONE_WALL.item(),
                SWBlocks.CUT_SANDSTONE_PRESSURE_PLATE.item(),
                SWBlocks.CUT_SANDSTONE_BUTTON.item(),
                SWBlocks.SANDSTONE_BRICKS.item(),
                SWBlocks.CRACKED_SANDSTONE_BRICKS.item(),
                SWBlocks.SANDSTONE_BRICK_STAIRS.item(),
                SWBlocks.SANDSTONE_BRICK_SLAB.item(),
                SWBlocks.SANDSTONE_BRICK_WALL.item(),
                SWBlocks.SANDSTONE_TILES.item(),
                SWBlocks.CRACKED_SANDSTONE_TILES.item(),
                SWBlocks.SANDSTONE_TILE_STAIRS.item(),
                SWBlocks.SANDSTONE_TILE_SLAB.item(),
                SWBlocks.SANDSTONE_TILE_WALL.item(),
                SWBlocks.SANDSTONE_TILE_FENCE.item(),
                SWBlocks.SANDSTONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_RED_SANDSTONE_SLAB), List.of(
                SWBlocks.SMOOTH_RED_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_RED_SANDSTONE), List.of(
                SWBlocks.CUT_RED_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_RED_SANDSTONE_SLAB), List.of(
                SWBlocks.CUT_RED_SANDSTONE_WALL.item(),
                SWBlocks.CUT_RED_SANDSTONE_PRESSURE_PLATE.item(),
                SWBlocks.CUT_RED_SANDSTONE_BUTTON.item(),
                SWBlocks.RED_SANDSTONE_BRICKS.item(),
                SWBlocks.CRACKED_RED_SANDSTONE_BRICKS.item(),
                SWBlocks.RED_SANDSTONE_BRICK_STAIRS.item(),
                SWBlocks.RED_SANDSTONE_BRICK_SLAB.item(),
                SWBlocks.RED_SANDSTONE_BRICK_WALL.item(),
                SWBlocks.RED_SANDSTONE_TILES.item(),
                SWBlocks.CRACKED_RED_SANDSTONE_TILES.item(),
                SWBlocks.RED_SANDSTONE_TILE_STAIRS.item(),
                SWBlocks.RED_SANDSTONE_TILE_SLAB.item(),
                SWBlocks.RED_SANDSTONE_TILE_WALL.item(),
                SWBlocks.RED_SANDSTONE_TILE_FENCE.item(),
                SWBlocks.RED_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.SEA_LANTERN), List.of(
                () -> new ItemStack(Items.PACKED_ICE),
                () -> new ItemStack(Items.BLUE_ICE),
                () -> new ItemStack(Items.SNOW_BLOCK)
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PACKED_ICE), List.of(
                SWBlocks.PACKED_ICE_STAIRS.item(),
                SWBlocks.PACKED_ICE_SLAB.item(),
                SWBlocks.PACKED_ICE_WALL.item(),
                SWBlocks.CUT_PACKED_ICE.item(),
                SWBlocks.CUT_PACKED_ICE_STAIRS.item(),
                SWBlocks.CUT_PACKED_ICE_SLAB.item(),
                SWBlocks.CUT_PACKED_ICE_WALL.item(),
                SWBlocks.PACKED_ICE_BRICKS.item(),
                SWBlocks.PACKED_ICE_BRICK_STAIRS.item(),
                SWBlocks.PACKED_ICE_BRICK_SLAB.item(),
                SWBlocks.PACKED_ICE_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BLUE_ICE), List.of(
                SWBlocks.BLUE_ICE_STAIRS.item(),
                SWBlocks.BLUE_ICE_SLAB.item(),
                SWBlocks.BLUE_ICE_WALL.item(),
                SWBlocks.CUT_BLUE_ICE.item(),
                SWBlocks.CUT_BLUE_ICE_STAIRS.item(),
                SWBlocks.CUT_BLUE_ICE_SLAB.item(),
                SWBlocks.CUT_BLUE_ICE_WALL.item(),
                SWBlocks.BLUE_ICE_BRICKS.item(),
                SWBlocks.BLUE_ICE_BRICK_STAIRS.item(),
                SWBlocks.BLUE_ICE_BRICK_SLAB.item(),
                SWBlocks.BLUE_ICE_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SNOW_BLOCK), List.of(
                SWBlocks.SNOW_STAIRS.item(),
                SWBlocks.SNOW_SLAB.item(),
                SWBlocks.SNOW_WALL.item(),
                SWBlocks.PACKED_SNOW.item(),
                SWBlocks.PACKED_SNOW_STAIRS.item(),
                SWBlocks.PACKED_SNOW_SLAB.item(),
                SWBlocks.PACKED_SNOW_WALL.item(),
                SWBlocks.CUT_PACKED_SNOW.item(),
                SWBlocks.CUT_PACKED_SNOW_STAIRS.item(),
                SWBlocks.CUT_PACKED_SNOW_SLAB.item(),
                SWBlocks.CUT_PACKED_SNOW_WALL.item(),
                SWBlocks.PACKED_SNOW_BRICKS.item(),
                SWBlocks.PACKED_SNOW_BRICK_STAIRS.item(),
                SWBlocks.PACKED_SNOW_BRICK_SLAB.item(),
                SWBlocks.PACKED_SNOW_BRICK_WALL.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PRISMARINE_WALL), List.of(
                SWBlocks.POLISHED_PRISMARINE.item(),
                SWBlocks.POLISHED_PRISMARINE_STAIRS.item(),
                SWBlocks.POLISHED_PRISMARINE_SLAB.item(),
                SWBlocks.POLISHED_PRISMARINE_WALL.item(),
                SWBlocks.POLISHED_PRISMARINE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_PRISMARINE_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PRISMARINE_BRICK_SLAB), List.of(
                SWBlocks.PRISMARINE_BRICK_WALL.item(),
                SWBlocks.PRISMARINE_TILES.item(),
                SWBlocks.CRACKED_PRISMARINE_TILES.item(),
                SWBlocks.PRISMARINE_TILE_STAIRS.item(),
                SWBlocks.PRISMARINE_TILE_SLAB.item(),
                SWBlocks.PRISMARINE_TILE_WALL.item(),
                SWBlocks.PRISMARINE_TILE_FENCE.item(),
                SWBlocks.PRISMARINE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DARK_PRISMARINE_SLAB), List.of(
                SWBlocks.DARK_PRISMARINE_WALL.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.AFTER, () -> new ItemStack(Items.NETHERRACK), List.of(
                () -> new ItemStack(Items.GLOWSTONE),
                () -> new ItemStack(Items.MAGMA_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.NETHERRACK), List.of(
                SWBlocks.NETHERRACK_STAIRS.item(),
                SWBlocks.NETHERRACK_SLAB.item(),
                SWBlocks.NETHERRACK_WALL.item(),
                SWBlocks.POLISHED_NETHERRACK.item(),
                SWBlocks.POLISHED_NETHERRACK_STAIRS.item(),
                SWBlocks.POLISHED_NETHERRACK_SLAB.item(),
                SWBlocks.POLISHED_NETHERRACK_WALL.item(),
                SWBlocks.POLISHED_NETHERRACK_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_NETHERRACK_BUTTON.item(),
                SWBlocks.NETHERRACK_BRICKS.item(),
                SWBlocks.NETHERRACK_BRICK_STAIRS.item(),
                SWBlocks.NETHERRACK_BRICK_SLAB.item(),
                SWBlocks.NETHERRACK_BRICK_WALL.item(),
                SWBlocks.NETHERRACK_TILES.item(),
                SWBlocks.NETHERRACK_TILE_STAIRS.item(),
                SWBlocks.NETHERRACK_TILE_SLAB.item(),
                SWBlocks.NETHERRACK_TILE_WALL.item(),
                SWBlocks.NETHERRACK_TILE_FENCE.item(),
                SWBlocks.NETHERRACK_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.MAGMA_BLOCK), List.of(
                SWBlocks.MAGMA_STAIRS.item(),
                SWBlocks.MAGMA_SLAB.item(),
                SWBlocks.MAGMA_WALL.item(),
                SWBlocks.POLISHED_MAGMA_BLOCK.item(),
                SWBlocks.POLISHED_MAGMA_STAIRS.item(),
                SWBlocks.POLISHED_MAGMA_SLAB.item(),
                SWBlocks.POLISHED_MAGMA_WALL.item(),
                SWBlocks.MAGMA_BRICKS.item(),
                SWBlocks.MAGMA_BRICK_STAIRS.item(),
                SWBlocks.MAGMA_BRICK_SLAB.item(),
                SWBlocks.MAGMA_BRICK_WALL.item(),
                SWBlocks.MAGMA_TILES.item(),
                SWBlocks.MAGMA_TILE_STAIRS.item(),
                SWBlocks.MAGMA_TILE_SLAB.item(),
                SWBlocks.MAGMA_TILE_WALL.item(),
                SWBlocks.MAGMA_TILE_FENCE.item(),
                SWBlocks.MAGMA_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.GLOWSTONE), List.of(
                SWBlocks.GLOWSTONE_STAIRS.item(),
                SWBlocks.GLOWSTONE_SLAB.item(),
                SWBlocks.GLOWSTONE_WALL.item(),
                SWBlocks.POLISHED_GLOWSTONE.item(),
                SWBlocks.POLISHED_GLOWSTONE_STAIRS.item(),
                SWBlocks.POLISHED_GLOWSTONE_SLAB.item(),
                SWBlocks.POLISHED_GLOWSTONE_WALL.item(),
                SWBlocks.POLISHED_GLOWSTONE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_GLOWSTONE_BUTTON.item(),
                SWBlocks.GLOWSTONE_BRICKS.item(),
                SWBlocks.GLOWSTONE_BRICK_STAIRS.item(),
                SWBlocks.GLOWSTONE_BRICK_SLAB.item(),
                SWBlocks.GLOWSTONE_BRICK_WALL.item(),
                SWBlocks.GLOWSTONE_TILES.item(),
                SWBlocks.GLOWSTONE_TILE_STAIRS.item(),
                SWBlocks.GLOWSTONE_TILE_SLAB.item(),
                SWBlocks.GLOWSTONE_TILE_WALL.item(),
                SWBlocks.GLOWSTONE_TILE_FENCE.item(),
                SWBlocks.GLOWSTONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.NETHER_BRICK_FENCE), List.of(
                SWBlocks.NETHER_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RED_NETHER_BRICK_WALL), List.of(
                SWBlocks.RED_NETHER_BRICK_FENCE.item(),
                SWBlocks.RED_NETHER_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BASALT), List.of(
                SWBlocks.BASALT_STAIRS.item(),
                SWBlocks.BASALT_SLAB.item(),
                SWBlocks.BASALT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_BASALT), List.of(
                SWBlocks.SMOOTH_BASALT_STAIRS.item(),
                SWBlocks.SMOOTH_BASALT_SLAB.item(),
                SWBlocks.SMOOTH_BASALT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_BASALT), List.of(
                SWBlocks.POLISHED_BASALT_STAIRS.item(),
                SWBlocks.POLISHED_BASALT_SLAB.item(),
                SWBlocks.POLISHED_BASALT_WALL.item(),
                SWBlocks.POLISHED_BASALT_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_BASALT_BUTTON.item(),
                SWBlocks.BASALT_BRICKS.item(),
                SWBlocks.CRACKED_BASALT_BRICKS.item(),
                SWBlocks.BASALT_BRICK_STAIRS.item(),
                SWBlocks.BASALT_BRICK_SLAB.item(),
                SWBlocks.BASALT_BRICK_WALL.item(),
                SWBlocks.BASALT_TILES.item(),
                SWBlocks.CRACKED_BASALT_TILES.item(),
                SWBlocks.BASALT_TILE_STAIRS.item(),
                SWBlocks.BASALT_TILE_SLAB.item(),
                SWBlocks.BASALT_TILE_WALL.item(),
                SWBlocks.BASALT_TILE_FENCE.item(),
                SWBlocks.BASALT_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.GILDED_BLACKSTONE), List.of(
                SWBlocks.GILDED_BLACKSTONE_STAIRS.item(),
                SWBlocks.GILDED_BLACKSTONE_SLAB.item(),
                SWBlocks.GILDED_BLACKSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_BLACKSTONE_BUTTON), List.of(
                SWBlocks.CHISELED_POLISHED_GILDED_BLACKSTONE.item(),
                SWBlocks.POLISHED_GILDED_BLACKSTONE.item(),
                SWBlocks.POLISHED_GILDED_BLACKSTONE_STAIRS.item(),
                SWBlocks.POLISHED_GILDED_BLACKSTONE_SLAB.item(),
                SWBlocks.POLISHED_GILDED_BLACKSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_BLACKSTONE_BRICK_WALL), List.of(
                SWBlocks.GILDED_BLACKSTONE_BRICKS.item(),
                SWBlocks.GILDED_BLACKSTONE_BRICK_STAIRS.item(),
                SWBlocks.GILDED_BLACKSTONE_BRICK_SLAB.item(),
                SWBlocks.GILDED_BLACKSTONE_BRICK_WALL.item(),
                SWBlocks.BLACKSTONE_TILES.item(),
                SWBlocks.CRACKED_BLACKSTONE_TILES.item(),
                SWBlocks.BLACKSTONE_TILE_STAIRS.item(),
                SWBlocks.BLACKSTONE_TILE_SLAB.item(),
                SWBlocks.BLACKSTONE_TILE_WALL.item(),
                SWBlocks.BLACKSTONE_TILE_FENCE.item(),
                SWBlocks.BLACKSTONE_TILE_FENCE_GATE.item(),
                SWBlocks.GILDED_BLACKSTONE_TILES.item(),
                SWBlocks.GILDED_BLACKSTONE_TILE_STAIRS.item(),
                SWBlocks.GILDED_BLACKSTONE_TILE_SLAB.item(),
                SWBlocks.GILDED_BLACKSTONE_TILE_WALL.item(),
                SWBlocks.GILDED_BLACKSTONE_TILE_FENCE.item(),
                SWBlocks.GILDED_BLACKSTONE_TILE_FENCE_GATE.item()
        ));
        addBeforeToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.END_STONE), List.of(
                SWBlocks.SOUL_SANDSTONE.item(),
                SWBlocks.SOUL_SANDSTONE_STAIRS.item(),
                SWBlocks.SOUL_SANDSTONE_SLAB.item(),
                SWBlocks.SOUL_SANDSTONE_WALL.item(),
                SWBlocks.CHISELED_SOUL_SANDSTONE.item(),
                SWBlocks.SMOOTH_SOUL_SANDSTONE.item(),
                SWBlocks.SMOOTH_SOUL_SANDSTONE_STAIRS.item(),
                SWBlocks.SMOOTH_SOUL_SANDSTONE_SLAB.item(),
                SWBlocks.SMOOTH_SOUL_SANDSTONE_WALL.item(),
                SWBlocks.CUT_SOUL_SANDSTONE.item(),
                SWBlocks.CUT_SOUL_SANDSTONE_STAIRS.item(),
                SWBlocks.CUT_SOUL_SANDSTONE_SLAB.item(),
                SWBlocks.CUT_SOUL_SANDSTONE_WALL.item(),
                SWBlocks.CUT_SOUL_SANDSTONE_PRESSURE_PLATE.item(),
                SWBlocks.CUT_SOUL_SANDSTONE_BUTTON.item(),
                SWBlocks.SOUL_SANDSTONE_BRICKS.item(),
                SWBlocks.CRACKED_SOUL_SANDSTONE_BRICKS.item(),
                SWBlocks.SOUL_SANDSTONE_BRICK_STAIRS.item(),
                SWBlocks.SOUL_SANDSTONE_BRICK_SLAB.item(),
                SWBlocks.SOUL_SANDSTONE_BRICK_WALL.item(),
                SWBlocks.SOUL_SANDSTONE_TILES.item(),
                SWBlocks.CRACKED_SOUL_SANDSTONE_TILES.item(),
                SWBlocks.SOUL_SANDSTONE_TILE_STAIRS.item(),
                SWBlocks.SOUL_SANDSTONE_TILE_SLAB.item(),
                SWBlocks.SOUL_SANDSTONE_TILE_WALL.item(),
                SWBlocks.SOUL_SANDSTONE_TILE_FENCE.item(),
                SWBlocks.SOUL_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.END_STONE), List.of(
                () -> new ItemStack(Items.OBSIDIAN),
                () -> new ItemStack(Items.CRYING_OBSIDIAN)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.OBSIDIAN), List.of(
                SWBlocks.OBSIDIAN_STAIRS.item(),
                SWBlocks.OBSIDIAN_SLAB.item(),
                SWBlocks.OBSIDIAN_WALL.item(),
                SWBlocks.POLISHED_OBSIDIAN.item(),
                SWBlocks.POLISHED_OBSIDIAN_STAIRS.item(),
                SWBlocks.POLISHED_OBSIDIAN_SLAB.item(),
                SWBlocks.POLISHED_OBSIDIAN_WALL.item(),
                SWBlocks.POLISHED_OBSIDIAN_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_OBSIDIAN_BUTTON.item(),
                SWBlocks.OBSIDIAN_BRICKS.item(),
                SWBlocks.OBSIDIAN_BRICK_STAIRS.item(),
                SWBlocks.OBSIDIAN_BRICK_SLAB.item(),
                SWBlocks.OBSIDIAN_BRICK_WALL.item(),
                SWBlocks.OBSIDIAN_TILES.item(),
                SWBlocks.OBSIDIAN_TILE_STAIRS.item(),
                SWBlocks.OBSIDIAN_TILE_SLAB.item(),
                SWBlocks.OBSIDIAN_TILE_WALL.item(),
                SWBlocks.OBSIDIAN_TILE_FENCE.item(),
                SWBlocks.OBSIDIAN_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CRYING_OBSIDIAN), List.of(
                SWBlocks.CRYING_OBSIDIAN_STAIRS.item(),
                SWBlocks.CRYING_OBSIDIAN_SLAB.item(),
                SWBlocks.CRYING_OBSIDIAN_WALL.item(),
                SWBlocks.POLISHED_CRYING_OBSIDIAN.item(),
                SWBlocks.POLISHED_CRYING_OBSIDIAN_STAIRS.item(),
                SWBlocks.POLISHED_CRYING_OBSIDIAN_SLAB.item(),
                SWBlocks.POLISHED_CRYING_OBSIDIAN_WALL.item(),
                SWBlocks.CRYING_OBSIDIAN_BRICKS.item(),
                SWBlocks.CRYING_OBSIDIAN_BRICK_STAIRS.item(),
                SWBlocks.CRYING_OBSIDIAN_BRICK_SLAB.item(),
                SWBlocks.CRYING_OBSIDIAN_BRICK_WALL.item(),
                SWBlocks.CRYING_OBSIDIAN_TILES.item(),
                SWBlocks.CRYING_OBSIDIAN_TILE_STAIRS.item(),
                SWBlocks.CRYING_OBSIDIAN_TILE_SLAB.item(),
                SWBlocks.CRYING_OBSIDIAN_TILE_WALL.item(),
                SWBlocks.CRYING_OBSIDIAN_TILE_FENCE.item(),
                SWBlocks.CRYING_OBSIDIAN_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.END_STONE), List.of(
                SWBlocks.END_STONE_STAIRS.item(),
                SWBlocks.END_STONE_SLAB.item(),
                SWBlocks.END_STONE_WALL.item(),
                SWBlocks.SMOOTH_END_STONE.item(),
                SWBlocks.SMOOTH_END_STONE_STAIRS.item(),
                SWBlocks.SMOOTH_END_STONE_SLAB.item(),
                SWBlocks.SMOOTH_END_STONE_WALL.item(),
                SWBlocks.SMOOTH_END_STONE_PRESSURE_PLATE.item(),
                SWBlocks.SMOOTH_END_STONE_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.END_STONE_BRICK_WALL), List.of(
                SWBlocks.END_STONE_TILES.item(),
                SWBlocks.CRACKED_END_STONE_TILES.item(),
                SWBlocks.END_STONE_TILE_STAIRS.item(),
                SWBlocks.END_STONE_TILE_SLAB.item(),
                SWBlocks.END_STONE_TILE_WALL.item(),
                SWBlocks.END_STONE_TILE_FENCE.item(),
                SWBlocks.END_STONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PURPUR_SLAB), List.of(
                SWBlocks.PURPUR_WALL.item(),
                SWBlocks.PURPUR_FENCE.item(),
                SWBlocks.PURPUR_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.COAL_BLOCK), List.of(
                () -> new ItemStack(Items.BONE_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BONE_BLOCK), List.of(
                SWBlocks.BONE_STAIRS.item(),
                SWBlocks.BONE_SLAB.item(),
                SWBlocks.BONE_WALL.item(),
                SWBlocks.BONE_BRICKS.item(),
                SWBlocks.BONE_BRICK_STAIRS.item(),
                SWBlocks.BONE_BRICK_SLAB.item(),
                SWBlocks.BONE_BRICK_WALL.item(),
                SWBlocks.BONE_FENCE.item(),
                SWBlocks.BONE_FENCE_GATE.item(),
                SWBlocks.BONE_MOSAIC.item(),
                SWBlocks.BONE_MOSAIC_STAIRS.item(),
                SWBlocks.BONE_MOSAIC_SLAB.item(),
                SWBlocks.BONE_MOSAIC_WALL.item(),
                SWBlocks.BONE_MOSAIC_PRESSURE_PLATE.item(),
                SWBlocks.BONE_MOSAIC_BUTTON.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.COAL_BLOCK), List.of(
                SWBlocks.COAL_STAIRS.item(),
                SWBlocks.COAL_SLAB.item(),
                SWBlocks.COAL_WALL.item(),
                SWBlocks.POLISHED_COAL_BLOCK.item(),
                SWBlocks.POLISHED_COAL_STAIRS.item(),
                SWBlocks.POLISHED_COAL_SLAB.item(),
                SWBlocks.POLISHED_COAL_WALL.item(),
                SWBlocks.POLISHED_COAL_FENCE.item(),
                SWBlocks.POLISHED_COAL_FENCE_GATE.item(),
                SWBlocks.POLISHED_COAL_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_COAL_BUTTON.item(),
                SWBlocks.CHISELED_COAL_BLOCK.item(),
                SWBlocks.POLISHED_COAL_BRICKS.item(),
                SWBlocks.POLISHED_COAL_BRICK_STAIRS.item(),
                SWBlocks.POLISHED_COAL_BRICK_SLAB.item(),
                SWBlocks.POLISHED_COAL_BRICK_WALL.item(),
                SWBlocks.COAL_ADORNED_BRICKS.item(),
                SWBlocks.COAL_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.COAL_ADORNED_BRICK_SLAB.item(),
                SWBlocks.COAL_ADORNED_BRICK_WALL.item(),
                SWBlocks.COAL_ADORNED_BRICK_FENCE.item(),
                SWBlocks.COAL_ADORNED_BRICK_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.IRON_BLOCK), List.of(
                () -> new ItemStack(Items.RAW_IRON_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RAW_IRON_BLOCK), List.of(
                SWBlocks.RAW_IRON_STAIRS.item(),
                SWBlocks.RAW_IRON_SLAB.item(),
                SWBlocks.RAW_IRON_WALL.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.GOLD_BLOCK), List.of(
                () -> new ItemStack(Items.RAW_GOLD_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RAW_GOLD_BLOCK), List.of(
                SWBlocks.RAW_GOLD_STAIRS.item(),
                SWBlocks.RAW_GOLD_SLAB.item(),
                SWBlocks.RAW_GOLD_WALL.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.REDSTONE_BLOCK), List.of(
                SWBlocks.REDSTONE_STAIRS.item(),
                SWBlocks.REDSTONE_SLAB.item(),
                SWBlocks.REDSTONE_WALL.item(),
                SWBlocks.POLISHED_REDSTONE_BLOCK.item(),
                SWBlocks.POLISHED_REDSTONE_STAIRS.item(),
                SWBlocks.POLISHED_REDSTONE_SLAB.item(),
                SWBlocks.POLISHED_REDSTONE_WALL.item(),
                SWBlocks.POLISHED_REDSTONE_FENCE.item(),
                SWBlocks.POLISHED_REDSTONE_FENCE_GATE.item(),
                SWBlocks.POLISHED_REDSTONE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_REDSTONE_BUTTON.item(),
                SWBlocks.CHISELED_REDSTONE_BLOCK.item(),
                SWBlocks.POLISHED_REDSTONE_BRICKS.item(),
                SWBlocks.POLISHED_REDSTONE_BRICK_STAIRS.item(),
                SWBlocks.POLISHED_REDSTONE_BRICK_SLAB.item(),
                SWBlocks.POLISHED_REDSTONE_BRICK_WALL.item(),
                SWBlocks.REDSTONE_ADORNED_BRICKS.item(),
                SWBlocks.REDSTONE_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.REDSTONE_ADORNED_BRICK_SLAB.item(),
                SWBlocks.REDSTONE_ADORNED_BRICK_WALL.item(),
                SWBlocks.REDSTONE_ADORNED_BRICK_FENCE.item(),
                SWBlocks.REDSTONE_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.EMERALD_BLOCK), List.of(
                SWBlocks.RAW_EMERALD.item(),
                SWBlocks.RAW_EMERALD_STAIRS.item(),
                SWBlocks.RAW_EMERALD_SLAB.item(),
                SWBlocks.RAW_EMERALD_WALL.item(),
                SWBlocks.POLISHED_EMERALD.item(),
                SWBlocks.POLISHED_EMERALD_STAIRS.item(),
                SWBlocks.POLISHED_EMERALD_SLAB.item(),
                SWBlocks.POLISHED_EMERALD_WALL.item(),
                SWBlocks.POLISHED_EMERALD_FENCE.item(),
                SWBlocks.POLISHED_EMERALD_FENCE_GATE.item(),
                SWBlocks.POLISHED_EMERALD_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_EMERALD_BUTTON.item(),
                SWBlocks.CHISELED_EMERALD.item(),
                SWBlocks.POLISHED_EMERALD_BRICKS.item(),
                SWBlocks.POLISHED_EMERALD_BRICK_STAIRS.item(),
                SWBlocks.POLISHED_EMERALD_BRICK_SLAB.item(),
                SWBlocks.POLISHED_EMERALD_BRICK_WALL.item(),
                SWBlocks.EMERALD_ADORNED_BRICKS.item(),
                SWBlocks.EMERALD_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.EMERALD_ADORNED_BRICK_SLAB.item(),
                SWBlocks.EMERALD_ADORNED_BRICK_WALL.item(),
                SWBlocks.EMERALD_ADORNED_BRICK_FENCE.item(),
                SWBlocks.EMERALD_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.LAPIS_BLOCK), List.of(
                SWBlocks.LAPIS_STAIRS.item(),
                SWBlocks.LAPIS_SLAB.item(),
                SWBlocks.LAPIS_WALL.item(),
                SWBlocks.LAPIS_FENCE.item(),
                SWBlocks.LAPIS_FENCE_GATE.item(),
                SWBlocks.LAPIS_PRESSURE_PLATE.item(),
                SWBlocks.LAPIS_BUTTON.item(),
                SWBlocks.CHISELED_LAPIS_BLOCK.item(),
                SWBlocks.LAPIS_BRICKS.item(),
                SWBlocks.LAPIS_BRICK_STAIRS.item(),
                SWBlocks.LAPIS_BRICK_SLAB.item(),
                SWBlocks.LAPIS_BRICK_WALL.item(),
                SWBlocks.LAPIS_ADORNED_BRICKS.item(),
                SWBlocks.LAPIS_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.LAPIS_ADORNED_BRICK_SLAB.item(),
                SWBlocks.LAPIS_ADORNED_BRICK_WALL.item(),
                SWBlocks.LAPIS_ADORNED_BRICK_FENCE.item(),
                SWBlocks.LAPIS_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addBeforeToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DIAMOND_BLOCK), List.of(
                SWBlocks.MALACHITE_BLOCK.item(),
                SWBlocks.MAlACHITE_STAIRS.item(),
                SWBlocks.MALACHITE_SLAB.item(),
                SWBlocks.MALACHITE_WALL.item(),
                SWBlocks.MALACHITE_FENCE.item(),
                SWBlocks.MALACHITE_FENCE_GATE.item(),
                SWBlocks.MALACHITE_PRESSURE_PLATE.item(),
                SWBlocks.MALACHITE_DOOR.item(),
                SWBlocks.MALACHITE_TRAPDOOR.item(),
                SWBlocks.MALACHITE_BUTTON.item(),
                SWBlocks.CHISELED_MALACHITE_BLOCK.item(),
                SWBlocks.MALACHITE_BRICKS.item(),
                SWBlocks.MALACHITE_BRICK_STAIRS.item(),
                SWBlocks.MALACHITE_BRICK_SLAB.item(),
                SWBlocks.MALACHITE_BRICK_WALL.item(),
                SWBlocks.MALACHITE_ADORNED_BRICKS.item(),
                SWBlocks.MALACHITE_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.MALACHITE_ADORNED_BRICK_SLAB.item(),
                SWBlocks.MALACHITE_ADORNED_BRICK_WALL.item(),
                SWBlocks.MALACHITE_ADORNED_BRICK_FENCE.item(),
                SWBlocks.MALACHITE_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.QUARTZ_SLAB), List.of(
                SWBlocks.QUARTZ_WALL.item(),
                SWBlocks.QUARTZ_FENCE.item(),
                SWBlocks.QUARTZ_FENCE_GATE.item(),
                SWBlocks.QUARTZ_PRESSURE_PLATE.item(),
                SWBlocks.QUARTZ_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.QUARTZ_BRICKS), List.of(
                SWBlocks.QUARTZ_BRICK_STAIRS.item(),
                SWBlocks.QUARTZ_BRICK_SLAB.item(),
                SWBlocks.QUARTZ_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_QUARTZ_SLAB), List.of(
                SWBlocks.SMOOTH_QUARTZ_WALL.item(),
                SWBlocks.QUARTZ_ADORNED_BRICKS.item(),
                SWBlocks.QUARTZ_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.QUARTZ_ADORNED_BRICK_SLAB.item(),
                SWBlocks.QUARTZ_ADORNED_BRICK_WALL.item(),
                SWBlocks.QUARTZ_ADORNED_BRICK_FENCE.item(),
                SWBlocks.QUARTZ_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.AMETHYST_BLOCK), List.of(
                SWBlocks.AMETHYST_STAIRS.item(),
                SWBlocks.AMETHYST_SLAB.item(),
                SWBlocks.AMETHYST_WALL.item(),
                SWBlocks.POLISHED_AMETHYST_BLOCK.item(),
                SWBlocks.POLISHED_AMETHYST_STAIRS.item(),
                SWBlocks.POLISHED_AMETHYST_SLAB.item(),
                SWBlocks.POLISHED_AMETHYST_WALL.item(),
                SWBlocks.POLISHED_AMETHYST_FENCE.item(),
                SWBlocks.POLISHED_AMETHYST_FENCE_GATE.item(),
                SWBlocks.POLISHED_AMETHYST_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_AMETHYST_BUTTON.item(),
                SWBlocks.CHISELED_AMETHYST_BLOCK.item(),
                SWBlocks.POLISHED_AMETHYST_BRICKS.item(),
                SWBlocks.POLISHED_AMETHYST_BRICK_STAIRS.item(),
                SWBlocks.POLISHED_AMETHYST_BRICK_SLAB.item(),
                SWBlocks.POLISHED_AMETHYST_BRICK_WALL.item(),
                SWBlocks.AMETHYST_ADORNED_BRICKS.item(),
                SWBlocks.AMETHYST_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.AMETHYST_ADORNED_BRICK_SLAB.item(),
                SWBlocks.AMETHYST_ADORNED_BRICK_WALL.item(),
                SWBlocks.AMETHYST_ADORNED_BRICK_FENCE.item(),
                SWBlocks.AMETHYST_ADORNED_BRICK_FENCE_GATE.item(),
                SWBlocks.CITRINE_BLOCK.item(),
                SWBlocks.CITRINE_STAIRS.item(),
                SWBlocks.CITRINE_SLAB.item(),
                SWBlocks.CITRINE_WALL.item(),
                SWBlocks.POLISHED_CITRINE_BLOCK.item(),
                SWBlocks.POLISHED_CITRINE_STAIRS.item(),
                SWBlocks.POLISHED_CITRINE_SLAB.item(),
                SWBlocks.POLISHED_CITRINE_WALL.item(),
                SWBlocks.POLISHED_CITRINE_FENCE.item(),
                SWBlocks.POLISHED_CITRINE_FENCE_GATE.item(),
                SWBlocks.POLISHED_CITRINE_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_CITRINE_BUTTON.item(),
                SWBlocks.CHISELED_CITRINE_BLOCK.item(),
                SWBlocks.POLISHED_CITRINE_BRICKS.item(),
                SWBlocks.POLISHED_CITRINE_BRICK_STAIRS.item(),
                SWBlocks.POLISHED_CITRINE_BRICK_SLAB.item(),
                SWBlocks.POLISHED_CITRINE_BRICK_WALL.item(),
                SWBlocks.CITRINE_ADORNED_BRICKS.item(),
                SWBlocks.CITRINE_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.CITRINE_ADORNED_BRICK_SLAB.item(),
                SWBlocks.CITRINE_ADORNED_BRICK_WALL.item(),
                SWBlocks.CITRINE_ADORNED_BRICK_FENCE.item(),
                SWBlocks.CITRINE_ADORNED_BRICK_FENCE_GATE.item(),
                SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item(),
                SWBlocks.PRISMARINE_CRYSTAL_STAIRS.item(),
                SWBlocks.PRISMARINE_CRYSTAL_SLAB.item(),
                SWBlocks.PRISMARINE_CRYSTAL_WALL.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_STAIRS.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_SLAB.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_WALL.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE_GATE.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_PRESSURE_PLATE.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BUTTON.item(),
                SWBlocks.CHISELED_PRISMARINE_CRYSTAL_BLOCK.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICK_STAIRS.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICK_SLAB.item(),
                SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICK_WALL.item(),
                SWBlocks.PRISMARINE_ADORNED_BRICKS.item(),
                SWBlocks.PRISMARINE_ADORNED_BRICK_STAIRS.item(),
                SWBlocks.PRISMARINE_ADORNED_BRICK_SLAB.item(),
                SWBlocks.PRISMARINE_ADORNED_BRICK_WALL.item(),
                SWBlocks.PRISMARINE_ADORNED_BRICK_FENCE.item(),
                SWBlocks.PRISMARINE_ADORNED_BRICK_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.COPPER_BLOCK), List.of(
                () -> new ItemStack(Items.RAW_COPPER_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RAW_COPPER_BLOCK), List.of(
                SWBlocks.RAW_COPPER_STAIRS.item(),
                SWBlocks.RAW_COPPER_SLAB.item(),
                SWBlocks.RAW_COPPER_WALL.item()
        ));


        //Colored Blocks

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.PINK_TERRACOTTA), List.of(
                SWBlocks.WHITE_TERRACOTTA_STAIRS.item(),
                SWBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS.item(),
                SWBlocks.GRAY_TERRACOTTA_STAIRS.item(),
                SWBlocks.BLACK_TERRACOTTA_STAIRS.item(),
                SWBlocks.BROWN_TERRACOTTA_STAIRS.item(),
                SWBlocks.RED_TERRACOTTA_STAIRS.item(),
                SWBlocks.ORANGE_TERRACOTTA_STAIRS.item(),
                SWBlocks.YELLOW_TERRACOTTA_STAIRS.item(),
                SWBlocks.LIME_TERRACOTTA_STAIRS.item(),
                SWBlocks.GREEN_TERRACOTTA_STAIRS.item(),
                SWBlocks.CYAN_TERRACOTTA_STAIRS.item(),
                SWBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS.item(),
                SWBlocks.BLUE_TERRACOTTA_STAIRS.item(),
                SWBlocks.PURPLE_TERRACOTTA_STAIRS.item(),
                SWBlocks.MAGENTA_TERRACOTTA_STAIRS.item(),
                SWBlocks.PINK_TERRACOTTA_STAIRS.item(),

                SWBlocks.WHITE_TERRACOTTA_SLAB.item(),
                SWBlocks.LIGHT_GRAY_TERRACOTTA_SLAB.item(),
                SWBlocks.GRAY_TERRACOTTA_SLAB.item(),
                SWBlocks.BLACK_TERRACOTTA_SLAB.item(),
                SWBlocks.BROWN_TERRACOTTA_SLAB.item(),
                SWBlocks.RED_TERRACOTTA_SLAB.item(),
                SWBlocks.ORANGE_TERRACOTTA_SLAB.item(),
                SWBlocks.YELLOW_TERRACOTTA_SLAB.item(),
                SWBlocks.LIME_TERRACOTTA_SLAB.item(),
                SWBlocks.GREEN_TERRACOTTA_SLAB.item(),
                SWBlocks.CYAN_TERRACOTTA_SLAB.item(),
                SWBlocks.LIGHT_BLUE_TERRACOTTA_SLAB.item(),
                SWBlocks.BLUE_TERRACOTTA_SLAB.item(),
                SWBlocks.PURPLE_TERRACOTTA_SLAB.item(),
                SWBlocks.MAGENTA_TERRACOTTA_SLAB.item(),
                SWBlocks.PINK_TERRACOTTA_SLAB.item(),

                SWBlocks.WHITE_TERRACOTTA_WALL.item(),
                SWBlocks.LIGHT_GRAY_TERRACOTTA_WALL.item(),
                SWBlocks.GRAY_TERRACOTTA_WALL.item(),
                SWBlocks.BLACK_TERRACOTTA_WALL.item(),
                SWBlocks.BROWN_TERRACOTTA_WALL.item(),
                SWBlocks.RED_TERRACOTTA_WALL.item(),
                SWBlocks.ORANGE_TERRACOTTA_WALL.item(),
                SWBlocks.YELLOW_TERRACOTTA_WALL.item(),
                SWBlocks.LIME_TERRACOTTA_WALL.item(),
                SWBlocks.GREEN_TERRACOTTA_WALL.item(),
                SWBlocks.CYAN_TERRACOTTA_WALL.item(),
                SWBlocks.LIGHT_BLUE_TERRACOTTA_WALL.item(),
                SWBlocks.BLUE_TERRACOTTA_WALL.item(),
                SWBlocks.PURPLE_TERRACOTTA_WALL.item(),
                SWBlocks.MAGENTA_TERRACOTTA_WALL.item(),
                SWBlocks.PINK_TERRACOTTA_WALL.item()
        ));

        addBeforeToTab(COLORED_BLOCKS, () -> new ItemStack(Items.WHITE_CONCRETE_POWDER), List.of(
                SWBlocks.WHITE_CONCRETE_WALL.item(),
                SWBlocks.LIGHT_GRAY_CONCRETE_WALL.item(),
                SWBlocks.GRAY_CONCRETE_WALL.item(),
                SWBlocks.BLACK_CONCRETE_WALL.item(),
                SWBlocks.BROWN_CONCRETE_WALL.item(),
                SWBlocks.RED_CONCRETE_WALL.item(),
                SWBlocks.ORANGE_CONCRETE_WALL.item(),
                SWBlocks.YELLOW_CONCRETE_WALL.item(),
                SWBlocks.LIME_CONCRETE_WALL.item(),
                SWBlocks.GREEN_CONCRETE_WALL.item(),
                SWBlocks.CYAN_CONCRETE_WALL.item(),
                SWBlocks.LIGHT_BLUE_CONCRETE_WALL.item(),
                SWBlocks.BLUE_CONCRETE_WALL.item(),
                SWBlocks.PURPLE_CONCRETE_WALL.item(),
                SWBlocks.MAGENTA_CONCRETE_WALL.item(),
                SWBlocks.PINK_CONCRETE_WALL.item()
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.PINK_STAINED_GLASS_PANE), List.of(

                SWBlocks.HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.WHITE_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.GRAY_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.BLACK_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.BROWN_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.RED_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.ORANGE_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.YELLOW_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.LIME_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.GREEN_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.CYAN_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.BLUE_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.PURPLE_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.item(),
                SWBlocks.PINK_HORIZONTAL_GLASS_PANE.item()
        ));

        Services.REGISTRY.addToCreativeTab(COLORED_BLOCKS, IRegistryHelper.TabInsertion.AFTER, () -> new ItemStack(Items.PINK_SHULKER_BOX), List.of(
                () -> new ItemStack(Items.REDSTONE_LAMP)
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.REDSTONE_LAMP), List.of(

                SWBlocks.WHITE_LAMP.item(),
                SWBlocks.LIGHT_GRAY_LAMP.item(),
                SWBlocks.GRAY_LAMP.item(),
                SWBlocks.BLACK_LAMP.item(),
                SWBlocks.BROWN_LAMP.item(),
                SWBlocks.RED_LAMP.item(),
                SWBlocks.ORANGE_LAMP.item(),
                SWBlocks.YELLOW_LAMP.item(),
                SWBlocks.LIME_LAMP.item(),
                SWBlocks.GREEN_LAMP.item(),
                SWBlocks.CYAN_LAMP.item(),
                SWBlocks.LIGHT_BLUE_LAMP.item(),
                SWBlocks.BLUE_LAMP.item(),
                SWBlocks.PURPLE_LAMP.item(),
                SWBlocks.MAGENTA_LAMP.item(),
                SWBlocks.PINK_LAMP.item(),

                SWBlocks.REDSTONE_LAMP_STAIRS.item(),
                SWBlocks.WHITE_LAMP_STAIRS.item(),
                SWBlocks.LIGHT_GRAY_LAMP_STAIRS.item(),
                SWBlocks.GRAY_LAMP_STAIRS.item(),
                SWBlocks.BLACK_LAMP_STAIRS.item(),
                SWBlocks.BROWN_LAMP_STAIRS.item(),
                SWBlocks.RED_LAMP_STAIRS.item(),
                SWBlocks.ORANGE_LAMP_STAIRS.item(),
                SWBlocks.YELLOW_LAMP_STAIRS.item(),
                SWBlocks.LIME_LAMP_STAIRS.item(),
                SWBlocks.GREEN_LAMP_STAIRS.item(),
                SWBlocks.CYAN_LAMP_STAIRS.item(),
                SWBlocks.LIGHT_BLUE_LAMP_STAIRS.item(),
                SWBlocks.BLUE_LAMP_STAIRS.item(),
                SWBlocks.PURPLE_LAMP_STAIRS.item(),
                SWBlocks.MAGENTA_LAMP_STAIRS.item(),
                SWBlocks.PINK_LAMP_STAIRS.item(),

                SWBlocks.REDSTONE_LAMP_SLAB.item(),
                SWBlocks.WHITE_LAMP_SLAB.item(),
                SWBlocks.LIGHT_GRAY_LAMP_SLAB.item(),
                SWBlocks.GRAY_LAMP_SLAB.item(),
                SWBlocks.BLACK_LAMP_SLAB.item(),
                SWBlocks.BROWN_LAMP_SLAB.item(),
                SWBlocks.RED_LAMP_SLAB.item(),
                SWBlocks.ORANGE_LAMP_SLAB.item(),
                SWBlocks.YELLOW_LAMP_SLAB.item(),
                SWBlocks.LIME_LAMP_SLAB.item(),
                SWBlocks.GREEN_LAMP_SLAB.item(),
                SWBlocks.CYAN_LAMP_SLAB.item(),
                SWBlocks.LIGHT_BLUE_LAMP_SLAB.item(),
                SWBlocks.BLUE_LAMP_SLAB.item(),
                SWBlocks.PURPLE_LAMP_SLAB.item(),
                SWBlocks.MAGENTA_LAMP_SLAB.item(),
                SWBlocks.PINK_LAMP_SLAB.item()
        ));

        //Natural Blocks

        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.SNOW), List.of(
                SWBlocks.PACKED_SNOW.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.POINTED_DRIPSTONE), List.of(
                SWBlocks.MOSSY_STONE.item(),
                SWBlocks.MOSSY_DEEPSLATE.item(),
                SWBlocks.MOSSY_GRANITE.item(),
                SWBlocks.MOSSY_DIORITE.item(),
                SWBlocks.MOSSY_ANDESITE.item(),
                SWBlocks.MOSSY_CALCITE.item(),
                SWBlocks.MOSSY_TUFF.item(),
                SWBlocks.MOSSY_DRIPSTONE_BLOCK.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_COAL_ORE), List.of(
                SWBlocks.GRANITE_COAL_ORE.item(),
                SWBlocks.DIORITE_COAL_ORE.item(),
                SWBlocks.ANDESITE_COAL_ORE.item(),
                SWBlocks.CALCITE_COAL_ORE.item(),
                SWBlocks.TUFF_COAL_ORE.item(),
                SWBlocks.DRIPSTONE_COAL_ORE.item(),
                SWBlocks.BASALT_COAL_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_IRON_ORE), List.of(
                SWBlocks.GRANITE_IRON_ORE.item(),
                SWBlocks.DIORITE_IRON_ORE.item(),
                SWBlocks.ANDESITE_IRON_ORE.item(),
                SWBlocks.CALCITE_IRON_ORE.item(),
                SWBlocks.TUFF_IRON_ORE.item(),
                SWBlocks.DRIPSTONE_IRON_ORE.item(),
                SWBlocks.BASALT_IRON_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_COPPER_ORE), List.of(
                SWBlocks.GRANITE_COPPER_ORE.item(),
                SWBlocks.DIORITE_COPPER_ORE.item(),
                SWBlocks.ANDESITE_COPPER_ORE.item(),
                SWBlocks.CALCITE_COPPER_ORE.item(),
                SWBlocks.TUFF_COPPER_ORE.item(),
                SWBlocks.DRIPSTONE_COPPER_ORE.item(),
                SWBlocks.BASALT_COPPER_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_GOLD_ORE), List.of(
                SWBlocks.GRANITE_GOLD_ORE.item(),
                SWBlocks.DIORITE_GOLD_ORE.item(),
                SWBlocks.ANDESITE_GOLD_ORE.item(),
                SWBlocks.CALCITE_GOLD_ORE.item(),
                SWBlocks.TUFF_GOLD_ORE.item(),
                SWBlocks.DRIPSTONE_GOLD_ORE.item(),
                SWBlocks.BASALT_GOLD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_REDSTONE_ORE), List.of(
                SWBlocks.GRANITE_REDSTONE_ORE.item(),
                SWBlocks.DIORITE_REDSTONE_ORE.item(),
                SWBlocks.ANDESITE_REDSTONE_ORE.item(),
                SWBlocks.CALCITE_REDSTONE_ORE.item(),
                SWBlocks.TUFF_REDSTONE_ORE.item(),
                SWBlocks.DRIPSTONE_REDSTONE_ORE.item(),
                SWBlocks.BASALT_REDSTONE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_EMERALD_ORE), List.of(
                SWBlocks.GRANITE_EMERALD_ORE.item(),
                SWBlocks.DIORITE_EMERALD_ORE.item(),
                SWBlocks.ANDESITE_EMERALD_ORE.item(),
                SWBlocks.CALCITE_EMERALD_ORE.item(),
                SWBlocks.TUFF_EMERALD_ORE.item(),
                SWBlocks.DRIPSTONE_EMERALD_ORE.item(),
                SWBlocks.BASALT_EMERALD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_LAPIS_ORE), List.of(
                SWBlocks.GRANITE_LAPIS_ORE.item(),
                SWBlocks.DIORITE_LAPIS_ORE.item(),
                SWBlocks.ANDESITE_LAPIS_ORE.item(),
                SWBlocks.CALCITE_LAPIS_ORE.item(),
                SWBlocks.TUFF_LAPIS_ORE.item(),
                SWBlocks.DRIPSTONE_LAPIS_ORE.item(),
                SWBlocks.BASALT_LAPIS_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_DIAMOND_ORE), List.of(
                SWBlocks.GRANITE_DIAMOND_ORE.item(),
                SWBlocks.DIORITE_DIAMOND_ORE.item(),
                SWBlocks.ANDESITE_DIAMOND_ORE.item(),
                SWBlocks.CALCITE_DIAMOND_ORE.item(),
                SWBlocks.TUFF_DIAMOND_ORE.item(),
                SWBlocks.DRIPSTONE_DIAMOND_ORE.item(),
                SWBlocks.BASALT_DIAMOND_ORE.item()
        ));
        addBeforeToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.NETHER_GOLD_ORE), List.of(
                SWBlocks.MALACHITE_ORE.item(),
                SWBlocks.DEEPSLATE_MALACHITE_ORE.item(),
                SWBlocks.GRANITE_MALACHITE_ORE.item(),
                SWBlocks.DIORITE_MALACHITE_ORE.item(),
                SWBlocks.ANDESITE_MALACHITE_ORE.item(),
                SWBlocks.CALCITE_MALACHITE_ORE.item(),
                SWBlocks.TUFF_MALACHITE_ORE.item(),
                SWBlocks.DRIPSTONE_MALACHITE_ORE.item(),
                SWBlocks.BASALT_MALACHITE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.AMETHYST_CLUSTER), List.of(
                SWBlocks.CITRINE_BLOCK.item(),
                SWBlocks.BUDDING_CITRINE.item(),
                SWBlocks.SMALL_CITRINE_BUD.item(),
                SWBlocks.MEDIUM_CITRINE_BUD.item(),
                SWBlocks.LARGE_CITRINE_BUD.item(),
                SWBlocks.CITRINE_CLUSTER.item(),
                SWBlocks.RAW_EMERALD.item(),
                SWBlocks.BUDDING_EMERALD.item(),
                SWBlocks.SMALL_EMERALD_BUD.item(),
                SWBlocks.MEDIUM_EMERALD_BUD.item(),
                SWBlocks.LARGE_EMERALD_BUD.item(),
                SWBlocks.EMERALD_CLUSTER.item(),
                SWBlocks.PRISMARINE_CRYSTAL_BLOCK.item(),
                SWBlocks.BUDDING_PRISMARINE_CRYSTAL.item(),
                SWBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.item(),
                SWBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.item(),
                SWBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.item(),
                SWBlocks.PRISMARINE_CRYSTAL_CLUSTER.item()
        ));

        //Functional Blocks
        addAfterToTab(FUNCTIONAL_BLOCKS, () -> new ItemStack(Items.REDSTONE_LAMP), List.of(
                SWBlocks.WHITE_LAMP.item(),
                SWBlocks.LIGHT_GRAY_LAMP.item(),
                SWBlocks.GRAY_LAMP.item(),
                SWBlocks.BLACK_LAMP.item(),
                SWBlocks.BROWN_LAMP.item(),
                SWBlocks.RED_LAMP.item(),
                SWBlocks.ORANGE_LAMP.item(),
                SWBlocks.YELLOW_LAMP.item(),
                SWBlocks.LIME_LAMP.item(),
                SWBlocks.GREEN_LAMP.item(),
                SWBlocks.CYAN_LAMP.item(),
                SWBlocks.LIGHT_BLUE_LAMP.item(),
                SWBlocks.BLUE_LAMP.item(),
                SWBlocks.PURPLE_LAMP.item(),
                SWBlocks.MAGENTA_LAMP.item(),
                SWBlocks.PINK_LAMP.item()
        ));
        addAfterToTab(FUNCTIONAL_BLOCKS, () -> new ItemStack(Items.GLOWSTONE), List.of(
                SWBlocks.POLISHED_GLOWSTONE.item(),
                SWBlocks.GLOWSTONE_BRICKS.item(),
                SWBlocks.GLOWSTONE_TILES.item()
        ));

        //Redstone
        addAfterToTab(REDSTONE_BLOCKS, () -> new ItemStack(Items.REDSTONE_BLOCK), List.of(
                SWBlocks.REDSTONE_STAIRS.item(),
                SWBlocks.REDSTONE_SLAB.item(),
                SWBlocks.REDSTONE_WALL.item()
        ));
        addAfterToTab(REDSTONE_BLOCKS, () -> new ItemStack(Items.STONE_BUTTON), List.of(
                SWBlocks.POLISHED_REDSTONE_BUTTON.item(),
                SWBlocks.REDSTONE_BUTTON.item()
        ));
        addAfterToTab(REDSTONE_BLOCKS, () -> new ItemStack(Items.STONE_PRESSURE_PLATE), List.of(
                SWBlocks.POLISHED_REDSTONE_PRESSURE_PLATE.item(),
                SWBlocks.REDSTONE_PRESSURE_PLATE.item()
        ));

        //Tools
        addAfterToTab(TOOLS_UTILITIES, () -> new ItemStack(Items.SHEARS), List.of(
                SWItems.BASIC_BIOME_STAFF,
                SWItems.ADVANCED_BIOME_STAFF,
                SWItems.GREATER_BIOME_STAFF,
                SWItems.LEGENDARY_BIOME_STAFF,
                SWItems.BIOME_CATALYST
        ));

        //Ingredients
        addAfterToTab(INGREDIENTS, () -> new ItemStack(Items.LAPIS_LAZULI), List.of(
                SWItems.MALACHITE
        ));
        addAfterToTab(INGREDIENTS, () -> new ItemStack(Items.AMETHYST_SHARD), List.of(
                SWItems.CITRINE_SHARD
        ));
        addBeforeToTab(INGREDIENTS, () -> new ItemStack(Items.GLASS_BOTTLE), List.of(
                SWItems.POWDERED_BIOME_CATALYST,
                SWItems.BASIC_BIOME_STAFF_BASE,
                SWItems.ADVANCED_BIOME_STAFF_BASE,
                SWItems.GREATER_BIOME_STAFF_BASE,
                SWItems.BIOME_CRYSTAL
        ));

        //Compat Section:
        if (SWConfigAccess.dbpCompat()) {
            SWCompatDBCreativeTabContents.modifyTabs();
        } else {
            SWReplacedCreativeTabContents.modifyTabs();
        }

        if (SWConfigAccess.bopCompat()) {
            SWCompatBOPCreativeTabContents.modifyTabs();
        }

        if (SWConfigAccess.ruCompat()) {
            SWCompatRUCreativeTabContents.modifyTabs();
        }

        if (SWConfigAccess.naturesSpiritCompat()) {
            SWCompatNSCreativeTabContents.modifyTabs();
        }
    }
}
