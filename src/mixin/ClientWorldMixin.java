package us.movy.moondlc.mixin;

import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.AmbienceModule;

@Mixin(ClientWorld.Properties.class)
public abstract class ClientWorldMixin {
    @Inject(method = "getTimeOfDay", at = @At("RETURN"), cancellable = true)
    private void moondlc$onGetTimeOfDay(CallbackInfoReturnable<Long> cir) {
        AmbienceModule amb = AmbienceModule.getInstance();
        if (amb != null && amb.isEnabled()) {
            cir.setReturnValue(amb.id_7649(cir.getReturnValue()));
        }
    }
}
