package us.m0vy.moondlc.m0vyguard;

public enum ItemUseState {
    IDLE,
    SWAPPED,
    USED;

    private static final ItemUseState[] VALUES = $values();

    private static ItemUseState[] $values() {
        return new ItemUseState[]{IDLE, SWAPPED, USED};
    }
}
