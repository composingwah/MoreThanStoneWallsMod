package winterstern.stonewall.init.registry;

import net.minecraft.core.BlockPos;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.block.amethyst.ModAmethystSlabBlock;
import winterstern.stonewall.init.block.amethyst.ModAmethystStairBlock;
import winterstern.stonewall.init.block.amethyst.ModAmethystWallBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianSlabBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianStairBlock;
import winterstern.stonewall.init.block.cryingObsidian.ModCryingObsidianWallBlock;
import winterstern.stonewall.init.block.redstone.*;
import winterstern.stonewall.init.various.ModBlockSetTypes;
import winterstern.stonewall.init.various.ModWoodTypes;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public final class ModBlocks {
    private ModBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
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
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> SMOOTH_STONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("smooth_stone_pressure_plate",
            properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.STONE)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> STONE_TILES =
            Services.REGISTRY.registerBlockWithItem("stone_tiles",
            properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_STONE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_stone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> STONE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("stone_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> STONE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("stone_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> STONE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("stone_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> STONE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("stone_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> STONE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("stone_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    //Mossy Stone Blocks

    public static final BlockWithItemRegistryHandle<Block> MOSSY_STONE =
            Services.REGISTRY.registerBlockWithItem("mossy_stone",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_STONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_STONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_STONE_WALL =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);


    public static final BlockWithItemRegistryHandle<Block> MOSSY_SMOOTH_STONE =
            Services.REGISTRY.registerBlockWithItem("mossy_smooth_stone",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_SMOOTH_STONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("mossy_smooth_stone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_SMOOTH_STONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("mossy_smooth_stone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_SMOOTH_STONE_WALL =
            Services.REGISTRY.registerBlockWithItem("mossy_smooth_stone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> MOSSY_STONE_TILES =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> MOSSY_STONE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> MOSSY_STONE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> MOSSY_STONE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> MOSSY_STONE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> MOSSY_STONE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("mossy_stone_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);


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
            properties -> new ModButtonBlock(properties.sound(SoundType.DEEPSLATE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DEEPSLATE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_deepslate_pressure_plate",
            properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.DEEPSLATE).sound(SoundType.DEEPSLATE)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModFenceBlock> DEEPSLATE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("deepslate_tile_fence",
            properties -> new ModFenceBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> DEEPSLATE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("deepslate_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);

    //Blackstone Blocks

    public static final BlockWithItemRegistryHandle<Block> BLACKSTONE_TILES =
            Services.REGISTRY.registerBlockWithItem("blackstone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_BLACKSTONE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_blackstone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLACKSTONE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("blackstone_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> BLACKSTONE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("blackstone_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> BLACKSTONE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("blackstone_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BLACKSTONE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("blackstone_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLACKSTONE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("blackstone_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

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

    public static final BlockWithItemRegistryHandle<Block> POLISHED_GILDED_BLACKSTONE =
            Services.REGISTRY.registerBlockWithItem("polished_gilded_blackstone",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CHISELED_POLISHED_GILDED_BLACKSTONE =
            Services.REGISTRY.registerBlockWithItem("chiseled_polished_gilded_blackstone",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_GILDED_BLACKSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_gilded_blackstone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_GILDED_BLACKSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_gilded_blackstone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_GILDED_BLACKSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_gilded_blackstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> GILDED_BLACKSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_bricks",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_GILDED_BLACKSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("cracked_gilded_blackstone_bricks",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GILDED_BLACKSTONE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> GILDED_BLACKSTONE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GILDED_BLACKSTONE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);


    public static final BlockWithItemRegistryHandle<Block> GILDED_BLACKSTONE_TILES =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_GILDED_BLACKSTONE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_gilded_blackstone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GILDED_BLACKSTONE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> GILDED_BLACKSTONE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> GILDED_BLACKSTONE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> GILDED_BLACKSTONE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GILDED_BLACKSTONE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("gilded_blackstone_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.GILDED_BLACKSTONE)), BlockItem::new);

    //Tuff blocks

    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_TUFF_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_tuff_button",
                    properties -> new ModButtonBlock(properties.sound(SoundType.TUFF)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_TUFF_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_tuff_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).sound(SoundType.TUFF)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> TUFF_TILES =
            Services.REGISTRY.registerBlockWithItem("tuff_tiles",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_TUFF_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_tuff_tiles",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> TUFF_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("tuff_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> TUFF_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("tuff_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> TUFF_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("tuff_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> TUFF_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("tuff_tile_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> TUFF_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("tuff_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.TUFF_BRICKS)), BlockItem::new);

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

    public static final BlockWithItemRegistryHandle<Block> GRANITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("granite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_GRANITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("cracked_granite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GRANITE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("granite_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> GRANITE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("granite_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GRANITE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("granite_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> GRANITE_TILES =
            Services.REGISTRY.registerBlockWithItem("granite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_GRANITE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_granite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> GRANITE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("granite_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> GRANITE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("granite_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> GRANITE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("granite_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> GRANITE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("granite_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GRANITE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("granite_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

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

    public static final BlockWithItemRegistryHandle<Block> DIORITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("diorite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_DIORITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("cracked_diorite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DIORITE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("diorite_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DIORITE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("diorite_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DIORITE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("diorite_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> DIORITE_TILES =
            Services.REGISTRY.registerBlockWithItem("diorite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_DIORITE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_diorite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DIORITE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("diorite_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DIORITE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("diorite_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> DIORITE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("diorite_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> DIORITE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("diorite_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DIORITE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("diorite_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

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

    public static final BlockWithItemRegistryHandle<Block> ANDESITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("andesite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_ANDESITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("cracked_andesite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ANDESITE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("andesite_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> ANDESITE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("andesite_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> ANDESITE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("andesite_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> ANDESITE_TILES =
            Services.REGISTRY.registerBlockWithItem("andesite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_ANDESITE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_andesite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> ANDESITE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("andesite_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> ANDESITE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("andesite_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> ANDESITE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("andesite_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> ANDESITE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("andesite_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> ANDESITE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("andesite_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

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

    public static final BlockWithItemRegistryHandle<Block> POLISHED_DRIPSTONE =
            Services.REGISTRY.registerBlockWithItem("polished_dripstone",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_DRIPSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_dripstone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_DRIPSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_dripstone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_DRIPSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_dripstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_DRIPSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_dripstone_button",
                    properties -> new ModButtonBlock(properties.sound(SoundType.DRIPSTONE_BLOCK)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_DRIPSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_dripstone_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN)
                            .sound(SoundType.DRIPSTONE_BLOCK)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> DRIPSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("dripstone_bricks",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_DRIPSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("cracked_dripstone_bricks",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DRIPSTONE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("dripstone_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DRIPSTONE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("dripstone_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DRIPSTONE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("dripstone_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> DRIPSTONE_TILES =
            Services.REGISTRY.registerBlockWithItem("dripstone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_DRIPSTONE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_dripstone_tiles",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> DRIPSTONE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("dripstone_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> DRIPSTONE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("dripstone_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> DRIPSTONE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("dripstone_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> DRIPSTONE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("dripstone_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.DRIPSTONE_BLOCK).requiresCorrectToolForDrops().strength(1.5F, 1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> DRIPSTONE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("dripstone_tile_wall",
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

    public static final BlockWithItemRegistryHandle<Block> POLISHED_CALCITE =
            Services.REGISTRY.registerBlockWithItem("polished_calcite",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_CALCITE_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_calcite_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_CALCITE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_calcite_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_CALCITE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_calcite_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_CALCITE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_calcite_button",
                    properties -> new ModButtonBlock(properties.sound(SoundType.CALCITE)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_CALCITE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_calcite_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE)
                            .sound(SoundType.CALCITE)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> CALCITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("calcite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_CALCITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("cracked_calcite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CALCITE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("calcite_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CALCITE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("calcite_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CALCITE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("calcite_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> CALCITE_TILES =
            Services.REGISTRY.registerBlockWithItem("calcite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CRACKED_CALCITE_TILES =
            Services.REGISTRY.registerBlockWithItem("cracked_calcite_tiles",
                    properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> CALCITE_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("calcite_tile_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CALCITE_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("calcite_tile_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> CALCITE_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("calcite_tile_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> CALCITE_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("calcite_tile_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CALCITE_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("calcite_tile_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(1.0F)), BlockItem::new);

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
                    properties -> new ModButtonBlock(properties
                            .sound(SoundType.BASALT)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_BASALT_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_basalt_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.COLOR_BLACK)
                            .sound(SoundType.BASALT)), BlockItem::new);

    //Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_SANDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("smooth_sandstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_SANDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("cut_sandstone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_SANDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("cut_sandstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_SANDSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("cut_sandstone_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_SANDSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("cut_sandstone_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.SAND)), BlockItem::new);

    //Red Sandstone Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_RED_SANDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("smooth_red_sandstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> CUT_RED_SANDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("cut_red_sandstone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> CUT_RED_SANDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("cut_red_sandstone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> CUT_RED_SANDSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("cut_red_sandstone_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> CUT_RED_SANDSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("cut_red_sandstone_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.SAND)), BlockItem::new);

    //Prismarine Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock>  PRISMARINE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("prismarine_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.DIAMOND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    //Dark Prismarine Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> DARK_PRISMARINE_WALL =
            Services.REGISTRY.registerBlockWithItem("dark_prismarine_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.DIAMOND).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    //Brick Blocks

    public static final BlockWithItemRegistryHandle<ModFenceBlock> BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("brick_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);


    //Resin Blocks

    public static final BlockWithItemRegistryHandle<ModSlabBlock> RESIN_SLAB =
            Services.REGISTRY.registerBlockWithItem("resin_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.RESIN)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> RESIN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("resin_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.RESIN)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RESIN_WALL =
            Services.REGISTRY.registerBlockWithItem("resin_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).
                            sound(SoundType.RESIN)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModFenceBlock> RESIN_BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("resin_brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().sound(SoundType.RESIN_BRICKS).strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> RESIN_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("resin_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().sound(SoundType.RESIN_BRICKS).strength(1.5F, 6.0F)), BlockItem::new);


    //Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> NETHER_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("nether_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F).sound(SoundType.NETHER_BRICKS)), BlockItem::new);

    //Red Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<ModFenceBlock> RED_NETHER_BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("red_nether_brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F).sound(SoundType.NETHER_BRICKS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> RED_NETHER_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("red_nether_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F).sound(SoundType.NETHER_BRICKS)), BlockItem::new);

    //Purpur Blocks

    public static final BlockWithItemRegistryHandle<ModFenceBlock> PURPUR_FENCE =
            Services.REGISTRY.registerBlockWithItem("purpur_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> PURPUR_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("purpur_gence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> PURPUR_WALL =
            Services.REGISTRY.registerBlockWithItem("purpur_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    //Quartz Blocks

    public static final BlockWithItemRegistryHandle<ModWallBlock> SMOOTH_QUARTZ_WALL =
            Services.REGISTRY.registerBlockWithItem("smooth_quartz_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModFenceBlock> QUARTZ_FENCE =
            Services.REGISTRY.registerBlockWithItem("quartz_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> QUARTZ_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("quartz_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> QUARTZ_WALL =
            Services.REGISTRY.registerBlockWithItem("quartz_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> QUARTZ_BUTTON =
            Services.REGISTRY.registerBlockWithItem("quartz_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> QUARTZ_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("quartz_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.QUARTZ)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<ModSlabBlock> QUARTZ_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("quartz_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> QUARTZ_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("quartz_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> QUARTZ_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("quartz_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(0.8F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> QUARTZ_ADORNED_BRICKS =
            Services.REGISTRY.registerBlockWithItem("quartz_adorned_bricks",
                    properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> QUARTZ_ADORNED_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("quartz_adorned_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> QUARTZ_ADORNED_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("quartz_adorned_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> QUARTZ_ADORNED_BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("quartz_adorned_brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> QUARTZ_ADORNED_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("quartz_adorned_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> QUARTZ_ADORNED_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("quartz_adorned_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);

    //Lapis Lazuli

    public static final BlockWithItemRegistryHandle<ModSlabBlock> LAPIS_SLAB =
            Services.REGISTRY.registerBlockWithItem("lapis_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<Block> CHISELED_LAPIS_BLOCK =
            Services.REGISTRY.registerBlockWithItem("chiseled_lapis_block",
                    properties -> new Block(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> LAPIS_STAIRS =
            Services.REGISTRY.registerBlockWithItem("lapis_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> LAPIS_FENCE =
            Services.REGISTRY.registerBlockWithItem("lapis_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> LAPIS_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("lapis_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> LAPIS_WALL =
            Services.REGISTRY.registerBlockWithItem("lapis_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> LAPIS_BUTTON =
            Services.REGISTRY.registerBlockWithItem("lapis_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> LAPIS_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("lapis_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.LAPIS)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> LAPIS_BRICKS =
            Services.REGISTRY.registerBlockWithItem("lapis_bricks",
                    properties -> new Block(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> LAPIS_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("lapis_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> LAPIS_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("lapis_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> LAPIS_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("lapis_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.LAPIS)
                            .requiresCorrectToolForDrops().strength(3.0F, 3.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> LAPIS_ADORNED_BRICKS =
            Services.REGISTRY.registerBlockWithItem("lapis_adorned_bricks",
                    properties -> new Block(properties.mapColor(MapColor.LAPIS).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> LAPIS_ADORNED_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("lapis_adorned_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.LAPIS).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> LAPIS_ADORNED_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("lapis_adorned_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.LAPIS).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> LAPIS_ADORNED_BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("lapis_adorned_brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.LAPIS).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> LAPIS_ADORNED_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("lapis_adorned_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.LAPIS).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> LAPIS_ADORNED_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("lapis_adorned_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.LAPIS).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);

    //Redstone

    public static final BlockWithItemRegistryHandle<ModRedstoneSlabBlock> REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("redstone_slab",
                    ModRedstoneSlabBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModRedstoneStairBlock> REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_stairs",
                    ModRedstoneStairBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModRedstoneWallBlock> REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("redstone_wall",
                    ModRedstoneWallBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModRedstoneButtonBlock> REDSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("redstone_button",
                    ModRedstoneButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModRedstonePressurePlateBlock> REDSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("redstone_pressure_plate",
                    ModRedstonePressurePlateBlock::new, BlockItem::new);

    //Coal

    public static final BlockWithItemRegistryHandle<ModSlabBlock> COAL_SLAB =
            Services.REGISTRY.registerBlockWithItem("coal_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COAL_STAIRS =
            Services.REGISTRY.registerBlockWithItem("coal_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> COAL_WALL =
            Services.REGISTRY.registerBlockWithItem("coal_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> POLISHED_COAL_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_coal_block",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_COAL_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_coal_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_COAL_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_coal_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> POLISHED_COAL_FENCE =
            Services.REGISTRY.registerBlockWithItem("polished_coal_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> POLISHED_COAL_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("polished_coal_fence_gate",
                    properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_COAL_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_coal_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModButtonBlock> POLISHED_COAL_BUTTON =
            Services.REGISTRY.registerBlockWithItem("polished_coal_button",
                    ModButtonBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModPressurePlateBlock> POLISHED_COAL_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("polished_coal_pressure_plate",
                    properties -> new ModPressurePlateBlock(properties.mapColor(MapColor.COLOR_BLACK)), BlockItem::new);


    public static final BlockWithItemRegistryHandle<Block> POLISHED_COAL_BRICKS =
            Services.REGISTRY.registerBlockWithItem("polished_coal_bricks",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> POLISHED_COAL_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_coal_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> POLISHED_COAL_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_coal_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> POLISHED_COAL_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_coal_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F)), BlockItem::new);


    public static final BlockWithItemRegistryHandle<Block> COAL_ADORNED_BRICKS =
            Services.REGISTRY.registerBlockWithItem("coal_adorned_bricks",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModSlabBlock> COAL_ADORNED_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("coal_adorned_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> COAL_ADORNED_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("coal_adorned_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceBlock> COAL_ADORNED_BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("coal_adorned_brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModFenceGateBlock> COAL_ADORNED_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("coal_adorned_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> COAL_ADORNED_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("coal_adorned_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);


    //Packed Ice

    public static final BlockWithItemRegistryHandle<ModSlabBlock> PACKED_ICE_SLAB =
            Services.REGISTRY.registerBlockWithItem("packed_ice_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.ICE).instrument(NoteBlockInstrument.CHIME)
                            .friction(0.98F).strength(0.5F).sound(SoundType.GLASS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> PACKED_ICE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("packed_ice_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.ICE).instrument(NoteBlockInstrument.CHIME)
                            .friction(0.98F).strength(0.5F).sound(SoundType.GLASS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> PACKED_ICE_WALL =
            Services.REGISTRY.registerBlockWithItem("packed_ice_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.ICE).instrument(NoteBlockInstrument.CHIME)
                            .friction(0.98F).strength(0.5F).sound(SoundType.GLASS)), BlockItem::new);

    //Blue Ice

    public static final BlockWithItemRegistryHandle<ModSlabBlock> BLUE_ICE_SLAB =
            Services.REGISTRY.registerBlockWithItem("blue_ice_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.ICE).instrument(NoteBlockInstrument.CHIME)
                            .friction(0.989F).strength(2.8F).sound(SoundType.GLASS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> BLUE_ICE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("blue_ice_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.ICE).instrument(NoteBlockInstrument.CHIME)
                            .friction(0.989F).strength(2.8F).sound(SoundType.GLASS)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BLUE_ICE_WALL =
            Services.REGISTRY.registerBlockWithItem("blue_ice_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.ICE).instrument(NoteBlockInstrument.CHIME)
                            .friction(0.989F).strength(2.8F).sound(SoundType.GLASS)), BlockItem::new);

    //Snow

    public static final BlockWithItemRegistryHandle<ModSlabBlock> SNOW_SLAB =
            Services.REGISTRY.registerBlockWithItem("snow_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.SNOW)
                            .requiresCorrectToolForDrops().strength(0.2F).sound(SoundType.SNOW)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> SNOW_STAIRS =
            Services.REGISTRY.registerBlockWithItem("snow_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.SNOW)
                            .requiresCorrectToolForDrops().strength(0.2F).sound(SoundType.SNOW)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> SNOW_WALL =
            Services.REGISTRY.registerBlockWithItem("snow_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SNOW)
                            .requiresCorrectToolForDrops().strength(0.2F).sound(SoundType.SNOW)), BlockItem::new);

    //Obsidian

    public static final BlockWithItemRegistryHandle<ModSlabBlock> OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("obsidian_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(50.0F, 1200.F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("obsidian_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(50.0F, 1200.F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("obsidian_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(50.0F, 1200.F)), BlockItem::new);

    //Crying Obsidian

    public static final BlockWithItemRegistryHandle<ModCryingObsidianSlabBlock> CRYING_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_slab",
                    ModCryingObsidianSlabBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModCryingObsidianStairBlock> CRYING_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_stairs",
                    ModCryingObsidianStairBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModCryingObsidianWallBlock> CRYING_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_wall",
                    ModCryingObsidianWallBlock::new, BlockItem::new);

    //Bone

    public static final BlockWithItemRegistryHandle<ModSlabBlock> BONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("bone_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.XYLOPHONE)
                            .requiresCorrectToolForDrops().strength(2.0F).sound(SoundType.BONE_BLOCK)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> BONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("bone_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.XYLOPHONE)
                            .requiresCorrectToolForDrops().strength(2.0F).sound(SoundType.BONE_BLOCK)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> BONE_WALL =
            Services.REGISTRY.registerBlockWithItem("bone_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.XYLOPHONE)
                            .requiresCorrectToolForDrops().strength(2.0F).sound(SoundType.BONE_BLOCK)), BlockItem::new);

    //Amethyst

    public static final BlockWithItemRegistryHandle<ModAmethystSlabBlock> AMETHYST_SLAB =
            Services.REGISTRY.registerBlockWithItem("amethyst_slab",
                    ModAmethystSlabBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModAmethystStairBlock> AMETHYST_STAIRS =
            Services.REGISTRY.registerBlockWithItem("amethyst_stair",
                    ModAmethystStairBlock::new, BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModAmethystWallBlock> AMETHYST_WALL =
            Services.REGISTRY.registerBlockWithItem("amethyst_wall",
                    ModAmethystWallBlock::new, BlockItem::new);

    //Glowstone

    public static final BlockWithItemRegistryHandle<ModSlabBlock> GLOWSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("glowstone_slab",
                    properties -> new ModSlabBlock(properties.instrument(NoteBlockInstrument.PLING).strength(0.3F)
                            .sound(SoundType.GLASS).lightLevel((statex) -> 15).isRedstoneConductor(ModBlocks::never)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> GLOWSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("glowstone_stairs",
                    properties -> new ModStairBlock(properties.instrument(NoteBlockInstrument.PLING).strength(0.3F)
                            .sound(SoundType.GLASS).lightLevel((statex) -> 15).isRedstoneConductor(ModBlocks::never)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> GLOWSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("glowstone_wall",
                    properties -> new ModWallBlock(properties.instrument(NoteBlockInstrument.PLING).strength(0.3F)
                            .sound(SoundType.GLASS).lightLevel((statex) -> 15).isRedstoneConductor(ModBlocks::never)), BlockItem::new);

    //Raw Iron

    public static final BlockWithItemRegistryHandle<ModSlabBlock> RAW_IRON_SLAB =
            Services.REGISTRY.registerBlockWithItem("raw_iron_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> RAW_IRON_STAIRS =
            Services.REGISTRY.registerBlockWithItem("raw_iron_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RAW_IRON_WALL =
            Services.REGISTRY.registerBlockWithItem("raw_iron_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);

    //Raw Copper

    public static final BlockWithItemRegistryHandle<ModSlabBlock> RAW_COPPER_SLAB =
            Services.REGISTRY.registerBlockWithItem("raw_copper_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> RAW_COPPER_STAIRS =
            Services.REGISTRY.registerBlockWithItem("raw_copper_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RAW_COPPER_WALL =
            Services.REGISTRY.registerBlockWithItem("raw_copper_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);

    //Raw Gold

    public static final BlockWithItemRegistryHandle<ModSlabBlock> RAW_GOLD_SLAB =
            Services.REGISTRY.registerBlockWithItem("raw_gold_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModStairBlock> RAW_GOLD_STAIRS =
            Services.REGISTRY.registerBlockWithItem("raw_gold_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<ModWallBlock> RAW_GOLD_WALL =
            Services.REGISTRY.registerBlockWithItem("raw_gold_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops().strength(5.0F, 6.0F)), BlockItem::new);

    //Malachite Blocks

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("malachite_block",
            properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).requiresCorrectToolForDrops().strength(1.5F, 6.0F)),
                    BlockItem::new);

    public static final BlockWithItemRegistryHandle<DropExperienceBlock> MALACHITE_ORE =
            Services.REGISTRY.registerBlockWithItem("malachite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0,3),properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.7F, 8.0F)), BlockItem::new);
    public static final BlockWithItemRegistryHandle<DropExperienceBlock> DEEPSLATE_MALACHITE_ORE =
            Services.REGISTRY.registerBlockWithItem("deepslate_malachite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0,3),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.9F, 10.0F).sound(SoundType.DEEPSLATE)), BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> CHISELED_MALACHITE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("chiseled_malachite_block",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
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
            properties -> new ModFenceGateBlock(ModWoodTypes.STONE, properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).sound(SoundType.STONE)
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
            properties -> new ModDoorBlock(ModBlockSetTypes.STONES, properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).sound(SoundType.STONE)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModTrapdoorBlock> MALACHITE_TRAPDOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_trapdoor",
            properties -> new ModTrapdoorBlock(ModBlockSetTypes.STONES,properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).sound(SoundType.STONE)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    public static BlockWithItemRegistryHandle<Block> MALACHITE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("malachite_bricks",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("malachite_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModStairBlock> MALACHITE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("malachite_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("malachite_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops().strength(1.5F, 6.0F)), BlockItem::new);

    public static BlockWithItemRegistryHandle<Block> MALACHITE_ADORNED_BRICKS =
            Services.REGISTRY.registerBlockWithItem("malachite_adorned_bricks",
                    properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_ADORNED_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("malachite_adorned_brick_slab",
                    properties -> new ModSlabBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModStairBlock> MALACHITE_ADORNED_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("malachite_adorned_brick_stairs",
                    properties -> new ModStairBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_ADORNED_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("malachite_adorned_brick_wall",
                    properties -> new ModWallBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModFenceBlock> MALACHITE_ADORNED_BRICK_FENCE =
            Services.REGISTRY.registerBlockWithItem("malachite_adorned_brick_fence",
                    properties -> new ModFenceBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
    public static BlockWithItemRegistryHandle<ModFenceGateBlock> MALACHITE_ADORNED_BRICK_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("malachite_adorned_brick_fence_gate",
                    properties -> new ModFenceGateBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.NETHER_BRICKS)
                            .requiresCorrectToolForDrops().strength(2.0F, 6.0F)), BlockItem::new);
}