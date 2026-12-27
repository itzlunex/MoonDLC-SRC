package us.movy.moondlc.mixin;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.ChamsModule;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    @Shadow
    public abstract EntityModel getModel();

    @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true)
    private VertexConsumerProvider moondlc$onRenderVertexConsumers(VertexConsumerProvider vertexConsumers, LivingEntityRenderState state) {
        if (state instanceof PlayerEntityRenderState playerState) {
            ChamsModule chams = ChamsModule.getInstance();
            if (chams != null && chams.isEnabled() && chams.id_2982(playerState)) {
                VertexConsumerProvider wrapped = chams.isShaderStyle()
                    ? chams.id_6578(vertexConsumers, playerState)
                    : chams.computeVertexConsumerProvider(vertexConsumers, playerState);
                if (wrapped != null) {
                    return wrapped;
                }
            }
        }
        return vertexConsumers;
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V",
            shift = At.Shift.AFTER
        )
    )
    private void moondlc$afterModelRender(
        LivingEntityRenderState state,
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        if (state instanceof PlayerEntityRenderState playerState && this.getModel() instanceof PlayerEntityModel playerModel) {
            ChamsModule chams = ChamsModule.getInstance();
            if (chams != null && chams.isEnabled() && (chams.isShaderStyle() || chams.isDetailed())) {
                chams.drawPlayerEntityModel(matrices, playerModel, playerState);
            }
        }
    }
}
