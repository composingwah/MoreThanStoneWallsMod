package winterstern.stonewall.init.registry.compat.RU;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.regions_unexplored.registry.RUBlocks;
import winterstern.stonewall.CommonClass;

import java.util.Map;
import java.util.stream.Stream;

public class ModRUBlockFamilies {
    public static final Map<Block, BlockFamily> BLOCK_BLOCK_FAMILY_MAP = Maps.<Block, BlockFamily>newHashMap();

    private static BlockFamily.Builder familyBuilder(Block baseBlock) {
        BlockFamily.Builder blockFamily$Builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = BLOCK_BLOCK_FAMILY_MAP.put(baseBlock, blockFamily$Builder.getFamily());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + String.valueOf(BuiltInRegistries.BLOCK.getKey(baseBlock)));
        } else {
            return blockFamily$Builder;
        }
    }

    public static Stream<BlockFamily> getAllFamilies() {
        if (CommonClass.regionsUELoaded()) return BLOCK_BLOCK_FAMILY_MAP.values().stream();
        else return null;
    }

    public static final BlockFamily ARGILITE = familyBuilder(RUBlocks.ARGILLITE.get())
            .stairs(ModRUBlocks.ARGILITE_STAIRS.block().get())
            .slab(ModRUBlocks.ARGILITE_SLAB.block().get())
            .wall(ModRUBlocks.ARGILITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
}
