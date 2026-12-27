package us.m0vy.moondlc.m0vyguard;

public enum WorldBoxRenderMode {
    FILL,
    OUTLINE,
    BOTH,
    NONE;

    private static final WorldBoxRenderMode[] VALUES = $values();

    private static WorldBoxRenderMode[] $values() {
        return new WorldBoxRenderMode[]{FILL, OUTLINE, BOTH, NONE};
    }
}
