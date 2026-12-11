package masons_dream.registry.compat.RegionsUnexplored;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.regions_unexplored.registry.RUBlocks;
import masons_dream.Constants;
import masons_dream.registry.MDBlocks;
import masons_dream.services.Services;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings("SameParameterValue")
public final class MDCompatRUCreativeTabContents {
    private MDCompatRUCreativeTabContents() {
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
    }
    static ResourceKey<CreativeModeTab> modTab(String modID, String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(modID, name));
    }

    public static final ResourceKey<CreativeModeTab> NATURAL_BLOCKS = vanillaTab("natural_blocks");

    public static final ResourceKey<CreativeModeTab> REGIONS_UNEXPLORED = modTab(Constants.REGIONS_UE_ID, "main");


    private static void addAfterToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.AFTER, anchor, entries.reversed());
    }

    public static void modifyTabs() {

        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.CHALK_BRICK_STAIRS.get()), List.of(
                MDCompatRUBlocks.CHALK_BRICK_WALL.item()
        ));
        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.CHALK_STAIRS.get()), List.of(
                MDCompatRUBlocks.CHALK_WALL.item(),
                MDCompatRUBlocks.COBBLED_CHALK.item(),
                MDCompatRUBlocks.COBBLED_CHALK_SLAB.item(),
                MDCompatRUBlocks.COBBLED_CHALK_STAIRS.item(),
                MDCompatRUBlocks.COBBLED_CHALK_WALL.item()
        ));
        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.POLISHED_CHALK_STAIRS.get()), List.of(
                MDCompatRUBlocks.POLISHED_CHALK_WALL.item(),
                MDCompatRUBlocks.POLISHED_CHALK_PRESSURE_PLATE.item(),
                MDCompatRUBlocks.POLISHED_CHALK_BUTTON.item(),
                MDCompatRUBlocks.CHALK_TILES.item(),
                MDCompatRUBlocks.CHALK_TILE_SLAB.item(),
                MDCompatRUBlocks.CHALK_TILE_STAIRS.item(),
                MDCompatRUBlocks.CHALK_TILE_WALL.item(),
                MDCompatRUBlocks.CHALK_TILE_FENCE.item(),
                MDCompatRUBlocks.CHALK_TILE_FENCE_GATE.item(),
                MDCompatRUBlocks.MOSSY_CHALK.item(),
                MDCompatRUBlocks.MOSSY_CHALK_BRICKS.item(),
                MDCompatRUBlocks.MOSSY_CHALK_BRICK_SLAB.item(),
                MDCompatRUBlocks.MOSSY_CHALK_BRICK_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_CHALK_BRICK_WALL.item(),
                MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item(),
                MDCompatRUBlocks.MOSSY_CHALK_SLAB.item(),
                MDCompatRUBlocks.MOSSY_CHALK_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_CHALK_WALL.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_CHALK_SLAB.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_CHALK_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_CHALK_WALL.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_CHALK_SLAB.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_CHALK_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_CHALK_WALL.item(),
                MDCompatRUBlocks.MOSSY_CHALK_TILES.item(),
                MDCompatRUBlocks.MOSSY_CHALK_TILE_SLAB.item(),
                MDCompatRUBlocks.MOSSY_CHALK_TILE_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_CHALK_TILE_WALL.item(),
                MDCompatRUBlocks.MOSSY_CHALK_TILE_FENCE.item(),
                MDCompatRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.ARGILLITE.get()), List.of(

                MDCompatRUBlocks.ARGILLITE_BRICKS.item(),
                MDCompatRUBlocks.ARGILLITE_BRICK_SLAB.item(),
                MDCompatRUBlocks.ARGILLITE_BRICK_STAIRS.item(),
                MDCompatRUBlocks.ARGILLITE_BRICK_WALL.item(),
                MDCompatRUBlocks.ARGILLITE_SLAB.item(),
                MDCompatRUBlocks.ARGILLITE_STAIRS.item(),
                MDCompatRUBlocks.ARGILLITE_WALL.item(),
                MDCompatRUBlocks.COBBLED_ARGILLITE.item(),
                MDCompatRUBlocks.COBBLED_ARGILLITE_SLAB.item(),
                MDCompatRUBlocks.COBBLED_ARGILLITE_STAIRS.item(),
                MDCompatRUBlocks.COBBLED_ARGILLITE_WALL.item(),
                MDCompatRUBlocks.POLISHED_ARGILLITE.item(),
                MDCompatRUBlocks.POLISHED_ARGILLITE_SLAB.item(),
                MDCompatRUBlocks.POLISHED_ARGILLITE_STAIRS.item(),
                MDCompatRUBlocks.POLISHED_ARGILLITE_WALL.item(),
                MDCompatRUBlocks.POLISHED_ARGILLITE_PRESSURE_PLATE.item(),
                MDCompatRUBlocks.POLISHED_ARGILLITE_BUTTON.item(),
                MDCompatRUBlocks.ARGILLITE_TILES.item(),
                MDCompatRUBlocks.ARGILLITE_TILE_SLAB.item(),
                MDCompatRUBlocks.ARGILLITE_TILE_STAIRS.item(),
                MDCompatRUBlocks.ARGILLITE_TILE_WALL.item(),
                MDCompatRUBlocks.ARGILLITE_TILE_FENCE.item(),
                MDCompatRUBlocks.ARGILLITE_TILE_FENCE_GATE.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_BRICK_SLAB.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_BRICK_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_BRICK_WALL.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_SLAB.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_WALL.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_SLAB.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_WALL.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_SLAB.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_WALL.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_SLAB.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_STAIRS.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_WALL.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.item(),
                MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.item(),
                MDCompatRUBlocks.CHALK_COAL_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_COAL_ORE.item(),
                MDCompatRUBlocks.CHALK_IRON_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_IRON_ORE.item(),
                MDCompatRUBlocks.CHALK_COPPER_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_COPPER_ORE.item(),
                MDCompatRUBlocks.CHALK_GOLD_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_GOLD_ORE.item(),
                MDCompatRUBlocks.CHALK_REDSTONE_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_REDSTONE_ORE.item(),
                MDCompatRUBlocks.CHALK_EMERALD_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_EMERALD_ORE.item(),
                MDCompatRUBlocks.CHALK_LAPIS_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_LAPIS_ORE.item(),
                MDCompatRUBlocks.CHALK_DIAMOND_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_DIAMOND_ORE.item(),
                MDCompatRUBlocks.CHALK_MALACHITE_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_MALACHITE_ORE.item()
        ));

        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.COBALT_OBSIDIAN.get()), List.of(
                MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_BRICK_SLAB.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_BRICK_STAIRS.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_BRICK_WALL.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_SLAB.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_STAIRS.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_WALL.item(),
                MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.item(),
                MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_SLAB.item(),
                MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_STAIRS.item(),
                MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_WALL.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_SLAB.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_STAIRS.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_WALL.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.item(),
                MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_COAL_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_COAL_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_COAL_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_IRON_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_IRON_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_IRON_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_COPPER_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_COPPER_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_COPPER_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_GOLD_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_GOLD_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_GOLD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_REDSTONE_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_REDSTONE_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_REDSTONE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_EMERALD_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_EMERALD_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_EMERALD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_LAPIS_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_LAPIS_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_LAPIS_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_DIAMOND_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_DIAMOND_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_DIAMOND_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(MDBlocks.BASALT_MALACHITE_ORE.item().get()), List.of(
                MDCompatRUBlocks.CHALK_MALACHITE_ORE.item(),
                MDCompatRUBlocks.ARGILLITE_MALACHITE_ORE.item()
        ));
    }
}
