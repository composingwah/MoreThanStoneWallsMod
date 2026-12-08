package stonewall.blocks.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import stonewall.blocks.SWSlabBlock;

public class SWRedstoneSlabBlock extends SWSlabBlock {
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    private final int signalStrength;

    public SWRedstoneSlabBlock(Properties properties, int signal) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
                .isRedstoneConductor(SWRedstoneSlabBlock::never)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
        );
        signalStrength = signal;
    }
    public SWRedstoneSlabBlock(Properties properties) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
                .isRedstoneConductor(SWRedstoneSlabBlock::never)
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
