package masons_dream.registry.compat.DropsBackport;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import masons_dream.services.Services;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings({"SameParameterValue"})
public class MDReplacedCreativeTabContents {
    private MDReplacedCreativeTabContents() {
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
    }

    public static final ResourceKey<CreativeModeTab> COLORED_BLOCKS = vanillaTab("colored_blocks");


    private static void addAfterToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.AFTER, anchor, entries.reversed());
    }

    public static void modifyTabs() {

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Blocks.PINK_CONCRETE), List.of(

                MDReplacedBlocks.WHITE_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.LIGHT_GRAY_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.GRAY_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.BLACK_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.BROWN_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.RED_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.ORANGE_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.YELLOW_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.LIME_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.GREEN_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.CYAN_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.LIGHT_BLUE_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.BLUE_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.PURPLE_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.MAGENTA_CONCRETE_STAIRS.item(),
                MDReplacedBlocks.PINK_CONCRETE_STAIRS.item(),

                MDReplacedBlocks.WHITE_CONCRETE_SLAB.item(),
                MDReplacedBlocks.LIGHT_GRAY_CONCRETE_SLAB.item(),
                MDReplacedBlocks.GRAY_CONCRETE_SLAB.item(),
                MDReplacedBlocks.BLACK_CONCRETE_SLAB.item(),
                MDReplacedBlocks.BROWN_CONCRETE_SLAB.item(),
                MDReplacedBlocks.RED_CONCRETE_SLAB.item(),
                MDReplacedBlocks.ORANGE_CONCRETE_SLAB.item(),
                MDReplacedBlocks.YELLOW_CONCRETE_SLAB.item(),
                MDReplacedBlocks.LIME_CONCRETE_SLAB.item(),
                MDReplacedBlocks.GREEN_CONCRETE_SLAB.item(),
                MDReplacedBlocks.CYAN_CONCRETE_SLAB.item(),
                MDReplacedBlocks.LIGHT_BLUE_CONCRETE_SLAB.item(),
                MDReplacedBlocks.BLUE_CONCRETE_SLAB.item(),
                MDReplacedBlocks.PURPLE_CONCRETE_SLAB.item(),
                MDReplacedBlocks.MAGENTA_CONCRETE_SLAB.item(),
                MDReplacedBlocks.PINK_CONCRETE_SLAB.item()
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Blocks.PINK_WOOL), List.of(

                MDReplacedBlocks.WHITE_WOOL_STAIRS.item(),
                MDReplacedBlocks.LIGHT_GRAY_WOOL_STAIRS.item(),
                MDReplacedBlocks.GRAY_WOOL_STAIRS.item(),
                MDReplacedBlocks.BLACK_WOOL_STAIRS.item(),
                MDReplacedBlocks.BROWN_WOOL_STAIRS.item(),
                MDReplacedBlocks.RED_WOOL_STAIRS.item(),
                MDReplacedBlocks.ORANGE_WOOL_STAIRS.item(),
                MDReplacedBlocks.YELLOW_WOOL_STAIRS.item(),
                MDReplacedBlocks.LIME_WOOL_STAIRS.item(),
                MDReplacedBlocks.GREEN_WOOL_STAIRS.item(),
                MDReplacedBlocks.CYAN_WOOL_STAIRS.item(),
                MDReplacedBlocks.LIGHT_BLUE_WOOL_STAIRS.item(),
                MDReplacedBlocks.BLUE_WOOL_STAIRS.item(),
                MDReplacedBlocks.PURPLE_WOOL_STAIRS.item(),
                MDReplacedBlocks.MAGENTA_WOOL_STAIRS.item(),
                MDReplacedBlocks.PINK_WOOL_STAIRS.item(),

                MDReplacedBlocks.WHITE_WOOL_SLAB.item(),
                MDReplacedBlocks.LIGHT_GRAY_WOOL_SLAB.item(),
                MDReplacedBlocks.GRAY_WOOL_SLAB.item(),
                MDReplacedBlocks.BLACK_WOOL_SLAB.item(),
                MDReplacedBlocks.BROWN_WOOL_SLAB.item(),
                MDReplacedBlocks.RED_WOOL_SLAB.item(),
                MDReplacedBlocks.ORANGE_WOOL_SLAB.item(),
                MDReplacedBlocks.YELLOW_WOOL_SLAB.item(),
                MDReplacedBlocks.LIME_WOOL_SLAB.item(),
                MDReplacedBlocks.GREEN_WOOL_SLAB.item(),
                MDReplacedBlocks.CYAN_WOOL_SLAB.item(),
                MDReplacedBlocks.LIGHT_BLUE_WOOL_SLAB.item(),
                MDReplacedBlocks.BLUE_WOOL_SLAB.item(),
                MDReplacedBlocks.PURPLE_WOOL_SLAB.item(),
                MDReplacedBlocks.MAGENTA_WOOL_SLAB.item(),
                MDReplacedBlocks.PINK_WOOL_SLAB.item()
        ));
    }
}
