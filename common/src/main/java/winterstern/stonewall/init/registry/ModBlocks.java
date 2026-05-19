package winterstern.stonewall.init.registry;

import net.minecraft.util.valueproviders.UniformInt;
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

    //Gilded Blackstone Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> GILDED_BLACKSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> GILDED_BLACKSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GILDED_BLACKSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);

    //Tuff blocks

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_TUFF_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_tuff_button",
                    properties -> new ModButtonBlock(properties.sound(SoundType.TUFF)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_TUFF_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_tuff_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).sound(SoundType.TUFF)), BlockItem::new);

    //Granite Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> POlISHED_GRANITE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_granite_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_GRANITE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_granite_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_GRANITE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_granite_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.DIRT)), BlockItem::new);

    //Diorite Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> POlISHED_DIORITE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_diorite_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_DIORITE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_diorite_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DIORITE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_diorite_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.QUARTZ)), BlockItem::new);

    //Andesite Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> POlISHED_ANDESITE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_andesite_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_ANDESITE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_andesite_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_ANDESITE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_andesite_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.STONE)), BlockItem::new);

    //Dripstone Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> DRIPSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("dripstone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DRIPSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("dripstone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DRIPSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("dripstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);

    //Calcite Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> CALCITE_SLAB =
            Services.REGISTRY.registerBlockWithItem("calcite_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(0.75F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CALCITE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("calcite_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(0.75F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CALCITE_WALL =
            Services.REGISTRY.registerBlockWithItem("calcite_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(0.75F)), BlockItem::new);

    //Endstone Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> END_STONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("end_stone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(3F, 9.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> END_STONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("end_stone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(3F, 9.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> END_STONE_WALL =
            Services.REGISTRY.registerBlockWithItem("end_stone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(3F, 9.0F)), BlockItem::new);

    //Netherrack Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> NETHERRACK_SLAB =
            Services.REGISTRY.registerBlockWithItem("netherrack_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.NETHERRACK).requiresCorrectToolForDrops().strength(0.4F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> NETHERRACK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("netherrack_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.NETHERRACK).requiresCorrectToolForDrops().strength(0.4F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> NETHERRACK_WALL =
            Services.REGISTRY.registerBlockWithItem("netherrack_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.NETHERRACK).requiresCorrectToolForDrops().strength(0.4F)), BlockItem::new);

    //Packed Mud Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_MUD_SLAB =
            Services.REGISTRY.registerBlockWithItem("packed_mud_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.DIRT)
                            .sound(SoundType.PACKED_MUD).strength(1.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_MUD_STAIRS =
            Services.REGISTRY.registerBlockWithItem("packed_mud_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.DIRT)
                            .sound(SoundType.PACKED_MUD).strength(1.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_MUD_WALL =
            Services.REGISTRY.registerBlockWithItem("packed_mud_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.DIRT)
                            .sound(SoundType.PACKED_MUD).strength(1.0F, 3.0F)), BlockItem::new);

    //Basalt Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> SMOOTH_BASALT_SLAB =
            Services.REGISTRY.registerBlockWithItem("smooth_basalt_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> SMOOTH_BASALT_STAIRS =
            Services.REGISTRY.registerBlockWithItem("smooth_basalt_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_BASALT_WALL =
            Services.REGISTRY.registerBlockWithItem("smooth_basalt_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModSlabBlock> BASALT_SLAB =
            Services.REGISTRY.registerBlockWithItem("basalt_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> BASALT_STAIRS =
            Services.REGISTRY.registerBlockWithItem("basalt_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BASALT_WALL =
            Services.REGISTRY.registerBlockWithItem("basalt_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_BASALT_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_basalt_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_BASALT_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_basalt_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_BASALT_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_basalt_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_BASALT_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_basalt_button",
                    properties -> new ModButtonBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_BASALT_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_basalt_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.BASALT).strength(1.25F, 4.2F)), BlockItem::new);

    //Malachite Blocks

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("malachite_block",
            properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).requiresCorrectToolForDrops().strength(1.5F, 6.0F)),
            (block, properties) -> new BlockItem(block, properties));

    public static final BlockWithItemRegistryHandle<DropExperienceBlock> MALACHITE_ORE =
            Services.REGISTRY.registerBlockWithItem("malachite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0,3),properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.7F, 8.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<DropExperienceBlock> DEEPSLATE_MALACHITE_ORE =
            Services.REGISTRY.registerBlockWithItem("deepslate_malachite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0,3),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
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
                    ModButtonBlock::new, BlockItem::new);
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