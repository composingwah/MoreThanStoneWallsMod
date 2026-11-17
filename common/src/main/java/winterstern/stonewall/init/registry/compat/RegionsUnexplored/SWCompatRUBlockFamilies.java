package winterstern.stonewall.init.registry.compat.RegionsUnexplored;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.regions_unexplored.registry.RUBlocks;
import winterstern.stonewall.CommonClass;

import java.util.Map;
import java.util.stream.Stream;

public class SWCompatRUBlockFamilies {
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

    public static final BlockFamily CHALK = familyBuilder(RUBlocks.CHALK.get())
            .wall(SWCompatRUBlocks.CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_CHALK = familyBuilder(SWCompatRUBlocks.COBBLED_CHALK.block().get())
            .stairs(SWCompatRUBlocks.COBBLED_CHALK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.COBBLED_CHALK_SLAB.block().get())
            .wall(SWCompatRUBlocks.COBBLED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CHALK = familyBuilder(RUBlocks.POLISHED_CHALK.get())
            .wall(SWCompatRUBlocks.POLISHED_CHALK_WALL.block().get())
            .button(SWCompatRUBlocks.POLISHED_CHALK_BUTTON.block().get())
            .pressurePlate(SWCompatRUBlocks.POLISHED_CHALK_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHALK_BRICKS = familyBuilder(RUBlocks.CHALK_BRICKS.get())
            .bricks(SWCompatRUBlocks.CHALK_TILES.block().get())
            .wall(SWCompatRUBlocks.CHALK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHALK_TILES = familyBuilder(SWCompatRUBlocks.CHALK_TILES.block().get())
            .stairs(SWCompatRUBlocks.CHALK_TILE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.CHALK_TILE_SLAB.block().get())
            .wall(SWCompatRUBlocks.CHALK_TILE_WALL.block().get())
            .fence(SWCompatRUBlocks.CHALK_TILE_FENCE.block().get())
            .fenceGate(SWCompatRUBlocks.CHALK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK = familyBuilder(SWCompatRUBlocks.MOSSY_CHALK.block().get())
            .bricks(SWCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_CHALK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_CHALK_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_CHALK = familyBuilder(SWCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_COBBLED_CHALK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_COBBLED_CHALK_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_COBBLED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_CHALK = familyBuilder(SWCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get())
            .bricks(SWCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_POLISHED_CHALK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_POLISHED_CHALK_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_POLISHED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK_BRICKS = familyBuilder(SWCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get())
            .bricks(SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_CHALK_BRICK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_CHALK_BRICK_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_CHALK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK_TILES = familyBuilder(SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_CHALK_TILE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_CHALK_TILE_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_CHALK_TILE_WALL.block().get())
            .fence(SWCompatRUBlocks.MOSSY_CHALK_TILE_FENCE.block().get())
            .fenceGate(SWCompatRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE = familyBuilder(RUBlocks.ARGILLITE.get())
            .bricks(SWCompatRUBlocks.POLISHED_ARGILLITE.block().get())
            .stairs(SWCompatRUBlocks.ARGILLITE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.ARGILLITE_SLAB.block().get())
            .wall(SWCompatRUBlocks.ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_ARGILLITE = familyBuilder(SWCompatRUBlocks.COBBLED_ARGILLITE.block().get())
            .stairs(SWCompatRUBlocks.COBBLED_ARGILLITE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.COBBLED_ARGILLITE_SLAB.block().get())
            .wall(SWCompatRUBlocks.COBBLED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ARGILLITE = familyBuilder(SWCompatRUBlocks.POLISHED_ARGILLITE.block().get())
            .bricks(SWCompatRUBlocks.ARGILLITE_BRICKS.block().get())
            .stairs(SWCompatRUBlocks.POLISHED_ARGILLITE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.POLISHED_ARGILLITE_SLAB.block().get())
            .wall(SWCompatRUBlocks.POLISHED_ARGILLITE_WALL.block().get())
            .button(SWCompatRUBlocks.POLISHED_ARGILLITE_BUTTON.block().get())
            .pressurePlate(SWCompatRUBlocks.POLISHED_ARGILLITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE_BRICKS = familyBuilder(SWCompatRUBlocks.ARGILLITE_BRICKS.block().get())
            .bricks(SWCompatRUBlocks.ARGILLITE_TILES.block().get())
            .stairs(SWCompatRUBlocks.ARGILLITE_BRICK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.ARGILLITE_BRICK_SLAB.block().get())
            .wall(SWCompatRUBlocks.ARGILLITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE_TILES = familyBuilder(SWCompatRUBlocks.ARGILLITE_TILES.block().get())
            .stairs(SWCompatRUBlocks.ARGILLITE_TILE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.ARGILLITE_TILE_SLAB.block().get())
            .wall(SWCompatRUBlocks.ARGILLITE_TILE_WALL.block().get())
            .fence(SWCompatRUBlocks.ARGILLITE_TILE_FENCE.block().get())
            .fenceGate(SWCompatRUBlocks.ARGILLITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE = familyBuilder(SWCompatRUBlocks.MOSSY_ARGILLITE.block().get())
            .bricks(SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_ARGILLITE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_ARGILLITE_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_ARGILLITE = familyBuilder(SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_ARGILLITE = familyBuilder(SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get())
            .bricks(SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE_BRICKS = familyBuilder(SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get())
            .bricks(SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_ARGILLITE_BRICK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_ARGILLITE_BRICK_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_ARGILLITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE_TILES = familyBuilder(SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get())
            .stairs(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_SLAB.block().get())
            .wall(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_WALL.block().get())
            .fence(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.block().get())
            .fenceGate(SWCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN = familyBuilder(RUBlocks.COBALT_OBSIDIAN.get())
            .bricks(SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get())
            .stairs(SWCompatRUBlocks.COBALT_OBSIDIAN_STAIRS.block().get())
            .slab(SWCompatRUBlocks.COBALT_OBSIDIAN_SLAB.block().get())
            .wall(SWCompatRUBlocks.COBALT_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_COBALT_OBSIDIAN = familyBuilder(SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get())
            .bricks(SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get())
            .stairs(SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_STAIRS.block().get())
            .slab(SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_SLAB.block().get())
            .wall(SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN_BRICKS = familyBuilder(SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get())
            .bricks(SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get())
            .stairs(SWCompatRUBlocks.COBALT_OBSIDIAN_BRICK_STAIRS.block().get())
            .slab(SWCompatRUBlocks.COBALT_OBSIDIAN_BRICK_SLAB.block().get())
            .wall(SWCompatRUBlocks.COBALT_OBSIDIAN_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN_TILES = familyBuilder(SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get())
            .stairs(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_STAIRS.block().get())
            .slab(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_SLAB.block().get())
            .wall(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_WALL.block().get())
            .fence(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.block().get())
            .fenceGate(SWCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
