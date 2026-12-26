package us.movy.moondlc.mixin;

import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_758;
import net.minecraft.class_9958;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_349;
import us.m0vy.moondlc.m0vyguard.CustomFogModule;

@Mixin(class_758.class)
public abstract class BackgroundRendererMixin {
    @Inject(method = "method_62185", at = @At("RETURN"), cancellable = true)
    private static void moondlc$onGetFogColor(
        class_4184 camera,
        float tickDelta,
        class_638 world,
        int viewDistance,
        float skyDarkness,
        CallbackInfoReturnable<Vector4f> cir
    ) {
        CustomFogModule customFog = CustomFogModule.getInstance();
        if (customFog != null && customFog.id_0007() && customFog.id_7445().id_0179()) {
            Cls_349 color = customFog.id_7442();
            cir.setReturnValue(
                new Vector4f(
                    color.id_0349() / 255.0F,
                    color.id_0325() / 255.0F,
                    color.id_0352() / 255.0F,
                    color.id_0326() / 255.0F
                )
            );
        }
    }

    @Inject(method = "method_3211", at = @At("RETURN"), cancellable = true)
    private static void moondlc$onApplyFog(
        class_4184 camera,
        class_758.class_4596 fogType,
        Vector4f color,
        float viewDistance,
        boolean thickenFog,
        float tickDelta,
        CallbackInfoReturnable<class_9958> cir
    ) {
        CustomFogModule customFog = CustomFogModule.getInstance();
        if (customFog == null || !customFog.id_0007()) {
            return;
        }

        class_9958 original = cir.getReturnValue();
        if (original == null) {
            return;
        }

        float start = customFog.id_7447().id_2246();
        float end = Math.max(start + 1.0F, customFog.id_7447().id_2250());

        float r = original.comp_3012();
        float g = original.comp_3013();
        float b = original.comp_3014();
        float a = original.comp_3015();
        if (customFog.id_7445().id_0179()) {
            Cls_349 customColor = customFog.id_7442();
            r = customColor.id_0349() / 255.0F;
            g = customColor.id_0325() / 255.0F;
            b = customColor.id_0352() / 255.0F;
            a = customColor.id_0326() / 255.0F;
        }

        cir.setReturnValue(new class_9958(start, end, original.comp_3011(), r, g, b, a));
    }
}
