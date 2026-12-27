package us.m0vy.moondlc.m0vyguard;

public final class MsdfGlyphData {
    private int unicode;
    private float advance;
    private MsdfGlyphBounds planeBounds;
    private MsdfGlyphBounds atlasBounds;

    public float advance() {
        return this.advance;
    }

    public int unicode() {
        return this.unicode;
    }

    public MsdfGlyphBounds atlasBounds() {
        return this.atlasBounds;
    }

    public MsdfGlyphBounds planeBounds() {
        return this.planeBounds;
    }
}
