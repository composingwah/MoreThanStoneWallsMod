package winterstern.stonewall.init.registry.compat.BiomesOPlenty;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.block.amethyst.*;
import winterstern.stonewall.init.various.SWBlockSetTypes;
import winterstern.stonewall.init.various.SWWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

public final class SWCompatBOPBlocks {
    private SWCompatBOPBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    // All the methods to simplify the registration in the main body

    static BlockWithItemRegistryHandle<SWBlock> block(String name, Function<BlockBehaviour.Properties, SWBlock> function) {
        return Services.REGISTRY.registerBlockWithItem(name, function);
    }

    static BlockWithItemRegistryHandle<SWBlock> block(String name, Supplier<Block> base) {
        return block(name, _ ->
                new SWBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWBlock> block(String name, BlockBehaviour.Properties properties) {
        return block(name, _ ->
                new SWBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWStairBlock> stairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWSlabBlock> slab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWWallBlock> wall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWWallBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, Supplier<Block> base) {
        return fenceGate(name, base, WoodType.BAMBOO);
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, Supplier<Block> base, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWButtonBlock(type, pressedTime, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, Supplier<Block> base, BlockSetType type) {
        return button(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, Supplier<Block> base) {
        return button(name, base, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWButtonBlock(type, pressedTime, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return button(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, BlockBehaviour.Properties properties) {
        return button(name, properties, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWPressurePlateBlock(type, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return pressurePlate(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties) {
        return pressurePlate(name, properties, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<SWAmethystBlock> gemBlock(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
                );
    }
    static BlockWithItemRegistryHandle<SWAmethystBlock> gemBlock(String name, Supplier<Block> base, int lightLevel) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .lightLevel((statex) -> lightLevel)
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystBlock> gemBlock(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystStairBlock> gemStairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystStairBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystStairBlock> gemStairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystSlabBlock> gemSlab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystSlabBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystSlabBlock> gemSlab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystWallBlock> gemWall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystWallBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystWallBlock> gemWall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystWallBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystFenceBlock> gemFence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystFenceBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<SWAmethystFenceGateBlock> gemFenceGate(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWAmethystFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }

    //Main Registry Body

    //White Sandstone Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_WHITE_SANDSTONE_WALL =
            wall("smooth_white_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_WHITE_SANDSTONE_STAIRS =
            stairs("cut_white_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_WHITE_SANDSTONE_WALL =
            wall("cut_white_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_WHITE_SANDSTONE_BUTTON =
            button("cut_white_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_WHITE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_white_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<SWBlock> WHITE_SANDSTONE_BRICKS =
            block("white_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_WHITE_SANDSTONE_BRICKS =
            block("cracked_white_sandstone_bricks", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> WHITE_SANDSTONE_BRICK_STAIRS =
            stairs("white_sandstone_brick_stairs", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> WHITE_SANDSTONE_BRICK_SLAB =
            slab("white_sandstone_brick_slab", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> WHITE_SANDSTONE_BRICK_WALL =
            wall("white_sandstone_brick_wall", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> WHITE_SANDSTONE_TILES =
            block("white_sandstone_tiles", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_WHITE_SANDSTONE_TILES =
            block("cracked_white_sandstone_tiles", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> WHITE_SANDSTONE_TILE_STAIRS =
            stairs("white_sandstone_tile_stairs", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> WHITE_SANDSTONE_TILE_SLAB =
            slab("white_sandstone_tile_slab", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> WHITE_SANDSTONE_TILE_WALL =
            wall("white_sandstone_tile_wall", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> WHITE_SANDSTONE_TILE_FENCE =
            fence("white_sandstone_tile_fence", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> WHITE_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("white_sandstone_tile_fence_gate", () -> SWCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Orange Sandstone Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_ORANGE_SANDSTONE_WALL =
            wall("smooth_orange_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_ORANGE_SANDSTONE_STAIRS =
            stairs("cut_orange_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_ORANGE_SANDSTONE_WALL =
            wall("cut_orange_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_ORANGE_SANDSTONE_BUTTON =
            button("cut_orange_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_ORANGE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_orange_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<SWBlock> ORANGE_SANDSTONE_BRICKS =
            block("orange_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_ORANGE_SANDSTONE_BRICKS =
            block("cracked_orange_sandstone_bricks", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> ORANGE_SANDSTONE_BRICK_STAIRS =
            stairs("orange_sandstone_brick_stairs", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_SANDSTONE_BRICK_SLAB =
            slab("orange_sandstone_brick_slab", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ORANGE_SANDSTONE_BRICK_WALL =
            wall("orange_sandstone_brick_wall", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> ORANGE_SANDSTONE_TILES =
            block("orange_sandstone_tiles", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_ORANGE_SANDSTONE_TILES =
            block("cracked_orange_sandstone_tiles", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> ORANGE_SANDSTONE_TILE_STAIRS =
            stairs("orange_sandstone_tile_stairs", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_SANDSTONE_TILE_SLAB =
            slab("orange_sandstone_tile_slab", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ORANGE_SANDSTONE_TILE_WALL =
            wall("orange_sandstone_tile_wall", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> ORANGE_SANDSTONE_TILE_FENCE =
            fence("orange_sandstone_tile_fence", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> ORANGE_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("orange_sandstone_tile_fence_gate", () -> SWCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Black Sandstone Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_BLACK_SANDSTONE_WALL =
            wall("smooth_black_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_BLACK_SANDSTONE_STAIRS =
            stairs("cut_black_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_BLACK_SANDSTONE_WALL =
            wall("cut_black_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_BLACK_SANDSTONE_BUTTON =
            button("cut_black_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_BLACK_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_black_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<SWBlock> BLACK_SANDSTONE_BRICKS =
            block("black_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_BLACK_SANDSTONE_BRICKS =
            block("cracked_black_sandstone_bricks", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BLACK_SANDSTONE_BRICK_STAIRS =
            stairs("black_sandstone_brick_stairs", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BLACK_SANDSTONE_BRICK_SLAB =
            slab("black_sandstone_brick_slab", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BLACK_SANDSTONE_BRICK_WALL =
            wall("black_sandstone_brick_wall", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> BLACK_SANDSTONE_TILES =
            block("black_sandstone_tiles", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_BLACK_SANDSTONE_TILES =
            block("cracked_black_sandstone_tiles", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BLACK_SANDSTONE_TILE_STAIRS =
            stairs("black_sandstone_tile_stairs", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BLACK_SANDSTONE_TILE_SLAB =
            slab("black_sandstone_tile_slab", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BLACK_SANDSTONE_TILE_WALL =
            wall("black_sandstone_tile_wall", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> BLACK_SANDSTONE_TILE_FENCE =
            fence("black_sandstone_tile_fence", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> BLACK_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("black_sandstone_tile_fence_gate", () -> SWCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Brimstone Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> BRIMSTONE_STAIRS =
            stairs("brimstone_stairs", BlockBehaviour.Properties.of()
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .mapColor(MapColor.COLOR_YELLOW)
                            .requiresCorrectToolForDrops()
                            .strength(0.5F)
                    );
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BRIMSTONE_SLAB =
            slab("brimstone_slab", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.5F)
            );
    public static final BlockWithItemRegistryHandle<SWWallBlock> BRIMSTONE_WALL =
            wall("brimstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.5F)
            );

    public static final BlockWithItemRegistryHandle<SWBlock> SMOOTH_BRIMSTONE =
            block("smooth_brimstone", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> SMOOTH_BRIMSTONE_STAIRS =
            stairs("smooth_brimstone_stairs", () -> SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SMOOTH_BRIMSTONE_SLAB =
            slab("smooth_brimstone_slab", () -> SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_BRIMSTONE_WALL =
            wall("smooth_brimstone_wall", () -> SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> SMOOTH_BRIMSTONE_BUTTON =
            button("smooth_brimstone_button", () -> SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get(), SWBlockSetTypes.STONES);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> SMOOTH_BRIMSTONE_PRESSURE_PLATE =
            pressurePlate("smooth_brimstone_pressure_plate", () -> SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get(), SWBlockSetTypes.STONES);

    public static final BlockWithItemRegistryHandle<SWBlock> BRIMSTONE_TILES =
            block("brimstone_tiles", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F, 3.0F)
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> BRIMSTONE_TILE_STAIRS =
            stairs("brimstone_tile_stairs", () -> SWCompatBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BRIMSTONE_TILE_SLAB =
            slab("brimstone_tile_slab", () -> SWCompatBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BRIMSTONE_TILE_WALL =
            wall("brimstone_tile_wall", () -> SWCompatBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> BRIMSTONE_TILE_FENCE =
            fence("brimstone_tile_fence", () -> SWCompatBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> BRIMSTONE_TILE_FENCE_GATE =
            fenceGate("brimstone_tile_fence_gate", () -> SWCompatBOPBlocks.BRIMSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Rose Quartz Blocks

    public static final BlockWithItemRegistryHandle<SWAmethystStairBlock> ROSE_QUARTZ_STAIRS =
            gemStairs("rose_quartz_stairs", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 10)
            );
    public static final BlockWithItemRegistryHandle<SWAmethystSlabBlock> ROSE_QUARTZ_SLAB =
            gemSlab("rose_quartz_slab", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 10)
            );
    public static final BlockWithItemRegistryHandle<SWAmethystWallBlock> ROSE_QUARTZ_WALL =
            gemWall("rose_quartz_wall", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 10)
            );

    public static final BlockWithItemRegistryHandle<SWAmethystBlock> POLISHED_ROSE_QUARTZ_BLOCK =
            gemBlock("polished_rose_quartz_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 6)
            );
    public static final BlockWithItemRegistryHandle<SWAmethystBlock> CHISELED_ROSE_QUARTZ_BLOCK =
            gemBlock("chiseled_rose_quartz_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 11)
            );
    public static final BlockWithItemRegistryHandle<SWAmethystStairBlock> POLISHED_ROSE_QUARTZ_STAIRS =
            gemStairs("polished_rose_quartz_stairs", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWAmethystSlabBlock> POLISHED_ROSE_QUARTZ_SLAB =
            gemSlab("polished_rose_quartz_slab", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWAmethystWallBlock> POLISHED_ROSE_QUARTZ_WALL =
            gemWall("polished_rose_quartz_wall", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWAmethystFenceBlock> POLISHED_ROSE_QUARTZ_FENCE =
            gemFence("polished_rose_quartz_fence", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWAmethystFenceGateBlock> POLISHED_ROSE_QUARTZ_FENCE_GATE =
            gemFenceGate("polished_rose_quartz_fence_gate", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_ROSE_QUARTZ_BUTTON =
            button("polished_rose_quartz_button", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_ROSE_QUARTZ_PRESSURE_PLATE =
            pressurePlate("polished_rose_quartz_pressure_plate", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<SWAmethystBlock> POLISHED_ROSE_QUARTZ_BRICKS =
            gemBlock("polished_rose_quartz_bricks", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 4)
            );
    public static final BlockWithItemRegistryHandle<SWAmethystStairBlock> POLISHED_ROSE_QUARTZ_BRICK_STAIRS =
            gemStairs("polished_rose_quartz_brick_stairs", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWAmethystSlabBlock> POLISHED_ROSE_QUARTZ_BRICK_SLAB =
            gemSlab("polished_rose_quartz_brick_slab", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWAmethystWallBlock> POLISHED_ROSE_QUARTZ_BRICK_WALL =
            gemWall("polished_rose_quartz_brick_wall", () -> SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> ROSE_QUARTZ_ADORNED_BRICKS =
            block("rose_quartz_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.CRIMSON_STEM)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .lightLevel((statex) -> 2)
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> ROSE_QUARTZ_ADORNED_BRICK_STAIRS =
            stairs("rose_quartz_adorned_brick_stairs", () -> SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ROSE_QUARTZ_ADORNED_BRICK_SLAB =
            slab("rose_quartz_adorned_brick_slab", () -> SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ROSE_QUARTZ_ADORNED_BRICK_WALL =
            wall("rose_quartz_adorned_brick_wall", () -> SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> ROSE_QUARTZ_ADORNED_BRICK_FENCE =
            fence("rose_quartz_adorned_brick_fence", () -> SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE =
            fenceGate("rose_quartz_adorned_brick_fence_gate", () -> SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get(), SWWoodTypes.AMETHYST);





}
