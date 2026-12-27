package us.m0vy.moondlc.m0vyguard;

public final class BasicGlyphData {
    private int unicode;
    private float advance;
    private BasicGlyphBounds planeBounds;
    private BasicGlyphBounds atlasBounds;

    public float advance() {
        return this.advance;
    }

    public int unicode() {
        return this.unicode;
    }

    public BasicGlyphBounds atlasBounds() {
        return this.atlasBounds;
    }

    public BasicGlyphBounds planeBounds() {
        return this.planeBounds;
    }
}
