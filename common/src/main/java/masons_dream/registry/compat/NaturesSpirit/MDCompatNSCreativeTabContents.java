package masons_dream.registry.compat.NaturesSpirit;


import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import masons_dream.Constants;
import masons_dream.registry.MDBlocks;
import masons_dream.services.Services;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings("SameParameterValue")
public final class MDCompatNSCreativeTabContents {
    private MDCompatNSCreativeTabContents() {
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
    public static final ResourceKey<CreativeModeTab> NATURAL_BLOCKS = vanillaTab("natural_blocks");

    public static final ResourceKey<CreativeModeTab> NATURES_SPIRIT = modTab(Constants.NATURES_SPIRIT_ID, "ns_item_group");

    private static void addAfterToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.AFTER, anchor, entries.reversed());
    }

    public static void modifyTabs() {

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB), List.of(
                MDCompatNSBlocks.SMOOTH_PINK_SANDSTONE_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE), List.of(
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE_SLAB), List.of(
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_WALL.item(),
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_PRESSURE_PLATE.item(),
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_BUTTON.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICKS.item(),
                MDCompatNSBlocks.CRACKED_PINK_SANDSTONE_BRICKS.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICK_STAIRS.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICK_SLAB.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICK_WALL.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILES.item(),
                MDCompatNSBlocks.CRACKED_PINK_SANDSTONE_TILES.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_STAIRS.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_SLAB.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_WALL.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB), List.of(
                MDCompatNSBlocks.SMOOTH_PINK_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE), List.of(
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CUT_PINK_SANDSTONE_SLAB), List.of(
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_WALL.item(),
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_PRESSURE_PLATE.item(),
                MDCompatNSBlocks.CUT_PINK_SANDSTONE_BUTTON.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICKS.item(),
                MDCompatNSBlocks.CRACKED_PINK_SANDSTONE_BRICKS.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICK_STAIRS.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICK_SLAB.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_BRICK_WALL.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILES.item(),
                MDCompatNSBlocks.CRACKED_PINK_SANDSTONE_TILES.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_STAIRS.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_SLAB.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_WALL.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.item(),
                MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getBaseSlab()), List.of(
                MDCompatNSBlocks.TRAVERTINE_WALL.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getPolishedWall()), List.of(
                MDCompatNSBlocks.POLISHED_TRAVERTINE_PRESSURE_PLATE.item(),
                MDCompatNSBlocks.POLISHED_TRAVERTINE_BUTTON.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getTilesWall()), List.of(
                MDCompatNSBlocks.TRAVERTINE_TILE_FENCE.item(),
                MDCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.TRAVERTINE.getCrackedTiles()), List.of(
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_WALL.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getBaseSlab()), List.of(
                MDCompatNSBlocks.TRAVERTINE_WALL.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getPolishedWall()), List.of(
                MDCompatNSBlocks.POLISHED_TRAVERTINE_PRESSURE_PLATE.item(),
                MDCompatNSBlocks.POLISHED_TRAVERTINE_BUTTON.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getTilesWall()), List.of(
                MDCompatNSBlocks.TRAVERTINE_TILE_FENCE.item(),
                MDCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.TRAVERTINE.getCrackedTiles()), List.of(
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_WALL.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.item(),
                MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getBaseSlab()), List.of(
                MDCompatNSBlocks.CHERT_WALL.item(),
                MDCompatNSBlocks.MOSSY_CHERT.item(),
                MDCompatNSBlocks.MOSSY_CHERT_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_SLAB.item(),
                MDCompatNSBlocks.MOSSY_CHERT_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getChiseled()), List.of(
                MDCompatNSBlocks.COBBLED_CHERT.item(),
                MDCompatNSBlocks.COBBlED_CHERT_STAIRS.item(),
                MDCompatNSBlocks.COBBLED_CHERT_SLAB.item(),
                MDCompatNSBlocks.COBBLED_CHERT_WALL.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT_SLAB.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getCrackedBricks()), List.of(
                MDCompatNSBlocks.MOSSY_CHERT_BRICKS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_BRICK_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_BRICK_SLAB.item(),
                MDCompatNSBlocks.MOSSY_CHERT_BRICK_WALL.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getTilesWall()), List.of(
                MDCompatNSBlocks.CHERT_TILE_FENCE.item(),
                MDCompatNSBlocks.CHERT_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT.getCrackedTiles()), List.of(
                MDCompatNSBlocks.MOSSY_CHERT_TILES.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_WALL.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getBaseSlab()), List.of(
                MDCompatNSBlocks.CHERT_WALL.item(),
                MDCompatNSBlocks.MOSSY_CHERT.item(),
                MDCompatNSBlocks.MOSSY_CHERT_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_SLAB.item(),
                MDCompatNSBlocks.MOSSY_CHERT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getChiseled()), List.of(
                MDCompatNSBlocks.COBBLED_CHERT.item(),
                MDCompatNSBlocks.COBBlED_CHERT_STAIRS.item(),
                MDCompatNSBlocks.COBBLED_CHERT_SLAB.item(),
                MDCompatNSBlocks.COBBLED_CHERT_WALL.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT_SLAB.item(),
                MDCompatNSBlocks.MOSSY_COBBLED_CHERT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getCrackedBricks()), List.of(
                MDCompatNSBlocks.MOSSY_CHERT_BRICKS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_BRICK_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_BRICK_SLAB.item(),
                MDCompatNSBlocks.MOSSY_CHERT_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getTilesWall()), List.of(
                MDCompatNSBlocks.CHERT_TILE_FENCE.item(),
                MDCompatNSBlocks.CHERT_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(NSBlocks.CHERT.getCrackedTiles()), List.of(
                MDCompatNSBlocks.MOSSY_CHERT_TILES.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_STAIRS.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_SLAB.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_WALL.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.item(),
                MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURES_SPIRIT, () -> new ItemStack(NSBlocks.CHERT_COPPER_ORE), List.of(
                MDCompatNSBlocks.CHERT_MALACHITE_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_GOLD_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_IRON_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_COAL_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_LAPIS_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_EMERALD_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_COPPER_ORE.item(),
                MDCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.item()
        ));

        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_COAL_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_COAL_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_IRON_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_IRON_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_COPPER_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_COPPER_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_GOLD_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_GOLD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_REDSTONE_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_EMERALD_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_EMERALD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_LAPIS_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_LAPIS_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(NSBlocks.CHERT_DIAMOND_ORE), List.of(
                MDCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(() -> MDBlocks.MALACHITE_ORE.item().get()), List.of(
                MDCompatNSBlocks.CHERT_TILE_FENCE.item(),
                MDCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.item()
        ));
    }
}
