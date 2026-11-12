package winterstern.stonewall.init.registry.compat.DropsBackport;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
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

public class ModDBBlocks {
    private ModDBBlocks() {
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
    static BlockWithItemRegistryHandle<ModFenceGateBlock> fenceGate(String name, Supplier<Block> base, Supplier<WoodType> type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModFenceGateBlock(type.get(), BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModFenceGateBlock> fenceGate(String name, Supplier<Block> base) {
        return fenceGate(name, base, () -> WoodType.BAMBOO);
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, Supplier<Block> base, Supplier<BlockSetType> type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModButtonBlock(type.get(), pressedTime, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, Supplier<Block> base, Supplier<BlockSetType> type) {
        return button(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<ModButtonBlock> button(String name, Supplier<Block> base) {
        return button(name, base, () -> BlockSetType.STONE);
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
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, Supplier<BlockSetType> type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new ModPressurePlateBlock(type.get(), BlockBehaviour.Properties.ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, Supplier<BlockSetType> type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<ModPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, () -> BlockSetType.STONE);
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

    //Sulfur Blocks

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_SULFUR_BUTTON =
            button("polished_sulfur_button",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_YELLOW),
                    ModDBBlockSetTypes.SULFUR);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_SULFUR_PRESSURE_PLATE =
            pressurePlate("polished_sulfur_pressure_plate",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_YELLOW),
                    ModDBBlockSetTypes.SULFUR);

    public static final BlockWithItemRegistryHandle<ModBlock> SULFUR_TILES =
            block("sulfur_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(new LazySoundType(DBSoundTypes.SULFUR))
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> SULFUR_TILE_STAIRS =
            stairs("sulfur_tile_stairs", () -> ModDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> SULFUR_TILE_SLAB =
            slab("sulfur_tile_slab", () -> ModDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> SULFUR_TILE_WALL =
            wall("sulfur_tile_wall", () -> ModDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> SULFUR_TILE_FENCE =
            fence("sulfur_tile_fence", () -> ModDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> SULFUR_TILE_FENCE_GATE =
            fenceGate("sulfur_tile_fence_gate", () -> ModDBBlocks.SULFUR_TILES.block().get(), () -> ModDBWoodTypes.SULFUR);

    //Cinnabar Blocks

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_CINNABAR_BUTTON =
            button("polished_cinnabar_button",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_RED),
                    ModDBBlockSetTypes.CINNABAR);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_CINNABAR_PRESSURE_PLATE =
            pressurePlate("polished_cinnabar_pressure_plate",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_RED),
                    ModDBBlockSetTypes.CINNABAR);

    public static final BlockWithItemRegistryHandle<ModBlock> CINNABAR_TILES =
            block("cinnabar_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(new LazySoundType(DBSoundTypes.CINNABAR))
            );
    public static final BlockWithItemRegistryHandle<ModStairBlock> CINNABAR_TILE_STAIRS =
            stairs("cinnabar_tile_stairs", () -> ModDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CINNABAR_TILE_SLAB =
            slab("cinnabar_tile_slab", () -> ModDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModWallBlock> CINNABAR_TILE_WALL =
            wall("cinnabar_tile_wall", () -> ModDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceBlock> CINNABAR_TILE_FENCE =
            fence("cinnabar_tile_fence", () -> ModDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> CINNABAR_TILE_FENCE_GATE =
            fenceGate("cinnabar_tile_fence_gate", () -> ModDBBlocks.CINNABAR_TILES.block().get(), () -> ModDBWoodTypes.CINNABAR);
}
