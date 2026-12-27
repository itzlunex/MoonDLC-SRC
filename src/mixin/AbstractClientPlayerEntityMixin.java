package us.movy.moondlc.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.CapesModule;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityMixin {
    @Inject(method = "getSkinTextures", at = @At("RETURN"), cancellable = true)
    private void moondlc$onGetSkinTextures(CallbackInfoReturnable<SkinTextures> cir) {
        CapesModule capes = CapesModule.id_2331();
        if (capes != null) {
            cir.setReturnValue(capes.id_10197(cir.getReturnValue(), ((AbstractClientPlayerEntity) (Object) this).getGameProfile()));
        }
    }
}
