package us.m0vy.moondlc.m0vyguard;

public interface Easing {
    Easing OVERSHOOT_STRONG = generate(0.44999998807907104, 1.4500000476837158, 0.49000000953674316, 1.149999976158142);
    Easing OVERSHOOT_MEDIUM = generate(0.44999998807907104, 1.4500000476837158, 0.4300000071525574, 0.9100000262260437);
    Easing OVERSHOOT_FAST = generate(0.10000000149011612, 1.0700000524520874, 0.3400000035762787, 1.0399999618530273);
    Easing OVERSHOOT_SOFT = generate(0.27000001072883606, 1.090000033378601, 0.49000000953674316, 1.059999942779541);
    Easing ANTICIPATE = generate(0.62, -0.16, 0.8, 0.37);
    Easing OVERSHOOT_SNAPPY = generate(0.25, 1.07, 0.11, 1.1);
    Easing EASE_IN_OUT = generate(0.42, 0.0, 0.58, 1.0);
    Easing SMOOTH_STEP = Easing::lambda0;
    Easing CUBIC_IN_OUT_NORMALIZED = Easing::lambda1;
    Easing LINEAR = Easing::lambda2;
    Easing QUAD_IN = Easing::lambda3;
    Easing QUAD_OUT = Easing::lambda4;
    Easing QUAD_IN_OUT = Easing::lambda5;
    Easing CUBIC_IN = Easing::lambda6;
    Easing CUBIC_OUT = Easing::lambda7;
    Easing CUBIC_IN_OUT = Easing::lambda8;
    Easing QUART_IN = Easing::lambda9;
    Easing QUART_OUT = Easing::lambda10;
    Easing QUART_IN_OUT = Easing::lambda11;
    Easing QUINT_IN = Easing::lambda12;
    Easing QUINT_OUT = Easing::lambda13;
    Easing QUINT_IN_OUT = Easing::lambda14;
    Easing SINE_IN = Easing::lambda15;
    Easing SINE_OUT = Easing::lambda16;
    Easing SINE_IN_OUT = Easing::lambda17;
    Easing EXPO_IN = Easing::lambda18;
    Easing EXPO_OUT = Easing::lambda19;
    Easing EXPO_IN_OUT = Easing::lambda20;
    Easing CIRC_IN = Easing::lambda21;
    Easing CIRC_OUT = Easing::lambda22;
    Easing CIRC_IN_OUT = Easing::lambda23;
    ElasticEasing ELASTIC_IN = new ElasticIn();
    ElasticEasing ELASTIC_OUT = new ElasticOut();
    ElasticEasing ELASTIC_IN_OUT = new ElasticInOut();
    BackEasing BACK_IN = new BackIn();
    BackEasing BACK_OUT = new BackOut();
    BackEasing BACK_IN_OUT = new BackInOut();
    Easing BOUNCE_OUT = Easing::lambda24;
    Easing BOUNCE_IN = Easing::lambda25;
    Easing BOUNCE_IN_OUT = Easing::lambda26;

    static Easing generate(double var0, double var2, double var4, double var6) {
        return new CubicBezierEasing(var0, var4, var2, var6);
    }

    private static float lambda0(float var0, float var1, float var2, float var3) {
        float var4 = var2 * var0 / var3 + var1;
        return (float)(-2.0 * Math.pow(var4, 3.0) + 3.0 * Math.pow(var4, 2.0));
    }

    private static float lambda1(float var0, float var1, float var2, float var3) {
        float var4 = var2 * var0 / var3 + var1;
        return var4 < 0.5 ? 4.0F * var4 * var4 * var4 : (float)(1.0 - Math.pow(-2.0F * var4 + 2.0F, 3.0) / 2.0);
    }

    private static float lambda19(float var0, float var1, float var2, float var3) {
        return var0 == var3 ? var1 + var2 : var2 * (-((float)Math.pow(2.0, -10.0F * var0 / var3)) + 1.0F) + var1;
    }

    private static float lambda14(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * var4 * var4 * var4 * var4 * var4 + var1
            : var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 * var5 * var5 + 2.0F) + var1;
    }

    private static float lambda24(float var0, float var1, float var2, float var3) {
        if ((var0 = var0 / var3) < 0.36363637F) {
            return var2 * (7.5625F * var0 * var0) + var1;
        } else if (var0 < 0.72727275F) {
            float var7;
            return var2 * (7.5625F * (var7 = var0 - 0.54545456F) * var7 + 0.75F) + var1;
        } else {
            float var4;
            float var5;
            return var0 < 0.90909094F
                ? var2 * (7.5625F * (var4 = var0 - 0.8181818F) * var4 + 0.9375F) + var1
                : var2 * (7.5625F * (var5 = var0 - 0.95454544F) * var5 + 0.984375F) + var1;
        }
    }

    private static float lambda22(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (float)Math.sqrt(1.0F - (var4 = var0 / var3 - 1.0F) * var4) + var1;
    }

    private static float lambda20(float var0, float var1, float var2, float var3) {
        if (var0 == 0.0F) {
            return var1;
        }

        if (var0 == var3) {
            return var1 + var2;
        }

        float var4;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * (float)Math.pow(2.0, 10.0F * (var4 - 1.0F)) + var1
            : var2 / 2.0F * (-((float)Math.pow(2.0, -10.0F * --var4)) + 2.0F) + var1;
    }

    private static float lambda12(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 * var4 * var4 * var4 + var1;
    }

    private static float lambda21(float var0, float var1, float var2, float var3) {
        float var4;
        return -var2 * ((float)Math.sqrt(1.0F - (var4 = var0 / var3) * var4) - 1.0F) + var1;
    }

    private static float lambda23(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? -var2 / 2.0F * ((float)Math.sqrt(1.0F - var4 * var4) - 1.0F) + var1
            : var2 / 2.0F * ((float)Math.sqrt(1.0F - (var5 = var4 - 2.0F) * var5) + 1.0F) + var1;
    }

    private static float lambda11(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * var4 * var4 * var4 * var4 + var1
            : -var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 * var5 - 2.0F) + var1;
    }

    private static float lambda13(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 * var4 * var4 + 1.0F) + var1;
    }

    private static float lambda15(float var0, float var1, float var2, float var3) {
        return -var2 * (float)MathUtil.fastCos(var0 / var3 * 1.5707963267948966) + var2 + var1;
    }

    private static float lambda18(float var0, float var1, float var2, float var3) {
        return var0 == 0.0F ? var1 : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
    }

    private static float lambda25(float var0, float var1, float change, float duration) {
        return change - BOUNCE_OUT.ease(duration - var0, 0.0F, change, duration) + var1;
    }

    private static float lambda16(float var0, float var1, float var2, float var3) {
        return var2 * (float)MathUtil.fastSin(var0 / var3 * 1.5707963267948966) + var1;
    }

    private static float lambda3(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 + var1;
    }

    private static float lambda4(float var0, float var1, float var2, float var3) {
        float var4;
        return -var2 * (var4 = var0 / var3) * (var4 - 2.0F) + var1;
    }

    private static float lambda6(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 * var4 + var1;
    }

    private static float lambda26(float var0, float var1, float change, float duration) {
        return var0 < duration / 2.0F
            ? BOUNCE_IN.ease(var0 * 2.0F, 0.0F, change, duration) * 0.5F + var1
            : BOUNCE_OUT.ease(var0 * 2.0F - duration, 0.0F, change, duration) * 0.5F + change * 0.5F + var1;
    }

    private static float lambda7(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 + 1.0F) + var1;
    }

    private static float lambda9(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 * var4 * var4 + var1;
    }

    private static float lambda2(float var0, float var1, float var2, float var3) {
        return var2 * var0 / var3 + var1;
    }

    private static float lambda5(float var0, float var1, float var2, float var3) {
        float var4;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F ? var2 / 2.0F * var4 * var4 + var1 : -var2 / 2.0F * (--var4 * (var4 - 2.0F) - 1.0F) + var1;
    }

    private static float lambda8(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * var4 * var4 * var4 + var1
            : var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 + 2.0F) + var1;
    }

    private static float lambda10(float var0, float var1, float var2, float var3) {
        float var4;
        return -var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 * var4 - 1.0F) + var1;
    }

    private static float lambda17(float var0, float var1, float var2, float var3) {
        return -var2 / 2.0F * ((float)MathUtil.fastCos(3.141592653589793 * var0 / var3) - 1.0F) + var1;
    }

    float ease(float time, float start, float change, float duration);
}
