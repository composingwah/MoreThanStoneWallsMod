package masons_dream.blocks;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class MDDoorBlock extends DoorBlock {
    public MDDoorBlock(BlockSetType type, Properties properties) {
        super(type, properties.noOcclusion());
    }
}
