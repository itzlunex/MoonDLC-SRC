package us.m0vy.moondlc.m0vyguard;

public enum ElytraSwapState {
    IDLE,
    SWAPPING;

    private static final ElytraSwapState[] VALUES = $values();

    private static ElytraSwapState[] $values() {
        return new ElytraSwapState[]{IDLE, SWAPPING};
    }
}
