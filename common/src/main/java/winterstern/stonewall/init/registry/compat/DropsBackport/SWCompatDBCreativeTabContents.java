package winterstern.stonewall.init.registry.compat.DropsBackport;


import biomesoplenty.api.item.BOPItems;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.rebel459.drops_backport.registry.DBBlocks;
import net.regions_unexplored.registry.RUBlocks;
import winterstern.stonewall.Constants;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.types.IRegistryHelper;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

public final class SWCompatDBCreativeTabContents {
    private SWCompatDBCreativeTabContents() {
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
        addBeforeToTab(BUILDING_BLOCKS, () -> {
            assert DBBlocks.POLISHED_SULFUR.getWall() != null;
            return new ItemStack(DBBlocks.POLISHED_SULFUR.getWall());
        }, List.of(
                SWCompatDBBlocks.POLISHED_SULFUR_PRESSURE_PLATE.item(),
                SWCompatDBBlocks.POLISHED_SULFUR_BUTTON.item(),
                SWCompatDBBlocks.SULFUR_TILES.item(),
                SWCompatDBBlocks.SULFUR_TILE_STAIRS.item(),
                SWCompatDBBlocks.SULFUR_TILE_SLAB.item(),
                SWCompatDBBlocks.SULFUR_TILE_WALL.item(),
                SWCompatDBBlocks.SULFUR_TILE_FENCE.item(),
                SWCompatDBBlocks.SULFUR_TILE_FENCE_GATE.item()
        ));
        addBeforeToTab(BUILDING_BLOCKS, () -> {
            assert DBBlocks.POLISHED_CINNABAR.getWall() != null;
            return new ItemStack(DBBlocks.POLISHED_CINNABAR.getWall());
        }, List.of(
                SWCompatDBBlocks.POLISHED_CINNABAR_PRESSURE_PLATE.item(),
                SWCompatDBBlocks.POLISHED_CINNABAR_BUTTON.item(),
                SWCompatDBBlocks.CINNABAR_TILES.item(),
                SWCompatDBBlocks.CINNABAR_TILE_STAIRS.item(),
                SWCompatDBBlocks.CINNABAR_TILE_SLAB.item(),
                SWCompatDBBlocks.CINNABAR_TILE_WALL.item(),
                SWCompatDBBlocks.CINNABAR_TILE_FENCE.item(),
                SWCompatDBBlocks.CINNABAR_TILE_FENCE_GATE.item()
        ));
    }
}
