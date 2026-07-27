package winterstern.stonewall.init.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import winterstern.stonewall.init.block.ModButtonBlock;
import winterstern.stonewall.init.various.ModBlockSetTypes;

public class ModRedstoneButtonBlock extends ModButtonBlock {
    public ModRedstoneButtonBlock(int ticksToStayPressed, Properties properties) {
        super(ModBlockSetTypes.REDSTONE,
                ticksToStayPressed,
                properties.sound(SoundType.METAL));
    }
    public ModRedstoneButtonBlock(Properties properties) {
        super(ModBlockSetTypes.REDSTONE,
                20,
                properties.sound(SoundType.METAL));
    }

    protected int getSignal(final BlockState state, final BlockGetter level, final BlockPos pos, final Direction direction) {
        return (Boolean)state.getValue(POWERED) ? 0 : 15;
    }
}