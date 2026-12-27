package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.VertexConsumer;

public class TintedVertexConsumer implements VertexConsumer {
    private final VertexConsumer buf;
    private final int color;
    private final int a;
    private final int r;
    private final int g;
    private final int b;

    public TintedVertexConsumer(VertexConsumer buf, int color) {
        this.buf = buf;
        this.color = color;
        this.a = (color >>> 24) & 0xFF;
        this.r = (color >>> 16) & 0xFF;
        this.g = (color >>> 8) & 0xFF;
        this.b = color & 0xFF;
    }

    @Override
    public void vertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx, float ny, float nz) {
        this.buf.vertex(x, y, z, this.color, u, v, overlay, light, nx, ny, nz);
    }

    @Override
    public VertexConsumer vertex(float x, float y, float z) {
        this.buf.vertex(x, y, z);
        return this;
    }

    @Override
    public VertexConsumer color(int red, int green, int blue, int alpha) {
        this.buf.color(this.r, this.g, this.b, this.a);
        return this;
    }

    @Override
    public VertexConsumer color(int argb) {
        this.buf.color(this.r, this.g, this.b, this.a);
        return this;
    }

    @Override
    public VertexConsumer color(float red, float green, float blue, float alpha) {
        this.buf.color(this.r, this.g, this.b, this.a);
        return this;
    }

    @Override
    public VertexConsumer texture(float u, float v) {
        this.buf.texture(u, v);
        return this;
    }

    @Override
    public VertexConsumer overlay(int u, int v) {
        this.buf.overlay(u, v);
        return this;
    }

    @Override
    public VertexConsumer light(int u, int v) {
        this.buf.light(u, v);
        return this;
    }

    @Override
    public VertexConsumer normal(float x, float y, float z) {
        this.buf.normal(x, y, z);
        return this;
    }
}
