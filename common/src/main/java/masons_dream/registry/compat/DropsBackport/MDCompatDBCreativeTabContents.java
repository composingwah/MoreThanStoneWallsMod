package masons_dream.registry.compat.DropsBackport;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.rebel459.drops_backport.registry.DBBlocks;
import masons_dream.services.Services;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings({"SameParameterValue"})
public final class MDCompatDBCreativeTabContents {
    private MDCompatDBCreativeTabContents() {
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
    }

    public static final ResourceKey<CreativeModeTab> BUILDING_BLOCKS = vanillaTab("building_blocks");



    private static void addBeforeToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.BEFORE, anchor, entries);
    }

    public static void modifyTabs() {
        addBeforeToTab(BUILDING_BLOCKS, () -> {
            assert DBBlocks.POLISHED_SULFUR.getWall() != null;
            return new ItemStack(DBBlocks.POLISHED_SULFUR.getWall());
        }, List.of(
                MDCompatDBBlocks.POLISHED_SULFUR_PRESSURE_PLATE.item(),
                MDCompatDBBlocks.POLISHED_SULFUR_BUTTON.item(),
                MDCompatDBBlocks.SULFUR_TILES.item(),
                MDCompatDBBlocks.SULFUR_TILE_STAIRS.item(),
                MDCompatDBBlocks.SULFUR_TILE_SLAB.item(),
                MDCompatDBBlocks.SULFUR_TILE_WALL.item(),
                MDCompatDBBlocks.SULFUR_TILE_FENCE.item(),
                MDCompatDBBlocks.SULFUR_TILE_FENCE_GATE.item()
        ));
        addBeforeToTab(BUILDING_BLOCKS, () -> {
            assert DBBlocks.POLISHED_CINNABAR.getWall() != null;
            return new ItemStack(DBBlocks.POLISHED_CINNABAR.getWall());
        }, List.of(
                MDCompatDBBlocks.POLISHED_CINNABAR_PRESSURE_PLATE.item(),
                MDCompatDBBlocks.POLISHED_CINNABAR_BUTTON.item(),
                MDCompatDBBlocks.CINNABAR_TILES.item(),
                MDCompatDBBlocks.CINNABAR_TILE_STAIRS.item(),
                MDCompatDBBlocks.CINNABAR_TILE_SLAB.item(),
                MDCompatDBBlocks.CINNABAR_TILE_WALL.item(),
                MDCompatDBBlocks.CINNABAR_TILE_FENCE.item(),
                MDCompatDBBlocks.CINNABAR_TILE_FENCE_GATE.item()
        ));
    }
}
