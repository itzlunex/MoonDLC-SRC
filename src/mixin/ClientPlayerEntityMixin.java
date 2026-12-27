package us.movy.moondlc.mixin;

import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_746;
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

@Mixin(class_746.class)
public abstract class ClientPlayerEntityMixin {
    private float moondlc$savedYaw;
    private float moondlc$savedPitch;
    private boolean moondlc$spoofedRotation;

    /** The item-use check that slows movement input down; NoSlow cancels it. */
    @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_6115()Z", ordinal = 0))
    private boolean moondlc$onItemUseSlowdown(class_746 self) {
        if (!self.method_6115()) {
            return false;
        }
        Cls_569 event = new Cls_569();
        MoondlcClientHooks.post(event);
        return !event.id_4319();
    }

    @Inject(method = "method_5784", at = @At("HEAD"), cancellable = true)
    private void moondlc$onMove(class_1313 type, class_243 movement, CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            ((class_746) (Object) this).method_18799(class_243.field_1353);
            ci.cancel();
        }
    }

    @Inject(method = "method_3136", at = @At("HEAD"), cancellable = true)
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
                class_746 self = (class_746) (Object) this;
                this.moondlc$savedYaw = self.method_36454();
                this.moondlc$savedPitch = self.method_36455();
                self.method_36456(rot.id_0036());
                self.method_36457(rot.id_0029());
                this.moondlc$spoofedRotation = true;
            }
        }
    }

    @Inject(method = "method_3136", at = @At("TAIL"))
    private void moondlc$onSendMovementPacketsTail(CallbackInfo ci) {
        if (this.moondlc$spoofedRotation) {
            class_746 self = (class_746) (Object) this;
            self.method_36456(this.moondlc$savedYaw);
            self.method_36457(this.moondlc$savedPitch);
            this.moondlc$spoofedRotation = false;
        }
    }
}
