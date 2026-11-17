package winterstern.stonewall.mixin;

import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import winterstern.stonewall.init.item.SWBiomeStaffItem;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerGamePacketListenerImplMixin {

    @Shadow
    public ServerPlayer player;

    @Unique private boolean stonewall$wasUseAction = false; // will be true if "right-click"-use

    @Inject(method = "handleUseItem", at = @At("HEAD"))
    private void stonewall$onUseItem(ServerboundUseItemPacket packet, CallbackInfo ci) {
        this.stonewall$wasUseAction = true;
    }

    @Inject(method = "handleUseItemOn", at = @At("HEAD"))
    private void stonewall$onUseItemOn(ServerboundUseItemOnPacket packet, CallbackInfo ci) {
        this.stonewall$wasUseAction = true;
    }

    @Inject(method = "handleAnimate", at = @At("TAIL"))
    private void stonewall$onHandleAnimate(ServerboundSwingPacket packet, CallbackInfo ci) {
        boolean wasUse = this.stonewall$wasUseAction;
        this.stonewall$wasUseAction = false;

        if (wasUse) return;

        ItemStack stack = this.player.getItemInHand(packet.getHand());
        if (stack.getItem() instanceof SWBiomeStaffItem biomeStaffItem && this.player.isShiftKeyDown()) {
            biomeStaffItem.biomeStaffSwing(stack, this.player);
        }
    }
}
