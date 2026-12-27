package us.movy.moondlc.mixin;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3727;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_301;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(class_4970.class_4971.class)
public abstract class BlockStateMixin {
    /** Lets modules replace the shape the local player collides with. */
    @Inject(
        method = "method_26194(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_3726;)Lnet/minecraft/class_265;",
        at = @At("RETURN"),
        cancellable = true
    )
    private void moondlc$onCollisionShape(class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
        if (!(context instanceof class_3727 entityContext)) {
            return;
        }
        class_310 client = class_310.method_1551();
        if (client == null || client.field_1724 == null || entityContext.method_32480() != client.field_1724) {
            return;
        }
        Cls_301 event = new Cls_301((class_2680)(Object)this, pos, cir.getReturnValue());
        MoondlcClientHooks.post(event);
        if (event.id_4319()) {
            cir.setReturnValue(class_259.method_1073());
        } else if (event.id_2914() != cir.getReturnValue()) {
            cir.setReturnValue(event.id_2914());
        }
    }
}
