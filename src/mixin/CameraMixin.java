package us.movy.moondlc.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.CameraClipModule;
import us.m0vy.moondlc.m0vyguard.F5ControllerModule;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;
import us.m0vy.moondlc.m0vyguard.SmoothCameraModule;

@Mixin(class_4184.class)
public abstract class CameraMixin {
    @Shadow
    private boolean field_18719;

    @Unique
    private float moondlc$lastTickDelta = 1.0F;

    @Shadow
    public abstract class_243 method_19326();

    @Shadow
    protected abstract void method_19327(double x, double y, double z);

    @Shadow
    protected abstract void method_19325(float yaw, float pitch);

    @Redirect(
        method = "method_19321",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19325(FF)V", ordinal = 0)
    )
    private void moondlc$onSetRotation(
        class_4184 instance,
        float yaw,
        float pitch,
        class_1922 area,
        class_1297 focusedEntity,
        boolean thirdPerson,
        boolean inverseView,
        float tickDelta
    ) {
        this.moondlc$lastTickDelta = tickDelta;
        F5ControllerModule f5 = F5ControllerModule.id_1448();
        if (f5 != null && f5.id_0406(thirdPerson)) {
            this.method_19325(f5.id_1024(tickDelta), f5.id_1419(tickDelta));
            return;
        }
        this.method_19325(yaw, pitch);
    }

    @Redirect(
        method = "method_19321",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V", ordinal = 0)
    )
    private void moondlc$onSetPos(
        class_4184 instance,
        double x,
        double y,
        double z,
        class_1922 area,
        class_1297 focusedEntity,
        boolean thirdPerson,
        boolean inverseView,
        float tickDelta
    ) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            this.method_19327(x, y, z);
            return;
        }
        SmoothCameraModule sc = SmoothCameraModule.id_5272();
        if (sc != null) {
            sc.Cls_740(x, y, z, thirdPerson);
            if (sc.id_0007()) {
                this.method_19327(sc.id_5277(), sc.id_5276(), sc.id_5278());
                return;
            }
        }
        this.method_19327(x, y, z);
    }

    @Inject(method = "method_19321", at = @At("TAIL"))
    private void moondlc$onUpdate(
        class_1922 area,
        class_1297 focusedEntity,
        boolean thirdPerson,
        boolean inverseView,
        float tickDelta,
        CallbackInfo ci
    ) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            class_243 pos = fc.id_2144();
            if (pos != null) {
                this.method_19327(pos.field_1352, pos.field_1351, pos.field_1350);
                this.method_19325(fc.id_2138(), fc.id_2139());
            }
        }
    }

    @Inject(method = "method_19318", at = @At("HEAD"), cancellable = true)
    private void moondlc$onClipToSpace(float desiredCameraDistance, CallbackInfoReturnable<Float> cir) {
        F5ControllerModule f5 = F5ControllerModule.id_1448();
        float dist = (f5 != null && f5.id_0406(this.field_18719)) ? f5.id_1451(this.moondlc$lastTickDelta) : desiredCameraDistance;
        CameraClipModule clip = CameraClipModule.id_5918();
        if (clip != null && clip.id_0007()) {
            cir.setReturnValue(clip.id_5916());
            return;
        }
        if (f5 != null && f5.id_0406(this.field_18719) && dist != desiredCameraDistance) {
            cir.setReturnValue(dist);
        }
    }

    @Inject(method = "method_19333", at = @At("HEAD"), cancellable = true)
    private void moondlc$onIsThirdPerson(CallbackInfoReturnable<Boolean> cir) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            cir.setReturnValue(true);
        }
    }
}
