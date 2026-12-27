package us.movy.moondlc.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.Camera;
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

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow
    private boolean thirdPerson;

    @Unique
    private float moondlc$lastTickDelta = 1.0F;

    @Shadow
    public abstract Vec3d getPos();

    @Shadow
    protected abstract void setPos(double x, double y, double z);

    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Redirect(
        method = "update",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V", ordinal = 0)
    )
    private void moondlc$onSetRotation(
        Camera instance,
        float yaw,
        float pitch,
        BlockView area,
        Entity focusedEntity,
        boolean thirdPerson,
        boolean inverseView,
        float tickDelta
    ) {
        this.moondlc$lastTickDelta = tickDelta;
        F5ControllerModule f5 = F5ControllerModule.id_1448();
        if (f5 != null && f5.id_0406(thirdPerson)) {
            this.setRotation(f5.id_1024(tickDelta), f5.id_1419(tickDelta));
            return;
        }
        this.setRotation(yaw, pitch);
    }

    @Redirect(
        method = "update",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V", ordinal = 0)
    )
    private void moondlc$onSetPos(
        Camera instance,
        double x,
        double y,
        double z,
        BlockView area,
        Entity focusedEntity,
        boolean thirdPerson,
        boolean inverseView,
        float tickDelta
    ) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            this.setPos(x, y, z);
            return;
        }
        SmoothCameraModule sc = SmoothCameraModule.id_5272();
        if (sc != null) {
            sc.Cls_740(x, y, z, thirdPerson);
            if (sc.id_0007()) {
                this.setPos(sc.id_5277(), sc.id_5276(), sc.id_5278());
                return;
            }
        }
        this.setPos(x, y, z);
    }

    @Inject(method = "update", at = @At("TAIL"))
    private void moondlc$onUpdate(
        BlockView area,
        Entity focusedEntity,
        boolean thirdPerson,
        boolean inverseView,
        float tickDelta,
        CallbackInfo ci
    ) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            Vec3d pos = fc.id_2144();
            if (pos != null) {
                this.setPos(pos.x, pos.y, pos.z);
                this.setRotation(fc.id_2138(), fc.id_2139());
            }
        }
    }

    @Inject(method = "clipToSpace", at = @At("HEAD"), cancellable = true)
    private void moondlc$onClipToSpace(float desiredCameraDistance, CallbackInfoReturnable<Float> cir) {
        F5ControllerModule f5 = F5ControllerModule.id_1448();
        float dist = (f5 != null && f5.id_0406(this.thirdPerson)) ? f5.id_1451(this.moondlc$lastTickDelta) : desiredCameraDistance;
        CameraClipModule clip = CameraClipModule.id_5918();
        if (clip != null && clip.id_0007()) {
            cir.setReturnValue(clip.id_5916());
            return;
        }
        if (f5 != null && f5.id_0406(this.thirdPerson) && dist != desiredCameraDistance) {
            cir.setReturnValue(dist);
        }
    }

    @Inject(method = "isThirdPerson", at = @At("HEAD"), cancellable = true)
    private void moondlc$onIsThirdPerson(CallbackInfoReturnable<Boolean> cir) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            cir.setReturnValue(true);
        }
    }
}
