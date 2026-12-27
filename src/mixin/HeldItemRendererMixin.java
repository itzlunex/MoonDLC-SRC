package us.movy.moondlc.mixin;

import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.EchoHandModule;
import us.m0vy.moondlc.m0vyguard.FlameHandsModule;
import us.m0vy.moondlc.m0vyguard.ItemChamsModule;
import us.m0vy.moondlc.m0vyguard.SwingAnimationModule;
import us.m0vy.moondlc.m0vyguard.ViewModelModule;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Unique
    private void moondlc$renderFlameHands(Arm arm, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, boolean isMain, boolean applyOffset) {
        FlameHandsModule fh = FlameHandsModule.getInstance();
        if (fh != null && fh.isEnabled()) {
            matrices.push();
            if (applyOffset) {
                float xOff = (arm == Arm.RIGHT ? 1.0F : -1.0F) * 0.56F;
                matrices.translate(xOff, -0.52F, -0.72F);
            }
            fh.drawVertexConsumerProvider(arm, matrices, vertexConsumers, light, isMain);
            matrices.pop();
        }
    }

    @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V", at = @At("HEAD"))
    private void moondlc$onRenderItemHead(
        float tickDelta,
        MatrixStack matrices,
        VertexConsumerProvider.Immediate vertexConsumers,
        ClientPlayerEntity player,
        int light,
        CallbackInfo ci
    ) {
        ItemChamsModule ic = ItemChamsModule.getInstance();
        if (ic != null) {
            ic.Cls_592();
        }
        EchoHandModule eh = EchoHandModule.getInstance();
        if (eh != null) {
            eh.id_3242();
        }
    }

    @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V", at = @At("TAIL"))
    private void moondlc$onRenderItemTail(
        float tickDelta,
        MatrixStack matrices,
        VertexConsumerProvider.Immediate vertexConsumers,
        ClientPlayerEntity player,
        int light,
        CallbackInfo ci
    ) {
        ItemChamsModule ic = ItemChamsModule.getInstance();
        if (ic != null) {
            ic.id_5529();
        }
        EchoHandModule eh = EchoHandModule.getInstance();
        if (eh != null) {
            eh.Cls_530();
        }
    }

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRenderFirstPersonItemHead(
        AbstractClientPlayerEntity player,
        float tickDelta,
        float pitch,
        Hand hand,
        float swingProgress,
        ItemStack item,
        float equipProgress,
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        SwingAnimationModule sa = SwingAnimationModule.getInstance();
        if (sa != null && sa.isEnabled() && sa.shouldAnimate()) {
            sa.drawHand(player, tickDelta, pitch, hand, swingProgress, item, equipProgress, matrices, vertexConsumers, light);
            boolean isMain = hand == Hand.MAIN_HAND;
            Arm arm = isMain ? player.getMainArm() : player.getMainArm().getOpposite();
            matrices.push();
            ViewModelModule vm = ViewModelModule.getInstance();
            if (vm != null && vm.isEnabled()) {
                vm.drawArm(matrices, arm);
            }
            if (isMain || !item.isEmpty()) {
                this.moondlc$renderFlameHands(arm, matrices, vertexConsumers, light, !item.isEmpty(), true);
            }
            matrices.pop();
            ci.cancel();
        }
    }

    @Inject(
        method = "renderFirstPersonItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;push()V",
            shift = At.Shift.AFTER,
            ordinal = 0
        )
    )
    private void moondlc$onRenderFirstPersonItemPush(
        AbstractClientPlayerEntity player,
        float tickDelta,
        float pitch,
        Hand hand,
        float swingProgress,
        ItemStack item,
        float equipProgress,
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        boolean isMain = hand == Hand.MAIN_HAND;
        Arm arm = isMain ? player.getMainArm() : player.getMainArm().getOpposite();
        ViewModelModule vm = ViewModelModule.getInstance();
        if (vm != null && vm.isEnabled()) {
            vm.drawArm(matrices, arm);
        }
    }

    @Inject(
        method = "renderFirstPersonItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;pop()V",
            shift = At.Shift.BEFORE
        )
    )
    private void moondlc$onRenderFirstPersonItemPop(
        AbstractClientPlayerEntity player,
        float tickDelta,
        float pitch,
        Hand hand,
        float swingProgress,
        ItemStack item,
        float equipProgress,
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        boolean isMain = hand == Hand.MAIN_HAND;
        if (!isMain && item.isEmpty()) {
            return;
        }
        Arm arm = isMain ? player.getMainArm() : player.getMainArm().getOpposite();
        this.moondlc$renderFlameHands(arm, matrices, vertexConsumers, light, !item.isEmpty(), false);
    }
}
