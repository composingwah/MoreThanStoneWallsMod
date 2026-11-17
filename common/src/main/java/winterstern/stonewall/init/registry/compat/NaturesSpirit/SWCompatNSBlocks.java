package winterstern.stonewall.init.registry.compat.NaturesSpirit;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.block.redstone.SWRedstoneOreBlock;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.various.SWWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

public final class SWCompatNSBlocks {
    private SWCompatNSBlocks() {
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

    static BlockWithItemRegistryHandle<SWFenceBlock> fence(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceBlock(properties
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

    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, BlockBehaviour.Properties properties, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceGateBlock(type, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, BlockBehaviour.Properties properties) {
        return fenceGate(name, properties, WoodType.BAMBOO);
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

    static BlockWithItemRegistryHandle<SWExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
        //Gives ores different properties depending on their source material
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("travertine")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.COLOR_LIGHT_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("chert")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.WOOD;
            destroyTime = strength * 0.7F;
            explosionResistance = strength;
        } else {
            soundType = SoundType.STONE;
            mapColor = MapColor.STONE;
            destroyTime = strength;
            explosionResistance = strength;
        }
        return Services.REGISTRY.registerBlockWithItem(name, _ -> new SWExperienceBlock(intProvider, BlockBehaviour.Properties
                .ofFullCopy(Blocks.STONE)
                .requiresCorrectToolForDrops()
                .sound(soundType)
                .mapColor(mapColor)
                .destroyTime(destroyTime)
                .explosionResistance(explosionResistance)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    static BlockWithItemRegistryHandle<SWRedstoneOreBlock> redstoneOres(String name, IntProvider intProvider, float strength) {
        //Same as for OreBlocks, but for RedstoneOreBlocks
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("travertine")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.COLOR_LIGHT_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("chert")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.WOOD;
            destroyTime = strength * 0.7F;
            explosionResistance = strength;
        } else {
            soundType = SoundType.STONE;
            mapColor = MapColor.STONE;
            destroyTime = strength;
            explosionResistance = strength;
        }
        return Services.REGISTRY.registerBlockWithItem(name, _ -> new SWRedstoneOreBlock(intProvider, BlockBehaviour.Properties
                .ofFullCopy(Blocks.REDSTONE_ORE)
                .requiresCorrectToolForDrops()
                .sound(soundType)
                .mapColor(mapColor)
                .destroyTime(destroyTime)
                .explosionResistance(explosionResistance)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    //Main Registry Body
    //Travertine

    public static final BlockWithItemRegistryHandle<SWWallBlock> TRAVERTINE_WALL =
            wall("travertine_wall",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.5F)
                            .mapColor(DyeColor.LIGHT_GRAY));

    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_TRAVERTINE_BUTTON =
            button("polished_travertine_button",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.5F)
                            .mapColor(DyeColor.LIGHT_GRAY),
                    BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_TRAVERTINE_PRESSURE_PLATE =
            pressurePlate("polished_travertine_pressure_plate",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.5F)
                            .mapColor(DyeColor.LIGHT_GRAY),
                    BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<SWFenceBlock> TRAVERTINE_TILE_FENCE =
            fence("travertine_tile_fence",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.5F)
                            .mapColor(DyeColor.LIGHT_GRAY));
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> TRAVERTINE_TILE_FENCE_GATE =
            fenceGate("travertine_tile_fence_gate",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.5F)
                            .mapColor(DyeColor.LIGHT_GRAY),
                    SWWoodTypes.STONE);

    //Mossy travertine

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_TRAVERTINE =
            block("mossy_travertine",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.5F)
                            .mapColor(DyeColor.LIGHT_GRAY));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_TRAVERTINE_STAIRS =
            stairs("mossy_travertine_stairs", () -> MOSSY_TRAVERTINE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_TRAVERTINE_SLAB =
            slab("mossy_travertine_slab", () -> MOSSY_TRAVERTINE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_TRAVERTINE_WALL =
            wall("mossy_travertine_wall", () -> MOSSY_TRAVERTINE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_TRAVERTINE =
            block("mossy_polished_travertine", () -> MOSSY_TRAVERTINE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_TRAVERTINE_STAIRS =
            stairs("mossy_polished_travertine_stairs", () -> MOSSY_POLISHED_TRAVERTINE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_TRAVERTINE_SLAB =
            slab("mossy_polished_travertine_slab", () -> MOSSY_POLISHED_TRAVERTINE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_TRAVERTINE_WALL =
            wall("mossy_polished_travertine_wall", () -> MOSSY_POLISHED_TRAVERTINE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_TRAVERTINE_TILES =
            block("mossy_travertine_tiles", () -> MOSSY_POLISHED_TRAVERTINE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_TRAVERTINE_TILE_STAIRS =
            stairs("mossy_travertine_tile_stairs", () -> MOSSY_TRAVERTINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_TRAVERTINE_TILE_SLAB =
            slab("mossy_travertine_tile_slab", () -> MOSSY_TRAVERTINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_TRAVERTINE_TILE_WALL =
            wall("mossy_travertine_tile_wall", () -> MOSSY_TRAVERTINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_TRAVERTINE_TILE_FENCE =
            fence("mossy_travertine_tile_fence", () -> MOSSY_TRAVERTINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_TRAVERTINE_TILE_FENCE_GATE =
            fenceGate("mossy_travertine_tile_fence_gate", () -> MOSSY_TRAVERTINE_TILES.block().get());

    //Chert

    public static final BlockWithItemRegistryHandle<SWWallBlock> CHERT_WALL =
            wall("chert_wall",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD));

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_CHERT =
            block("cobbled_chert",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(1.2F)
                            .mapColor(MapColor.WOOD));
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBlED_CHERT_STAIRS =
            stairs("cobbled_chert_stairs", () -> COBBLED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_CHERT_SLAB =
            slab("cobbled_chert_slab", () -> COBBLED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_CHERT_WALL =
            wall("cobbled_chert_wall", () -> COBBLED_CHERT.block().get());

    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_CHERT_BUTTON =
            button("polished_chert_button",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD),
                    BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_CHERT_PRESSURE_PLATE =
            pressurePlate("polished_chert_pressure_plate",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD),
                    BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<SWFenceBlock> CHERT_TILE_FENCE =
            fence("chert_tile_fence",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD));
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> CHERT_TILE_FENCE_GATE =
            fenceGate("chert_tile_fence_gate",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD),
                    SWWoodTypes.STONE);

    //Mossy Chert

    public static final BlockWithItemRegistryHandle<SWRotatedPillarBlock> MOSSY_CHERT =
            Services.REGISTRY.registerBlockWithItem("mossy_chert", _ ->
                    new SWRotatedPillarBlock(
                            BlockBehaviour.Properties
                                    .ofFullCopy(Blocks.STONE)
                                    .strength(0.9F)
                                    .mapColor(MapColor.WOOD)
                                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "mossy_chert")))
                    )

            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CHERT_STAIRS =
            stairs("mossy_chert_stairs", () -> MOSSY_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CHERT_SLAB =
            slab("mossy_chert_slab", () -> MOSSY_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CHERT_WALL =
            wall("mossy_chert_wall", () -> MOSSY_CHERT.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_CHERT =
            block("mossy_cobbled_chert", () -> COBBLED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_CHERT_STAIRS =
            stairs("mossy_cobbled_chert_stairs", () -> MOSSY_COBBLED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_CHERT_SLAB =
            slab("mossy_cobbled_chert_slab", () -> MOSSY_COBBLED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_CHERT_WALL =
            wall("mossy_cobbled_chert_wall", () -> MOSSY_COBBLED_CHERT.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_CHERT =
            block("mossy_polished_chert",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_CHERT_STAIRS =
            stairs("mossy_polished_chert_stairs", () -> MOSSY_POLISHED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_CHERT_SLAB =
            slab("mossy_polished_chert_slab", () -> MOSSY_POLISHED_CHERT.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_CHERT_WALL =
            wall("mossy_polished_chert_wall", () -> MOSSY_POLISHED_CHERT.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CHERT_BRICKS =
            block("mossy_chert_bricks",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CHERT_BRICK_STAIRS =
            stairs("mossy_chert_brick_stairs", () -> MOSSY_CHERT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CHERT_BRICK_SLAB =
            slab("mossy_chert_brick_slab", () -> MOSSY_CHERT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CHERT_BRICK_WALL =
            wall("mossy_chert_brick_wall", () -> MOSSY_CHERT_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CHERT_TILES =
            block("mossy_chert_tiles",
                    BlockBehaviour.Properties
                            .ofFullCopy(Blocks.STONE)
                            .strength(0.9F)
                            .mapColor(MapColor.WOOD));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CHERT_TILE_STAIRS =
            stairs("mossy_chert_tile_stairs", () -> MOSSY_CHERT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CHERT_TILE_SLAB =
            slab("mossy_chert_tile_slab", () -> MOSSY_CHERT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CHERT_TILE_WALL =
            wall("mossy_chert_tile_wall", () -> MOSSY_CHERT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_CHERT_TILE_FENCE =
            fence("mossy_chert_tile_fence", () -> MOSSY_CHERT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_CHERT_TILE_FENCE_GATE =
            fenceGate("mossy_chert_tile_fence_gate", () -> MOSSY_CHERT_TILES.block().get(), SWWoodTypes.STONE);

    //Pink Sandstone

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_PINK_SANDSTONE_WALL =
            wall("smooth_pink_sandstone_wall", () -> Blocks.SMOOTH_SANDSTONE);

    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_PINK_SANDSTONE_STAIRS =
            stairs("cut_pink_sandstone_stairs", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_PINK_SANDSTONE_WALL =
            wall("cut_pink_sandstone_wall", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_PINK_SANDSTONE_BUTTON =
            button("cut_pink_sandstone_button", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_PINK_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_pink_sandstone_pressure_plate", () -> Blocks.CUT_SANDSTONE);

    public static final BlockWithItemRegistryHandle<SWBlock> PINK_SANDSTONE_BRICKS =
            block("pink_sandstone_bricks", () -> SWBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_PINK_SANDSTONE_BRICKS =
            block("cracked_pink_sandstone_bricks", () -> PINK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> PINK_SANDSTONE_BRICK_STAIRS =
            stairs("pink_sandstone_brick_stairs", () -> PINK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PINK_SANDSTONE_BRICK_SLAB =
            slab("pink_sandstone_brick_slab", () -> PINK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PINK_SANDSTONE_BRICK_WALL =
            wall("pink_sandstone_brick_wall", () -> PINK_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> PINK_SANDSTONE_TILES =
            block("pink_sandstone_tiles", () -> SWBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_PINK_SANDSTONE_TILES =
            block("cracked_pink_sandstone_tiles", () -> PINK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> PINK_SANDSTONE_TILE_STAIRS =
            stairs("pink_sandstone_tile_stairs", () -> PINK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PINK_SANDSTONE_TILE_SLAB =
            slab("pink_sandstone_tile_slab", () -> PINK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PINK_SANDSTONE_TILE_WALL =
            wall("pink_sandstone_tile_wall", () -> PINK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> PINK_SANDSTONE_TILE_FENCE =
            fence("pink_sandstone_tile_fence", () -> PINK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> PINK_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("pink_sandstone_tile_fence_gate", () -> PINK_SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Ore Variants:

    //Coal

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_COAL_ORE =
            ores("travertine_coal_ore", SWBlocks.coalProvider, SWBlocks.coalStrength);

    //Iron

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_IRON_ORE =
            ores("travertine_iron_ore", SWBlocks.ironProvider, SWBlocks.ironStrength);

    //Copper

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_COPPER_ORE =
            ores("travertine_copper_ore", SWBlocks.copperProvider, SWBlocks.copperStrength);

    //Gold

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_GOLD_ORE =
            ores("travertine_gold_ore", SWBlocks.goldProvider, SWBlocks.goldStrength);

    //Redstone

    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> TRAVERTINE_REDSTONE_ORE =
            redstoneOres("travertine_redstone_ore", SWBlocks.redstoneProvider, SWBlocks.redstoneStrength);

    //Emerald

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_EMERALD_ORE =
            ores("travertine_emerald_ore", SWBlocks.emeraldProvider, SWBlocks.emeraldStrength);

    //Lapis

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_LAPIS_ORE =
            ores("travertine_lapis_ore", SWBlocks.lapisProvider, SWBlocks.lapisStrength);

    //Diamond

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_DIAMOND_ORE =
            ores("travertine_diamond_ore", SWBlocks.diamondProvider, SWBlocks.diamondStrength);

    //Malachite

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TRAVERTINE_MALACHITE_ORE =
            ores("travertine_malachite_ore", SWBlocks.malachiteProvider, SWBlocks.malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHERT_MALACHITE_ORE =
            ores("chert_malachite_ore", SWBlocks.malachiteProvider, SWBlocks.malachiteStrength);

}
