package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.ChainBlock;

public class SWChainBlock extends ChainBlock {
    public SWChainBlock(Properties properties) {
        super(properties.noOcclusion());
    }
}
