package winterstern.stonewall.init.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.init.block.ModPressurePlateBlock;

public class ModRedstonePressurePlateBlock extends ModPressurePlateBlock {
    public ModRedstonePressurePlateBlock(Properties properties) {
        super(properties.mapColor(MapColor.FIRE).sound(SoundType.METAL));
    }

    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return ((int) 15 - this.getSignalForState(state));
    }

    protected int getPressedTime() {
        return 1;
    }
}