package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class SWTrapdoorBlock extends TrapDoorBlock {
    public SWTrapdoorBlock(BlockSetType type, Properties properties) {
        super(type, properties.noOcclusion());
    }
}
