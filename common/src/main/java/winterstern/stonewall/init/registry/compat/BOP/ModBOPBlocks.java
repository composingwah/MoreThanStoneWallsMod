package winterstern.stonewall.init.registry.compat.BOP;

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
import winterstern.stonewall.init.various.ModBlockSetTypes;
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
    static BlockWithItemRegistryHandle<ModBlock> block(String name, BlockBehaviour.Properties properties) {
        return block(name, _ ->
                new ModBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModStairBlock> stairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModSlabBlock> slab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModWallBlock> wall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModWallBlock(properties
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
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModButtonBlock(type, pressedTime, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return button(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, BlockBehaviour.Properties properties) {
        return button(name, properties, BlockSetType.STONE);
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
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModPressurePlateBlock(type, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return pressurePlate(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties) {
        return pressurePlate(name, properties, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<ModAmethystBlock> gemBlock(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
                );
    }
    static BlockWithItemRegistryHandle<ModAmethystBlock> gemBlock(String name, Supplier<Block> base, int lightLevel) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .lightLevel((statex) -> lightLevel)
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystBlock> gemBlock(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystStairBlock> gemStairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystStairBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystStairBlock> gemStairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystSlabBlock> gemSlab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystSlabBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystSlabBlock> gemSlab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystWallBlock> gemWall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystWallBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystWallBlock> gemWall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystWallBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystFenceBlock> gemFence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystFenceBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }
    static BlockWithItemRegistryHandle<ModAmethystFenceGateBlock> gemFenceGate(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModAmethystFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), 1.5F)
        );
    }

    //Main Registry Body

    //White Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_WHITE_SANDSTONE_WALL =
            wall("smooth_white_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_WHITE_SANDSTONE_STAIRS =
            stairs("cut_white_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_WHITE_SANDSTONE_WALL =
            wall("cut_white_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_WHITE_SANDSTONE_BUTTON =
            button("cut_white_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_WHITE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_white_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<ModBlock> WHITE_SANDSTONE_BRICKS =
            block("white_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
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
            wall("smooth_orange_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_ORANGE_SANDSTONE_STAIRS =
            stairs("cut_orange_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_ORANGE_SANDSTONE_WALL =
            wall("cut_orange_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_ORANGE_SANDSTONE_BUTTON =
            button("cut_orange_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_ORANGE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_orange_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<ModBlock> ORANGE_SANDSTONE_BRICKS =
            block("orange_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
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
            wall("smooth_black_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_BLACK_SANDSTONE_STAIRS =
            stairs("cut_black_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_BLACK_SANDSTONE_WALL =
            wall("cut_black_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_BLACK_SANDSTONE_BUTTON =
            button("cut_black_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_BLACK_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_black_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<ModBlock> BLACK_SANDSTONE_BRICKS =
            block("black_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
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
            stairs("brimstone_stairs", BlockBehaviour.Properties.of()
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .mapColor(MapColor.COLOR_YELLOW)
                            .requiresCorrectToolForDrops()
                            .strength(0.5F)
                    );
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BRIMSTONE_SLAB =
            slab("brimstone_slab", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.5F)
            );
    public static final BlockWithItemRegistryHandle<ModWallBlock> BRIMSTONE_WALL =
            wall("brimstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.5F)
            );

    public static final BlockWithItemRegistryHandle<ModBlock> SMOOTH_BRIMSTONE =
            block("smooth_brimstone", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_BRIMSTONE_STAIRS =
            stairs("smooth_brimstone_stairs", () -> ModBOPBlocks.SMOOTH_BRIMSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SMOOTH_BRIMSTONE_SLAB =
            slab("smooth_brimstone_slab", () -> ModBOPBlocks.SMOOTH_BRIMSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_BRIMSTONE_WALL =
            wall("smooth_brimstone_wall", () -> ModBOPBlocks.SMOOTH_BRIMSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> SMOOTH_BRIMSTONE_BUTTON =
            button("smooth_brimstone_button", () -> ModBOPBlocks.SMOOTH_BRIMSTONE.block().get(), ModBlockSetTypes.STONES);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> SMOOTH_BRIMSTONE_PRESSURE_PLATE =
            pressurePlate("smooth_brimstone_pressure_plate", () -> ModBOPBlocks.SMOOTH_BRIMSTONE.block().get(), ModBlockSetTypes.STONES);

    public static final BlockWithItemRegistryHandle<ModBlock> BRIMSTONE_TILES =
            block("brimstone_tiles", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F, 3.0F)
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> BRIMSTONE_TILE_STAIRS =
            stairs("brimstone_tile_stairs", () -> ModBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BRIMSTONE_TILE_SLAB =
            slab("brimstone_tile_slab", () -> ModBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BRIMSTONE_TILE_WALL =
            wall("brimstone_tile_wall", () -> ModBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> BRIMSTONE_TILE_FENCE =
            fence("brimstone_tile_fence", () -> ModBOPBlocks.BRIMSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BRIMSTONE_TILE_FENCE_GATE =
            fenceGate("brimstone_tile_fence_gate", () -> ModBOPBlocks.BRIMSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Rose Quartz Blocks

    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> ROSE_QUARTZ_STAIRS =
            gemStairs("rose_quartz_stairs", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 10)
            );
    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> ROSE_QUARTZ_SLAB =
            gemSlab("rose_quartz_slab", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 10)
            );
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> ROSE_QUARTZ_WALL =
            gemWall("rose_quartz_wall", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 10)
            );

    public static final BlockWithItemRegistryHandle<ModAmethystBlock> POLISHED_ROSE_QUARTZ_BLOCK =
            gemBlock("polished_rose_quartz_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 6)
            );
    public static final BlockWithItemRegistryHandle<ModAmethystBlock> CHISELED_ROSE_QUARTZ_BLOCK =
            gemBlock("chiseled_rose_quartz_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 11)
            );
    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> POLISHED_ROSE_QUARTZ_STAIRS =
            gemStairs("polished_rose_quartz_stairs", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> POLISHED_ROSE_QUARTZ_SLAB =
            gemSlab("polished_rose_quartz_slab", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> POLISHED_ROSE_QUARTZ_WALL =
            gemWall("polished_rose_quartz_wall", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModAmethystFenceBlock> POLISHED_ROSE_QUARTZ_FENCE =
            gemFence("polished_rose_quartz_fence", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModAmethystFenceGateBlock> POLISHED_ROSE_QUARTZ_FENCE_GATE =
            gemFenceGate("polished_rose_quartz_fence_gate", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_ROSE_QUARTZ_BUTTON =
            button("polished_rose_quartz_button", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get(), ModBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_ROSE_QUARTZ_PRESSURE_PLATE =
            pressurePlate("polished_rose_quartz_pressure_plate", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get(), ModBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<ModAmethystBlock> POLISHED_ROSE_QUARTZ_BRICKS =
            gemBlock("polished_rose_quartz_bricks", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 4)
            );
    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> POLISHED_ROSE_QUARTZ_BRICK_STAIRS =
            gemStairs("polished_rose_quartz_brick_stairs", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> POLISHED_ROSE_QUARTZ_BRICK_SLAB =
            gemSlab("polished_rose_quartz_brick_slab", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> POLISHED_ROSE_QUARTZ_BRICK_WALL =
            gemWall("polished_rose_quartz_brick_wall", () -> ModBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> ROSE_QUARTZ_ADORNED_BRICKS =
            block("rose_quartz_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.CRIMSON_STEM)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .lightLevel((statex) -> 2)
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> ROSE_QUARTZ_ADORNED_BRICK_STAIRS =
            stairs("rose_quartz_adorned_brick_stairs", () -> ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ROSE_QUARTZ_ADORNED_BRICK_SLAB =
            slab("rose_quartz_adorned_brick_slab", () -> ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ROSE_QUARTZ_ADORNED_BRICK_WALL =
            wall("rose_quartz_adorned_brick_wall", () -> ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> ROSE_QUARTZ_ADORNED_BRICK_FENCE =
            fence("rose_quartz_adorned_brick_fence", () -> ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE =
            fenceGate("rose_quartz_adorned_brick_fence_gate", () -> ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get(), ModWoodTypes.AMETHYST);





}
