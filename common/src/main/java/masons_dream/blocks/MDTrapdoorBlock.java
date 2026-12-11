package masons_dream.blocks;

import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class MDTrapdoorBlock extends TrapDoorBlock {
    public MDTrapdoorBlock(BlockSetType type, Properties properties) {
        super(type, properties.noOcclusion());
    }
}
