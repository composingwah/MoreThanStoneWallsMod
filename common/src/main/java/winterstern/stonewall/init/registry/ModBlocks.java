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

    public static final BlockWithItemRegistryHandle<Block> EXAMPLE_BLOCK = Services.REGISTRY.registerBlockWithItem("example_block",
            properties -> new Block(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties.stacksTo(16)));

    public static BlockWithItemRegistryHandle<ModFenceBlock> EXAMPLE_FENCE = Services.REGISTRY.registerBlockWithItem("example_fence",
            properties -> new ModFenceBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModFenceGateBlock> EXAMPLE_FENCE_GATE = Services.REGISTRY.registerBlockWithItem("example_fence_gate",
            properties -> new ModFenceGateBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModSlabBlock> EXAMPLE_SLAB = Services.REGISTRY.registerBlockWithItem("example_slab",
            properties -> new ModSlabBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

    public static BlockWithItemRegistryHandle<ModStairBlock> EXAMPLE_STAIR = Services.REGISTRY.registerBlockWithItem("example_stairs",
            properties -> new ModStairBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (BlockItem::new));

    public static BlockWithItemRegistryHandle<ModWallBlock> EXAMPLE_WALL = Services.REGISTRY.registerBlockWithItem("example_wall",
            properties -> new ModWallBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            BlockItem::new);

}
