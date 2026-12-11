package masons_dream.data;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import masons_dream.Constants;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class MDCobbledVariantDrops {
    private MDCobbledVariantDrops() {
    }

    public static final Map<Block, Item> MAPPINGS = new HashMap<>();

    public static void init() {
        if (!MAPPINGS.isEmpty()) return;

        MAPPINGS.put(Blocks.ANDESITE, MDBlocks.COBBLED_ANDESITE.item().get());
        MAPPINGS.put(Blocks.CALCITE, MDBlocks.COBBLED_CALCITE.item().get());
        MAPPINGS.put(Blocks.DIORITE, MDBlocks.COBBLED_DIORITE.item().get());
        MAPPINGS.put(Blocks.DRIPSTONE_BLOCK, MDBlocks.COBBLED_DRIPSTONE.item().get());
        MAPPINGS.put(Blocks.GRANITE, MDBlocks.COBBLED_GRANITE.item().get());
        MAPPINGS.put(Blocks.TUFF, MDBlocks.COBBLED_TUFF.item().get());

        MAPPINGS.put(MDBlocks.MOSSY_STONE.block().get(), Items.MOSSY_COBBLESTONE);
        MAPPINGS.put(MDBlocks.MOSSY_DEEPSLATE.block().get(), MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get());
        MAPPINGS.put(MDBlocks.MOSSY_ANDESITE.block().get(), MDBlocks.MOSSY_COBBLED_ANDESITE.item().get());
        MAPPINGS.put(MDBlocks.MOSSY_CALCITE.block().get(), MDBlocks.MOSSY_COBBLED_CALCITE.item().get());
        MAPPINGS.put(MDBlocks.MOSSY_DIORITE.block().get(), MDBlocks.MOSSY_COBBLED_DIORITE.item().get());
        MAPPINGS.put(MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get(), MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get());
        MAPPINGS.put(MDBlocks.MOSSY_GRANITE.block().get(), MDBlocks.MOSSY_COBBLED_GRANITE.item().get());
        MAPPINGS.put(MDBlocks.MOSSY_TUFF.block().get(), MDBlocks.MOSSY_COBBLED_TUFF.item().get());
        if (MDConfigAccess.ruCompat()) {
            addOptional(Constants.REGIONS_UE_ID, "argillite", MDCompatRUBlocks.COBBLED_ARGILLITE.item().get());
            addOptional(Constants.REGIONS_UE_ID, "chalk", MDCompatRUBlocks.COBBLED_CHALK.item().get());

            MAPPINGS.put(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get(), MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get());
            MAPPINGS.put(MDCompatRUBlocks.MOSSY_CHALK.block().get(), MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get());
        }
        if (MDConfigAccess.naturesSpiritCompat()) {
            addOptional(Constants.NATURES_SPIRIT_ID, "chert", MDCompatNSBlocks.COBBLED_CHERT.item().get());

            MAPPINGS.put(MDCompatNSBlocks.MOSSY_CHERT.block().get(), MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get());

            BuiltInRegistries.ITEM
                    .getOptional(Identifier.fromNamespaceAndPath(Constants.NATURES_SPIRIT_ID, "mossy_cobbled_travertine"))
                    .ifPresent(item -> MAPPINGS.put(MDCompatNSBlocks.MOSSY_TRAVERTINE.block().get(), item));
        }
    }

    private static void addOptional(String namespace, String path, Item cobbled) {
        BuiltInRegistries.BLOCK
                .getOptional(Identifier.fromNamespaceAndPath(namespace, path))
                .ifPresent(block -> MAPPINGS.put(block, cobbled));
    }

    public static List<ItemStack> apply(List<ItemStack> drops, BlockState state, ItemInstance tool, Supplier<Holder<Enchantment>> silkTouch) {
        Item newDrop = MAPPINGS.get(state.getBlock());
        if (newDrop == null) return null;
        if (!MDConfigAccess.extraCobblestoneDrops()) return null;
        if (drops.isEmpty()) return null;
        if (tool != null && EnchantmentHelper.getItemEnchantmentLevel(silkTouch.get(), tool) > 0) return null;

        return List.of(new ItemStack(newDrop));
    }
}
