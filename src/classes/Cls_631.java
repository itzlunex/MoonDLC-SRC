package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_631 {
    public final float id_1900;
    public final float id_1901;
    public final float id_1902;
    public final float id_3751;

    public Cls_631(float x, float y, float width, float height) {
        this.id_1900 = x;
        this.id_1901 = y;
        this.id_1902 = width;
        this.id_3751 = height;
    }



    public float x() {
        return this.id_1900;
    }

    public float y() {
        return this.id_1901;
    }

    public float width() {
        return this.id_1902;
    }

    public float height() {
        return this.id_3751;
    }

    public float centerX() {
        return this.id_1900 + this.id_1902 / 2.0F;
    }
}
