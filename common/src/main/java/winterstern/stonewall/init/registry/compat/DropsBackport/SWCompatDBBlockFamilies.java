package winterstern.stonewall.init.registry.compat.DropsBackport;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.rebel459.drops_backport.registry.DBBlocks;

import java.util.Map;
import java.util.stream.Stream;

public class SWCompatDBBlockFamilies {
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
        return BLOCK_BLOCK_FAMILY_MAP.values().stream();
    }

    public static final BlockFamily POLISHED_SULFUR = familyBuilder(DBBlocks.POLISHED_SULFUR.getBase().asBlock())
            .button(SWCompatDBBlocks.POLISHED_SULFUR_BUTTON.block().get())
            .pressurePlate(SWCompatDBBlocks.POLISHED_SULFUR_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SULFUR_TILES = familyBuilder(SWCompatDBBlocks.SULFUR_TILES.block().get())
            .stairs(SWCompatDBBlocks.SULFUR_TILE_STAIRS.block().get())
            .slab(SWCompatDBBlocks.SULFUR_TILE_SLAB.block().get())
            .wall(SWCompatDBBlocks.SULFUR_TILE_WALL.block().get())
            .fence(SWCompatDBBlocks.SULFUR_TILE_FENCE.block().get())
            .fenceGate(SWCompatDBBlocks.SULFUR_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily POLISHED_CINNABAR = familyBuilder(DBBlocks.POLISHED_CINNABAR.getBase().asBlock())
            .button(SWCompatDBBlocks.POLISHED_CINNABAR_BUTTON.block().get())
            .pressurePlate(SWCompatDBBlocks.POLISHED_CINNABAR_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CINNABAR_TILES = familyBuilder(SWCompatDBBlocks.CINNABAR_TILES.block().get())
            .stairs(SWCompatDBBlocks.CINNABAR_TILE_STAIRS.block().get())
            .slab(SWCompatDBBlocks.CINNABAR_TILE_SLAB.block().get())
            .wall(SWCompatDBBlocks.CINNABAR_TILE_WALL.block().get())
            .fence(SWCompatDBBlocks.CINNABAR_TILE_FENCE.block().get())
            .fenceGate(SWCompatDBBlocks.CINNABAR_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
