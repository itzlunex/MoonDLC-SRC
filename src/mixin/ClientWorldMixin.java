package us.movy.moondlc.mixin;

import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.AmbienceModule;

@Mixin(class_638.class_5271.class)
public abstract class ClientWorldMixin {
    @Inject(method = "method_217", at = @At("RETURN"), cancellable = true)
    private void moondlc$onGetTimeOfDay(CallbackInfoReturnable<Long> cir) {
        AmbienceModule amb = AmbienceModule.id_10313();
        if (amb != null && amb.id_0007()) {
            cir.setReturnValue(amb.id_7649(cir.getReturnValue()));
        }
    }
}
