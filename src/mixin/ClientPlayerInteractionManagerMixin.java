package us.movy.moondlc.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_048;
import us.m0vy.moondlc.m0vyguard.FakePlayerModule;
import us.m0vy.moondlc.m0vyguard.Cls_249;
import us.m0vy.moondlc.m0vyguard.Cls_265;
import us.m0vy.moondlc.m0vyguard.Cls_764;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(class_636.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "method_2918", at = @At("HEAD"), cancellable = true)
    private void moondlc$onAttackEntity(class_1657 player, class_1297 target, CallbackInfo ci) {
        Cls_265 limiter = new Cls_265(target);
        MoondlcClientHooks.post(limiter);
        if (limiter.id_4319()) {
            ci.cancel();
            return;
        }
        if (Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().id_9397(new Cls_048(target));
        }
        if (target == FakePlayerModule.id_4805) {
            ci.cancel();
        }
    }

    @Inject(method = "method_2918", at = @At("TAIL"))
    private void moondlc$afterAttackEntity(class_1657 player, class_1297 target, CallbackInfo ci) {
        MoondlcClientHooks.post(new Cls_764(target));
    }

    @Inject(method = "method_2906", at = @At("HEAD"), cancellable = true)
    private void moondlc$onClickSlot(int syncId, int slot, int button, class_1713 action, class_1657 player, CallbackInfo ci) {
        if (slot < 0) {
            return;
        }
        Cls_249 event = new Cls_249(action, slot, button, syncId);
        MoondlcClientHooks.post(event);
        if (event.id_4319()) {
            ci.cancel();
        }
    }
}
