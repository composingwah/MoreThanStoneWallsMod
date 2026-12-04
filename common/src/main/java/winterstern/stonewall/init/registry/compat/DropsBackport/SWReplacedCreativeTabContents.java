package winterstern.stonewall.init.registry.compat.DropsBackport;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.types.IRegistryHelper;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

public class SWReplacedCreativeTabContents {
    private SWReplacedCreativeTabContents() {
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

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Blocks.PINK_CONCRETE), List.of(

                SWReplacedBlocks.WHITE_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.LIGHT_GRAY_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.GRAY_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.BLACK_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.BROWN_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.RED_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.ORANGE_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.YELLOW_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.LIME_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.GREEN_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.CYAN_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.LIGHT_BLUE_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.BLUE_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.PURPLE_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.MAGENTA_CONCRETE_STAIRS.item(),
                SWReplacedBlocks.PINK_CONCRETE_STAIRS.item(),

                SWReplacedBlocks.WHITE_CONCRETE_SLAB.item(),
                SWReplacedBlocks.LIGHT_GRAY_CONCRETE_SLAB.item(),
                SWReplacedBlocks.GRAY_CONCRETE_SLAB.item(),
                SWReplacedBlocks.BLACK_CONCRETE_SLAB.item(),
                SWReplacedBlocks.BROWN_CONCRETE_SLAB.item(),
                SWReplacedBlocks.RED_CONCRETE_SLAB.item(),
                SWReplacedBlocks.ORANGE_CONCRETE_SLAB.item(),
                SWReplacedBlocks.YELLOW_CONCRETE_SLAB.item(),
                SWReplacedBlocks.LIME_CONCRETE_SLAB.item(),
                SWReplacedBlocks.GREEN_CONCRETE_SLAB.item(),
                SWReplacedBlocks.CYAN_CONCRETE_SLAB.item(),
                SWReplacedBlocks.LIGHT_BLUE_CONCRETE_SLAB.item(),
                SWReplacedBlocks.BLUE_CONCRETE_SLAB.item(),
                SWReplacedBlocks.PURPLE_CONCRETE_SLAB.item(),
                SWReplacedBlocks.MAGENTA_CONCRETE_SLAB.item(),
                SWReplacedBlocks.PINK_CONCRETE_SLAB.item()
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Blocks.PINK_WOOL), List.of(

                SWReplacedBlocks.WHITE_WOOL_STAIRS.item(),
                SWReplacedBlocks.LIGHT_GRAY_WOOL_STAIRS.item(),
                SWReplacedBlocks.GRAY_WOOL_STAIRS.item(),
                SWReplacedBlocks.BLACK_WOOL_STAIRS.item(),
                SWReplacedBlocks.BROWN_WOOL_STAIRS.item(),
                SWReplacedBlocks.RED_WOOL_STAIRS.item(),
                SWReplacedBlocks.ORANGE_WOOL_STAIRS.item(),
                SWReplacedBlocks.YELLOW_WOOL_STAIRS.item(),
                SWReplacedBlocks.LIME_WOOL_STAIRS.item(),
                SWReplacedBlocks.GREEN_WOOL_STAIRS.item(),
                SWReplacedBlocks.CYAN_WOOL_STAIRS.item(),
                SWReplacedBlocks.LIGHT_BLUE_WOOL_STAIRS.item(),
                SWReplacedBlocks.BLUE_WOOL_STAIRS.item(),
                SWReplacedBlocks.PURPLE_WOOL_STAIRS.item(),
                SWReplacedBlocks.MAGENTA_WOOL_STAIRS.item(),
                SWReplacedBlocks.PINK_WOOL_STAIRS.item(),

                SWReplacedBlocks.WHITE_WOOL_SLAB.item(),
                SWReplacedBlocks.LIGHT_GRAY_WOOL_SLAB.item(),
                SWReplacedBlocks.GRAY_WOOL_SLAB.item(),
                SWReplacedBlocks.BLACK_WOOL_SLAB.item(),
                SWReplacedBlocks.BROWN_WOOL_SLAB.item(),
                SWReplacedBlocks.RED_WOOL_SLAB.item(),
                SWReplacedBlocks.ORANGE_WOOL_SLAB.item(),
                SWReplacedBlocks.YELLOW_WOOL_SLAB.item(),
                SWReplacedBlocks.LIME_WOOL_SLAB.item(),
                SWReplacedBlocks.GREEN_WOOL_SLAB.item(),
                SWReplacedBlocks.CYAN_WOOL_SLAB.item(),
                SWReplacedBlocks.LIGHT_BLUE_WOOL_SLAB.item(),
                SWReplacedBlocks.BLUE_WOOL_SLAB.item(),
                SWReplacedBlocks.PURPLE_WOOL_SLAB.item(),
                SWReplacedBlocks.MAGENTA_WOOL_SLAB.item(),
                SWReplacedBlocks.PINK_WOOL_SLAB.item()
        ));
    }
}
