package us.m0vy.moondlc.m0vyguard;

public enum TrapEscapeState {
    IDLE,
    WAITING;

    private static final TrapEscapeState[] VALUES = $values();

    private static TrapEscapeState[] $values() {
        return new TrapEscapeState[]{IDLE, WAITING};
    }
}
