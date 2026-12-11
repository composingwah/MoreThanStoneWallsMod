package masons_dream.blocks.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import masons_dream.blocks.MDStairBlock;

public class MDRedstoneStairBlock extends MDStairBlock {
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    private final int signalStrength;

    public MDRedstoneStairBlock(Properties properties, int signal) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
                .isRedstoneConductor(MDRedstoneStairBlock::never)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
        );
        signalStrength = signal;
    }
    public MDRedstoneStairBlock(Properties properties) {
        super(properties.mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
                .isRedstoneConductor(MDRedstoneStairBlock::never)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
        );
        signalStrength = 15;
    }

    @SuppressWarnings("NullableProblems")
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @SuppressWarnings("NullableProblems")
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return signalStrength;
    }
}
