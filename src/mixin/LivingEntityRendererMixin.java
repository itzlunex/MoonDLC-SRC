package us.movy.moondlc.mixin;

import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_583;
import net.minecraft.class_591;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.ChamsModule;

@Mixin(class_922.class)
public abstract class LivingEntityRendererMixin {
    @Shadow
    public abstract class_583 method_4038();

    @ModifyVariable(method = "method_4054", at = @At("HEAD"), argsOnly = true)
    private class_4597 moondlc$onRenderVertexConsumers(class_4597 vertexConsumers, class_10042 state) {
        if (state instanceof class_10055 playerState) {
            ChamsModule chams = ChamsModule.id_0960();
            if (chams != null && chams.id_0007() && chams.id_2982(playerState)) {
                class_4597 wrapped = chams.id_6549()
                    ? chams.id_6578(vertexConsumers, playerState)
                    : chams.id_6567(vertexConsumers, playerState);
                if (wrapped != null) {
                    return wrapped;
                }
            }
        }
        return vertexConsumers;
    }

    @Inject(
        method = "method_4054",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_583;method_62100(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V",
            shift = At.Shift.AFTER
        )
    )
    private void moondlc$afterModelRender(
        class_10042 state,
        class_4587 matrices,
        class_4597 vertexConsumers,
        int light,
        CallbackInfo ci
    ) {
        if (state instanceof class_10055 playerState && this.method_4038() instanceof class_591 playerModel) {
            ChamsModule chams = ChamsModule.id_0960();
            if (chams != null && chams.id_0007() && (chams.id_6549() || chams.id_6574())) {
                chams.id_6590(matrices, playerModel, playerState);
            }
        }
    }
}
