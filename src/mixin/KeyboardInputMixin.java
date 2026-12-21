package us.movy.moondlc.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_517;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;
import us.movy.moondlc.Moondlc;

@Mixin(class_743.class)
public abstract class KeyboardInputMixin extends class_744 {
    @Inject(method = "method_3129", at = @At("TAIL"))
    private void moondlc$onTick(CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            this.field_3907 = 0.0F;
            this.field_3905 = 0.0F;
            this.field_54155 = class_10185.field_54098;
            return;
        }
        if (Moondlc.INSTANCE.getEventManager() != null) {
            Cls_517 event = new Cls_517(
                this.field_3907,
                this.field_3905,
                this.field_54155.comp_3163(),
                this.field_54155.comp_3164(),
                this.field_54155.comp_3165()
            );
            Moondlc.INSTANCE.getEventManager().id_9397(event);
            this.field_3907 = event.id_0506();
            this.field_3905 = event.id_0507();
            this.field_54155 = new class_10185(
                this.field_3907 > 0.0F,
                this.field_3907 < 0.0F,
                this.field_3905 > 0.0F,
                this.field_3905 < 0.0F,
                event.id_8520(),
                event.id_5386(),
                event.id_3370()
            );
        }
    }
}
