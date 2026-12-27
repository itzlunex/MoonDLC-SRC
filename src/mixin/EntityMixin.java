package us.movy.moondlc.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.SeeInvisiblesModule;
import us.movy.moondlc.Moondlc;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
    private void moondlc$onIsInvisibleTo(PlayerEntity player, CallbackInfoReturnable<Boolean> cir) {
        if (Moondlc.getInstance() != null && Moondlc.getInstance().getModuleManager() != null) {
            SeeInvisiblesModule si = (SeeInvisiblesModule) Moondlc.getInstance().getModuleManager().getModule(SeeInvisiblesModule.class);
            if (si != null && si.isEnabled()) {
                cir.setReturnValue(false);
            }
        }
    }
}
