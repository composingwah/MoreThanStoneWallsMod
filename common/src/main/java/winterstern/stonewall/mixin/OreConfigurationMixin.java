package winterstern.stonewall.mixin;


import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import winterstern.stonewall.Constants;
import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.init.registry.ModConfigs;import winterstern.stonewall.services.Services;import winterstern.stonewall.worldgen.OreGenUtils;

import java.util.List;

@Mixin(OreConfiguration.class)
public class OreConfigurationMixin {

    @ModifyVariable(
            method = "<init>(Ljava/util/List;IF)V",
            at = @At("HEAD"), argsOnly = true, name = "targetBlockStates"
    )
    private static List<OreConfiguration.TargetBlockState> modifyTargets(List<OreConfiguration.TargetBlockState> targetBlockStates) {
        if (Services.PLATFORM.isInitialized()) { // Prevents errors if mod is not yet initialized
            if (ConfigAccess.generateMoreOreVariants()) { // if vanilla Ore generation should be touched
                var newTargets = OreGenUtils.getNewTargets(targetBlockStates);
                if (newTargets != null) return newTargets;
            }
        }
        return targetBlockStates;
    }
}