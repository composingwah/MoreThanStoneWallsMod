package masons_dream.registry.compat.DropsBackport;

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
import masons_dream.Constants;
import masons_dream.blocks.*;
import masons_dream.various.MDLazySoundType;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

@SuppressWarnings({"SameParameterValue"})
public class MDCompatDBBlocks {
    private MDCompatDBBlocks() {
    throw new UnsupportedOperationException("This class is a registry class");
}

    public static void load() {
    }

    // All the methods to simplify the registration in the main body

    static BlockWithItemRegistryHandle<MDBlock> block(String name, Function<BlockBehaviour.Properties, MDBlock> function) {
        return Services.REGISTRY.registerBlockWithItem(name, function);
    }

    static BlockWithItemRegistryHandle<MDBlock> block(String name, BlockBehaviour.Properties properties) {
        return block(name, _ ->
                new MDBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceGateBlock> fenceGate(String name, Supplier<Block> base, Supplier<WoodType> type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceGateBlock(type.get(), BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDButtonBlock(type, pressedTime, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return button(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDPressurePlateBlock(type, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return pressurePlate(name, properties, type, 20);
    }

    //Sulfur Blocks

    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_SULFUR_BUTTON =
            button("polished_sulfur_button",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_YELLOW),
                    MDCompatDBBlockSetTypes.SULFUR);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_SULFUR_PRESSURE_PLATE =
            pressurePlate("polished_sulfur_pressure_plate",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_YELLOW),
                    MDCompatDBBlockSetTypes.SULFUR);

    public static final BlockWithItemRegistryHandle<MDBlock> SULFUR_TILES =
            block("sulfur_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(new MDLazySoundType(DBSoundTypes.SULFUR))
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> SULFUR_TILE_STAIRS =
            stairs("sulfur_tile_stairs", () -> MDCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SULFUR_TILE_SLAB =
            slab("sulfur_tile_slab", () -> MDCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SULFUR_TILE_WALL =
            wall("sulfur_tile_wall", () -> MDCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> SULFUR_TILE_FENCE =
            fence("sulfur_tile_fence", () -> MDCompatDBBlocks.SULFUR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> SULFUR_TILE_FENCE_GATE =
            fenceGate("sulfur_tile_fence_gate", () -> MDCompatDBBlocks.SULFUR_TILES.block().get(), () -> MDCompatDBWoodTypes.SULFUR);

    //Cinnabar Blocks

    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_CINNABAR_BUTTON =
            button("polished_cinnabar_button",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_RED),
                    MDCompatDBBlockSetTypes.CINNABAR);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_CINNABAR_PRESSURE_PLATE =
            pressurePlate("polished_cinnabar_pressure_plate",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
                            .requiresCorrectToolForDrops()
                            .mapColor(MapColor.COLOR_RED),
                    MDCompatDBBlockSetTypes.CINNABAR);

    public static final BlockWithItemRegistryHandle<MDBlock> CINNABAR_TILES =
            block("cinnabar_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(new MDLazySoundType(DBSoundTypes.CINNABAR))
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> CINNABAR_TILE_STAIRS =
            stairs("cinnabar_tile_stairs", () -> MDCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CINNABAR_TILE_SLAB =
            slab("cinnabar_tile_slab", () -> MDCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CINNABAR_TILE_WALL =
            wall("cinnabar_tile_wall", () -> MDCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> CINNABAR_TILE_FENCE =
            fence("cinnabar_tile_fence", () -> MDCompatDBBlocks.CINNABAR_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> CINNABAR_TILE_FENCE_GATE =
            fenceGate("cinnabar_tile_fence_gate", () -> MDCompatDBBlocks.CINNABAR_TILES.block().get(), () -> MDCompatDBWoodTypes.CINNABAR);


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
