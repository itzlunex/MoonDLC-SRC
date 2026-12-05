package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_549 {
    private final float id_1203;
    private final float id_5597;
    private final float Cls_286;
    private final float id_8196;
    public static Cls_549 id_6336 = new Cls_549(0.0F, 0.0F, 0.0F, 0.0F);

    public Cls_549(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.id_1203 = topLeftRadius;
        this.id_5597 = topRightRadius;
        this.Cls_286 = bottomRightRadius;
        this.id_8196 = bottomLeftRadius;
    }



    public static Cls_549 bottom(float var0, float var1) {
        return new Cls_549(0.0F, 0.0F, var1, var0);
    }

    @Override
    public String toString() {
        return "BorderRadius{topLeftRadius="
            + this.id_1203
            + ", topRightRadius="
            + this.id_5597
            + ", bottomRightRadius="
            + this.Cls_286
            + ", bottomLeftRadius="
            + this.id_8196
            + "}";
    }

    public static Cls_549 top(float var0, float var1) {
        return new Cls_549(var0, var1, 0.0F, 0.0F);
    }

    public static Cls_549 left(float var0, float var1) {
        return new Cls_549(var0, 0.0F, 0.0F, var1);
    }

    public static Cls_549 right(float var0, float var1) {
        return new Cls_549(0.0F, var0, var1, 0.0F);
    }

    public static Cls_549 all(float var0) {
        return new Cls_549(var0, var0, var0, var0);
    }

    public float topRightRadius() {
        return this.id_5597;
    }

    public float bottomLeftRadius() {
        return this.id_8196;
    }

    public float topLeftRadius() {
        return this.id_1203;
    }

    public float bottomRightRadius() {
        return this.Cls_286;
    }

    public static Cls_549 topRight(float var0) {
        return new Cls_549(0.0F, var0, 0.0F, 0.0F);
    }

    public static Cls_549 topLeft(float var0) {
        return new Cls_549(var0, 0.0F, 0.0F, 0.0F);
    }

    public static Cls_549 bottomLeft(float var0) {
        return new Cls_549(0.0F, 0.0F, 0.0F, var0);
    }

    public static Cls_549 bottomRight(float var0) {
        return new Cls_549(0.0F, 0.0F, var0, 0.0F);
    }
}
