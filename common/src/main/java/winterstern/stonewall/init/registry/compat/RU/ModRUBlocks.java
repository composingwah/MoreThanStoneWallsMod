package winterstern.stonewall.init.registry.compat.RU;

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
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianSlabBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianStairBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianWallBlock;
import winterstern.stonewall.init.block.redstone.ModRedstoneOreBlock;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.various.ModBlockSetTypes;
import winterstern.stonewall.init.various.ModWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ModRUBlocks {
    private ModRUBlocks() {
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

    static BlockWithItemRegistryHandle<ModExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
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

    //Main Registry Body
    //Chalk

    public static final BlockWithItemRegistryHandle<ModWallBlock> CHALK_WALL =
            wall("chalk_wall",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
                    );

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_CHALK =
            block("cobbled_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_CHALK_STAIRS =
            stairs("cobbled_chalk_stairs", () -> ModRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_CHALK_SLAB =
            slab("cobbled_chalk_slab", () -> ModRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_CHALK_WALL =
            wall("cobbled_chalk_wall", () -> ModRUBlocks.COBBLED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_CHALK_WALL =
            wall("polished_chalk_wall",
                    BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF)
                    .strength(0.5F)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_CHALK_BUTTON =
            button("polished_chalk_button",
                    BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF)
                    .strength(0.5F)
                    .requiresCorrectToolForDrops(),
                    ModBlockSetTypes.TUFF);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_CHALK_PRESSURE_PLATE =
            pressurePlate("polished_chalk_pressure_plate",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops(),
                    ModBlockSetTypes.TUFF);

    public static final BlockWithItemRegistryHandle<ModWallBlock> CHALK_BRICK_WALL =
            wall("chalk_brick_wall",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );

    public static final BlockWithItemRegistryHandle<ModBlock> CHALK_TILES =
            block("chalk_tiles",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> CHALK_TILE_STAIRS =
            stairs("chalk_tile_stairs", () -> ModRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CHALK_TILE_SLAB =
            slab("chalk_tile_slab", () -> ModRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CHALK_TILE_WALL =
            wall("chalk_tile_wall", () -> ModRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> CHALK_TILE_FENCE =
            fence("chalk_tile_fence", () -> ModRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> CHALK_TILE_FENCE_GATE =
            fenceGate("chalk_tile_fence_gate", () -> ModRUBlocks.CHALK_TILES.block().get(), ModWoodTypes.TUFF);

    //Mossy Chalk Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_CHALK =
            block("mossy_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_CHALK_STAIRS =
            stairs("mossy_chalk_stairs", () -> ModRUBlocks.MOSSY_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_CHALK_SLAB =
            slab("mossy_chalk_slab", () -> ModRUBlocks.MOSSY_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_CHALK_WALL =
            wall("mossy_chalk_wall", () -> ModRUBlocks.MOSSY_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_CHALK =
            block("mossy_cobbled_chalk", () -> ModRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_CHALK_STAIRS =
            stairs("mossy_cobbled_chalk_stairs", () -> ModRUBlocks.MOSSY_COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_CHALK_SLAB =
            slab("mossy_cobbled_chalk_slab", () -> ModRUBlocks.MOSSY_COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_CHALK_WALL =
            wall("mossy_cobbled_chalk_wall", () -> ModRUBlocks.MOSSY_COBBLED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_CHALK =
            block("mossy_polished_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_CHALK_STAIRS =
            stairs("mossy_polished_chalk_stairs", () -> ModRUBlocks.MOSSY_POLISHED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_CHALK_SLAB =
            slab("mossy_polished_chalk_slab", () -> ModRUBlocks.MOSSY_POLISHED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_CHALK_WALL =
            wall("mossy_polished_chalk_wall", () -> ModRUBlocks.MOSSY_POLISHED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_CHALK_BRICKS =
            block("mossy_chalk_bricks",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_CHALK_BRICK_STAIRS =
            stairs("mossy_chalk_brick_stairs", () -> ModRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_CHALK_BRICK_SLAB =
            slab("mossy_chalk_brick_slab", () -> ModRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_CHALK_BRICK_WALL =
            wall("mossy_chalk_brick_wall", () -> ModRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModRotatedPillarBlock> MOSSY_CHALK_PILLAR =
            Services.REGISTRY.registerBlockWithItem("mossy_chalk_pillar", properties ->
                    new ModRotatedPillarBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.TUFF)
                                    .strength(0.5F)
                                    .requiresCorrectToolForDrops()
                                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "mossy_chalk_pillar")))
                    )
            );

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_CHALK_TILES =
            block("mossy_chalk_tiles", () -> ModRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_CHALK_TILE_STAIRS =
            stairs("mossy_chalk_tile_stairs", () -> ModRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_CHALK_TILE_SLAB =
            slab("mossy_chalk_tile_slab", () -> ModRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_CHALK_TILE_WALL =
            wall("mossy_chalk_tile_wall", () -> ModRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_CHALK_TILE_FENCE =
            fence("mossy_chalk_tile_fence", () -> ModRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_CHALK_TILE_FENCE_GATE =
            fenceGate("mossy_chalk_tile_fence_gate", () -> ModRUBlocks.MOSSY_CHALK_TILES.block().get(), ModWoodTypes.TUFF);

    //Argilite

    public static final BlockWithItemRegistryHandle<ModStairBlock> ARGILLITE_STAIRS =
            stairs("argillite_stairs",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ARGILLITE_SLAB =
            slab("argillite_slab",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<ModWallBlock> ARGILLITE_WALL =
            wall("argillite_wall",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );

    public static final BlockWithItemRegistryHandle<ModBlock> COBBLED_ARGILLITE =
            block("cobbled_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBBLED_ARGILLITE_STAIRS =
            stairs("cobbled_argillite_stairs", () -> ModRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBBLED_ARGILLITE_SLAB =
            slab("cobbled_argillite_slab", () -> ModRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBBLED_ARGILLITE_WALL =
            wall("cobbled_argillite_wall", () -> ModRUBlocks.COBBLED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_ARGILLITE =
            block("polished_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_ARGILLITE_STAIRS =
            stairs("polished_argillite_stairs", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_ARGILLITE_SLAB =
            slab("polished_argillite_slab", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_ARGILLITE_WALL =
            wall("polished_argillite_wall", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_ARGILLITE_BUTTON =
            button("polished_argillite_button", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get(), ModBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_ARGILLITE_PRESSURE_PLATE =
            pressurePlate("polished_argillite_pressure_plate", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get(), ModBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<ModBlock> ARGILLITE_BRICKS =
            block("argillite_bricks", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> ARGILLITE_BRICK_STAIRS =
            stairs("argillite_brick_stairs", () -> ModRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ARGILLITE_BRICK_SLAB =
            slab("argillite_brick_slab", () -> ModRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ARGILLITE_BRICK_WALL =
            wall("argillite_brick_wall", () -> ModRUBlocks.ARGILLITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> ARGILLITE_TILES =
            block("argillite_tiles", () -> ModRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> ARGILLITE_TILE_STAIRS =
            stairs("argillite_tile_stairs", () -> ModRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ARGILLITE_TILE_SLAB =
            slab("argillite_tile_slab", () -> ModRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> ARGILLITE_TILE_WALL =
            wall("argillite_tile_wall", () -> ModRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> ARGILLITE_TILE_FENCE =
            fence("argillite_tile_fence", () -> ModRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> ARGILLITE_TILE_FENCE_GATE =
            fenceGate("argillite_tile_fence_gate", () -> ModRUBlocks.ARGILLITE_TILES.block().get(), ModWoodTypes.CALCITE);

    //Mossy Argilite Blocks

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_ARGILLITE =
            block("mossy_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_ARGILLITE_STAIRS =
            stairs("mossy_argillite_stairs", () -> ModRUBlocks.MOSSY_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_ARGILLITE_SLAB =
            slab("mossy_argillite_slab", () -> ModRUBlocks.MOSSY_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_ARGILLITE_WALL =
            wall("mossy_argillite_wall", () -> ModRUBlocks.MOSSY_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_COBBLED_ARGILLITE =
            block("mossy_cobbled_argillite", () -> ModRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_COBBLED_ARGILLITE_STAIRS =
            stairs("mossy_cobbled_argillite_stairs", () -> ModRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_COBBLED_ARGILLITE_SLAB =
            slab("mossy_cobbled_argillite_slab", () -> ModRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_COBBLED_ARGILLITE_WALL =
            wall("mossy_cobbled_argillite_wall", () -> ModRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_POLISHED_ARGILLITE =
            block("mossy_polished_argillite", () -> ModRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_POLISHED_ARGILLITE_STAIRS =
            stairs("mossy_polished_argillite_stairs", () -> ModRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_POLISHED_ARGILLITE_SLAB =
            slab("mossy_polished_argillite_slab", () -> ModRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_POLISHED_ARGILLITE_WALL =
            wall("mossy_polished_argillite_wall", () -> ModRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_ARGILLITE_BRICKS =
            block("mossy_argillite_bricks", () -> ModRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_ARGILLITE_BRICK_STAIRS =
            stairs("mossy_argillite_brick_stairs", () -> ModRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_ARGILLITE_BRICK_SLAB =
            slab("mossy_argillite_brick_slab", () -> ModRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_ARGILLITE_BRICK_WALL =
            wall("mossy_argillite_brick_wall", () -> ModRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> MOSSY_ARGILLITE_TILES =
            block("mossy_argillite_tiles", () -> ModRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_ARGILLITE_TILE_STAIRS =
            stairs("mossy_argillite_tile_stairs", () -> ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_ARGILLITE_TILE_SLAB =
            slab("mossy_argillite_tile_slab", () -> ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_ARGILLITE_TILE_WALL =
            wall("mossy_argillite_tile_wall", () -> ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_ARGILLITE_TILE_FENCE =
            fence("mossy_argillite_tile_fence", () -> ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_ARGILLITE_TILE_FENCE_GATE =
            fenceGate("mossy_argillite_tile_fence_gate", () -> ModRUBlocks.MOSSY_ARGILLITE_TILES.block().get(), ModWoodTypes.TUFF);

    //Cobalt Obsidian

    public static final BlockWithItemRegistryHandle<ModCryingObsidianStairBlock> COBALT_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_stairs",
                    properties -> new ModCryingObsidianStairBlock(properties, 0));
    public static final BlockWithItemRegistryHandle<ModCryingObsidianSlabBlock> COBALT_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_slab",
                    properties -> new ModCryingObsidianSlabBlock(properties, 0));
    public static final BlockWithItemRegistryHandle<ModCryingObsidianWallBlock> COBALT_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_wall",
                    properties -> new ModCryingObsidianWallBlock(properties, 0));

    public static final BlockWithItemRegistryHandle<ModBlock> POLISHED_COBALT_OBSIDIAN =
            block("polished_cobalt_obsidian",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)
                            .mapColor(MapColor.COLOR_BLACK)
                            .requiresCorrectToolForDrops()
                            .strength(50.0F, 1200.0F)
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_COBALT_OBSIDIAN_STAIRS =
            stairs("polished_cobalt_obsidian_stairs", () -> ModRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_COBALT_OBSIDIAN_SLAB =
            slab("polished_cobalt_obsidian_slab", () -> ModRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_COBALT_OBSIDIAN_WALL =
            wall("polished_cobalt_obsidian_wall", () -> ModRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> COBALT_OBSIDIAN_BRICKS =
            block("cobalt_obsidian_bricks", () -> ModRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBALT_OBSIDIAN_BRICK_STAIRS =
            stairs("cobalt_obsidian_brick_stairs", () -> ModRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBALT_OBSIDIAN_BRICK_SLAB =
            slab("cobalt_obsidian_brick_slab", () -> ModRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBALT_OBSIDIAN_BRICK_WALL =
            wall("cobalt_obsidian_brick_wall", () -> ModRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<ModBlock> COBALT_OBSIDIAN_TILES =
            block("cobalt_obsidian_tiles", () -> ModRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<ModStairBlock> COBALT_OBSIDIAN_TILE_STAIRS =
            stairs("cobalt_obsidian_tile_stairs", () -> ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COBALT_OBSIDIAN_TILE_SLAB =
            slab("cobalt_obsidian_tile_slab", () -> ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> COBALT_OBSIDIAN_TILE_WALL =
            wall("cobalt_obsidian_tile_wall", () -> ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> COBALT_OBSIDIAN_TILE_FENCE =
            fence("cobalt_obsidian_tile_fence", () -> ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> COBALT_OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("cobalt_obsidian_tile_fence_gate", () -> ModRUBlocks.COBALT_OBSIDIAN_TILES.block().get(), ModWoodTypes.OBSIDIAN);

    //Ore Variants:

    //Coal

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_COAL_ORE =
            ores("chalk_coal_ore", ModBlocks.coalProvider, ModBlocks.coalStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_COAL_ORE =
            ores("argillite_coal_ore", ModBlocks.coalProvider, ModBlocks.coalStrength);

    //Iron

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_IRON_ORE =
            ores("chalk_iron_ore", ModBlocks.ironProvider, ModBlocks.ironStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_IRON_ORE =
            ores("argillite_iron_ore", ModBlocks.ironProvider, ModBlocks.ironStrength);

    //Copper

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_COPPER_ORE =
            ores("chalk_copper_ore", ModBlocks.copperProvider, ModBlocks.copperStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_COPPER_ORE =
            ores("argillite_copper_ore", ModBlocks.copperProvider, ModBlocks.copperStrength);

    //Gold

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_GOLD_ORE =
            ores("chalk_gold_ore", ModBlocks.goldProvider, ModBlocks.goldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_GOLD_ORE =
            ores("argillite_gold_ore", ModBlocks.goldProvider, ModBlocks.goldStrength);

    //Redstone

    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> CHALK_REDSTONE_ORE =
            redstoneOres("chalk_redstone_ore", ModBlocks.redstoneProvider, ModBlocks.redstoneStrength);
    public static final BlockWithItemRegistryHandle<ModRedstoneOreBlock> ARGILLITE_REDSTONE_ORE =
            redstoneOres("argillite_redstone_ore", ModBlocks.redstoneProvider, ModBlocks.redstoneStrength);

    //Emerald

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_EMERALD_ORE =
            ores("chalk_emerald_ore", ModBlocks.emeraldProvider, ModBlocks.emeraldStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_EMERALD_ORE =
            ores("argillite_emerald_ore", ModBlocks.emeraldProvider, ModBlocks.emeraldStrength);

    //Lapis

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_LAPIS_ORE =
            ores("chalk_lapis_ore", ModBlocks.lapisProvider, ModBlocks.lapisStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_LAPIS_ORE =
            ores("argillite_lapis_ore", ModBlocks.lapisProvider, ModBlocks.lapisStrength);

    //Diamond

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_DIAMOND_ORE =
            ores("chalk_diamond_ore", ModBlocks.diamondProvider, ModBlocks.diamondStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_DIAMOND_ORE =
            ores("argillite_diamond_ore", ModBlocks.diamondProvider, ModBlocks.diamondStrength);

    //Malachite

    public static final BlockWithItemRegistryHandle<ModExperienceBlock> CHALK_MALACHITE_ORE =
            ores("chalk_malachite_ore", ModBlocks.malachiteProvider, ModBlocks.malachiteStrength);
    public static final BlockWithItemRegistryHandle<ModExperienceBlock> ARGILLITE_MALACHITE_ORE =
            ores("argillite_malachite_ore", ModBlocks.malachiteProvider, ModBlocks.malachiteStrength);

}
