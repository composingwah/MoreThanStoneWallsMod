package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.properties.WoodType;

public class SWFenceGateBlock extends FenceGateBlock {
    public SWFenceGateBlock(WoodType type, Properties properties) {
        super(type, properties.forceSolidOn());
    }
}
