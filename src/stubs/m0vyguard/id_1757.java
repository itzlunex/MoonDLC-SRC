package us.m0vy.moondlc.m0vyguard;

public final class id_1757 {
    private id_1757() {}

    public static double Cls_300(double v) {
        return Math.cos(v);
    }

    public static double Cls_026(double v) {
        return Math.sin(v);
    }

    public static float id_5172(int a, int b, float t) {
        return a + (b - a) * t;
    }

    public static double id_6300(float t, float p0, float p1, float p2, float p3) {
        float u = 1.0F - t;
        return u * u * u * p0 + 3.0F * u * u * t * p1 + 3.0F * u * t * t * p2 + t * t * t * p3;
    }
}
