package us.m0vy.moondlc.m0vyguard;

public class GradientColors {
    protected final ClientColor color;
    protected final ClientColor color2;
    protected final ClientColor color3;
    protected final ClientColor color4;

    protected GradientColors(ClientColor color, ClientColor color2, ClientColor color3, ClientColor color4) {
        this.color = color;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
    }

    public ClientColor getColor() {
        return this.color;
    }

    public ClientColor getColor4() {
        return this.color4;
    }

    public GradientColors getGradientColors() {
        return this;
    }

    public static GradientColors createGradientColors(ClientColor color, ClientColor backgroundColor, ClientColor textColor, ClientColor backgroundColor2) {
        return new GradientColors(color, backgroundColor, textColor, backgroundColor2);
    }

    public ClientColor getColor3() {
        return this.color3;
    }

    public ClientColor getColor2() {
        return this.color2;
    }
}
