package us.m0vy.moondlc.m0vyguard;

public final class GuiMathUtil {
    private GuiMathUtil() {}

    public static double cos(double v) {
        return Math.cos(v);
    }

    public static double sin(double v) {
        return Math.sin(v);
    }

    public static float lerp(int a, int b, float t) {
        return a + (b - a) * t;
    }

    public static double cubicBezier(float t, float p0, float p1, float p2, float p3) {
        float u = 1.0F - t;
        return u * u * u * p0 + 3.0F * u * u * t * p1 + 3.0F * u * t * t * p2 + t * t * t * p3;
    }
}
