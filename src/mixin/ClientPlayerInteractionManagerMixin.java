package us.movy.moondlc.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_048;
import us.m0vy.moondlc.m0vyguard.FakePlayerModule;
import us.movy.moondlc.Moondlc;

@Mixin(class_636.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "method_2918", at = @At("HEAD"), cancellable = true)
    private void moondlc$onAttackEntity(class_1657 player, class_1297 target, CallbackInfo ci) {
        if (Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().id_9397(new Cls_048(target));
        }
        if (target == FakePlayerModule.id_4805) {
            ci.cancel();
        }
    }
}
