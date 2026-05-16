package winterstern.stonewall.init.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public final class ModBlocks {
    private ModBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    //Stone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> STONE_WALL =
            Services.REGISTRY.registerBlockWithItem("stone_wall",
            properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_STONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("smooth_stone_stairs",
            properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_STONE_WALL =
            Services.REGISTRY.registerBlockWithItem("smooth_stone_wall",
            properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> SMOOTH_STONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("smooth_stone_button",
            properties -> new ModButtonBlock(properties.instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(0.5F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> SMOOTH_STONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("smooth_stone_pressure_plate",
            properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(0.5F)), BlockItem::new);

    //Deepslate Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> DEEPSLATE_SLAB =
            Services.REGISTRY.registerBlockWithItem("deepslate_slab",
            properties -> new ModSlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DEEPSLATE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("deepslate_stairs",
            properties -> new ModStairBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DEEPSLATE_WALL =
            Services.REGISTRY.registerBlockWithItem("deepslate_wall",
            properties -> new ModWallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_DEEPSLATE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_deepslate_button",
            properties -> new ModButtonBlock(properties.instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DEEPSLATE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_deepslate_pressure_plate",
            properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)), BlockItem::new);



    //Malachite Blocks

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("malachite_block",
            properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).requiresCorrectToolForDrops().strength(1.5F, 6.0F)),
            (block, properties) -> new BlockItem(block, properties));

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_ORE =
            Services.REGISTRY.registerBlockWithItem("malachite_ore",
            properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.7F, 8.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> MALACHITE_DEEPSLATE_ORE =
            Services.REGISTRY.registerBlockWithItem("malachite_deepslate_ore",
            properties -> new Block(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.9F, 10.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);

    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_SLAB =
            Services.REGISTRY.registerBlockWithItem("malachite_slab",
            properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModStairBlock> MAlACHITE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("malachite_stairs",
            properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), (BlockItem::new));
    public static BlockWithItemRegistryHandle<ModFenceBlock> MALACHITE_FENCE =
            Services.REGISTRY.registerBlockWithItem("malachite_fence",
            properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModFenceGateBlock> MALACHITE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("malachite_fence_gate",
            properties -> new ModFenceGateBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_WALL =
            Services.REGISTRY.registerBlockWithItem("malachite_wall",
            properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModButtonBlock> MALACHITE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("malachite_button",
            properties -> new ModButtonBlock(properties.instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(0.5F, 1.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModPressurePlateBlock> MALACHITE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("malachite_pressure_plate",
            properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(0.5F, 1.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModDoorBlock> MALACHITE_DOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_door",
            properties -> new ModDoorBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModTrapdoorBlock> MALACHITE_TRAPDOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_trapdoor",
            properties -> new ModTrapdoorBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
}