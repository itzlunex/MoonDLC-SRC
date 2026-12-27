package us.m0vy.moondlc.m0vyguard;

public final class Cls_691 {
    private final float id_2877;
    private final float id_10315;
    private final float id_10316;
    private final float id_10317;
    public static final Cls_691 KillEffectsModule = new Cls_691(0.0F, 0.0F, 0.0F, 0.0F);

    public Cls_691(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.id_2877 = topLeftRadius;
        this.id_10315 = topRightRadius;
        this.id_10316 = bottomRightRadius;
        this.id_10317 = bottomLeftRadius;
    }

    public static Cls_691 bottom(float var0, float var1) {
        return new Cls_691(0.0F, 0.0F, var1, var0);
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_691 that)) return false;
        return java.util.Objects.equals(this.id_2877, that.id_2877) && java.util.Objects.equals(this.id_10315, that.id_10315) && java.util.Objects.equals(this.id_10316, that.id_10316) && java.util.Objects.equals(this.id_10317, that.id_10317);
    }

    @Override
    public String toString() {
        return "BorderRadius{topLeftRadius="
            + this.id_2877
            + ", topRightRadius="
            + this.id_10315
            + ", bottomRightRadius="
            + this.id_10316
            + ", bottomLeftRadius="
            + this.id_10317
            + "}";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_2877, this.id_10315, this.id_10316, this.id_10317);
    }

    public static Cls_691 top(float var0, float var1) {
        if (!Cls_834.id_0021()) {
            avcswdgkcs2();
            throw null;
        }

        return new Cls_691(var0, var1, 0.0F, 0.0F);
    }

    public static Cls_691 left(float var0, float var1) {
        return new Cls_691(var0, 0.0F, 0.0F, var1);
    }

    public static Cls_691 right(float var0, float var1) {
        return new Cls_691(0.0F, var0, var1, 0.0F);
    }

    public static Cls_691 all(float var0) {
        return new Cls_691(var0, var0, var0, var0);
    }

    public float topRightRadius() {
        return this.id_10315;
    }

    public float bottomLeftRadius() {
        return this.id_10317;
    }

    public float topLeftRadius() {
        return this.id_2877;
    }

    public float bottomRightRadius() {
        return this.id_10316;
    }

    public static Cls_691 topRight(float var0) {
        Cls_691 var1 = null;

        if (!Cls_834.id_0025()) {
            var1 = new Cls_691(0.0F, var0, 0.0F, 0.0F);
            return var1;
        }

        throw null;
    }

    public static Cls_691 topLeft(float var0) {
        return new Cls_691(var0, 0.0F, 0.0F, 0.0F);
    }

    public static Cls_691 bottomLeft(float var0) {
        return new Cls_691(0.0F, 0.0F, 0.0F, var0);
    }

    public static Cls_691 bottomRight(float var0) {
        return new Cls_691(0.0F, 0.0F, var0, 0.0F);
    }

    private static void avcswdgkcs2() {
        Cls_834.id_0022();
    }

    private static String[] rjnc8bkmzw0g(String var0) {
        return var0.split("\u0001\u0014", -1);
    }
}
