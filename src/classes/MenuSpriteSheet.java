package us.m0vy.moondlc.m0vyguard;

public enum MenuSpriteSheet {
    MENU("icons/batched/menu.png", 96.0F, 16.0F, 16.0F),
    BIG_MENU("icons/batched/bigmenu.png", 120.0F, 20.0F, 20.0F);

    private final String text;
    private final float id_1003;
    private final float id_1004;
    private final float id_1005;
    public float id_1006;
    private static final MenuSpriteSheet[] VALUES = $values();

    MenuSpriteSheet(String text, float var4, float var5, float var6) {
        this.text = text;
        this.id_1003 = var4;
        this.id_1004 = var5;
        this.id_1005 = var6;
    }

    private static MenuSpriteSheet[] $values() {
        return new MenuSpriteSheet[]{MENU, BIG_MENU};
    }

    public float getStep() {
        return this.id_1005;
    }

    public String getTexture() {
        return this.text;
    }

    public float getX() {
        return this.id_1006;
    }

    public float getWidth() {
        return this.id_1003;
    }

    public float getHeight() {
        return this.id_1004;
    }
}
