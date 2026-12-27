package us.movy.moondlc.mixin;

import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_772;
import us.m0vy.moondlc.m0vyguard.Cls_802;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;
import us.m0vy.moondlc.m0vyguard.Cls_569;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    private float moondlc$savedYaw;
    private float moondlc$savedPitch;
    private boolean moondlc$spoofedRotation;

    /** The item-use check that slows movement input down; NoSlow cancels it. */
    @Redirect(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z", ordinal = 0))
    private boolean moondlc$onItemUseSlowdown(ClientPlayerEntity self) {
        if (!self.isUsingItem()) {
            return false;
        }
        Cls_569 event = new Cls_569();
        MoondlcClientHooks.post(event);
        return !event.id_4319();
    }

    @Inject(method = "move", at = @At("HEAD"), cancellable = true)
    private void moondlc$onMove(MovementType type, Vec3d movement, CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            ((ClientPlayerEntity) (Object) this).setVelocity(Vec3d.ZERO);
            ci.cancel();
        }
    }

    @Inject(method = "sendMovementPackets", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSendMovementPackets(CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            ci.cancel();
            return;
        }
        Cls_802 rotationHandler = Moondlc.INSTANCE.getRotationHandler();
        if (rotationHandler != null) {
            Cls_772 rot = rotationHandler.id_0505();
            if (rot != null && rot != Cls_772.id_4832) {
                ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
                this.moondlc$savedYaw = self.getYaw();
                this.moondlc$savedPitch = self.getPitch();
                self.setYaw(rot.id_0036());
                self.setPitch(rot.id_0029());
                this.moondlc$spoofedRotation = true;
            }
        }
    }

    @Inject(method = "sendMovementPackets", at = @At("TAIL"))
    private void moondlc$onSendMovementPacketsTail(CallbackInfo ci) {
        if (this.moondlc$spoofedRotation) {
            ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
            self.setYaw(this.moondlc$savedYaw);
            self.setPitch(this.moondlc$savedPitch);
            this.moondlc$spoofedRotation = false;
        }
    }
}
