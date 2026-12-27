package us.movy.moondlc.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Fog;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.ClientColor;
import us.m0vy.moondlc.m0vyguard.CustomFogModule;

@Mixin(BackgroundRenderer.class)
public abstract class BackgroundRendererMixin {
    @Inject(method = "getFogColor", at = @At("RETURN"), cancellable = true)
    private static void moondlc$onGetFogColor(
        Camera camera,
        float tickDelta,
        ClientWorld world,
        int viewDistance,
        float skyDarkness,
        CallbackInfoReturnable<Vector4f> cir
    ) {
        CustomFogModule customFog = CustomFogModule.getInstance();
        if (customFog != null && customFog.isEnabled() && customFog.getCustomColor().isEnabled()) {
            ClientColor color = customFog.getColor();
            cir.setReturnValue(
                new Vector4f(
                    color.getRed() / 255.0F,
                    color.getGreen() / 255.0F,
                    color.getBlue() / 255.0F,
                    color.getAlpha() / 255.0F
                )
            );
        }
    }

    @Inject(method = "applyFog", at = @At("RETURN"), cancellable = true)
    private static void moondlc$onApplyFog(
        Camera camera,
        BackgroundRenderer.FogType fogType,
        Vector4f color,
        float viewDistance,
        boolean thickenFog,
        float tickDelta,
        CallbackInfoReturnable<Fog> cir
    ) {
        CustomFogModule customFog = CustomFogModule.getInstance();
        if (customFog == null || !customFog.isEnabled()) {
            return;
        }

        Fog original = cir.getReturnValue();
        if (original == null) {
            return;
        }

        float start = customFog.getDistance().getLowerValue();
        float end = Math.max(start + 1.0F, customFog.getDistance().getUpperValue());

        float r = original.red();
        float g = original.green();
        float b = original.blue();
        float a = original.alpha();
        if (customFog.getCustomColor().isEnabled()) {
            ClientColor customColor = customFog.getColor();
            r = customColor.getRed() / 255.0F;
            g = customColor.getGreen() / 255.0F;
            b = customColor.getBlue() / 255.0F;
            a = customColor.getAlpha() / 255.0F;
        }

        cir.setReturnValue(new Fog(start, end, original.shape(), r, g, b, a));
    }
}
