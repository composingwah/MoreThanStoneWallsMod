package winterstern.stonewall.init.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.PoweredBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public class ModRedstoneBlock extends PoweredBlock {
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    private int signalStrength = 15;

    public ModRedstoneBlock(Properties properties, int signal) {
        super(properties.mapColor(MapColor.FIRE)
                .sound(SoundType.METAL).isRedstoneConductor(ModRedstoneBlock::never)
                .requiresCorrectToolForDrops().strength(5.0F, 6.0F));
        signalStrength = signal;
    }
    public ModRedstoneBlock(Properties properties) {
        super(properties.mapColor(MapColor.FIRE)
                .sound(SoundType.METAL).isRedstoneConductor(ModRedstoneBlock::never)
                .requiresCorrectToolForDrops().strength(5.0F, 6.0F));
    }

    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return signalStrength;
    }
}
