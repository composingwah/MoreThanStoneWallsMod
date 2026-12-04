package winterstern.stonewall.init.registry.compat.DropsBackport;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.rebel459.drops_backport.sound.DBSoundTypes;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.various.LazySoundType;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

public class SWCompatDBBlocks {
    private SWCompatDBBlocks() {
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
    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, Supplier<Block> base, Supplier<WoodType> type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWFenceGateBlock(type.get(), BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWFenceGateBlock> fenceGate(String name, Supplier<Block> base) {
        return fenceGate(name, base, () -> WoodType.BAMBOO);
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, Supplier<Block> base, Supplier<BlockSetType> type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWButtonBlock(type.get(), pressedTime, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, Supplier<Block> base, Supplier<BlockSetType> type) {
        return button(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<SWButtonBlock> button(String name, Supplier<Block> base) {
        return button(name, base, () -> BlockSetType.STONE);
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
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, Supplier<BlockSetType> type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWPressurePlateBlock(type.get(), BlockBehaviour.Properties.ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, Supplier<BlockSetType> type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<SWPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, () -> BlockSetType.STONE);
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

    //Sulfur Blocks

    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_SULFUR_BUTTON =
            button("polished_sulfur_button",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_YELLOW),
                    SWCompatDBBlockSetTypes.SULFUR);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_SULFUR_PRESSURE_PLATE =
            pressurePlate("polished_sulfur_pressure_plate",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_YELLOW),
                    SWCompatDBBlockSetTypes.SULFUR);

    public static final BlockWithItemRegistryHandle<SWBlock> SULFUR_TILES =
            block("sulfur_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(new LazySoundType(DBSoundTypes.SULFUR))
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> SULFUR_TILE_STAIRS =
            stairs("sulfur_tile_stairs", () -> SWCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> SULFUR_TILE_SLAB =
            slab("sulfur_tile_slab", () -> SWCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> SULFUR_TILE_WALL =
            wall("sulfur_tile_wall", () -> SWCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> SULFUR_TILE_FENCE =
            fence("sulfur_tile_fence", () -> SWCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> SULFUR_TILE_FENCE_GATE =
            fenceGate("sulfur_tile_fence_gate", () -> SWCompatDBBlocks.SULFUR_TILES.block().get(), () -> SWCompatDBWoodTypes.SULFUR);

    //Cinnabar Blocks

    public static final BlockWithItemRegistryHandle<SWButtonBlock> POLISHED_CINNABAR_BUTTON =
            button("polished_cinnabar_button",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_RED),
                    SWCompatDBBlockSetTypes.CINNABAR);
    public static final BlockWithItemRegistryHandle<SWPressurePlateBlock> POLISHED_CINNABAR_PRESSURE_PLATE =
            pressurePlate("polished_cinnabar_pressure_plate",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_RED),
                    SWCompatDBBlockSetTypes.CINNABAR);

    public static final BlockWithItemRegistryHandle<SWBlock> CINNABAR_TILES =
            block("cinnabar_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(new LazySoundType(DBSoundTypes.CINNABAR))
            );
    public static final BlockWithItemRegistryHandle<SWStairBlock> CINNABAR_TILE_STAIRS =
            stairs("cinnabar_tile_stairs", () -> SWCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWSlabBlock> CINNABAR_TILE_SLAB =
            slab("cinnabar_tile_slab", () -> SWCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWWallBlock> CINNABAR_TILE_WALL =
            wall("cinnabar_tile_wall", () -> SWCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceBlock> CINNABAR_TILE_FENCE =
            fence("cinnabar_tile_fence", () -> SWCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<SWFenceGateBlock> CINNABAR_TILE_FENCE_GATE =
            fenceGate("cinnabar_tile_fence_gate", () -> SWCompatDBBlocks.CINNABAR_TILES.block().get(), () -> SWCompatDBWoodTypes.CINNABAR);


    static void addAlias(String name) {
        Services.REGISTRY.addBlockAlias(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name), Identifier.withDefaultNamespace(name));
        Services.REGISTRY.addItemAlias(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name), Identifier.withDefaultNamespace(name));
    }

    static void aliasForEachColor(String blocktype) {
        addAlias("white_" + blocktype);
        addAlias("light_gray_" + blocktype);
        addAlias("gray_" + blocktype);
        addAlias("black_" + blocktype);
        addAlias("brown_" + blocktype);
        addAlias("red_" + blocktype);
        addAlias("orange_" + blocktype);
        addAlias("yellow_" + blocktype);
        addAlias("lime_" + blocktype);
        addAlias("green_" + blocktype);
        addAlias("cyan_" + blocktype);
        addAlias("light_blue_" + blocktype);
        addAlias("blue_" + blocktype);
        addAlias("purple_" + blocktype);
        addAlias("magenta_" + blocktype);
        addAlias("pink_" + blocktype);
    }

    public static void aliasForEachType() {
        aliasForEachColor("wool_stairs");
        aliasForEachColor("wool_slab");
        aliasForEachColor("concrete_stairs");
        aliasForEachColor("concrete_slab");
    }
}
