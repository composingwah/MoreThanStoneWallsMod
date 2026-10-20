package winterstern.stonewall.init.registry.compat.BOP;

import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.various.ModWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ModBOPBlocks {
    private ModBOPBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    // All the methods to simplify the registration in the main body

    static BlockWithItemRegistryHandle<ModBlock> block(String name, Function<BlockBehaviour.Properties, ModBlock> function) {
        return Services.REGISTRY.registerBlockWithItem(name, function);
    }

    static BlockWithItemRegistryHandle<ModBlock> block(String name, Supplier<Block> base) {
        return block(name, _ ->
                new ModBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModFenceGateBlock> fenceGate(String name, Supplier<Block> base) {
        return fenceGate(name, base, WoodType.BAMBOO);
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, Supplier<Block> base, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModButtonBlock(type, pressedTime, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, Supplier<Block> base, BlockSetType type) {
        return button(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, Supplier<Block> base) {
        return button(name, base, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, BlockSetType.STONE);
    }

    //Main Registry Body

    //White Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_WHITE_SANDSTONE_WALL =
            wall("smooth_white_sandstone_wall", () -> BOPBlocks.SMOOTH_BLACK_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_WHITE_SANDSTONE_STAIRS =
            stairs("cut_white_sandstone_stairs", () -> BOPBlocks.CUT_WHITE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_WHITE_SANDSTONE_WALL =
            wall("cut_white_sandstone_wall", () -> BOPBlocks.CUT_WHITE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_WHITE_SANDSTONE_BUTTON =
            button("cut_white_sandstone_button", () -> BOPBlocks.CUT_WHITE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_WHITE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_white_sandstone_pressure_plate", () -> BOPBlocks.CUT_WHITE_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> WHITE_SANDSTONE_BRICKS =
            block("white_sandstone_bricks", () -> BOPBlocks.CUT_WHITE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_WHITE_SANDSTONE_BRICKS =
            block("cracked_white_sandstone_bricks", () -> ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> WHITE_SANDSTONE_BRICK_STAIRS =
            stairs("white_sandstone_brick_stairs", () -> ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> WHITE_SANDSTONE_BRICK_SLAB =
            slab("white_sandstone_brick_slab", () -> ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> WHITE_SANDSTONE_BRICK_WALL =
            wall("white_sandstone_brick_wall", () -> ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> WHITE_SANDSTONE_TILES =
            block("white_sandstone_tiles", () -> ModBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_WHITE_SANDSTONE_TILES =
            block("cracked_white_sandstone_tiles", () -> ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> WHITE_SANDSTONE_TILE_STAIRS =
            stairs("white_sandstone_tile_stairs", () -> ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> WHITE_SANDSTONE_TILE_SLAB =
            slab("white_sandstone_tile_slab", () -> ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> WHITE_SANDSTONE_TILE_WALL =
            wall("white_sandstone_tile_wall", () -> ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> WHITE_SANDSTONE_TILE_FENCE =
            fence("white_sandstone_tile_fence", () -> ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> WHITE_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("white_sandstone_tile_fence_gate", () -> ModBOPBlocks.WHITE_SANDSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Orange Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_ORANGE_SANDSTONE_WALL =
            wall("smooth_orange_sandstone_wall", () -> BOPBlocks.SMOOTH_BLACK_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_ORANGE_SANDSTONE_STAIRS =
            stairs("cut_orange_sandstone_stairs", () -> BOPBlocks.CUT_ORANGE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_ORANGE_SANDSTONE_WALL =
            wall("cut_orange_sandstone_wall", () -> BOPBlocks.CUT_ORANGE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_ORANGE_SANDSTONE_BUTTON =
            button("cut_orange_sandstone_button", () -> BOPBlocks.CUT_ORANGE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_ORANGE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_orange_sandstone_pressure_plate", () -> BOPBlocks.CUT_ORANGE_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> ORANGE_SANDSTONE_BRICKS =
            block("orange_sandstone_bricks", () -> BOPBlocks.CUT_ORANGE_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_ORANGE_SANDSTONE_BRICKS =
            block("cracked_orange_sandstone_bricks", () -> ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> ORANGE_SANDSTONE_BRICK_STAIRS =
            stairs("orange_sandstone_brick_stairs", () -> ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ORANGE_SANDSTONE_BRICK_SLAB =
            slab("orange_sandstone_brick_slab", () -> ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ORANGE_SANDSTONE_BRICK_WALL =
            wall("orange_sandstone_brick_wall", () -> ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> ORANGE_SANDSTONE_TILES =
            block("orange_sandstone_tiles", () -> ModBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_ORANGE_SANDSTONE_TILES =
            block("cracked_orange_sandstone_tiles", () -> ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> ORANGE_SANDSTONE_TILE_STAIRS =
            stairs("orange_sandstone_tile_stairs", () -> ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ORANGE_SANDSTONE_TILE_SLAB =
            slab("orange_sandstone_tile_slab", () -> ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ORANGE_SANDSTONE_TILE_WALL =
            wall("orange_sandstone_tile_wall", () -> ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> ORANGE_SANDSTONE_TILE_FENCE =
            fence("orange_sandstone_tile_fence", () -> ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> ORANGE_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("orange_sandstone_tile_fence_gate", () -> ModBOPBlocks.ORANGE_SANDSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Black Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_BLACK_SANDSTONE_WALL =
            wall("smooth_black_sandstone_wall", () -> BOPBlocks.SMOOTH_BLACK_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_BLACK_SANDSTONE_STAIRS =
            stairs("cut_black_sandstone_stairs", () -> BOPBlocks.CUT_BLACK_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_BLACK_SANDSTONE_WALL =
            wall("cut_black_sandstone_wall", () -> BOPBlocks.CUT_BLACK_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_BLACK_SANDSTONE_BUTTON =
            button("cut_black_sandstone_button", () -> BOPBlocks.CUT_BLACK_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_BLACK_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_black_sandstone_pressure_plate", () -> BOPBlocks.CUT_BLACK_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> BLACK_SANDSTONE_BRICKS =
            block("black_sandstone_bricks", () -> BOPBlocks.CUT_BLACK_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_BLACK_SANDSTONE_BRICKS =
            block("cracked_black_sandstone_bricks", () -> ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BLACK_SANDSTONE_BRICK_STAIRS =
            stairs("black_sandstone_brick_stairs", () -> ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLACK_SANDSTONE_BRICK_SLAB =
            slab("black_sandstone_brick_slab", () -> ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLACK_SANDSTONE_BRICK_WALL =
            wall("black_sandstone_brick_wall", () -> ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> BLACK_SANDSTONE_TILES =
            block("black_sandstone_tiles", () -> ModBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_BLACK_SANDSTONE_TILES =
            block("cracked_black_sandstone_tiles", () -> ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BLACK_SANDSTONE_TILE_STAIRS =
            stairs("black_sandstone_tile_stairs", () -> ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLACK_SANDSTONE_TILE_SLAB =
            slab("black_sandstone_tile_slab", () -> ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLACK_SANDSTONE_TILE_WALL =
            wall("black_sandstone_tile_wall", () -> ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> BLACK_SANDSTONE_TILE_FENCE =
            fence("black_sandstone_tile_fence", () -> ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BLACK_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("black_sandstone_tile_fence_gate", () -> ModBOPBlocks.BLACK_SANDSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Brimstone Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> BRIMSTONE_STAIRS =
            stairs("brimstone_stairs", () -> BOPBlocks.BRIMSTONE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BRIMSTONE_SLAB =
            slab("brimstone_slab", () -> BOPBlocks.BRIMSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BRIMSTONE_WALL =
            wall("brimstone_wall", () -> BOPBlocks.BRIMSTONE);

}
