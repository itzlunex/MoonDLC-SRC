package us.m0vy.moondlc.m0vyguard;

public enum MenuButtonSprite {
    id_2273(MenuSpriteStep.id_2275),
    id_2276(MenuSpriteStep.id_2275),
    id_2277(MenuSpriteStep.id_2275),
    id_2278(MenuSpriteStep.id_2275),
    id_0422(MenuSpriteStep.id_2275),
    id_2279(MenuSpriteStep.id_2280),
    id_2281(MenuSpriteStep.id_2280),
    id_2282(MenuSpriteStep.id_2280),
    id_2283(MenuSpriteStep.id_2280),
    id_2284(MenuSpriteStep.id_2280),
    id_2285(MenuSpriteStep.id_2275);

    private final MenuSpriteStep menuSpriteStep;
    public final float Cls_661;
    private static final MenuButtonSprite[] VALUES = $values();

    MenuButtonSprite(MenuSpriteStep menuSpriteStep) {
        this.menuSpriteStep = menuSpriteStep;
        this.Cls_661 = menuSpriteStep.id_2288;
        menuSpriteStep.id_2288 = menuSpriteStep.id_2288 + menuSpriteStep.getStep();
    }

    private static MenuButtonSprite[] $values() {
        return new MenuButtonSprite[]{id_2273, id_2276, id_2277, id_2278, id_0422, id_2279, id_2281, id_2282, id_2283, id_2284, id_2285};
    }

    public MenuSpriteStep getTexture() {
        return this.menuSpriteStep;
    }

    public float getX() {
        return this.Cls_661;
    }
}
