package winterstern.stonewall.init.registry.compat.RegionsUnexplored;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.IntProvider;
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
import winterstern.stonewall.init.block.cryingObsidian.SWCryingObsidianSlabBlock;
import winterstern.stonewall.init.block.cryingObsidian.SWCryingObsidianStairBlock;
import winterstern.stonewall.init.block.cryingObsidian.SWCryingObsidianWallBlock;
import winterstern.stonewall.init.block.redstone.SWRedstoneOreBlock;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.various.SWBlockSetTypes;
import winterstern.stonewall.init.various.SWWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

public final class SWCompatRUBlocks {
    private SWCompatRUBlocks() {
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

    static BlockWithItemRegistryHandle<SWExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
        //Gives ores different properties depending on their source material
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("chalk")) {
            soundType = SoundType.TUFF;
            mapColor = MapColor.STONE;
            destroyTime = strength * 0.8F;
            explosionResistance = strength;
        } else if (name.contains("argillite")) {
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_ORANGE;
            destroyTime = strength;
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
        if (name.contains("chalk")) {
            soundType = SoundType.TUFF;
            mapColor = MapColor.STONE;
            destroyTime = strength * 0.8F;
            explosionResistance = strength;
        } else if (name.contains("argillite")) {
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_ORANGE;
            destroyTime = strength;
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
    //Chalk

    public static final BlockWithItemRegistryHandle<SWWallBlock> CHALK_WALL =
            wall("chalk_wall",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
                    );

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_CHALK =
            block("cobbled_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_CHALK_STAIRS =
            stairs("cobbled_chalk_stairs", () -> SWCompatRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_CHALK_SLAB =
            slab("cobbled_chalk_slab", () -> SWCompatRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_CHALK_WALL =
            wall("cobbled_chalk_wall", () -> SWCompatRUBlocks.COBBLED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_CHALK_WALL =
            wall("polished_chalk_wall",
                    BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF)
                    .strength(0.5F)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_CHALK_BUTTON =
            button("polished_chalk_button",
                    BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF)
                    .strength(0.5F)
                    .requiresCorrectToolForDrops(),
                    SWBlockSetTypes.TUFF);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_CHALK_PRESSURE_PLATE =
            pressurePlate("polished_chalk_pressure_plate",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops(),
                    SWBlockSetTypes.TUFF);

    public static final BlockWithItemRegistryHandle<SWWallBlock> CHALK_BRICK_WALL =
            wall("chalk_brick_wall",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );

    public static final BlockWithItemRegistryHandle<SWBlock> CHALK_TILES =
            block("chalk_tiles",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> CHALK_TILE_STAIRS =
            stairs("chalk_tile_stairs", () -> SWCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CHALK_TILE_SLAB =
            slab("chalk_tile_slab", () -> SWCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CHALK_TILE_WALL =
            wall("chalk_tile_wall", () -> SWCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> CHALK_TILE_FENCE =
            fence("chalk_tile_fence", () -> SWCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> CHALK_TILE_FENCE_GATE =
            fenceGate("chalk_tile_fence_gate", () -> SWCompatRUBlocks.CHALK_TILES.block().get(), SWWoodTypes.TUFF);

    //Mossy Chalk Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CHALK =
            block("mossy_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CHALK_STAIRS =
            stairs("mossy_chalk_stairs", () -> SWCompatRUBlocks.MOSSY_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CHALK_SLAB =
            slab("mossy_chalk_slab", () -> SWCompatRUBlocks.MOSSY_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CHALK_WALL =
            wall("mossy_chalk_wall", () -> SWCompatRUBlocks.MOSSY_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_CHALK =
            block("mossy_cobbled_chalk", () -> SWCompatRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_CHALK_STAIRS =
            stairs("mossy_cobbled_chalk_stairs", () -> SWCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_CHALK_SLAB =
            slab("mossy_cobbled_chalk_slab", () -> SWCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_CHALK_WALL =
            wall("mossy_cobbled_chalk_wall", () -> SWCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_CHALK =
            block("mossy_polished_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_CHALK_STAIRS =
            stairs("mossy_polished_chalk_stairs", () -> SWCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_CHALK_SLAB =
            slab("mossy_polished_chalk_slab", () -> SWCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_CHALK_WALL =
            wall("mossy_polished_chalk_wall", () -> SWCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CHALK_BRICKS =
            block("mossy_chalk_bricks",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CHALK_BRICK_STAIRS =
            stairs("mossy_chalk_brick_stairs", () -> SWCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CHALK_BRICK_SLAB =
            slab("mossy_chalk_brick_slab", () -> SWCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CHALK_BRICK_WALL =
            wall("mossy_chalk_brick_wall", () -> SWCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWRotatedPillarBlock> MOSSY_CHALK_PILLAR =
            Services.REGISTRY.registerBlockWithItem("mossy_chalk_pillar", properties ->
                    new SWRotatedPillarBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.TUFF)
                                    .strength(0.5F)
                                    .requiresCorrectToolForDrops()
                                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "mossy_chalk_pillar")))
                    )
            );

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_CHALK_TILES =
            block("mossy_chalk_tiles", () -> SWCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_CHALK_TILE_STAIRS =
            stairs("mossy_chalk_tile_stairs", () -> SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_CHALK_TILE_SLAB =
            slab("mossy_chalk_tile_slab", () -> SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_CHALK_TILE_WALL =
            wall("mossy_chalk_tile_wall", () -> SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_CHALK_TILE_FENCE =
            fence("mossy_chalk_tile_fence", () -> SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_CHALK_TILE_FENCE_GATE =
            fenceGate("mossy_chalk_tile_fence_gate", () -> SWCompatRUBlocks.MOSSY_CHALK_TILES.block().get(), SWWoodTypes.TUFF);

    //Argilite

    public static final BlockWithItemRegistryHandle<SWStairBlock> ARGILLITE_STAIRS =
            stairs("argillite_stairs",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ARGILLITE_SLAB =
            slab("argillite_slab",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<SWWallBlock> ARGILLITE_WALL =
            wall("argillite_wall",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );

    public static final BlockWithItemRegistryHandle<SWBlock> COBBLED_ARGILLITE =
            block("cobbled_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBBLED_ARGILLITE_STAIRS =
            stairs("cobbled_argillite_stairs", () -> SWCompatRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBBLED_ARGILLITE_SLAB =
            slab("cobbled_argillite_slab", () -> SWCompatRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBBLED_ARGILLITE_WALL =
            wall("cobbled_argillite_wall", () -> SWCompatRUBlocks.COBBLED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_ARGILLITE =
            block("polished_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_ARGILLITE_STAIRS =
            stairs("polished_argillite_stairs", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_ARGILLITE_SLAB =
            slab("polished_argillite_slab", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_ARGILLITE_WALL =
            wall("polished_argillite_wall", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_ARGILLITE_BUTTON =
            button("polished_argillite_button", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get(), SWBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_ARGILLITE_PRESSURE_PLATE =
            pressurePlate("polished_argillite_pressure_plate", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get(), SWBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<SWBlock> ARGILLITE_BRICKS =
            block("argillite_bricks", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> ARGILLITE_BRICK_STAIRS =
            stairs("argillite_brick_stairs", () -> SWCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ARGILLITE_BRICK_SLAB =
            slab("argillite_brick_slab", () -> SWCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ARGILLITE_BRICK_WALL =
            wall("argillite_brick_wall", () -> SWCompatRUBlocks.ARGILLITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> ARGILLITE_TILES =
            block("argillite_tiles", () -> SWCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> ARGILLITE_TILE_STAIRS =
            stairs("argillite_tile_stairs", () -> SWCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> ARGILLITE_TILE_SLAB =
            slab("argillite_tile_slab", () -> SWCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> ARGILLITE_TILE_WALL =
            wall("argillite_tile_wall", () -> SWCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> ARGILLITE_TILE_FENCE =
            fence("argillite_tile_fence", () -> SWCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> ARGILLITE_TILE_FENCE_GATE =
            fenceGate("argillite_tile_fence_gate", () -> SWCompatRUBlocks.ARGILLITE_TILES.block().get(), SWWoodTypes.CALCITE);

    //Mossy Argilite Blocks

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_ARGILLITE =
            block("mossy_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_ARGILLITE_STAIRS =
            stairs("mossy_argillite_stairs", () -> SWCompatRUBlocks.MOSSY_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_ARGILLITE_SLAB =
            slab("mossy_argillite_slab", () -> SWCompatRUBlocks.MOSSY_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_ARGILLITE_WALL =
            wall("mossy_argillite_wall", () -> SWCompatRUBlocks.MOSSY_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_COBBLED_ARGILLITE =
            block("mossy_cobbled_argillite", () -> SWCompatRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_COBBLED_ARGILLITE_STAIRS =
            stairs("mossy_cobbled_argillite_stairs", () -> SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_COBBLED_ARGILLITE_SLAB =
            slab("mossy_cobbled_argillite_slab", () -> SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_COBBLED_ARGILLITE_WALL =
            wall("mossy_cobbled_argillite_wall", () -> SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_POLISHED_ARGILLITE =
            block("mossy_polished_argillite", () -> SWCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_POLISHED_ARGILLITE_STAIRS =
            stairs("mossy_polished_argillite_stairs", () -> SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_POLISHED_ARGILLITE_SLAB =
            slab("mossy_polished_argillite_slab", () -> SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_POLISHED_ARGILLITE_WALL =
            wall("mossy_polished_argillite_wall", () -> SWCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_ARGILLITE_BRICKS =
            block("mossy_argillite_bricks", () -> SWCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_ARGILLITE_BRICK_STAIRS =
            stairs("mossy_argillite_brick_stairs", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_ARGILLITE_BRICK_SLAB =
            slab("mossy_argillite_brick_slab", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_ARGILLITE_BRICK_WALL =
            wall("mossy_argillite_brick_wall", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> MOSSY_ARGILLITE_TILES =
            block("mossy_argillite_tiles", () -> SWCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> MOSSY_ARGILLITE_TILE_STAIRS =
            stairs("mossy_argillite_tile_stairs", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> MOSSY_ARGILLITE_TILE_SLAB =
            slab("mossy_argillite_tile_slab", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> MOSSY_ARGILLITE_TILE_WALL =
            wall("mossy_argillite_tile_wall", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> MOSSY_ARGILLITE_TILE_FENCE =
            fence("mossy_argillite_tile_fence", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> MOSSY_ARGILLITE_TILE_FENCE_GATE =
            fenceGate("mossy_argillite_tile_fence_gate", () -> SWCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get(), SWWoodTypes.TUFF);

    //Cobalt Obsidian

    public static final BlockWithItemRegistryHandle<SWCryingObsidianStairBlock> COBALT_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_stairs",
                    properties -> new SWCryingObsidianStairBlock(properties, 0));
    public static final BlockWithItemRegistryHandle<SWCryingObsidianSlabBlock> COBALT_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_slab",
                    properties -> new SWCryingObsidianSlabBlock(properties, 0));
    public static final BlockWithItemRegistryHandle<SWCryingObsidianWallBlock> COBALT_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_wall",
                    properties -> new SWCryingObsidianWallBlock(properties, 0));

    public static final BlockWithItemRegistryHandle<SWBlock> POLISHED_COBALT_OBSIDIAN =
            block("polished_cobalt_obsidian",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)
                            .mapColor(MapColor.COLOR_BLACK)
                            .requiresCorrectToolForDrops()
                            .strength(50.0F, 1200.0F)
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> POLISHED_COBALT_OBSIDIAN_STAIRS =
            stairs("polished_cobalt_obsidian_stairs", () -> SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> POLISHED_COBALT_OBSIDIAN_SLAB =
            slab("polished_cobalt_obsidian_slab", () -> SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> POLISHED_COBALT_OBSIDIAN_WALL =
            wall("polished_cobalt_obsidian_wall", () -> SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> COBALT_OBSIDIAN_BRICKS =
            block("cobalt_obsidian_bricks", () -> SWCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBALT_OBSIDIAN_BRICK_STAIRS =
            stairs("cobalt_obsidian_brick_stairs", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBALT_OBSIDIAN_BRICK_SLAB =
            slab("cobalt_obsidian_brick_slab", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBALT_OBSIDIAN_BRICK_WALL =
            wall("cobalt_obsidian_brick_wall", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<SWBlock> COBALT_OBSIDIAN_TILES =
            block("cobalt_obsidian_tiles", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<SWStairBlock> COBALT_OBSIDIAN_TILE_STAIRS =
            stairs("cobalt_obsidian_tile_stairs", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> COBALT_OBSIDIAN_TILE_SLAB =
            slab("cobalt_obsidian_tile_slab", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> COBALT_OBSIDIAN_TILE_WALL =
            wall("cobalt_obsidian_tile_wall", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> COBALT_OBSIDIAN_TILE_FENCE =
            fence("cobalt_obsidian_tile_fence", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> COBALT_OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("cobalt_obsidian_tile_fence_gate", () -> SWCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get(), SWWoodTypes.OBSIDIAN);

    //Ore Variants:

    //Coal

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_COAL_ORE =
            ores("chalk_coal_ore", SWBlocks.coalProvider, SWBlocks.coalStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_COAL_ORE =
            ores("argillite_coal_ore", SWBlocks.coalProvider, SWBlocks.coalStrength);

    //Iron

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_IRON_ORE =
            ores("chalk_iron_ore", SWBlocks.ironProvider, SWBlocks.ironStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_IRON_ORE =
            ores("argillite_iron_ore", SWBlocks.ironProvider, SWBlocks.ironStrength);

    //Copper

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_COPPER_ORE =
            ores("chalk_copper_ore", SWBlocks.copperProvider, SWBlocks.copperStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_COPPER_ORE =
            ores("argillite_copper_ore", SWBlocks.copperProvider, SWBlocks.copperStrength);

    //Gold

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_GOLD_ORE =
            ores("chalk_gold_ore", SWBlocks.goldProvider, SWBlocks.goldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_GOLD_ORE =
            ores("argillite_gold_ore", SWBlocks.goldProvider, SWBlocks.goldStrength);

    //Redstone

    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> CHALK_REDSTONE_ORE =
            redstoneOres("chalk_redstone_ore", SWBlocks.redstoneProvider, SWBlocks.redstoneStrength);
    public static final BlockWithItemRegistryHandle<SWRedstoneOreBlock> ARGILLITE_REDSTONE_ORE =
            redstoneOres("argillite_redstone_ore", SWBlocks.redstoneProvider, SWBlocks.redstoneStrength);

    //Emerald

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_EMERALD_ORE =
            ores("chalk_emerald_ore", SWBlocks.emeraldProvider, SWBlocks.emeraldStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_EMERALD_ORE =
            ores("argillite_emerald_ore", SWBlocks.emeraldProvider, SWBlocks.emeraldStrength);

    //Lapis

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_LAPIS_ORE =
            ores("chalk_lapis_ore", SWBlocks.lapisProvider, SWBlocks.lapisStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_LAPIS_ORE =
            ores("argillite_lapis_ore", SWBlocks.lapisProvider, SWBlocks.lapisStrength);

    //Diamond

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_DIAMOND_ORE =
            ores("chalk_diamond_ore", SWBlocks.diamondProvider, SWBlocks.diamondStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_DIAMOND_ORE =
            ores("argillite_diamond_ore", SWBlocks.diamondProvider, SWBlocks.diamondStrength);

    //Malachite

    public static final BlockWithItemRegistryHandle<SWExperienceBlock> CHALK_MALACHITE_ORE =
            ores("chalk_malachite_ore", SWBlocks.malachiteProvider, SWBlocks.malachiteStrength);
    public static final BlockWithItemRegistryHandle<SWExperienceBlock> ARGILLITE_MALACHITE_ORE =
            ores("argillite_malachite_ore", SWBlocks.malachiteProvider, SWBlocks.malachiteStrength);

}
