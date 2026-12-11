package masons_dream.blocks;

import net.minecraft.world.level.block.ChainBlock;

@SuppressWarnings("unused")
public class MDChainBlock extends ChainBlock {
    public MDChainBlock(Properties properties) {
        super(properties.noOcclusion());
    }
}
