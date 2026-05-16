package winterstern.stonewall.init.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public final class ModBlocks {
    private ModBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_BLOCK = Services.REGISTRY.registerBlockWithItem("malachite_block",
            properties -> new Block(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties));

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_ORE = Services.REGISTRY.registerBlockWithItem("malachite_ore",
            properties -> new Block(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static final BlockWithItemRegistryHandle<Block> MALACHITE_DEEPSLATE_ORE = Services.REGISTRY.registerBlockWithItem("malachite_deepslate_ore",
            properties -> new Block(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModSlabBlock> MALACHITE_SLAB = Services.REGISTRY.registerBlockWithItem("malachite_slab",
            properties -> new ModSlabBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModStairBlock> MAlACHITE_STAIRS = Services.REGISTRY.registerBlockWithItem("malachite_stairs",
            properties -> new ModStairBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (BlockItem::new));

    public static BlockWithItemRegistryHandle<ModFenceBlock> MALACHITE_FENCE = Services.REGISTRY.registerBlockWithItem("malachite_fence",
            properties -> new ModFenceBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModFenceGateBlock> MALACHITE_FENCE_GATE = Services.REGISTRY.registerBlockWithItem("malachite_fence_gate",
            properties -> new ModFenceGateBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModWallBlock> MALACHITE_WALL = Services.REGISTRY.registerBlockWithItem("malachite_wall",
            properties -> new ModWallBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModButtonBlock> MALACHITE_BUTTON = Services.REGISTRY.registerBlockWithItem("malachite_button",
            properties -> new ModButtonBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModPressurePlateBlock> MALACHITE_PRESSURE_PLATE = Services.REGISTRY.registerBlockWithItem("malachite_pressure_plate",
            properties -> new ModPressurePlateBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModDoorBlock> MALACHITE_DOOR = Services.REGISTRY.registerBlockWithItem("malachite_door",
            properties -> new ModDoorBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops().noOcclusion()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModTrapdoorBlock> MALACHITE_TRAPDOOR = Services.REGISTRY.registerBlockWithItem("malachite_trapdoor",
            properties -> new ModTrapdoorBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops().noOcclusion()),
            BlockItem::new);
}