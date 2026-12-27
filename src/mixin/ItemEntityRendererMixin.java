package us.movy.moondlc.mixin;

import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.ItemPhysicModule;

@Mixin(ItemEntityRenderer.class)
public abstract class ItemEntityRendererMixin extends EntityRenderer<net.minecraft.entity.ItemEntity, ItemEntityRenderState> {
    @Shadow
    @Final
    private Random random;

    protected ItemEntityRendererMixin(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    @Shadow
    public static void renderStack(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, ItemStackEntityRenderState state, Random random) {
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRenderItemEntity(
        ItemEntityRenderState state,
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        ItemPhysicModule ip = ItemPhysicModule.getInstance();
        if (ip == null || !ip.isEnabled() || state.itemRenderState.isEmpty()) {
            return;
        }

        matrices.push();
        float scaleY = state.itemRenderState.getTransformation().scale.y();

        if (ip.isOption2d()) {
            // 2D mode: billboard facing camera
            matrices.translate(0.0F, 0.25F * scaleY, 0.0F);
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.gameRenderer != null && mc.gameRenderer.getCamera() != null) {
                float yaw = mc.gameRenderer.getCamera().getYaw();
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
            }
        } else {
            // Normal mode: items lie flat on the ground
            boolean hasDepth = state.itemRenderState.isSideLit();
            float groundOffset = hasDepth ? 0.125F * scaleY : 0.03F;
            matrices.translate(0.0F, groundOffset, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotation(state.uniqueOffset));
        }

        renderStack(matrices, vertexConsumers, light, state, this.random);
        matrices.pop();
        super.render(state, matrices, vertexConsumers, light);
        ci.cancel();
    }
}
