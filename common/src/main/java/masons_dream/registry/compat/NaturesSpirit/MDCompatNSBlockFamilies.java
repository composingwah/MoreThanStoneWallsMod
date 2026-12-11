package masons_dream.registry.compat.NaturesSpirit;

import com.google.common.collect.Maps;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import masons_dream.CommonClass;

import java.util.Map;
import java.util.stream.Stream;

@SuppressWarnings("unused")
public class MDCompatNSBlockFamilies {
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

    public static final BlockFamily TRAVERTINE = familyBuilder(NSBlocks.TRAVERTINE.getBase().get())
            .wall(MDCompatNSBlocks.TRAVERTINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_TRAVERTINE = familyBuilder(NSBlocks.TRAVERTINE.getPolished().get())
            .button(MDCompatNSBlocks.POLISHED_TRAVERTINE_BUTTON.block().get())
            .pressurePlate(MDCompatNSBlocks.POLISHED_TRAVERTINE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily TRAVERTINE_TILES = familyBuilder(NSBlocks.TRAVERTINE.getTiles().get())
            .fence(MDCompatNSBlocks.TRAVERTINE_TILE_FENCE.block().get())
            .fenceGate(MDCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily MOSSY_TRAVERTINE = familyBuilder(MDCompatNSBlocks.MOSSY_TRAVERTINE.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_TRAVERTINE_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_TRAVERTINE_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_TRAVERTINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_TRAVERTINE = familyBuilder(MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_TRAVERTINE_TILES = familyBuilder(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_WALL.block().get())
            .fence(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.block().get())
            .fenceGate(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily CHERT = familyBuilder(NSBlocks.CHERT.getBase().get())
            .wall(MDCompatNSBlocks.CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_CHERT = familyBuilder(MDCompatNSBlocks.COBBLED_CHERT.block().get())
            .stairs(MDCompatNSBlocks.COBBlED_CHERT_STAIRS.block().get())
            .slab(MDCompatNSBlocks.COBBLED_CHERT_SLAB.block().get())
            .wall(MDCompatNSBlocks.COBBLED_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CHERT = familyBuilder(NSBlocks.CHERT.getPolished().get())
            .button(MDCompatNSBlocks.POLISHED_CHERT_BUTTON.block().get())
            .pressurePlate(MDCompatNSBlocks.POLISHED_CHERT_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHERT_TILES = familyBuilder(NSBlocks.CHERT.getTiles().get())
            .fence(MDCompatNSBlocks.CHERT_TILE_FENCE.block().get())
            .fenceGate(MDCompatNSBlocks.CHERT_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily MOSSY_CHERT = familyBuilder(MDCompatNSBlocks.MOSSY_CHERT.block().get())
            .bricks(MDCompatNSBlocks.MOSSY_POLISHED_CHERT.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_CHERT_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_CHERT_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_CHERT = familyBuilder(MDCompatNSBlocks.MOSSY_COBBLED_CHERT.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_COBBLED_CHERT_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_COBBLED_CHERT_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_COBBLED_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_CHERT = familyBuilder(MDCompatNSBlocks.MOSSY_POLISHED_CHERT.block().get())
            .bricks(MDCompatNSBlocks.MOSSY_CHERT_BRICKS.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_POLISHED_CHERT_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_POLISHED_CHERT_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_POLISHED_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHERT_BRICKS = familyBuilder(MDCompatNSBlocks.MOSSY_CHERT_BRICKS.block().get())
            .bricks(MDCompatNSBlocks.MOSSY_CHERT_TILES.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_CHERT_BRICK_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_CHERT_BRICK_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_CHERT_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHERT_TILES = familyBuilder(MDCompatNSBlocks.MOSSY_CHERT_TILES.block().get())
            .stairs(MDCompatNSBlocks.MOSSY_CHERT_TILE_STAIRS.block().get())
            .slab(MDCompatNSBlocks.MOSSY_CHERT_TILE_SLAB.block().get())
            .wall(MDCompatNSBlocks.MOSSY_CHERT_TILE_WALL.block().get())
            .fence(MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.block().get())
            .fenceGate(MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily SMOOTH_PINK_SANDSTONE = familyBuilder(NSBlocks.SMOOTH_PINK_SANDSTONE.get())
            .wall(MDCompatNSBlocks.SMOOTH_PINK_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_PINK_SANDSTONE = familyBuilder(NSBlocks.CUT_PINK_SANDSTONE.get())
            .bricks(MDCompatNSBlocks.PINK_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatNSBlocks.CUT_PINK_SANDSTONE_STAIRS.block().get())
            .wall(MDCompatNSBlocks.CUT_PINK_SANDSTONE_WALL.block().get())
            .button(MDCompatNSBlocks.CUT_PINK_SANDSTONE_BUTTON.block().get())
            .pressurePlate(MDCompatNSBlocks.CUT_PINK_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_SANDSTONE_BRICKS = familyBuilder(MDCompatNSBlocks.PINK_SANDSTONE_BRICKS.block().get())
            .bricks(MDCompatNSBlocks.PINK_SANDSTONE_TILES.block().get())
            .cracked(MDCompatNSBlocks.CRACKED_PINK_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatNSBlocks.PINK_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(MDCompatNSBlocks.PINK_SANDSTONE_BRICK_SLAB.block().get())
            .wall(MDCompatNSBlocks.PINK_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_SANDSTONE_TILES = familyBuilder(MDCompatNSBlocks.PINK_SANDSTONE_TILES.block().get())
            .cracked(MDCompatNSBlocks.CRACKED_PINK_SANDSTONE_TILES.block().get())
            .stairs(MDCompatNSBlocks.PINK_SANDSTONE_TILE_STAIRS.block().get())
            .slab(MDCompatNSBlocks.PINK_SANDSTONE_TILE_SLAB.block().get())
            .wall(MDCompatNSBlocks.PINK_SANDSTONE_TILE_WALL.block().get())
            .fence(MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
