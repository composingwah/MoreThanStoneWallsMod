package winterstern.stonewall.init.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import winterstern.stonewall.init.block.SWButtonBlock;
import winterstern.stonewall.init.various.SWBlockSetTypes;

public class SWRedstoneButtonBlock extends SWButtonBlock {
    public SWRedstoneButtonBlock(int ticksToStayPressed, Properties properties) {
        super(SWBlockSetTypes.REDSTONE,
                ticksToStayPressed,
                properties.sound(SoundType.METAL));
    }
    public SWRedstoneButtonBlock(Properties properties) {
        super(SWBlockSetTypes.REDSTONE,
                20,
                properties.sound(SoundType.METAL));
    }

    protected int getSignal(final BlockState state, final BlockGetter level, final BlockPos pos, final Direction direction) {
        return (Boolean)state.getValue(POWERED) ? 0 : 15;
    }
}