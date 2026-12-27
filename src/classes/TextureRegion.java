package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public final class TextureRegion {
    private final Identifier texture;
    private final float u1;
    private final float v1;
    private final float u2;
    private final float v2;
    private final int width;
    private final int height;

    public TextureRegion(Identifier texture, float u1, float v1, float u2, float v2, int width, int height) {
        this.texture = texture;
        this.u1 = u1;
        this.v1 = v1;
        this.u2 = u2;
        this.v2 = v2;
        this.width = width;
        this.height = height;
    }

    public float v1() {
        return this.v1;
    }

    public float v2() {
        return this.v2;
    }

    public float u2() {
        return this.u2;
    }

    public float u1() {
        return this.u1;
    }

    public int width() {
        return this.width;
    }

    public int height() {
        return this.height;
    }

    public Identifier texture() {
        return this.texture;
    }
}
