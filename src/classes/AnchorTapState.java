package us.m0vy.moondlc.m0vyguard;

public enum AnchorTapState {
    IDLE,
    PLANNING,
    ROTATING,
    RESTORING_SLOT,
    WAITING;

    private static final AnchorTapState[] VALUES = $values();

    private static AnchorTapState[] $values() {
        return new AnchorTapState[]{IDLE, PLANNING, ROTATING, RESTORING_SLOT, WAITING};
    }
}
