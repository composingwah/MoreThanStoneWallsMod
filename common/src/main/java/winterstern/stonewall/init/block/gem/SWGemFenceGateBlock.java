package winterstern.stonewall.init.block.gem;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import winterstern.stonewall.init.block.SWFenceGateBlock;
import winterstern.stonewall.init.various.SWWoodTypes;

public class SWGemFenceGateBlock extends SWFenceGateBlock {
    public SWGemFenceGateBlock(Properties properties) {
        super(SWWoodTypes.AMETHYST,
                properties);
    }
    public SWGemFenceGateBlock(Properties properties, WoodType type) {
        super(type,
                properties);
    }

    protected void onProjectileHit(final Level level, final BlockState state, final BlockHitResult hitResult, final Projectile projectile) {
        if (!level.isClientSide()) {
            BlockPos hitPos = hitResult.getBlockPos();
            level.playSound((Entity)null,
                    hitPos,
                    SoundEvents.AMETHYST_BLOCK_CHIME,
                    SoundSource.BLOCKS,
                    1.0F,
                    0.5F + level.getRandom().nextFloat() * 1.2F);
        }
    }
}
