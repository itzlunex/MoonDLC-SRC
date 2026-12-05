package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_4588;

public class id_6581 implements class_4588 {
    private final class_4588 buf;
    private final int color;
    private final int a;
    private final int r;
    private final int g;
    private final int b;

    public id_6581(class_4588 buf, int color) {
        this.buf = buf;
        this.color = color;
        this.a = (color >>> 24) & 0xFF;
        this.r = (color >>> 16) & 0xFF;
        this.g = (color >>> 8) & 0xFF;
        this.b = color & 0xFF;
    }

    @Override
    public void method_23919(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx, float ny, float nz) {
        this.buf.method_23919(x, y, z, this.color, u, v, overlay, light, nx, ny, nz);
    }

    @Override
    public class_4588 method_22912(float x, float y, float z) {
        this.buf.method_22912(x, y, z);
        return this;
    }

    @Override
    public class_4588 method_1336(int red, int green, int blue, int alpha) {
        this.buf.method_1336(this.r, this.g, this.b, this.a);
        return this;
    }

    @Override
    public class_4588 method_39415(int argb) {
        this.buf.method_1336(this.r, this.g, this.b, this.a);
        return this;
    }

    @Override
    public class_4588 method_22915(float red, float green, float blue, float alpha) {
        this.buf.method_1336(this.r, this.g, this.b, this.a);
        return this;
    }

    @Override
    public class_4588 method_22913(float u, float v) {
        this.buf.method_22913(u, v);
        return this;
    }

    @Override
    public class_4588 method_60796(int u, int v) {
        this.buf.method_60796(u, v);
        return this;
    }

    @Override
    public class_4588 method_22921(int u, int v) {
        this.buf.method_22921(u, v);
        return this;
    }

    public class_4588 method_22922(int u, int v) {
        return this.method_60796(u, v);
    }

    public class_4588 method_22917(int u, int v) {
        return this.method_22921(u, v);
    }

    @Override
    public class_4588 method_22914(float x, float y, float z) {
        this.buf.method_22914(x, y, z);
        return this;
    }
}
