package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBlock;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public class ModWallBlock extends WallBlock {
    public ModWallBlock(BlockWithItemRegistryHandle<Block> block) {
        super(block.block().get().properties());
    }
    public ModWallBlock(Block block) {
        super(block.properties());
    }
    public ModWallBlock(Properties properties) {
        super(properties);
    }
}
