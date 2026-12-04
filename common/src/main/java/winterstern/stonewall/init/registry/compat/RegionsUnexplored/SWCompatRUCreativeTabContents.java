package winterstern.stonewall.init.registry.compat.RegionsUnexplored;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.regions_unexplored.registry.RUBlocks;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.types.IRegistryHelper;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

public final class SWCompatRUCreativeTabContents {
    private SWCompatRUCreativeTabContents() {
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


    public static final ResourceKey<CreativeModeTab> REGIONS_UNEXPLORED = modTab(Constants.REGIONS_UE_ID, "main");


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

        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.CHALK_BRICK_STAIRS.get()), List.of(
                SWCompatRUBlocks.CHALK_BRICK_WALL.item()
        ));
        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.CHALK_STAIRS.get()), List.of(
                SWCompatRUBlocks.CHALK_WALL.item(),
                SWCompatRUBlocks.COBBLED_CHALK.item(),
                SWCompatRUBlocks.COBBLED_CHALK_SLAB.item(),
                SWCompatRUBlocks.COBBLED_CHALK_STAIRS.item(),
                SWCompatRUBlocks.COBBLED_CHALK_WALL.item()
        ));
        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.POLISHED_CHALK_STAIRS.get()), List.of(
                SWCompatRUBlocks.POLISHED_CHALK_WALL.item(),
                SWCompatRUBlocks.POLISHED_CHALK_PRESSURE_PLATE.item(),
                SWCompatRUBlocks.POLISHED_CHALK_BUTTON.item(),
                SWCompatRUBlocks.CHALK_TILES.item(),
                SWCompatRUBlocks.CHALK_TILE_SLAB.item(),
                SWCompatRUBlocks.CHALK_TILE_STAIRS.item(),
                SWCompatRUBlocks.CHALK_TILE_WALL.item(),
                SWCompatRUBlocks.CHALK_TILE_FENCE.item(),
                SWCompatRUBlocks.CHALK_TILE_FENCE_GATE.item(),
                SWCompatRUBlocks.MOSSY_CHALK.item(),
                SWCompatRUBlocks.MOSSY_CHALK_BRICKS.item(),
                SWCompatRUBlocks.MOSSY_CHALK_BRICK_SLAB.item(),
                SWCompatRUBlocks.MOSSY_CHALK_BRICK_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_CHALK_BRICK_WALL.item(),
                SWCompatRUBlocks.MOSSY_CHALK_PILLAR.item(),
                SWCompatRUBlocks.MOSSY_CHALK_SLAB.item(),
                SWCompatRUBlocks.MOSSY_CHALK_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_CHALK_WALL.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_CHALK_SLAB.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_CHALK_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_CHALK_WALL.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_CHALK.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_CHALK_SLAB.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_CHALK_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_CHALK_WALL.item(),
                SWCompatRUBlocks.MOSSY_CHALK_TILES.item(),
                SWCompatRUBlocks.MOSSY_CHALK_TILE_SLAB.item(),
                SWCompatRUBlocks.MOSSY_CHALK_TILE_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_CHALK_TILE_WALL.item(),
                SWCompatRUBlocks.MOSSY_CHALK_TILE_FENCE.item(),
                SWCompatRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.ARGILLITE.get()), List.of(

                SWCompatRUBlocks.ARGILLITE_BRICKS.item(),
                SWCompatRUBlocks.ARGILLITE_BRICK_SLAB.item(),
                SWCompatRUBlocks.ARGILLITE_BRICK_STAIRS.item(),
                SWCompatRUBlocks.ARGILLITE_BRICK_WALL.item(),
                SWCompatRUBlocks.ARGILLITE_SLAB.item(),
                SWCompatRUBlocks.ARGILLITE_STAIRS.item(),
                SWCompatRUBlocks.ARGILLITE_WALL.item(),
                SWCompatRUBlocks.COBBLED_ARGILLITE.item(),
                SWCompatRUBlocks.COBBLED_ARGILLITE_SLAB.item(),
                SWCompatRUBlocks.COBBLED_ARGILLITE_STAIRS.item(),
                SWCompatRUBlocks.COBBLED_ARGILLITE_WALL.item(),
                SWCompatRUBlocks.POLISHED_ARGILLITE.item(),
                SWCompatRUBlocks.POLISHED_ARGILLITE_SLAB.item(),
                SWCompatRUBlocks.POLISHED_ARGILLITE_STAIRS.item(),
                SWCompatRUBlocks.POLISHED_ARGILLITE_WALL.item(),
                SWCompatRUBlocks.POLISHED_ARGILLITE_PRESSURE_PLATE.item(),
                SWCompatRUBlocks.POLISHED_ARGILLITE_BUTTON.item(),
                SWCompatRUBlocks.ARGILLITE_TILES.item(),
                SWCompatRUBlocks.ARGILLITE_TILE_SLAB.item(),
                SWCompatRUBlocks.ARGILLITE_TILE_STAIRS.item(),
                SWCompatRUBlocks.ARGILLITE_TILE_WALL.item(),
                SWCompatRUBlocks.ARGILLITE_TILE_FENCE.item(),
                SWCompatRUBlocks.ARGILLITE_TILE_FENCE_GATE.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_BRICK_SLAB.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_BRICK_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_BRICK_WALL.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_SLAB.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_WALL.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_SLAB.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_WALL.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_SLAB.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_WALL.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_SLAB.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_STAIRS.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_WALL.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.item(),
                SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.item(),
                SWCompatRUBlocks.CHALK_COAL_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_COAL_ORE.item(),
                SWCompatRUBlocks.CHALK_IRON_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_IRON_ORE.item(),
                SWCompatRUBlocks.CHALK_COPPER_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_COPPER_ORE.item(),
                SWCompatRUBlocks.CHALK_GOLD_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_GOLD_ORE.item(),
                SWCompatRUBlocks.CHALK_REDSTONE_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_REDSTONE_ORE.item(),
                SWCompatRUBlocks.CHALK_EMERALD_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_EMERALD_ORE.item(),
                SWCompatRUBlocks.CHALK_LAPIS_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_LAPIS_ORE.item(),
                SWCompatRUBlocks.CHALK_DIAMOND_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_DIAMOND_ORE.item(),
                SWCompatRUBlocks.CHALK_MALACHITE_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_MALACHITE_ORE.item()
        ));

        addAfterToTab(REGIONS_UNEXPLORED, () -> new ItemStack(RUBlocks.COBALT_OBSIDIAN.get()), List.of(
                SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_BRICK_SLAB.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_BRICK_STAIRS.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_BRICK_WALL.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_SLAB.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_STAIRS.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_WALL.item(),
                SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.item(),
                SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_SLAB.item(),
                SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_STAIRS.item(),
                SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_WALL.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_SLAB.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_STAIRS.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_WALL.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.item(),
                SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_COAL_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_COAL_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_COAL_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_IRON_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_IRON_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_IRON_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_COPPER_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_COPPER_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_COPPER_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_GOLD_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_GOLD_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_GOLD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_REDSTONE_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_REDSTONE_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_REDSTONE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_EMERALD_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_EMERALD_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_EMERALD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_LAPIS_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_LAPIS_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_LAPIS_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_DIAMOND_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_DIAMOND_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_DIAMOND_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(SWBlocks.BASALT_MALACHITE_ORE.item().get()), List.of(
                SWCompatRUBlocks.CHALK_MALACHITE_ORE.item(),
                SWCompatRUBlocks.ARGILLITE_MALACHITE_ORE.item()
        ));
    }
}
