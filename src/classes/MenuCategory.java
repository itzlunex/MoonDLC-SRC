package us.m0vy.moondlc.m0vyguard;

public enum MenuCategory {
    COMBAT("Combat", ModuleCategory.COMBAT, MenuSprite.id_4545, MenuSprite.id_4549),
    MOVEMENT("Movement", ModuleCategory.MOVEMENT, MenuSprite.id_4546, MenuSprite.id_4550),
    VISUALS("Visuals", ModuleCategory.RENDER, MenuSprite.id_4547, MenuSprite.id_4551),
    PLAYER("Player", ModuleCategory.PLAYER, MenuSprite.Cls_455, MenuSprite.id_4552),
    OTHER("Other", ModuleCategory.MISC, MenuSprite.id_4548, MenuSprite.id_4553);

    private final String text;
    private final ModuleCategory moduleCategory;
    private final MenuSprite menuSprite;
    private final MenuSprite menuSprite2;
    private static final MenuCategory[] VALUES = $values();

    public String getName() {
        return this.text;
    }

    MenuCategory(String text, ModuleCategory combat, MenuSprite menuSprite, MenuSprite menuSprite2) {
        this.text = text;
        this.moduleCategory = combat;
        this.menuSprite = menuSprite;
        this.menuSprite2 = menuSprite2;
    }

    private static MenuCategory[] $values() {
        return new MenuCategory[]{COMBAT, MOVEMENT, VISUALS, PLAYER, OTHER};
    }

    public ModuleCategory getCategory() {
        return this.moduleCategory;
    }

    public MenuSprite getMenuSprite() {
        return this.menuSprite;
    }

    public MenuSprite getBigMenuSprite() {
        return this.menuSprite2;
    }
}
