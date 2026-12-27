package us.m0vy.moondlc.m0vyguard;

public class MenuGradientColors {
    protected final MenuColor color;
    protected final MenuColor color2;
    protected final MenuColor color3;
    protected final MenuColor color4;

    protected MenuGradientColors(MenuColor color, MenuColor color2, MenuColor color3, MenuColor color4) {
        this.color = color;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
    }

    public MenuColor getColor3() {
        return this.color3;
    }

    public MenuColor getColor2() {
        return this.color2;
    }

    public MenuGradientColors createMenuVerticalGradient() {
        return this;
    }

    public MenuColor getColor() {
        return this.color;
    }

    public MenuColor getColor4() {
        return this.color4;
    }

    public static MenuGradientColors createMenuGradientColors(MenuColor color, MenuColor color2, MenuColor color3, MenuColor color4) {
        return new MenuGradientColors(color, color2, color3, color4);
    }
}
