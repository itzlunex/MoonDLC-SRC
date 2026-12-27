package us.m0vy.moondlc.m0vyguard;

public class AnimatedColor {
    private static Easing overshootSoft = Easing.OVERSHOOT_SOFT;
    private final long duration;
    private final Animation animation;
    private final Animation animation2;
    private final Animation animation3;
    private final Animation animation4;

    public AnimatedColor(long duration, ClientColor color) {
        this(duration, color, overshootSoft);
    }

    public AnimatedColor(long duration, ClientColor color, Easing easing) {
        this.duration = duration;
        this.animation = new Animation(duration, color.getRed(), easing);
        this.animation2 = new Animation(duration, color.getGreen(), easing);
        this.animation3 = new Animation(duration, color.getBlue(), easing);
        this.animation4 = new Animation(duration, color.getAlpha(), easing);
    }

    public AnimatedColor(long duration) {
        this(duration, overshootSoft);
    }

    public AnimatedColor(long duration, Easing easing) {
        this.duration = duration;
        this.animation = new Animation(duration, easing);
        this.animation2 = new Animation(duration, easing);
        this.animation3 = new Animation(duration, easing);
        this.animation4 = new Animation(duration, easing);
    }

    public void id_0868(Easing easing) {
        this.animation.setEasing(easing);
        this.animation2.setEasing(easing);
        this.animation3.setEasing(easing);
        this.animation4.setEasing(easing);
    }

    public void id_3292(long duration) {
        this.animation.setDuration(duration);
        this.animation2.setDuration(duration);
        this.animation3.setDuration(duration);
        this.animation4.setDuration(duration);
    }

    public ClientColor createColor() {
        return new ClientColor((int)this.animation.getValue(), (int)this.animation2.getValue(), (int)this.animation3.getValue(), (int)this.animation4.getValue());
    }

    public void animateTo(ClientColor c) {
        if (c == null) {
            throw new NullPointerException("targetColor is marked non-null but is null");
        }

        this.animation.animateTo(c.getRed());
        this.animation2.animateTo(c.getGreen());
        this.animation3.animateTo(c.getBlue());
        this.animation4.animateTo(c.getAlpha());
    }

    public void id_2352(ClientColor primaryAccentColor) {
        if (primaryAccentColor == null) {
            throw new NullPointerException("color is marked non-null but is null");
        }

        this.animation.setValue(primaryAccentColor.getRed());
        this.animation2.setValue(primaryAccentColor.getGreen());
        this.animation3.setValue(primaryAccentColor.getBlue());
        this.animation4.setValue(primaryAccentColor.getAlpha());
    }
}
