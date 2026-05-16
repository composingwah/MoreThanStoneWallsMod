package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.ChainBlock;

public class ModChainBlock extends ChainBlock {
    public ModChainBlock(Properties properties) {
        super(properties.noOcclusion());
    }
}
