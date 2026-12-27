package us.m0vy.moondlc.m0vyguard;

public enum MenuSprite {
    id_4545(MenuSpriteSheet.MENU),
    id_4546(MenuSpriteSheet.MENU),
    id_4547(MenuSpriteSheet.MENU),
    Cls_455(MenuSpriteSheet.MENU),
    id_4548(MenuSpriteSheet.MENU),
    id_4549(MenuSpriteSheet.BIG_MENU),
    id_4550(MenuSpriteSheet.BIG_MENU),
    id_4551(MenuSpriteSheet.BIG_MENU),
    id_4552(MenuSpriteSheet.BIG_MENU),
    id_4553(MenuSpriteSheet.BIG_MENU),
    id_4554(MenuSpriteSheet.MENU);

    private final MenuSpriteSheet menuSpriteSheet;
    public final float id_1160;
    private static final MenuSprite[] VALUES = $values();

    MenuSprite(MenuSpriteSheet menu) {
        this.menuSpriteSheet = menu;
        this.id_1160 = menu.id_1006;
        menu.id_1006 = menu.id_1006 + menu.getStep();
    }

    private static MenuSprite[] $values() {
        return new MenuSprite[]{id_4545, id_4546, id_4547, Cls_455, id_4548, id_4549, id_4550, id_4551, id_4552, id_4553, id_4554};
    }

    public MenuSpriteSheet getTexture() {
        return this.menuSpriteSheet;
    }

    public float getX() {
        return this.id_1160;
    }
}
