package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class ModTrapdoorBlock extends TrapDoorBlock {
    public ModTrapdoorBlock(BlockSetType type, Properties properties) {
        super(type, properties.noOcclusion());
    }
    public ModTrapdoorBlock(Properties properties) {
        super(BlockSetType.BAMBOO, properties.noOcclusion());
    }
}
