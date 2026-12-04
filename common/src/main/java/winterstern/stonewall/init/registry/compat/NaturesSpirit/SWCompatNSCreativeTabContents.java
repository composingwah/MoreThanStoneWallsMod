package winterstern.stonewall.init.registry.compat.NaturesSpirit;


import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.types.IRegistryHelper;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

public final class SWCompatNSCreativeTabContents {
    private SWCompatNSCreativeTabContents() {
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
    public static final ResourceKey<CreativeModeTab> REGIONS_UNEXPLORED = modTab(Constants.REGIONS_UE_ID, "main");
    public static final ResourceKey<CreativeModeTab> NATURES_SPIRIT = modTab(Constants.NATURES_SPIRIT_ID, "ns_item_group");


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

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB), List.of(
                SWCompatNSBlocks.SMOOTH_PINK_SANDSTONE_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE), List.of(
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE_SLAB), List.of(
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_WALL.item(),
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_PRESSURE_PLATE.item(),
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_BUTTON.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICKS.item(),
                SWCompatNSBlocks.CRACKED_PINK_SANDSTONE_BRICKS.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICK_STAIRS.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICK_SLAB.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICK_WALL.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILES.item(),
                SWCompatNSBlocks.CRACKED_PINK_SANDSTONE_TILES.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_STAIRS.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_SLAB.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_WALL.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB), List.of(
                SWCompatNSBlocks.SMOOTH_PINK_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE), List.of(
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE_SLAB), List.of(
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_WALL.item(),
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_PRESSURE_PLATE.item(),
                SWCompatNSBlocks.CUT_PINK_SANDSTONE_BUTTON.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICKS.item(),
                SWCompatNSBlocks.CRACKED_PINK_SANDSTONE_BRICKS.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICK_STAIRS.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICK_SLAB.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_BRICK_WALL.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILES.item(),
                SWCompatNSBlocks.CRACKED_PINK_SANDSTONE_TILES.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_STAIRS.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_SLAB.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_WALL.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.item(),
                SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getBaseSlab()), List.of(
                SWCompatNSBlocks.TRAVERTINE_WALL.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getPolishedWall()), List.of(
                SWCompatNSBlocks.POLISHED_TRAVERTINE_PRESSURE_PLATE.item(),
                SWCompatNSBlocks.POLISHED_TRAVERTINE_BUTTON.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getTilesWall()), List.of(
                SWCompatNSBlocks.TRAVERTINE_TILE_FENCE.item(),
                SWCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getCrackedTiles()), List.of(
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_WALL.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getBaseSlab()), List.of(
                SWCompatNSBlocks.TRAVERTINE_WALL.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getPolishedWall()), List.of(
                SWCompatNSBlocks.POLISHED_TRAVERTINE_PRESSURE_PLATE.item(),
                SWCompatNSBlocks.POLISHED_TRAVERTINE_BUTTON.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getTilesWall()), List.of(
                SWCompatNSBlocks.TRAVERTINE_TILE_FENCE.item(),
                SWCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getCrackedTiles()), List.of(
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_WALL.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.item(),
                SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getBaseSlab()), List.of(
                SWCompatNSBlocks.CHERT_WALL.item(),
                SWCompatNSBlocks.MOSSY_CHERT.item(),
                SWCompatNSBlocks.MOSSY_CHERT_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_SLAB.item(),
                SWCompatNSBlocks.MOSSY_CHERT_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getChiseled()), List.of(
                SWCompatNSBlocks.COBBLED_CHERT.item(),
                SWCompatNSBlocks.COBBlED_CHERT_STAIRS.item(),
                SWCompatNSBlocks.COBBLED_CHERT_SLAB.item(),
                SWCompatNSBlocks.COBBLED_CHERT_WALL.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT_SLAB.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getCrackedBricks()), List.of(
                SWCompatNSBlocks.MOSSY_CHERT_BRICKS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_BRICK_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_BRICK_SLAB.item(),
                SWCompatNSBlocks.MOSSY_CHERT_BRICK_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getTilesWall()), List.of(
                SWCompatNSBlocks.CHERT_TILE_FENCE.item(),
                SWCompatNSBlocks.CHERT_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getCrackedTiles()), List.of(
                SWCompatNSBlocks.MOSSY_CHERT_TILES.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_WALL.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getBaseSlab()), List.of(
                SWCompatNSBlocks.CHERT_WALL.item(),
                SWCompatNSBlocks.MOSSY_CHERT.item(),
                SWCompatNSBlocks.MOSSY_CHERT_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_SLAB.item(),
                SWCompatNSBlocks.MOSSY_CHERT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getChiseled()), List.of(
                SWCompatNSBlocks.COBBLED_CHERT.item(),
                SWCompatNSBlocks.COBBlED_CHERT_STAIRS.item(),
                SWCompatNSBlocks.COBBLED_CHERT_SLAB.item(),
                SWCompatNSBlocks.COBBLED_CHERT_WALL.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT_SLAB.item(),
                SWCompatNSBlocks.MOSSY_COBBLED_CHERT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getCrackedBricks()), List.of(
                SWCompatNSBlocks.MOSSY_CHERT_BRICKS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_BRICK_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_BRICK_SLAB.item(),
                SWCompatNSBlocks.MOSSY_CHERT_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getTilesWall()), List.of(
                SWCompatNSBlocks.CHERT_TILE_FENCE.item(),
                SWCompatNSBlocks.CHERT_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getCrackedTiles()), List.of(
                SWCompatNSBlocks.MOSSY_CHERT_TILES.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_STAIRS.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_SLAB.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_WALL.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.item(),
                SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT_COPPER_ORE), List.of(
                SWCompatNSBlocks.CHERT_MALACHITE_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_GOLD_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_IRON_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_COAL_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_LAPIS_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_EMERALD_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_COPPER_ORE.item(),
                SWCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.item()
        ));

        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_COAL_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_COAL_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_IRON_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_IRON_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_COPPER_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_COPPER_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_GOLD_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_GOLD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_REDSTONE_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_EMERALD_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_EMERALD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_LAPIS_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_LAPIS_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_DIAMOND_ORE), List.of(
                SWCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(() -> SWBlocks.MALACHITE_ORE.item().get()), List.of(
                SWCompatNSBlocks.CHERT_TILE_FENCE.item(),
                SWCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.item()
        ));
    }
}
