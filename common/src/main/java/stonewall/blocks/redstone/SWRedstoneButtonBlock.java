package stonewall.blocks.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import stonewall.blocks.SWButtonBlock;
import stonewall.various.SWBlockSetTypes;

public class SWRedstoneButtonBlock extends SWButtonBlock {
    @SuppressWarnings("unused")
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

    @SuppressWarnings("NullableProblems")
    protected int getSignal(final BlockState state, final BlockGetter level, final BlockPos pos, final Direction direction) {
        return state.getValue(POWERED) ? 0 : 15;
    }
}