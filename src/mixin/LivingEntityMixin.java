package us.movy.moondlc.mixin;

import net.minecraft.class_1282;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_479;
import us.m0vy.moondlc.m0vyguard.Cls_235;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(class_1309.class)
public abstract class LivingEntityMixin {
    @Inject(method = "method_6078", at = @At("HEAD"))
    private void moondlc$onDeath(class_1282 source, CallbackInfo ci) {
        class_1309 self = (class_1309) (Object) this;
        if (self.method_37908().field_9236) {
            MoondlcClientHooks.post(new Cls_235(self, source));
        }
    }

    @Inject(method = "method_6043", at = @At("TAIL"))
    private void moondlc$onJump(CallbackInfo ci) {
        if (Moondlc.INSTANCE != null && Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().id_9397(new Cls_479((class_1309) (Object) this));
        }
    }
}
