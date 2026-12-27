package us.movy.moondlc.mixin;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.AspectRatioModule;
import us.m0vy.moondlc.m0vyguard.NoHurtCamModule;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Redirect(
        method = "getBasicProjectionMatrix",
        at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;perspective(FFFF)Lorg/joml/Matrix4f;")
    )
    private Matrix4f moondlc$onPerspective(Matrix4f instance, float fovy, float aspect, float zNear, float zFar) {
        AspectRatioModule ar = AspectRatioModule.getInstance();
        if (ar != null && ar.isEnabled()) {
            return instance.perspective(fovy, ar.getAspectRatio(), zNear, zFar);
        }
        return instance.perspective(fovy, aspect, zNear, zFar);
    }

    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void moondlc$onTiltViewWhenHurt(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        NoHurtCamModule nhc = NoHurtCamModule.getInstance();
        if (nhc != null && nhc.isEnabled()) {
            ci.cancel();
        }
    }
}
