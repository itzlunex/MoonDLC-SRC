package us.movy.moondlc.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.SeeInvisiblesModule;
import us.movy.moondlc.Moondlc;

@Mixin(class_1297.class)
public abstract class EntityMixin {
    @Inject(method = "method_5756", at = @At("HEAD"), cancellable = true)
    private void moondlc$onIsInvisibleTo(class_1657 player, CallbackInfoReturnable<Boolean> cir) {
        if (Moondlc.getInstance() != null && Moondlc.getInstance().getModuleManager() != null) {
            SeeInvisiblesModule si = (SeeInvisiblesModule) Moondlc.getInstance().getModuleManager().id_0006(SeeInvisiblesModule.class);
            if (si != null && si.id_0007()) {
                cir.setReturnValue(false);
            }
        }
    }
}
