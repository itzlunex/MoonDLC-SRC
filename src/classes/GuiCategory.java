package us.m0vy.moondlc.m0vyguard;

public enum GuiCategory {
    COMBAT("Combat", "0"),
    MOVEMENT("Movement", "1"),
    PLAYER("Player", "2"),
    RENDER("Render", "3"),
    MISC("Misc", "4"),
    THEMES("Themes", "G"),
    CONFIGS("Configs", "5"),
    FRIENDS("Friends", "2");

    private final String text;
    private final String text2;
    private static final GuiCategory[] GUI_CATEGORIES = $values$();

    public String getName() {
        return this.text;
    }

    GuiCategory(String text, String text2) {
        this.text = text;
        this.text2 = text2;
    }

    private static GuiCategory[] $values$() {
        GuiCategory[] guiCategories = new GuiCategory[8];
        guiCategories[0] = COMBAT;
        guiCategories[1] = MOVEMENT;
        guiCategories[2] = PLAYER;
        guiCategories[3] = RENDER;
        guiCategories[4] = MISC;
        guiCategories[5] = THEMES;
        guiCategories[6] = CONFIGS;
        guiCategories[7] = FRIENDS;
        return guiCategories;
    }

    public String getIcon() {
        return this.text2;
    }
}
