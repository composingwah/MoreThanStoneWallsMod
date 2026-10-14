package winterstern.stonewall.init.block.magma;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import org.jspecify.annotations.Nullable;
import winterstern.stonewall.init.block.ModFenceGateBlock;
import winterstern.stonewall.init.various.ModWoodTypes;

public class ModMagmaFenceGateBlock extends ModFenceGateBlock {
    public ModMagmaFenceGateBlock(Properties properties) {
        super(ModWoodTypes.NETHERRACK,
                properties
                        .mapColor(MapColor.NETHER)
                        .instrument(NoteBlockInstrument.BASEDRUM)
                        .requiresCorrectToolForDrops()
                        .lightLevel((statex) -> 3)
                        .strength(0.5F)
                        .isValidSpawn((statex, blockGetter, blockPos, entityType) -> entityType.fireImmune())
                        .postProcess(ModMagmaBlock::postProcessAbove)
                        .emissiveRendering(ModMagmaBlock::always)
        );
    }

    private static boolean always(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return true;
    }

    private static @Nullable BlockPos postProcessAbove(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return pos.above();
    }

    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        if (!entity.isSteppingCarefully() && entity instanceof LivingEntity) {
            entity.hurt(level.damageSources().hotFloor(), 1.0F);
        }

        super.stepOn(level, pos, onState, entity);
    }
}
