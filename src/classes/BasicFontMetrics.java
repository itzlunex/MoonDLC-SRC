package us.m0vy.moondlc.m0vyguard;

public final class BasicFontMetrics {
    private float lineHeight;
    private float ascender;
    private float descender;

    public float descender() {
        return this.descender;
    }

    public float lineHeight() {
        return this.lineHeight;
    }

    public float ascender() {
        return this.ascender;
    }

    public float baselineHeight() {
        return this.lineHeight + this.descender;
    }
}
