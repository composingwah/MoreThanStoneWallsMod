package masons_dream.blocks.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import masons_dream.blocks.MDPressurePlateBlock;

public class MDRedstonePressurePlateBlock extends MDPressurePlateBlock {

    private final int pressedTime;

    @SuppressWarnings("unused")
    public MDRedstonePressurePlateBlock(Properties properties, int ticksToStayPressed) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
        );
        pressedTime = ticksToStayPressed;
    }
    public MDRedstonePressurePlateBlock(Properties properties) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
        );
        pressedTime = 1;
    }

    @SuppressWarnings("NullableProblems")
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return (15 - this.getSignalForState(state));
    }

    protected int getPressedTime() {
        return pressedTime;
    }
}