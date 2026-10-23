package winterstern.stonewall.init.block.cryingObsidian;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import winterstern.stonewall.init.block.ModSlabBlock;

public class ModCryingObsidianSlabBlock extends ModSlabBlock {

    public ModCryingObsidianSlabBlock(BlockBehaviour.Properties properties) {
        super(properties
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(50.0F, 1200.F)
                .lightLevel((statex) -> 10)
        );
    }
    public ModCryingObsidianSlabBlock(BlockBehaviour.Properties properties, int lightLevel) {
        super(properties
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(50.0F, 1200.F)
                .lightLevel((statex) -> lightLevel)
        );
    }

    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction dir = Direction.getRandom(random);
            if (dir != Direction.UP) {
                BlockPos relativePos = pos.relative(dir);
                BlockState blockState = level.getBlockState(relativePos);
                if (!state.canOcclude() || !blockState.isFaceSturdy(level, relativePos, dir.getOpposite())) {
                    double xOffset = dir.getStepX() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepX() * 0.6;
                    double yOffset = dir.getStepY() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepY() * 0.6;
                    double zOffset = dir.getStepZ() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepZ() * 0.6;
                    level.addParticle(ParticleTypes.DRIPPING_OBSIDIAN_TEAR, (double) pos.getX() + xOffset, (double) pos.getY() + yOffset, (double) pos.getZ() + zOffset, 0.0F, 0.0F, 0.0F);
                }
            }
        }
    }
}
