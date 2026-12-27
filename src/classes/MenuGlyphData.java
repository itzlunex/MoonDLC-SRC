package us.m0vy.moondlc.m0vyguard;

public final class MenuGlyphData {
    private int unicode;
    private float advance;
    private MenuGlyphBounds planeBounds;
    private MenuGlyphBounds atlasBounds;

    public float advance() {
        return this.advance;
    }

    public int unicode() {
        return this.unicode;
    }

    public MenuGlyphBounds atlasBounds() {
        return this.atlasBounds;
    }

    public MenuGlyphBounds planeBounds() {
        return this.planeBounds;
    }
}
