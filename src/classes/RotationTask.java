package us.m0vy.moondlc.m0vyguard;

public class RotationTask {
    private final RotationAngles rotation;
    private final MovementCorrection movementCorrection;
    private final float yawSpeed;
    private final float pitchSpeed;
    private final float returnSpeed;
    private final int priority;

    public RotationTask(RotationAngles rotation, MovementCorrection movementCorrection, float yawSpeed, float pitchSpeed, float returnSpeed, int priority) {
        this.rotation = rotation;
        this.movementCorrection = movementCorrection;
        this.yawSpeed = yawSpeed;
        this.pitchSpeed = pitchSpeed;
        this.priority = priority;
        this.returnSpeed = returnSpeed;
    }

    public RotationTask(RotationAngles rotation, float yawSpeed, float pitchSpeed, long returnSpeed, int priority) {
        this(rotation, MovementCorrection.NONE, yawSpeed, pitchSpeed, (float)returnSpeed, priority);
    }

    public MovementCorrection getMovementCorrection() {
        return this.movementCorrection;
    }

    public int getPriority() {
        return this.priority;
    }

    public float getYawSpeed() {
        return this.yawSpeed;
    }

    public float getReturnSpeed() {
        return this.returnSpeed;
    }

    public float getPitchSpeed() {
        return this.pitchSpeed;
    }

    public RotationAngles getRotation() {
        return this.rotation;
    }
}
