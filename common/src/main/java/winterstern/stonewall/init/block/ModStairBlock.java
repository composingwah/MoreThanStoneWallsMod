package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public class ModStairBlock extends StairBlock {
    public ModStairBlock(BlockWithItemRegistryHandle<Block> block) {
        super(block.block().get().defaultBlockState(), block.block().get().properties());
    }
    public ModStairBlock(Block block) {
        super(block.defaultBlockState(), block.properties());
    }
    public ModStairBlock(Properties properties) {
        super(Blocks.STONE_STAIRS.defaultBlockState(), properties);
    }
}
