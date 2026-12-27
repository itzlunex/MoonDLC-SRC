package us.m0vy.moondlc.m0vyguard;

public enum MovementCorrection {
    NONE,
    TARGETED,
    SILENT;

    private static final MovementCorrection[] VALUES = $values();

    private static MovementCorrection[] $values() {
        return new MovementCorrection[]{NONE, TARGETED, SILENT};
    }
}
