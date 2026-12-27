package us.m0vy.moondlc.m0vyguard;

public class MenuVerticalGradient extends MenuGradientColors {
    public MenuVerticalGradient(MenuColor color, MenuColor color2) {
        super(color, color2, color, color2);
    }

    public MenuVerticalGradient createMenuVerticalGradient() {
        return new MenuVerticalGradient(this.color4, this.color);
    }
}
