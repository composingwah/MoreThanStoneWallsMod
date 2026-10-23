package winterstern.stonewall.init.registry.compat.RU;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.regions_unexplored.registry.RUBlocks;
import winterstern.stonewall.CommonClass;
import winterstern.stonewall.init.registry.ModBlocks;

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

    public static final BlockFamily CHALK = familyBuilder(RUBlocks.CHALK.get())
            .wall(ModRUBlocks.CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_CHALK = familyBuilder(ModRUBlocks.COBBLED_CHALK.block().get())
            .stairs(ModRUBlocks.COBBLED_CHALK_STAIRS.block().get())
            .slab(ModRUBlocks.COBBLED_CHALK_SLAB.block().get())
            .wall(ModRUBlocks.COBBLED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CHALK = familyBuilder(RUBlocks.POLISHED_CHALK.get())
            .wall(ModRUBlocks.POLISHED_CHALK_WALL.block().get())
            .button(ModRUBlocks.POLISHED_CHALK_BUTTON.block().get())
            .pressurePlate(ModRUBlocks.POLISHED_CHALK_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHALK_BRICKS = familyBuilder(RUBlocks.CHALK_BRICKS.get())
            .bricks(ModRUBlocks.CHALK_TILES.block().get())
            .wall(ModRUBlocks.CHALK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHALK_TILES = familyBuilder(ModRUBlocks.CHALK_TILES.block().get())
            .stairs(ModRUBlocks.CHALK_TILE_STAIRS.block().get())
            .slab(ModRUBlocks.CHALK_TILE_SLAB.block().get())
            .wall(ModRUBlocks.CHALK_TILE_WALL.block().get())
            .fence(ModRUBlocks.CHALK_TILE_FENCE.block().get())
            .fenceGate(ModRUBlocks.CHALK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK = familyBuilder(ModRUBlocks.MOSSY_CHALK.block().get())
            .bricks(ModRUBlocks.MOSSY_POLISHED_CHALK.block().get())
            .stairs(ModRUBlocks.MOSSY_CHALK_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_CHALK_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_CHALK = familyBuilder(ModRUBlocks.MOSSY_COBBLED_CHALK.block().get())
            .stairs(ModRUBlocks.MOSSY_COBBLED_CHALK_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_COBBLED_CHALK_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_COBBLED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_CHALK = familyBuilder(ModRUBlocks.MOSSY_POLISHED_CHALK.block().get())
            .bricks(ModRUBlocks.MOSSY_CHALK_BRICKS.block().get())
            .stairs(ModRUBlocks.MOSSY_POLISHED_CHALK_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_POLISHED_CHALK_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_POLISHED_CHALK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK_BRICKS = familyBuilder(ModRUBlocks.MOSSY_CHALK_BRICKS.block().get())
            .bricks(ModRUBlocks.MOSSY_CHALK_TILES.block().get())
            .stairs(ModRUBlocks.MOSSY_CHALK_BRICK_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_CHALK_BRICK_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_CHALK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHALK_TILES = familyBuilder(ModRUBlocks.MOSSY_CHALK_TILES.block().get())
            .stairs(ModRUBlocks.MOSSY_CHALK_TILE_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_CHALK_TILE_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_CHALK_TILE_WALL.block().get())
            .fence(ModRUBlocks.MOSSY_CHALK_TILE_FENCE.block().get())
            .fenceGate(ModRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE = familyBuilder(RUBlocks.ARGILLITE.get())
            .bricks(ModRUBlocks.POLISHED_ARGILLITE.block().get())
            .stairs(ModRUBlocks.ARGILLITE_STAIRS.block().get())
            .slab(ModRUBlocks.ARGILLITE_SLAB.block().get())
            .wall(ModRUBlocks.ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_ARGILLITE = familyBuilder(ModRUBlocks.COBBLED_ARGILLITE.block().get())
            .stairs(ModRUBlocks.COBBLED_ARGILLITE_STAIRS.block().get())
            .slab(ModRUBlocks.COBBLED_ARGILLITE_SLAB.block().get())
            .wall(ModRUBlocks.COBBLED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ARGILLITE = familyBuilder(ModRUBlocks.POLISHED_ARGILLITE.block().get())
            .bricks(ModRUBlocks.ARGILLITE_BRICKS.block().get())
            .stairs(ModRUBlocks.POLISHED_ARGILLITE_STAIRS.block().get())
            .slab(ModRUBlocks.POLISHED_ARGILLITE_SLAB.block().get())
            .wall(ModRUBlocks.POLISHED_ARGILLITE_WALL.block().get())
            .button(ModRUBlocks.POLISHED_ARGILLITE_BUTTON.block().get())
            .pressurePlate(ModRUBlocks.POLISHED_ARGILLITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE_BRICKS = familyBuilder(ModRUBlocks.ARGILLITE_BRICKS.block().get())
            .bricks(ModRUBlocks.ARGILLITE_TILES.block().get())
            .stairs(ModRUBlocks.ARGILLITE_BRICK_STAIRS.block().get())
            .slab(ModRUBlocks.ARGILLITE_BRICK_SLAB.block().get())
            .wall(ModRUBlocks.ARGILLITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ARGILLITE_TILES = familyBuilder(ModRUBlocks.ARGILLITE_TILES.block().get())
            .stairs(ModRUBlocks.ARGILLITE_TILE_STAIRS.block().get())
            .slab(ModRUBlocks.ARGILLITE_TILE_SLAB.block().get())
            .wall(ModRUBlocks.ARGILLITE_TILE_WALL.block().get())
            .fence(ModRUBlocks.ARGILLITE_TILE_FENCE.block().get())
            .fenceGate(ModRUBlocks.ARGILLITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE = familyBuilder(ModRUBlocks.MOSSY_ARGILLITE.block().get())
            .bricks(ModRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get())
            .stairs(ModRUBlocks.MOSSY_ARGILLITE_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_ARGILLITE_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_ARGILLITE = familyBuilder(ModRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get())
            .stairs(ModRUBlocks.MOSSY_COBBLED_ARGILLITE_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_COBBLED_ARGILLITE_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_COBBLED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_ARGILLITE = familyBuilder(ModRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get())
            .bricks(ModRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get())
            .stairs(ModRUBlocks.MOSSY_POLISHED_ARGILLITE_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_POLISHED_ARGILLITE_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_POLISHED_ARGILLITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE_BRICKS = familyBuilder(ModRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get())
            .bricks(ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get())
            .stairs(ModRUBlocks.MOSSY_ARGILLITE_BRICK_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_ARGILLITE_BRICK_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_ARGILLITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_ARGILLITE_TILES = familyBuilder(ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get())
            .stairs(ModRUBlocks.MOSSY_ARGILLITE_TILE_STAIRS.block().get())
            .slab(ModRUBlocks.MOSSY_ARGILLITE_TILE_SLAB.block().get())
            .wall(ModRUBlocks.MOSSY_ARGILLITE_TILE_WALL.block().get())
            .fence(ModRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.block().get())
            .fenceGate(ModRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN = familyBuilder(RUBlocks.COBALT_OBSIDIAN.get())
            .bricks(ModRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get())
            .stairs(ModRUBlocks.COBALT_OBSIDIAN_STAIRS.block().get())
            .slab(ModRUBlocks.COBALT_OBSIDIAN_SLAB.block().get())
            .wall(ModRUBlocks.COBALT_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_COBALT_OBSIDIAN = familyBuilder(ModRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get())
            .bricks(ModRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get())
            .stairs(ModRUBlocks.POLISHED_COBALT_OBSIDIAN_STAIRS.block().get())
            .slab(ModRUBlocks.POLISHED_COBALT_OBSIDIAN_SLAB.block().get())
            .wall(ModRUBlocks.POLISHED_COBALT_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN_BRICKS = familyBuilder(ModRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get())
            .bricks(ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get())
            .stairs(ModRUBlocks.COBALT_OBSIDIAN_BRICK_STAIRS.block().get())
            .slab(ModRUBlocks.COBALT_OBSIDIAN_BRICK_SLAB.block().get())
            .wall(ModRUBlocks.COBALT_OBSIDIAN_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBALT_OBSIDIAN_TILES = familyBuilder(ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get())
            .stairs(ModRUBlocks.COBALT_OBSIDIAN_TILE_STAIRS.block().get())
            .slab(ModRUBlocks.COBALT_OBSIDIAN_TILE_SLAB.block().get())
            .wall(ModRUBlocks.COBALT_OBSIDIAN_TILE_WALL.block().get())
            .fence(ModRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.block().get())
            .fenceGate(ModRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
