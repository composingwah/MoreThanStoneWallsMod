package winterstern.stonewall.init;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import winterstern.stonewall.init.registry.ModBlocks;

import java.util.Map;
import java.util.stream.Stream;

public class ModBlockFamilies {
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

    public static final BlockFamily STONE = familyBuilder(Blocks.STONE)
            .wall(ModBlocks.STONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_STONE = familyBuilder(Blocks.SMOOTH_STONE)
            .stairs(ModBlocks.SMOOTH_STONE_STAIRS.block().get())
            .wall(ModBlocks.SMOOTH_STONE_WALL.block().get())
            .button(ModBlocks.SMOOTH_STONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily STONE_TILES = familyBuilder(ModBlocks.STONE_TILES.block().get())
            .slab(ModBlocks.STONE_TILE_SLAB.block().get())
            .stairs(ModBlocks.STONE_TILE_STAIRS.block().get())
            .fence(ModBlocks.STONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.STONE_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.STONE_TILE_WALL.block().get())
            .cracked(ModBlocks.CRACKED_STONE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_STONE = familyBuilder(ModBlocks.MOSSY_STONE.block().get())
            .slab(ModBlocks.MOSSY_STONE_SLAB.block().get())
            .stairs(ModBlocks.MOSSY_STONE_STAIRS.block().get())
            .wall(ModBlocks.MOSSY_STONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_SMOOTH_STONE = familyBuilder(ModBlocks.MOSSY_SMOOTH_STONE.block().get())
            .slab(ModBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get())
            .stairs(ModBlocks.MOSSY_SMOOTH_STONE_STAIRS.block().get())
            .wall(ModBlocks.MOSSY_SMOOTH_STONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_STONE_TILES = familyBuilder(ModBlocks.MOSSY_STONE_TILES.block().get())
            .slab(ModBlocks.MOSSY_STONE_TILE_SLAB.block().get())
            .stairs(ModBlocks.MOSSY_STONE_TILE_STAIRS.block().get())
            .fence(ModBlocks.MOSSY_STONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.MOSSY_STONE_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.MOSSY_STONE_TILE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DEEPSLATE = familyBuilder(Blocks.DEEPSLATE)
            .slab(ModBlocks.DEEPSLATE_SLAB.block().get())
            .stairs(ModBlocks.DEEPSLATE_STAIRS.block().get())
            .wall(ModBlocks.DEEPSLATE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_DEEPSLATE = familyBuilder(Blocks.POLISHED_DEEPSLATE)
            .button(ModBlocks.POLISHED_DEEPSLATE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DEEPSLATE_TILES =familyBuilder(Blocks.DEEPSLATE_TILES)
            .fence(ModBlocks.DEEPSLATE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.DEEPSLATE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACKSTONE_TILES = familyBuilder(ModBlocks.BLACKSTONE_TILES.block().get())
            .slab(ModBlocks.BLACKSTONE_TILE_SLAB.block().get())
            .stairs(ModBlocks.BLACKSTONE_TILE_STAIRS.block().get())
            .fence(ModBlocks.BLACKSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.BLACKSTONE_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.BLACKSTONE_TILE_WALL.block().get())
            .cracked(ModBlocks.CRACKED_BLACKSTONE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GILDED_BLACKSTONE = familyBuilder(Blocks.GILDED_BLACKSTONE)
            .slab(ModBlocks.GILDED_BLACKSTONE_SLAB.block().get())
            .stairs(ModBlocks.GILDED_BLACKSTONE_STAIRS.block().get())
            .wall(ModBlocks.GILDED_BLACKSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_GILDED_BLACKSTONE = familyBuilder(ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get())
            .bricks(ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get())
            .chiseled(ModBlocks.CHISELED_POLISHED_GILDED_BLACKSTONE.block().get())
            .slab(ModBlocks.POLISHED_GILDED_BLACKSTONE_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_GILDED_BLACKSTONE_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_GILDED_BLACKSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GILDED_BLACKSTONE_BRICKS = familyBuilder(ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get())
            .bricks(ModBlocks.GILDED_BLACKSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_GILDED_BLACKSTONE_BRICKS.block().get())
            .slab(ModBlocks.GILDED_BLACKSTONE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.GILDED_BLACKSTONE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.GILDED_BLACKSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GILDED_BLACKSTONE_TILES = familyBuilder(ModBlocks.GILDED_BLACKSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_GILDED_BLACKSTONE_TILES.block().get())
            .slab(ModBlocks.GILDED_BLACKSTONE_TILE_SLAB.block().get())
            .stairs(ModBlocks.GILDED_BLACKSTONE_TILE_STAIRS.block().get())
            .wall(ModBlocks.GILDED_BLACKSTONE_TILE_WALL.block().get())
            .fence(ModBlocks.GILDED_BLACKSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.GILDED_BLACKSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_TUFF = familyBuilder(Blocks.POLISHED_TUFF)
            .button(ModBlocks.POLISHED_TUFF_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_TUFF_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily TUFF_TILES = familyBuilder(ModBlocks.TUFF_TILES.block().get())
            .cracked(ModBlocks.CRACKED_TUFF_TILES.block().get())
            .slab(ModBlocks.TUFF_TILE_SLAB.block().get())
            .stairs(ModBlocks.TUFF_TILE_STAIRS.block().get())
            .fence(ModBlocks.TUFF_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.TUFF_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.TUFF_TILE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_GRANITE = familyBuilder(Blocks.POLISHED_GRANITE)
            .bricks(ModBlocks.GRANITE_BRICKS.block().get())
            .wall(ModBlocks.POlISHED_GRANITE_WALL.block().get())
            .button(ModBlocks.POLISHED_GRANITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GRANITE_BRICKS = familyBuilder(ModBlocks.GRANITE_BRICKS.block().get())
            .bricks(ModBlocks.GRANITE_TILES.block().get())
            .slab(ModBlocks.GRANITE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.GRANITE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.GRANITE_BRICK_WALL.block().get())
            .cracked(ModBlocks.CRACKED_GRANITE_BRICKS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GRANITE_TILES = familyBuilder(ModBlocks.GRANITE_TILES.block().get())
            .slab(ModBlocks.GRANITE_TILE_SLAB.block().get())
            .stairs(ModBlocks.GRANITE_TILE_STAIRS.block().get())
            .fence(ModBlocks.GRANITE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.GRANITE_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.GRANITE_TILE_WALL.block().get())
            .cracked(ModBlocks.CRACKED_GRANITE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_DIORITE = familyBuilder(Blocks.POLISHED_DIORITE)
            .bricks(ModBlocks.DIORITE_BRICKS.block().get())
            .wall(ModBlocks.POlISHED_DIORITE_WALL.block().get())
            .button(ModBlocks.POLISHED_DIORITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DIORITE_BRICKS = familyBuilder(ModBlocks.DIORITE_BRICKS.block().get())
            .bricks(ModBlocks.DIORITE_TILES.block().get())
            .slab(ModBlocks.DIORITE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.DIORITE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.DIORITE_BRICK_WALL.block().get())
            .cracked(ModBlocks.CRACKED_DIORITE_BRICKS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DIORITE_TILES = familyBuilder(ModBlocks.DIORITE_TILES.block().get())
            .slab(ModBlocks.DIORITE_TILE_SLAB.block().get())
            .stairs(ModBlocks.DIORITE_TILE_STAIRS.block().get())
            .fence(ModBlocks.DIORITE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.DIORITE_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.DIORITE_TILE_WALL.block().get())
            .cracked(ModBlocks.CRACKED_DIORITE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ANDESITE = familyBuilder(Blocks.POLISHED_ANDESITE)
            .bricks(ModBlocks.ANDESITE_BRICKS.block().get())
            .wall(ModBlocks.POlISHED_ANDESITE_WALL.block().get())
            .button(ModBlocks.POLISHED_ANDESITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ANDESITE_BRICKS = familyBuilder(ModBlocks.ANDESITE_BRICKS.block().get())
            .bricks(ModBlocks.ANDESITE_TILES.block().get())
            .slab(ModBlocks.ANDESITE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.ANDESITE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.ANDESITE_BRICK_WALL.block().get())
            .cracked(ModBlocks.CRACKED_ANDESITE_BRICKS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ANDESITE_TILES = familyBuilder(ModBlocks.ANDESITE_TILES.block().get())
            .slab(ModBlocks.ANDESITE_TILE_SLAB.block().get())
            .stairs(ModBlocks.ANDESITE_TILE_STAIRS.block().get())
            .fence(ModBlocks.ANDESITE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.ANDESITE_TILE_FENCE_GATE.block().get())
            .wall(ModBlocks.ANDESITE_TILE_WALL.block().get())
            .cracked(ModBlocks.CRACKED_ANDESITE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DRIPSTONE = familyBuilder(Blocks.DRIPSTONE_BLOCK)
            .slab(ModBlocks.DRIPSTONE_SLAB.block().get())
            .stairs(ModBlocks.DRIPSTONE_STAIRS.block().get())
            .wall(ModBlocks.DRIPSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_DRIPSTONE = familyBuilder(ModBlocks.POLISHED_DRIPSTONE.block().get())
            .bricks(ModBlocks.DRIPSTONE_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_DRIPSTONE_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_DRIPSTONE_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_DRIPSTONE_WALL.block().get())
            .button(ModBlocks.POLISHED_DRIPSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_DRIPSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DRIPSTONE_BRICKS = familyBuilder(ModBlocks.DRIPSTONE_BRICKS.block().get())
            .bricks(ModBlocks.DRIPSTONE_TILES.block().get())
            .slab(ModBlocks.DRIPSTONE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.DRIPSTONE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.DRIPSTONE_BRICK_WALL.block().get())
            .cracked(ModBlocks.CRACKED_DRIPSTONE_BRICKS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DRIPSTONE_TILES = familyBuilder(ModBlocks.DRIPSTONE_TILES.block().get())
            .slab(ModBlocks.DRIPSTONE_TILE_SLAB.block().get())
            .stairs(ModBlocks.DRIPSTONE_TILE_STAIRS.block().get())
            .wall(ModBlocks.DRIPSTONE_TILE_WALL.block().get())
            .fence(ModBlocks.DRIPSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.DRIPSTONE_TILE_FENCE_GATE.block().get())
            .cracked(ModBlocks.CRACKED_DRIPSTONE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CALCITE = familyBuilder(Blocks.CALCITE)
            .slab(ModBlocks.CALCITE_SLAB.block().get())
            .stairs(ModBlocks.CALCITE_STAIRS.block().get())
            .wall(ModBlocks.CALCITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CALCITE = familyBuilder(ModBlocks.POLISHED_CALCITE.block().get())
            .bricks(ModBlocks.CALCITE_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_CALCITE_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_CALCITE_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_CALCITE_WALL.block().get())
            .button(ModBlocks.POLISHED_CALCITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CALCITE_BRICKS = familyBuilder(ModBlocks.CALCITE_BRICKS.block().get())
            .bricks(ModBlocks.CALCITE_TILES.block().get())
            .slab(ModBlocks.CALCITE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.CALCITE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.CALCITE_BRICK_WALL.block().get())
            .cracked(ModBlocks.CRACKED_CALCITE_BRICKS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CALCITE_TILES = familyBuilder(ModBlocks.CALCITE_TILES.block().get())
            .slab(ModBlocks.CALCITE_TILE_SLAB.block().get())
            .stairs(ModBlocks.CALCITE_TILE_STAIRS.block().get())
            .wall(ModBlocks.CALCITE_TILE_WALL.block().get())
            .fence(ModBlocks.CALCITE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.CALCITE_TILE_FENCE_GATE.block().get())
            .cracked(ModBlocks.CRACKED_CALCITE_TILES.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily END_STONE = familyBuilder(Blocks.END_STONE)
            .slab(ModBlocks.END_STONE_SLAB.block().get())
            .stairs(ModBlocks.END_STONE_STAIRS.block().get())
            .wall(ModBlocks.END_STONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_END_STONE = familyBuilder(ModBlocks.SMOOTH_END_STONE.block().get())
            .slab(ModBlocks.SMOOTH_END_STONE_SLAB.block().get())
            .stairs(ModBlocks.SMOOTH_END_STONE_STAIRS.block().get())
            .wall(ModBlocks.SMOOTH_END_STONE_WALL.block().get())
            .button(ModBlocks.SMOOTH_END_STONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.SMOOTH_END_STONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily END_STONE_TILES = familyBuilder(ModBlocks.END_STONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_END_STONE_TILES.block().get())
            .slab(ModBlocks.END_STONE_TILE_SLAB.block().get())
            .stairs(ModBlocks.END_STONE_TILE_STAIRS.block().get())
            .wall(ModBlocks.END_STONE_TILE_WALL.block().get())
            .fence(ModBlocks.END_STONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.END_STONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily NETHERRACK = familyBuilder(Blocks.NETHERRACK)
            .slab(ModBlocks.NETHERRACK_SLAB.block().get())
            .stairs(ModBlocks.NETHERRACK_STAIRS.block().get())
            .wall(ModBlocks.NETHERRACK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_NETHERRACK = familyBuilder(ModBlocks.POLISHED_NETHERRACK.block().get())
            .bricks(ModBlocks.NETHERRACK_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_NETHERRACK_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_NETHERRACK_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_NETHERRACK_WALL.block().get())
            .button(ModBlocks.POLISHED_NETHERRACK_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_NETHERRACK_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily NETHERRACK_BRICKS = familyBuilder(ModBlocks.NETHERRACK_BRICKS.block().get())
            .bricks(ModBlocks.NETHERRACK_TILES.block().get())
            .slab(ModBlocks.NETHERRACK_BRICK_SLAB.block().get())
            .stairs(ModBlocks.NETHERRACK_BRICK_STAIRS.block().get())
            .wall(ModBlocks.NETHERRACK_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily NETHERRACK_TILES = familyBuilder(ModBlocks.NETHERRACK_TILES.block().get())
            .slab(ModBlocks.NETHERRACK_TILE_SLAB.block().get())
            .stairs(ModBlocks.NETHERRACK_TILE_STAIRS.block().get())
            .wall(ModBlocks.NETHERRACK_TILE_WALL.block().get())
            .fence(ModBlocks.NETHERRACK_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.NETHERRACK_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PACKED_MUD = familyBuilder(Blocks.PACKED_MUD)
            .slab(ModBlocks.PACKED_MUD_SLAB.block().get())
            .stairs(ModBlocks.PACKED_MUD_STAIRS.block().get())
            .wall(ModBlocks.PACKED_MUD_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily FIRED_MUD = familyBuilder(ModBlocks.FIRED_MUD_BLOCK.block().get())
            .slab(ModBlocks.FIRED_MUD_SLAB.block().get())
            .stairs(ModBlocks.FIRED_MUD_STAIRS.block().get())
            .wall(ModBlocks.FIRED_MUD_WALL.block().get())
            .button(ModBlocks.FIRED_MUD_BUTTON.block().get())
            .pressurePlate(ModBlocks.FIRED_MUD_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MUD_TILES = familyBuilder(ModBlocks.MUD_TILES.block().get())
            .cracked(ModBlocks.CRACKED_MUD_TILES.block().get())
            .slab(ModBlocks.MUD_TILE_SLAB.block().get())
            .stairs(ModBlocks.MUD_TILE_STAIRS.block().get())
            .wall(ModBlocks.MUD_TILE_WALL.block().get())
            .fence(ModBlocks.MUD_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.MUD_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BASALT = familyBuilder(Blocks.SMOOTH_BASALT)
            .slab(ModBlocks.SMOOTH_BASALT_SLAB.block().get())
            .stairs(ModBlocks.SMOOTH_BASALT_STAIRS.block().get())
            .wall(ModBlocks.SMOOTH_BASALT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BASALT = familyBuilder(Blocks.BASALT)
            .slab(ModBlocks.BASALT_SLAB.block().get())
            .stairs(ModBlocks.BASALT_STAIRS.block().get())
            .wall(ModBlocks.BASALT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_BASALT = familyBuilder(Blocks.POLISHED_BASALT)
            .bricks(ModBlocks.BASALT_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_BASALT_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_BASALT_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_BASALT_WALL.block().get())
            .button(ModBlocks.POLISHED_BASALT_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_BASALT_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BASALT_BRICKS = familyBuilder(ModBlocks.BASALT_BRICKS.block().get())
            .bricks(ModBlocks.BASALT_TILES.block().get())
            .cracked(ModBlocks.CRACKED_BASALT_BRICKS.block().get())
            .slab(ModBlocks.BASALT_BRICK_SLAB.block().get())
            .stairs(ModBlocks.BASALT_BRICK_STAIRS.block().get())
            .wall(ModBlocks.BASALT_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BASALT_TILES = familyBuilder(ModBlocks.BASALT_TILES.block().get())
            .cracked(ModBlocks.CRACKED_BASALT_TILES.block().get())
            .slab(ModBlocks.BASALT_TILE_SLAB.block().get())
            .stairs(ModBlocks.BASALT_TILE_STAIRS.block().get())
            .wall(ModBlocks.BASALT_TILE_WALL.block().get())
            .fence(ModBlocks.BASALT_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.BASALT_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_SANDSTONE = familyBuilder(Blocks.SMOOTH_SANDSTONE)
            .wall(ModBlocks.SMOOTH_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_SANDSTONE = familyBuilder(Blocks.CUT_SANDSTONE)
            .bricks(ModBlocks.SANDSTONE_BRICKS.block().get())
            .stairs(ModBlocks.CUT_SANDSTONE_STAIRS.block().get())
            .wall(ModBlocks.CUT_SANDSTONE_WALL.block().get())
            .button(ModBlocks.CUT_SANDSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.CUT_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SANDSTONE_BRICKS = familyBuilder(ModBlocks.SANDSTONE_BRICKS.block().get())
            .bricks(ModBlocks.SANDSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_SANDSTONE_BRICKS.block().get())
            .stairs(ModBlocks.SANDSTONE_BRICK_STAIRS.block().get())
            .slab(ModBlocks.SANDSTONE_BRICK_SLAB.block().get())
            .wall(ModBlocks.SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SANDSTONE_TILES = familyBuilder(ModBlocks.SANDSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_SANDSTONE_TILES.block().get())
            .stairs(ModBlocks.SANDSTONE_TILE_STAIRS.block().get())
            .slab(ModBlocks.SANDSTONE_TILE_SLAB.block().get())
            .wall(ModBlocks.SANDSTONE_TILE_WALL.block().get())
            .fence(ModBlocks.SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_RED_SANDSTONE = familyBuilder(Blocks.SMOOTH_RED_SANDSTONE)
            .wall(ModBlocks.SMOOTH_RED_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_RED_SANDSTONE = familyBuilder(Blocks.CUT_RED_SANDSTONE)
            .bricks(ModBlocks.RED_SANDSTONE_BRICKS.block().get())
            .stairs(ModBlocks.CUT_RED_SANDSTONE_STAIRS.block().get())
            .wall(ModBlocks.CUT_RED_SANDSTONE_WALL.block().get())
            .button(ModBlocks.CUT_RED_SANDSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.CUT_RED_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_SANDSTONE_BRICKS = familyBuilder(ModBlocks.RED_SANDSTONE_BRICKS.block().get())
            .bricks(ModBlocks.RED_SANDSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_RED_SANDSTONE_BRICKS.block().get())
            .stairs(ModBlocks.RED_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(ModBlocks.RED_SANDSTONE_BRICK_SLAB.block().get())
            .wall(ModBlocks.RED_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_SANDSTONE_TILES = familyBuilder(ModBlocks.RED_SANDSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_RED_SANDSTONE_TILES.block().get())
            .stairs(ModBlocks.RED_SANDSTONE_TILE_STAIRS.block().get())
            .slab(ModBlocks.RED_SANDSTONE_TILE_SLAB.block().get())
            .wall(ModBlocks.RED_SANDSTONE_TILE_WALL.block().get())
            .fence(ModBlocks.RED_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.RED_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SOUL_SANDSTONE = familyBuilder(ModBlocks.SOUL_SANDSTONE.block().get())
            .chiseled(ModBlocks.CHISELED_SOUL_SANDSTONE.block().get())
            .cut(ModBlocks.CUT_SOUL_SANDSTONE.block().get())
            .stairs(ModBlocks.SOUL_SANDSTONE_STAIRS.block().get())
            .slab(ModBlocks.SOUL_SANDSTONE_SLAB.block().get())
            .wall(ModBlocks.SOUL_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_SOUL_SANDSTONE = familyBuilder(ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get())
            .stairs(ModBlocks.SMOOTH_SOUL_SANDSTONE_STAIRS.block().get())
            .slab(ModBlocks.SMOOTH_SOUL_SANDSTONE_SLAB.block().get())
            .wall(ModBlocks.SMOOTH_SOUL_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_SOUL_SANDSTONE = familyBuilder(ModBlocks.CUT_SOUL_SANDSTONE.block().get())
            .bricks(ModBlocks.SOUL_SANDSTONE_BRICKS.block().get())
            .stairs(ModBlocks.CUT_SOUL_SANDSTONE_STAIRS.block().get())
            .slab(ModBlocks.CUT_SOUL_SANDSTONE_SLAB.block().get())
            .wall(ModBlocks.CUT_SOUL_SANDSTONE_WALL.block().get())
            .button(ModBlocks.CUT_SOUL_SANDSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.CUT_SOUL_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SOUL_SANDSTONE_BRICKS = familyBuilder(ModBlocks.SOUL_SANDSTONE_BRICKS.block().get())
            .bricks(ModBlocks.SOUL_SANDSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_SOUL_SANDSTONE_BRICKS.block().get())
            .stairs(ModBlocks.SOUL_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(ModBlocks.SOUL_SANDSTONE_BRICK_SLAB.block().get())
            .wall(ModBlocks.SOUL_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SOUL_SANDSTONE_TILES = familyBuilder(ModBlocks.SOUL_SANDSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_SOUL_SANDSTONE_TILES.block().get())
            .stairs(ModBlocks.SOUL_SANDSTONE_TILE_STAIRS.block().get())
            .slab(ModBlocks.SOUL_SANDSTONE_TILE_SLAB.block().get())
            .wall(ModBlocks.SOUL_SANDSTONE_TILE_WALL.block().get())
            .fence(ModBlocks.SOUL_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.SOUL_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_PRISMARINE = familyBuilder(ModBlocks.POLISHED_PRISMARINE.block().get())
            .stairs(ModBlocks.POLISHED_PRISMARINE_STAIRS.block().get())
            .slab(ModBlocks.POLISHED_PRISMARINE_SLAB.block().get())
            .wall(ModBlocks.POLISHED_PRISMARINE_WALL.block().get())
            .button(ModBlocks.POLISHED_PRISMARINE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_PRISMARINE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PRISMARINE_BRICKS = familyBuilder(Blocks.PRISMARINE_BRICKS)
            .wall(ModBlocks.PRISMARINE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PRISMARINE_TILES = familyBuilder(ModBlocks.PRISMARINE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_PRISMARINE_TILES.block().get())
            .stairs(ModBlocks.PRISMARINE_TILE_STAIRS.block().get())
            .slab(ModBlocks.PRISMARINE_TILE_SLAB.block().get())
            .wall(ModBlocks.PRISMARINE_TILE_WALL.block().get())
            .fence(ModBlocks.PRISMARINE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.PRISMARINE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DARK_PRISMARINE = familyBuilder(Blocks.DARK_PRISMARINE)
            .wall(ModBlocks.DARK_PRISMARINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GLOWSTONE = familyBuilder(Blocks.GLOWSTONE)
            .slab(ModBlocks.GLOWSTONE_SLAB.block().get())
            .stairs(ModBlocks.GLOWSTONE_STAIRS.block().get())
            .wall(ModBlocks.GLOWSTONE_WALL.block().get())
            .getFamily();
    public static final BlockFamily POLISHED_GLOWSTONE = familyBuilder(ModBlocks.POLISHED_GLOWSTONE.block().get())
            .bricks(ModBlocks.GLOWSTONE_BRICKS.block().get())
            .stairs(ModBlocks.POLISHED_GLOWSTONE_STAIRS.block().get())
            .slab(ModBlocks.POLISHED_GLOWSTONE_SLAB.block().get())
            .wall(ModBlocks.POLISHED_GLOWSTONE_WALL.block().get())
            .button(ModBlocks.POLISHED_GLOWSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_GLOWSTONE_PRESSURE_PLATE.block().get())
            .getFamily();
    public static final BlockFamily GLOWSTONE_BRICKS = familyBuilder(ModBlocks.GLOWSTONE_BRICKS.block().get())
            .bricks(ModBlocks.GLOWSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_GLOWSTONE_BRICKS.block().get())
            .stairs(ModBlocks.GLOWSTONE_BRICK_STAIRS.block().get())
            .slab(ModBlocks.GLOWSTONE_BRICK_SLAB.block().get())
            .wall(ModBlocks.GLOWSTONE_BRICK_WALL.block().get())
            .getFamily();
    public static final BlockFamily GLOWSTONE_TILES = familyBuilder(ModBlocks.GLOWSTONE_TILES.block().get())
            .cracked(ModBlocks.CRACKED_GLOWSTONE_TILES.block().get())
            .stairs(ModBlocks.GLOWSTONE_TILE_STAIRS.block().get())
            .slab(ModBlocks.GLOWSTONE_TILE_SLAB.block().get())
            .wall(ModBlocks.GLOWSTONE_TILE_WALL.block().get())
            .fence(ModBlocks.GLOWSTONE_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.GLOWSTONE_TILE_FENCE_GATE.block().get())
            .getFamily();
    public static final BlockFamily OBSIDIAN = familyBuilder(Blocks.OBSIDIAN)
            .slab(ModBlocks.OBSIDIAN_SLAB.block().get())
            .stairs(ModBlocks.OBSIDIAN_STAIRS.block().get())
            .wall(ModBlocks.OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_OBSIDIAN = familyBuilder(ModBlocks.POLISHED_OBSIDIAN.block().get())
            .bricks(ModBlocks.OBSIDIAN_BRICKS.block().get())
            .stairs(ModBlocks.POLISHED_OBSIDIAN_STAIRS.block().get())
            .slab(ModBlocks.POLISHED_OBSIDIAN_SLAB.block().get())
            .wall(ModBlocks.POLISHED_OBSIDIAN_WALL.block().get())
            .button(ModBlocks.POLISHED_OBSIDIAN_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_OBSIDIAN_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily OBSIDIAN_BRICKS = familyBuilder(ModBlocks.OBSIDIAN_BRICKS.block().get())
            .bricks(ModBlocks.OBSIDIAN_TILES.block().get())
            .stairs(ModBlocks.OBSIDIAN_BRICK_STAIRS.block().get())
            .slab(ModBlocks.OBSIDIAN_BRICK_SLAB.block().get())
            .wall(ModBlocks.OBSIDIAN_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily OBSIDIAN_TILES = familyBuilder(ModBlocks.OBSIDIAN_TILES.block().get())
            .stairs(ModBlocks.OBSIDIAN_TILE_STAIRS.block().get())
            .slab(ModBlocks.OBSIDIAN_TILE_SLAB.block().get())
            .wall(ModBlocks.OBSIDIAN_TILE_WALL.block().get())
            .fence(ModBlocks.OBSIDIAN_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.OBSIDIAN_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CRYING_OBSIDIAN = familyBuilder(Blocks.CRYING_OBSIDIAN)
            .slab(ModBlocks.CRYING_OBSIDIAN_SLAB.block().get())
            .stairs(ModBlocks.CRYING_OBSIDIAN_STAIRS.block().get())
            .wall(ModBlocks.CRYING_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CRYING_OBSIDIAN = familyBuilder(ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get())
            .bricks(ModBlocks.CRYING_OBSIDIAN_BRICKS.block().get())
            .stairs(ModBlocks.POLISHED_CRYING_OBSIDIAN_STAIRS.block().get())
            .slab(ModBlocks.POLISHED_CRYING_OBSIDIAN_SLAB.block().get())
            .wall(ModBlocks.POLISHED_CRYING_OBSIDIAN_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CRYING_OBSIDIAN_BRICKS = familyBuilder(ModBlocks.CRYING_OBSIDIAN_BRICKS.block().get())
            .bricks(ModBlocks.CRYING_OBSIDIAN_TILES.block().get())
            .stairs(ModBlocks.CRYING_OBSIDIAN_BRICK_STAIRS.block().get())
            .slab(ModBlocks.CRYING_OBSIDIAN_BRICK_SLAB.block().get())
            .wall(ModBlocks.CRYING_OBSIDIAN_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CRYING_OBSIDIAN_TILES = familyBuilder(ModBlocks.CRYING_OBSIDIAN_TILES.block().get())
            .stairs(ModBlocks.CRYING_OBSIDIAN_TILE_STAIRS.block().get())
            .slab(ModBlocks.CRYING_OBSIDIAN_TILE_SLAB.block().get())
            .wall(ModBlocks.CRYING_OBSIDIAN_TILE_WALL.block().get())
            .fence(ModBlocks.CRYING_OBSIDIAN_TILE_FENCE.block().get())
            .fenceGate(ModBlocks.CRYING_OBSIDIAN_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BRICKS = familyBuilder(Blocks.BRICKS)
            .fence(ModBlocks.BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PRIDE_BRICKS = familyBuilder(ModBlocks.PRIDE_BRICKS.block().get())
            .stairs(ModBlocks.PRIDE_BRICK_STAIRS.block().get())
            .slab(ModBlocks.PRIDE_BRICK_SLAB.block().get())
            .wall(ModBlocks.PRIDE_BRICK_WALL.block().get())
            .fence(ModBlocks.PRIDE_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.PRIDE_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RESIN_BLOCKS = familyBuilder(Blocks.RESIN_BLOCK)
            .slab(ModBlocks.RESIN_SLAB.block().get())
            .stairs(ModBlocks.RESIN_STAIRS.block().get())
            .wall(ModBlocks.RESIN_WALL.block().get())
            .getFamily();
    public static final BlockFamily RESIN_BRICKS = familyBuilder(Blocks.RESIN_BRICKS)
            .fence(ModBlocks.RESIN_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.RESIN_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily NETHER_BRICKS = familyBuilder(Blocks.NETHER_BRICKS)
            .fenceGate(ModBlocks.NETHER_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_NETHER_BRICKS = familyBuilder(Blocks.RED_NETHER_BRICKS)
            .fence(ModBlocks.RED_NETHER_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.RED_NETHER_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PURPUR = familyBuilder(Blocks.PURPUR_BLOCK)
            .wall(ModBlocks.PURPUR_WALL.block().get())
            .fence(ModBlocks.PURPUR_FENCE.block().get())
            .fenceGate(ModBlocks.PURPUR_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_QUARTZ = familyBuilder(Blocks.SMOOTH_QUARTZ)
            .wall(ModBlocks.SMOOTH_QUARTZ_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily QUARTZ = familyBuilder(Blocks.QUARTZ_BLOCK)
            .wall(ModBlocks.QUARTZ_WALL.block().get())
            .fence(ModBlocks.QUARTZ_FENCE.block().get())
            .fenceGate(ModBlocks.QUARTZ_FENCE_GATE.block().get())
            .button(ModBlocks.QUARTZ_BUTTON.block().get())
            .pressurePlate(ModBlocks.QUARTZ_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily QUARTZ_BRICKS = familyBuilder(Blocks.QUARTZ_BRICKS)
            .slab(ModBlocks.QUARTZ_BRICK_SLAB.block().get())
            .stairs(ModBlocks.QUARTZ_BRICK_STAIRS.block().get())
            .wall(ModBlocks.QUARTZ_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily QUARTZ_ADORNED_BRICKS = familyBuilder(ModBlocks.QUARTZ_ADORNED_BRICKS.block().get())
            .slab(ModBlocks.QUARTZ_ADORNED_BRICK_SLAB.block().get())
            .stairs(ModBlocks.QUARTZ_ADORNED_BRICK_STAIRS.block().get())
            .fence(ModBlocks.QUARTZ_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.QUARTZ_ADORNED_BRICK_FENCE_GATE.block().get())
            .wall(ModBlocks.QUARTZ_ADORNED_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LAPIS = familyBuilder(Blocks.LAPIS_BLOCK)
            .bricks(ModBlocks.LAPIS_BRICKS.block().get())
            .chiseled(ModBlocks.CHISELED_LAPIS_BLOCK.block().get())
            .slab(ModBlocks.LAPIS_SLAB.block().get())
            .stairs(ModBlocks.LAPIS_STAIRS.block().get())
            .wall(ModBlocks.LAPIS_WALL.block().get())
            .fence(ModBlocks.LAPIS_FENCE.block().get())
            .fenceGate(ModBlocks.LAPIS_FENCE_GATE.block().get())
            .button(ModBlocks.LAPIS_BUTTON.block().get())
            .pressurePlate(ModBlocks.LAPIS_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LAPIS_BRICKS = familyBuilder(ModBlocks.LAPIS_BRICKS.block().get())
            .slab(ModBlocks.LAPIS_BRICK_SLAB.block().get())
            .stairs(ModBlocks.LAPIS_BRICK_STAIRS.block().get())
            .wall(ModBlocks.LAPIS_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LAPIS_ADORNED_BRICKS = familyBuilder(ModBlocks.LAPIS_ADORNED_BRICKS.block().get())
            .slab(ModBlocks.LAPIS_ADORNED_BRICK_SLAB.block().get())
            .stairs(ModBlocks.LAPIS_ADORNED_BRICK_STAIRS.block().get())
            .fence(ModBlocks.LAPIS_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.LAPIS_ADORNED_BRICK_FENCE_GATE.block().get())
            .wall(ModBlocks.LAPIS_ADORNED_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily REDSTONE = familyBuilder(Blocks.REDSTONE_BLOCK)
            .slab(ModBlocks.REDSTONE_SLAB.block().get())
            .stairs(ModBlocks.REDSTONE_STAIRS.block().get())
            .wall(ModBlocks.REDSTONE_WALL.block().get())
            .button(ModBlocks.REDSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.REDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_REDSTONE = familyBuilder(ModBlocks.POLISHED_REDSTONE_BLOCK.block().get())
            .bricks(ModBlocks.POLISHED_REDSTONE_BRICKS.block().get())
            .chiseled(ModBlocks.CHISELED_REDSTONE_BLOCK.block().get())
            .slab(ModBlocks.POLISHED_REDSTONE_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_REDSTONE_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_REDSTONE_WALL.block().get())
            .fence(ModBlocks.POLISHED_REDSTONE_FENCE.block().get())
            .fenceGate(ModBlocks.POLISHED_REDSTONE_FENCE_GATE.block().get())
            .button(ModBlocks.POLISHED_REDSTONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_REDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_REDSTONE_BRICKS = familyBuilder(ModBlocks.POLISHED_REDSTONE_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_REDSTONE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_REDSTONE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_REDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily REDSTONE_ADORNED_BRICKS = familyBuilder(ModBlocks.REDSTONE_ADORNED_BRICKS.block().get())
            .slab(ModBlocks.REDSTONE_ADORNED_BRICK_SLAB.block().get())
            .stairs(ModBlocks.REDSTONE_ADORNED_BRICK_STAIRS.block().get())
            .wall(ModBlocks.REDSTONE_ADORNED_BRICK_WALL.block().get())
            .fence(ModBlocks.REDSTONE_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.REDSTONE_ADORNED_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COAL = familyBuilder(Blocks.COAL_BLOCK)
            .slab(ModBlocks.COAL_SLAB.block().get())
            .stairs(ModBlocks.COAL_STAIRS.block().get())
            .wall(ModBlocks.COAL_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_COAL = familyBuilder(ModBlocks.POLISHED_COAL_BLOCK.block().get())
            .chiseled(ModBlocks.CHISELED_COAL_BLOCK.block().get())
            .bricks(ModBlocks.POLISHED_COAL_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_COAL_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_COAL_STAIRS.block().get())
            .fence(ModBlocks.POLISHED_COAL_FENCE.block().get())
            .fenceGate(ModBlocks.POLISHED_COAL_FENCE_GATE.block().get())
            .wall(ModBlocks.POLISHED_COAL_WALL.block().get())
            .button(ModBlocks.POLISHED_COAL_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_COAL_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_COAL_BRICKS = familyBuilder(ModBlocks.POLISHED_COAL_BRICKS.block().get())
            .slab(ModBlocks.POLISHED_COAL_BRICK_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_COAL_BRICK_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_COAL_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COAL_ADORNED_BRICKS = familyBuilder(ModBlocks.COAL_ADORNED_BRICKS.block().get())
            .slab(ModBlocks.COAL_ADORNED_BRICK_SLAB.block().get())
            .stairs(ModBlocks.COAL_ADORNED_BRICK_STAIRS.block().get())
            .fence(ModBlocks.COAL_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.COAL_ADORNED_BRICK_FENCE_GATE.block().get())
            .wall(ModBlocks.COAL_ADORNED_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MALACHITE = familyBuilder(ModBlocks.MALACHITE_BLOCK.block().get())
            .bricks(ModBlocks.MALACHITE_BRICKS.block().get())
            .chiseled(ModBlocks.CHISELED_MALACHITE_BLOCK.block().get())
            .slab(ModBlocks.MALACHITE_SLAB.block().get())
            .stairs(ModBlocks.MAlACHITE_STAIRS.block().get())
            .wall(ModBlocks.MALACHITE_WALL.block().get())
            .button(ModBlocks.MALACHITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.MALACHITE_PRESSURE_PLATE.block().get())
            .fence(ModBlocks.MALACHITE_FENCE.block().get())
            .fenceGate(ModBlocks.MALACHITE_FENCE_GATE.block().get())
            .door(ModBlocks.MALACHITE_DOOR.block().get())
            .trapdoor(ModBlocks.MALACHITE_TRAPDOOR.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MALACHITE_BRICKS = familyBuilder(ModBlocks.MALACHITE_BRICKS.block().get())
            .slab(ModBlocks.MALACHITE_BRICK_SLAB.block().get())
            .stairs(ModBlocks.MALACHITE_BRICK_STAIRS.block().get())
            .wall(ModBlocks.MALACHITE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MALACHITE_ADORNED_BRICKS = familyBuilder(ModBlocks.MALACHITE_ADORNED_BRICKS.block().get())
            .slab(ModBlocks.MALACHITE_ADORNED_BRICK_SLAB.block().get())
            .stairs(ModBlocks.MALACHITE_ADORNED_BRICK_STAIRS.block().get())
            .wall(ModBlocks.MALACHITE_ADORNED_BRICK_WALL.block().get())
            .fence(ModBlocks.MALACHITE_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.MALACHITE_ADORNED_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily AMETHYST = familyBuilder(Blocks.AMETHYST_BLOCK)
            .slab(ModBlocks.AMETHYST_SLAB.block().get())
            .stairs(ModBlocks.AMETHYST_STAIRS.block().get())
            .wall(ModBlocks.AMETHYST_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_AMETHYST = familyBuilder(ModBlocks.POLISHED_AMETHYST_BLOCK.block().get())
            .bricks(ModBlocks.POLISHED_AMETHYST_BRICKS.block().get())
            .chiseled(ModBlocks.CHISELED_AMETHYST_BLOCK.block().get())
            .slab(ModBlocks.POLISHED_AMETHYST_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_AMETHYST_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_AMETHYST_WALL.block().get())
            .fence(ModBlocks.POLISHED_AMETHYST_FENCE.block().get())
            .fenceGate(ModBlocks.POLISHED_AMETHYST_FENCE_GATE.block().get())
            .button(ModBlocks.POLISHED_AMETHYST_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_AMETHYST_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_AMETHYST_BRICKS = familyBuilder(ModBlocks.POLISHED_AMETHYST_BRICKS.block().get())
            .stairs(ModBlocks.POLISHED_AMETHYST_BRICK_STAIRS.block().get())
            .slab(ModBlocks.POLISHED_AMETHYST_BRICK_SLAB.block().get())
            .wall(ModBlocks.POLISHED_AMETHYST_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily AMETHYST_ADORNED_BRICKS = familyBuilder(ModBlocks.AMETHYST_ADORNED_BRICKS.block().get())
            .slab(ModBlocks.AMETHYST_ADORNED_BRICK_SLAB.block().get())
            .stairs(ModBlocks.AMETHYST_ADORNED_BRICK_STAIRS.block().get())
            .wall(ModBlocks.AMETHYST_ADORNED_BRICK_WALL.block().get())
            .fence(ModBlocks.AMETHYST_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(ModBlocks.AMETHYST_ADORNED_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PACKED_ICE = familyBuilder(Blocks.PACKED_ICE)
            .slab(ModBlocks.PACKED_ICE_SLAB.block().get())
            .stairs(ModBlocks.PACKED_ICE_STAIRS.block().get())
            .wall(ModBlocks.PACKED_ICE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLUE_ICE = familyBuilder(Blocks.BLUE_ICE)
            .slab(ModBlocks.BLUE_ICE_SLAB.block().get())
            .stairs(ModBlocks.BLUE_ICE_STAIRS.block().get())
            .wall(ModBlocks.BLUE_ICE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SNOW = familyBuilder(Blocks.SNOW_BLOCK)
            .slab(ModBlocks.SNOW_SLAB.block().get())
            .stairs(ModBlocks.SNOW_STAIRS.block().get())
            .wall(ModBlocks.SNOW_WALL.block().get())
            .getFamily();
    public static final BlockFamily BONE_BLOCK = familyBuilder(Blocks.BONE_BLOCK)
            .slab(ModBlocks.BONE_SLAB.block().get())
            .stairs(ModBlocks.BONE_STAIRS.block().get())
            .wall(ModBlocks.BONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RAW_IRON = familyBuilder(Blocks.RAW_IRON_BLOCK)
            .slab(ModBlocks.RAW_IRON_SLAB.block().get())
            .stairs(ModBlocks.RAW_IRON_STAIRS.block().get())
            .wall(ModBlocks.RAW_IRON_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RAW_COPPER = familyBuilder(Blocks.RAW_COPPER_BLOCK)
            .slab(ModBlocks.RAW_COPPER_SLAB.block().get())
            .stairs(ModBlocks.RAW_COPPER_STAIRS.block().get())
            .wall(ModBlocks.RAW_COPPER_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RAW_GOLD = familyBuilder(Blocks.RAW_GOLD_BLOCK)
            .slab(ModBlocks.RAW_GOLD_SLAB.block().get())
            .stairs(ModBlocks.RAW_GOLD_STAIRS.block().get())
            .wall(ModBlocks.RAW_GOLD_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_WOOL = familyBuilder(Blocks.WHITE_WOOL)
            .slab(ModBlocks.WHITE_WOOL_SLAB.block().get())
            .stairs(ModBlocks.WHITE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_GRAY_WOOL = familyBuilder(Blocks.LIGHT_GRAY_WOOL)
            .slab(ModBlocks.LIGHT_GRAY_WOOL_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GRAY_WOOL = familyBuilder(Blocks.GRAY_WOOL)
            .slab(ModBlocks.GRAY_WOOL_SLAB.block().get())
            .stairs(ModBlocks.GRAY_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLACK_WOOL = familyBuilder(Blocks.BLACK_WOOL)
            .slab(ModBlocks.BLACK_WOOL_SLAB.block().get())
            .stairs(ModBlocks.BLACK_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BROWN_WOOL = familyBuilder(Blocks.BROWN_WOOL)
            .slab(ModBlocks.BROWN_WOOL_SLAB.block().get())
            .stairs(ModBlocks.BROWN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily RED_WOOL = familyBuilder(Blocks.RED_WOOL)
            .slab(ModBlocks.RED_WOOL_SLAB.block().get())
            .stairs(ModBlocks.RED_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily ORANGE_WOOL = familyBuilder(Blocks.ORANGE_WOOL)
            .slab(ModBlocks.ORANGE_WOOL_SLAB.block().get())
            .stairs(ModBlocks.ORANGE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily YELLOW_WOOL = familyBuilder(Blocks.YELLOW_WOOL)
            .slab(ModBlocks.YELLOW_WOOL_SLAB.block().get())
            .stairs(ModBlocks.YELLOW_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIME_WOOL = familyBuilder(Blocks.LIME_WOOL)
            .slab(ModBlocks.LIME_WOOL_SLAB.block().get())
            .stairs(ModBlocks.LIME_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GREEN_WOOL = familyBuilder(Blocks.GREEN_WOOL)
            .slab(ModBlocks.GREEN_WOOL_SLAB.block().get())
            .stairs(ModBlocks.GREEN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily CYAN_WOOL = familyBuilder(Blocks.CYAN_WOOL)
            .slab(ModBlocks.CYAN_WOOL_SLAB.block().get())
            .stairs(ModBlocks.CYAN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_BLUE_WOOL = familyBuilder(Blocks.LIGHT_BLUE_WOOL)
            .slab(ModBlocks.LIGHT_BLUE_WOOL_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLUE_WOOL = familyBuilder(Blocks.BLUE_WOOL)
            .slab(ModBlocks.BLUE_WOOL_SLAB.block().get())
            .stairs(ModBlocks.BLUE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PURPLE_WOOL = familyBuilder(Blocks.PURPLE_WOOL)
            .slab(ModBlocks.PURPLE_WOOL_SLAB.block().get())
            .stairs(ModBlocks.PURPLE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily MAGENTA_WOOL = familyBuilder(Blocks.MAGENTA_WOOL)
            .slab(ModBlocks.MAGENTA_WOOL_SLAB.block().get())
            .stairs(ModBlocks.MAGENTA_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PINK_WOOL = familyBuilder(Blocks.PINK_WOOL)
            .slab(ModBlocks.PINK_WOOL_SLAB.block().get())
            .stairs(ModBlocks.PINK_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily WHITE_CONCRETE = familyBuilder(Blocks.WHITE_CONCRETE)
            .slab(ModBlocks.WHITE_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.WHITE_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.WHITE_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_GRAY_CONCRETE = familyBuilder(Blocks.LIGHT_GRAY_CONCRETE)
            .slab(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.LIGHT_GRAY_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GRAY_CONCRETE = familyBuilder(Blocks.GRAY_CONCRETE)
            .slab(ModBlocks.GRAY_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.GRAY_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.GRAY_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_CONCRETE = familyBuilder(Blocks.BLACK_CONCRETE)
            .slab(ModBlocks.BLACK_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.BLACK_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.BLACK_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BROWN_CONCRETE = familyBuilder(Blocks.BROWN_CONCRETE)
            .slab(ModBlocks.BROWN_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.BROWN_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.BROWN_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_CONCRETE = familyBuilder(Blocks.RED_CONCRETE)
            .slab(ModBlocks.RED_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.RED_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.RED_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_CONCRETE = familyBuilder(Blocks.ORANGE_CONCRETE)
            .slab(ModBlocks.ORANGE_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.ORANGE_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.ORANGE_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily YELLOW_CONCRETE = familyBuilder(Blocks.YELLOW_CONCRETE)
            .slab(ModBlocks.YELLOW_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.YELLOW_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.YELLOW_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIME_CONCRETE = familyBuilder(Blocks.LIME_CONCRETE)
            .slab(ModBlocks.LIME_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.LIME_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.LIME_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GREEN_CONCRETE = familyBuilder(Blocks.GREEN_CONCRETE)
            .slab(ModBlocks.GREEN_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.GREEN_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.GREEN_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CYAN_CONCRETE = familyBuilder(Blocks.CYAN_CONCRETE)
            .slab(ModBlocks.CYAN_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.CYAN_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.CYAN_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_BLUE_CONCRETE = familyBuilder(Blocks.LIGHT_BLUE_CONCRETE)
            .slab(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.LIGHT_BLUE_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLUE_CONCRETE = familyBuilder(Blocks.BLUE_CONCRETE)
            .slab(ModBlocks.BLUE_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.BLUE_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.BLUE_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PURPLE_CONCRETE = familyBuilder(Blocks.PURPLE_CONCRETE)
            .slab(ModBlocks.PURPLE_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.PURPLE_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.PURPLE_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MAGENTA_CONCRETE = familyBuilder(Blocks.MAGENTA_CONCRETE)
            .slab(ModBlocks.MAGENTA_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.MAGENTA_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.MAGENTA_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_CONCRETE = familyBuilder(Blocks.PINK_CONCRETE)
            .slab(ModBlocks.PINK_CONCRETE_SLAB.block().get())
            .stairs(ModBlocks.PINK_CONCRETE_STAIRS.block().get())
            .wall(ModBlocks.PINK_CONCRETE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily TERRACOTTA = familyBuilder(Blocks.TERRACOTTA)
            .slab(ModBlocks.TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_TERRACOTTA = familyBuilder(Blocks.WHITE_TERRACOTTA)
            .slab(ModBlocks.WHITE_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.WHITE_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.WHITE_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_GRAY_TERRACOTTA = familyBuilder(Blocks.LIGHT_GRAY_TERRACOTTA)
            .slab(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GRAY_TERRACOTTA = familyBuilder(Blocks.GRAY_TERRACOTTA)
            .slab(ModBlocks.GRAY_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.GRAY_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.GRAY_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_TERRACOTTA = familyBuilder(Blocks.BLACK_TERRACOTTA)
            .slab(ModBlocks.BLACK_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.BLACK_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.BLACK_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BROWN_TERRACOTTA = familyBuilder(Blocks.BROWN_TERRACOTTA)
            .slab(ModBlocks.BROWN_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.BROWN_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.BROWN_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_TERRACOTTA = familyBuilder(Blocks.RED_TERRACOTTA)
            .slab(ModBlocks.RED_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.RED_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.RED_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_TERRACOTTA = familyBuilder(Blocks.ORANGE_TERRACOTTA)
            .slab(ModBlocks.ORANGE_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.ORANGE_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.ORANGE_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily YELLOW_TERRACOTTA = familyBuilder(Blocks.YELLOW_TERRACOTTA)
            .slab(ModBlocks.YELLOW_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.YELLOW_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.YELLOW_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIME_TERRACOTTA = familyBuilder(Blocks.LIME_TERRACOTTA)
            .slab(ModBlocks.LIME_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.LIME_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.LIME_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GREEN_TERRACOTTA = familyBuilder(Blocks.GREEN_TERRACOTTA)
            .slab(ModBlocks.GREEN_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.GREEN_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.GREEN_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CYAN_TERRACOTTA = familyBuilder(Blocks.CYAN_TERRACOTTA)
            .slab(ModBlocks.CYAN_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.CYAN_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.CYAN_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_BLUE_TERRACOTTA = familyBuilder(Blocks.LIGHT_BLUE_TERRACOTTA)
            .slab(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLUE_TERRACOTTA = familyBuilder(Blocks.BLUE_TERRACOTTA)
            .slab(ModBlocks.BLUE_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.BLUE_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.BLUE_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PURPLE_TERRACOTTA = familyBuilder(Blocks.PURPLE_TERRACOTTA)
            .slab(ModBlocks.PURPLE_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.PURPLE_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.PURPLE_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MAGENTA_TERRACOTTA = familyBuilder(Blocks.MAGENTA_TERRACOTTA)
            .slab(ModBlocks.MAGENTA_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.MAGENTA_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.MAGENTA_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_TERRACOTTA = familyBuilder(Blocks.PINK_TERRACOTTA)
            .slab(ModBlocks.PINK_TERRACOTTA_SLAB.block().get())
            .stairs(ModBlocks.PINK_TERRACOTTA_STAIRS.block().get())
            .wall(ModBlocks.PINK_TERRACOTTA_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily REDSTONE_LAMP = familyBuilder(Blocks.REDSTONE_LAMP)
            .slab(ModBlocks.REDSTONE_LAMP_SLAB.block().get())
            .stairs(ModBlocks.REDSTONE_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily WHITE_LAMP = familyBuilder(ModBlocks.WHITE_LAMP.block().get())
            .slab(ModBlocks.WHITE_LAMP_SLAB.block().get())
            .stairs(ModBlocks.WHITE_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_GRAY_LAMP = familyBuilder(ModBlocks.LIGHT_GRAY_LAMP.block().get())
            .slab(ModBlocks.LIGHT_GRAY_LAMP_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_GRAY_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GRAY_LAMP = familyBuilder(ModBlocks.GRAY_LAMP.block().get())
            .slab(ModBlocks.GRAY_LAMP_SLAB.block().get())
            .stairs(ModBlocks.GRAY_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLACK_LAMP = familyBuilder(ModBlocks.BLACK_LAMP.block().get())
            .slab(ModBlocks.BLACK_LAMP_SLAB.block().get())
            .stairs(ModBlocks.BLACK_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BROWN_LAMP = familyBuilder(ModBlocks.BROWN_LAMP.block().get())
            .slab(ModBlocks.BROWN_LAMP_SLAB.block().get())
            .stairs(ModBlocks.BROWN_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily RED_LAMP = familyBuilder(ModBlocks.RED_LAMP.block().get())
            .slab(ModBlocks.RED_LAMP_SLAB.block().get())
            .stairs(ModBlocks.RED_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily ORANGE_LAMP = familyBuilder(ModBlocks.ORANGE_LAMP.block().get())
            .slab(ModBlocks.ORANGE_LAMP_SLAB.block().get())
            .stairs(ModBlocks.ORANGE_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily YELLOW_LAMP = familyBuilder(ModBlocks.YELLOW_LAMP.block().get())
            .slab(ModBlocks.YELLOW_LAMP_SLAB.block().get())
            .stairs(ModBlocks.YELLOW_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIME_LAMP = familyBuilder(ModBlocks.LIME_LAMP.block().get())
            .slab(ModBlocks.LIME_LAMP_SLAB.block().get())
            .stairs(ModBlocks.LIME_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GREEN_LAMP = familyBuilder(ModBlocks.GREEN_LAMP.block().get())
            .slab(ModBlocks.GREEN_LAMP_SLAB.block().get())
            .stairs(ModBlocks.GREEN_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily CYAN_LAMP = familyBuilder(ModBlocks.CYAN_LAMP.block().get())
            .slab(ModBlocks.CYAN_LAMP_SLAB.block().get())
            .stairs(ModBlocks.CYAN_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_BLUE_LAMP = familyBuilder(ModBlocks.LIGHT_BLUE_LAMP.block().get())
            .slab(ModBlocks.LIGHT_BLUE_LAMP_SLAB.block().get())
            .stairs(ModBlocks.LIGHT_BLUE_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLUE_LAMP = familyBuilder(ModBlocks.BLUE_LAMP.block().get())
            .slab(ModBlocks.BLUE_LAMP_SLAB.block().get())
            .stairs(ModBlocks.BLUE_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PURPLE_LAMP = familyBuilder(ModBlocks.PURPLE_LAMP.block().get())
            .slab(ModBlocks.PURPLE_LAMP_SLAB.block().get())
            .stairs(ModBlocks.PURPLE_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily MAGENTA_LAMP = familyBuilder(ModBlocks.MAGENTA_LAMP.block().get())
            .slab(ModBlocks.MAGENTA_LAMP_SLAB.block().get())
            .stairs(ModBlocks.MAGENTA_LAMP_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PINK_LAMP = familyBuilder(ModBlocks.PINK_LAMP.block().get())
            .slab(ModBlocks.PINK_LAMP_SLAB.block().get())
            .stairs(ModBlocks.PINK_LAMP_STAIRS.block().get())
            .getFamily();
}