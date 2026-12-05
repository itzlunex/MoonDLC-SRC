package us.movy.moondlc.mixin;

import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.CapesModule;

@Mixin(class_742.class)
public abstract class AbstractClientPlayerEntityMixin {
    @Inject(method = "method_52814", at = @At("RETURN"), cancellable = true)
    private void moondlc$onGetSkinTextures(CallbackInfoReturnable<class_8685> cir) {
        CapesModule capes = CapesModule.id_2331();
        if (capes != null) {
            cir.setReturnValue(capes.id_10197(cir.getReturnValue(), ((class_742) (Object) this).method_7334()));
        }
    }
}
