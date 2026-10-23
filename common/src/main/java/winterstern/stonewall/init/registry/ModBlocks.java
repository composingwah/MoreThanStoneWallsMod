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
import winterstern.stonewall.init.block.amethyst.*;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianSlabBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianStairBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianWallBlock;
import winterstern.stonewall.init.block.magma.*;
import winterstern.stonewall.init.block.redstone.*;
import winterstern.stonewall.init.various.ModBlockSetTypes;
import winterstern.stonewall.init.various.ModWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;


public final class ModBlocks {
    private ModBlocks() {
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
                        .ofFullCopy((BlockBehaviour) base.get())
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
                        .ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy((BlockBehaviour) base.get())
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
                new ModPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, BlockSetType.STONE);
    }

    static BlockWithItemRegistryHandle<ModExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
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
        return Services.REGISTRY.registerBlockWithItem(name, _ -> new ModExperienceBlock(intProvider, BlockBehaviour.Properties
                .ofFullCopy(Blocks.STONE)
                .requiresCorrectToolForDrops()
                .sound(soundType)
                .mapColor(mapColor)
                .destroyTime(destroyTime)
                .explosionResistance(explosionResistance)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModRedstoneOreBlock> redstoneOres(String name, IntProvider intProvider, float strength) {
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
        return Services.REGISTRY.registerBlockWithItem(name, _ -> new ModRedstoneOreBlock(intProvider, BlockBehaviour.Properties
                .ofFullCopy(Blocks.REDSTONE_ORE)
                .requiresCorrectToolForDrops()
                .sound(soundType)
                .mapColor(mapColor)
                .destroyTime(destroyTime)
                .explosionResistance(explosionResistance)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<HorizontalPane> horizontalPane(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new HorizontalPane(BlockBehaviour.Properties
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

    static BlockWithItemRegistryHandle<StainedHorizontalPane> stainedHorizontalPane(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new StainedHorizontalPane(
                        BlockBehaviour
                                .Properties.ofFullCopy(base.get())
                                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))),
                        getDyeColor(name)));
    }
    static BlockWithItemRegistryHandle<ModBlock> coloredLamp(String name) {
        return block(name, properties -> new ModBlock(properties
                .lightLevel((statex) -> 15)
                .strength(0.3F)
                .sound(SoundType.GLASS)
                .mapColor(getDyeColor(name))
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    //Main Registry Body

    //Stone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> STONE_WALL =
            wall("stone_wall", () -> Blocks.STONE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_STONE_STAIRS =
           stairs("smooth_stone_stairs", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_STONE_WALL =
            wall("smooth_stone_wall", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> SMOOTH_STONE_BUTTON =
            button("smooth_stone_button", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> SMOOTH_STONE_PRESSURE_PLATE =
            pressurePlate("smooth_stone_pressure_plate", () -> Blocks.SMOOTH_STONE);

    public static final BlockWithItemRegistryHandle<ModBlock> STONE_TILES =
           block("stone_tiles",
            properties -> new ModBlock(
                    properties
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_STONE_TILES =
            block("cracked_stone_tiles", () -> ModBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> STONE_TILE_STAIRS =
            stairs("stone_tile_stairs", () -> ModBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> STONE_TILE_SLAB =
            slab("stone_tile_slab", () -> ModBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> STONE_TILE_WALL =
            wall("stone_tile_wall", () -> ModBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> STONE_TILE_FENCE =
            fence("stone_tile_fence", () -> ModBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> STONE_TILE_FENCE_GATE =
            fenceGate("stone_tile_fence_gate", () -> ModBlocks.STONE_TILES.block().get(), ModWoodTypes.STONE);

    //Mossy Stone Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_STONE =
            block("mossy_stone",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_STONE_STAIRS =
            stairs("mossy_stone_stairs", () -> ModBlocks.MOSSY_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_STONE_SLAB =
            slab("mossy_stone_slab", () -> ModBlocks.MOSSY_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_STONE_WALL =
            wall("mossy_stone_wall", () -> ModBlocks.MOSSY_STONE.block().get());


    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_SMOOTH_STONE =
            block("mossy_smooth_stone",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_SMOOTH_STONE_STAIRS =
            stairs("mossy_smooth_stone_stairs", () -> ModBlocks.MOSSY_SMOOTH_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_SMOOTH_STONE_SLAB =
            slab("mossy_smooth_stone_slab", () -> ModBlocks.MOSSY_SMOOTH_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_SMOOTH_STONE_WALL =
            wall("mossy_smooth_stone_wall", () -> ModBlocks.MOSSY_SMOOTH_STONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_STONE_TILES =
            block("mossy_stone_tiles",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_STONE_TILE_STAIRS =
            stairs("mossy_stone_tile_stairs", () -> ModBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_STONE_TILE_SLAB =
            slab("mossy_stone_tile_slab", () -> ModBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_STONE_TILE_WALL =
            wall("mossy_stone_tile_wall", () -> ModBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_STONE_TILE_FENCE =
            fence("mossy_stone_tile_fence", () -> ModBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_STONE_TILE_FENCE_GATE =
            fenceGate("mossy_stone_tile_fence_gate", () -> ModBlocks.MOSSY_STONE_TILES.block().get(), ModWoodTypes.STONE);

    //Deepslate Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> DEEPSLATE_STAIRS =
            stairs("deepslate_stairs", () -> Blocks.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DEEPSLATE_SLAB =
            slab("deepslate_slab", () -> Blocks.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DEEPSLATE_WALL =
            wall("deepslate_wall", () -> Blocks.DEEPSLATE);

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_DEEPSLATE_BUTTON =
            button("polished_deepslate_button", () -> Blocks.POLISHED_DEEPSLATE, ModBlockSetTypes.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DEEPSLATE_PRESSURE_PLATE =
            pressurePlate("polished_deepslate_pressure_plate", () -> Blocks.POLISHED_DEEPSLATE, ModBlockSetTypes.DEEPSLATE);

    public static final BlockWithItemRegistryHandle<ModFenceBlock> DEEPSLATE_TILE_FENCE =
            fence("deepslate_tile_fence", () -> Blocks.DEEPSLATE_TILES);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> DEEPSLATE_TILE_FENCE_GATE =
            fenceGate("deepslate_tile_fence_gate", () -> Blocks.DEEPSLATE_TILES, ModWoodTypes.DEEPSLATE);

    //Mossy Deepslate Blocks

    public static final BlockWithItemRegistryHandle<ModRotatedPillarBlock> MOSSY_DEEPSLATE =
            Services.REGISTRY.registerBlockWithItem("mossy_deepslate", properties ->
                    new ModRotatedPillarBlock(
                            BlockBehaviour.Properties
                                    .ofFullCopy(Blocks.DEEPSLATE)
                                    .setId(ResourceKey.create(
                                                    Registries.BLOCK, Identifier.fromNamespaceAndPath(
                                                            Constants.MOD_ID, "mossy_deepslate")
                                            )
                                    )
                    )
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DEEPSLATE_STAIRS =
            stairs("mossy_deepslate_stairs", () -> ModBlocks.MOSSY_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DEEPSLATE_SLAB =
            slab("mossy_deepslate_slab", () -> ModBlocks.MOSSY_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DEEPSLATE_WALL =
            wall("mossy_deepslate_wall", () -> ModBlocks.MOSSY_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_DEEPSLATE =
            block("mossy_cobbled_deepslate", () -> Blocks.COBBLED_DEEPSLATE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_DEEPSLATE_STAIRS =
            stairs("mossy_cobbled_deepslate_stairs", () -> ModBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_DEEPSLATE_SLAB =
            slab("mossy_cobbled_deepslate_slab", () -> ModBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_DEEPSLATE_WALL =
            wall("mossy_cobbled_deepslate_wall", () -> ModBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_DEEPSLATE =
            block("mossy_polished_deepslate", () -> Blocks.POLISHED_DEEPSLATE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_DEEPSLATE_STAIRS =
            stairs("mossy_polished_deepslate_stairs", () -> ModBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_DEEPSLATE_SLAB =
            slab("mossy_polished_deepslate_slab", () -> ModBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_DEEPSLATE_WALL =
            wall("mossy_polished_deepslate_wall", () -> ModBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DEEPSLATE_BRICKS =
            block("mossy_deepslate_bricks", () -> Blocks.DEEPSLATE_BRICKS);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DEEPSLATE_BRICK_STAIRS =
            stairs("mossy_deepslate_brick_stairs", () -> ModBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DEEPSLATE_BRICK_SLAB =
            slab("mossy_deepslate_brick_slab", () -> ModBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DEEPSLATE_BRICK_WALL =
            wall("mossy_deepslate_brick_wall", () -> ModBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DEEPSLATE_TILES =
            block("mossy_deepslate_tiles", () -> Blocks.DEEPSLATE_TILES);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DEEPSLATE_TILE_STAIRS =
            stairs("mossy_deepslate_tile_stairs", () -> ModBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DEEPSLATE_TILE_SLAB =
            slab("mossy_deepslate_tile_slab", () -> ModBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DEEPSLATE_TILE_WALL =
            wall("mossy_deepslate_tile_wall", () -> ModBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_DEEPSLATE_TILE_FENCE =
            fence("mossy_deepslate_tile_fence", () -> ModBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_DEEPSLATE_TILE_FENCE_GATE =
            fenceGate("mossy_deepslate_tile_fence_gate", () -> ModBlocks.MOSSY_DEEPSLATE_TILES.block().get(), ModWoodTypes.DEEPSLATE);

    //Blackstone Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> BLACKSTONE_TILES =
           block("blackstone_tiles",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_BLACKSTONE_TILES =
            block("cracked_blackstone_tiles", () -> ModBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BLACKSTONE_TILE_STAIRS =
            stairs("blackstone_tile_stairs", () -> ModBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLACKSTONE_TILE_SLAB =
            slab("blackstone_tile_slab", () -> ModBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLACKSTONE_TILE_WALL =
            wall("blackstone_tile_wall", () -> ModBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> BLACKSTONE_TILE_FENCE =
            fence("blackstone_tile_fence", () -> ModBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BLACKSTONE_TILE_FENCE_GATE =
            fenceGate("blackstone_tile_fence_gate", () -> ModBlocks.BLACKSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Gilded Blackstone Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> GILDED_BLACKSTONE_STAIRS =
            stairs("gilded_blackstone_stairs", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GILDED_BLACKSTONE_SLAB =
            slab("gilded_blackstone_slab", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GILDED_BLACKSTONE_WALL =
            wall("gilded_blackstone_wall", () -> Blocks.GILDED_BLACKSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_GILDED_BLACKSTONE =
            block("polished_gilded_blackstone", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<ModBlock> CHISELED_POLISHED_GILDED_BLACKSTONE =
            block("chiseled_polished_gilded_blackstone", () -> ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_GILDED_BLACKSTONE_STAIRS =
            stairs("polished_gilded_blackstone_stairs", () -> ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_GILDED_BLACKSTONE_SLAB =
            slab("polished_gilded_blackstone_slab", () -> ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_GILDED_BLACKSTONE_WALL =
            wall("polished_gilded_blackstone_wall", () -> ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> GILDED_BLACKSTONE_BRICKS =
            block("gilded_blackstone_bricks", () -> ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_GILDED_BLACKSTONE_BRICKS =
            block("cracked_gilded_blackstone_bricks", () -> ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> GILDED_BLACKSTONE_BRICK_STAIRS =
            stairs("gilded_blackstone_brick_stairs", () -> ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GILDED_BLACKSTONE_BRICK_SLAB =
            slab("gilded_blackstone_brick_slab", () -> ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> GILDED_BLACKSTONE_BRICK_WALL =
            wall("gilded_blackstone_brick_wall", () -> ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> GILDED_BLACKSTONE_TILES =
            block("gilded_blackstone_tiles", () -> ModBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_GILDED_BLACKSTONE_TILES =
            block("cracked_gilded_blackstone_tiles", () -> ModBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> GILDED_BLACKSTONE_TILE_STAIRS =
            stairs("gilded_blackstone_tile_stairs", () -> ModBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GILDED_BLACKSTONE_TILE_SLAB =
            slab("gilded_blackstone_tile_slab", () -> ModBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> GILDED_BLACKSTONE_TILE_WALL =
            wall("gilded_blackstone_tile_wall", () -> ModBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> GILDED_BLACKSTONE_TILE_FENCE =
            fence("gilded_blackstone_tile_fence", () -> ModBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> GILDED_BLACKSTONE_TILE_FENCE_GATE =
            fenceGate("gilded_blackstone_tile_fence_gate", () -> ModBlocks.GILDED_BLACKSTONE_TILES.block().get(), ModWoodTypes.GILDED_BLACKSTONE);

    //Tuff blocks

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_TUFF =
            block("cobbled_tuff", () -> Blocks.TUFF);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_TUFF_STAIRS =
            stairs("cobbled_tuff_stairs", () -> ModBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_TUFF_SLAB =
            slab("cobbled_tuff_slab", () -> ModBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_TUFF_WALL =
            wall("cobbled_tuff_wall", () -> ModBlocks.COBBLED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_TUFF_BUTTON =
            button("polished_tuff_button", () -> Blocks.POLISHED_TUFF, ModBlockSetTypes.TUFF);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_TUFF_PRESSURE_PLATE =
            pressurePlate("polished_tuff_pressure_plate", () -> Blocks.POLISHED_TUFF, ModBlockSetTypes.TUFF);

    public static final BlockWithItemRegistryHandle<ModBlock> TUFF_TILES =
            block("tuff_tiles", () -> Blocks.TUFF_BRICKS);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_TUFF_TILES =
            block("cracked_tuff_tiles", () -> ModBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> TUFF_TILE_STAIRS =
            stairs("tuff_tile_stairs", () -> ModBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> TUFF_TILE_SLAB =
            slab("tuff_tile_slab", () -> ModBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> TUFF_TILE_WALL =
            wall("tuff_tile_wall", () -> ModBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> TUFF_TILE_FENCE =
            fence("tuff_tile_fence", () -> ModBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> TUFF_TILE_FENCE_GATE =
            fenceGate("tuff_tile_fence_gate", () -> ModBlocks.TUFF_TILES.block().get(), ModWoodTypes.TUFF);

    //Mossy Tuff Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_TUFF =
            block("mossy_tuff", () -> Blocks.TUFF);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_TUFF_STAIRS =
            stairs("mossy_tuff_stairs", () -> ModBlocks.MOSSY_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_TUFF_SLAB =
            slab("mossy_tuff_slab", () -> ModBlocks.MOSSY_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_TUFF_WALL =
            wall("mossy_tuff_wall", () -> ModBlocks.MOSSY_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_TUFF =
            block("mossy_cobbled_tuff", () -> ModBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_TUFF_STAIRS =
            stairs("mossy_cobbled_tuff_stairs", () -> ModBlocks.MOSSY_COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_TUFF_SLAB =
            slab("mossy_cobbled_tuff_slab", () -> ModBlocks.MOSSY_COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_TUFF_WALL =
            wall("mossy_cobbled_tuff_wall", () -> ModBlocks.MOSSY_COBBLED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_TUFF =
            block("mossy_polished_tuff", () -> Blocks.POLISHED_TUFF);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_TUFF_STAIRS =
            stairs("mossy_polished_tuff_stairs", () -> ModBlocks.MOSSY_POLISHED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_TUFF_SLAB =
            slab("mossy_polished_tuff_slab", () -> ModBlocks.MOSSY_POLISHED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_TUFF_WALL =
            wall("mossy_polished_tuff_wall", () -> ModBlocks.MOSSY_POLISHED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_TUFF_BRICKS =
            block("mossy_tuff_bricks", () -> Blocks.TUFF_BRICKS);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_TUFF_BRICK_STAIRS =
            stairs("mossy_tuff_brick_stairs", () -> ModBlocks.MOSSY_TUFF_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_TUFF_BRICK_SLAB =
            slab("mossy_tuff_brick_slab", () -> ModBlocks.MOSSY_TUFF_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_TUFF_BRICK_WALL =
            wall("mossy_tuff_brick_wall", () -> ModBlocks.MOSSY_TUFF_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_TUFF_TILES =
            block("mossy_tuff_tiles", () -> ModBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_TUFF_TILE_STAIRS =
            stairs("mossy_tuff_tile_stairs", () -> ModBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_TUFF_TILE_SLAB =
            slab("mossy_tuff_tile_slab", () -> ModBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_TUFF_TILE_WALL =
            wall("mossy_tuff_tile_wall", () -> ModBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_TUFF_TILE_FENCE =
            fence("mossy_tuff_tile_fence", () -> ModBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_TUFF_TILE_FENCE_GATE =
            fenceGate("mossy_tuff_tile_fence_gate", () -> ModBlocks.MOSSY_TUFF_TILES.block().get(), ModWoodTypes.TUFF);

    //Granite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_GRANITE =
            block("cobbled_granite", () -> Blocks.GRANITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_GRANITE_STAIRS =
            stairs("cobbled_granite_stairs", () -> ModBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_GRANITE_SLAB =
            slab("cobbled_granite_slab", () -> ModBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_GRANITE_WALL =
            wall("cobbled_granite_wall", () -> ModBlocks.COBBLED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<ModWallBlock> POlISHED_GRANITE_WALL =
            wall("polished_granite_wall", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_GRANITE_BUTTON =
            button("polished_granite_button", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_GRANITE_PRESSURE_PLATE =
           pressurePlate("polished_granite_pressure_plate", () -> Blocks.POLISHED_GRANITE);

    public static final BlockWithItemRegistryHandle<ModBlock> GRANITE_BRICKS =
            block("granite_bricks", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_GRANITE_BRICKS =
            block("cracked_granite_bricks", () -> ModBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> GRANITE_BRICK_STAIRS =
            stairs("granite_brick_stairs", () -> ModBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GRANITE_BRICK_SLAB =
            slab("granite_brick_slab", () -> ModBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> GRANITE_BRICK_WALL =
            wall("granite_brick_wall", () -> ModBlocks.GRANITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> GRANITE_TILES =
            block("granite_tiles", () -> ModBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_GRANITE_TILES =
            block("cracked_granite_tiles", () -> ModBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> GRANITE_TILE_STAIRS =
            stairs("granite_tile_stairs", () -> ModBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GRANITE_TILE_SLAB =
            slab("granite_tile_slab", () -> ModBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> GRANITE_TILE_WALL =
            wall("granite_tile_wall", () -> ModBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> GRANITE_TILE_FENCE =
            fence("granite_tile_fence", () -> ModBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> GRANITE_TILE_FENCE_GATE =
            fenceGate("granite_tile_fence_gate", () -> ModBlocks.GRANITE_TILES.block().get());

    //Mossy Granite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_GRANITE =
            block("mossy_granite", () -> Blocks.GRANITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_GRANITE_STAIRS =
            stairs("mossy_granite_stairs", () -> ModBlocks.MOSSY_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_GRANITE_SLAB =
            slab("mossy_granite_slab", () -> ModBlocks.MOSSY_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_GRANITE_WALL =
            wall("mossy_granite_wall", () -> ModBlocks.MOSSY_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_GRANITE =
            block("mossy_cobbled_granite", () -> ModBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_GRANITE_STAIRS =
            stairs("mossy_cobbled_granite_stairs", () -> ModBlocks.MOSSY_COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_GRANITE_SLAB =
            slab("mossy_cobbled_granite_slab", () -> ModBlocks.MOSSY_COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_GRANITE_WALL =
            wall("mossy_cobbled_granite_wall", () -> ModBlocks.MOSSY_COBBLED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_GRANITE =
            block("mossy_polished_granite", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_GRANITE_STAIRS =
            stairs("mossy_polished_granite_stairs", () -> ModBlocks.MOSSY_POLISHED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_GRANITE_SLAB =
            slab("mossy_polished_granite_slab", () -> ModBlocks.MOSSY_POLISHED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_GRANITE_WALL =
            wall("mossy_polished_granite_wall", () -> ModBlocks.MOSSY_POLISHED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_GRANITE_BRICKS =
            block("mossy_granite_bricks", () -> ModBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_GRANITE_BRICK_STAIRS =
            stairs("mossy_granite_brick_stairs", () -> ModBlocks.MOSSY_GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_GRANITE_BRICK_SLAB =
            slab("mossy_granite_brick_slab", () -> ModBlocks.MOSSY_GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_GRANITE_BRICK_WALL =
            wall("mossy_granite_brick_wall", () -> ModBlocks.MOSSY_GRANITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_GRANITE_TILES =
            block("mossy_granite_tiles", () -> ModBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_GRANITE_TILE_STAIRS =
            stairs("mossy_granite_tile_stairs", () -> ModBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_GRANITE_TILE_SLAB =
            slab("mossy_granite_tile_slab", () -> ModBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_GRANITE_TILE_WALL =
            wall("mossy_granite_tile_wall", () -> ModBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_GRANITE_TILE_FENCE =
            fence("mossy_granite_tile_fence", () -> ModBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_GRANITE_TILE_FENCE_GATE =
            fenceGate("mossy_granite_tile_fence_gate", () -> ModBlocks.MOSSY_GRANITE_TILES.block().get(), ModWoodTypes.STONE);

    //Diorite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_DIORITE =
            block("cobbled_diorite", () -> Blocks.DIORITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_DIORITE_STAIRS =
            stairs("cobbled_diorite_stairs", () -> ModBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_DIORITE_SLAB =
            slab("cobbled_diorite_slab", () -> ModBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_DIORITE_WALL =
            wall("cobbled_diorite_wall", () -> ModBlocks.COBBLED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<ModWallBlock> POlISHED_DIORITE_WALL =
            wall("polished_diorite_wall", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_DIORITE_BUTTON =
            button("polished_diorite_button", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DIORITE_PRESSURE_PLATE =
            pressurePlate("polished_diorite_pressure_plate", () -> Blocks.POLISHED_DIORITE);

    public static final BlockWithItemRegistryHandle<ModBlock> DIORITE_BRICKS =
            block("diorite_bricks", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_DIORITE_BRICKS =
            block("cracked_diorite_bricks", () -> ModBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> DIORITE_BRICK_STAIRS =
            stairs("diorite_brick_stairs", () -> ModBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DIORITE_BRICK_SLAB =
            slab("diorite_brick_slab", () -> ModBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> DIORITE_BRICK_WALL =
            wall("diorite_brick_wall", () -> ModBlocks.DIORITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> DIORITE_TILES =
            block("diorite_tiles", () -> ModBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_DIORITE_TILES =
            block("cracked_diorite_tiles", () -> ModBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> DIORITE_TILE_STAIRS =
            stairs("diorite_tile_stairs", () -> ModBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DIORITE_TILE_SLAB =
            slab("diorite_tile_slab", () -> ModBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> DIORITE_TILE_WALL =
            wall("diorite_tile_wall", () -> ModBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> DIORITE_TILE_FENCE =
            fence("diorite_tile_fence", () -> ModBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> DIORITE_TILE_FENCE_GATE =
            fenceGate("diorite_tile_fence_gate", () -> ModBlocks.DIORITE_TILES.block().get());

    //Mossy Diorite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DIORITE =
            block("mossy_diorite", () -> Blocks.DIORITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DIORITE_STAIRS =
            stairs("mossy_diorite_stairs", () -> ModBlocks.MOSSY_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DIORITE_SLAB =
            slab("mossy_diorite_slab", () -> ModBlocks.MOSSY_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DIORITE_WALL =
            wall("mossy_diorite_wall", () -> ModBlocks.MOSSY_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_DIORITE =
            block("mossy_cobbled_diorite", () -> ModBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_DIORITE_STAIRS =
            stairs("mossy_cobbled_diorite_stairs", () -> ModBlocks.MOSSY_COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_DIORITE_SLAB =
            slab("mossy_cobbled_diorite_slab", () -> ModBlocks.MOSSY_COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_DIORITE_WALL =
            wall("mossy_cobbled_diorite_wall", () -> ModBlocks.MOSSY_COBBLED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_DIORITE =
            block("mossy_polished_diorite", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_DIORITE_STAIRS =
            stairs("mossy_polished_diorite_stairs", () -> ModBlocks.MOSSY_POLISHED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_DIORITE_SLAB =
            slab("mossy_polished_diorite_slab", () -> ModBlocks.MOSSY_POLISHED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_DIORITE_WALL =
            wall("mossy_polished_diorite_wall", () -> ModBlocks.MOSSY_POLISHED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DIORITE_BRICKS =
            block("mossy_diorite_bricks", () -> ModBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DIORITE_BRICK_STAIRS =
            stairs("mossy_diorite_brick_stairs", () -> ModBlocks.MOSSY_DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DIORITE_BRICK_SLAB =
            slab("mossy_diorite_brick_slab", () -> ModBlocks.MOSSY_DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DIORITE_BRICK_WALL =
            wall("mossy_diorite_brick_wall", () -> ModBlocks.MOSSY_DIORITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DIORITE_TILES =
            block("mossy_diorite_tiles", () -> ModBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DIORITE_TILE_STAIRS =
            stairs("mossy_diorite_tile_stairs", () -> ModBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DIORITE_TILE_SLAB =
            slab("mossy_diorite_tile_slab", () -> ModBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DIORITE_TILE_WALL =
            wall("mossy_diorite_tile_wall", () -> ModBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_DIORITE_TILE_FENCE =
            fence("mossy_diorite_tile_fence", () -> ModBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_DIORITE_TILE_FENCE_GATE =
            fenceGate("mossy_diorite_tile_fence_gate", () -> ModBlocks.MOSSY_DIORITE_TILES.block().get(), ModWoodTypes.STONE);

    //Andesite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_ANDESITE =
            block("cobbled_andesite", () -> Blocks.ANDESITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_ANDESITE_STAIRS =
            stairs("cobbled_andesite_stairs", () -> ModBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_ANDESITE_SLAB =
            slab("cobbled_andesite_slab", () -> ModBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_ANDESITE_WALL =
            wall("cobbled_andesite_wall", () -> ModBlocks.COBBLED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<ModWallBlock> POlISHED_ANDESITE_WALL =
            wall("polished_andesite_wall", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_ANDESITE_BUTTON =
            button("polished_andesite_button", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_ANDESITE_PRESSURE_PLATE =
            pressurePlate("polished_andesite_pressure_plate", () -> Blocks.POLISHED_ANDESITE);

    public static final BlockWithItemRegistryHandle<ModBlock> ANDESITE_BRICKS =
            block("andesite_bricks", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_ANDESITE_BRICKS =
            block("cracked_andesite_bricks", () -> ModBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> ANDESITE_BRICK_STAIRS =
            stairs("andesite_brick_stairs", () -> ModBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ANDESITE_BRICK_SLAB =
            slab("andesite_brick_slab", () -> ModBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ANDESITE_BRICK_WALL =
            wall("andesite_brick_wall", () -> ModBlocks.ANDESITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> ANDESITE_TILES =
            block("andesite_tiles", () -> ModBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_ANDESITE_TILES =
            block("cracked_andesite_tiles", () -> ModBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> ANDESITE_TILE_STAIRS =
            stairs("andesite_tile_stairs", () -> ModBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ANDESITE_TILE_SLAB =
            slab("andesite_tile_slab", () -> ModBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ANDESITE_TILE_WALL =
            wall("andesite_tile_wall", () -> ModBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> ANDESITE_TILE_FENCE =
            fence("andesite_tile_fence", () -> ModBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> ANDESITE_TILE_FENCE_GATE =
            fenceGate("andesite_tile_fence_gate", () -> ModBlocks.ANDESITE_TILES.block().get(), ModWoodTypes.STONE);

    //Mossy Andesite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_ANDESITE =
            block("mossy_andesite", () -> Blocks.ANDESITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_ANDESITE_STAIRS =
            stairs("mossy_andesite_stairs", () -> ModBlocks.MOSSY_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_ANDESITE_SLAB =
            slab("mossy_andesite_slab", () -> ModBlocks.MOSSY_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_ANDESITE_WALL =
            wall("mossy_andesite_wall", () -> ModBlocks.MOSSY_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_ANDESITE =
            block("mossy_cobbled_andesite", () -> ModBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_ANDESITE_STAIRS =
            stairs("mossy_cobbled_andesite_stairs", () -> ModBlocks.MOSSY_COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_ANDESITE_SLAB =
            slab("mossy_cobbled_andesite_slab", () -> ModBlocks.MOSSY_COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_ANDESITE_WALL =
            wall("mossy_cobbled_andesite_wall", () -> ModBlocks.MOSSY_COBBLED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_ANDESITE =
            block("mossy_polished_andesite", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_ANDESITE_STAIRS =
            stairs("mossy_polished_andesite_stairs", () -> ModBlocks.MOSSY_POLISHED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_ANDESITE_SLAB =
            slab("mossy_polished_andesite_slab", () -> ModBlocks.MOSSY_POLISHED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_ANDESITE_WALL =
            wall("mossy_polished_andesite_wall", () -> ModBlocks.MOSSY_POLISHED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_ANDESITE_BRICKS =
            block("mossy_andesite_bricks", () -> ModBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_ANDESITE_BRICK_STAIRS =
            stairs("mossy_andesite_brick_stairs", () -> ModBlocks.MOSSY_ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_ANDESITE_BRICK_SLAB =
            slab("mossy_andesite_brick_slab", () -> ModBlocks.MOSSY_ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_ANDESITE_BRICK_WALL =
            wall("mossy_andesite_brick_wall", () -> ModBlocks.MOSSY_ANDESITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_ANDESITE_TILES =
            block("mossy_andesite_tiles", () -> ModBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_ANDESITE_TILE_STAIRS =
            stairs("mossy_andesite_tile_stairs", () -> ModBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_ANDESITE_TILE_SLAB =
            slab("mossy_andesite_tile_slab", () -> ModBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_ANDESITE_TILE_WALL =
            wall("mossy_andesite_tile_wall", () -> ModBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_ANDESITE_TILE_FENCE =
            fence("mossy_andesite_tile_fence", () -> ModBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_ANDESITE_TILE_FENCE_GATE =
            fenceGate("mossy_andesite_tile_fence_gate", () -> ModBlocks.MOSSY_ANDESITE_TILES.block().get(), ModWoodTypes.STONE);

    //Dripstone Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> DRIPSTONE_SLAB =
            slab("dripstone_slab", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DRIPSTONE_STAIRS =
            stairs("dripstone_stairs", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DRIPSTONE_WALL =
            wall("dripstone_wall", () -> Blocks.DRIPSTONE_BLOCK);

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_DRIPSTONE =
            block("cobbled_dripstone", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_DRIPSTONE_STAIRS =
            stairs("cobbled_dripstone_stairs", () -> ModBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_DRIPSTONE_SLAB =
            slab("cobbled_dripstone_slab", () -> ModBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_DRIPSTONE_WALL =
            wall("cobbled_dripstone_wall", () -> ModBlocks.COBBLED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_DRIPSTONE =
            block("polished_dripstone", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_DRIPSTONE_STAIRS =
            stairs("polished_dripstone_stairs", () -> ModBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_DRIPSTONE_SLAB =
            slab("polished_dripstone_slab", () -> ModBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_DRIPSTONE_WALL =
            wall("polished_dripstone_wall", () -> ModBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_DRIPSTONE_BUTTON =
            button("polished_dripstone_button", () -> ModBlocks.POLISHED_DRIPSTONE.block().get(), ModBlockSetTypes.DRIPSTONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DRIPSTONE_PRESSURE_PLATE =
            pressurePlate("polished_dripstone_pressure_plate", () -> ModBlocks.POLISHED_DRIPSTONE.block().get(), ModBlockSetTypes.DRIPSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> DRIPSTONE_BRICKS =
            block("dripstone_bricks", () -> ModBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_DRIPSTONE_BRICKS =
            block("cracked_dripstone_bricks", () -> ModBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> DRIPSTONE_BRICK_STAIRS =
            stairs("dripstone_brick_stairs", () -> ModBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DRIPSTONE_BRICK_SLAB =
            slab("dripstone_brick_slab", () -> ModBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> DRIPSTONE_BRICK_WALL =
            wall("dripstone_brick_wall", () -> ModBlocks.DRIPSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> DRIPSTONE_TILES =
            block("dripstone_tiles", () -> ModBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_DRIPSTONE_TILES =
            block("cracked_dripstone_tiles", () -> ModBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> DRIPSTONE_TILE_STAIRS =
            stairs("dripstone_tile_stairs", () -> ModBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DRIPSTONE_TILE_SLAB =
            slab("dripstone_tile_slab", () -> ModBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> DRIPSTONE_TILE_WALL =
            wall("dripstone_tile_wall", () -> ModBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> DRIPSTONE_TILE_FENCE =
            fence("dripstone_tile_fence", () -> ModBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> DRIPSTONE_TILE_FENCE_GATE =
            fenceGate("dripstone_tile_fence_gate", () -> ModBlocks.DRIPSTONE_TILES.block().get(), ModWoodTypes.DRIPSTONE);

    //Mossy Dripstone Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DRIPSTONE_BLOCK =
            block("mossy_dripstone_block", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DRIPSTONE_STAIRS =
            stairs("mossy_dripstone_stairs", () -> ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DRIPSTONE_SLAB =
            slab("mossy_dripstone_slab", () -> ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DRIPSTONE_WALL =
            wall("mossy_dripstone_wall", () -> ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_DRIPSTONE =
            block("mossy_cobbled_dripstone", () -> ModBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_DRIPSTONE_STAIRS =
            stairs("mossy_cobbled_dripstone_stairs", () -> ModBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_DRIPSTONE_SLAB =
            slab("mossy_cobbled_dripstone_slab", () -> ModBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_DRIPSTONE_WALL =
            wall("mossy_cobbled_dripstone_wall", () -> ModBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_DRIPSTONE =
            block("mossy_polished_dripstone", () -> ModBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_DRIPSTONE_STAIRS =
            stairs("mossy_polished_dripstone_stairs", () -> ModBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_DRIPSTONE_SLAB =
            slab("mossy_polished_dripstone_slab", () -> ModBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_DRIPSTONE_WALL =
            wall("mossy_polished_dripstone_wall", () -> ModBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DRIPSTONE_BRICKS =
            block("mossy_dripstone_bricks", () -> ModBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DRIPSTONE_BRICK_STAIRS =
            stairs("mossy_dripstone_brick_stairs", () -> ModBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DRIPSTONE_BRICK_SLAB =
            slab("mossy_dripstone_brick_slab", () -> ModBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DRIPSTONE_BRICK_WALL =
            wall("mossy_dripstone_brick_wall", () -> ModBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_DRIPSTONE_TILES =
            block("mossy_dripstone_tiles", () -> ModBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_DRIPSTONE_TILE_STAIRS =
            stairs("mossy_dripstone_tile_stairs", () -> ModBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_DRIPSTONE_TILE_SLAB =
            slab("mossy_dripstone_tile_slab", () -> ModBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_DRIPSTONE_TILE_WALL =
            wall("mossy_dripstone_tile_wall", () -> ModBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_DRIPSTONE_TILE_FENCE =
            fence("mossy_dripstone_tile_fence", () -> ModBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_DRIPSTONE_TILE_FENCE_GATE =
            fenceGate("mossy_dripstone_tile_fence_gate", () -> ModBlocks.MOSSY_DRIPSTONE_TILES.block().get(), ModWoodTypes.DRIPSTONE);

    //Calcite Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> CALCITE_SLAB =
            slab("calcite_slab", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CALCITE_STAIRS =
            stairs("calcite_stairs", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CALCITE_WALL =
            wall("calcite_wall", () -> Blocks.CALCITE);

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_CALCITE =
            block("cobbled_calcite", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_CALCITE_STAIRS =
            stairs("cobbled_calcite_stairs", () -> ModBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_CALCITE_SLAB =
            slab("cobbled_calcite_slab", () -> ModBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_CALCITE_WALL =
            wall("cobbled_calcite_wall", () -> ModBlocks.COBBLED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_CALCITE =
            block("polished_calcite",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.CALCITE)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_CALCITE_STAIRS =
            stairs("polished_calcite_stairs", () -> ModBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_CALCITE_SLAB =
            slab("polished_calcite_slab", () -> ModBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_CALCITE_WALL =
            wall("polished_calcite_wall", () -> ModBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_CALCITE_BUTTON =
            button("polished_calcite_button", () -> ModBlocks.POLISHED_CALCITE.block().get(), ModBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_CALCITE_PRESSURE_PLATE =
            pressurePlate("polished_calcite_pressure_plate", () -> ModBlocks.POLISHED_CALCITE.block().get(), ModBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<ModBlock> CALCITE_BRICKS =
            block("calcite_bricks", () -> ModBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_CALCITE_BRICKS =
            block("cracked_calcite_bricks", () -> ModBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> CALCITE_BRICK_STAIRS =
            stairs("calcite_brick_stairs", () -> ModBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CALCITE_BRICK_SLAB =
            slab("calcite_brick_slab", () -> ModBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CALCITE_BRICK_WALL =
            wall("calcite_brick_wall", () -> ModBlocks.CALCITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> CALCITE_TILES =
            block("calcite_tiles", () -> ModBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_CALCITE_TILES =
            block("cracked_calcite_tiles", () -> ModBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> CALCITE_TILE_STAIRS =
            stairs("calcite_tile_stairs", () -> ModBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CALCITE_TILE_SLAB =
            slab("calcite_tile_slab", () -> ModBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CALCITE_TILE_WALL =
            wall("calcite_tile_wall", () -> ModBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> CALCITE_TILE_FENCE =
            fence("calcite_tile_fence", () -> ModBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> CALCITE_TILE_FENCE_GATE =
            fenceGate("calcite_tile_fence_gate", () -> ModBlocks.CALCITE_TILES.block().get(), ModWoodTypes.CALCITE);

    //Mossy Andesite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_CALCITE =
            block("mossy_calcite", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_CALCITE_STAIRS =
            stairs("mossy_calcite_stairs", () -> ModBlocks.MOSSY_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_CALCITE_SLAB =
            slab("mossy_calcite_slab", () -> ModBlocks.MOSSY_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_CALCITE_WALL =
            wall("mossy_calcite_wall", () -> ModBlocks.MOSSY_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_CALCITE =
            block("mossy_cobbled_calcite", () -> ModBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_CALCITE_STAIRS =
            stairs("mossy_cobbled_calcite_stairs", () -> ModBlocks.MOSSY_COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_CALCITE_SLAB =
            slab("mossy_cobbled_calcite_slab", () -> ModBlocks.MOSSY_COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_CALCITE_WALL =
            wall("mossy_cobbled_calcite_wall", () -> ModBlocks.MOSSY_COBBLED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_CALCITE =
            block("mossy_polished_calcite", () -> ModBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_CALCITE_STAIRS =
            stairs("mossy_polished_calcite_stairs", () -> ModBlocks.MOSSY_POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_CALCITE_SLAB =
            slab("mossy_polished_calcite_slab", () -> ModBlocks.MOSSY_POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_CALCITE_WALL =
            wall("mossy_polished_calcite_wall", () -> ModBlocks.MOSSY_POLISHED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_CALCITE_BRICKS =
            block("mossy_calcite_bricks", () -> ModBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_CALCITE_BRICK_STAIRS =
            stairs("mossy_calcite_brick_stairs", () -> ModBlocks.MOSSY_CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_CALCITE_BRICK_SLAB =
            slab("mossy_calcite_brick_slab", () -> ModBlocks.MOSSY_CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_CALCITE_BRICK_WALL =
            wall("mossy_calcite_brick_wall", () -> ModBlocks.MOSSY_CALCITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_CALCITE_TILES =
            block("mossy_calcite_tiles", () -> ModBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_CALCITE_TILE_STAIRS =
            stairs("mossy_calcite_tile_stairs", () -> ModBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_CALCITE_TILE_SLAB =
            slab("mossy_calcite_tile_slab", () -> ModBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_CALCITE_TILE_WALL =
            wall("mossy_calcite_tile_wall", () -> ModBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_CALCITE_TILE_FENCE =
            fence("mossy_calcite_tile_fence", () -> ModBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_CALCITE_TILE_FENCE_GATE =
            fenceGate("mossy_calcite_tile_fence_gate", () -> ModBlocks.MOSSY_CALCITE_TILES.block().get(), ModWoodTypes.CALCITE);

//Basalt Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_BASALT_STAIRS =
            stairs("smooth_basalt_stairs", () -> Blocks.SMOOTH_BASALT);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SMOOTH_BASALT_SLAB =
            slab("smooth_basalt_slab", () -> Blocks.SMOOTH_BASALT);
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_BASALT_WALL =
            wall("smooth_basalt_wall", () -> Blocks.SMOOTH_BASALT);

    public static final BlockWithItemRegistryHandle<ModStairBlock> BASALT_STAIRS =
            stairs("basalt_stairs", () -> Blocks.BASALT);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BASALT_SLAB =
            slab("basalt_slab", () -> Blocks.BASALT);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BASALT_WALL =
            wall("basalt_wall", () -> Blocks.BASALT);

    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_BASALT_STAIRS =
            stairs("polished_basalt_stairs", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_BASALT_SLAB =
            slab("polished_basalt_slab", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_BASALT_WALL =
            wall("polished_basalt_wall", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_BASALT_BUTTON =
            button("polished_basalt_button", () -> Blocks.POLISHED_BASALT, ModBlockSetTypes.BASALT);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_BASALT_PRESSURE_PLATE =
            pressurePlate("polished_basalt_pressure_plate", () -> Blocks.POLISHED_BASALT, ModBlockSetTypes.BASALT);

    public static final BlockWithItemRegistryHandle<ModBlock> BASALT_BRICKS =
            block("basalt_bricks", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_BASALT_BRICKS =
            block("cracked_basalt_bricks", () -> ModBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BASALT_BRICK_STAIRS =
            stairs("basalt_brick_stairs", () -> ModBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BASALT_BRICK_SLAB =
            slab("basalt_brick_slab", () -> ModBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BASALT_BRICK_WALL =
            wall("basalt_brick_wall", () -> ModBlocks.BASALT_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> BASALT_TILES =
            block("basalt_tiles", () -> ModBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_BASALT_TILES =
            block("cracked_basalt_tiles", () -> ModBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BASALT_TILE_STAIRS =
            stairs("basalt_tile_stairs", () -> ModBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BASALT_TILE_SLAB =
            slab("basalt_tile_slab", () -> ModBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BASALT_TILE_WALL =
            wall("basalt_tile_wall", () -> ModBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> BASALT_TILE_FENCE =
            fence("basalt_tile_fence", () -> ModBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BASALT_TILE_FENCE_GATE =
            fenceGate("basalt_tile_fence_gate", () -> ModBlocks.BASALT_TILES.block().get(), ModWoodTypes.BASALT);

    //Endstone Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> END_STONE_STAIRS =
            stairs("end_stone_stairs", () -> Blocks.END_STONE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> END_STONE_SLAB =
            slab("end_stone_slab", () -> Blocks.END_STONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> END_STONE_WALL =
            wall("end_stone_wall", () -> Blocks.END_STONE);

    public static final BlockWithItemRegistryHandle<ModBlock> SMOOTH_END_STONE =
            block("smooth_end_stone",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(4.0F, 9.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_END_STONE_STAIRS =
            stairs("smooth_end_stone_stairs", () -> ModBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SMOOTH_END_STONE_SLAB =
            slab("smooth_end_stone_slab", () -> ModBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_END_STONE_WALL =
            wall("smooth_end_stone_wall", () -> ModBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> SMOOTH_END_STONE_BUTTON =
            button("smooth_end_stone_button", () -> ModBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> SMOOTH_END_STONE_PRESSURE_PLATE =
            pressurePlate("smooth_end_stone_pressure_plate", () -> ModBlocks.SMOOTH_END_STONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> END_STONE_TILES =
            block("end_stone_tiles", () -> Blocks.END_STONE_BRICKS);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_END_STONE_TILES =
            block("cracked_end_stone_tiles", () -> ModBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> END_STONE_TILE_STAIRS =
            stairs("end_stone_tile_stairs", () -> ModBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> END_STONE_TILE_SLAB =
            slab("end_stone_tile_slab", () -> ModBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> END_STONE_TILE_WALL =
            wall("end_stone_tile_wall", () -> ModBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> END_STONE_TILE_FENCE =
            fence("end_stone_tile_fence", () -> ModBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> END_STONE_TILE_FENCE_GATE =
            fenceGate("end_stone_tile_fence_gate", () -> ModBlocks.END_STONE_TILES.block().get(), ModWoodTypes.STONE);

    //Netherrack Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> NETHERRACK_STAIRS =
            stairs("netherrack_stairs", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> NETHERRACK_SLAB =
            slab("netherrack_slab", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> NETHERRACK_WALL =
            wall("netherrack_wall", () -> Blocks.NETHERRACK);

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_NETHERRACK =
            block("polished_netherrack", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_NETHERRACK_STAIRS =
            stairs("polished_netherrack_stairs", () -> ModBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_NETHERRACK_SLAB =
            slab("polished_netherrack_slab", () -> ModBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_NETHERRACK_WALL =
            wall("polished_netherrack_wall", () -> ModBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_NETHERRACK_BUTTON =
            button("polished_netherrack_button", () -> ModBlocks.POLISHED_NETHERRACK.block().get(), ModBlockSetTypes.NETHERRACK);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_NETHERRACK_PRESSURE_PLATE =
            pressurePlate("polished_netherrack_pressure_plate", () -> ModBlocks.POLISHED_NETHERRACK.block().get(), ModBlockSetTypes.NETHERRACK);

    public static final BlockWithItemRegistryHandle<ModBlock> NETHERRACK_BRICKS =
            block("netherrack_bricks", () -> ModBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> NETHERRACK_BRICK_STAIRS =
            stairs("netherrack_brick_stairs", () -> ModBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> NETHERRACK_BRICK_SLAB =
            slab("netherrack_brick_slab", () -> ModBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> NETHERRACK_BRICK_WALL =
            wall("netherrack_brick_wall", () -> ModBlocks.NETHERRACK_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> NETHERRACK_TILES =
            block("netherrack_tiles", () -> ModBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> NETHERRACK_TILE_STAIRS =
            stairs("netherrack_tile_stairs", () -> ModBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> NETHERRACK_TILE_SLAB =
            slab("netherrack_tile_slab", () -> ModBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> NETHERRACK_TILE_WALL =
            wall("netherrack_tile_wall", () -> ModBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> NETHERRACK_TILE_FENCE =
            fence("netherrack_tile_fence", () -> ModBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> NETHERRACK_TILE_FENCE_GATE =
            fenceGate("netherrack_tile_fence_gate", () -> ModBlocks.NETHERRACK_TILES.block().get(), ModWoodTypes.NETHERRACK);

    //Magma Blocks

    public static final BlockWithItemRegistryHandle<ModMagmaStairBlock> MAGMA_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_stairs", ModMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaSlabBlock> MAGMA_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_slab", ModMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaWallBlock> MAGMA_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_wall", ModMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<ModMagmaBlock> POLISHED_MAGMA_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_magma_block", ModMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaStairBlock> POLISHED_MAGMA_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_magma_stairs", ModMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaSlabBlock> POLISHED_MAGMA_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_magma_slab", ModMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaWallBlock> POLISHED_MAGMA_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_magma_wall", ModMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<ModMagmaBlock> MAGMA_BRICKS =
            Services.REGISTRY.registerBlockWithItem("magma_bricks", ModMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaStairBlock> MAGMA_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_brick_stairs", ModMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaSlabBlock> MAGMA_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_brick_slab", ModMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaWallBlock> MAGMA_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_brick_wall", ModMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<ModMagmaBlock> MAGMA_TILES =
            Services.REGISTRY.registerBlockWithItem("magma_tiles", ModMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaStairBlock> MAGMA_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_tile_stairs", ModMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaSlabBlock> MAGMA_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_tile_slab", ModMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaWallBlock> MAGMA_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_tile_wall", ModMagmaWallBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaFenceBlock> MAGMA_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("magma_tile_fence", ModMagmaFenceBlock::new);
    public static final BlockWithItemRegistryHandle<ModMagmaFenceGateBlock> MAGMA_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("magma_tile_fence_gate", ModMagmaFenceGateBlock::new);

    //Packed Mud Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_MUD_STAIRS =
            stairs("packed_mud_stairs", () -> Blocks.PACKED_MUD);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_MUD_SLAB =
            slab("packed_mud_slab", () -> Blocks.PACKED_MUD);
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_MUD_WALL =
            wall("packed_mud_wall", () -> Blocks.PACKED_MUD);

    public static final BlockWithItemRegistryHandle<ModBlock> FIRED_MUD_BLOCK =
            block("fired_mud_block",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(1.5F, 4.0F)
                                    .sound(SoundType.MUD_BRICKS)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> FIRED_MUD_STAIRS =
            stairs("fired_mud_stairs", () -> ModBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> FIRED_MUD_SLAB =
            slab("fired_mud_slab", () -> ModBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> FIRED_MUD_WALL =
            wall("fired_mud_wall", () -> ModBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> FIRED_MUD_BUTTON =
            button("fired_mud_button", () -> ModBlocks.FIRED_MUD_BLOCK.block().get(), ModBlockSetTypes.MUD_BRICKS);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> FIRED_MUD_PRESSURE_PLATE =
            pressurePlate("fired_mud_pressure_plate", () -> ModBlocks.FIRED_MUD_BLOCK.block().get(), ModBlockSetTypes.MUD_BRICKS);

    public static final BlockWithItemRegistryHandle<ModBlock> MUD_TILES =
            block("mud_tiles", () -> Blocks.MUD_BRICKS);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_MUD_TILES =
            block("cracked_mud_tiles", () -> ModBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MUD_TILE_STAIRS =
            stairs("mud_tile_stairs", () -> ModBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MUD_TILE_SLAB =
            slab("mud_tile_slab", () -> ModBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MUD_TILE_WALL =
            wall("mud_tile_wall", () -> ModBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MUD_TILE_FENCE =
            fence("mud_tile_fence", () -> ModBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MUD_TILE_FENCE_GATE =
            fenceGate("mud_tile_gence_gate", () -> ModBlocks.MUD_TILES.block().get(), ModWoodTypes.MUD_BRICKS);

    //Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_SANDSTONE_WALL =
            wall("smooth_sandstone_wall", () -> Blocks.SMOOTH_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_SANDSTONE_STAIRS =
            stairs("cut_sandstone_stairs", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_SANDSTONE_WALL =
            wall("cut_sandstone_wall", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_SANDSTONE_BUTTON =
            button("cut_sandstone_button", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_sandstone_pressure_plate", () -> Blocks.CUT_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> SANDSTONE_BRICKS =
            block("sandstone_bricks", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_SANDSTONE_BRICKS =
            block("cracked_sandstone_bricks", () -> ModBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> SANDSTONE_BRICK_STAIRS =
            stairs("sandstone_brick_stairs", () -> ModBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SANDSTONE_BRICK_SLAB =
            slab("sandstone_brick_slab", () -> ModBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SANDSTONE_BRICK_WALL =
            wall("sandstone_brick_wall", () -> ModBlocks.SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> SANDSTONE_TILES =
            block("sandstone_tiles", () -> ModBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_SANDSTONE_TILES =
            block("cracked_sandstone_tiles", () -> ModBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> SANDSTONE_TILE_STAIRS =
            stairs("sandstone_tile_stairs", () -> ModBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SANDSTONE_TILE_SLAB =
            slab("sandstone_tile_slab", () -> ModBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SANDSTONE_TILE_WALL =
            wall("sandstone_tile_wall", () -> ModBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> SANDSTONE_TILE_FENCE =
            fence("sandstone_tile_fence", () -> ModBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> SANDSTONE_TILE_FENCE_GATE =
            fenceGate("sandstone_tile_fence_gate", () -> ModBlocks.SANDSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Red Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_RED_SANDSTONE_WALL =
            wall("smooth_red_sandstone_wall", () -> Blocks.SMOOTH_RED_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_RED_SANDSTONE_STAIRS =
            stairs("cut_red_sandstone_stairs", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_RED_SANDSTONE_WALL =
            wall("cut_red_sandstone_wall", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_RED_SANDSTONE_BUTTON =
            button("cut_red_sandstone_button", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_RED_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_red_sandstone_pressure_plate", () -> Blocks.CUT_RED_SANDSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> RED_SANDSTONE_BRICKS =
            block("red_sandstone_bricks", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_RED_SANDSTONE_BRICKS =
            block("cracked_red_sandstone_bricks", () -> ModBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> RED_SANDSTONE_BRICK_STAIRS =
            stairs("red_sandstone_brick_stairs", () -> ModBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> RED_SANDSTONE_BRICK_SLAB =
            slab("red_sandstone_brick_slab", () -> ModBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> RED_SANDSTONE_BRICK_WALL =
            wall("red_sandstone_brick_wall", () -> ModBlocks.RED_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> RED_SANDSTONE_TILES =
            block("red_sandstone_tiles", () -> ModBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_RED_SANDSTONE_TILES =
            block("cracked_red_sandstone_tiles", () -> ModBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> RED_SANDSTONE_TILE_STAIRS =
            stairs("red_sandstone_tile_stairs", () -> ModBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> RED_SANDSTONE_TILE_SLAB =
            slab("red_sandstone_tile_slab", () -> ModBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> RED_SANDSTONE_TILE_WALL =
            wall("red_sandstone_tile_wall", () -> ModBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> RED_SANDSTONE_TILE_FENCE =
            fence("red_sandstone_tile_fence", () -> ModBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> RED_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("red_sandstone_tile_fence_gate", () -> ModBlocks.RED_SANDSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Soul Sandstone

    public static final BlockWithItemRegistryHandle<ModBlock> SOUL_SANDSTONE =
            block("soul_sandstone",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BROWN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(0.8F)));
    public static final BlockWithItemRegistryHandle<ModBlock> CHISELED_SOUL_SANDSTONE =
            block("chiseled_soul_sandstone", () -> ModBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> SOUL_SANDSTONE_STAIRS =
            stairs("soul_sandstone_stairs", () -> ModBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SOUL_SANDSTONE_SLAB =
            slab("soul_sandstone_slab", () -> ModBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SOUL_SANDSTONE_WALL =
            wall("soul_sandstone_wall", () -> ModBlocks.SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> SMOOTH_SOUL_SANDSTONE =
            block("smooth_soul_sandstone",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BROWN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_SOUL_SANDSTONE_STAIRS =
            stairs("smooth_soul_sandstone_stairs", () -> ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SMOOTH_SOUL_SANDSTONE_SLAB =
            slab("smooth_soul_sandstone_slab", () -> ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_SOUL_SANDSTONE_WALL =
            wall("smooth_soul_sandstone_wall", () -> ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> CUT_SOUL_SANDSTONE =
            block("cut_soul_sandstone", () -> ModBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_SOUL_SANDSTONE_STAIRS =
            stairs("cut_soul_sandstone_stairs", () -> ModBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CUT_SOUL_SANDSTONE_SLAB =
            slab("cut_soul_sandstone_slab", () -> ModBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_SOUL_SANDSTONE_WALL =
            wall("cut_soul_sandstone_wall", () -> ModBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_SOUL_SANDSTONE_BUTTON =
            button("cut_soul_sandstone_button", () -> ModBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_SOUL_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_soul_sandstone_pressure_plate", () -> ModBlocks.CUT_SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> SOUL_SANDSTONE_BRICKS =
            block("soul_sandstone_bricks", () -> ModBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_SOUL_SANDSTONE_BRICKS =
            block("cracked_soul_sandstone_bricks", () -> ModBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> SOUL_SANDSTONE_BRICK_STAIRS =
            stairs("soul_sandstone_brick_stairs", () -> ModBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SOUL_SANDSTONE_BRICK_SLAB =
            slab("soul_sandstone_brick_slab", () -> ModBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SOUL_SANDSTONE_BRICK_WALL =
            wall("soul_sandstone_brick_wall", () -> ModBlocks.SOUL_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> SOUL_SANDSTONE_TILES =
            block("soul_sandstone_tiles", () -> ModBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_SOUL_SANDSTONE_TILES =
            block("cracked_soul_sandstone_tiles", () -> ModBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> SOUL_SANDSTONE_TILE_STAIRS =
            stairs("soul_sandstone_tile_stairs", () -> ModBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SOUL_SANDSTONE_TILE_SLAB =
            slab("soul_sandstone_tile_slab", () -> ModBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SOUL_SANDSTONE_TILE_WALL =
            wall("soul_sandstone_tile_wall", () -> ModBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> SOUL_SANDSTONE_TILE_FENCE =
            fence("soul_sandstone_tile_fence", () -> ModBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> SOUL_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("soul_sandstone_tile_fence_gate", () -> ModBlocks.SOUL_SANDSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Prismarine Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_PRISMARINE =
            block("polished_prismarine", () -> Blocks.PRISMARINE_BRICKS);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_PRISMARINE_STAIRS =
            stairs("polished_prismarine_stairs", () -> ModBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_PRISMARINE_SLAB =
            slab("polished_prismarine_slab", () -> ModBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_PRISMARINE_WALL =
            wall("polished_prismarine_wall", () -> ModBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_PRISMARINE_BUTTON =
            button("polished_prismarine_button", () -> ModBlocks.POLISHED_PRISMARINE.block().get(), BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_PRISMARINE_PRESSURE_PLATE =
            pressurePlate("polished_prismarine_pressure_plate", () -> ModBlocks.POLISHED_PRISMARINE.block().get(), BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<ModWallBlock>  PRISMARINE_BRICK_WALL =
            wall("prismarine_brick_wall", () -> Blocks.PRISMARINE_BRICKS);

    public static final BlockWithItemRegistryHandle<ModBlock> PRISMARINE_TILES =
            block("prismarine_tiles", () -> Blocks.PRISMARINE_BRICKS);
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_PRISMARINE_TILES =
            block("cracked_prismarine_tiles", () -> ModBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> PRISMARINE_TILE_STAIRS =
            stairs("prismarine_tile_stairs", () -> ModBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PRISMARINE_TILE_SLAB =
            slab("prismarine_tile_slab", () -> ModBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> PRISMARINE_TILE_WALL =
            wall("prismarine_tile_wall", () -> ModBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> PRISMARINE_TILE_FENCE =
            fence("prismarine_tile_fence", () -> ModBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> PRISMARINE_TILE_FENCE_GATE =
            fenceGate("prismarine_tile_fence_gate", () -> ModBlocks.PRISMARINE_TILES.block().get());

    //Dark Prismarine Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> DARK_PRISMARINE_WALL =
            wall("dark_prismarine_wall", () -> Blocks.DARK_PRISMARINE);

    //Obsidian

    public static final BlockWithItemRegistryHandle<ModStairBlock> OBSIDIAN_STAIRS =
            stairs("obsidian_stairs", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> OBSIDIAN_SLAB =
            slab("obsidian_slab", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<ModWallBlock> OBSIDIAN_WALL =
            wall("obsidian_wall", () -> Blocks.OBSIDIAN);

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_OBSIDIAN =
            block("polished_obsidian", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_OBSIDIAN_STAIRS =
            stairs("polished_obsidian_stairs", () -> ModBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_OBSIDIAN_SLAB =
            slab("polished_obsidian_slab", () -> ModBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_OBSIDIAN_WALL =
            wall("polished_obsidian_wall", () -> ModBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_OBSIDIAN_BUTTON =
            button("polished_obsidian_button", () -> ModBlocks.POLISHED_OBSIDIAN.block().get(), ModBlockSetTypes.OBSIDIAN, 40);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_OBSIDIAN_PRESSURE_PLATE =
            pressurePlate("polished_obsidian_pressure_plate", () -> ModBlocks.POLISHED_OBSIDIAN.block().get(), ModBlockSetTypes.OBSIDIAN, 40);

    public static final BlockWithItemRegistryHandle<ModBlock> OBSIDIAN_BRICKS =
            block("obsidian_bricks", () -> ModBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> OBSIDIAN_BRICK_STAIRS =
            stairs("obsidian_brick_stairs", () -> ModBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> OBSIDIAN_BRICK_SLAB =
            slab("obsidian_brick_slab", () -> ModBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> OBSIDIAN_BRICK_WALL =
            wall("obsidian_brick_wall", () -> ModBlocks.OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> OBSIDIAN_TILES =
            block("obsidian_tiles", () -> ModBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> OBSIDIAN_TILE_STAIRS =
            stairs("obsidian_tile_stairs", () -> ModBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> OBSIDIAN_TILE_SLAB =
            slab("obsidian_tile_slab", () -> ModBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> OBSIDIAN_TILE_WALL =
            wall("obsidian_tile_wall", () -> ModBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> OBSIDIAN_TILE_FENCE =
            fence("obsidian_tile_fence", () -> ModBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("obsidian_tile_fence_gate", () -> ModBlocks.OBSIDIAN_TILES.block().get(), ModWoodTypes.OBSIDIAN);

    //Crying Obsidian

    public static final BlockWithItemRegistryHandle<ModCryingObsidianStairBlock> CRYING_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_stairs", ModCryingObsidianStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModCryingObsidianSlabBlock> CRYING_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_slab", ModCryingObsidianSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModCryingObsidianWallBlock> CRYING_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_wall", ModCryingObsidianWallBlock::new);

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_CRYING_OBSIDIAN =
            block("polished_crying_obsidian", () -> Blocks.CRYING_OBSIDIAN);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_CRYING_OBSIDIAN_STAIRS =
            stairs("polished_crying_obsidian_stairs", () -> ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_CRYING_OBSIDIAN_SLAB =
            slab("polished_crying_obsidian_slab", () -> ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_CRYING_OBSIDIAN_WALL =
            wall("polished_crying_obsidian_wall", () -> ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> CRYING_OBSIDIAN_BRICKS =
            block("crying_obsidian_bricks", () -> ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> CRYING_OBSIDIAN_BRICK_STAIRS =
            stairs("crying_obsidian_brick_stairs", () -> ModBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CRYING_OBSIDIAN_BRICK_SLAB =
            slab("crying_obsidian_brick_slab", () -> ModBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CRYING_OBSIDIAN_BRICK_WALL =
            wall("crying_obsidian_brick_wall", () -> ModBlocks.CRYING_OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> CRYING_OBSIDIAN_TILES =
            block("crying_obsidian_tiles", () -> ModBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> CRYING_OBSIDIAN_TILE_STAIRS =
            stairs("crying_obsidian_tile_stairs", () -> ModBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CRYING_OBSIDIAN_TILE_SLAB =
            slab("crying_obsidian_tile_slab", () -> ModBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CRYING_OBSIDIAN_TILE_WALL =
            wall("crying_obsidian_tile_wall", () -> ModBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> CRYING_OBSIDIAN_TILE_FENCE =
            fence("crying_obsidian_tile_fence", () -> ModBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> CRYING_OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("crying_obsidian_tile_fence_gate", () -> ModBlocks.CRYING_OBSIDIAN_TILES.block().get(), ModWoodTypes.OBSIDIAN);

    //Glowstone

    public static final BlockWithItemRegistryHandle<ModStairBlock> GLOWSTONE_STAIRS =
            stairs("glowstone_stairs", () -> Blocks.GLOWSTONE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GLOWSTONE_SLAB =
            slab("glowstone_slab", () -> Blocks.GLOWSTONE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GLOWSTONE_WALL =
            wall("glowstone_wall", () -> Blocks.GLOWSTONE);

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_GLOWSTONE =
            block("polished_glowstone",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(0.5F)
                                    .sound(SoundType.GLASS)
                                    .lightLevel((statex) -> 15)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_GLOWSTONE_STAIRS =
            stairs("polished_glowstone_stairs", () -> ModBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_GLOWSTONE_SLAB =
            slab("polished_glowstone_slab", () -> ModBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_GLOWSTONE_WALL =
            wall("polished_glowstone_wall", () -> ModBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_GLOWSTONE_BUTTON =
            button("polished_glowstone_button", () -> ModBlocks.POLISHED_GLOWSTONE.block().get(), BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_GLOWSTONE_PRESSURE_PLATE =
            pressurePlate("polished_glowstone_pressure_plate", () -> ModBlocks.POLISHED_GLOWSTONE.block().get(),  BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<ModBlock> GLOWSTONE_BRICKS =
            block("glowstone_bricks", () -> ModBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_GLOWSTONE_BRICKS =
            block("cracked_glowstone_bricks", () -> ModBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> GLOWSTONE_BRICK_STAIRS =
            stairs("glowstone_brick_stairs", () -> ModBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GLOWSTONE_BRICK_SLAB =
            slab("glowstone_brick_slab", () -> ModBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> GLOWSTONE_BRICK_WALL =
            wall("glowstone_brick_wall", () -> ModBlocks.GLOWSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> GLOWSTONE_TILES =
            block("glowstone_tiles", () -> ModBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModBlock> CRACKED_GLOWSTONE_TILES =
            block("cracked_glowstone_tiles", () -> ModBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> GLOWSTONE_TILE_STAIRS =
            stairs("glowstone_tile_stairs", () -> ModBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GLOWSTONE_TILE_SLAB =
            slab("glowstone_tile_slab", () -> ModBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> GLOWSTONE_TILE_WALL =
            wall("glowstone_tile_wall", () -> ModBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> GLOWSTONE_TILE_FENCE =
            fence("glowstone_tile_fence", () -> ModBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> GLOWSTONE_TILE_FENCE_GATE =
            fenceGate("glowstone_tile_fence_gate", () -> ModBlocks.GLOWSTONE_TILES.block().get(), ModWoodTypes.STONE);

    //Brick Blocks

    public static final BlockWithItemRegistryHandle<ModFenceBlock> BRICK_FENCE =
            fence("brick_fence", () -> Blocks.BRICKS);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BRICK_FENCE_GATE =
            fenceGate("brick_fence_gate", () -> Blocks.BRICKS, ModWoodTypes.STONE);

    //Pride Brick Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> PRIDE_BRICKS =
            block("pride_bricks", () -> Blocks.BRICKS);
    public static final BlockWithItemRegistryHandle<ModStairBlock> PRIDE_BRICK_STAIRS =
            stairs("pride_brick_stairs", () -> ModBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PRIDE_BRICK_SLAB =
            slab("pride_brick_slab", () -> ModBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> PRIDE_BRICK_WALL =
            wall("pride_brick_wall", () -> ModBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> PRIDE_BRICK_FENCE =
            fence("pride_brick_fence", () -> ModBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> PRIDE_BRICK_FENCE_GATE =
            fenceGate("pride_brick_fence_gate", () -> ModBlocks.PRIDE_BRICKS.block().get(), ModWoodTypes.STONE);

    //Resin Blocks

    public static final BlockWithItemRegistryHandle<ModStairBlock> RESIN_STAIRS =
            stairs("resin_stairs", () -> Blocks.RESIN_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> RESIN_SLAB =
            slab("resin_slab", () -> Blocks.RESIN_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RESIN_WALL =
            wall("resin_wall", () -> Blocks.RESIN_BLOCK);

    public static final BlockWithItemRegistryHandle<ModBlock> HARDENED_RESIN_BLOCK =
            block("hardened_resin_block", () -> Blocks.RESIN_BRICKS);
    public static final BlockWithItemRegistryHandle<ModStairBlock> HARDENED_RESIN_STAIRS =
            stairs("hardened_resin_stairs", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> HARDENED_RESIN_SLAB =
            slab("hardened_resin_slab", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> HARDENED_RESIN_WALL =
            wall("hardened_resin_wall", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> HARDENED_RESIN_FENCE =
            fence("hardened_resin_fence", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> HARDENED_RESIN_FENCE_GATE =
            fenceGate("hardened_resin_fence_gate", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get(), ModWoodTypes.RESIN);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> HARDENED_RESIN_BUTTON =
            button("hardened_resin_button", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get(), ModBlockSetTypes.RESIN);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> HARDENED_RESIN_PRESSURE_PLATE =
            pressurePlate("hardened_resin_pressure_plate", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get(), ModBlockSetTypes.RESIN);

    public static final BlockWithItemRegistryHandle<ModBlock> HARDENED_RESIN_BRICKS =
            block("hardened_resin_bricks", () -> ModBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> HARDENED_RESIN_BRICK_STAIRS =
            stairs("hardened_resin_brick_stairs", () -> ModBlocks.HARDENED_RESIN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> HARDENED_RESIN_BRICK_SLAB =
            slab("hardened_resin_brick_slab", () -> ModBlocks.HARDENED_RESIN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> HARDENED_RESIN_BRICK_WALL =
            wall("hardened_resin_brick_wall", () -> ModBlocks.HARDENED_RESIN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModFenceBlock> RESIN_BRICK_FENCE =
            fence("resin_brick_fence", () -> Blocks.RESIN_BRICKS);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> RESIN_BRICK_FENCE_GATE =
            fenceGate("resin_brick_fence_gate", () -> Blocks.RESIN_BRICKS, ModWoodTypes.RESIN);


    //Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> NETHER_BRICK_FENCE_GATE =
            fenceGate("nether_brick_fence_gate", () -> Blocks.NETHER_BRICKS, ModWoodTypes.NETHER_BRICKS);

    //Red Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<ModFenceBlock> RED_NETHER_BRICK_FENCE =
            fence("red_nether_brick_fence", () -> Blocks.RED_NETHER_BRICKS);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> RED_NETHER_BRICK_FENCE_GATE =
            fenceGate("red_nether_brick_fence_gate", () -> Blocks.RED_NETHER_BRICKS, ModWoodTypes.NETHER_BRICKS);

    //Purpur Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> PURPUR_WALL =
            wall("purpur_wall", () -> Blocks.PURPUR_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> PURPUR_FENCE =
            fence("purpur_fence", () -> Blocks.PURPUR_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> PURPUR_FENCE_GATE =
            fenceGate("purpur_gence_gate", () -> Blocks.PURPUR_BLOCK, ModWoodTypes.STONE);

    //Quartz Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_QUARTZ_WALL =
            wall("smooth_quartz_wall", () -> Blocks.SMOOTH_QUARTZ);

    public static final BlockWithItemRegistryHandle<ModWallBlock> QUARTZ_WALL =
            wall("quartz_wall", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> QUARTZ_FENCE =
            fence("quartz_fence", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> QUARTZ_FENCE_GATE =
            fenceGate("quartz_fence_gate", () -> Blocks.QUARTZ_BLOCK, ModWoodTypes.STONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> QUARTZ_BUTTON =
            button("quartz_button", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> QUARTZ_PRESSURE_PLATE =
            pressurePlate("quartz_pressure_plate", () -> Blocks.QUARTZ_BLOCK);

    public static final BlockWithItemRegistryHandle<ModStairBlock> QUARTZ_BRICK_STAIRS =
            stairs("quartz_brick_stairs", () -> Blocks.QUARTZ_BRICKS);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> QUARTZ_BRICK_SLAB =
            slab("quartz_brick_slab", () -> Blocks.QUARTZ_BRICKS);
    public static final BlockWithItemRegistryHandle<ModWallBlock> QUARTZ_BRICK_WALL =
            wall("quartz_brick_wall", () -> Blocks.QUARTZ_BRICKS);

    public static final BlockWithItemRegistryHandle<ModBlock> QUARTZ_ADORNED_BRICKS =
            block("quartz_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.QUARTZ)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> QUARTZ_ADORNED_BRICK_STAIRS =
            stairs("quartz_adorned_brick_stairs", () -> ModBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> QUARTZ_ADORNED_BRICK_SLAB =
            slab("quartz_adorned_brick_slab", () -> ModBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> QUARTZ_ADORNED_BRICK_WALL =
            wall("quartz_adorned_brick_wall", () -> ModBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> QUARTZ_ADORNED_BRICK_FENCE =
            fence("quartz_adorned_brick_fence", () -> ModBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> QUARTZ_ADORNED_BRICK_FENCE_GATE =
            fenceGate("quartz_adorned_brick_fence_gate", () -> ModBlocks.QUARTZ_ADORNED_BRICKS.block().get(), ModWoodTypes.NETHER_BRICKS);

    //Lapis Lazuli

    public static final BlockWithItemRegistryHandle<ModBlock> CHISELED_LAPIS_BLOCK =
            block("chiseled_lapis_block", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> LAPIS_STAIRS =
            stairs("lapis_stairs", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> LAPIS_SLAB =
            slab("lapis_slab", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> LAPIS_WALL =
            wall("lapis_wall", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> LAPIS_FENCE =
            fence("lapis_fence", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> LAPIS_FENCE_GATE =
            fenceGate("lapis_fence_gate", () -> Blocks.LAPIS_BLOCK, ModWoodTypes.STONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> LAPIS_BUTTON =
            button("lapis_button", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> LAPIS_PRESSURE_PLATE =
            pressurePlate("lapis_pressure_plate", () -> Blocks.LAPIS_BLOCK);

    public static final BlockWithItemRegistryHandle<ModBlock> LAPIS_BRICKS =
            block("lapis_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.LAPIS)
                                    .requiresCorrectToolForDrops()
                                    .strength(3.0F, 3.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> LAPIS_BRICK_STAIRS =
            stairs("lapis_brick_stairs", () -> ModBlocks.LAPIS_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> LAPIS_BRICK_SLAB =
            slab("lapis_brick_slab", () -> ModBlocks.LAPIS_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> LAPIS_BRICK_WALL =
            wall("lapis_brick_wall", () -> ModBlocks.LAPIS_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> LAPIS_ADORNED_BRICKS =
            block("lapis_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.LAPIS)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> LAPIS_ADORNED_BRICK_STAIRS =
            stairs("lapis_adorned_brick_stairs", () -> ModBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> LAPIS_ADORNED_BRICK_SLAB =
            slab("lapis_adorned_brick_slab", () -> ModBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> LAPIS_ADORNED_BRICK_WALL =
            wall("lapis_adorned_brick_wall", () -> ModBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> LAPIS_ADORNED_BRICK_FENCE =
            fence("lapis_adorned_brick_fence", () -> ModBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> LAPIS_ADORNED_BRICK_FENCE_GATE =
            fenceGate("lapis_adorned_brick_fence_gate", () -> ModBlocks.LAPIS_ADORNED_BRICKS.block().get(), ModWoodTypes.NETHER_BRICKS);

    //Redstone

    public static final BlockWithItemRegistryHandle<ModRedstoneStairBlock> REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_stairs", ModRedstoneStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModRedstoneSlabBlock> REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("redstone_slab", ModRedstoneSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModRedstoneWallBlock> REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("redstone_wall", ModRedstoneWallBlock::new);
    public static final BlockWithItemRegistryHandle<ModRedstoneButtonBlock> REDSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("redstone_button", ModRedstoneButtonBlock::new);
    public static final BlockWithItemRegistryHandle<ModRedstonePressurePlateBlock> REDSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("redstone_pressure_plate", ModRedstonePressurePlateBlock::new);

    public static final BlockWithItemRegistryHandle<ModRedstoneBlock> POLISHED_REDSTONE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_block",
                    properties -> new ModRedstoneBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<ModRedstoneBlock> CHISELED_REDSTONE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("chiseled_redstone_block",
                    properties -> new ModRedstoneBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<ModRedstoneStairBlock> POLISHED_REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_stairs",
                    properties -> new ModRedstoneStairBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<ModRedstoneSlabBlock> POLISHED_REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_slab",
                    properties -> new ModRedstoneSlabBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<ModRedstoneWallBlock> POLISHED_REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_wall",
                    properties -> new ModRedstoneWallBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<ModFenceBlock> POLISHED_REDSTONE_FENCE =
            fence("polished_redstone_fence", () -> Blocks.REDSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> POLISHED_REDSTONE_FENCE_GATE =
            fenceGate("polished_redstone_fence_gate", () -> Blocks.REDSTONE_BLOCK, ModWoodTypes.REDSTONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_REDSTONE_BUTTON =
            button("polished_redstone_button", () -> Blocks.REDSTONE_BLOCK, ModBlockSetTypes.REDSTONE, 40);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_REDSTONE_PRESSURE_PLATE =
            pressurePlate("polished_redstone_pressure_plate", () -> Blocks.REDSTONE_BLOCK, ModBlockSetTypes.REDSTONE, 40);

    public static final BlockWithItemRegistryHandle<ModRedstoneBlock> POLISHED_REDSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_bricks",
                    properties -> new ModRedstoneBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<ModRedstoneStairBlock> POLISHED_REDSTONE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_stairs",
                    properties -> new ModRedstoneStairBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<ModRedstoneSlabBlock> POLISHED_REDSTONE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_slab",
                    properties -> new ModRedstoneSlabBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<ModRedstoneWallBlock> POLISHED_REDSTONE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_wall",
                    properties -> new ModRedstoneWallBlock(properties, 3));

    public static final BlockWithItemRegistryHandle<ModBlock> REDSTONE_ADORNED_BRICKS =
            block("redstone_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.FIRE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> REDSTONE_ADORNED_BRICK_STAIRS =
            stairs("redstone_adorned_brick_stairs", () -> ModBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> REDSTONE_ADORNED_BRICK_SLAB =
            slab("redstone_adorned_brick_slab", () -> ModBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> REDSTONE_ADORNED_BRICK_WALL =
            wall("redstone_adorned_brick_wall", () -> ModBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> REDSTONE_ADORNED_BRICK_FENCE =
            fence("redstone_adorned_brick_fence", () -> ModBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> REDSTONE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("redstone_adorned_brick_fence_gate", () -> ModBlocks.REDSTONE_ADORNED_BRICKS.block().get(), ModWoodTypes.NETHER_BRICKS);

    //Coal

    public static final BlockWithItemRegistryHandle<ModStairBlock> COAL_STAIRS =
            stairs("coal_stairs", () -> Blocks.COAL_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COAL_SLAB =
            slab("coal_slab", () -> Blocks.COAL_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> COAL_WALL =
            wall("coal_wall", () -> Blocks.COAL_BLOCK);

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_COAL_BLOCK =
            block("polished_coal_block",
            properties -> new ModBlock(
                    properties
                            .mapColor(MapColor.COLOR_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(5.0F)));
    public static final BlockWithItemRegistryHandle<ModBlock> CHISELED_COAL_BLOCK =
            block("chiseled_coal_block", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_COAL_STAIRS =
            stairs("polished_coal_stairs", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_COAL_SLAB =
            slab("polished_coal_slab", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_COAL_WALL =
            wall("polished_coal_wall", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> POLISHED_COAL_FENCE =
            fence("polished_coal_fence", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> POLISHED_COAL_FENCE_GATE =
            fenceGate("polished_coal_fence_gate", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_COAL_BUTTON =
            button("polished_coal_button", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_COAL_PRESSURE_PLATE =
            pressurePlate("polished_coal_pressure_plate", () -> ModBlocks.POLISHED_COAL_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_COAL_BRICKS =
            block("polished_coal_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(5.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_COAL_BRICK_STAIRS =
            stairs("polished_coal_brick_stairs", () -> ModBlocks.POLISHED_COAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_COAL_BRICK_SLAB =
            slab("polished_coal_brick_slab", () -> ModBlocks.POLISHED_COAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_COAL_BRICK_WALL =
            wall("polished_coal_brick_wall", () -> ModBlocks.POLISHED_COAL_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> COAL_ADORNED_BRICKS =
            block("coal_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> COAL_ADORNED_BRICK_STAIRS =
            stairs("coal_adorned_brick_stairs", () -> ModBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COAL_ADORNED_BRICK_SLAB =
            slab("coal_adorned_brick_slab", () -> ModBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COAL_ADORNED_BRICK_WALL =
            wall("coal_adorned_brick_wall", () -> ModBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> COAL_ADORNED_BRICK_FENCE =
            fence("coal_adorned_brick_fence", () -> ModBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> COAL_ADORNED_BRICK_FENCE_GATE =
            fenceGate("coal_adorned_brick_fence_gate", () -> ModBlocks.COAL_ADORNED_BRICKS.block().get(), ModWoodTypes.NETHER_BRICKS);

    //Malachite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MALACHITE_BLOCK =
            block("malachite_block", properties -> new ModBlock(
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModBlock> CHISELED_MALACHITE_BLOCK =
            block("chiseled_malachite_block", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> MAlACHITE_STAIRS =
            stairs("malachite_stairs", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_SLAB =
            slab("malachite_slab", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_WALL =
            wall("malachite_wall", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModFenceBlock> MALACHITE_FENCE =
            fence("malachite_fence", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModFenceGateBlock> MALACHITE_FENCE_GATE =
            fenceGate("malachite_fence_gate", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModButtonBlock> MALACHITE_BUTTON =
            button("malachite_button", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModPressurePlateBlock> MALACHITE_PRESSURE_PLATE =
            pressurePlate("malachite_pressure_plate", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModDoorBlock> MALACHITE_DOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_door",
            properties -> new ModDoorBlock(
                    ModBlockSetTypes.STONES,
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static BlockWithItemRegistryHandle<ModTrapdoorBlock> MALACHITE_TRAPDOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_trapdoor",
            properties -> new ModTrapdoorBlock(
                    ModBlockSetTypes.STONES,
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));

    public static BlockWithItemRegistryHandle<ModBlock> MALACHITE_BRICKS =
            block("malachite_bricks", () -> ModBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_BRICK_SLAB =
            slab("malachite_brick_slab", () -> ModBlocks.MALACHITE_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> MALACHITE_BRICK_STAIRS =
            stairs("malachite_brick_stairs", () -> ModBlocks.MALACHITE_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_BRICK_WALL =
            wall("malachite_brick_wall", () -> ModBlocks.MALACHITE_BRICKS.block().get());

    public static BlockWithItemRegistryHandle<ModBlock> MALACHITE_ADORNED_BRICKS =
            block("malachite_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_GREEN)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_ADORNED_BRICK_SLAB =
            slab("malachite_adorned_brick_slab", () -> ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> MALACHITE_ADORNED_BRICK_STAIRS =
            stairs("malachite_adorned_brick_stairs", () -> ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_ADORNED_BRICK_WALL =
            wall("malachite_adorned_brick_wall", () -> ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<ModFenceBlock> MALACHITE_ADORNED_BRICK_FENCE =
            fence("malachite_adorned_brick_fence", () -> ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<ModFenceGateBlock> MALACHITE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("malachite_adorned_brick_fence_gate", () -> ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());

    //Bone

    public static final BlockWithItemRegistryHandle<ModStairBlock> BONE_STAIRS =
            stairs("bone_stairs", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BONE_SLAB =
            slab("bone_slab", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BONE_WALL =
            wall("bone_wall", () -> Blocks.BONE_BLOCK);

    public static final BlockWithItemRegistryHandle<ModBlock> BONE_BRICKS =
            block("bone_bricks", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<ModStairBlock> BONE_BRICK_STAIRS =
            stairs("bone_brick_stairs", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BONE_BRICK_SLAB =
            slab("bone_brick_slab", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BONE_BRICK_WALL =
            wall("bone_brick_wall", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> BONE_FENCE =
            fence("bone_fence", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BONE_FENCE_GATE =
            fenceGate("bone_fence_gate", () -> ModBlocks.BONE_BRICKS.block().get(), ModWoodTypes.BONE);

    public static final BlockWithItemRegistryHandle<ModBlock> BONE_MOSAIC =
            block("bone_mosaic", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BONE_MOSAIC_STAIRS =
            stairs("bone_mosaic_stairs", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BONE_MOSAIC_SLAB =
            slab("bone_mosaic_slab", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BONE_MOSAIC_WALL =
            wall("bone_mosaic_wall", () -> ModBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> BONE_MOSAIC_PRESSURE_PLATE =
            pressurePlate("bone_mosaic_pressure_plate", () -> ModBlocks.BONE_BRICKS.block().get(), ModBlockSetTypes.BONE);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> BONE_MOSAIC_BUTTON =
            button("bone_mosaic_button", () -> ModBlocks.BONE_BRICKS.block().get(), ModBlockSetTypes.BONE);

    //Amethyst

    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> AMETHYST_STAIRS =
            Services.REGISTRY.registerBlockWithItem("amethyst_stairs", ModAmethystStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> AMETHYST_SLAB =
            Services.REGISTRY.registerBlockWithItem("amethyst_slab", ModAmethystSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> AMETHYST_WALL =
            Services.REGISTRY.registerBlockWithItem("amethyst_wall", ModAmethystWallBlock::new);

    public static final BlockWithItemRegistryHandle<ModAmethystBlock> POLISHED_AMETHYST_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_block", ModAmethystBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystBlock> CHISELED_AMETHYST_BLOCK =
            Services.REGISTRY.registerBlockWithItem("chiseled_amethyst_block", ModAmethystBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> POLISHED_AMETHYST_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_stairs", ModAmethystStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> POLISHED_AMETHYST_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_slab", ModAmethystSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> POLISHED_AMETHYST_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_wall", ModAmethystWallBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystFenceBlock> POLISHED_AMETHYST_FENCE =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_fence", ModAmethystFenceBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystFenceGateBlock> POLISHED_AMETHYST_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_fence_gate", ModAmethystFenceGateBlock::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_AMETHYST_BUTTON =
            button("polished_amethyst_button", () -> ModBlocks.POLISHED_AMETHYST_BLOCK.block().get(), ModBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_AMETHYST_PRESSURE_PLATE =
            pressurePlate("polished_amethyst_pressure_plate", () -> ModBlocks.POLISHED_AMETHYST_BLOCK.block().get(), ModBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<ModAmethystBlock> POLISHED_AMETHYST_BRICKS =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_bricks", ModAmethystBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> POLISHED_AMETHYST_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_brick_stairs", ModAmethystStairBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> POLISHED_AMETHYST_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_brick_slab", ModAmethystSlabBlock::new);
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> POLISHED_AMETHYST_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_amethyst_brick_wall", ModAmethystWallBlock::new);

    public static final BlockWithItemRegistryHandle<ModBlock> AMETHYST_ADORNED_BRICKS =
            block("amethyst_adorned_bricks",
                    properties -> new ModBlock(
                            properties
                                    .mapColor(MapColor.COLOR_PURPLE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> AMETHYST_ADORNED_BRICK_STAIRS =
            stairs("amethyst_adorned_brick_stairs", () -> ModBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> AMETHYST_ADORNED_BRICK_SLAB =
            slab("amethyst_adorned_brick_slab", () -> ModBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> AMETHYST_ADORNED_BRICK_WALL =
            wall("amethyst_adorned_brick_wall", () -> ModBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> AMETHYST_ADORNED_BRICK_FENCE =
            fence("amethyst_adorned_brick_fence", () -> ModBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> AMETHYST_ADORNED_BRICK_FENCE_GATE =
            fenceGate("amethyst_adorned_brick_fence_gate", () -> ModBlocks.AMETHYST_ADORNED_BRICKS.block().get(), ModWoodTypes.AMETHYST);

    //Raw Iron

    public static final BlockWithItemRegistryHandle<ModStairBlock> RAW_IRON_STAIRS =
            stairs("raw_iron_stairs", () -> Blocks.RAW_IRON_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> RAW_IRON_SLAB =
            slab("raw_iron_slab", () -> Blocks.RAW_IRON_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RAW_IRON_WALL =
            wall("raw_iron_wall", () -> Blocks.RAW_IRON_BLOCK);

    //Raw Copper

    public static final BlockWithItemRegistryHandle<ModStairBlock> RAW_COPPER_STAIRS =
            stairs("raw_copper_stairs", () -> Blocks.RAW_COPPER_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> RAW_COPPER_SLAB =
            slab("raw_copper_slab", () -> Blocks.RAW_COPPER_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RAW_COPPER_WALL =
            wall("raw_copper_wall", () -> Blocks.RAW_COPPER_BLOCK);

    //Raw Gold

    public static final BlockWithItemRegistryHandle<ModStairBlock> RAW_GOLD_STAIRS =
            stairs("raw_gold_stairs", () -> Blocks.RAW_GOLD_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> RAW_GOLD_SLAB =
            slab("raw_gold_slab", () -> Blocks.RAW_GOLD_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RAW_GOLD_WALL =
            wall("raw_gold_wall", () -> Blocks.RAW_GOLD_BLOCK);

    //Packed Ice

    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_ICE_STAIRS =
            stairs("packed_ice_stairs", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_ICE_SLAB =
            slab("packed_ice_slab", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_ICE_WALL =
            wall("packed_ice_wall", () -> Blocks.PACKED_ICE);

    public static final BlockWithItemRegistryHandle<ModBlock> CUT_PACKED_ICE =
            block("cut_packed_ice", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_PACKED_ICE_STAIRS =
            stairs("cut_packed_ice_stairs", () -> ModBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CUT_PACKED_ICE_SLAB =
            slab("cut_packed_ice_slab", () -> ModBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_PACKED_ICE_WALL =
            wall("cut_packed_ice_wall", () -> ModBlocks.CUT_PACKED_ICE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> PACKED_ICE_BRICKS =
            block("packed_ice_bricks", () -> ModBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_ICE_BRICK_STAIRS =
            stairs("packed_ice_brick_stairs", () -> ModBlocks.PACKED_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_ICE_BRICK_SLAB =
            slab("packed_ice_brick_slab", () -> ModBlocks.PACKED_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_ICE_BRICK_WALL =
            wall("packed_ice_brick_wall", () -> ModBlocks.PACKED_ICE_BRICKS.block().get());

    //Blue Ice

    public static final BlockWithItemRegistryHandle<ModStairBlock> BLUE_ICE_STAIRS =
            stairs("blue_ice_stairs", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLUE_ICE_SLAB =
            slab("blue_ice_slab", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLUE_ICE_WALL =
            wall("blue_ice_wall", () -> Blocks.BLUE_ICE);

    public static final BlockWithItemRegistryHandle<ModBlock> CUT_BLUE_ICE =
            block("cut_blue_ice", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_BLUE_ICE_STAIRS =
            stairs("cut_blue_ice_stairs", () -> ModBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CUT_BLUE_ICE_SLAB =
            slab("cut_blue_ice_slab", () -> ModBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_BLUE_ICE_WALL =
            wall("cut_blue_ice_wall", () -> ModBlocks.CUT_BLUE_ICE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> BLUE_ICE_BRICKS =
            block("blue_ice_bricks", () -> ModBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> BLUE_ICE_BRICK_STAIRS =
            stairs("blue_ice_brick_stairs", () -> ModBlocks.BLUE_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLUE_ICE_BRICK_SLAB =
            slab("blue_ice_brick_slab", () -> ModBlocks.BLUE_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLUE_ICE_BRICK_WALL =
            wall("blue_ice_brick_wall", () -> ModBlocks.BLUE_ICE_BRICKS.block().get());

    //Snow

    public static final BlockWithItemRegistryHandle<ModStairBlock> SNOW_STAIRS =
            stairs("snow_stairs", () -> Blocks.SNOW_BLOCK);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SNOW_SLAB =
            slab("snow_slab", () -> Blocks.SNOW_BLOCK);
    public static final BlockWithItemRegistryHandle<ModWallBlock> SNOW_WALL =
            wall("snow_wall", () -> Blocks.SNOW_BLOCK);

    public static final BlockWithItemRegistryHandle<ModBlock> PACKED_SNOW =
            block("packed_snow", properties -> new ModBlock(
                    properties
                            .mapColor(MapColor.SNOW)
                            .requiresCorrectToolForDrops()
                            .strength(0.8F)
                            .sound(SoundType.SNOW)));
    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_SNOW_STAIRS =
            stairs("packed_snow_stairs", () -> ModBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_SNOW_SLAB =
            slab("packed_snow_slab", () -> ModBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_SNOW_WALL =
            wall("packed_snow_wall", () -> ModBlocks.PACKED_SNOW.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> CUT_PACKED_SNOW =
            block("cut_packed_snow", () -> ModBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_PACKED_SNOW_STAIRS =
            stairs("cut_packed_snow_stairs", () -> ModBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CUT_PACKED_SNOW_SLAB =
            slab("cut_packed_snow_slab", () -> ModBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_PACKED_SNOW_WALL =
            wall("cut_packed_snow_wall", () -> ModBlocks.CUT_PACKED_SNOW.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> PACKED_SNOW_BRICKS =
            block("packed_snow_bricks", () -> ModBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_SNOW_BRICK_STAIRS =
            stairs("packed_snow_brick_stairs", () -> ModBlocks.PACKED_SNOW_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_SNOW_BRICK_SLAB =
            slab("packed_snow_brick_slab", () -> ModBlocks.PACKED_SNOW_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_SNOW_BRICK_WALL =
            wall("packed_snow_brick_wall", () -> ModBlocks.PACKED_SNOW_BRICKS.block().get());

    //Ore Variants:
        //Coal:

    public static IntProvider coalProvider = UniformInt.of(0, 2);
    public static float coalStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_COAL_ORE =
            ores("tuff_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_COAL_ORE =
            ores("granite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_COAL_ORE =
            ores("diorite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_COAL_ORE =
            ores("andesite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_COAL_ORE =
            ores("dripstone_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_COAL_ORE =
            ores("calcite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_COAL_ORE =
            ores("basalt_coal_ore", coalProvider, coalStrength);

    //Iron:

    public static IntProvider ironProvider = ConstantInt.of(0);
    public static float ironStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_IRON_ORE =
            ores("tuff_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_IRON_ORE =
            ores("granite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_IRON_ORE =
            ores("diorite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_IRON_ORE =
            ores("andesite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_IRON_ORE =
            ores("dripstone_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_IRON_ORE =
            ores("calcite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_IRON_ORE =
            ores("basalt_iron_ore", ironProvider, ironStrength);

    //Copper:

    public static IntProvider copperProvider = ConstantInt.of(0);
    public static float copperStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_COPPER_ORE =
            ores("tuff_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_COPPER_ORE =
            ores("granite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_COPPER_ORE =
            ores("diorite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_COPPER_ORE =
            ores("andesite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_COPPER_ORE =
            ores("dripstone_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_COPPER_ORE =
            ores("calcite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_COPPER_ORE =
            ores("basalt_copper_ore", copperProvider, copperStrength);

    //Gold:

    public static IntProvider goldProvider = ConstantInt.of(0);
    public static float goldStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_GOLD_ORE =
            ores("tuff_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_GOLD_ORE =
            ores("granite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_GOLD_ORE =
            ores("diorite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_GOLD_ORE =
            ores("andesite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_GOLD_ORE =
            ores("dripstone_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_GOLD_ORE =
            ores("calcite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_GOLD_ORE =
            ores("basalt_gold_ore", goldProvider, goldStrength);

    //Redstone:

    public static IntProvider redstoneProvider = UniformInt.of(1, 5);
    public static float redstoneStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> TUFF_REDSTONE_ORE =
            redstoneOres("tuff_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> GRANITE_REDSTONE_ORE =
            redstoneOres("granite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> DIORITE_REDSTONE_ORE =
            redstoneOres("diorite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> ANDESITE_REDSTONE_ORE =
            redstoneOres("andesite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> DRIPSTONE_REDSTONE_ORE =
            redstoneOres("dripstone_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> CALCITE_REDSTONE_ORE =
            redstoneOres("calcite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> BASALT_REDSTONE_ORE =
            redstoneOres("basalt_redstone_ore", redstoneProvider, redstoneStrength);

    //Emerald:

    public static IntProvider emeraldProvider = UniformInt.of(3, 7);
    public static float emeraldStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_EMERALD_ORE =
            ores("tuff_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_EMERALD_ORE =
            ores("granite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_EMERALD_ORE =
            ores("diorite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_EMERALD_ORE =
            ores("andesite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_EMERALD_ORE =
            ores("dripstone_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_EMERALD_ORE =
            ores("calcite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_EMERALD_ORE =
            ores("basalt_emerald_ore", emeraldProvider, emeraldStrength);

    //Lapis:

    public static IntProvider lapisProvider = UniformInt.of(2, 5);
    public static float lapisStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_LAPIS_ORE =
            ores("tuff_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_LAPIS_ORE =
            ores("granite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_LAPIS_ORE =
            ores("diorite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_LAPIS_ORE =
            ores("andesite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_LAPIS_ORE =
            ores("dripstone_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_LAPIS_ORE =
            ores("calcite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_LAPIS_ORE =
            ores("basalt_lapis_ore", lapisProvider, lapisStrength);

    //Diamond:

    public static IntProvider diamondProvider = UniformInt.of(3, 7);
    public static float diamondStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_DIAMOND_ORE =
            ores("tuff_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_DIAMOND_ORE =
            ores("granite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_DIAMOND_ORE =
            ores("diorite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_DIAMOND_ORE =
            ores("andesite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_DIAMOND_ORE =
            ores("dripstone_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_DIAMOND_ORE =
            ores("calcite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_DIAMOND_ORE =
            ores("basalt_diamond_ore", diamondProvider, diamondStrength);

    //Malachite:

    public static IntProvider malachiteProvider = UniformInt.of(0, 3);
    public static float malachiteStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> MALACHITE_ORE =
            ores("malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DEEPSLATE_MALACHITE_ORE =
            ores("deepslate_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> TUFF_MALACHITE_ORE =
            ores("tuff_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> GRANITE_MALACHITE_ORE =
            ores("granite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DIORITE_MALACHITE_ORE =
            ores("diorite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ANDESITE_MALACHITE_ORE =
            ores("andesite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> DRIPSTONE_MALACHITE_ORE =
            ores("dripstone_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CALCITE_MALACHITE_ORE =
            ores("calcite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> BASALT_MALACHITE_ORE =
            ores("basalt_malachite_ore", malachiteProvider, malachiteStrength);


    //Colored Blocks:
    //Wool:

    public static BlockWithItemRegistryHandle<ModStairBlock> WHITE_WOOL_STAIRS =
            stairs("white_wool_stairs", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_GRAY_WOOL_STAIRS =
            stairs("light_gray_wool_stairs", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> GRAY_WOOL_STAIRS =
            stairs("gray_wool_stairs", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> BLACK_WOOL_STAIRS =
            stairs("black_wool_stairs", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> BROWN_WOOL_STAIRS =
            stairs("brown_wool_stairs", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> RED_WOOL_STAIRS =
            stairs("red_wool_stairs", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> ORANGE_WOOL_STAIRS =
            stairs("orange_wool_stairs", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> YELLOW_WOOL_STAIRS =
            stairs("yellow_wool_stairs", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIME_WOOL_STAIRS =
            stairs("lime_wool_stairs", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> GREEN_WOOL_STAIRS =
            stairs("green_wool_stairs", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> CYAN_WOOL_STAIRS =
            stairs("cyan_wool_stairs", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_BLUE_WOOL_STAIRS =
            stairs("light_blue_wool_stairs", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> BLUE_WOOL_STAIRS =
            stairs("blue_wool_stairs", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> PURPLE_WOOL_STAIRS =
            stairs("purple_wool_stairs", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> MAGENTA_WOOL_STAIRS =
            stairs("magenta_wool_stairs", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<ModStairBlock> PINK_WOOL_STAIRS =
            stairs("pink_wool_stairs", () -> Blocks.PINK_WOOL);

    public static BlockWithItemRegistryHandle<ModSlabBlock> WHITE_WOOL_SLAB =
            slab("white_wool_slab", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_GRAY_WOOL_SLAB =
            slab("light_gray_wool_slab", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> GRAY_WOOL_SLAB =
            slab("gray_wool_slab", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLACK_WOOL_SLAB =
            slab("black_wool_slab", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BROWN_WOOL_SLAB =
            slab("brown_wool_slab", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> RED_WOOL_SLAB =
            slab("red_wool_slab", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> ORANGE_WOOL_SLAB =
            slab("orange_wool_slab", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> YELLOW_WOOL_SLAB =
            slab("yellow_wool_slab", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIME_WOOL_SLAB =
            slab("lime_wool_slab", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> GREEN_WOOL_SLAB =
            slab("green_wool_slab", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> CYAN_WOOL_SLAB =
            slab("cyan_wool_slab", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_BLUE_WOOL_SLAB =
            slab("light_blue_wool_slab", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLUE_WOOL_SLAB =
            slab("blue_wool_slab", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> PURPLE_WOOL_SLAB =
            slab("purple_wool_slab", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> MAGENTA_WOOL_SLAB =
            slab("magenta_wool_slab", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<ModSlabBlock> PINK_WOOL_SLAB =
            slab("pink_wool_slab", () -> Blocks.PINK_WOOL);

    //Concrete:

    public static BlockWithItemRegistryHandle<ModStairBlock> WHITE_CONCRETE_STAIRS =
            stairs("white_concrete_stairs", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_GRAY_CONCRETE_STAIRS =
            stairs("light_gray_concrete_stairs", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> GRAY_CONCRETE_STAIRS =
            stairs("gray_concrete_stairs", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> BLACK_CONCRETE_STAIRS =
            stairs("black_concrete_stairs", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> BROWN_CONCRETE_STAIRS =
            stairs("brown_concrete_stairs", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> RED_CONCRETE_STAIRS =
            stairs("red_concrete_stairs", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> ORANGE_CONCRETE_STAIRS =
            stairs("orange_concrete_stairs", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> YELLOW_CONCRETE_STAIRS =
            stairs("yellow_concrete_stairs", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIME_CONCRETE_STAIRS =
            stairs("lime_concrete_stairs", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> GREEN_CONCRETE_STAIRS =
            stairs("green_concrete_stairs", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> CYAN_CONCRETE_STAIRS =
            stairs("cyan_concrete_stairs", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_BLUE_CONCRETE_STAIRS =
            stairs("light_blue_concrete_stairs", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> BLUE_CONCRETE_STAIRS =
            stairs("blue_concrete_stairs", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> PURPLE_CONCRETE_STAIRS =
            stairs("purple_concrete_stairs", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> MAGENTA_CONCRETE_STAIRS =
            stairs("magenta_concrete_stairs", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<ModStairBlock> PINK_CONCRETE_STAIRS =
            stairs("pink_concrete_stairs", () -> Blocks.PINK_CONCRETE);

    public static BlockWithItemRegistryHandle<ModSlabBlock> WHITE_CONCRETE_SLAB =
            slab("white_concrete_slab", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_GRAY_CONCRETE_SLAB =
            slab("light_gray_concrete_slab", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> GRAY_CONCRETE_SLAB =
            slab("gray_concrete_slab", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLACK_CONCRETE_SLAB =
            slab("black_concrete_slab", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BROWN_CONCRETE_SLAB =
            slab("brown_concrete_slab", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> RED_CONCRETE_SLAB =
            slab("red_concrete_slab", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> ORANGE_CONCRETE_SLAB =
            slab("orange_concrete_slab", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> YELLOW_CONCRETE_SLAB =
            slab("yellow_concrete_slab", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIME_CONCRETE_SLAB =
            slab("lime_concrete_slab", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> GREEN_CONCRETE_SLAB =
            slab("green_concrete_slab", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> CYAN_CONCRETE_SLAB =
            slab("cyan_concrete_slab", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_BLUE_CONCRETE_SLAB =
            slab("light_blue_concrete_slab", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLUE_CONCRETE_SLAB =
            slab("blue_concrete_slab", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> PURPLE_CONCRETE_SLAB =
            slab("purple_concrete_slab", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> MAGENTA_CONCRETE_SLAB =
            slab("magenta_concrete_slab", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<ModSlabBlock> PINK_CONCRETE_SLAB =
            slab("pink_concrete_slab", () -> Blocks.PINK_CONCRETE);

    public static BlockWithItemRegistryHandle<ModWallBlock> WHITE_CONCRETE_WALL =
            wall("white_concrete_wall", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> LIGHT_GRAY_CONCRETE_WALL =
            wall("light_gray_concrete_wall", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> GRAY_CONCRETE_WALL =
            wall("gray_concrete_wall", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> BLACK_CONCRETE_WALL =
            wall("black_concrete_wall", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> BROWN_CONCRETE_WALL =
            wall("brown_concrete_wall", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> RED_CONCRETE_WALL =
            wall("red_concrete_wall", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> ORANGE_CONCRETE_WALL =
            wall("orange_concrete_wall", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> YELLOW_CONCRETE_WALL =
            wall("yellow_concrete_wall", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> LIME_CONCRETE_WALL =
            wall("lime_concrete_wall", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> GREEN_CONCRETE_WALL =
            wall("green_concrete_wall", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> CYAN_CONCRETE_WALL =
            wall("cyan_concrete_wall", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> LIGHT_BLUE_CONCRETE_WALL =
            wall("light_blue_concrete_wall", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> BLUE_CONCRETE_WALL =
            wall("blue_concrete_wall", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> PURPLE_CONCRETE_WALL =
            wall("purple_concrete_wall", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> MAGENTA_CONCRETE_WALL =
            wall("magenta_concrete_wall", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<ModWallBlock> PINK_CONCRETE_WALL =
            wall("pink_concrete_wall", () -> Blocks.PINK_CONCRETE);

    //Terracotta:

    public static BlockWithItemRegistryHandle<ModStairBlock> TERRACOTTA_STAIRS =
            stairs("terracotta_stairs", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> WHITE_TERRACOTTA_STAIRS =
            stairs("white_terracotta_stairs", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_GRAY_TERRACOTTA_STAIRS =
            stairs("light_gray_terracotta_stairs", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> GRAY_TERRACOTTA_STAIRS =
            stairs("gray_terracotta_stairs", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> BLACK_TERRACOTTA_STAIRS =
            stairs("black_terracotta_stairs", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> BROWN_TERRACOTTA_STAIRS =
            stairs("brown_terracotta_stairs", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> RED_TERRACOTTA_STAIRS =
            stairs("red_terracotta_stairs", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> ORANGE_TERRACOTTA_STAIRS =
            stairs("orange_terracotta_stairs", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> YELLOW_TERRACOTTA_STAIRS =
            stairs("yellow_terracotta_stairs", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIME_TERRACOTTA_STAIRS =
            stairs("lime_terracotta_stairs", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> GREEN_TERRACOTTA_STAIRS =
            stairs("green_terracotta_stairs", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> CYAN_TERRACOTTA_STAIRS =
            stairs("cyan_terracotta_stairs", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_BLUE_TERRACOTTA_STAIRS =
            stairs("light_blue_terracotta_stairs", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> BLUE_TERRACOTTA_STAIRS =
            stairs("blue_terracotta_stairs", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> PURPLE_TERRACOTTA_STAIRS =
            stairs("purple_terracotta_stairs", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> MAGENTA_TERRACOTTA_STAIRS =
            stairs("magenta_terracotta_stairs", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModStairBlock> PINK_TERRACOTTA_STAIRS =
            stairs("pink_terracotta_stairs", () -> Blocks.PINK_TERRACOTTA);

    public static BlockWithItemRegistryHandle<ModSlabBlock> TERRACOTTA_SLAB =
            slab("terracotta_slab", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> WHITE_TERRACOTTA_SLAB =
            slab("white_terracotta_slab", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_GRAY_TERRACOTTA_SLAB =
            slab("light_gray_terracotta_slab", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> GRAY_TERRACOTTA_SLAB =
            slab("gray_terracotta_slab", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLACK_TERRACOTTA_SLAB =
            slab("black_terracotta_slab", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BROWN_TERRACOTTA_SLAB =
            slab("brown_terracotta_slab", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> RED_TERRACOTTA_SLAB =
            slab("red_terracotta_slab", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> ORANGE_TERRACOTTA_SLAB =
            slab("orange_terracotta_slab", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> YELLOW_TERRACOTTA_SLAB =
            slab("yellow_terracotta_slab", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIME_TERRACOTTA_SLAB =
            slab("lime_terracotta_slab", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> GREEN_TERRACOTTA_SLAB =
            slab("green_terracotta_slab", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> CYAN_TERRACOTTA_SLAB =
            slab("cyan_terracotta_slab", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_BLUE_TERRACOTTA_SLAB =
            slab("light_blue_terracotta_slab", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLUE_TERRACOTTA_SLAB =
            slab("blue_terracotta_slab", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> PURPLE_TERRACOTTA_SLAB =
            slab("purple_terracotta_slab", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> MAGENTA_TERRACOTTA_SLAB =
            slab("magenta_terracotta_slab", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModSlabBlock> PINK_TERRACOTTA_SLAB =
            slab("pink_terracotta_slab", () -> Blocks.PINK_TERRACOTTA);

    public static BlockWithItemRegistryHandle<ModWallBlock> TERRACOTTA_WALL =
            wall("terracotta_wall", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> WHITE_TERRACOTTA_WALL =
            wall("white_terracotta_wall", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> LIGHT_GRAY_TERRACOTTA_WALL =
            wall("light_gray_terracotta_wall", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> GRAY_TERRACOTTA_WALL =
            wall("gray_terracotta_wall", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> BLACK_TERRACOTTA_WALL =
            wall("black_terracotta_wall", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> BROWN_TERRACOTTA_WALL =
            wall("brown_terracotta_wall", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> RED_TERRACOTTA_WALL =
            wall("red_terracotta_wall", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> ORANGE_TERRACOTTA_WALL =
            wall("orange_terracotta_wall", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> YELLOW_TERRACOTTA_WALL =
            wall("yellow_terracotta_wall", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> LIME_TERRACOTTA_WALL =
            wall("lime_terracotta_wall", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> GREEN_TERRACOTTA_WALL =
            wall("green_terracotta_wall", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> CYAN_TERRACOTTA_WALL =
            wall("cyan_terracotta_wall", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> LIGHT_BLUE_TERRACOTTA_WALL =
            wall("light_blue_terracotta_wall", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> BLUE_TERRACOTTA_WALL =
            wall("blue_terracotta_wall", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> PURPLE_TERRACOTTA_WALL =
            wall("purple_terracotta_wall", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> MAGENTA_TERRACOTTA_WALL =
            wall("magenta_terracotta_wall", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<ModWallBlock> PINK_TERRACOTTA_WALL =
            wall("pink_terracotta_wall", () -> Blocks.PINK_TERRACOTTA);

    //Horizontal Panes:

    public static BlockWithItemRegistryHandle<HorizontalPane> HORIZONTAL_GLASS_PANE =
            horizontalPane("horizontal_glass_pane", () -> Blocks.GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> WHITE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("white_horizontal_glass_pane", () -> Blocks.WHITE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> LIGHT_GRAY_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("light_gray_horizontal_glass_pane", () -> Blocks.LIGHT_GRAY_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> GRAY_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("gray_horizontal_glass_pane", () -> Blocks.GRAY_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> BLACK_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("black_horizontal_glass_pane", () -> Blocks.BLACK_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> BROWN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("brown_horizontal_glass_pane", () -> Blocks.BROWN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> RED_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("red_horizontal_glass_pane", () -> Blocks.RED_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> ORANGE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("orange_horizontal_glass_pane", () -> Blocks.ORANGE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> YELLOW_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("yellow_horizontal_glass_pane", () -> Blocks.YELLOW_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> LIME_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("lime_horizontal_glass_pane", () -> Blocks.LIME_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> GREEN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("green_horizontal_glass_pane", () -> Blocks.GREEN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> CYAN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("cyan_horizontal_glass_pane", () -> Blocks.CYAN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> LIGHT_BLUE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("light_blue_horizontal_glass_pane", () -> Blocks.LIGHT_BLUE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> BLUE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("blue_horizontal_glass_pane", () -> Blocks.BLUE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> PURPLE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("purple_horizontal_glass_pane", () -> Blocks.PURPLE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> MAGENTA_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("magenta_horizontal_glass_pane", () -> Blocks.MAGENTA_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<StainedHorizontalPane> PINK_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("pink_horizontal_glass_pane", () -> Blocks.PINK_STAINED_GLASS);

    //Colored Lamps:

    public static BlockWithItemRegistryHandle<ModBlock> WHITE_LAMP =
            coloredLamp("white_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> LIGHT_GRAY_LAMP =
            coloredLamp("light_gray_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> GRAY_LAMP =
            coloredLamp("gray_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> BLACK_LAMP =
            coloredLamp("black_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> BROWN_LAMP =
            coloredLamp("brown_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> RED_LAMP =
            coloredLamp("red_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> ORANGE_LAMP =
            coloredLamp("orange_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> YELLOW_LAMP =
            coloredLamp("yellow_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> LIME_LAMP =
            coloredLamp("lime_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> GREEN_LAMP =
            coloredLamp("green_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> CYAN_LAMP =
            coloredLamp("cyan_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> LIGHT_BLUE_LAMP =
            coloredLamp("light_blue_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> BLUE_LAMP =
            coloredLamp("blue_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> PURPLE_LAMP =
            coloredLamp("purple_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> MAGENTA_LAMP =
            coloredLamp("magenta_lamp");
    public static BlockWithItemRegistryHandle<ModBlock> PINK_LAMP =
            coloredLamp("pink_lamp");

    public static BlockWithItemRegistryHandle<ModStairBlock> REDSTONE_LAMP_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_lamp_stairs",
                    properties -> new ModStairBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                                    .lightLevel((statex) -> 15)
                                    .strength(0.3F)
                                    .sound(SoundType.GLASS)));

    public static BlockWithItemRegistryHandle<ModStairBlock> WHITE_LAMP_STAIRS =
            stairs("white_lamp_stairs", () -> ModBlocks.WHITE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_GRAY_LAMP_STAIRS =
            stairs("light_gray_lamp_stairs", () -> ModBlocks.LIGHT_GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> GRAY_LAMP_STAIRS =
            stairs("gray_lamp_stairs", () -> ModBlocks.GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> BLACK_LAMP_STAIRS =
            stairs("black_lamp_stairs", () -> ModBlocks.BLACK_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> BROWN_LAMP_STAIRS =
            stairs("brown_lamp_stairs", () -> ModBlocks.BROWN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> RED_LAMP_STAIRS =
            stairs("red_lamp_stairs", () -> ModBlocks.RED_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> ORANGE_LAMP_STAIRS =
            stairs("orange_lamp_stairs", () -> ModBlocks.ORANGE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> YELLOW_LAMP_STAIRS =
            stairs("yellow_lamp_stairs", () -> ModBlocks.YELLOW_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> LIME_LAMP_STAIRS =
            stairs("lime_lamp_stairs", () -> ModBlocks.LIME_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> GREEN_LAMP_STAIRS =
            stairs("green_lamp_stairs", () -> ModBlocks.GREEN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> CYAN_LAMP_STAIRS =
            stairs("cyan_lamp_stairs", () -> ModBlocks.CYAN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> LIGHT_BLUE_LAMP_STAIRS =
            stairs("light_blue_lamp_stairs", () -> ModBlocks.LIGHT_BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> BLUE_LAMP_STAIRS =
            stairs("blue_lamp_stairs", () -> ModBlocks.BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> PURPLE_LAMP_STAIRS =
            stairs("purple_lamp_stairs", () -> ModBlocks.PURPLE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> MAGENTA_LAMP_STAIRS =
            stairs("magenta_lamp_stairs", () -> ModBlocks.MAGENTA_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModStairBlock> PINK_LAMP_STAIRS =
            stairs("pink_lamp_stairs", () -> ModBlocks.PINK_LAMP.block().get());

    public static BlockWithItemRegistryHandle<ModSlabBlock> REDSTONE_LAMP_SLAB =
            slab("redstone_lamp_slab", () -> ModBlocks.REDSTONE_LAMP_STAIRS.block().get());

    public static BlockWithItemRegistryHandle<ModSlabBlock> WHITE_LAMP_SLAB =
            slab("white_lamp_slab", () -> ModBlocks.WHITE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_GRAY_LAMP_SLAB =
            slab("light_gray_lamp_slab", () -> ModBlocks.LIGHT_GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> GRAY_LAMP_SLAB =
            slab("gray_lamp_slab", () -> ModBlocks.GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLACK_LAMP_SLAB =
            slab("black_lamp_slab", () -> ModBlocks.BLACK_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> BROWN_LAMP_SLAB =
            slab("brown_lamp_slab", () -> ModBlocks.BROWN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> RED_LAMP_SLAB =
            slab("red_lamp_slab", () -> ModBlocks.RED_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> ORANGE_LAMP_SLAB =
            slab("orange_lamp_slab", () -> ModBlocks.ORANGE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> YELLOW_LAMP_SLAB =
            slab("yellow_lamp_slab", () -> ModBlocks.YELLOW_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIME_LAMP_SLAB =
            slab("lime_lamp_slab", () -> ModBlocks.LIME_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> GREEN_LAMP_SLAB =
            slab("green_lamp_slab", () -> ModBlocks.GREEN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> CYAN_LAMP_SLAB =
            slab("cyan_lamp_slab", () -> ModBlocks.CYAN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> LIGHT_BLUE_LAMP_SLAB =
            slab("light_blue_lamp_slab", () -> ModBlocks.LIGHT_BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> BLUE_LAMP_SLAB =
            slab("blue_lamp_slab", () -> ModBlocks.BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> PURPLE_LAMP_SLAB =
            slab("purple_lamp_slab", () -> ModBlocks.PURPLE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> MAGENTA_LAMP_SLAB =
            slab("magenta_lamp_slab", () -> ModBlocks.MAGENTA_LAMP.block().get());
    public static BlockWithItemRegistryHandle<ModSlabBlock> PINK_LAMP_SLAB =
            slab("pink_lamp_slab", () -> ModBlocks.PINK_LAMP.block().get());
}