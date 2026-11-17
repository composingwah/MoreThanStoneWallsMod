package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class SWDoorBlock extends DoorBlock {
    public SWDoorBlock(BlockSetType type, Properties properties) {
        super(type, properties.noOcclusion());
    }
}
