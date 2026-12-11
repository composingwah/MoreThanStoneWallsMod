package masons_dream.registry.compat.RegionsUnexplored;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.regions_unexplored.registry.RUBlocks;
import masons_dream.CommonClass;

import java.util.Map;
import java.util.stream.Stream;

@SuppressWarnings("unused")
public class MDCompatRUBlockFamilies {
    public static final Map<Block, BlockFamily> BLOCK_BLOCK_FAMILY_MAP = Maps.newHashMap();

    private static BlockFamily.Builder familyBuilder(Block baseBlock) {
        BlockFamily.Builder blockFamily$Builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = BLOCK_BLOCK_FAMILY_MAP.put(baseBlock, blockFamily$Builder.getFamily());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + BuiltInRegistries.BLOCK.getKey(baseBlock));
        } else {
            return blockFamily$Builder;
        }
    }

    public static Stream<BlockFamily> getAllFamilies() {
        if (CommonClass.regionsUELoaded()) return BLOCK_BLOCK_FAMILY_MAP.values().stream();
        else return null;
    }

    public static final BlockFamily CHALK = familyBuilder(RUBlocks.CHALK.get())
            .wall(MDCompatRUBlocks.CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_CHALK = familyBuilder(MDCompatRUBlocks.COBBLED_CHALK.block().get())
            .stairs(MDCompatRUBlocks.COBBLED_CHALK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.COBBLED_CHALK_SLAB.block().get())
            .wall(MDCompatRUBlocks.COBBLED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CHALK = familyBuilder(RUBlocks.POLISHED_CHALK.get())
            .wall(MDCompatRUBlocks.POLISHED_CHALK_WALL.block().get())
            .button(MDCompatRUBlocks.POLISHED_CHALK_BUTTON.block().get())
            .pressurePlate(MDCompatRUBlocks.POLISHED_CHALK_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHALK_BRICKS = familyBuilder(RUBlocks.CHALK_BRICKS.get())
            .bricks(MDCompatRUBlocks.CHALK_TILES.block().get())
            .wall(MDCompatRUBlocks.CHALK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHALK_TILES = familyBuilder(MDCompatRUBlocks.CHALK_TILES.block().get())
            .stairs(MDCompatRUBlocks.CHALK_TILE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.CHALK_TILE_SLAB.block().get())
            .wall(MDCompatRUBlocks.CHALK_TILE_WALL.block().get())
            .fence(MDCompatRUBlocks.CHALK_TILE_FENCE.block().get())
            .fenceGate(MDCompatRUBlocks.CHALK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK = familyBuilder(MDCompatRUBlocks.MOSSY_CHALK.block().get())
            .bricks(MDCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_CHALK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_CHALK_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_CHALK = familyBuilder(MDCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_COBBLED_CHALK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_COBBLED_CHALK_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_COBBLED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_CHALK = familyBuilder(MDCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get())
            .bricks(MDCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_POLISHED_CHALK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_POLISHED_CHALK_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_POLISHED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK_BRICKS = familyBuilder(MDCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get())
            .bricks(MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_CHALK_BRICK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_CHALK_BRICK_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_CHALK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK_TILES = familyBuilder(MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_CHALK_TILE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_CHALK_TILE_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_CHALK_TILE_WALL.block().get())
            .fence(MDCompatRUBlocks.MOSSY_CHALK_TILE_FENCE.block().get())
            .fenceGate(MDCompatRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE = familyBuilder(RUBlocks.ARGILLITE.get())
            .bricks(MDCompatRUBlocks.POLISHED_ARGILLITE.block().get())
            .stairs(MDCompatRUBlocks.ARGILLITE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.ARGILLITE_SLAB.block().get())
            .wall(MDCompatRUBlocks.ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_ARGILLITE = familyBuilder(MDCompatRUBlocks.COBBLED_ARGILLITE.block().get())
            .stairs(MDCompatRUBlocks.COBBLED_ARGILLITE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.COBBLED_ARGILLITE_SLAB.block().get())
            .wall(MDCompatRUBlocks.COBBLED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ARGILLITE = familyBuilder(MDCompatRUBlocks.POLISHED_ARGILLITE.block().get())
            .bricks(MDCompatRUBlocks.ARGILLITE_BRICKS.block().get())
            .stairs(MDCompatRUBlocks.POLISHED_ARGILLITE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.POLISHED_ARGILLITE_SLAB.block().get())
            .wall(MDCompatRUBlocks.POLISHED_ARGILLITE_WALL.block().get())
            .button(MDCompatRUBlocks.POLISHED_ARGILLITE_BUTTON.block().get())
            .pressurePlate(MDCompatRUBlocks.POLISHED_ARGILLITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE_BRICKS = familyBuilder(MDCompatRUBlocks.ARGILLITE_BRICKS.block().get())
            .bricks(MDCompatRUBlocks.ARGILLITE_TILES.block().get())
            .stairs(MDCompatRUBlocks.ARGILLITE_BRICK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.ARGILLITE_BRICK_SLAB.block().get())
            .wall(MDCompatRUBlocks.ARGILLITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE_TILES = familyBuilder(MDCompatRUBlocks.ARGILLITE_TILES.block().get())
            .stairs(MDCompatRUBlocks.ARGILLITE_TILE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.ARGILLITE_TILE_SLAB.block().get())
            .wall(MDCompatRUBlocks.ARGILLITE_TILE_WALL.block().get())
            .fence(MDCompatRUBlocks.ARGILLITE_TILE_FENCE.block().get())
            .fenceGate(MDCompatRUBlocks.ARGILLITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE = familyBuilder(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get())
            .bricks(MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_ARGILLITE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_ARGILLITE_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_ARGILLITE = familyBuilder(MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_ARGILLITE = familyBuilder(MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get())
            .bricks(MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE_BRICKS = familyBuilder(MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get())
            .bricks(MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_ARGILLITE_BRICK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_ARGILLITE_BRICK_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_ARGILLITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE_TILES = familyBuilder(MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get())
            .stairs(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_SLAB.block().get())
            .wall(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_WALL.block().get())
            .fence(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.block().get())
            .fenceGate(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN = familyBuilder(RUBlocks.COBALT_OBSIDIAN.get())
            .bricks(MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get())
            .stairs(MDCompatRUBlocks.COBALT_OBSIDIAN_STAIRS.block().get())
            .slab(MDCompatRUBlocks.COBALT_OBSIDIAN_SLAB.block().get())
            .wall(MDCompatRUBlocks.COBALT_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_COBALT_OBSIDIAN = familyBuilder(MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get())
            .bricks(MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get())
            .stairs(MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_STAIRS.block().get())
            .slab(MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_SLAB.block().get())
            .wall(MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN_BRICKS = familyBuilder(MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get())
            .bricks(MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get())
            .stairs(MDCompatRUBlocks.COBALT_OBSIDIAN_BRICK_STAIRS.block().get())
            .slab(MDCompatRUBlocks.COBALT_OBSIDIAN_BRICK_SLAB.block().get())
            .wall(MDCompatRUBlocks.COBALT_OBSIDIAN_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN_TILES = familyBuilder(MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get())
            .stairs(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_STAIRS.block().get())
            .slab(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_SLAB.block().get())
            .wall(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_WALL.block().get())
            .fence(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.block().get())
            .fenceGate(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
