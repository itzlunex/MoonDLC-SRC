package us.movy.moondlc.mixin;

import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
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

@Mixin(class_759.class)
public abstract class HeldItemRendererMixin {
    @Unique
    private void moondlc$renderFlameHands(class_1306 arm, class_4587 matrices, class_4597 vertexConsumers, int light, boolean isMain, boolean applyOffset) {
        FlameHandsModule fh = FlameHandsModule.id_2617();
        if (fh != null && fh.id_0007()) {
            matrices.method_22903();
            if (applyOffset) {
                float xOff = (arm == class_1306.field_6183 ? 1.0F : -1.0F) * 0.56F;
                matrices.method_46416(xOff, -0.52F, -0.72F);
            }
            fh.id_8000(arm, matrices, vertexConsumers, light, isMain);
            matrices.method_22909();
        }
    }

    @Inject(method = "method_22976", at = @At("HEAD"))
    private void moondlc$onRenderItemHead(
        float tickDelta,
        class_4587 matrices,
        class_4597.class_4598 vertexConsumers,
        class_746 player,
        int light,
        CallbackInfo ci
    ) {
        ItemChamsModule ic = ItemChamsModule.id_3858();
        if (ic != null) {
            ic.Cls_592();
        }
        EchoHandModule eh = EchoHandModule.id_3233();
        if (eh != null) {
            eh.id_3242();
        }
    }

    @Inject(method = "method_22976", at = @At("TAIL"))
    private void moondlc$onRenderItemTail(
        float tickDelta,
        class_4587 matrices,
        class_4597.class_4598 vertexConsumers,
        class_746 player,
        int light,
        CallbackInfo ci
    ) {
        ItemChamsModule ic = ItemChamsModule.id_3858();
        if (ic != null) {
            ic.id_5529();
        }
        EchoHandModule eh = EchoHandModule.id_3233();
        if (eh != null) {
            eh.Cls_530();
        }
    }

    @Inject(method = "method_3228", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRenderFirstPersonItemHead(
        class_742 player,
        float tickDelta,
        float pitch,
        class_1268 hand,
        float swingProgress,
        class_1799 item,
        float equipProgress,
        class_4587 matrices,
        class_4597 vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        SwingAnimationModule sa = SwingAnimationModule.id_10992();
        if (sa != null && sa.id_0007() && sa.id_11000()) {
            sa.id_10994(player, tickDelta, pitch, hand, swingProgress, item, equipProgress, matrices, vertexConsumers, light);
            boolean isMain = hand == class_1268.field_5808;
            class_1306 arm = isMain ? player.method_6068() : player.method_6068().method_5928();
            matrices.method_22903();
            ViewModelModule vm = ViewModelModule.id_3174();
            if (vm != null && vm.id_0007()) {
                vm.id_10901(matrices, arm);
            }
            if (isMain || !item.method_7960()) {
                this.moondlc$renderFlameHands(arm, matrices, vertexConsumers, light, !item.method_7960(), true);
            }
            matrices.method_22909();
            ci.cancel();
        }
    }

    @Inject(
        method = "method_3228",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_4587;method_22903()V",
            shift = At.Shift.AFTER,
            ordinal = 0
        )
    )
    private void moondlc$onRenderFirstPersonItemPush(
        class_742 player,
        float tickDelta,
        float pitch,
        class_1268 hand,
        float swingProgress,
        class_1799 item,
        float equipProgress,
        class_4587 matrices,
        class_4597 vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        boolean isMain = hand == class_1268.field_5808;
        class_1306 arm = isMain ? player.method_6068() : player.method_6068().method_5928();
        ViewModelModule vm = ViewModelModule.id_3174();
        if (vm != null && vm.id_0007()) {
            vm.id_10901(matrices, arm);
        }
    }

    @Inject(
        method = "method_3228",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_4587;method_22909()V",
            shift = At.Shift.BEFORE
        )
    )
    private void moondlc$onRenderFirstPersonItemPop(
        class_742 player,
        float tickDelta,
        float pitch,
        class_1268 hand,
        float swingProgress,
        class_1799 item,
        float equipProgress,
        class_4587 matrices,
        class_4597 vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        boolean isMain = hand == class_1268.field_5808;
        if (!isMain && item.method_7960()) {
            return;
        }
        class_1306 arm = isMain ? player.method_6068() : player.method_6068().method_5928();
        this.moondlc$renderFlameHands(arm, matrices, vertexConsumers, light, !item.method_7960(), false);
    }
}
