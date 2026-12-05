package us.movy.moondlc.mixin;

import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;

@Mixin(class_746.class)
public abstract class ClientPlayerEntityMixin {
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
        }
    }
}
