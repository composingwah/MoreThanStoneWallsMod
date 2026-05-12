package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class ModPressurePlateBlock extends PressurePlateBlock {
    public ModPressurePlateBlock(BlockSetType type, Properties properties) {
        super(type, properties);
    }
    public ModPressurePlateBlock(Properties properties) {
        super(BlockSetType.BAMBOO, properties);
    }
}
