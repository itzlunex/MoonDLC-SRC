package us.m0vy.moondlc.m0vyguard;

public interface MenuEasing {
    MenuEasing OVERSHOOT_STRONG = generate(0.44999998807907104, 1.4500000476837158, 0.49000000953674316, 1.149999976158142);
    MenuEasing OVERSHOOT_MEDIUM = generate(0.44999998807907104, 1.4500000476837158, 0.4300000071525574, 0.9100000262260437);
    MenuEasing OVERSHOOT_FAST = generate(0.10000000149011612, 1.0700000524520874, 0.3400000035762787, 1.0399999618530273);
    MenuEasing OVERSHOOT_SOFT = generate(0.27000001072883606, 1.090000033378601, 0.49000000953674316, 1.059999942779541);
    MenuEasing ANTICIPATE = generate(0.62, -0.16, 0.8, 0.37);
    MenuEasing OVERSHOOT_SNAPPY = generate(0.25, 1.07, 0.11, 1.1);
    MenuEasing EASE_IN_OUT = generate(0.42, 0.0, 0.58, 1.0);
    MenuEasing SMOOTH_STEP = MenuEasing::lambda0;
    MenuEasing CUBIC_IN_OUT_NORMALIZED = MenuEasing::lambda1;
    MenuEasing LINEAR = MenuEasing::lambda2;
    MenuEasing QUAD_IN = MenuEasing::lambda3;
    MenuEasing QUAD_OUT = MenuEasing::lambda4;
    MenuEasing QUAD_IN_OUT = MenuEasing::lambda5;
    MenuEasing CUBIC_IN = MenuEasing::lambda6;
    MenuEasing CUBIC_OUT = MenuEasing::lambda7;
    MenuEasing CUBIC_IN_OUT = MenuEasing::lambda8;
    MenuEasing QUART_IN = MenuEasing::lambda9;
    MenuEasing QUART_OUT = MenuEasing::lambda10;
    MenuEasing QUART_IN_OUT = MenuEasing::lambda11;
    MenuEasing QUINT_IN = MenuEasing::lambda12;
    MenuEasing QUINT_OUT = MenuEasing::lambda13;
    MenuEasing QUINT_IN_OUT = MenuEasing::lambda14;
    MenuEasing SINE_IN = MenuEasing::lambda15;
    MenuEasing SINE_OUT = MenuEasing::lambda16;
    MenuEasing SINE_IN_OUT = MenuEasing::lambda17;
    MenuEasing EXPO_IN = MenuEasing::lambda18;
    MenuEasing EXPO_OUT = MenuEasing::lambda19;
    MenuEasing EXPO_IN_OUT = MenuEasing::lambda20;
    MenuEasing CIRC_IN = MenuEasing::lambda21;
    MenuEasing CIRC_OUT = MenuEasing::lambda22;
    MenuEasing CIRC_IN_OUT = MenuEasing::lambda23;
    MenuElasticEasing ELASTIC_IN = new MenuElasticIn();
    MenuElasticEasing ELASTIC_OUT = new MenuElasticOut();
    MenuElasticEasing ELASTIC_IN_OUT = new MenuElasticInOut();
    MenuBackEasing BACK_IN = new MenuBackIn();
    MenuBackEasing BACK_OUT = new MenuBackOut();
    MenuBackEasing BACK_IN_OUT = new MenuBackInOut();
    MenuEasing BOUNCE_OUT = MenuEasing::lambda24;
    MenuEasing BOUNCE_IN = MenuEasing::lambda25;
    MenuEasing BOUNCE_IN_OUT = MenuEasing::lambda26;

    static MenuEasing generate(double var0, double var2, double var4, double var6) {
        return new MenuCubicBezier(var0, var4, var2, var6);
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
        return -var2 * (float)MenuMathUtil.fastCos(var0 / var3 * 1.5707963267948966) + var2 + var1;
    }

    private static float lambda18(float var0, float var1, float var2, float var3) {
        return var0 == 0.0F ? var1 : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
    }

    private static float lambda25(float var0, float var1, float var2, float var3) {
        return var2 - BOUNCE_OUT.ease(var3 - var0, 0.0F, var2, var3) + var1;
    }

    private static float lambda16(float var0, float var1, float var2, float var3) {
        return var2 * (float)MenuMathUtil.fastSin(var0 / var3 * 1.5707963267948966) + var1;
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

    private static float lambda26(float var0, float var1, float var2, float var3) {
        return var0 < var3 / 2.0F
            ? BOUNCE_IN.ease(var0 * 2.0F, 0.0F, var2, var3) * 0.5F + var1
            : BOUNCE_OUT.ease(var0 * 2.0F - var3, 0.0F, var2, var3) * 0.5F + var2 * 0.5F + var1;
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
        return -var2 / 2.0F * ((float)MenuMathUtil.fastCos(3.141592653589793 * var0 / var3) - 1.0F) + var1;
    }

    float ease(float var1, float var2, float var3, float var4);
}
