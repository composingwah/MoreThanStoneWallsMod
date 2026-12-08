package stonewall.blocks;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;

public class SWStairBlock extends StairBlock {
    public SWStairBlock(Properties properties) {
        super(Blocks.STONE_STAIRS.defaultBlockState(), properties);
    }
}
