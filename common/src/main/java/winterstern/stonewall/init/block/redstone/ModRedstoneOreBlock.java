package winterstern.stonewall.init.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ModRedstoneOreBlock extends RedStoneOreBlock {
    IntProvider provider = ConstantInt.of(0);

    public ModRedstoneOreBlock(IntProvider intProvider, Properties properties) {
        super(properties.randomTicks().lightLevel((state) -> (Boolean)state.getValue(BlockStateProperties.LIT) ? 9 : 0));
        this.registerDefaultState((BlockState)this.defaultBlockState().setValue(LIT, false));

        provider = intProvider;
    }

    @Override
    protected void spawnAfterBreak(BlockState state, ServerLevel level, BlockPos pos, ItemStack tool, boolean dropExperience) {
        super.spawnAfterBreak(state, level, pos, tool, dropExperience);
        if (dropExperience) {
            this.tryDropExperience(level, pos, tool, provider);
        }

    }
}
