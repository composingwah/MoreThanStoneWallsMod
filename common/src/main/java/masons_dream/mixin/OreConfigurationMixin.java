package masons_dream.mixin;


import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import masons_dream.config.MDConfigAccess;
import masons_dream.services.Services;
import masons_dream.worldgen.MasonsDreamOreGenUtils;

import java.util.List;

@Mixin(OreConfiguration.class)
public class OreConfigurationMixin {

    @SuppressWarnings("ConstantValue")
    @ModifyVariable(
            method = "<init>(Ljava/util/List;IF)V",
            at = @At("HEAD"), argsOnly = true
    )
    private static List<OreConfiguration.TargetBlockState> modifyTargets(List<OreConfiguration.TargetBlockState> targetBlockStates) {
        if (Services.PLATFORM.isDatagenEnvironment()) return targetBlockStates;
        if (Services.PLATFORM.isInitialized()) { // Prevents errors if mod is not yet initialized
            if (MDConfigAccess.generateMoreOreVariants()) { // if vanilla Ore generation should be touched
                var newTargets = MasonsDreamOreGenUtils.getNewTargets(targetBlockStates);
                if (newTargets != null) return newTargets;
            }
        }
        return targetBlockStates;
    }
}