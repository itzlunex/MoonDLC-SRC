package us.m0vy.moondlc.m0vyguard;

public enum RotationPhase {
    IDLE,
    ROTATING,
    RETURNING;

    private static final RotationPhase[] VALUES = $values();

    private static RotationPhase[] $values() {
        return new RotationPhase[]{IDLE, ROTATING, RETURNING};
    }
}
