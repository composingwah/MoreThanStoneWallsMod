package masons_dream.blocks;

import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.properties.WoodType;

public class MDFenceGateBlock extends FenceGateBlock {
    public MDFenceGateBlock(WoodType type, Properties properties) {
        super(type, properties.forceSolidOn());
    }
}
