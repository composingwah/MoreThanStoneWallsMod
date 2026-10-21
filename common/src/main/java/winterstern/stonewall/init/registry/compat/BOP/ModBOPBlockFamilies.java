package winterstern.stonewall.init.registry.compat.BOP;

import biomesoplenty.api.block.BOPBlocks;
import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.stream.Stream;

public class ModBOPBlockFamilies {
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
            .wall(ModBOPBlocks.SMOOTH_WHITE_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_WHITE_SANDSTONE = familyBuilder(BOPBlocks.CUT_WHITE_SANDSTONE)
            .bricks(ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get())
            .stairs(ModBOPBlocks.CUT_WHITE_SANDSTONE_STAIRS.block().get())
            .wall(ModBOPBlocks.CUT_WHITE_SANDSTONE_WALL.block().get())
            .button(ModBOPBlocks.CUT_WHITE_SANDSTONE_BUTTON.block().get())
            .pressurePlate(ModBOPBlocks.CUT_WHITE_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_SANDSTONE_BRICKS = familyBuilder(ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get())
            .bricks(ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get())
            .cracked(ModBOPBlocks.CRACKED_WHITE_SANDSTONE_BRICKS.block().get())
            .stairs(ModBOPBlocks.WHITE_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(ModBOPBlocks.WHITE_SANDSTONE_BRICK_SLAB.block().get())
            .wall(ModBOPBlocks.WHITE_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_SANDSTONE_TILES = familyBuilder(ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get())
            .cracked(ModBOPBlocks.CRACKED_WHITE_SANDSTONE_TILES.block().get())
            .stairs(ModBOPBlocks.WHITE_SANDSTONE_TILE_STAIRS.block().get())
            .slab(ModBOPBlocks.WHITE_SANDSTONE_TILE_SLAB.block().get())
            .wall(ModBOPBlocks.WHITE_SANDSTONE_TILE_WALL.block().get())
            .fence(ModBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_ORANGE_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_ORANGE_SANDSTONE)
            .wall(ModBOPBlocks.SMOOTH_ORANGE_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_ORANGE_SANDSTONE = familyBuilder(BOPBlocks.CUT_ORANGE_SANDSTONE)
            .bricks(ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get())
            .stairs(ModBOPBlocks.CUT_ORANGE_SANDSTONE_STAIRS.block().get())
            .wall(ModBOPBlocks.CUT_ORANGE_SANDSTONE_WALL.block().get())
            .button(ModBOPBlocks.CUT_ORANGE_SANDSTONE_BUTTON.block().get())
            .pressurePlate(ModBOPBlocks.CUT_ORANGE_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_SANDSTONE_BRICKS = familyBuilder(ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get())
            .bricks(ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get())
            .cracked(ModBOPBlocks.CRACKED_ORANGE_SANDSTONE_BRICKS.block().get())
            .stairs(ModBOPBlocks.ORANGE_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(ModBOPBlocks.ORANGE_SANDSTONE_BRICK_SLAB.block().get())
            .wall(ModBOPBlocks.ORANGE_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_SANDSTONE_TILES = familyBuilder(ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get())
            .cracked(ModBOPBlocks.CRACKED_ORANGE_SANDSTONE_TILES.block().get())
            .stairs(ModBOPBlocks.ORANGE_SANDSTONE_TILE_STAIRS.block().get())
            .slab(ModBOPBlocks.ORANGE_SANDSTONE_TILE_SLAB.block().get())
            .wall(ModBOPBlocks.ORANGE_SANDSTONE_TILE_WALL.block().get())
            .fence(ModBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BLACK_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_BLACK_SANDSTONE)
            .wall(ModBOPBlocks.SMOOTH_BLACK_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_BLACK_SANDSTONE = familyBuilder(BOPBlocks.CUT_BLACK_SANDSTONE)
            .bricks(ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get())
            .stairs(ModBOPBlocks.CUT_BLACK_SANDSTONE_STAIRS.block().get())
            .wall(ModBOPBlocks.CUT_BLACK_SANDSTONE_WALL.block().get())
            .button(ModBOPBlocks.CUT_BLACK_SANDSTONE_BUTTON.block().get())
            .pressurePlate(ModBOPBlocks.CUT_BLACK_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_SANDSTONE_BRICKS = familyBuilder(ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get())
            .bricks(ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get())
            .cracked(ModBOPBlocks.CRACKED_BLACK_SANDSTONE_BRICKS.block().get())
            .stairs(ModBOPBlocks.BLACK_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(ModBOPBlocks.BLACK_SANDSTONE_BRICK_SLAB.block().get())
            .wall(ModBOPBlocks.BLACK_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_SANDSTONE_TILES = familyBuilder(ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get())
            .cracked(ModBOPBlocks.CRACKED_BLACK_SANDSTONE_TILES.block().get())
            .stairs(ModBOPBlocks.BLACK_SANDSTONE_TILE_STAIRS.block().get())
            .slab(ModBOPBlocks.BLACK_SANDSTONE_TILE_SLAB.block().get())
            .wall(ModBOPBlocks.BLACK_SANDSTONE_TILE_WALL.block().get())
            .fence(ModBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BRIMSTONE = familyBuilder(BOPBlocks.BRIMSTONE)
            .stairs(ModBOPBlocks.BRIMSTONE_STAIRS.block().get())
            .slab(ModBOPBlocks.BRIMSTONE_SLAB.block().get())
            .wall(ModBOPBlocks.BRIMSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BRIMSTONE = familyBuilder(ModBOPBlocks.SMOOTH_BRIMSTONE.block().get())
            .stairs(ModBOPBlocks.SMOOTH_BRIMSTONE_STAIRS.block().get())
            .slab(ModBOPBlocks.SMOOTH_BRIMSTONE_SLAB.block().get())
            .wall(ModBOPBlocks.SMOOTH_BRIMSTONE_WALL.block().get())
            .button(ModBOPBlocks.SMOOTH_BRIMSTONE_BUTTON.block().get())
            .pressurePlate(ModBOPBlocks.SMOOTH_BRIMSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BRIMSTONE_TILES = familyBuilder(ModBOPBlocks.BRIMSTONE_TILES.block().get())
            .stairs(ModBOPBlocks.BRIMSTONE_TILE_STAIRS.block().get())
            .slab(ModBOPBlocks.BRIMSTONE_TILE_SLAB.block().get())
            .wall(ModBOPBlocks.BRIMSTONE_TILE_WALL.block().get())
            .fence(ModBOPBlocks.BRIMSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBOPBlocks.BRIMSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ROSE_QUARTZ = familyBuilder(BOPBlocks.ROSE_QUARTZ_BLOCK)
            .stairs(ModBOPBlocks.ROSE_QUARTZ_STAIRS.block().get())
            .slab(ModBOPBlocks.ROSE_QUARTZ_SLAB.block().get())
            .wall(ModBOPBlocks.ROSE_QUARTZ_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ROSE_QUARTZ = familyBuilder(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get())
            .bricks(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get())
            .chiseled(ModBOPBlocks.CHISELED_ROSE_QUARTZ_BLOCK.block().get())
            .stairs(ModBOPBlocks.POLISHED_ROSE_QUARTZ_STAIRS.block().get())
            .slab(ModBOPBlocks.POLISHED_ROSE_QUARTZ_SLAB.block().get())
            .wall(ModBOPBlocks.POLISHED_ROSE_QUARTZ_WALL.block().get())
            .fence(ModBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.block().get())
            .fenceGate(ModBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.block().get())
            .button(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BUTTON.block().get())
            .pressurePlate(ModBOPBlocks.POLISHED_ROSE_QUARTZ_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ROSE_QUARTZ_BRICKS = familyBuilder(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get())
            .stairs(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_STAIRS.block().get())
            .slab(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_SLAB.block().get())
            .wall(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ROSE_QUARTZ_ADORNED_BRICKS = familyBuilder(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get())
            .stairs(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_STAIRS.block().get())
            .slab(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_SLAB.block().get())
            .wall(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_WALL.block().get())
            .fence(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
