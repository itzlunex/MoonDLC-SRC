package us.m0vy.moondlc.m0vyguard;

public interface GuiEasing {
    GuiEasing OVERSHOOT_STRONG = cubicBezier(0.45, 1.45, 0.49, 1.15);
    GuiEasing OVERSHOOT_SOFT = cubicBezier(0.27, 1.09, 0.49, 1.06);
    GuiEasing ANTICIPATE = cubicBezier(0.62, -0.16, 0.8, 0.37);
    GuiEasing SMOOTH_STEP = GuiEasing::lambda0;
    GuiEasing CUBIC_IN_OUT_NORMALIZED = GuiEasing::lambda1;
    GuiEasing LINEAR = GuiEasing::lambda2;
    GuiEasing QUAD_IN = GuiEasing::lambda3;
    GuiEasing QUAD_OUT = GuiEasing::lambda4;
    GuiEasing QUAD_IN_OUT = GuiEasing::lambda5;
    GuiEasing CUBIC_IN = GuiEasing::lambda6;
    GuiEasing CUBIC_OUT = GuiEasing::lambda7;
    GuiEasing CUBIC_IN_OUT = GuiEasing::lambda8;
    GuiEasing QUART_IN = GuiEasing::lambda9;
    GuiEasing QUART_OUT = GuiEasing::lambda10;
    GuiEasing QUART_IN_OUT = GuiEasing::lambda11;
    GuiEasing QUINT_IN = GuiEasing::lambda12;
    GuiEasing QUINT_OUT = GuiEasing::lambda13;
    GuiEasing QUINT_IN_OUT = GuiEasing::lambda14;
    GuiEasing SINE_IN = GuiEasing::lambda15;
    GuiEasing SINE_OUT = GuiEasing::lambda16;
    GuiEasing SINE_IN_OUT = GuiEasing::lambda17;
    GuiEasing EXPO_IN = GuiEasing::lambda18;
    GuiEasing EXPO_OUT = GuiEasing::lambda19;
    GuiEasing EXPO_IN_OUT = GuiEasing::lambda20;
    GuiEasing CIRC_IN = GuiEasing::lambda21;
    GuiEasing CIRC_OUT = GuiEasing::lambda22;
    GuiEasing CIRC_IN_OUT = GuiEasing::lambda23;
    GuiElasticEasing ELASTIC_IN = new GuiElasticIn();
    GuiElasticEasing ELASTIC_OUT = new GuiElasticOut();
    GuiElasticEasing ELASTIC_IN_OUT = new GuiElasticInOut();
    GuiBackEasing BACK_IN = new GuiBackIn();
    GuiBackEasing BACK_OUT = new GuiBackOut();
    GuiBackEasing BACK_IN_OUT = new GuiBackInOut();
    GuiEasing BOUNCE_OUT = GuiEasing::lambda24;
    GuiEasing BOUNCE_IN = GuiEasing::lambda25;
    GuiEasing BOUNCE_IN_OUT = GuiEasing::lambda26;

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
            return var2 * 7.5625F * var0 * var0 + var1;
        } else if (var0 < 0.72727275F) {
            float var7;
            return var2 * (7.5625F * (var7 = var0 - 0.54545456F) * var7 + 0.75F) + var1;
        } else {
            float var5;
            float var6;
            return var0 < 0.90909094F
                ? var2 * (7.5625F * (var5 = var0 - 0.8181818F) * var5 + 0.9375F) + var1
                : var2 * (7.5625F * (var6 = var0 - 0.95454544F) * var6 + 0.984375F) + var1;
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
        return -var2 * (float)GuiMathUtil.cos(var0 / var3 * 1.5707963267948966) + var2 + var1;
    }

    private static float lambda18(float var0, float var1, float var2, float var3) {
        return var0 == 0.0F ? var1 : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
    }

    private static float lambda25(float var0, float var1, float var2, float var3) {
        return var2 - BOUNCE_OUT.ease(var3 - var0, 0.0F, var2, var3) + var1;
    }

    private static float lambda16(float var0, float var1, float var2, float var3) {
        return var2 * (float)GuiMathUtil.sin(var0 / var3 * 1.5707963267948966) + var1;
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
        return -var2 / 2.0F * ((float)GuiMathUtil.cos(3.141592653589793 * var0 / var3) - 1.0F) + var1;
    }

    static GuiEasing cubicBezier(double var0, double var2, double var4, double var6) {
        return new GuiCubicBezier(var0, var4, var2, var6);
    }

    float ease(float var1, float var2, float var3, float var4);
}
