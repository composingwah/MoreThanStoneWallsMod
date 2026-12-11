package masons_dream.mixin;

import net.minecraft.SharedConstants;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import masons_dream.Constants;
import masons_dream.services.Services;

@Mixin(TitleScreen.class)
public class MixinTitleScreen {
    @Unique
    boolean _26_1_2_Stonewall$showTitleMessage = true;

    @Inject(at = @At("HEAD"), method = "init()V")
    private void init(CallbackInfo info) {
        if (_26_1_2_Stonewall$showTitleMessage && Services.PLATFORM.isDevelopmentEnvironment()) {
            Constants.LOG.info("This line is printed by a Mason's Dream mixin from NeoForge!");
            Constants.LOG.info("MC Version: {}", SharedConstants.getCurrentVersion().name());
            _26_1_2_Stonewall$showTitleMessage = false;

        }

    }
}