package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.properties.WoodType;
import winterstern.stonewall.init.various.ModWoodTypes;

public class ModFenceGateBlock extends FenceGateBlock {
    public ModFenceGateBlock(WoodType type, Properties properties) {
        super(type, properties.forceSolidOn());
    }
}
