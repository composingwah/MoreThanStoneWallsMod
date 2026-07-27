package winterstern.stonewall.init.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.init.block.ModSlabBlock;

public class ModRedstoneSlabBlock extends ModSlabBlock {
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    private final int signalStrength;

    public ModRedstoneSlabBlock(Properties properties, int signal) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
                .isRedstoneConductor(ModRedstoneSlabBlock::never)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
        );
        signalStrength = signal;
    }
    public ModRedstoneSlabBlock(Properties properties) {
        super(properties
                .mapColor(MapColor.FIRE)
                .sound(SoundType.METAL)
                .isRedstoneConductor(ModRedstoneSlabBlock::never)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
        );
        signalStrength = 15;
    }
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return signalStrength;
    }
}
