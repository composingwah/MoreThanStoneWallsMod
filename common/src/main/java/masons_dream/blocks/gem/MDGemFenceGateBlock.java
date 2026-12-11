package masons_dream.blocks.gem;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.BlockHitResult;
import masons_dream.blocks.MDFenceGateBlock;
import masons_dream.various.MDWoodTypes;

public class MDGemFenceGateBlock extends MDFenceGateBlock {
    public MDGemFenceGateBlock(Properties properties) {
        super(MDWoodTypes.AMETHYST,
                properties);
    }
    public MDGemFenceGateBlock(Properties properties, WoodType type) {
        super(type,
                properties);
    }

    @SuppressWarnings({"NullableProblems"})
    protected void onProjectileHit(final Level level, final BlockState state, final BlockHitResult hitResult, final Projectile projectile) {
        if (!level.isClientSide()) {
            BlockPos hitPos = hitResult.getBlockPos();
            level.playSound(null,
                    hitPos,
                    SoundEvents.AMETHYST_BLOCK_CHIME,
                    SoundSource.BLOCKS,
                    1.0F,
                    0.5F + level.getRandom().nextFloat() * 1.2F);
        }
    }
}
