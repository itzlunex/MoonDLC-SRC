package us.m0vy.moondlc.m0vyguard;

public enum AimAxis {
    YAW,
    PITCH;

    private static final AimAxis[] VALUES = $values();

    private static AimAxis[] $values() {
        return new AimAxis[]{YAW, PITCH};
    }
}
