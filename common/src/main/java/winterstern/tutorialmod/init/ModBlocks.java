package winterstern.tutorialmod.init;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import winterstern.tutorialmod.services.Services;
import winterstern.tutorialmod.services.util.BlockWithItemRegistryHandle;

public final class ModBlocks {
    private ModBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final BlockWithItemRegistryHandle<Block> EXAMPLE_BLOCK = Services.REGISTRY.registerBlockWithItem("example_block",
            properties -> new Block(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties.stacksTo(16)));
}
