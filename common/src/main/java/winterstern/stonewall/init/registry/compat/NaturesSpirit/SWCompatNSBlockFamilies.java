package winterstern.stonewall.init.registry.compat.NaturesSpirit;

import com.google.common.collect.Maps;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import winterstern.stonewall.CommonClass;

import java.util.Map;
import java.util.stream.Stream;

public class SWCompatNSBlockFamilies {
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

    public static final BlockFamily TRAVERTINE = familyBuilder(NSBlocks.TRAVERTINE.getBase().get())
            .wall(SWCompatNSBlocks.TRAVERTINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_TRAVERTINE = familyBuilder(NSBlocks.TRAVERTINE.getPolished().get())
            .button(SWCompatNSBlocks.POLISHED_TRAVERTINE_BUTTON.block().get())
            .pressurePlate(SWCompatNSBlocks.POLISHED_TRAVERTINE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily TRAVERTINE_TILES = familyBuilder(NSBlocks.TRAVERTINE.getTiles().get())
            .fence(SWCompatNSBlocks.TRAVERTINE_TILE_FENCE.block().get())
            .fenceGate(SWCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily MOSSY_TRAVERTINE = familyBuilder(SWCompatNSBlocks.MOSSY_TRAVERTINE.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_TRAVERTINE_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_TRAVERTINE_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_TRAVERTINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_TRAVERTINE = familyBuilder(SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_TRAVERTINE_TILES = familyBuilder(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_WALL.block().get())
            .fence(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.block().get())
            .fenceGate(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily CHERT = familyBuilder(NSBlocks.CHERT.getBase().get())
            .wall(SWCompatNSBlocks.CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily COBBLED_CHERT = familyBuilder(SWCompatNSBlocks.COBBLED_CHERT.block().get())
            .stairs(SWCompatNSBlocks.COBBlED_CHERT_STAIRS.block().get())
            .slab(SWCompatNSBlocks.COBBLED_CHERT_SLAB.block().get())
            .wall(SWCompatNSBlocks.COBBLED_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_CHERT = familyBuilder(NSBlocks.CHERT.getPolished().get())
            .button(SWCompatNSBlocks.POLISHED_CHERT_BUTTON.block().get())
            .pressurePlate(SWCompatNSBlocks.POLISHED_CHERT_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CHERT_TILES = familyBuilder(NSBlocks.CHERT.getTiles().get())
            .fence(SWCompatNSBlocks.CHERT_TILE_FENCE.block().get())
            .fenceGate(SWCompatNSBlocks.CHERT_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily MOSSY_CHERT = familyBuilder(SWCompatNSBlocks.MOSSY_CHERT.block().get())
            .bricks(SWCompatNSBlocks.MOSSY_POLISHED_CHERT.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_CHERT_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_CHERT_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_COBBLED_CHERT = familyBuilder(SWCompatNSBlocks.MOSSY_COBBLED_CHERT.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_COBBLED_CHERT_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_COBBLED_CHERT_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_COBBLED_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_POLISHED_CHERT = familyBuilder(SWCompatNSBlocks.MOSSY_POLISHED_CHERT.block().get())
            .bricks(SWCompatNSBlocks.MOSSY_CHERT_BRICKS.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_POLISHED_CHERT_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_POLISHED_CHERT_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_POLISHED_CHERT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHERT_BRICKS = familyBuilder(SWCompatNSBlocks.MOSSY_CHERT_BRICKS.block().get())
            .bricks(SWCompatNSBlocks.MOSSY_CHERT_TILES.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_CHERT_BRICK_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_CHERT_BRICK_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_CHERT_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MOSSY_CHERT_TILES = familyBuilder(SWCompatNSBlocks.MOSSY_CHERT_TILES.block().get())
            .stairs(SWCompatNSBlocks.MOSSY_CHERT_TILE_STAIRS.block().get())
            .slab(SWCompatNSBlocks.MOSSY_CHERT_TILE_SLAB.block().get())
            .wall(SWCompatNSBlocks.MOSSY_CHERT_TILE_WALL.block().get())
            .fence(SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.block().get())
            .fenceGate(SWCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();

    public static final BlockFamily SMOOTH_PINK_SANDSTONE = familyBuilder(NSBlocks.SMOOTH_PINK_SANDSTONE.get())
            .wall(SWCompatNSBlocks.SMOOTH_PINK_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_PINK_SANDSTONE = familyBuilder(NSBlocks.CUT_PINK_SANDSTONE.get())
            .bricks(SWCompatNSBlocks.PINK_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatNSBlocks.CUT_PINK_SANDSTONE_STAIRS.block().get())
            .wall(SWCompatNSBlocks.CUT_PINK_SANDSTONE_WALL.block().get())
            .button(SWCompatNSBlocks.CUT_PINK_SANDSTONE_BUTTON.block().get())
            .pressurePlate(SWCompatNSBlocks.CUT_PINK_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_SANDSTONE_BRICKS = familyBuilder(SWCompatNSBlocks.PINK_SANDSTONE_BRICKS.block().get())
            .bricks(SWCompatNSBlocks.PINK_SANDSTONE_TILES.block().get())
            .cracked(SWCompatNSBlocks.CRACKED_PINK_SANDSTONE_BRICKS.block().get())
            .stairs(SWCompatNSBlocks.PINK_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(SWCompatNSBlocks.PINK_SANDSTONE_BRICK_SLAB.block().get())
            .wall(SWCompatNSBlocks.PINK_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_SANDSTONE_TILES = familyBuilder(SWCompatNSBlocks.PINK_SANDSTONE_TILES.block().get())
            .cracked(SWCompatNSBlocks.CRACKED_PINK_SANDSTONE_TILES.block().get())
            .stairs(SWCompatNSBlocks.PINK_SANDSTONE_TILE_STAIRS.block().get())
            .slab(SWCompatNSBlocks.PINK_SANDSTONE_TILE_SLAB.block().get())
            .wall(SWCompatNSBlocks.PINK_SANDSTONE_TILE_WALL.block().get())
            .fence(SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(SWCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}
