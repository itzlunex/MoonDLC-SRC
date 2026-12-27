package us.m0vy.moondlc.m0vyguard;

public enum MenuPage {
    MODULES,
    WIDGETS,
    CONFIGS,
    FRIENDS,
    THEMES,
    COSMETICS;

    private static final MenuPage[] VALUES = $values();

    private static MenuPage[] $values() {
        return new MenuPage[]{MODULES, WIDGETS, CONFIGS, FRIENDS, THEMES, COSMETICS};
    }
}
