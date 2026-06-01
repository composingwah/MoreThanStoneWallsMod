package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ModStairBlock extends StairBlock {
    public ModStairBlock(Properties properties) {
        super(Blocks.STONE_STAIRS.defaultBlockState(), properties);
    }
    public ModStairBlock(BlockState defaultBlockState, Properties properties) {
        super(defaultBlockState, properties);
    }
}
