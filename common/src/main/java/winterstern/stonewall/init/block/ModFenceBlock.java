package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public class ModFenceBlock extends FenceBlock {
    public ModFenceBlock(BlockWithItemRegistryHandle<Block> block) {
        super(block.block().get().properties());
    }
    public ModFenceBlock(Block block) {
        super(block.properties());
    }
    public ModFenceBlock(Properties properties) {
        super(properties);
    }
}
