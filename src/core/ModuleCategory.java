package us.m0vy.moondlc.m0vyguard;

public enum ModuleCategory {
    COMBAT,
    MOVEMENT,
    RENDER,
    PLAYER,
    MISC,
    OTHER;

    private static final ModuleCategory[] VALUES = $values();

    private static ModuleCategory[] $values() {
        return new ModuleCategory[]{COMBAT, MOVEMENT, RENDER, PLAYER, MISC};
    }
}
