package us.m0vy.moondlc.m0vyguard;

public enum RotationPriority {
    HIGHEST(5),
    VERY_HIGH(4),
    HIGH(3),
    ELEVATED(2),
    ABOVE_NORMAL(1),
    NORMAL(0),
    LOW(-1),
    LOWEST(-2);

    private final int priority;
    private static final RotationPriority[] VALUES = $values();

    RotationPriority(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return this.priority;
    }

    private static RotationPriority[] $values() {
        RotationPriority[] rotationPriorities = new RotationPriority[8];
        rotationPriorities[0] = HIGHEST;
        rotationPriorities[1] = VERY_HIGH;
        rotationPriorities[2] = HIGH;
        rotationPriorities[3] = ELEVATED;
        rotationPriorities[4] = ABOVE_NORMAL;
        rotationPriorities[5] = NORMAL;
        rotationPriorities[6] = LOW;
        rotationPriorities[7] = LOWEST;
        return rotationPriorities;
    }
}
