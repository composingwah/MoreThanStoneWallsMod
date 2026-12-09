package stonewall.data;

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
import stonewall.Constants;
import stonewall.config.SWConfigAccess;
import stonewall.registry.SWBlocks;
import stonewall.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import stonewall.registry.compat.RegionsUnexplored.SWCompatRUBlocks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class SWCobbledVariantDrops {
    private SWCobbledVariantDrops() {
    }

    public static final Map<Block, Item> MAPPINGS = new HashMap<>();

    public static void init() {
        if (!MAPPINGS.isEmpty()) return;

        MAPPINGS.put(Blocks.ANDESITE, SWBlocks.COBBLED_ANDESITE.item().get());
        MAPPINGS.put(Blocks.CALCITE, SWBlocks.COBBLED_CALCITE.item().get());
        MAPPINGS.put(Blocks.DIORITE, SWBlocks.COBBLED_DIORITE.item().get());
        MAPPINGS.put(Blocks.DRIPSTONE_BLOCK, SWBlocks.COBBLED_DRIPSTONE.item().get());
        MAPPINGS.put(Blocks.GRANITE, SWBlocks.COBBLED_GRANITE.item().get());
        MAPPINGS.put(Blocks.TUFF, SWBlocks.COBBLED_TUFF.item().get());

        MAPPINGS.put(SWBlocks.MOSSY_STONE.block().get(), Items.MOSSY_COBBLESTONE);
        MAPPINGS.put(SWBlocks.MOSSY_DEEPSLATE.block().get(), SWBlocks.MOSSY_COBBLED_DEEPSLATE.item().get());
        MAPPINGS.put(SWBlocks.MOSSY_ANDESITE.block().get(), SWBlocks.MOSSY_COBBLED_ANDESITE.item().get());
        MAPPINGS.put(SWBlocks.MOSSY_CALCITE.block().get(), SWBlocks.MOSSY_COBBLED_CALCITE.item().get());
        MAPPINGS.put(SWBlocks.MOSSY_DIORITE.block().get(), SWBlocks.MOSSY_COBBLED_DIORITE.item().get());
        MAPPINGS.put(SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get(), SWBlocks.MOSSY_COBBLED_DRIPSTONE.item().get());
        MAPPINGS.put(SWBlocks.MOSSY_GRANITE.block().get(), SWBlocks.MOSSY_COBBLED_GRANITE.item().get());
        MAPPINGS.put(SWBlocks.MOSSY_TUFF.block().get(), SWBlocks.MOSSY_COBBLED_TUFF.item().get());
        if (SWConfigAccess.ruCompat()) {
            addOptional(Constants.REGIONS_UE_ID, "argillite", SWCompatRUBlocks.COBBLED_ARGILLITE.item().get());
            addOptional(Constants.REGIONS_UE_ID, "chalk", SWCompatRUBlocks.COBBLED_CHALK.item().get());

            MAPPINGS.put(SWCompatRUBlocks.MOSSY_ARGILLITE.block().get(), SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get());
            MAPPINGS.put(SWCompatRUBlocks.MOSSY_CHALK.block().get(), SWCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get());
        }
        if (SWConfigAccess.naturesSpiritCompat()) {
            addOptional(Constants.NATURES_SPIRIT_ID, "chert", SWCompatNSBlocks.COBBLED_CHERT.item().get());

            MAPPINGS.put(SWCompatNSBlocks.MOSSY_CHERT.block().get(), SWCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get());

            BuiltInRegistries.ITEM
                    .getOptional(Identifier.fromNamespaceAndPath(Constants.NATURES_SPIRIT_ID, "mossy_cobbled_travertine"))
                    .ifPresent(item -> MAPPINGS.put(SWCompatNSBlocks.MOSSY_TRAVERTINE.block().get(), item));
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
        if (!SWConfigAccess.extraCobblestoneDrops()) return null;
        if (drops.isEmpty()) return null;
        if (tool != null && EnchantmentHelper.getItemEnchantmentLevel(silkTouch.get(), tool) > 0) return null;

        return List.of(new ItemStack(newDrop));
    }
}
