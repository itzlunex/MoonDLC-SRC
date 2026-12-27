package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityPose;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

public class RotationHandler implements ClientAccess {
    private final RotationListeners rotationListeners;
    private RotationAngles serverRotation = RotationAngles.ZERO;
    private final RotationAngles zero = RotationAngles.ZERO;
    private RotationAngles previousRotation = RotationAngles.ZERO;
    private RotationAngles zero2 = RotationAngles.ZERO;
    private RotationPhase phase = RotationPhase.IDLE;
    private RotationTask currentTask;
    private final Timer timer = new Timer();

    public RotationHandler(RotationListeners rotationListeners) {
        this.rotationListeners = rotationListeners;
        Moondlc.getInstance().getEventManager().register(this);
    }

    public RotationPhase getPhase() {
        return this.phase;
    }

    public RotationAngles getServerRotation() {
        return this.serverRotation;
    }

    public boolean isIdle() {
        return this.phase == RotationPhase.IDLE;
    }

    public RotationTask getCurrentTask() {
        return this.currentTask;
    }

    public void rotateToEntity(Entity entity, long yawSpeed, long pitchSpeed, long returnSpeed, TaskPriority priority, MovementCorrection movementCorrection) {
        double x = 0.0;
        double var12 = 0.0;
        double z = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        float yaw = 0.0F;
        float pitch = 0.0F;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (entity != null) {
            if (mc.player != null) {
                x = entity.getX();
                var12 = entity.getY() + entity.getEyeHeight(entity.getPose());
                z = entity.getZ();
                var16 = x - mc.player.getX();
                var18 = var12 - (mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose()));
                var20 = z - mc.player.getZ();
                var22 = Math.sqrt(var16 * var16 + var20 * var20);
                yaw = (float)Math.toDegrees(Math.atan2(var20, var16)) - 90.0F;
                pitch = (float)(-Math.toDegrees(Math.atan2(var18, var22)));
                RotationAngles rotation = new RotationAngles(yaw, pitch);
                this.rotate(rotation, movementCorrection, (float)yawSpeed, (float)pitchSpeed, (float)returnSpeed, priority);
            }
        }
    }

    private RotationAngles snap(RotationAngles from, RotationAngles to) {
        return AngleUtil.angleDifference(from, to);
    }

    private float stepAngle(float current, float target, float maxStep) {
        float var4 = AngleUtil.angleDifference(current, target);
        float var5 = Math.abs(var4);
        if (!(var5 <= maxStep) && !(maxStep >= 179.0F)) {
            long var6 = mc.player != null ? mc.player.age : System.currentTimeMillis() / 50L;
            float var8 = 1.0F
                + (float)Math.sin(var6 * 1.7) * 0.08F;
            float var9 = (float)Math.sin(
                    Math.min(1.0, var5 / 180.0)
                        * 1.5707963267948966
                )
                * var8;
            float var10 = Math.max(maxStep * var9, 0.05F);
            return var5 <= var10 ? target : current + Math.signum(var4) * var10;
        } else {
            return target;
        }
    }

    public void stop() {
        this.currentTask = null;
        this.phase = RotationPhase.IDLE;
    }

    public void rotate(RotationAngles rotation, MovementCorrection movementCorrection, float yawSpeed, float pitchSpeed, float returnSpeed, TaskPriority priority) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.id_10357(rotation, movementCorrection, yawSpeed, pitchSpeed, returnSpeed, priority);
    }

    public void id_4858(float delta) {
        if (mc.player != null) {
            float yaw = MathHelper.lerpAngleDegrees(delta, this.previousRotation.getYaw(), this.serverRotation.getYaw());
            float pitch = MathHelper.lerp(delta, this.previousRotation.getPitch(), this.serverRotation.getPitch());
            pitch = MathHelper.clamp(pitch, -90.0F, 90.0F);
            this.zero2 = new RotationAngles(yaw, pitch);
        }
    }

    public void id_0559() {
        this.previousRotation = this.serverRotation;
        if (this.currentTask == null) {
            this.serverRotation = this.getRotation();
            this.phase = RotationPhase.IDLE;
        } else if (this.timer.hasElapsed(70L)) {
            if (this.getRotation().distanceTo(this.serverRotation) < 1.0F) {
                this.phase = RotationPhase.IDLE;
                this.currentTask = null;
            } else {
                this.phase = RotationPhase.RETURNING;
                this.serverRotation = this.snap(
                    this.serverRotation, new RotationAngles(this.stepAngle(this.serverRotation.getYaw(), this.getRotation().getYaw(), this.currentTask.getReturnSpeed()), this.stepAngle(this.serverRotation.getPitch(), this.getRotation().getPitch(), this.currentTask.getReturnSpeed()))
                );
            }
        } else {
            this.phase = RotationPhase.ROTATING;
            this.serverRotation = this.snap(
                this.serverRotation,
                new RotationAngles(this.stepAngle(this.serverRotation.getYaw(), this.currentTask.getRotation().getYaw(), this.currentTask.getYawSpeed()), this.stepAngle(this.serverRotation.getPitch(), this.currentTask.getRotation().getPitch(), this.currentTask.getPitchSpeed()))
            );
        }
    }

    private boolean id_10357(RotationAngles rotation, MovementCorrection movementCorrection, float yawSpeed, float pitchSpeed, float returnSpeed, TaskPriority priority2) {
        int priority = priority2.getPriority();
        if (this.currentTask != null && this.currentTask.getPriority() > priority && this.phase == RotationPhase.ROTATING) {
            return false;
        }

        rotation.setYaw(AngleUtil.computeDiff(this.currentTask == null ? this.getRotation().getYaw() : this.currentTask.getRotation().getYaw(), rotation.getYaw()));
        this.currentTask = new RotationTask(rotation, movementCorrection, yawSpeed, pitchSpeed, returnSpeed, priority);
        this.timer.reset();
        return true;
    }

    public void rotate(RotationAngles rotation, TaskPriority priority) {
        this.rotate(
            rotation,
            MovementCorrection.TARGETED,
            180.0F,
            180.0F,
            180.0F,
            priority
        );
    }

    public boolean id_7744(RotationAngles serverRotation, MovementCorrection movementCorrection, float yawSpeed, float pitchSpeed, float returnSpeed, TaskPriority aboveNormal) {
        if (!this.id_10357(serverRotation, movementCorrection, yawSpeed, pitchSpeed, returnSpeed, aboveNormal)) {
            return false;
        } else {
            this.serverRotation = serverRotation;
            this.phase = RotationPhase.ROTATING;
            this.timer.reset();
            return true;
        }
    }

    public void rotate(RotationAngles rotation) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.rotate(
            rotation,
            MovementCorrection.TARGETED,
            180.0F,
            180.0F,
            180.0F,
            TaskPriority.NORMAL
        );
    }

    public void rotate(RotationAngles rotation, MovementCorrection movementCorrection, float yawSpeed, float pitchSpeed, float returnSpeed) {
        this.rotate(rotation, movementCorrection, yawSpeed, pitchSpeed, returnSpeed, TaskPriority.NORMAL);
    }

    public RotationAngles getZero() {
        return this.zero;
    }

    public void setCurrentTask(RotationTask currentTask) {
        this.currentTask = currentTask;
    }

    public RotationAngles getPreviousRotation() {
        return this.previousRotation;
    }

    public void setZero2(RotationAngles zero) {
        this.zero2 = zero;
    }

    public RotationListeners getRotationListeners() {
        return this.rotationListeners;
    }

    public void setServerRotation(RotationAngles serverRotation) {
        this.serverRotation = serverRotation;
    }

    public RotationAngles createRotation(LivingEntity player) {
        return new RotationAngles(player.getYaw(), player.getPitch());
    }

    public RotationAngles getRotation() {
        return mc.player == null ? RotationAngles.ZERO : this.createRotation(mc.player);
    }

    public void setPreviousRotation(RotationAngles previousRotation) {
        this.previousRotation = previousRotation;
    }

    public Timer getTimer() {
        return this.timer;
    }

    public RotationAngles getZero2() {
        return this.zero2;
    }

    public void setPhase(RotationPhase phase) {
        this.phase = phase;
    }
}
