package us.m0vy.moondlc.m0vyguard;

public class HorizontalGradientColors extends GradientColors {
    public HorizontalGradientColors(ClientColor color, ClientColor color2) {
        super(color, color, color2, color2);
    }

    public HorizontalGradientColors getGradientColors() {
        HorizontalGradientColors horizontalGradientColors = null;

        if (LauncherSession.isVerified()) {
            horizontalGradientColors = new HorizontalGradientColors(this.color4, this.color);
            return horizontalGradientColors;
        }

        LauncherSession.markUnverified();
        throw null;
    }
}
