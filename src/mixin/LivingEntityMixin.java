package us.movy.moondlc.mixin;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.EntityJumpEvent;
import us.m0vy.moondlc.m0vyguard.EntityDeathEvent;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "onDeath", at = @At("HEAD"))
    private void moondlc$onDeath(DamageSource source, CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.getWorld().isClient) {
            MoondlcClientHooks.post(new EntityDeathEvent(self, source));
        }
    }

    @Inject(method = "jump", at = @At("TAIL"))
    private void moondlc$onJump(CallbackInfo ci) {
        if (Moondlc.INSTANCE != null && Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().post(new EntityJumpEvent((LivingEntity) (Object) this));
        }
    }
}
