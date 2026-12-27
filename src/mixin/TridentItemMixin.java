package us.movy.moondlc.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_791;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(class_1835.class)
public abstract class TridentItemMixin {
    @Inject(method = "method_7840", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRelease(class_1799 stack, class_1937 world, class_1309 user, int remaining, CallbackInfoReturnable<Boolean> cir) {
        if (user != class_310.method_1551().field_1724) {
            return;
        }
        Cls_791 event = new Cls_791();
        MoondlcClientHooks.post(event);
        if (event.id_4319()) {
            cir.setReturnValue(true);
        }
    }
}
