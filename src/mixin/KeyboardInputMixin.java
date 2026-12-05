package us.movy.moondlc.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;

@Mixin(class_743.class)
public abstract class KeyboardInputMixin extends class_744 {
    @Inject(method = "method_3129", at = @At("TAIL"))
    private void moondlc$onTick(CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            this.field_3907 = 0.0F;
            this.field_3905 = 0.0F;
            this.field_54155 = class_10185.field_54098;
        }
    }
}
