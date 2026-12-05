package us.movy.moondlc.mixin;

import net.minecraft.class_10017;
import net.minecraft.class_10039;
import net.minecraft.class_10428;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5617;
import net.minecraft.class_5819;
import net.minecraft.class_7833;
import net.minecraft.class_897;
import net.minecraft.class_916;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.ItemPhysicModule;

@Mixin(class_916.class)
public abstract class ItemEntityRendererMixin extends class_897<net.minecraft.class_1542, class_10039> {
    @Shadow
    @Final
    private class_5819 field_4725;

    protected ItemEntityRendererMixin(class_5617.class_5618 ctx) {
        super(ctx);
    }

    @Shadow
    public static void method_56858(class_4587 matrices, class_4597 vertexConsumers, int light, class_10428 state, class_5819 random) {
    }

    @Inject(method = "method_3996", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRenderItemEntity(
        class_10039 state,
        class_4587 matrices,
        class_4597 vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        ItemPhysicModule ip = ItemPhysicModule.id_4931();
        if (ip == null || !ip.id_0007() || state.field_55310.method_65606()) {
            return;
        }

        matrices.method_22903();
        float scaleY = state.field_55310.method_65609().field_4285.y();

        if (ip.id_3796()) {
            // 2D mode: billboard facing camera
            matrices.method_46416(0.0F, 0.25F * scaleY, 0.0F);
            class_310 mc = class_310.method_1551();
            if (mc.field_1773 != null && mc.field_1773.method_19418() != null) {
                float yaw = mc.field_1773.method_19418().method_19330();
                matrices.method_22907(class_7833.field_40716.rotationDegrees(-yaw));
            }
        } else {
            // Normal mode: items lie flat on the ground
            boolean hasDepth = state.field_55310.method_65608();
            float groundOffset = hasDepth ? 0.125F * scaleY : 0.03F;
            matrices.method_46416(0.0F, groundOffset, 0.0F);
            matrices.method_22907(class_7833.field_40714.rotationDegrees(90.0F));
            matrices.method_22907(class_7833.field_40718.rotation(state.field_53435));
        }

        method_56858(matrices, vertexConsumers, light, state, this.field_4725);
        matrices.method_22909();
        super.method_3936(state, matrices, vertexConsumers, light);
        ci.cancel();
    }
}
