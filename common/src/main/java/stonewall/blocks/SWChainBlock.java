package stonewall.blocks;

import net.minecraft.world.level.block.ChainBlock;

@SuppressWarnings("unused")
public class SWChainBlock extends ChainBlock {
    public SWChainBlock(Properties properties) {
        super(properties.noOcclusion());
    }
}
