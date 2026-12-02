package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.block.cryingObsidian.SWCryingObsidianSlabBlock;
import winterstern.stonewall.init.block.cryingObsidian.SWCryingObsidianStairBlock;
import winterstern.stonewall.init.block.cryingObsidian.SWCryingObsidianWallBlock;
import winterstern.stonewall.init.block.gem.*;
import winterstern.stonewall.init.block.magma.*;
import winterstern.stonewall.init.block.redstone.*;
import winterstern.stonewall.init.various.SWBlockSetTypes;
import winterstern.stonewall.init.various.SWWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;


public final class SWBlocks {
    private SWBlocks() {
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
                        .ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWSlabBlock(BlockBehaviour.Properties
                .ofFullCopy(base.get())
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy((BlockBehaviour) base.get())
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
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, BlockSetType.STONE);
    }

    static BlockWithItemRegistryHandle<SWGemBlock> gemBlock(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemBlock> gemBlock(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemBlock> gemBlock(String name, Supplier<Block> base, int lightLevel) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .lightLevel((statex) -> lightLevel)
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemStairBlock> gemStairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemStairBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemStairBlock> gemStairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemSlabBlock> gemSlab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemSlabBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemSlabBlock> gemSlab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemWallBlock> gemWall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemWallBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemWallBlock> gemWall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemWallBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemFenceBlock> gemFence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemFenceBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemFenceGateBlock> gemFenceGate(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<SWGemFenceGateBlock> gemFenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWGemFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), type)
        );
    }

    static BlockWithItemRegistryHandle<SWExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
        //Gives ores different properties depending on their source material
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("deepslate")) {
            soundType = SoundType.DEEPSLATE;
            mapColor = MapColor.DEEPSLATE;
            destroyTime = strength * 1.5F;
            explosionResistance = strength;
        } else if (name.contains("tuff")) {
            soundType = SoundType.TUFF;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("granite") ){
            soundType = SoundType.STONE;
            mapColor = MapColor.DIRT;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("diorite")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.QUARTZ;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("andesite")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("dripstone")) {
            soundType = SoundType.DRIPSTONE_BLOCK;
            mapColor = MapColor.TERRACOTTA_BROWN;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("calcite")) {
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_WHITE;
            destroyTime = strength * 0.75F;
            explosionResistance = strength;
        } else if (name.contains("basalt")) {
            soundType = SoundType.BASALT;
            mapColor = MapColor.COLOR_BLACK;
            destroyTime = strength * 0.9F;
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
        if (name.contains("deepslate")) {
            soundType = SoundType.DEEPSLATE;
            mapColor = MapColor.DEEPSLATE;
            destroyTime = strength * 1.5F;
            explosionResistance = strength;
        } else if (name.contains("tuff")){
            soundType = SoundType.TUFF;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("granite")){
            soundType = SoundType.STONE;
            mapColor = MapColor.DIRT;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("diorite")){
            soundType = SoundType.STONE;
            mapColor = MapColor.QUARTZ;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("andesite")){
            soundType = SoundType.STONE;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("dripstone")){
            soundType = SoundType.DRIPSTONE_BLOCK;
            mapColor = MapColor.TERRACOTTA_BROWN;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("calcite")){
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_WHITE;
            destroyTime = strength * 0.75F;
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
    static BlockWithItemRegistryHandle<SWHorizontalPaneBlock> horizontalPane(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWHorizontalPaneBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    static DyeColor getDyeColor(String name) { // Sets the DyeColor
        DyeColor dyeColor;
        if (name.contains("white")) dyeColor = DyeColor.WHITE;
        else if (name.contains("light_gray_")) dyeColor = DyeColor.LIGHT_GRAY;
        else if (name.contains("gray_")) dyeColor = DyeColor.GRAY;
        else if (name.contains("black_")) dyeColor = DyeColor.BLACK;
        else if (name.contains("brown_")) dyeColor = DyeColor.BROWN;
        else if (name.contains("orange_")) dyeColor = DyeColor.ORANGE;
        else if (name.contains("yellow_")) dyeColor = DyeColor.YELLOW;
        else if (name.contains("lime_")) dyeColor = DyeColor.LIME;
        else if (name.contains("green_")) dyeColor = DyeColor.GREEN;
        else if (name.contains("cyan_")) dyeColor = DyeColor.CYAN;
        else if (name.contains("light_blue_")) dyeColor = DyeColor.LIGHT_BLUE;
        else if (name.contains("blue_")) dyeColor = DyeColor.BLUE;
        else if (name.contains("purple_")) dyeColor = DyeColor.PURPLE;
        else if (name.contains("magenta_")) dyeColor = DyeColor.MAGENTA;
        else if (name.contains("pink_")) dyeColor = DyeColor.PINK;
        else dyeColor = DyeColor.RED;
        return dyeColor;
    }

    static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> stainedHorizontalPane(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWStainedHorizontalPaneBlock(
                        BlockBehaviour
                                .Properties.ofFullCopy(base.get())
                                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))),
                        getDyeColor(name)));
    }
    static BlockWithItemRegistryHandle<SWBlock> coloredLamp(String name) {
        return block(name, properties -> new SWBlock(properties
                .lightLevel((statex) -> 15)
                .strength(0.3F)
                .sound(SoundType.GLASS)
                .mapColor(getDyeColor(name))
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    //Main Registry Body

    //Stone Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> STONE_WALL =
            wall("stone_wall", () -> Blocks.STONE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> SMOOTH_STONE_STAIRS =
           stairs("smooth_stone_stairs", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_STONE_WALL =
            wall("smooth_stone_wall", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> SMOOTH_STONE_BUTTON =
            button("smooth_stone_button", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> SMOOTH_STONE_PRESSURE_PLATE =
            pressurePlate("smooth_stone_pressure_plate", () -> Blocks.SMOOTH_STONE);

    public static final BlockWithItemRegistryHandle<SWBlock> STONE_TILES =
           block("stone_tiles",
            properties -> new SWBlock(
                    properties
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_STONE_TILES =
            block("cracked_stone_tiles", () -> SWBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> STONE_TILE_STAIRS =
            stairs("stone_tile_stairs", () -> SWBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> STONE_TILE_SLAB =
            slab("stone_tile_slab", () -> SWBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> STONE_TILE_WALL =
            wall("stone_tile_wall", () -> SWBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> STONE_TILE_FENCE =
            fence("stone_tile_fence", () -> SWBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> STONE_TILE_FENCE_GATE =
            fenceGate("stone_tile_fence_gate", () -> SWBlocks.STONE_TILES.block().get(), SWWoodTypes.STONE);

    //Mossy Stone Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_STONE =
            block("mossy_stone",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_STONE_STAIRS =
            stairs("mossy_stone_stairs", () -> SWBlocks.MOSSY_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_STONE_SLAB =
            slab("mossy_stone_slab", () -> SWBlocks.MOSSY_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_STONE_WALL =
            wall("mossy_stone_wall", () -> SWBlocks.MOSSY_STONE.block().get());


    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_SMOOTH_STONE =
            block("mossy_smooth_stone",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_SMOOTH_STONE_STAIRS =
            stairs("mossy_smooth_stone_stairs", () -> SWBlocks.MOSSY_SMOOTH_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_SMOOTH_STONE_SLAB =
            slab("mossy_smooth_stone_slab", () -> SWBlocks.MOSSY_SMOOTH_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_SMOOTH_STONE_WALL =
            wall("mossy_smooth_stone_wall", () -> SWBlocks.MOSSY_SMOOTH_STONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_STONE_TILES =
            block("mossy_stone_tiles",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_STONE_TILE_STAIRS =
            stairs("mossy_stone_tile_stairs", () -> SWBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_STONE_TILE_SLAB =
            slab("mossy_stone_tile_slab", () -> SWBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_STONE_TILE_WALL =
            wall("mossy_stone_tile_wall", () -> SWBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_STONE_TILE_FENCE =
            fence("mossy_stone_tile_fence", () -> SWBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_STONE_TILE_FENCE_GATE =
            fenceGate("mossy_stone_tile_fence_gate", () -> SWBlocks.MOSSY_STONE_TILES.block().get(), SWWoodTypes.STONE);

    //Deepslate Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> DEEPSLATE_STAIRS =
            stairs("deepslate_stairs", () -> Blocks.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> DEEPSLATE_SLAB =
            slab("deepslate_slab", () -> Blocks.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> DEEPSLATE_WALL =
            wall("deepslate_wall", () -> Blocks.DEEPSLATE);

    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_DEEPSLATE_BUTTON =
            button("polished_deepslate_button", () -> Blocks.POLISHED_DEEPSLATE, SWBlockSetTypes.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_DEEPSLATE_PRESSURE_PLATE =
            pressurePlate("polished_deepslate_pressure_plate", () -> Blocks.POLISHED_DEEPSLATE, SWBlockSetTypes.DEEPSLATE);

    public static final BlockWithItemRegistryHandle<SWFenceBlock> DEEPSLATE_TILE_FENCE =
            fence("deepslate_tile_fence", () -> Blocks.DEEPSLATE_TILES);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> DEEPSLATE_TILE_FENCE_GATE =
            fenceGate("deepslate_tile_fence_gate", () -> Blocks.DEEPSLATE_TILES, SWWoodTypes.DEEPSLATE);

    //Mossy Deepslate Blocks

    public static final BlockWithItemRegistryHandle<SWRotatedPillarBlock> MOSSY_DEEPSLATE =
            Services.REGISTRY.registerBlockWithItem("mossy_deepslate", properties ->
                    new SWRotatedPillarBlock(
                            BlockBehaviour.Properties
                                    .ofFullCopy(Blocks.DEEPSLATE)
                                    .setId(ResourceKey.create(
                                                    Registries.BLOCK, Identifier.fromNamespaceAndPath(
                                                            Constants.MOD_ID, "mossy_deepslate")
                                            )
                                    )
                    )
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DEEPSLATE_STAIRS =
            stairs("mossy_deepslate_stairs", () -> SWBlocks.MOSSY_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DEEPSLATE_SLAB =
            slab("mossy_deepslate_slab", () -> SWBlocks.MOSSY_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DEEPSLATE_WALL =
            wall("mossy_deepslate_wall", () -> SWBlocks.MOSSY_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_DEEPSLATE =
            block("mossy_cobbled_deepslate", () -> Blocks.COBBLED_DEEPSLATE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_DEEPSLATE_STAIRS =
            stairs("mossy_cobbled_deepslate_stairs", () -> SWBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_DEEPSLATE_SLAB =
            slab("mossy_cobbled_deepslate_slab", () -> SWBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_DEEPSLATE_WALL =
            wall("mossy_cobbled_deepslate_wall", () -> SWBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_DEEPSLATE =
            block("mossy_polished_deepslate", () -> Blocks.POLISHED_DEEPSLATE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_DEEPSLATE_STAIRS =
            stairs("mossy_polished_deepslate_stairs", () -> SWBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_DEEPSLATE_SLAB =
            slab("mossy_polished_deepslate_slab", () -> SWBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_DEEPSLATE_WALL =
            wall("mossy_polished_deepslate_wall", () -> SWBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DEEPSLATE_BRICKS =
            block("mossy_deepslate_bricks", () -> Blocks.DEEPSLATE_BRICKS);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DEEPSLATE_BRICK_STAIRS =
            stairs("mossy_deepslate_brick_stairs", () -> SWBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DEEPSLATE_BRICK_SLAB =
            slab("mossy_deepslate_brick_slab", () -> SWBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DEEPSLATE_BRICK_WALL =
            wall("mossy_deepslate_brick_wall", () -> SWBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DEEPSLATE_TILES =
            block("mossy_deepslate_tiles", () -> Blocks.DEEPSLATE_TILES);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DEEPSLATE_TILE_STAIRS =
            stairs("mossy_deepslate_tile_stairs", () -> SWBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DEEPSLATE_TILE_SLAB =
            slab("mossy_deepslate_tile_slab", () -> SWBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DEEPSLATE_TILE_WALL =
            wall("mossy_deepslate_tile_wall", () -> SWBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_DEEPSLATE_TILE_FENCE =
            fence("mossy_deepslate_tile_fence", () -> SWBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_DEEPSLATE_TILE_FENCE_GATE =
            fenceGate("mossy_deepslate_tile_fence_gate", () -> SWBlocks.MOSSY_DEEPSLATE_TILES.block().get(), SWWoodTypes.DEEPSLATE);

    //Blackstone Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> BLACKSTONE_TILES =
           block("blackstone_tiles",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_BLACKSTONE_TILES =
            block("cracked_blackstone_tiles", () -> SWBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BLACKSTONE_TILE_STAIRS =
            stairs("blackstone_tile_stairs", () -> SWBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BLACKSTONE_TILE_SLAB =
            slab("blackstone_tile_slab", () -> SWBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BLACKSTONE_TILE_WALL =
            wall("blackstone_tile_wall", () -> SWBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> BLACKSTONE_TILE_FENCE =
            fence("blackstone_tile_fence", () -> SWBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> BLACKSTONE_TILE_FENCE_GATE =
            fenceGate("blackstone_tile_fence_gate", () -> SWBlocks.BLACKSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Gilded Blackstone Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> GILDED_BLACKSTONE_STAIRS =
            stairs("gilded_blackstone_stairs", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GILDED_BLACKSTONE_SLAB =
            slab("gilded_blackstone_slab", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> GILDED_BLACKSTONE_WALL =
            wall("gilded_blackstone_wall", () -> Blocks.GILDED_BLACKSTONE);

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_GILDED_BLACKSTONE =
            block("polished_gilded_blackstone", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<SWBlock> CHISELED_POLISHED_GILDED_BLACKSTONE =
            block("chiseled_polished_gilded_blackstone", () -> SWBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_GILDED_BLACKSTONE_STAIRS =
            stairs("polished_gilded_blackstone_stairs", () -> SWBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_GILDED_BLACKSTONE_SLAB =
            slab("polished_gilded_blackstone_slab", () -> SWBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_GILDED_BLACKSTONE_WALL =
            wall("polished_gilded_blackstone_wall", () -> SWBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> GILDED_BLACKSTONE_BRICKS =
            block("gilded_blackstone_bricks", () -> SWBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> GILDED_BLACKSTONE_BRICK_STAIRS =
            stairs("gilded_blackstone_brick_stairs", () -> SWBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GILDED_BLACKSTONE_BRICK_SLAB =
            slab("gilded_blackstone_brick_slab", () -> SWBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> GILDED_BLACKSTONE_BRICK_WALL =
            wall("gilded_blackstone_brick_wall", () -> SWBlocks.GILDED_BLACKSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> GILDED_BLACKSTONE_TILES =
            block("gilded_blackstone_tiles", () -> SWBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> GILDED_BLACKSTONE_TILE_STAIRS =
            stairs("gilded_blackstone_tile_stairs", () -> SWBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GILDED_BLACKSTONE_TILE_SLAB =
            slab("gilded_blackstone_tile_slab", () -> SWBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> GILDED_BLACKSTONE_TILE_WALL =
            wall("gilded_blackstone_tile_wall", () -> SWBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> GILDED_BLACKSTONE_TILE_FENCE =
            fence("gilded_blackstone_tile_fence", () -> SWBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> GILDED_BLACKSTONE_TILE_FENCE_GATE =
            fenceGate("gilded_blackstone_tile_fence_gate", () -> SWBlocks.GILDED_BLACKSTONE_TILES.block().get(), SWWoodTypes.GILDED_BLACKSTONE);

    //Tuff blocks

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_TUFF =
            block("cobbled_tuff", () -> Blocks.TUFF);
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_TUFF_STAIRS =
            stairs("cobbled_tuff_stairs", () -> SWBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_TUFF_SLAB =
            slab("cobbled_tuff_slab", () -> SWBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_TUFF_WALL =
            wall("cobbled_tuff_wall", () -> SWBlocks.COBBLED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_TUFF_BUTTON =
            button("polished_tuff_button", () -> Blocks.POLISHED_TUFF, SWBlockSetTypes.TUFF);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_TUFF_PRESSURE_PLATE =
            pressurePlate("polished_tuff_pressure_plate", () -> Blocks.POLISHED_TUFF, SWBlockSetTypes.TUFF);

    public static final BlockWithItemRegistryHandle<SWBlock> TUFF_TILES =
            block("tuff_tiles", () -> Blocks.TUFF_BRICKS);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_TUFF_TILES =
            block("cracked_tuff_tiles", () -> SWBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> TUFF_TILE_STAIRS =
            stairs("tuff_tile_stairs", () -> SWBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> TUFF_TILE_SLAB =
            slab("tuff_tile_slab", () -> SWBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> TUFF_TILE_WALL =
            wall("tuff_tile_wall", () -> SWBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> TUFF_TILE_FENCE =
            fence("tuff_tile_fence", () -> SWBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> TUFF_TILE_FENCE_GATE =
            fenceGate("tuff_tile_fence_gate", () -> SWBlocks.TUFF_TILES.block().get(), SWWoodTypes.TUFF);

    //Mossy Tuff Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_TUFF =
            block("mossy_tuff", () -> Blocks.TUFF);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_TUFF_STAIRS =
            stairs("mossy_tuff_stairs", () -> SWBlocks.MOSSY_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_TUFF_SLAB =
            slab("mossy_tuff_slab", () -> SWBlocks.MOSSY_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_TUFF_WALL =
            wall("mossy_tuff_wall", () -> SWBlocks.MOSSY_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_TUFF =
            block("mossy_cobbled_tuff", () -> SWBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_TUFF_STAIRS =
            stairs("mossy_cobbled_tuff_stairs", () -> SWBlocks.MOSSY_COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_TUFF_SLAB =
            slab("mossy_cobbled_tuff_slab", () -> SWBlocks.MOSSY_COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_TUFF_WALL =
            wall("mossy_cobbled_tuff_wall", () -> SWBlocks.MOSSY_COBBLED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_TUFF =
            block("mossy_polished_tuff", () -> Blocks.POLISHED_TUFF);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_TUFF_STAIRS =
            stairs("mossy_polished_tuff_stairs", () -> SWBlocks.MOSSY_POLISHED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_TUFF_SLAB =
            slab("mossy_polished_tuff_slab", () -> SWBlocks.MOSSY_POLISHED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_TUFF_WALL =
            wall("mossy_polished_tuff_wall", () -> SWBlocks.MOSSY_POLISHED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_TUFF_BRICKS =
            block("mossy_tuff_bricks", () -> Blocks.TUFF_BRICKS);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_TUFF_BRICK_STAIRS =
            stairs("mossy_tuff_brick_stairs", () -> SWBlocks.MOSSY_TUFF_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_TUFF_BRICK_SLAB =
            slab("mossy_tuff_brick_slab", () -> SWBlocks.MOSSY_TUFF_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_TUFF_BRICK_WALL =
            wall("mossy_tuff_brick_wall", () -> SWBlocks.MOSSY_TUFF_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_TUFF_TILES =
            block("mossy_tuff_tiles", () -> SWBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_TUFF_TILE_STAIRS =
            stairs("mossy_tuff_tile_stairs", () -> SWBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_TUFF_TILE_SLAB =
            slab("mossy_tuff_tile_slab", () -> SWBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_TUFF_TILE_WALL =
            wall("mossy_tuff_tile_wall", () -> SWBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_TUFF_TILE_FENCE =
            fence("mossy_tuff_tile_fence", () -> SWBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_TUFF_TILE_FENCE_GATE =
            fenceGate("mossy_tuff_tile_fence_gate", () -> SWBlocks.MOSSY_TUFF_TILES.block().get(), SWWoodTypes.TUFF);

    //Granite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_GRANITE =
            block("cobbled_granite", () -> Blocks.GRANITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_GRANITE_STAIRS =
            stairs("cobbled_granite_stairs", () -> SWBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_GRANITE_SLAB =
            slab("cobbled_granite_slab", () -> SWBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_GRANITE_WALL =
            wall("cobbled_granite_wall", () -> SWBlocks.COBBLED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<SWWallBlock> POlISHED_GRANITE_WALL =
            wall("polished_granite_wall", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_GRANITE_BUTTON =
            button("polished_granite_button", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_GRANITE_PRESSURE_PLATE =
           pressurePlate("polished_granite_pressure_plate", () -> Blocks.POLISHED_GRANITE);

    public static final BlockWithItemRegistryHandle<SWBlock> GRANITE_BRICKS =
            block("granite_bricks", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_GRANITE_BRICKS =
            block("cracked_granite_bricks", () -> SWBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> GRANITE_BRICK_STAIRS =
            stairs("granite_brick_stairs", () -> SWBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GRANITE_BRICK_SLAB =
            slab("granite_brick_slab", () -> SWBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> GRANITE_BRICK_WALL =
            wall("granite_brick_wall", () -> SWBlocks.GRANITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> GRANITE_TILES =
            block("granite_tiles", () -> SWBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_GRANITE_TILES =
            block("cracked_granite_tiles", () -> SWBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> GRANITE_TILE_STAIRS =
            stairs("granite_tile_stairs", () -> SWBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GRANITE_TILE_SLAB =
            slab("granite_tile_slab", () -> SWBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> GRANITE_TILE_WALL =
            wall("granite_tile_wall", () -> SWBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> GRANITE_TILE_FENCE =
            fence("granite_tile_fence", () -> SWBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> GRANITE_TILE_FENCE_GATE =
            fenceGate("granite_tile_fence_gate", () -> SWBlocks.GRANITE_TILES.block().get());

    //Mossy Granite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_GRANITE =
            block("mossy_granite", () -> Blocks.GRANITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_GRANITE_STAIRS =
            stairs("mossy_granite_stairs", () -> SWBlocks.MOSSY_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_GRANITE_SLAB =
            slab("mossy_granite_slab", () -> SWBlocks.MOSSY_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_GRANITE_WALL =
            wall("mossy_granite_wall", () -> SWBlocks.MOSSY_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_GRANITE =
            block("mossy_cobbled_granite", () -> SWBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_GRANITE_STAIRS =
            stairs("mossy_cobbled_granite_stairs", () -> SWBlocks.MOSSY_COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_GRANITE_SLAB =
            slab("mossy_cobbled_granite_slab", () -> SWBlocks.MOSSY_COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_GRANITE_WALL =
            wall("mossy_cobbled_granite_wall", () -> SWBlocks.MOSSY_COBBLED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_GRANITE =
            block("mossy_polished_granite", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_GRANITE_STAIRS =
            stairs("mossy_polished_granite_stairs", () -> SWBlocks.MOSSY_POLISHED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_GRANITE_SLAB =
            slab("mossy_polished_granite_slab", () -> SWBlocks.MOSSY_POLISHED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_GRANITE_WALL =
            wall("mossy_polished_granite_wall", () -> SWBlocks.MOSSY_POLISHED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_GRANITE_BRICKS =
            block("mossy_granite_bricks", () -> SWBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_GRANITE_BRICK_STAIRS =
            stairs("mossy_granite_brick_stairs", () -> SWBlocks.MOSSY_GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_GRANITE_BRICK_SLAB =
            slab("mossy_granite_brick_slab", () -> SWBlocks.MOSSY_GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_GRANITE_BRICK_WALL =
            wall("mossy_granite_brick_wall", () -> SWBlocks.MOSSY_GRANITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_GRANITE_TILES =
            block("mossy_granite_tiles", () -> SWBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_GRANITE_TILE_STAIRS =
            stairs("mossy_granite_tile_stairs", () -> SWBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_GRANITE_TILE_SLAB =
            slab("mossy_granite_tile_slab", () -> SWBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_GRANITE_TILE_WALL =
            wall("mossy_granite_tile_wall", () -> SWBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_GRANITE_TILE_FENCE =
            fence("mossy_granite_tile_fence", () -> SWBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_GRANITE_TILE_FENCE_GATE =
            fenceGate("mossy_granite_tile_fence_gate", () -> SWBlocks.MOSSY_GRANITE_TILES.block().get(), SWWoodTypes.STONE);

    //Diorite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_DIORITE =
            block("cobbled_diorite", () -> Blocks.DIORITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_DIORITE_STAIRS =
            stairs("cobbled_diorite_stairs", () -> SWBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_DIORITE_SLAB =
            slab("cobbled_diorite_slab", () -> SWBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_DIORITE_WALL =
            wall("cobbled_diorite_wall", () -> SWBlocks.COBBLED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<SWWallBlock> POlISHED_DIORITE_WALL =
            wall("polished_diorite_wall", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_DIORITE_BUTTON =
            button("polished_diorite_button", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_DIORITE_PRESSURE_PLATE =
            pressurePlate("polished_diorite_pressure_plate", () -> Blocks.POLISHED_DIORITE);

    public static final BlockWithItemRegistryHandle<SWBlock> DIORITE_BRICKS =
            block("diorite_bricks", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_DIORITE_BRICKS =
            block("cracked_diorite_bricks", () -> SWBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> DIORITE_BRICK_STAIRS =
            stairs("diorite_brick_stairs", () -> SWBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> DIORITE_BRICK_SLAB =
            slab("diorite_brick_slab", () -> SWBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> DIORITE_BRICK_WALL =
            wall("diorite_brick_wall", () -> SWBlocks.DIORITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> DIORITE_TILES =
            block("diorite_tiles", () -> SWBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_DIORITE_TILES =
            block("cracked_diorite_tiles", () -> SWBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> DIORITE_TILE_STAIRS =
            stairs("diorite_tile_stairs", () -> SWBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> DIORITE_TILE_SLAB =
            slab("diorite_tile_slab", () -> SWBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> DIORITE_TILE_WALL =
            wall("diorite_tile_wall", () -> SWBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> DIORITE_TILE_FENCE =
            fence("diorite_tile_fence", () -> SWBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> DIORITE_TILE_FENCE_GATE =
            fenceGate("diorite_tile_fence_gate", () -> SWBlocks.DIORITE_TILES.block().get());

    //Mossy Diorite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DIORITE =
            block("mossy_diorite", () -> Blocks.DIORITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DIORITE_STAIRS =
            stairs("mossy_diorite_stairs", () -> SWBlocks.MOSSY_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DIORITE_SLAB =
            slab("mossy_diorite_slab", () -> SWBlocks.MOSSY_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DIORITE_WALL =
            wall("mossy_diorite_wall", () -> SWBlocks.MOSSY_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_DIORITE =
            block("mossy_cobbled_diorite", () -> SWBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_DIORITE_STAIRS =
            stairs("mossy_cobbled_diorite_stairs", () -> SWBlocks.MOSSY_COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_DIORITE_SLAB =
            slab("mossy_cobbled_diorite_slab", () -> SWBlocks.MOSSY_COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_DIORITE_WALL =
            wall("mossy_cobbled_diorite_wall", () -> SWBlocks.MOSSY_COBBLED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_DIORITE =
            block("mossy_polished_diorite", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_DIORITE_STAIRS =
            stairs("mossy_polished_diorite_stairs", () -> SWBlocks.MOSSY_POLISHED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_DIORITE_SLAB =
            slab("mossy_polished_diorite_slab", () -> SWBlocks.MOSSY_POLISHED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_DIORITE_WALL =
            wall("mossy_polished_diorite_wall", () -> SWBlocks.MOSSY_POLISHED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DIORITE_BRICKS =
            block("mossy_diorite_bricks", () -> SWBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DIORITE_BRICK_STAIRS =
            stairs("mossy_diorite_brick_stairs", () -> SWBlocks.MOSSY_DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DIORITE_BRICK_SLAB =
            slab("mossy_diorite_brick_slab", () -> SWBlocks.MOSSY_DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DIORITE_BRICK_WALL =
            wall("mossy_diorite_brick_wall", () -> SWBlocks.MOSSY_DIORITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DIORITE_TILES =
            block("mossy_diorite_tiles", () -> SWBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DIORITE_TILE_STAIRS =
            stairs("mossy_diorite_tile_stairs", () -> SWBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DIORITE_TILE_SLAB =
            slab("mossy_diorite_tile_slab", () -> SWBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DIORITE_TILE_WALL =
            wall("mossy_diorite_tile_wall", () -> SWBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_DIORITE_TILE_FENCE =
            fence("mossy_diorite_tile_fence", () -> SWBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_DIORITE_TILE_FENCE_GATE =
            fenceGate("mossy_diorite_tile_fence_gate", () -> SWBlocks.MOSSY_DIORITE_TILES.block().get(), SWWoodTypes.STONE);

    //Andesite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_ANDESITE =
            block("cobbled_andesite", () -> Blocks.ANDESITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_ANDESITE_STAIRS =
            stairs("cobbled_andesite_stairs", () -> SWBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_ANDESITE_SLAB =
            slab("cobbled_andesite_slab", () -> SWBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_ANDESITE_WALL =
            wall("cobbled_andesite_wall", () -> SWBlocks.COBBLED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<SWWallBlock> POlISHED_ANDESITE_WALL =
            wall("polished_andesite_wall", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_ANDESITE_BUTTON =
            button("polished_andesite_button", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_ANDESITE_PRESSURE_PLATE =
            pressurePlate("polished_andesite_pressure_plate", () -> Blocks.POLISHED_ANDESITE);

    public static final BlockWithItemRegistryHandle<SWBlock> ANDESITE_BRICKS =
            block("andesite_bricks", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_ANDESITE_BRICKS =
            block("cracked_andesite_bricks", () -> SWBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> ANDESITE_BRICK_STAIRS =
            stairs("andesite_brick_stairs", () -> SWBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ANDESITE_BRICK_SLAB =
            slab("andesite_brick_slab", () -> SWBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ANDESITE_BRICK_WALL =
            wall("andesite_brick_wall", () -> SWBlocks.ANDESITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> ANDESITE_TILES =
            block("andesite_tiles", () -> SWBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_ANDESITE_TILES =
            block("cracked_andesite_tiles", () -> SWBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> ANDESITE_TILE_STAIRS =
            stairs("andesite_tile_stairs", () -> SWBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ANDESITE_TILE_SLAB =
            slab("andesite_tile_slab", () -> SWBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ANDESITE_TILE_WALL =
            wall("andesite_tile_wall", () -> SWBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> ANDESITE_TILE_FENCE =
            fence("andesite_tile_fence", () -> SWBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> ANDESITE_TILE_FENCE_GATE =
            fenceGate("andesite_tile_fence_gate", () -> SWBlocks.ANDESITE_TILES.block().get(), SWWoodTypes.STONE);

    //Mossy Andesite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_ANDESITE =
            block("mossy_andesite", () -> Blocks.ANDESITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_ANDESITE_STAIRS =
            stairs("mossy_andesite_stairs", () -> SWBlocks.MOSSY_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_ANDESITE_SLAB =
            slab("mossy_andesite_slab", () -> SWBlocks.MOSSY_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_ANDESITE_WALL =
            wall("mossy_andesite_wall", () -> SWBlocks.MOSSY_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_ANDESITE =
            block("mossy_cobbled_andesite", () -> SWBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_ANDESITE_STAIRS =
            stairs("mossy_cobbled_andesite_stairs", () -> SWBlocks.MOSSY_COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_ANDESITE_SLAB =
            slab("mossy_cobbled_andesite_slab", () -> SWBlocks.MOSSY_COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_ANDESITE_WALL =
            wall("mossy_cobbled_andesite_wall", () -> SWBlocks.MOSSY_COBBLED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_ANDESITE =
            block("mossy_polished_andesite", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_ANDESITE_STAIRS =
            stairs("mossy_polished_andesite_stairs", () -> SWBlocks.MOSSY_POLISHED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_ANDESITE_SLAB =
            slab("mossy_polished_andesite_slab", () -> SWBlocks.MOSSY_POLISHED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_ANDESITE_WALL =
            wall("mossy_polished_andesite_wall", () -> SWBlocks.MOSSY_POLISHED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_ANDESITE_BRICKS =
            block("mossy_andesite_bricks", () -> SWBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_ANDESITE_BRICK_STAIRS =
            stairs("mossy_andesite_brick_stairs", () -> SWBlocks.MOSSY_ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_ANDESITE_BRICK_SLAB =
            slab("mossy_andesite_brick_slab", () -> SWBlocks.MOSSY_ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_ANDESITE_BRICK_WALL =
            wall("mossy_andesite_brick_wall", () -> SWBlocks.MOSSY_ANDESITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_ANDESITE_TILES =
            block("mossy_andesite_tiles", () -> SWBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_ANDESITE_TILE_STAIRS =
            stairs("mossy_andesite_tile_stairs", () -> SWBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_ANDESITE_TILE_SLAB =
            slab("mossy_andesite_tile_slab", () -> SWBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_ANDESITE_TILE_WALL =
            wall("mossy_andesite_tile_wall", () -> SWBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_ANDESITE_TILE_FENCE =
            fence("mossy_andesite_tile_fence", () -> SWBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_ANDESITE_TILE_FENCE_GATE =
            fenceGate("mossy_andesite_tile_fence_gate", () -> SWBlocks.MOSSY_ANDESITE_TILES.block().get(), SWWoodTypes.STONE);

    //Dripstone Blocks

    public static final BlockWithItemRegistryHandle<SWSlabBlock> DRIPSTONE_SLAB =
            slab("dripstone_slab", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> DRIPSTONE_STAIRS =
            stairs("dripstone_stairs", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> DRIPSTONE_WALL =
            wall("dripstone_wall", () -> Blocks.DRIPSTONE_BLOCK);

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_DRIPSTONE =
            block("cobbled_dripstone", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_DRIPSTONE_STAIRS =
            stairs("cobbled_dripstone_stairs", () -> SWBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_DRIPSTONE_SLAB =
            slab("cobbled_dripstone_slab", () -> SWBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_DRIPSTONE_WALL =
            wall("cobbled_dripstone_wall", () -> SWBlocks.COBBLED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_DRIPSTONE =
            block("polished_dripstone", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_DRIPSTONE_STAIRS =
            stairs("polished_dripstone_stairs", () -> SWBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_DRIPSTONE_SLAB =
            slab("polished_dripstone_slab", () -> SWBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_DRIPSTONE_WALL =
            wall("polished_dripstone_wall", () -> SWBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_DRIPSTONE_BUTTON =
            button("polished_dripstone_button", () -> SWBlocks.POLISHED_DRIPSTONE.block().get(), SWBlockSetTypes.DRIPSTONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_DRIPSTONE_PRESSURE_PLATE =
            pressurePlate("polished_dripstone_pressure_plate", () -> SWBlocks.POLISHED_DRIPSTONE.block().get(), SWBlockSetTypes.DRIPSTONE);

    public static final BlockWithItemRegistryHandle<SWBlock> DRIPSTONE_BRICKS =
            block("dripstone_bricks", () -> SWBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_DRIPSTONE_BRICKS =
            block("cracked_dripstone_bricks", () -> SWBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> DRIPSTONE_BRICK_STAIRS =
            stairs("dripstone_brick_stairs", () -> SWBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> DRIPSTONE_BRICK_SLAB =
            slab("dripstone_brick_slab", () -> SWBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> DRIPSTONE_BRICK_WALL =
            wall("dripstone_brick_wall", () -> SWBlocks.DRIPSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> DRIPSTONE_TILES =
            block("dripstone_tiles", () -> SWBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_DRIPSTONE_TILES =
            block("cracked_dripstone_tiles", () -> SWBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> DRIPSTONE_TILE_STAIRS =
            stairs("dripstone_tile_stairs", () -> SWBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> DRIPSTONE_TILE_SLAB =
            slab("dripstone_tile_slab", () -> SWBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> DRIPSTONE_TILE_WALL =
            wall("dripstone_tile_wall", () -> SWBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> DRIPSTONE_TILE_FENCE =
            fence("dripstone_tile_fence", () -> SWBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> DRIPSTONE_TILE_FENCE_GATE =
            fenceGate("dripstone_tile_fence_gate", () -> SWBlocks.DRIPSTONE_TILES.block().get(), SWWoodTypes.DRIPSTONE);

    //Mossy Dripstone Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DRIPSTONE_BLOCK =
            block("mossy_dripstone_block", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DRIPSTONE_STAIRS =
            stairs("mossy_dripstone_stairs", () -> SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DRIPSTONE_SLAB =
            slab("mossy_dripstone_slab", () -> SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DRIPSTONE_WALL =
            wall("mossy_dripstone_wall", () -> SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_DRIPSTONE =
            block("mossy_cobbled_dripstone", () -> SWBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_DRIPSTONE_STAIRS =
            stairs("mossy_cobbled_dripstone_stairs", () -> SWBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_DRIPSTONE_SLAB =
            slab("mossy_cobbled_dripstone_slab", () -> SWBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_DRIPSTONE_WALL =
            wall("mossy_cobbled_dripstone_wall", () -> SWBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_DRIPSTONE =
            block("mossy_polished_dripstone", () -> SWBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_DRIPSTONE_STAIRS =
            stairs("mossy_polished_dripstone_stairs", () -> SWBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_DRIPSTONE_SLAB =
            slab("mossy_polished_dripstone_slab", () -> SWBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_DRIPSTONE_WALL =
            wall("mossy_polished_dripstone_wall", () -> SWBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DRIPSTONE_BRICKS =
            block("mossy_dripstone_bricks", () -> SWBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DRIPSTONE_BRICK_STAIRS =
            stairs("mossy_dripstone_brick_stairs", () -> SWBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DRIPSTONE_BRICK_SLAB =
            slab("mossy_dripstone_brick_slab", () -> SWBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DRIPSTONE_BRICK_WALL =
            wall("mossy_dripstone_brick_wall", () -> SWBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_DRIPSTONE_TILES =
            block("mossy_dripstone_tiles", () -> SWBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_DRIPSTONE_TILE_STAIRS =
            stairs("mossy_dripstone_tile_stairs", () -> SWBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_DRIPSTONE_TILE_SLAB =
            slab("mossy_dripstone_tile_slab", () -> SWBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_DRIPSTONE_TILE_WALL =
            wall("mossy_dripstone_tile_wall", () -> SWBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_DRIPSTONE_TILE_FENCE =
            fence("mossy_dripstone_tile_fence", () -> SWBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_DRIPSTONE_TILE_FENCE_GATE =
            fenceGate("mossy_dripstone_tile_fence_gate", () -> SWBlocks.MOSSY_DRIPSTONE_TILES.block().get(), SWWoodTypes.DRIPSTONE);

    //Calcite Blocks

    public static final BlockWithItemRegistryHandle<SWSlabBlock> CALCITE_SLAB =
            slab("calcite_slab", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> CALCITE_STAIRS =
            stairs("calcite_stairs", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> CALCITE_WALL =
            wall("calcite_wall", () -> Blocks.CALCITE);

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_CALCITE =
            block("cobbled_calcite", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_CALCITE_STAIRS =
            stairs("cobbled_calcite_stairs", () -> SWBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_CALCITE_SLAB =
            slab("cobbled_calcite_slab", () -> SWBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_CALCITE_WALL =
            wall("cobbled_calcite_wall", () -> SWBlocks.COBBLED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_CALCITE =
            block("polished_calcite",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.CALCITE)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_CALCITE_STAIRS =
            stairs("polished_calcite_stairs", () -> SWBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_CALCITE_SLAB =
            slab("polished_calcite_slab", () -> SWBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_CALCITE_WALL =
            wall("polished_calcite_wall", () -> SWBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_CALCITE_BUTTON =
            button("polished_calcite_button", () -> SWBlocks.POLISHED_CALCITE.block().get(), SWBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_CALCITE_PRESSURE_PLATE =
            pressurePlate("polished_calcite_pressure_plate", () -> SWBlocks.POLISHED_CALCITE.block().get(), SWBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<SWBlock> CALCITE_BRICKS =
            block("calcite_bricks", () -> SWBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_CALCITE_BRICKS =
            block("cracked_calcite_bricks", () -> SWBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> CALCITE_BRICK_STAIRS =
            stairs("calcite_brick_stairs", () -> SWBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CALCITE_BRICK_SLAB =
            slab("calcite_brick_slab", () -> SWBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CALCITE_BRICK_WALL =
            wall("calcite_brick_wall", () -> SWBlocks.CALCITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> CALCITE_TILES =
            block("calcite_tiles", () -> SWBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_CALCITE_TILES =
            block("cracked_calcite_tiles", () -> SWBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> CALCITE_TILE_STAIRS =
            stairs("calcite_tile_stairs", () -> SWBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CALCITE_TILE_SLAB =
            slab("calcite_tile_slab", () -> SWBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CALCITE_TILE_WALL =
            wall("calcite_tile_wall", () -> SWBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> CALCITE_TILE_FENCE =
            fence("calcite_tile_fence", () -> SWBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> CALCITE_TILE_FENCE_GATE =
            fenceGate("calcite_tile_fence_gate", () -> SWBlocks.CALCITE_TILES.block().get(), SWWoodTypes.CALCITE);

    //Mossy Andesite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CALCITE =
            block("mossy_calcite", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CALCITE_STAIRS =
            stairs("mossy_calcite_stairs", () -> SWBlocks.MOSSY_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CALCITE_SLAB =
            slab("mossy_calcite_slab", () -> SWBlocks.MOSSY_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CALCITE_WALL =
            wall("mossy_calcite_wall", () -> SWBlocks.MOSSY_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_CALCITE =
            block("mossy_cobbled_calcite", () -> SWBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_CALCITE_STAIRS =
            stairs("mossy_cobbled_calcite_stairs", () -> SWBlocks.MOSSY_COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_CALCITE_SLAB =
            slab("mossy_cobbled_calcite_slab", () -> SWBlocks.MOSSY_COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_CALCITE_WALL =
            wall("mossy_cobbled_calcite_wall", () -> SWBlocks.MOSSY_COBBLED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_CALCITE =
            block("mossy_polished_calcite", () -> SWBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_CALCITE_STAIRS =
            stairs("mossy_polished_calcite_stairs", () -> SWBlocks.MOSSY_POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_CALCITE_SLAB =
            slab("mossy_polished_calcite_slab", () -> SWBlocks.MOSSY_POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_CALCITE_WALL =
            wall("mossy_polished_calcite_wall", () -> SWBlocks.MOSSY_POLISHED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CALCITE_BRICKS =
            block("mossy_calcite_bricks", () -> SWBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CALCITE_BRICK_STAIRS =
            stairs("mossy_calcite_brick_stairs", () -> SWBlocks.MOSSY_CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CALCITE_BRICK_SLAB =
            slab("mossy_calcite_brick_slab", () -> SWBlocks.MOSSY_CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CALCITE_BRICK_WALL =
            wall("mossy_calcite_brick_wall", () -> SWBlocks.MOSSY_CALCITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CALCITE_TILES =
            block("mossy_calcite_tiles", () -> SWBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CALCITE_TILE_STAIRS =
            stairs("mossy_calcite_tile_stairs", () -> SWBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CALCITE_TILE_SLAB =
            slab("mossy_calcite_tile_slab", () -> SWBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CALCITE_TILE_WALL =
            wall("mossy_calcite_tile_wall", () -> SWBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_CALCITE_TILE_FENCE =
            fence("mossy_calcite_tile_fence", () -> SWBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_CALCITE_TILE_FENCE_GATE =
            fenceGate("mossy_calcite_tile_fence_gate", () -> SWBlocks.MOSSY_CALCITE_TILES.block().get(), SWWoodTypes.CALCITE);

//Basalt Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> SMOOTH_BASALT_STAIRS =
            stairs("smooth_basalt_stairs", () -> Blocks.SMOOTH_BASALT);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SMOOTH_BASALT_SLAB =
            slab("smooth_basalt_slab", () -> Blocks.SMOOTH_BASALT);
    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_BASALT_WALL =
            wall("smooth_basalt_wall", () -> Blocks.SMOOTH_BASALT);

    public static final BlockWithItemRegistryHandle<SWStairBlock> BASALT_STAIRS =
            stairs("basalt_stairs", () -> Blocks.BASALT);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BASALT_SLAB =
            slab("basalt_slab", () -> Blocks.BASALT);
    public static final BlockWithItemRegistryHandle<SWWallBlock> BASALT_WALL =
            wall("basalt_wall", () -> Blocks.BASALT);

    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_BASALT_STAIRS =
            stairs("polished_basalt_stairs", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_BASALT_SLAB =
            slab("polished_basalt_slab", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_BASALT_WALL =
            wall("polished_basalt_wall", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_BASALT_BUTTON =
            button("polished_basalt_button", () -> Blocks.POLISHED_BASALT, SWBlockSetTypes.BASALT);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_BASALT_PRESSURE_PLATE =
            pressurePlate("polished_basalt_pressure_plate", () -> Blocks.POLISHED_BASALT, SWBlockSetTypes.BASALT);

    public static final BlockWithItemRegistryHandle<SWBlock> BASALT_BRICKS =
            block("basalt_bricks", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_BASALT_BRICKS =
            block("cracked_basalt_bricks", () -> SWBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BASALT_BRICK_STAIRS =
            stairs("basalt_brick_stairs", () -> SWBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BASALT_BRICK_SLAB =
            slab("basalt_brick_slab", () -> SWBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BASALT_BRICK_WALL =
            wall("basalt_brick_wall", () -> SWBlocks.BASALT_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> BASALT_TILES =
            block("basalt_tiles", () -> SWBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_BASALT_TILES =
            block("cracked_basalt_tiles", () -> SWBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BASALT_TILE_STAIRS =
            stairs("basalt_tile_stairs", () -> SWBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BASALT_TILE_SLAB =
            slab("basalt_tile_slab", () -> SWBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BASALT_TILE_WALL =
            wall("basalt_tile_wall", () -> SWBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> BASALT_TILE_FENCE =
            fence("basalt_tile_fence", () -> SWBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> BASALT_TILE_FENCE_GATE =
            fenceGate("basalt_tile_fence_gate", () -> SWBlocks.BASALT_TILES.block().get(), SWWoodTypes.BASALT);

    //Endstone Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> END_STONE_STAIRS =
            stairs("end_stone_stairs", () -> Blocks.END_STONE);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> END_STONE_SLAB =
            slab("end_stone_slab", () -> Blocks.END_STONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> END_STONE_WALL =
            wall("end_stone_wall", () -> Blocks.END_STONE);

    public static final BlockWithItemRegistryHandle<SWBlock> SMOOTH_END_STONE =
            block("smooth_end_stone",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(4.0F, 9.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> SMOOTH_END_STONE_STAIRS =
            stairs("smooth_end_stone_stairs", () -> SWBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SMOOTH_END_STONE_SLAB =
            slab("smooth_end_stone_slab", () -> SWBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_END_STONE_WALL =
            wall("smooth_end_stone_wall", () -> SWBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> SMOOTH_END_STONE_BUTTON =
            button("smooth_end_stone_button", () -> SWBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> SMOOTH_END_STONE_PRESSURE_PLATE =
            pressurePlate("smooth_end_stone_pressure_plate", () -> SWBlocks.SMOOTH_END_STONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> END_STONE_TILES =
            block("end_stone_tiles", () -> Blocks.END_STONE_BRICKS);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_END_STONE_TILES =
            block("cracked_end_stone_tiles", () -> SWBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> END_STONE_TILE_STAIRS =
            stairs("end_stone_tile_stairs", () -> SWBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> END_STONE_TILE_SLAB =
            slab("end_stone_tile_slab", () -> SWBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> END_STONE_TILE_WALL =
            wall("end_stone_tile_wall", () -> SWBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> END_STONE_TILE_FENCE =
            fence("end_stone_tile_fence", () -> SWBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> END_STONE_TILE_FENCE_GATE =
            fenceGate("end_stone_tile_fence_gate", () -> SWBlocks.END_STONE_TILES.block().get(), SWWoodTypes.STONE);

    //Netherrack Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> NETHERRACK_STAIRS =
            stairs("netherrack_stairs", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> NETHERRACK_SLAB =
            slab("netherrack_slab", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> NETHERRACK_WALL =
            wall("netherrack_wall", () -> Blocks.NETHERRACK);

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_NETHERRACK =
            block("polished_netherrack", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_NETHERRACK_STAIRS =
            stairs("polished_netherrack_stairs", () -> SWBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_NETHERRACK_SLAB =
            slab("polished_netherrack_slab", () -> SWBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_NETHERRACK_WALL =
            wall("polished_netherrack_wall", () -> SWBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_NETHERRACK_BUTTON =
            button("polished_netherrack_button", () -> SWBlocks.POLISHED_NETHERRACK.block().get(), SWBlockSetTypes.NETHERRACK);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_NETHERRACK_PRESSURE_PLATE =
            pressurePlate("polished_netherrack_pressure_plate", () -> SWBlocks.POLISHED_NETHERRACK.block().get(), SWBlockSetTypes.NETHERRACK);

    public static final BlockWithItemRegistryHandle<SWBlock> NETHERRACK_BRICKS =
            block("netherrack_bricks", () -> SWBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> NETHERRACK_BRICK_STAIRS =
            stairs("netherrack_brick_stairs", () -> SWBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> NETHERRACK_BRICK_SLAB =
            slab("netherrack_brick_slab", () -> SWBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> NETHERRACK_BRICK_WALL =
            wall("netherrack_brick_wall", () -> SWBlocks.NETHERRACK_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> NETHERRACK_TILES =
            block("netherrack_tiles", () -> SWBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> NETHERRACK_TILE_STAIRS =
            stairs("netherrack_tile_stairs", () -> SWBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> NETHERRACK_TILE_SLAB =
            slab("netherrack_tile_slab", () -> SWBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> NETHERRACK_TILE_WALL =
            wall("netherrack_tile_wall", () -> SWBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> NETHERRACK_TILE_FENCE =
            fence("netherrack_tile_fence", () -> SWBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> NETHERRACK_TILE_FENCE_GATE =
            fenceGate("netherrack_tile_fence_gate", () -> SWBlocks.NETHERRACK_TILES.block().get(), SWWoodTypes.NETHERRACK);

    //Magma Blocks

    public static final BlockWithItemRegistryHandle<SWMagmaStairBlock> MAGMA_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_stairs", SWMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaSlabBlock> MAGMA_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_slab", SWMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaWallBlock> MAGMA_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_wall", SWMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<SWMagmaBlock> POLISHED_MAGMA_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_magma_block", SWMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaStairBlock> POLISHED_MAGMA_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_magma_stairs", SWMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaSlabBlock> POLISHED_MAGMA_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_magma_slab", SWMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaWallBlock> POLISHED_MAGMA_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_magma_wall", SWMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<SWMagmaBlock> MAGMA_BRICKS =
            Services.REGISTRY.registerBlockWithItem("magma_bricks", SWMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaStairBlock> MAGMA_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_brick_stairs", SWMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaSlabBlock> MAGMA_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_brick_slab", SWMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaWallBlock> MAGMA_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_brick_wall", SWMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<SWMagmaBlock> MAGMA_TILES =
            Services.REGISTRY.registerBlockWithItem("magma_tiles", SWMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaStairBlock> MAGMA_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_tile_stairs", SWMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaSlabBlock> MAGMA_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_tile_slab", SWMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaWallBlock> MAGMA_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_tile_wall", SWMagmaWallBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaFenceBlock> MAGMA_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("magma_tile_fence", SWMagmaFenceBlock::new);
    public static final BlockWithItemRegistryHandle<SWMagmaFenceGateBlock> MAGMA_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("magma_tile_fence_gate", SWMagmaFenceGateBlock::new);

    //Packed Mud Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> PACKED_MUD_STAIRS =
            stairs("packed_mud_stairs", () -> Blocks.PACKED_MUD);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PACKED_MUD_SLAB =
            slab("packed_mud_slab", () -> Blocks.PACKED_MUD);
    public static final BlockWithItemRegistryHandle<SWWallBlock> PACKED_MUD_WALL =
            wall("packed_mud_wall", () -> Blocks.PACKED_MUD);

    public static final BlockWithItemRegistryHandle<SWBlock> FIRED_MUD_BLOCK =
            block("fired_mud_block",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(1.5F, 4.0F)
                                    .sound(SoundType.MUD_BRICKS)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> FIRED_MUD_STAIRS =
            stairs("fired_mud_stairs", () -> SWBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> FIRED_MUD_SLAB =
            slab("fired_mud_slab", () -> SWBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> FIRED_MUD_WALL =
            wall("fired_mud_wall", () -> SWBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> FIRED_MUD_BUTTON =
            button("fired_mud_button", () -> SWBlocks.FIRED_MUD_BLOCK.block().get(), SWBlockSetTypes.MUD_BRICKS);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> FIRED_MUD_PRESSURE_PLATE =
            pressurePlate("fired_mud_pressure_plate", () -> SWBlocks.FIRED_MUD_BLOCK.block().get(), SWBlockSetTypes.MUD_BRICKS);

    public static final BlockWithItemRegistryHandle<SWBlock> MUD_TILES =
            block("mud_tiles", () -> Blocks.MUD_BRICKS);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_MUD_TILES =
            block("cracked_mud_tiles", () -> SWBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MUD_TILE_STAIRS =
            stairs("mud_tile_stairs", () -> SWBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MUD_TILE_SLAB =
            slab("mud_tile_slab", () -> SWBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MUD_TILE_WALL =
            wall("mud_tile_wall", () -> SWBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MUD_TILE_FENCE =
            fence("mud_tile_fence", () -> SWBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MUD_TILE_FENCE_GATE =
            fenceGate("mud_tile_gence_gate", () -> SWBlocks.MUD_TILES.block().get(), SWWoodTypes.MUD_BRICKS);

    //Sandstone Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_SANDSTONE_WALL =
            wall("smooth_sandstone_wall", () -> Blocks.SMOOTH_SANDSTONE);

    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_SANDSTONE_STAIRS =
            stairs("cut_sandstone_stairs", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_SANDSTONE_WALL =
            wall("cut_sandstone_wall", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_SANDSTONE_BUTTON =
            button("cut_sandstone_button", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_sandstone_pressure_plate", () -> Blocks.CUT_SANDSTONE);

    public static final BlockWithItemRegistryHandle<SWBlock> SANDSTONE_BRICKS =
            block("sandstone_bricks", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_SANDSTONE_BRICKS =
            block("cracked_sandstone_bricks", () -> SWBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> SANDSTONE_BRICK_STAIRS =
            stairs("sandstone_brick_stairs", () -> SWBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SANDSTONE_BRICK_SLAB =
            slab("sandstone_brick_slab", () -> SWBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SANDSTONE_BRICK_WALL =
            wall("sandstone_brick_wall", () -> SWBlocks.SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> SANDSTONE_TILES =
            block("sandstone_tiles", () -> SWBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_SANDSTONE_TILES =
            block("cracked_sandstone_tiles", () -> SWBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> SANDSTONE_TILE_STAIRS =
            stairs("sandstone_tile_stairs", () -> SWBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SANDSTONE_TILE_SLAB =
            slab("sandstone_tile_slab", () -> SWBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SANDSTONE_TILE_WALL =
            wall("sandstone_tile_wall", () -> SWBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> SANDSTONE_TILE_FENCE =
            fence("sandstone_tile_fence", () -> SWBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> SANDSTONE_TILE_FENCE_GATE =
            fenceGate("sandstone_tile_fence_gate", () -> SWBlocks.SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Red Sandstone Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_RED_SANDSTONE_WALL =
            wall("smooth_red_sandstone_wall", () -> Blocks.SMOOTH_RED_SANDSTONE);

    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_RED_SANDSTONE_STAIRS =
            stairs("cut_red_sandstone_stairs", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_RED_SANDSTONE_WALL =
            wall("cut_red_sandstone_wall", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_RED_SANDSTONE_BUTTON =
            button("cut_red_sandstone_button", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_RED_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_red_sandstone_pressure_plate", () -> Blocks.CUT_RED_SANDSTONE);

    public static final BlockWithItemRegistryHandle<SWBlock> RED_SANDSTONE_BRICKS =
            block("red_sandstone_bricks", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_RED_SANDSTONE_BRICKS =
            block("cracked_red_sandstone_bricks", () -> SWBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> RED_SANDSTONE_BRICK_STAIRS =
            stairs("red_sandstone_brick_stairs", () -> SWBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> RED_SANDSTONE_BRICK_SLAB =
            slab("red_sandstone_brick_slab", () -> SWBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> RED_SANDSTONE_BRICK_WALL =
            wall("red_sandstone_brick_wall", () -> SWBlocks.RED_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> RED_SANDSTONE_TILES =
            block("red_sandstone_tiles", () -> SWBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_RED_SANDSTONE_TILES =
            block("cracked_red_sandstone_tiles", () -> SWBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> RED_SANDSTONE_TILE_STAIRS =
            stairs("red_sandstone_tile_stairs", () -> SWBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> RED_SANDSTONE_TILE_SLAB =
            slab("red_sandstone_tile_slab", () -> SWBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> RED_SANDSTONE_TILE_WALL =
            wall("red_sandstone_tile_wall", () -> SWBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> RED_SANDSTONE_TILE_FENCE =
            fence("red_sandstone_tile_fence", () -> SWBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> RED_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("red_sandstone_tile_fence_gate", () -> SWBlocks.RED_SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Soul Sandstone

    public static final BlockWithItemRegistryHandle<SWBlock> SOUL_SANDSTONE =
            block("soul_sandstone",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BROWN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(0.8F)));
    public static final BlockWithItemRegistryHandle<SWBlock> CHISELED_SOUL_SANDSTONE =
            block("chiseled_soul_sandstone", () -> SWBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> SOUL_SANDSTONE_STAIRS =
            stairs("soul_sandstone_stairs", () -> SWBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SOUL_SANDSTONE_SLAB =
            slab("soul_sandstone_slab", () -> SWBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SOUL_SANDSTONE_WALL =
            wall("soul_sandstone_wall", () -> SWBlocks.SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> SMOOTH_SOUL_SANDSTONE =
            block("smooth_soul_sandstone",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BROWN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> SMOOTH_SOUL_SANDSTONE_STAIRS =
            stairs("smooth_soul_sandstone_stairs", () -> SWBlocks.SMOOTH_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SMOOTH_SOUL_SANDSTONE_SLAB =
            slab("smooth_soul_sandstone_slab", () -> SWBlocks.SMOOTH_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_SOUL_SANDSTONE_WALL =
            wall("smooth_soul_sandstone_wall", () -> SWBlocks.SMOOTH_SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> CUT_SOUL_SANDSTONE =
            block("cut_soul_sandstone", () -> SWBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_SOUL_SANDSTONE_STAIRS =
            stairs("cut_soul_sandstone_stairs", () -> SWBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CUT_SOUL_SANDSTONE_SLAB =
            slab("cut_soul_sandstone_slab", () -> SWBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_SOUL_SANDSTONE_WALL =
            wall("cut_soul_sandstone_wall", () -> SWBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> CUT_SOUL_SANDSTONE_BUTTON =
            button("cut_soul_sandstone_button", () -> SWBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> CUT_SOUL_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_soul_sandstone_pressure_plate", () -> SWBlocks.CUT_SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> SOUL_SANDSTONE_BRICKS =
            block("soul_sandstone_bricks", () -> SWBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_SOUL_SANDSTONE_BRICKS =
            block("cracked_soul_sandstone_bricks", () -> SWBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> SOUL_SANDSTONE_BRICK_STAIRS =
            stairs("soul_sandstone_brick_stairs", () -> SWBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SOUL_SANDSTONE_BRICK_SLAB =
            slab("soul_sandstone_brick_slab", () -> SWBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SOUL_SANDSTONE_BRICK_WALL =
            wall("soul_sandstone_brick_wall", () -> SWBlocks.SOUL_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> SOUL_SANDSTONE_TILES =
            block("soul_sandstone_tiles", () -> SWBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_SOUL_SANDSTONE_TILES =
            block("cracked_soul_sandstone_tiles", () -> SWBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> SOUL_SANDSTONE_TILE_STAIRS =
            stairs("soul_sandstone_tile_stairs", () -> SWBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SOUL_SANDSTONE_TILE_SLAB =
            slab("soul_sandstone_tile_slab", () -> SWBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SOUL_SANDSTONE_TILE_WALL =
            wall("soul_sandstone_tile_wall", () -> SWBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> SOUL_SANDSTONE_TILE_FENCE =
            fence("soul_sandstone_tile_fence", () -> SWBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> SOUL_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("soul_sandstone_tile_fence_gate", () -> SWBlocks.SOUL_SANDSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Prismarine Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_PRISMARINE =
            block("polished_prismarine", () -> Blocks.PRISMARINE_BRICKS);
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_PRISMARINE_STAIRS =
            stairs("polished_prismarine_stairs", () -> SWBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_PRISMARINE_SLAB =
            slab("polished_prismarine_slab", () -> SWBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_PRISMARINE_WALL =
            wall("polished_prismarine_wall", () -> SWBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_PRISMARINE_BUTTON =
            button("polished_prismarine_button", () -> SWBlocks.POLISHED_PRISMARINE.block().get(), BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_PRISMARINE_PRESSURE_PLATE =
            pressurePlate("polished_prismarine_pressure_plate", () -> SWBlocks.POLISHED_PRISMARINE.block().get(), BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<SWWallBlock>  PRISMARINE_BRICK_WALL =
            wall("prismarine_brick_wall", () -> Blocks.PRISMARINE_BRICKS);

    public static final BlockWithItemRegistryHandle<SWBlock> PRISMARINE_TILES =
            block("prismarine_tiles", () -> Blocks.PRISMARINE_BRICKS);
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_PRISMARINE_TILES =
            block("cracked_prismarine_tiles", () -> SWBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> PRISMARINE_TILE_STAIRS =
            stairs("prismarine_tile_stairs", () -> SWBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PRISMARINE_TILE_SLAB =
            slab("prismarine_tile_slab", () -> SWBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PRISMARINE_TILE_WALL =
            wall("prismarine_tile_wall", () -> SWBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> PRISMARINE_TILE_FENCE =
            fence("prismarine_tile_fence", () -> SWBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> PRISMARINE_TILE_FENCE_GATE =
            fenceGate("prismarine_tile_fence_gate", () -> SWBlocks.PRISMARINE_TILES.block().get());

    //Dark Prismarine Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> DARK_PRISMARINE_WALL =
            wall("dark_prismarine_wall", () -> Blocks.DARK_PRISMARINE);

    //Obsidian

    public static final BlockWithItemRegistryHandle<SWStairBlock> OBSIDIAN_STAIRS =
            stairs("obsidian_stairs", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> OBSIDIAN_SLAB =
            slab("obsidian_slab", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<SWWallBlock> OBSIDIAN_WALL =
            wall("obsidian_wall", () -> Blocks.OBSIDIAN);

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_OBSIDIAN =
            block("polished_obsidian", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_OBSIDIAN_STAIRS =
            stairs("polished_obsidian_stairs", () -> SWBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_OBSIDIAN_SLAB =
            slab("polished_obsidian_slab", () -> SWBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_OBSIDIAN_WALL =
            wall("polished_obsidian_wall", () -> SWBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_OBSIDIAN_BUTTON =
            button("polished_obsidian_button", () -> SWBlocks.POLISHED_OBSIDIAN.block().get(), SWBlockSetTypes.OBSIDIAN, 40);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_OBSIDIAN_PRESSURE_PLATE =
            pressurePlate("polished_obsidian_pressure_plate", () -> SWBlocks.POLISHED_OBSIDIAN.block().get(), SWBlockSetTypes.OBSIDIAN, 40);

    public static final BlockWithItemRegistryHandle<SWBlock> OBSIDIAN_BRICKS =
            block("obsidian_bricks", () -> SWBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> OBSIDIAN_BRICK_STAIRS =
            stairs("obsidian_brick_stairs", () -> SWBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> OBSIDIAN_BRICK_SLAB =
            slab("obsidian_brick_slab", () -> SWBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> OBSIDIAN_BRICK_WALL =
            wall("obsidian_brick_wall", () -> SWBlocks.OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> OBSIDIAN_TILES =
            block("obsidian_tiles", () -> SWBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> OBSIDIAN_TILE_STAIRS =
            stairs("obsidian_tile_stairs", () -> SWBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> OBSIDIAN_TILE_SLAB =
            slab("obsidian_tile_slab", () -> SWBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> OBSIDIAN_TILE_WALL =
            wall("obsidian_tile_wall", () -> SWBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> OBSIDIAN_TILE_FENCE =
            fence("obsidian_tile_fence", () -> SWBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("obsidian_tile_fence_gate", () -> SWBlocks.OBSIDIAN_TILES.block().get(), SWWoodTypes.OBSIDIAN);

    //Crying Obsidian

    public static final BlockWithItemRegistryHandle<SWCryingObsidianStairBlock> CRYING_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_stairs", SWCryingObsidianStairBlock::new);
    public static final BlockWithItemRegistryHandle<SWCryingObsidianSlabBlock> CRYING_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_slab", SWCryingObsidianSlabBlock::new);
    public static final BlockWithItemRegistryHandle<SWCryingObsidianWallBlock> CRYING_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_wall", SWCryingObsidianWallBlock::new);

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_CRYING_OBSIDIAN =
            block("polished_crying_obsidian", () -> Blocks.CRYING_OBSIDIAN);
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_CRYING_OBSIDIAN_STAIRS =
            stairs("polished_crying_obsidian_stairs", () -> SWBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_CRYING_OBSIDIAN_SLAB =
            slab("polished_crying_obsidian_slab", () -> SWBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_CRYING_OBSIDIAN_WALL =
            wall("polished_crying_obsidian_wall", () -> SWBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> CRYING_OBSIDIAN_BRICKS =
            block("crying_obsidian_bricks", () -> SWBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> CRYING_OBSIDIAN_BRICK_STAIRS =
            stairs("crying_obsidian_brick_stairs", () -> SWBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CRYING_OBSIDIAN_BRICK_SLAB =
            slab("crying_obsidian_brick_slab", () -> SWBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CRYING_OBSIDIAN_BRICK_WALL =
            wall("crying_obsidian_brick_wall", () -> SWBlocks.CRYING_OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> CRYING_OBSIDIAN_TILES =
            block("crying_obsidian_tiles", () -> SWBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> CRYING_OBSIDIAN_TILE_STAIRS =
            stairs("crying_obsidian_tile_stairs", () -> SWBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CRYING_OBSIDIAN_TILE_SLAB =
            slab("crying_obsidian_tile_slab", () -> SWBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CRYING_OBSIDIAN_TILE_WALL =
            wall("crying_obsidian_tile_wall", () -> SWBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> CRYING_OBSIDIAN_TILE_FENCE =
            fence("crying_obsidian_tile_fence", () -> SWBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> CRYING_OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("crying_obsidian_tile_fence_gate", () -> SWBlocks.CRYING_OBSIDIAN_TILES.block().get(), SWWoodTypes.OBSIDIAN);

    //Glowstone

    public static final BlockWithItemRegistryHandle<SWStairBlock> GLOWSTONE_STAIRS =
            stairs("glowstone_stairs", () -> Blocks.GLOWSTONE);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GLOWSTONE_SLAB =
            slab("glowstone_slab", () -> Blocks.GLOWSTONE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> GLOWSTONE_WALL =
            wall("glowstone_wall", () -> Blocks.GLOWSTONE);

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_GLOWSTONE =
            block("polished_glowstone",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(0.5F)
                                    .sound(SoundType.GLASS)
                                    .lightLevel((statex) -> 15)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_GLOWSTONE_STAIRS =
            stairs("polished_glowstone_stairs", () -> SWBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_GLOWSTONE_SLAB =
            slab("polished_glowstone_slab", () -> SWBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_GLOWSTONE_WALL =
            wall("polished_glowstone_wall", () -> SWBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_GLOWSTONE_BUTTON =
            button("polished_glowstone_button", () -> SWBlocks.POLISHED_GLOWSTONE.block().get(), BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_GLOWSTONE_PRESSURE_PLATE =
            pressurePlate("polished_glowstone_pressure_plate", () -> SWBlocks.POLISHED_GLOWSTONE.block().get(),  BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<SWBlock> GLOWSTONE_BRICKS =
            block("glowstone_bricks", () -> SWBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_GLOWSTONE_BRICKS =
            block("cracked_glowstone_bricks", () -> SWBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> GLOWSTONE_BRICK_STAIRS =
            stairs("glowstone_brick_stairs", () -> SWBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GLOWSTONE_BRICK_SLAB =
            slab("glowstone_brick_slab", () -> SWBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> GLOWSTONE_BRICK_WALL =
            wall("glowstone_brick_wall", () -> SWBlocks.GLOWSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> GLOWSTONE_TILES =
            block("glowstone_tiles", () -> SWBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWBlock> CRACKED_GLOWSTONE_TILES =
            block("cracked_glowstone_tiles", () -> SWBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> GLOWSTONE_TILE_STAIRS =
            stairs("glowstone_tile_stairs", () -> SWBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> GLOWSTONE_TILE_SLAB =
            slab("glowstone_tile_slab", () -> SWBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> GLOWSTONE_TILE_WALL =
            wall("glowstone_tile_wall", () -> SWBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> GLOWSTONE_TILE_FENCE =
            fence("glowstone_tile_fence", () -> SWBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> GLOWSTONE_TILE_FENCE_GATE =
            fenceGate("glowstone_tile_fence_gate", () -> SWBlocks.GLOWSTONE_TILES.block().get(), SWWoodTypes.STONE);

    //Brick Blocks

    public static final BlockWithItemRegistryHandle<SWFenceBlock> BRICK_FENCE =
            fence("brick_fence", () -> Blocks.BRICKS);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> BRICK_FENCE_GATE =
            fenceGate("brick_fence_gate", () -> Blocks.BRICKS, SWWoodTypes.STONE);

    //Pride Brick Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> PRIDE_BRICKS =
            block("pride_bricks", () -> Blocks.BRICKS);
    public static final BlockWithItemRegistryHandle<SWStairBlock> PRIDE_BRICK_STAIRS =
            stairs("pride_brick_stairs", () -> SWBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PRIDE_BRICK_SLAB =
            slab("pride_brick_slab", () -> SWBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PRIDE_BRICK_WALL =
            wall("pride_brick_wall", () -> SWBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> PRIDE_BRICK_FENCE =
            fence("pride_brick_fence", () -> SWBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> PRIDE_BRICK_FENCE_GATE =
            fenceGate("pride_brick_fence_gate", () -> SWBlocks.PRIDE_BRICKS.block().get(), SWWoodTypes.STONE);

    //Resin Blocks

    public static final BlockWithItemRegistryHandle<SWStairBlock> RESIN_STAIRS =
            stairs("resin_stairs", () -> Blocks.RESIN_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> RESIN_SLAB =
            slab("resin_slab", () -> Blocks.RESIN_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> RESIN_WALL =
            wall("resin_wall", () -> Blocks.RESIN_BLOCK);

    public static final BlockWithItemRegistryHandle<SWBlock> HARDENED_RESIN_BLOCK =
            block("hardened_resin_block", () -> Blocks.RESIN_BRICKS);
    public static final BlockWithItemRegistryHandle<SWStairBlock> HARDENED_RESIN_STAIRS =
            stairs("hardened_resin_stairs", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> HARDENED_RESIN_SLAB =
            slab("hardened_resin_slab", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> HARDENED_RESIN_WALL =
            wall("hardened_resin_wall", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> HARDENED_RESIN_FENCE =
            fence("hardened_resin_fence", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> HARDENED_RESIN_FENCE_GATE =
            fenceGate("hardened_resin_fence_gate", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get(), SWWoodTypes.RESIN);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> HARDENED_RESIN_BUTTON =
            button("hardened_resin_button", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get(), SWBlockSetTypes.RESIN);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> HARDENED_RESIN_PRESSURE_PLATE =
            pressurePlate("hardened_resin_pressure_plate", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get(), SWBlockSetTypes.RESIN);

    public static final BlockWithItemRegistryHandle<SWBlock> HARDENED_RESIN_BRICKS =
            block("hardened_resin_bricks", () -> SWBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> HARDENED_RESIN_BRICK_STAIRS =
            stairs("hardened_resin_brick_stairs", () -> SWBlocks.HARDENED_RESIN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> HARDENED_RESIN_BRICK_SLAB =
            slab("hardened_resin_brick_slab", () -> SWBlocks.HARDENED_RESIN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> HARDENED_RESIN_BRICK_WALL =
            wall("hardened_resin_brick_wall", () -> SWBlocks.HARDENED_RESIN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWFenceBlock> RESIN_BRICK_FENCE =
            fence("resin_brick_fence", () -> Blocks.RESIN_BRICKS);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> RESIN_BRICK_FENCE_GATE =
            fenceGate("resin_brick_fence_gate", () -> Blocks.RESIN_BRICKS, SWWoodTypes.RESIN);


    //Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> NETHER_BRICK_FENCE_GATE =
            fenceGate("nether_brick_fence_gate", () -> Blocks.NETHER_BRICKS, SWWoodTypes.NETHER_BRICKS);

    //Red Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<SWFenceBlock> RED_NETHER_BRICK_FENCE =
            fence("red_nether_brick_fence", () -> Blocks.RED_NETHER_BRICKS);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> RED_NETHER_BRICK_FENCE_GATE =
            fenceGate("red_nether_brick_fence_gate", () -> Blocks.RED_NETHER_BRICKS, SWWoodTypes.NETHER_BRICKS);

    //Purpur Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> PURPUR_WALL =
            wall("purpur_wall", () -> Blocks.PURPUR_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceBlock> PURPUR_FENCE =
            fence("purpur_fence", () -> Blocks.PURPUR_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> PURPUR_FENCE_GATE =
            fenceGate("purpur_gence_gate", () -> Blocks.PURPUR_BLOCK, SWWoodTypes.STONE);

    //Quartz Blocks

    public static final BlockWithItemRegistryHandle<SWWallBlock> SMOOTH_QUARTZ_WALL =
            wall("smooth_quartz_wall", () -> Blocks.SMOOTH_QUARTZ);

    public static final BlockWithItemRegistryHandle<SWWallBlock> QUARTZ_WALL =
            wall("quartz_wall", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceBlock> QUARTZ_FENCE =
            fence("quartz_fence", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> QUARTZ_FENCE_GATE =
            fenceGate("quartz_fence_gate", () -> Blocks.QUARTZ_BLOCK, SWWoodTypes.STONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> QUARTZ_BUTTON =
            button("quartz_button", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> QUARTZ_PRESSURE_PLATE =
            pressurePlate("quartz_pressure_plate", () -> Blocks.QUARTZ_BLOCK);

    public static final BlockWithItemRegistryHandle<SWStairBlock> QUARTZ_BRICK_STAIRS =
            stairs("quartz_brick_stairs", () -> Blocks.QUARTZ_BRICKS);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> QUARTZ_BRICK_SLAB =
            slab("quartz_brick_slab", () -> Blocks.QUARTZ_BRICKS);
    public static final BlockWithItemRegistryHandle<SWWallBlock> QUARTZ_BRICK_WALL =
            wall("quartz_brick_wall", () -> Blocks.QUARTZ_BRICKS);

    public static final BlockWithItemRegistryHandle<SWBlock> QUARTZ_ADORNED_BRICKS =
            block("quartz_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.QUARTZ)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> QUARTZ_ADORNED_BRICK_STAIRS =
            stairs("quartz_adorned_brick_stairs", () -> SWBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> QUARTZ_ADORNED_BRICK_SLAB =
            slab("quartz_adorned_brick_slab", () -> SWBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> QUARTZ_ADORNED_BRICK_WALL =
            wall("quartz_adorned_brick_wall", () -> SWBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> QUARTZ_ADORNED_BRICK_FENCE =
            fence("quartz_adorned_brick_fence", () -> SWBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> QUARTZ_ADORNED_BRICK_FENCE_GATE =
            fenceGate("quartz_adorned_brick_fence_gate", () -> SWBlocks.QUARTZ_ADORNED_BRICKS.block().get(), SWWoodTypes.NETHER_BRICKS);

    //Lapis Lazuli

    public static final BlockWithItemRegistryHandle<SWBlock> CHISELED_LAPIS_BLOCK =
            block("chiseled_lapis_block", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> LAPIS_STAIRS =
            stairs("lapis_stairs", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> LAPIS_SLAB =
            slab("lapis_slab", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> LAPIS_WALL =
            wall("lapis_wall", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceBlock> LAPIS_FENCE =
            fence("lapis_fence", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> LAPIS_FENCE_GATE =
            fenceGate("lapis_fence_gate", () -> Blocks.LAPIS_BLOCK, SWWoodTypes.STONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> LAPIS_BUTTON =
            button("lapis_button", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> LAPIS_PRESSURE_PLATE =
            pressurePlate("lapis_pressure_plate", () -> Blocks.LAPIS_BLOCK);

    public static final BlockWithItemRegistryHandle<SWBlock> LAPIS_BRICKS =
            block("lapis_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.LAPIS)
                                    .requiresCorrectToolForDrops()
                                    .strength(3.0F, 3.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> LAPIS_BRICK_STAIRS =
            stairs("lapis_brick_stairs", () -> SWBlocks.LAPIS_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> LAPIS_BRICK_SLAB =
            slab("lapis_brick_slab", () -> SWBlocks.LAPIS_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> LAPIS_BRICK_WALL =
            wall("lapis_brick_wall", () -> SWBlocks.LAPIS_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> LAPIS_ADORNED_BRICKS =
            block("lapis_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.LAPIS)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> LAPIS_ADORNED_BRICK_STAIRS =
            stairs("lapis_adorned_brick_stairs", () -> SWBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> LAPIS_ADORNED_BRICK_SLAB =
            slab("lapis_adorned_brick_slab", () -> SWBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> LAPIS_ADORNED_BRICK_WALL =
            wall("lapis_adorned_brick_wall", () -> SWBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> LAPIS_ADORNED_BRICK_FENCE =
            fence("lapis_adorned_brick_fence", () -> SWBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> LAPIS_ADORNED_BRICK_FENCE_GATE =
            fenceGate("lapis_adorned_brick_fence_gate", () -> SWBlocks.LAPIS_ADORNED_BRICKS.block().get(), SWWoodTypes.NETHER_BRICKS);

    //Redstone

    public static final BlockWithItemRegistryHandle<SWRedstoneStairBlock> REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_stairs", SWRedstoneStairBlock::new);
    public static final BlockWithItemRegistryHandle<SWRedstoneSlabBlock> REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("redstone_slab", SWRedstoneSlabBlock::new);
    public static final BlockWithItemRegistryHandle<SWRedstoneWallBlock> REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("redstone_wall", SWRedstoneWallBlock::new);
    public static final BlockWithItemRegistryHandle<SWRedstoneButtonBlock> REDSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("redstone_button", SWRedstoneButtonBlock::new);
    public static final BlockWithItemRegistryHandle<SWRedstonePressurePlateBlock> REDSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("redstone_pressure_plate", SWRedstonePressurePlateBlock::new);

    public static final BlockWithItemRegistryHandle<SWRedstoneBlock> POLISHED_REDSTONE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_block",
                    properties -> new SWRedstoneBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<SWRedstoneBlock> CHISELED_REDSTONE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("chiseled_redstone_block",
                    properties -> new SWRedstoneBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<SWRedstoneStairBlock> POLISHED_REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_stairs",
                    properties -> new SWRedstoneStairBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<SWRedstoneSlabBlock> POLISHED_REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_slab",
                    properties -> new SWRedstoneSlabBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<SWRedstoneWallBlock> POLISHED_REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_wall",
                    properties -> new SWRedstoneWallBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<SWFenceBlock> POLISHED_REDSTONE_FENCE =
            fence("polished_redstone_fence", () -> Blocks.REDSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> POLISHED_REDSTONE_FENCE_GATE =
            fenceGate("polished_redstone_fence_gate", () -> Blocks.REDSTONE_BLOCK, SWWoodTypes.REDSTONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_REDSTONE_BUTTON =
            button("polished_redstone_button", () -> Blocks.REDSTONE_BLOCK, SWBlockSetTypes.REDSTONE, 40);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_REDSTONE_PRESSURE_PLATE =
            pressurePlate("polished_redstone_pressure_plate", () -> Blocks.REDSTONE_BLOCK, SWBlockSetTypes.REDSTONE, 40);

    public static final BlockWithItemRegistryHandle<SWRedstoneBlock> POLISHED_REDSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_bricks",
                    properties -> new SWRedstoneBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<SWRedstoneStairBlock> POLISHED_REDSTONE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_stairs",
                    properties -> new SWRedstoneStairBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<SWRedstoneSlabBlock> POLISHED_REDSTONE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_slab",
                    properties -> new SWRedstoneSlabBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<SWRedstoneWallBlock> POLISHED_REDSTONE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_wall",
                    properties -> new SWRedstoneWallBlock(properties, 3));

    public static final BlockWithItemRegistryHandle<SWBlock> REDSTONE_ADORNED_BRICKS =
            block("redstone_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.FIRE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> REDSTONE_ADORNED_BRICK_STAIRS =
            stairs("redstone_adorned_brick_stairs", () -> SWBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> REDSTONE_ADORNED_BRICK_SLAB =
            slab("redstone_adorned_brick_slab", () -> SWBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> REDSTONE_ADORNED_BRICK_WALL =
            wall("redstone_adorned_brick_wall", () -> SWBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> REDSTONE_ADORNED_BRICK_FENCE =
            fence("redstone_adorned_brick_fence", () -> SWBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> REDSTONE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("redstone_adorned_brick_fence_gate", () -> SWBlocks.REDSTONE_ADORNED_BRICKS.block().get(), SWWoodTypes.NETHER_BRICKS);

    //Coal

    public static final BlockWithItemRegistryHandle<SWStairBlock> COAL_STAIRS =
            stairs("coal_stairs", () -> Blocks.COAL_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COAL_SLAB =
            slab("coal_slab", () -> Blocks.COAL_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> COAL_WALL =
            wall("coal_wall", () -> Blocks.COAL_BLOCK);

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_COAL_BLOCK =
            block("polished_coal_block",
            properties -> new SWBlock(
                    properties
                            .mapColor(MapColor.COLOR_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(5.0F)));
    public static final BlockWithItemRegistryHandle<SWBlock> CHISELED_COAL_BLOCK =
            block("chiseled_coal_block", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_COAL_STAIRS =
            stairs("polished_coal_stairs", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_COAL_SLAB =
            slab("polished_coal_slab", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_COAL_WALL =
            wall("polished_coal_wall", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> POLISHED_COAL_FENCE =
            fence("polished_coal_fence", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> POLISHED_COAL_FENCE_GATE =
            fenceGate("polished_coal_fence_gate", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_COAL_BUTTON =
            button("polished_coal_button", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_COAL_PRESSURE_PLATE =
            pressurePlate("polished_coal_pressure_plate", () -> SWBlocks.POLISHED_COAL_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_COAL_BRICKS =
            block("polished_coal_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(5.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_COAL_BRICK_STAIRS =
            stairs("polished_coal_brick_stairs", () -> SWBlocks.POLISHED_COAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_COAL_BRICK_SLAB =
            slab("polished_coal_brick_slab", () -> SWBlocks.POLISHED_COAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_COAL_BRICK_WALL =
            wall("polished_coal_brick_wall", () -> SWBlocks.POLISHED_COAL_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> COAL_ADORNED_BRICKS =
            block("coal_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> COAL_ADORNED_BRICK_STAIRS =
            stairs("coal_adorned_brick_stairs", () -> SWBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COAL_ADORNED_BRICK_SLAB =
            slab("coal_adorned_brick_slab", () -> SWBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COAL_ADORNED_BRICK_WALL =
            wall("coal_adorned_brick_wall", () -> SWBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> COAL_ADORNED_BRICK_FENCE =
            fence("coal_adorned_brick_fence", () -> SWBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> COAL_ADORNED_BRICK_FENCE_GATE =
            fenceGate("coal_adorned_brick_fence_gate", () -> SWBlocks.COAL_ADORNED_BRICKS.block().get(), SWWoodTypes.NETHER_BRICKS);

    //Malachite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MALACHITE_BLOCK =
            block("malachite_block", properties -> new SWBlock(
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWBlock> CHISELED_MALACHITE_BLOCK =
            block("chiseled_malachite_block", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> MAlACHITE_STAIRS =
            stairs("malachite_stairs", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> MALACHITE_SLAB =
            slab("malachite_slab", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWWallBlock> MALACHITE_WALL =
            wall("malachite_wall", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWFenceBlock> MALACHITE_FENCE =
            fence("malachite_fence", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWFenceGateBlock> MALACHITE_FENCE_GATE =
            fenceGate("malachite_fence_gate", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWButtonBlock> MALACHITE_BUTTON =
            button("malachite_button", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWPressurePlateBlock> MALACHITE_PRESSURE_PLATE =
            pressurePlate("malachite_pressure_plate", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWDoorBlock> MALACHITE_DOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_door",
            properties -> new SWDoorBlock(
                    SWBlockSetTypes.STONES,
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static BlockWithItemRegistryHandle<SWTrapdoorBlock> MALACHITE_TRAPDOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_trapdoor",
            properties -> new SWTrapdoorBlock(
                    SWBlockSetTypes.STONES,
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));

    public static BlockWithItemRegistryHandle<SWBlock> MALACHITE_BRICKS =
            block("malachite_bricks", () -> SWBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> MALACHITE_BRICK_SLAB =
            slab("malachite_brick_slab", () -> SWBlocks.MALACHITE_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> MALACHITE_BRICK_STAIRS =
            stairs("malachite_brick_stairs", () -> SWBlocks.MALACHITE_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<SWWallBlock> MALACHITE_BRICK_WALL =
            wall("malachite_brick_wall", () -> SWBlocks.MALACHITE_BRICKS.block().get());

    public static BlockWithItemRegistryHandle<SWBlock> MALACHITE_ADORNED_BRICKS =
            block("malachite_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_GREEN)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static BlockWithItemRegistryHandle<SWSlabBlock> MALACHITE_ADORNED_BRICK_SLAB =
            slab("malachite_adorned_brick_slab", () -> SWBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> MALACHITE_ADORNED_BRICK_STAIRS =
            stairs("malachite_adorned_brick_stairs", () -> SWBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<SWWallBlock> MALACHITE_ADORNED_BRICK_WALL =
            wall("malachite_adorned_brick_wall", () -> SWBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<SWFenceBlock> MALACHITE_ADORNED_BRICK_FENCE =
            fence("malachite_adorned_brick_fence", () -> SWBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<SWFenceGateBlock> MALACHITE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("malachite_adorned_brick_fence_gate", () -> SWBlocks.MALACHITE_ADORNED_BRICKS.block().get());

    //Bone

    public static final BlockWithItemRegistryHandle<SWStairBlock> BONE_STAIRS =
            stairs("bone_stairs", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BONE_SLAB =
            slab("bone_slab", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> BONE_WALL =
            wall("bone_wall", () -> Blocks.BONE_BLOCK);

    public static final BlockWithItemRegistryHandle<SWBlock> BONE_BRICKS =
            block("bone_bricks", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<SWStairBlock> BONE_BRICK_STAIRS =
            stairs("bone_brick_stairs", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BONE_BRICK_SLAB =
            slab("bone_brick_slab", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BONE_BRICK_WALL =
            wall("bone_brick_wall", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> BONE_FENCE =
            fence("bone_fence", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> BONE_FENCE_GATE =
            fenceGate("bone_fence_gate", () -> SWBlocks.BONE_BRICKS.block().get(), SWWoodTypes.BONE);

    public static final BlockWithItemRegistryHandle<SWBlock> BONE_MOSAIC =
            block("bone_mosaic", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BONE_MOSAIC_STAIRS =
            stairs("bone_mosaic_stairs", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BONE_MOSAIC_SLAB =
            slab("bone_mosaic_slab", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BONE_MOSAIC_WALL =
            wall("bone_mosaic_wall", () -> SWBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> BONE_MOSAIC_PRESSURE_PLATE =
            pressurePlate("bone_mosaic_pressure_plate", () -> SWBlocks.BONE_BRICKS.block().get(), SWBlockSetTypes.BONE);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> BONE_MOSAIC_BUTTON =
            button("bone_mosaic_button", () -> SWBlocks.BONE_BRICKS.block().get(), SWBlockSetTypes.BONE);

    //Amethyst

    public static final BlockWithItemRegistryHandle<SWGemStairBlock> AMETHYST_STAIRS =
            gemStairs("amethyst_stairs", () -> Blocks.AMETHYST_BLOCK);
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> AMETHYST_SLAB =
            gemSlab("amethyst_slab", () -> Blocks.AMETHYST_BLOCK);
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> AMETHYST_WALL =
            gemWall("amethyst_wall", () -> Blocks.AMETHYST_BLOCK);

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_AMETHYST_BLOCK =
            gemBlock("polished_amethyst_block", () -> Blocks.AMETHYST_BLOCK);
    public static final BlockWithItemRegistryHandle<SWGemBlock> CHISELED_AMETHYST_BLOCK =
            gemBlock("chiseled_amethyst_block", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_AMETHYST_STAIRS =
            gemStairs("polished_amethyst_stairs", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_AMETHYST_SLAB =
            gemSlab("polished_amethyst_slab", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_AMETHYST_WALL =
            gemWall("polished_amethyst_wall", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceBlock> POLISHED_AMETHYST_FENCE =
            gemFence("polished_amethyst_fence", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceGateBlock> POLISHED_AMETHYST_FENCE_GATE =
            gemFenceGate("polished_amethyst_fence_gate", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_AMETHYST_BUTTON =
            button("polished_amethyst_button", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_AMETHYST_PRESSURE_PLATE =
            pressurePlate("polished_amethyst_pressure_plate", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_AMETHYST_BRICKS =
            gemBlock("polished_amethyst_bricks", () -> SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_AMETHYST_BRICK_STAIRS =
            gemStairs("polished_amethyst_brick_stairs", () -> SWBlocks.POLISHED_AMETHYST_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_AMETHYST_BRICK_SLAB =
            gemSlab("polished_amethyst_brick_slab", () -> SWBlocks.POLISHED_AMETHYST_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_AMETHYST_BRICK_WALL =
            gemWall("polished_amethyst_brick_wall", () -> SWBlocks.POLISHED_AMETHYST_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> AMETHYST_ADORNED_BRICKS =
            block("amethyst_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_PURPLE)
                                    .instrument(NoteBlockInstrument.HARP)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> AMETHYST_ADORNED_BRICK_STAIRS =
            stairs("amethyst_adorned_brick_stairs", () -> SWBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> AMETHYST_ADORNED_BRICK_SLAB =
            slab("amethyst_adorned_brick_slab", () -> SWBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> AMETHYST_ADORNED_BRICK_WALL =
            wall("amethyst_adorned_brick_wall", () -> SWBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> AMETHYST_ADORNED_BRICK_FENCE =
            fence("amethyst_adorned_brick_fence", () -> SWBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> AMETHYST_ADORNED_BRICK_FENCE_GATE =
            fenceGate("amethyst_adorned_brick_fence_gate", () -> SWBlocks.AMETHYST_ADORNED_BRICKS.block().get(), SWWoodTypes.AMETHYST);

    //Citrine Blocks

    public static final BlockWithItemRegistryHandle<SWGemBlock> CITRINE_BLOCK =
            gemBlock("citrine_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWBuddingGemBlock> BUDDING_CITRINE =
            Services.REGISTRY.registerBlockWithItem(
                    "budding_citrine",
                    properties -> new SWBuddingGemBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(3F)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops(),
                            () -> SWBlocks.SMALL_CITRINE_BUD.block().get(),
                            () -> SWBlocks.MEDIUM_CITRINE_BUD.block().get(),
                            () -> SWBlocks.LARGE_CITRINE_BUD.block().get(),
                            () -> SWBlocks.CITRINE_CLUSTER.block().get()

                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> SMALL_CITRINE_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "small_citrine_bud",
                    properties -> new SWGemClusterBlock(
                            3.0F,
                            8.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> 2)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> MEDIUM_CITRINE_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "medium_citrine_bud",
                    properties -> new SWGemClusterBlock(
                            4.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> 4)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> LARGE_CITRINE_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "large_citrine_bud",
                    properties -> new SWGemClusterBlock(
                            5.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> 6)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> CITRINE_CLUSTER =
            Services.REGISTRY.registerBlockWithItem(
                    "citrine_cluster",
                    properties -> new SWGemClusterBlock(
                            7.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> 8)
                    )
            );

    public static final BlockWithItemRegistryHandle<SWGemStairBlock> CITRINE_STAIRS =
            gemStairs("citrine_stairs", () -> SWBlocks.CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> CITRINE_SLAB =
            gemSlab("citrine_slab", () -> SWBlocks.CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> CITRINE_WALL =
            gemWall("citrine_wall", () -> SWBlocks.CITRINE_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_CITRINE_BLOCK =
            gemBlock("polished_citrine_block", () -> SWBlocks.CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemBlock> CHISELED_CITRINE_BLOCK =
            gemBlock("chiseled_citrine_block", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_CITRINE_STAIRS =
            gemStairs("polished_citrine_stairs", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_CITRINE_SLAB =
            gemSlab("polished_citrine_slab", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_CITRINE_WALL =
            gemWall("polished_citrine_wall", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceBlock> POLISHED_CITRINE_FENCE =
            gemFence("polished_citrine_fence", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceGateBlock> POLISHED_CITRINE_FENCE_GATE =
            gemFenceGate("polished_citrine_fence_gate", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_CITRINE_BUTTON =
            button("polished_citrine_button", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_CITRINE_PRESSURE_PLATE =
            pressurePlate("polished_citrine_pressure_plate", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_CITRINE_BRICKS =
            gemBlock("polished_citrine_bricks", () -> SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_CITRINE_BRICK_STAIRS =
            gemStairs("polished_citrine_brick_stairs", () -> SWBlocks.POLISHED_CITRINE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_CITRINE_BRICK_SLAB =
            gemSlab("polished_citrine_brick_slab", () -> SWBlocks.POLISHED_CITRINE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_CITRINE_BRICK_WALL =
            gemWall("polished_citrine_brick_wall", () -> SWBlocks.POLISHED_CITRINE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> CITRINE_ADORNED_BRICKS =
            block("citrine_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> CITRINE_ADORNED_BRICK_STAIRS =
            stairs("citrine_adorned_brick_stairs", () -> SWBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CITRINE_ADORNED_BRICK_SLAB =
            slab("citrine_adorned_brick_slab", () -> SWBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CITRINE_ADORNED_BRICK_WALL =
            wall("citrine_adorned_brick_wall", () -> SWBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> CITRINE_ADORNED_BRICK_FENCE =
            fence("citrine_adorned_brick_fence", () -> SWBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> CITRINE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("citrine_adorned_brick_fence_gate", () -> SWBlocks.CITRINE_ADORNED_BRICKS.block().get(), SWWoodTypes.AMETHYST);

    //Emerald Blocks

    public static final BlockWithItemRegistryHandle<SWGemBlock> RAW_EMERALD =
            gemBlock("raw_emerald", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.EMERALD)
                    .instrument(NoteBlockInstrument.BIT)
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWBuddingGemBlock> BUDDING_EMERALD =
            Services.REGISTRY.registerBlockWithItem(
                    "budding_emerald",
                    properties -> new SWBuddingGemBlock(
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .instrument(NoteBlockInstrument.BIT)
                                    .strength(10.0F, 12.0F)
                                    .sound(SoundType.GLASS)
                                    .requiresCorrectToolForDrops(),
                            () -> SWBlocks.SMALL_EMERALD_BUD.block().get(),
                            () -> SWBlocks.MEDIUM_EMERALD_BUD.block().get(),
                            () -> SWBlocks.LARGE_EMERALD_BUD.block().get(),
                            () -> SWBlocks.EMERALD_CLUSTER.block().get()

                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> SMALL_EMERALD_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "small_emerald_bud",
                    properties -> new SWGemClusterBlock(
                            3.0F,
                            8.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((statex) -> 2)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> MEDIUM_EMERALD_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "medium_emerald_bud",
                    properties -> new SWGemClusterBlock(
                            4.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((statex) -> 4)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> LARGE_EMERALD_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "large_emerald_bud",
                    properties -> new SWGemClusterBlock(
                            5.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((statex) -> 6)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> EMERALD_CLUSTER =
            Services.REGISTRY.registerBlockWithItem(
                    "emerald_cluster",
                    properties -> new SWGemClusterBlock(
                            7.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((statex) -> 8)
                    )
            );

    public static final BlockWithItemRegistryHandle<SWGemStairBlock> RAW_EMERALD_STAIRS =
            gemStairs("raw_emerald_stairs", () -> SWBlocks.RAW_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> RAW_EMERALD_SLAB =
            gemSlab("raw_emerald_slab", () -> SWBlocks.RAW_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> RAW_EMERALD_WALL =
            gemWall("raw_emerald_wall", () -> SWBlocks.RAW_EMERALD.block().get());

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_EMERALD =
            gemBlock("polished_emerald", () -> SWBlocks.RAW_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemBlock> CHISELED_EMERALD =
            gemBlock("chiseled_emerald", () -> SWBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_EMERALD_STAIRS =
            gemStairs("polished_emerald_stairs", () -> SWBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_EMERALD_SLAB =
            gemSlab("polished_emerald_slab", () -> SWBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_EMERALD_WALL =
            gemWall("polished_emerald_wall", () -> SWBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceBlock> POLISHED_EMERALD_FENCE =
            gemFence("polished_emerald_fence", () -> SWBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceGateBlock> POLISHED_EMERALD_FENCE_GATE =
            gemFenceGate("polished_emerald_fence_gate", () -> SWBlocks.POLISHED_EMERALD.block().get(), SWWoodTypes.GLASS);
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_EMERALD_BUTTON =
            button("polished_emerald_button", () -> SWBlocks.POLISHED_EMERALD.block().get(), SWBlockSetTypes.GLASS);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_EMERALD_PRESSURE_PLATE =
            pressurePlate("polished_emerald_pressure_plate", () -> SWBlocks.POLISHED_EMERALD.block().get(), SWBlockSetTypes.GLASS);

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_EMERALD_BRICKS =
            gemBlock("polished_emerald_bricks", () -> SWBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_EMERALD_BRICK_STAIRS =
            gemStairs("polished_emerald_brick_stairs", () -> SWBlocks.POLISHED_EMERALD_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_EMERALD_BRICK_SLAB =
            gemSlab("polished_emerald_brick_slab", () -> SWBlocks.POLISHED_EMERALD_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_EMERALD_BRICK_WALL =
            gemWall("polished_emerald_brick_wall", () -> SWBlocks.POLISHED_EMERALD_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> EMERALD_ADORNED_BRICKS =
            block("emerald_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .instrument(NoteBlockInstrument.BIT)
                                    .sound(SoundType.GLASS)
                                    .requiresCorrectToolForDrops()
                                    .strength(3.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> EMERALD_ADORNED_BRICK_STAIRS =
            stairs("emerald_adorned_brick_stairs", () -> SWBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> EMERALD_ADORNED_BRICK_SLAB =
            slab("emerald_adorned_brick_slab", () -> SWBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> EMERALD_ADORNED_BRICK_WALL =
            wall("emerald_adorned_brick_wall", () -> SWBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> EMERALD_ADORNED_BRICK_FENCE =
            fence("emerald_adorned_brick_fence", () -> SWBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> EMERALD_ADORNED_BRICK_FENCE_GATE =
            fenceGate("emerald_adorned_brick_fence_gate", () -> SWBlocks.EMERALD_ADORNED_BRICKS.block().get(), SWWoodTypes.GLASS);



    //Prismarine Crystal Blocks

    public static final BlockWithItemRegistryHandle<SWGemBlock> PRISMARINE_CRYSTAL_BLOCK =
            gemBlock("prismarine_crystal_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((statex) -> 6)
            );
    public static final BlockWithItemRegistryHandle<SWBuddingGemBlock> BUDDING_PRISMARINE_CRYSTAL =
            Services.REGISTRY.registerBlockWithItem(
                    "budding_prismarine_crystal",
                    properties -> new SWBuddingGemBlock(
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(3F)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .lightLevel((statex) -> 6),
                            () -> SWBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.block().get(),
                            () -> SWBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.block().get(),
                            () -> SWBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.block().get(),
                            () -> SWBlocks.PRISMARINE_CRYSTAL_CLUSTER.block().get()

                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> SMALL_PRISMARINE_CRYSTAL_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "small_prismarine_crystal_bud",
                    properties -> new SWGemClusterBlock(
                            3.0F,
                            8.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(SWGemClusterBlock.WATERLOGGED) ? 3 : 2)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> MEDIUM_PRISMARINE_CRYSTAL_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "medium_prismarine_crystal_bud",
                    properties -> new SWGemClusterBlock(
                            4.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(SWGemClusterBlock.WATERLOGGED) ? 6 : 4)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> LARGE_PRISMARINE_CRYSTAL_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "large_prismarine_crystal_bud",
                    properties -> new SWGemClusterBlock(
                            5.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(SWGemClusterBlock.WATERLOGGED) ? 9 : 6)
                    )
            );
    public static final BlockWithItemRegistryHandle<SWGemClusterBlock> PRISMARINE_CRYSTAL_CLUSTER =
            Services.REGISTRY.registerBlockWithItem(
                    "prismarine_crystal_cluster",
                    properties -> new SWGemClusterBlock(
                            7.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(SWGemClusterBlock.WATERLOGGED) ? 12 : 8)
                    )
            );



    public static final BlockWithItemRegistryHandle<SWGemStairBlock> PRISMARINE_CRYSTAL_STAIRS =
            gemStairs("prismarine_crystal_stairs", () -> SWBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> PRISMARINE_CRYSTAL_SLAB =
            gemSlab("prismarine_crystal_slab", () -> SWBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> PRISMARINE_CRYSTAL_WALL =
            gemWall("prismarine_crystal_wall", () -> SWBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_PRISMARINE_CRYSTAL_BLOCK =
            gemBlock("polished_prismarine_crystal_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((statex) -> 9)
            );
    public static final BlockWithItemRegistryHandle<SWGemBlock> CHISELED_PRISMARINE_CRYSTAL_BLOCK =
            gemBlock("chiseled_prismarine_crystal_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((statex) -> 12)
            );
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_PRISMARINE_CRYSTAL_STAIRS =
            gemStairs("polished_prismarine_crystal_stairs", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_PRISMARINE_CRYSTAL_SLAB =
            gemSlab("polished_prismarine_crystal_slab", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_PRISMARINE_CRYSTAL_WALL =
            gemWall("polished_prismarine_crystal_wall", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceBlock> POLISHED_PRISMARINE_CRYSTAL_FENCE =
            gemFence("polished_prismarine_crystal_fence", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWGemFenceGateBlock> POLISHED_PRISMARINE_CRYSTAL_FENCE_GATE =
            gemFenceGate("polished_prismarine_crystal_fence_gate", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_PRISMARINE_CRYSTAL_BUTTON =
            button("polished_prismarine_crystal_button", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_PRISMARINE_CRYSTAL_PRESSURE_PLATE =
            pressurePlate("polished_prismarine_crystal_pressure_plate", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get(), SWBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<SWGemBlock> POLISHED_PRISMARINE_CRYSTAL_BRICKS =
            gemBlock("polished_prismarine_crystal_bricks", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((statex) -> 3)
            );
    public static final BlockWithItemRegistryHandle<SWGemStairBlock> POLISHED_PRISMARINE_CRYSTAL_BRICK_STAIRS =
            gemStairs("polished_prismarine_crystal_brick_stairs", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemSlabBlock> POLISHED_PRISMARINE_CRYSTAL_BRICK_SLAB =
            gemSlab("polished_prismarine_crystal_brick_slab", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWGemWallBlock> POLISHED_PRISMARINE_CRYSTAL_BRICK_WALL =
            gemWall("polished_prismarine_crystal_brick_wall", () -> SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> PRISMARINE_ADORNED_BRICKS =
            block("prismarine_adorned_bricks",
                    properties -> new SWBlock(
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                                    .lightLevel((statex) -> 2)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> PRISMARINE_ADORNED_BRICK_STAIRS =
            stairs("prismarine_adorned_brick_stairs", () -> SWBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PRISMARINE_ADORNED_BRICK_SLAB =
            slab("prismarine_adorned_brick_slab", () -> SWBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PRISMARINE_ADORNED_BRICK_WALL =
            wall("prismarine_adorned_brick_wall", () -> SWBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> PRISMARINE_ADORNED_BRICK_FENCE =
            fence("prismarine_adorned_brick_fence", () -> SWBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> PRISMARINE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("prismarine_adorned_brick_fence_gate", () -> SWBlocks.PRISMARINE_ADORNED_BRICKS.block().get(), SWWoodTypes.AMETHYST);

    //Raw Iron

    public static final BlockWithItemRegistryHandle<SWStairBlock> RAW_IRON_STAIRS =
            stairs("raw_iron_stairs", () -> Blocks.RAW_IRON_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> RAW_IRON_SLAB =
            slab("raw_iron_slab", () -> Blocks.RAW_IRON_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> RAW_IRON_WALL =
            wall("raw_iron_wall", () -> Blocks.RAW_IRON_BLOCK);

    //Raw Copper

    public static final BlockWithItemRegistryHandle<SWStairBlock> RAW_COPPER_STAIRS =
            stairs("raw_copper_stairs", () -> Blocks.RAW_COPPER_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> RAW_COPPER_SLAB =
            slab("raw_copper_slab", () -> Blocks.RAW_COPPER_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> RAW_COPPER_WALL =
            wall("raw_copper_wall", () -> Blocks.RAW_COPPER_BLOCK);

    //Raw Gold

    public static final BlockWithItemRegistryHandle<SWStairBlock> RAW_GOLD_STAIRS =
            stairs("raw_gold_stairs", () -> Blocks.RAW_GOLD_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> RAW_GOLD_SLAB =
            slab("raw_gold_slab", () -> Blocks.RAW_GOLD_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> RAW_GOLD_WALL =
            wall("raw_gold_wall", () -> Blocks.RAW_GOLD_BLOCK);

    //Packed Ice

    public static final BlockWithItemRegistryHandle<SWStairBlock> PACKED_ICE_STAIRS =
            stairs("packed_ice_stairs", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PACKED_ICE_SLAB =
            slab("packed_ice_slab", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> PACKED_ICE_WALL =
            wall("packed_ice_wall", () -> Blocks.PACKED_ICE);

    public static final BlockWithItemRegistryHandle<SWBlock> CUT_PACKED_ICE =
            block("cut_packed_ice", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_PACKED_ICE_STAIRS =
            stairs("cut_packed_ice_stairs", () -> SWBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CUT_PACKED_ICE_SLAB =
            slab("cut_packed_ice_slab", () -> SWBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_PACKED_ICE_WALL =
            wall("cut_packed_ice_wall", () -> SWBlocks.CUT_PACKED_ICE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> PACKED_ICE_BRICKS =
            block("packed_ice_bricks", () -> SWBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> PACKED_ICE_BRICK_STAIRS =
            stairs("packed_ice_brick_stairs", () -> SWBlocks.PACKED_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PACKED_ICE_BRICK_SLAB =
            slab("packed_ice_brick_slab", () -> SWBlocks.PACKED_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PACKED_ICE_BRICK_WALL =
            wall("packed_ice_brick_wall", () -> SWBlocks.PACKED_ICE_BRICKS.block().get());

    //Blue Ice

    public static final BlockWithItemRegistryHandle<SWStairBlock> BLUE_ICE_STAIRS =
            stairs("blue_ice_stairs", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BLUE_ICE_SLAB =
            slab("blue_ice_slab", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<SWWallBlock> BLUE_ICE_WALL =
            wall("blue_ice_wall", () -> Blocks.BLUE_ICE);

    public static final BlockWithItemRegistryHandle<SWBlock> CUT_BLUE_ICE =
            block("cut_blue_ice", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_BLUE_ICE_STAIRS =
            stairs("cut_blue_ice_stairs", () -> SWBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CUT_BLUE_ICE_SLAB =
            slab("cut_blue_ice_slab", () -> SWBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_BLUE_ICE_WALL =
            wall("cut_blue_ice_wall", () -> SWBlocks.CUT_BLUE_ICE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> BLUE_ICE_BRICKS =
            block("blue_ice_bricks", () -> SWBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> BLUE_ICE_BRICK_STAIRS =
            stairs("blue_ice_brick_stairs", () -> SWBlocks.BLUE_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> BLUE_ICE_BRICK_SLAB =
            slab("blue_ice_brick_slab", () -> SWBlocks.BLUE_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> BLUE_ICE_BRICK_WALL =
            wall("blue_ice_brick_wall", () -> SWBlocks.BLUE_ICE_BRICKS.block().get());

    //Snow

    public static final BlockWithItemRegistryHandle<SWStairBlock> SNOW_STAIRS =
            stairs("snow_stairs", () -> Blocks.SNOW_BLOCK);
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SNOW_SLAB =
            slab("snow_slab", () -> Blocks.SNOW_BLOCK);
    public static final BlockWithItemRegistryHandle<SWWallBlock> SNOW_WALL =
            wall("snow_wall", () -> Blocks.SNOW_BLOCK);

    public static final BlockWithItemRegistryHandle<SWBlock> PACKED_SNOW =
            block("packed_snow", properties -> new SWBlock(
                    properties
                            .mapColor(MapColor.SNOW)
                            .requiresCorrectToolForDrops()
                            .strength(0.8F)
                            .sound(SoundType.SNOW)));
    public static final BlockWithItemRegistryHandle<SWStairBlock> PACKED_SNOW_STAIRS =
            stairs("packed_snow_stairs", () -> SWBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PACKED_SNOW_SLAB =
            slab("packed_snow_slab", () -> SWBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PACKED_SNOW_WALL =
            wall("packed_snow_wall", () -> SWBlocks.PACKED_SNOW.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> CUT_PACKED_SNOW =
            block("cut_packed_snow", () -> SWBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> CUT_PACKED_SNOW_STAIRS =
            stairs("cut_packed_snow_stairs", () -> SWBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CUT_PACKED_SNOW_SLAB =
            slab("cut_packed_snow_slab", () -> SWBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CUT_PACKED_SNOW_WALL =
            wall("cut_packed_snow_wall", () -> SWBlocks.CUT_PACKED_SNOW.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> PACKED_SNOW_BRICKS =
            block("packed_snow_bricks", () -> SWBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> PACKED_SNOW_BRICK_STAIRS =
            stairs("packed_snow_brick_stairs", () -> SWBlocks.PACKED_SNOW_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> PACKED_SNOW_BRICK_SLAB =
            slab("packed_snow_brick_slab", () -> SWBlocks.PACKED_SNOW_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> PACKED_SNOW_BRICK_WALL =
            wall("packed_snow_brick_wall", () -> SWBlocks.PACKED_SNOW_BRICKS.block().get());

    //Ore Variants:
        //Coal:

    public static IntProvider coalProvider = UniformInt.of(0, 2);
    public static float coalStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_COAL_ORE =
            ores("tuff_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_COAL_ORE =
            ores("granite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_COAL_ORE =
            ores("diorite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_COAL_ORE =
            ores("andesite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_COAL_ORE =
            ores("dripstone_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_COAL_ORE =
            ores("calcite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_COAL_ORE =
            ores("basalt_coal_ore", coalProvider, coalStrength);

    //Iron:

    public static IntProvider ironProvider = ConstantInt.of(0);
    public static float ironStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_IRON_ORE =
            ores("tuff_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_IRON_ORE =
            ores("granite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_IRON_ORE =
            ores("diorite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_IRON_ORE =
            ores("andesite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_IRON_ORE =
            ores("dripstone_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_IRON_ORE =
            ores("calcite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_IRON_ORE =
            ores("basalt_iron_ore", ironProvider, ironStrength);

    //Copper:

    public static IntProvider copperProvider = ConstantInt.of(0);
    public static float copperStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_COPPER_ORE =
            ores("tuff_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_COPPER_ORE =
            ores("granite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_COPPER_ORE =
            ores("diorite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_COPPER_ORE =
            ores("andesite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_COPPER_ORE =
            ores("dripstone_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_COPPER_ORE =
            ores("calcite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_COPPER_ORE =
            ores("basalt_copper_ore", copperProvider, copperStrength);

    //Gold:

    public static IntProvider goldProvider = ConstantInt.of(0);
    public static float goldStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_GOLD_ORE =
            ores("tuff_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_GOLD_ORE =
            ores("granite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_GOLD_ORE =
            ores("diorite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_GOLD_ORE =
            ores("andesite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_GOLD_ORE =
            ores("dripstone_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_GOLD_ORE =
            ores("calcite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_GOLD_ORE =
            ores("basalt_gold_ore", goldProvider, goldStrength);

    //Redstone:

    public static IntProvider redstoneProvider = UniformInt.of(1, 5);
    public static float redstoneStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> TUFF_REDSTONE_ORE =
            redstoneOres("tuff_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> GRANITE_REDSTONE_ORE =
            redstoneOres("granite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> DIORITE_REDSTONE_ORE =
            redstoneOres("diorite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> ANDESITE_REDSTONE_ORE =
            redstoneOres("andesite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> DRIPSTONE_REDSTONE_ORE =
            redstoneOres("dripstone_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> CALCITE_REDSTONE_ORE =
            redstoneOres("calcite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> BASALT_REDSTONE_ORE =
            redstoneOres("basalt_redstone_ore", redstoneProvider, redstoneStrength);

    //Emerald:

    public static IntProvider emeraldProvider = UniformInt.of(3, 7);
    public static float emeraldStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_EMERALD_ORE =
            ores("tuff_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_EMERALD_ORE =
            ores("granite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_EMERALD_ORE =
            ores("diorite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_EMERALD_ORE =
            ores("andesite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_EMERALD_ORE =
            ores("dripstone_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_EMERALD_ORE =
            ores("calcite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_EMERALD_ORE =
            ores("basalt_emerald_ore", emeraldProvider, emeraldStrength);

    //Lapis:

    public static IntProvider lapisProvider = UniformInt.of(2, 5);
    public static float lapisStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_LAPIS_ORE =
            ores("tuff_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_LAPIS_ORE =
            ores("granite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_LAPIS_ORE =
            ores("diorite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_LAPIS_ORE =
            ores("andesite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_LAPIS_ORE =
            ores("dripstone_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_LAPIS_ORE =
            ores("calcite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_LAPIS_ORE =
            ores("basalt_lapis_ore", lapisProvider, lapisStrength);

    //Diamond:

    public static IntProvider diamondProvider = UniformInt.of(3, 7);
    public static float diamondStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_DIAMOND_ORE =
            ores("tuff_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_DIAMOND_ORE =
            ores("granite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_DIAMOND_ORE =
            ores("diorite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_DIAMOND_ORE =
            ores("andesite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_DIAMOND_ORE =
            ores("dripstone_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_DIAMOND_ORE =
            ores("calcite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_DIAMOND_ORE =
            ores("basalt_diamond_ore", diamondProvider, diamondStrength);

    //Malachite:

    public static IntProvider malachiteProvider = UniformInt.of(0, 3);
    public static float malachiteStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> MALACHITE_ORE =
            ores("malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DEEPSLATE_MALACHITE_ORE =
            ores("deepslate_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> TUFF_MALACHITE_ORE =
            ores("tuff_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> GRANITE_MALACHITE_ORE =
            ores("granite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DIORITE_MALACHITE_ORE =
            ores("diorite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ANDESITE_MALACHITE_ORE =
            ores("andesite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> DRIPSTONE_MALACHITE_ORE =
            ores("dripstone_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CALCITE_MALACHITE_ORE =
            ores("calcite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> BASALT_MALACHITE_ORE =
            ores("basalt_malachite_ore", malachiteProvider, malachiteStrength);


    //Colored Blocks:
    //Wool:

    public static BlockWithItemRegistryHandle<SWStairBlock> WHITE_WOOL_STAIRS =
            stairs("white_wool_stairs", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_GRAY_WOOL_STAIRS =
            stairs("light_gray_wool_stairs", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> GRAY_WOOL_STAIRS =
            stairs("gray_wool_stairs", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLACK_WOOL_STAIRS =
            stairs("black_wool_stairs", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> BROWN_WOOL_STAIRS =
            stairs("brown_wool_stairs", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> RED_WOOL_STAIRS =
            stairs("red_wool_stairs", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> ORANGE_WOOL_STAIRS =
            stairs("orange_wool_stairs", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> YELLOW_WOOL_STAIRS =
            stairs("yellow_wool_stairs", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIME_WOOL_STAIRS =
            stairs("lime_wool_stairs", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> GREEN_WOOL_STAIRS =
            stairs("green_wool_stairs", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> CYAN_WOOL_STAIRS =
            stairs("cyan_wool_stairs", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_BLUE_WOOL_STAIRS =
            stairs("light_blue_wool_stairs", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLUE_WOOL_STAIRS =
            stairs("blue_wool_stairs", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> PURPLE_WOOL_STAIRS =
            stairs("purple_wool_stairs", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> MAGENTA_WOOL_STAIRS =
            stairs("magenta_wool_stairs", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> PINK_WOOL_STAIRS =
            stairs("pink_wool_stairs", () -> Blocks.PINK_WOOL);

    public static BlockWithItemRegistryHandle<SWSlabBlock> WHITE_WOOL_SLAB =
            slab("white_wool_slab", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_GRAY_WOOL_SLAB =
            slab("light_gray_wool_slab", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GRAY_WOOL_SLAB =
            slab("gray_wool_slab", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLACK_WOOL_SLAB =
            slab("black_wool_slab", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BROWN_WOOL_SLAB =
            slab("brown_wool_slab", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> RED_WOOL_SLAB =
            slab("red_wool_slab", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_WOOL_SLAB =
            slab("orange_wool_slab", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> YELLOW_WOOL_SLAB =
            slab("yellow_wool_slab", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIME_WOOL_SLAB =
            slab("lime_wool_slab", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GREEN_WOOL_SLAB =
            slab("green_wool_slab", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> CYAN_WOOL_SLAB =
            slab("cyan_wool_slab", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_BLUE_WOOL_SLAB =
            slab("light_blue_wool_slab", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLUE_WOOL_SLAB =
            slab("blue_wool_slab", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PURPLE_WOOL_SLAB =
            slab("purple_wool_slab", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> MAGENTA_WOOL_SLAB =
            slab("magenta_wool_slab", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PINK_WOOL_SLAB =
            slab("pink_wool_slab", () -> Blocks.PINK_WOOL);

    //Concrete:

    public static BlockWithItemRegistryHandle<SWStairBlock> WHITE_CONCRETE_STAIRS =
            stairs("white_concrete_stairs", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_GRAY_CONCRETE_STAIRS =
            stairs("light_gray_concrete_stairs", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> GRAY_CONCRETE_STAIRS =
            stairs("gray_concrete_stairs", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLACK_CONCRETE_STAIRS =
            stairs("black_concrete_stairs", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> BROWN_CONCRETE_STAIRS =
            stairs("brown_concrete_stairs", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> RED_CONCRETE_STAIRS =
            stairs("red_concrete_stairs", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> ORANGE_CONCRETE_STAIRS =
            stairs("orange_concrete_stairs", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> YELLOW_CONCRETE_STAIRS =
            stairs("yellow_concrete_stairs", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIME_CONCRETE_STAIRS =
            stairs("lime_concrete_stairs", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> GREEN_CONCRETE_STAIRS =
            stairs("green_concrete_stairs", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> CYAN_CONCRETE_STAIRS =
            stairs("cyan_concrete_stairs", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_BLUE_CONCRETE_STAIRS =
            stairs("light_blue_concrete_stairs", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLUE_CONCRETE_STAIRS =
            stairs("blue_concrete_stairs", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> PURPLE_CONCRETE_STAIRS =
            stairs("purple_concrete_stairs", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> MAGENTA_CONCRETE_STAIRS =
            stairs("magenta_concrete_stairs", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> PINK_CONCRETE_STAIRS =
            stairs("pink_concrete_stairs", () -> Blocks.PINK_CONCRETE);

    public static BlockWithItemRegistryHandle<SWSlabBlock> WHITE_CONCRETE_SLAB =
            slab("white_concrete_slab", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_GRAY_CONCRETE_SLAB =
            slab("light_gray_concrete_slab", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GRAY_CONCRETE_SLAB =
            slab("gray_concrete_slab", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLACK_CONCRETE_SLAB =
            slab("black_concrete_slab", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BROWN_CONCRETE_SLAB =
            slab("brown_concrete_slab", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> RED_CONCRETE_SLAB =
            slab("red_concrete_slab", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_CONCRETE_SLAB =
            slab("orange_concrete_slab", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> YELLOW_CONCRETE_SLAB =
            slab("yellow_concrete_slab", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIME_CONCRETE_SLAB =
            slab("lime_concrete_slab", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GREEN_CONCRETE_SLAB =
            slab("green_concrete_slab", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> CYAN_CONCRETE_SLAB =
            slab("cyan_concrete_slab", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_BLUE_CONCRETE_SLAB =
            slab("light_blue_concrete_slab", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLUE_CONCRETE_SLAB =
            slab("blue_concrete_slab", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PURPLE_CONCRETE_SLAB =
            slab("purple_concrete_slab", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> MAGENTA_CONCRETE_SLAB =
            slab("magenta_concrete_slab", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PINK_CONCRETE_SLAB =
            slab("pink_concrete_slab", () -> Blocks.PINK_CONCRETE);

    public static BlockWithItemRegistryHandle<SWWallBlock> WHITE_CONCRETE_WALL =
            wall("white_concrete_wall", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> LIGHT_GRAY_CONCRETE_WALL =
            wall("light_gray_concrete_wall", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> GRAY_CONCRETE_WALL =
            wall("gray_concrete_wall", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> BLACK_CONCRETE_WALL =
            wall("black_concrete_wall", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> BROWN_CONCRETE_WALL =
            wall("brown_concrete_wall", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> RED_CONCRETE_WALL =
            wall("red_concrete_wall", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> ORANGE_CONCRETE_WALL =
            wall("orange_concrete_wall", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> YELLOW_CONCRETE_WALL =
            wall("yellow_concrete_wall", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> LIME_CONCRETE_WALL =
            wall("lime_concrete_wall", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> GREEN_CONCRETE_WALL =
            wall("green_concrete_wall", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> CYAN_CONCRETE_WALL =
            wall("cyan_concrete_wall", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> LIGHT_BLUE_CONCRETE_WALL =
            wall("light_blue_concrete_wall", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> BLUE_CONCRETE_WALL =
            wall("blue_concrete_wall", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> PURPLE_CONCRETE_WALL =
            wall("purple_concrete_wall", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> MAGENTA_CONCRETE_WALL =
            wall("magenta_concrete_wall", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<SWWallBlock> PINK_CONCRETE_WALL =
            wall("pink_concrete_wall", () -> Blocks.PINK_CONCRETE);

    //Terracotta:

    public static BlockWithItemRegistryHandle<SWStairBlock> TERRACOTTA_STAIRS =
            stairs("terracotta_stairs", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> WHITE_TERRACOTTA_STAIRS =
            stairs("white_terracotta_stairs", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_GRAY_TERRACOTTA_STAIRS =
            stairs("light_gray_terracotta_stairs", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> GRAY_TERRACOTTA_STAIRS =
            stairs("gray_terracotta_stairs", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLACK_TERRACOTTA_STAIRS =
            stairs("black_terracotta_stairs", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> BROWN_TERRACOTTA_STAIRS =
            stairs("brown_terracotta_stairs", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> RED_TERRACOTTA_STAIRS =
            stairs("red_terracotta_stairs", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> ORANGE_TERRACOTTA_STAIRS =
            stairs("orange_terracotta_stairs", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> YELLOW_TERRACOTTA_STAIRS =
            stairs("yellow_terracotta_stairs", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIME_TERRACOTTA_STAIRS =
            stairs("lime_terracotta_stairs", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> GREEN_TERRACOTTA_STAIRS =
            stairs("green_terracotta_stairs", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> CYAN_TERRACOTTA_STAIRS =
            stairs("cyan_terracotta_stairs", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_BLUE_TERRACOTTA_STAIRS =
            stairs("light_blue_terracotta_stairs", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLUE_TERRACOTTA_STAIRS =
            stairs("blue_terracotta_stairs", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> PURPLE_TERRACOTTA_STAIRS =
            stairs("purple_terracotta_stairs", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> MAGENTA_TERRACOTTA_STAIRS =
            stairs("magenta_terracotta_stairs", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWStairBlock> PINK_TERRACOTTA_STAIRS =
            stairs("pink_terracotta_stairs", () -> Blocks.PINK_TERRACOTTA);

    public static BlockWithItemRegistryHandle<SWSlabBlock> TERRACOTTA_SLAB =
            slab("terracotta_slab", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> WHITE_TERRACOTTA_SLAB =
            slab("white_terracotta_slab", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_GRAY_TERRACOTTA_SLAB =
            slab("light_gray_terracotta_slab", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GRAY_TERRACOTTA_SLAB =
            slab("gray_terracotta_slab", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLACK_TERRACOTTA_SLAB =
            slab("black_terracotta_slab", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BROWN_TERRACOTTA_SLAB =
            slab("brown_terracotta_slab", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> RED_TERRACOTTA_SLAB =
            slab("red_terracotta_slab", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_TERRACOTTA_SLAB =
            slab("orange_terracotta_slab", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> YELLOW_TERRACOTTA_SLAB =
            slab("yellow_terracotta_slab", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIME_TERRACOTTA_SLAB =
            slab("lime_terracotta_slab", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GREEN_TERRACOTTA_SLAB =
            slab("green_terracotta_slab", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> CYAN_TERRACOTTA_SLAB =
            slab("cyan_terracotta_slab", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_BLUE_TERRACOTTA_SLAB =
            slab("light_blue_terracotta_slab", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLUE_TERRACOTTA_SLAB =
            slab("blue_terracotta_slab", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PURPLE_TERRACOTTA_SLAB =
            slab("purple_terracotta_slab", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> MAGENTA_TERRACOTTA_SLAB =
            slab("magenta_terracotta_slab", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PINK_TERRACOTTA_SLAB =
            slab("pink_terracotta_slab", () -> Blocks.PINK_TERRACOTTA);

    public static BlockWithItemRegistryHandle<SWWallBlock> TERRACOTTA_WALL =
            wall("terracotta_wall", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> WHITE_TERRACOTTA_WALL =
            wall("white_terracotta_wall", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> LIGHT_GRAY_TERRACOTTA_WALL =
            wall("light_gray_terracotta_wall", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> GRAY_TERRACOTTA_WALL =
            wall("gray_terracotta_wall", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> BLACK_TERRACOTTA_WALL =
            wall("black_terracotta_wall", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> BROWN_TERRACOTTA_WALL =
            wall("brown_terracotta_wall", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> RED_TERRACOTTA_WALL =
            wall("red_terracotta_wall", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> ORANGE_TERRACOTTA_WALL =
            wall("orange_terracotta_wall", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> YELLOW_TERRACOTTA_WALL =
            wall("yellow_terracotta_wall", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> LIME_TERRACOTTA_WALL =
            wall("lime_terracotta_wall", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> GREEN_TERRACOTTA_WALL =
            wall("green_terracotta_wall", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> CYAN_TERRACOTTA_WALL =
            wall("cyan_terracotta_wall", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> LIGHT_BLUE_TERRACOTTA_WALL =
            wall("light_blue_terracotta_wall", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> BLUE_TERRACOTTA_WALL =
            wall("blue_terracotta_wall", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> PURPLE_TERRACOTTA_WALL =
            wall("purple_terracotta_wall", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> MAGENTA_TERRACOTTA_WALL =
            wall("magenta_terracotta_wall", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<SWWallBlock> PINK_TERRACOTTA_WALL =
            wall("pink_terracotta_wall", () -> Blocks.PINK_TERRACOTTA);

    //Horizontal Panes:

    public static BlockWithItemRegistryHandle<SWHorizontalPaneBlock> HORIZONTAL_GLASS_PANE =
            horizontalPane("horizontal_glass_pane", () -> Blocks.GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> WHITE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("white_horizontal_glass_pane", () -> Blocks.WHITE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> LIGHT_GRAY_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("light_gray_horizontal_glass_pane", () -> Blocks.LIGHT_GRAY_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> GRAY_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("gray_horizontal_glass_pane", () -> Blocks.GRAY_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> BLACK_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("black_horizontal_glass_pane", () -> Blocks.BLACK_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> BROWN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("brown_horizontal_glass_pane", () -> Blocks.BROWN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> RED_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("red_horizontal_glass_pane", () -> Blocks.RED_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> ORANGE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("orange_horizontal_glass_pane", () -> Blocks.ORANGE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> YELLOW_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("yellow_horizontal_glass_pane", () -> Blocks.YELLOW_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> LIME_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("lime_horizontal_glass_pane", () -> Blocks.LIME_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> GREEN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("green_horizontal_glass_pane", () -> Blocks.GREEN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> CYAN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("cyan_horizontal_glass_pane", () -> Blocks.CYAN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> LIGHT_BLUE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("light_blue_horizontal_glass_pane", () -> Blocks.LIGHT_BLUE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> BLUE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("blue_horizontal_glass_pane", () -> Blocks.BLUE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> PURPLE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("purple_horizontal_glass_pane", () -> Blocks.PURPLE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> MAGENTA_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("magenta_horizontal_glass_pane", () -> Blocks.MAGENTA_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<SWStainedHorizontalPaneBlock> PINK_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("pink_horizontal_glass_pane", () -> Blocks.PINK_STAINED_GLASS);

    //Colored Lamps:

    public static BlockWithItemRegistryHandle<SWBlock> WHITE_LAMP =
            coloredLamp("white_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> LIGHT_GRAY_LAMP =
            coloredLamp("light_gray_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> GRAY_LAMP =
            coloredLamp("gray_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> BLACK_LAMP =
            coloredLamp("black_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> BROWN_LAMP =
            coloredLamp("brown_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> RED_LAMP =
            coloredLamp("red_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> ORANGE_LAMP =
            coloredLamp("orange_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> YELLOW_LAMP =
            coloredLamp("yellow_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> LIME_LAMP =
            coloredLamp("lime_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> GREEN_LAMP =
            coloredLamp("green_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> CYAN_LAMP =
            coloredLamp("cyan_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> LIGHT_BLUE_LAMP =
            coloredLamp("light_blue_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> BLUE_LAMP =
            coloredLamp("blue_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> PURPLE_LAMP =
            coloredLamp("purple_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> MAGENTA_LAMP =
            coloredLamp("magenta_lamp");
    public static BlockWithItemRegistryHandle<SWBlock> PINK_LAMP =
            coloredLamp("pink_lamp");

    public static BlockWithItemRegistryHandle<SWStairBlock> REDSTONE_LAMP_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_lamp_stairs",
                    properties -> new SWStairBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                                    .lightLevel((statex) -> 15)
                                    .strength(0.3F)
                                    .sound(SoundType.GLASS)));

    public static BlockWithItemRegistryHandle<SWStairBlock> WHITE_LAMP_STAIRS =
            stairs("white_lamp_stairs", () -> SWBlocks.WHITE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_GRAY_LAMP_STAIRS =
            stairs("light_gray_lamp_stairs", () -> SWBlocks.LIGHT_GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> GRAY_LAMP_STAIRS =
            stairs("gray_lamp_stairs", () -> SWBlocks.GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> BLACK_LAMP_STAIRS =
            stairs("black_lamp_stairs", () -> SWBlocks.BLACK_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> BROWN_LAMP_STAIRS =
            stairs("brown_lamp_stairs", () -> SWBlocks.BROWN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> RED_LAMP_STAIRS =
            stairs("red_lamp_stairs", () -> SWBlocks.RED_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> ORANGE_LAMP_STAIRS =
            stairs("orange_lamp_stairs", () -> SWBlocks.ORANGE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> YELLOW_LAMP_STAIRS =
            stairs("yellow_lamp_stairs", () -> SWBlocks.YELLOW_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> LIME_LAMP_STAIRS =
            stairs("lime_lamp_stairs", () -> SWBlocks.LIME_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> GREEN_LAMP_STAIRS =
            stairs("green_lamp_stairs", () -> SWBlocks.GREEN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> CYAN_LAMP_STAIRS =
            stairs("cyan_lamp_stairs", () -> SWBlocks.CYAN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_BLUE_LAMP_STAIRS =
            stairs("light_blue_lamp_stairs", () -> SWBlocks.LIGHT_BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> BLUE_LAMP_STAIRS =
            stairs("blue_lamp_stairs", () -> SWBlocks.BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> PURPLE_LAMP_STAIRS =
            stairs("purple_lamp_stairs", () -> SWBlocks.PURPLE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> MAGENTA_LAMP_STAIRS =
            stairs("magenta_lamp_stairs", () -> SWBlocks.MAGENTA_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWStairBlock> PINK_LAMP_STAIRS =
            stairs("pink_lamp_stairs", () -> SWBlocks.PINK_LAMP.block().get());

    public static BlockWithItemRegistryHandle<SWSlabBlock> REDSTONE_LAMP_SLAB =
            slab("redstone_lamp_slab", () -> SWBlocks.REDSTONE_LAMP_STAIRS.block().get());

    public static BlockWithItemRegistryHandle<SWSlabBlock> WHITE_LAMP_SLAB =
            slab("white_lamp_slab", () -> SWBlocks.WHITE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_GRAY_LAMP_SLAB =
            slab("light_gray_lamp_slab", () -> SWBlocks.LIGHT_GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> GRAY_LAMP_SLAB =
            slab("gray_lamp_slab", () -> SWBlocks.GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLACK_LAMP_SLAB =
            slab("black_lamp_slab", () -> SWBlocks.BLACK_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> BROWN_LAMP_SLAB =
            slab("brown_lamp_slab", () -> SWBlocks.BROWN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> RED_LAMP_SLAB =
            slab("red_lamp_slab", () -> SWBlocks.RED_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_LAMP_SLAB =
            slab("orange_lamp_slab", () -> SWBlocks.ORANGE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> YELLOW_LAMP_SLAB =
            slab("yellow_lamp_slab", () -> SWBlocks.YELLOW_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIME_LAMP_SLAB =
            slab("lime_lamp_slab", () -> SWBlocks.LIME_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> GREEN_LAMP_SLAB =
            slab("green_lamp_slab", () -> SWBlocks.GREEN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> CYAN_LAMP_SLAB =
            slab("cyan_lamp_slab", () -> SWBlocks.CYAN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_BLUE_LAMP_SLAB =
            slab("light_blue_lamp_slab", () -> SWBlocks.LIGHT_BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLUE_LAMP_SLAB =
            slab("blue_lamp_slab", () -> SWBlocks.BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> PURPLE_LAMP_SLAB =
            slab("purple_lamp_slab", () -> SWBlocks.PURPLE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> MAGENTA_LAMP_SLAB =
            slab("magenta_lamp_slab", () -> SWBlocks.MAGENTA_LAMP.block().get());
    public static BlockWithItemRegistryHandle<SWSlabBlock> PINK_LAMP_SLAB =
            slab("pink_lamp_slab", () -> SWBlocks.PINK_LAMP.block().get());
}