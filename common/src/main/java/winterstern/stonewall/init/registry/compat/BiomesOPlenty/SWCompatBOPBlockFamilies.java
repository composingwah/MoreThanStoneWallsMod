package winterstern.stonewall.init.registry.compat.BiomesOPlenty;

import biomesoplenty.api.block.BOPBlocks;
import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.stream.Stream;

public class SWCompatBOPBlockFamilies {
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

    public static final BlockFamily SMOOTH_WHITE_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_WHITE_SANDSTONE)
            .wall(SWCompatBOPBlocks.SMOOTH_WHITE_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_WHITE_SANDSTONE = familyBuilder(BOPBlocks.CUT_WHITE_SANDSTONE)
            .bricks(SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_STAIRS.block().get())
            .wall(SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_WALL.block().get())
            .button(SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_BUTTON.block().get())
            .pressurePlate(SWCompatBOPBlocks.CUT_WHITE_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_SANDSTONE_BRICKS = familyBuilder(SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get())
            .bricks(SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get())
            .cracked(SWCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.WHITE_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.WHITE_SANDSTONE_BRICK_SLAB.block().get())
            .wall(SWCompatBOPBlocks.WHITE_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_SANDSTONE_TILES = familyBuilder(SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get())
            .cracked(SWCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_TILES.block().get())
            .stairs(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_SLAB.block().get())
            .wall(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_WALL.block().get())
            .fence(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(SWCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_ORANGE_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_ORANGE_SANDSTONE)
            .wall(SWCompatBOPBlocks.SMOOTH_ORANGE_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_ORANGE_SANDSTONE = familyBuilder(BOPBlocks.CUT_ORANGE_SANDSTONE)
            .bricks(SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_STAIRS.block().get())
            .wall(SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_WALL.block().get())
            .button(SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_BUTTON.block().get())
            .pressurePlate(SWCompatBOPBlocks.CUT_ORANGE_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_SANDSTONE_BRICKS = familyBuilder(SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get())
            .bricks(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get())
            .cracked(SWCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_SLAB.block().get())
            .wall(SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_SANDSTONE_TILES = familyBuilder(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get())
            .cracked(SWCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_TILES.block().get())
            .stairs(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_SLAB.block().get())
            .wall(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_WALL.block().get())
            .fence(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(SWCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BLACK_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_BLACK_SANDSTONE)
            .wall(SWCompatBOPBlocks.SMOOTH_BLACK_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_BLACK_SANDSTONE = familyBuilder(BOPBlocks.CUT_BLACK_SANDSTONE)
            .bricks(SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_STAIRS.block().get())
            .wall(SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_WALL.block().get())
            .button(SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_BUTTON.block().get())
            .pressurePlate(SWCompatBOPBlocks.CUT_BLACK_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_SANDSTONE_BRICKS = familyBuilder(SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get())
            .bricks(SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get())
            .cracked(SWCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.BLACK_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.BLACK_SANDSTONE_BRICK_SLAB.block().get())
            .wall(SWCompatBOPBlocks.BLACK_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_SANDSTONE_TILES = familyBuilder(SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get())
            .cracked(SWCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_TILES.block().get())
            .stairs(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_SLAB.block().get())
            .wall(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_WALL.block().get())
            .fence(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(SWCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BRIMSTONE = familyBuilder(BOPBlocks.BRIMSTONE)
            .stairs(SWCompatBOPBlocks.BRIMSTONE_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.BRIMSTONE_SLAB.block().get())
            .wall(SWCompatBOPBlocks.BRIMSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BRIMSTONE = familyBuilder(SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get())
            .stairs(SWCompatBOPBlocks.SMOOTH_BRIMSTONE_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.SMOOTH_BRIMSTONE_SLAB.block().get())
            .wall(SWCompatBOPBlocks.SMOOTH_BRIMSTONE_WALL.block().get())
            .button(SWCompatBOPBlocks.SMOOTH_BRIMSTONE_BUTTON.block().get())
            .pressurePlate(SWCompatBOPBlocks.SMOOTH_BRIMSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BRIMSTONE_TILES = familyBuilder(SWCompatBOPBlocks.BRIMSTONE_TILES.block().get())
            .stairs(SWCompatBOPBlocks.BRIMSTONE_TILE_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.BRIMSTONE_TILE_SLAB.block().get())
            .wall(SWCompatBOPBlocks.BRIMSTONE_TILE_WALL.block().get())
            .fence(SWCompatBOPBlocks.BRIMSTONE_TILE_FENCE.block().get())
            .fenceGate(SWCompatBOPBlocks.BRIMSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ROSE_QUARTZ = familyBuilder(BOPBlocks.ROSE_QUARTZ_BLOCK)
            .stairs(SWCompatBOPBlocks.ROSE_QUARTZ_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.ROSE_QUARTZ_SLAB.block().get())
            .wall(SWCompatBOPBlocks.ROSE_QUARTZ_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ROSE_QUARTZ = familyBuilder(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get())
            .bricks(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get())
            .chiseled(SWCompatBOPBlocks.CHISELED_ROSE_QUARTZ_BLOCK.block().get())
            .stairs(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_SLAB.block().get())
            .wall(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_WALL.block().get())
            .fence(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.block().get())
            .fenceGate(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.block().get())
            .button(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BUTTON.block().get())
            .pressurePlate(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ROSE_QUARTZ_BRICKS = familyBuilder(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_SLAB.block().get())
            .wall(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ROSE_QUARTZ_ADORNED_BRICKS = familyBuilder(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get())
            .stairs(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_STAIRS.block().get())
            .slab(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_SLAB.block().get())
            .wall(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_WALL.block().get())
            .fence(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
