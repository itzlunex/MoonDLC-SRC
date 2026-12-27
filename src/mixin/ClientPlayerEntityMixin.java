package us.movy.moondlc.mixin;

import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.RotationAngles;
import us.m0vy.moondlc.m0vyguard.RotationHandler;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;
import us.m0vy.moondlc.m0vyguard.ItemUseSlowdownEvent;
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
        ItemUseSlowdownEvent event = new ItemUseSlowdownEvent();
        MoondlcClientHooks.post(event);
        return !event.isCancelled();
    }

    @Inject(method = "move", at = @At("HEAD"), cancellable = true)
    private void moondlc$onMove(MovementType type, Vec3d movement, CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled()) {
            ((ClientPlayerEntity) (Object) this).setVelocity(Vec3d.ZERO);
            ci.cancel();
        }
    }

    @Inject(method = "sendMovementPackets", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSendMovementPackets(CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled()) {
            ci.cancel();
            return;
        }
        RotationHandler rotationHandler = Moondlc.INSTANCE.getRotationHandler();
        if (rotationHandler != null) {
            RotationAngles rot = rotationHandler.getServerRotation();
            if (rot != null && rot != RotationAngles.ZERO) {
                ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
                this.moondlc$savedYaw = self.getYaw();
                this.moondlc$savedPitch = self.getPitch();
                self.setYaw(rot.getYaw());
                self.setPitch(rot.getPitch());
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
