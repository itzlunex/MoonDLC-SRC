package us.movy.moondlc.mixin;

import net.minecraft.class_10055;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_972;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.CapesModule;

@Mixin(class_972.class)
public abstract class CapeFeatureRendererMixin {
    @Inject(method = "method_4177", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRenderCape(
        class_4587 matrices,
        class_4597 vertexConsumers,
        int light,
        class_10055 state,
        float limbAngle,
        float limbDistance,
        CallbackInfo ci
    ) {
        CapesModule capes = CapesModule.id_2331();
        if (capes != null && capes.id_7282(state) && capes.id_7030(matrices, vertexConsumers, light, state)) {
            ci.cancel();
        }
    }
}
