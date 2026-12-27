package us.m0vy.moondlc.m0vyguard;

public final class ColorPresetSwatch {
    public boolean forward = true;
    public ClientColor c;
    public final Animation animation = new Animation(200L, Easing.QUART_IN);
    public final Animation animation2 = new Animation(200L, Easing.QUART_IN);

    public ColorPresetSwatch(ClientColor c) {
        this.c = c;
    }
}
