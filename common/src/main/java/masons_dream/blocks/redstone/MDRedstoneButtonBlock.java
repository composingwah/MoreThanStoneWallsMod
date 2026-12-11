package masons_dream.blocks.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import masons_dream.blocks.MDButtonBlock;
import masons_dream.various.MDBlockSetTypes;

public class MDRedstoneButtonBlock extends MDButtonBlock {
    @SuppressWarnings("unused")
    public MDRedstoneButtonBlock(int ticksToStayPressed, Properties properties) {
        super(MDBlockSetTypes.REDSTONE,
                ticksToStayPressed,
                properties.sound(SoundType.METAL));
    }
    public MDRedstoneButtonBlock(Properties properties) {
        super(MDBlockSetTypes.REDSTONE,
                20,
                properties.sound(SoundType.METAL));
    }

    @SuppressWarnings("NullableProblems")
    protected int getSignal(final BlockState state, final BlockGetter level, final BlockPos pos, final Direction direction) {
        return state.getValue(POWERED) ? 0 : 15;
    }
}