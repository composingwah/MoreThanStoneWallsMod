package winterstern.stonewall.init.block.gem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.PushReaction;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Supplier;

public class SWBuddingGemBlock extends SWGemBlock{

    public static final int GROWTH_CHANCE = 5;
    private static final Direction[] DIRECTIONS = Direction.values();

    private final Supplier<AmethystClusterBlock> smallBud;
    private final Supplier<AmethystClusterBlock> mediumBud;
    private final Supplier<AmethystClusterBlock> largeBud;
    private final Supplier<AmethystClusterBlock> cluster;

    public SWBuddingGemBlock(Properties properties,
                             Supplier<AmethystClusterBlock> smallBud,
                             Supplier<AmethystClusterBlock> mediumBud,
                             Supplier<AmethystClusterBlock> largeBud,
                             Supplier<AmethystClusterBlock> cluster) {
        super(properties
                .randomTicks()
                .pushReaction(PushReaction.DESTROY)
        );
        this.smallBud = smallBud;
        this.mediumBud = mediumBud;
        this.largeBud = largeBud;
        this.cluster = cluster;
    }

    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction growDirection = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            BlockPos growPos = pos.relative(growDirection);
            BlockState relativeState = level.getBlockState(growPos);
            Block nextStage = null;
            if (smallBud != null && mediumBud != null && largeBud != null && cluster != null) {
                AmethystClusterBlock small = smallBud.get();
                AmethystClusterBlock medium = mediumBud.get();
                AmethystClusterBlock large = largeBud.get();
                AmethystClusterBlock full = cluster.get();
                if (canClusterGrowAtState(relativeState)) {
                    nextStage = small;
                } else if (relativeState.is(small) && relativeState.getValue(SWGemClusterBlock.FACING) == growDirection) {
                    nextStage = medium;
                } else if (relativeState.is(medium) && relativeState.getValue(SWGemClusterBlock.FACING) == growDirection) {
                    nextStage = large;
                } else if (relativeState.is(large) && relativeState.getValue(SWGemClusterBlock.FACING) == growDirection) {
                    nextStage = full;
                }
            }

            if (nextStage != null) {
                BlockState targetState = (BlockState) ((BlockState) nextStage.defaultBlockState()
                        .setValue(SWGemClusterBlock.FACING, growDirection))
                        .setValue(SWGemClusterBlock.WATERLOGGED, relativeState.getFluidState().is(Fluids.WATER));
                level.setBlockAndUpdate(growPos, targetState);
            }
        }
    }

    public static boolean canClusterGrowAtState(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().isFull();
    }
}
