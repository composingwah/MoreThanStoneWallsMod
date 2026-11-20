package winterstern.stonewall.init.block.gem;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

public class SWGemClusterBlock extends AmethystClusterBlock {

    public SWGemClusterBlock(float height, float width, BlockBehaviour.Properties properties) {
        super(height,
                width,
                properties
                        .forceSolidOn()
                        .noOcclusion()
                        .pushReaction(PushReaction.DESTROY)
        );
        this.registerDefaultState((BlockState) ((BlockState) this.defaultBlockState().setValue(WATERLOGGED, false)).setValue(FACING, Direction.UP));
    }
}
