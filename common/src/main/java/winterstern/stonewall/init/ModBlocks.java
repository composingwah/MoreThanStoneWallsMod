package winterstern.stonewall.init;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.WoodType;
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

    public static BlockWithItemRegistryHandle<WallBlock> EXAMPLE_WALL = Services.REGISTRY.registerBlockWithItem("example_wall",
            properties -> new WallBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties.stacksTo(32)));

    public static BlockWithItemRegistryHandle<SlabBlock> EXAMPLE_SLAB = Services.REGISTRY.registerBlockWithItem("example_slab",
            properties -> new SlabBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            ((block, properties) -> new BlockItem(block, properties.stacksTo(32))));

    /*
    public static BlockWithItemRegistryHandle<FenceBlock> EXAMPLE_FENCE = Services.REGISTRY.registerBlockWithItem("example_fence",
            properties -> new FenceBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties.stacksTo(32)));

     */

   /*
   public static BlockWithItemRegistryHandle<FenceGateBlock> EXAMPLE_FENCE_GATE = Services.REGISTRY.registerBlockWithItem("example_fence_gate",
            properties -> new FenceGateBlock(WoodType.OAK, properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties.stacksTo(32)));

    */

    /*
    public static BlockWithItemRegistryHandle<StairBlock> EXAMPLE_STAIR = Services.REGISTRY.registerBlockWithItem("example_stair",
            properties -> new StairBlock(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            ((block, properties) -> new BlockItem(block, properties.stacksTo(32))));
     */

}
