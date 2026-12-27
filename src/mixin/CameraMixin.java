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
        F5ControllerModule f5 = F5ControllerModule.getInstance();
        if (f5 != null && f5.shouldControl(thirdPerson)) {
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
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled()) {
            this.setPos(x, y, z);
            return;
        }
        SmoothCameraModule sc = SmoothCameraModule.getInstance();
        if (sc != null) {
            sc.updateThirdPerson(x, y, z, thirdPerson);
            if (sc.isEnabled()) {
                this.setPos(sc.getX(), sc.getY(), sc.getZ());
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
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled()) {
            Vec3d pos = fc.getPosition();
            if (pos != null) {
                this.setPos(pos.x, pos.y, pos.z);
                this.setRotation(fc.id_2138(), fc.id_2139());
            }
        }
    }

    @Inject(method = "clipToSpace", at = @At("HEAD"), cancellable = true)
    private void moondlc$onClipToSpace(float desiredCameraDistance, CallbackInfoReturnable<Float> cir) {
        F5ControllerModule f5 = F5ControllerModule.getInstance();
        float dist = (f5 != null && f5.shouldControl(this.thirdPerson)) ? f5.id_1451(this.moondlc$lastTickDelta) : desiredCameraDistance;
        CameraClipModule clip = CameraClipModule.getInstance();
        if (clip != null && clip.isEnabled()) {
            cir.setReturnValue(clip.getDistance());
            return;
        }
        if (f5 != null && f5.shouldControl(this.thirdPerson) && dist != desiredCameraDistance) {
            cir.setReturnValue(dist);
        }
    }

    @Inject(method = "isThirdPerson", at = @At("HEAD"), cancellable = true)
    private void moondlc$onIsThirdPerson(CallbackInfoReturnable<Boolean> cir) {
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled()) {
            cir.setReturnValue(true);
        }
    }
}
