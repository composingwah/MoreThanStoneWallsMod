package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class ModDoorBlock extends DoorBlock {
    public ModDoorBlock(BlockSetType type, Properties properties) {
        super(type, properties);
    }
    public ModDoorBlock(Properties properties) {
        super(BlockSetType.BAMBOO, properties);
    }
}
