package us.m0vy.moondlc.m0vyguard;

public enum SprintResetDecision {
    PACKET,
    LEGIT,
    NONE;

    private static final SprintResetDecision[] VALUES = $values();

    private static SprintResetDecision[] $values() {
        return new SprintResetDecision[]{PACKET, LEGIT, NONE};
    }
}
