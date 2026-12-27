package us.m0vy.moondlc.m0vyguard;

public enum ItemSwapMode {
    GRIM,
    STRICT,
    VANILLA,
    NONE;

    private static final ItemSwapMode[] VALUES = $values();

    private static ItemSwapMode[] $values() {
        return new ItemSwapMode[]{GRIM, STRICT, VANILLA, NONE};
    }
}
