package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_146 {
    private final float id_2841;
    private final float id_2842;
    private final float id_2843;
    private final float id_2844;
    public static Cls_146 id_2845 = new Cls_146(0.0F, 0.0F, 0.0F, 0.0F);

    public Cls_146(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.id_2841 = topLeftRadius;
        this.id_2842 = topRightRadius;
        this.id_2843 = bottomRightRadius;
        this.id_2844 = bottomLeftRadius;
    }



    public static Cls_146 bottom(float var0, float var1) {
        return new Cls_146(0.0F, 0.0F, var1, var0);
    }

    @Override
    public String toString() {
        return "BorderRadius{topLeftRadius="
            + this.id_2841
            + ", topRightRadius="
            + this.id_2842
            + ", bottomRightRadius="
            + this.id_2843
            + ", bottomLeftRadius="
            + this.id_2844
            + "}";
    }

    public static Cls_146 top(float var0, float var1) {
        return new Cls_146(var0, var1, 0.0F, 0.0F);
    }

    public static Cls_146 left(float var0, float var1) {
        return new Cls_146(var0, 0.0F, 0.0F, var1);
    }

    public static Cls_146 right(float var0, float var1) {
        return new Cls_146(0.0F, var0, var1, 0.0F);
    }

    public static Cls_146 all(float var0) {
        return new Cls_146(var0, var0, var0, var0);
    }

    public float topRightRadius() {
        return this.id_2842;
    }

    public float bottomLeftRadius() {
        return this.id_2844;
    }

    public float topLeftRadius() {
        return this.id_2841;
    }

    public float bottomRightRadius() {
        return this.id_2843;
    }

    public static Cls_146 topRight(float var0) {
        return new Cls_146(0.0F, var0, 0.0F, 0.0F);
    }

    public static Cls_146 topLeft(float var0) {
        return new Cls_146(var0, 0.0F, 0.0F, 0.0F);
    }

    public static Cls_146 bottomLeft(float var0) {
        return new Cls_146(0.0F, 0.0F, 0.0F, var0);
    }

    public static Cls_146 bottomRight(float var0) {
        return new Cls_146(0.0F, 0.0F, var0, 0.0F);
    }
}
