package us.m0vy.moondlc.m0vyguard;

public interface Cls_546 {
    Cls_546 Cls_561 = generate(0.44999998807907104, 1.4500000476837158, 0.49000000953674316, 1.149999976158142);
    Cls_546 Cls_453 = generate(0.44999998807907104, 1.4500000476837158, 0.4300000071525574, 0.9100000262260437);
    Cls_546 id_2345 = generate(0.10000000149011612, 1.0700000524520874, 0.3400000035762787, 1.0399999618530273);
    Cls_546 id_2327 = generate(0.27000001072883606, 1.090000033378601, 0.49000000953674316, 1.059999942779541);
    Cls_546 id_2363 = generate(0.62, -0.16, 0.8, 0.37);
    Cls_546 id_2546 = generate(0.25, 1.07, 0.11, 1.1);
    Cls_546 id_0201 = generate(0.42, 0.0, 0.58, 1.0);
    Cls_546 id_5167 = Cls_546::deobf_lambda_static_0;
    Cls_546 id_8786 = Cls_546::deobf_lambda_static_1;
    Cls_546 id_8787 = Cls_546::deobf_lambda_static_2;
    Cls_546 id_1606 = Cls_546::deobf_lambda_static_3;
    Cls_546 id_8788 = Cls_546::deobf_lambda_static_4;
    Cls_546 id_8476 = Cls_546::deobf_lambda_static_5;
    Cls_546 id_8283 = Cls_546::deobf_lambda_static_6;
    Cls_546 id_7609 = Cls_546::deobf_lambda_static_7;
    Cls_546 id_3291 = Cls_546::deobf_lambda_static_8;
    Cls_546 id_8789 = Cls_546::deobf_lambda_static_9;
    Cls_546 Cls_367 = Cls_546::deobf_lambda_static_10;
    Cls_546 id_8790 = Cls_546::deobf_lambda_static_11;
    Cls_546 id_1287 = Cls_546::deobf_lambda_static_12;
    Cls_546 id_8720 = Cls_546::deobf_lambda_static_13;
    Cls_546 id_8791 = Cls_546::deobf_lambda_static_14;
    Cls_546 id_8001 = Cls_546::deobf_lambda_static_15;
    Cls_546 id_5484 = Cls_546::deobf_lambda_static_16;
    Cls_546 id_8792 = Cls_546::deobf_lambda_static_17;
    Cls_546 id_3945 = Cls_546::deobf_lambda_static_18;
    Cls_546 id_7066 = Cls_546::deobf_lambda_static_19;
    Cls_546 id_5411 = Cls_546::deobf_lambda_static_20;
    Cls_546 id_8793 = Cls_546::deobf_lambda_static_21;
    Cls_546 id_8794 = Cls_546::deobf_lambda_static_22;
    Cls_546 id_8795 = Cls_546::deobf_lambda_static_23;
    Cls_707 id_8796 = new Cls_514();
    Cls_707 Cls_646 = new Cls_253();
    Cls_707 id_8425 = new Cls_040();
    Cls_175 id_3095 = new Cls_484();
    Cls_175 id_8797 = new Cls_656();
    Cls_175 id_1382 = new Cls_741();
    Cls_546 AuraModule = Cls_546::deobf_lambda_static_24;
    Cls_546 id_8798 = Cls_546::deobf_lambda_static_25;
    Cls_546 id_8799 = Cls_546::deobf_lambda_static_26;

    static Cls_546 generate(double var0, double var2, double var4, double var6) {
        return new Cls_101(var0, var4, var2, var6);
    }

    private static float deobf_lambda_static_0(float var0, float var1, float var2, float var3) {
        float var4 = var2 * var0 / var3 + var1;
        return (float)(-2.0 * Math.pow(var4, 3.0) + 3.0 * Math.pow(var4, 2.0));
    }

    private static float deobf_lambda_static_1(float var0, float var1, float var2, float var3) {
        float var4 = var2 * var0 / var3 + var1;
        return var4 < 0.5 ? 4.0F * var4 * var4 * var4 : (float)(1.0 - Math.pow(-2.0F * var4 + 2.0F, 3.0) / 2.0);
    }

    private static float deobf_lambda_static_19(float var0, float var1, float var2, float var3) {
        return var0 == var3 ? var1 + var2 : var2 * (-((float)Math.pow(2.0, -10.0F * var0 / var3)) + 1.0F) + var1;
    }

    private static float deobf_lambda_static_14(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * var4 * var4 * var4 * var4 * var4 + var1
            : var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 * var5 * var5 + 2.0F) + var1;
    }

    private static float deobf_lambda_static_24(float var0, float var1, float var2, float var3) {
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

    private static float deobf_lambda_static_22(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (float)Math.sqrt(1.0F - (var4 = var0 / var3 - 1.0F) * var4) + var1;
    }

    private static float deobf_lambda_static_20(float var0, float var1, float var2, float var3) {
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

    private static float deobf_lambda_static_12(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 * var4 * var4 * var4 + var1;
    }

    private static float deobf_lambda_static_21(float var0, float var1, float var2, float var3) {
        float var4;
        return -var2 * ((float)Math.sqrt(1.0F - (var4 = var0 / var3) * var4) - 1.0F) + var1;
    }

    private static float deobf_lambda_static_23(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? -var2 / 2.0F * ((float)Math.sqrt(1.0F - var4 * var4) - 1.0F) + var1
            : var2 / 2.0F * ((float)Math.sqrt(1.0F - (var5 = var4 - 2.0F) * var5) + 1.0F) + var1;
    }

    private static float deobf_lambda_static_11(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * var4 * var4 * var4 * var4 + var1
            : -var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 * var5 - 2.0F) + var1;
    }

    private static float deobf_lambda_static_13(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 * var4 * var4 + 1.0F) + var1;
    }

    private static float deobf_lambda_static_15(float var0, float var1, float var2, float var3) {
        return -var2 * (float)Cls_478.id_8242(var0 / var3 * 1.5707963267948966) + var2 + var1;
    }

    private static float deobf_lambda_static_18(float var0, float var1, float var2, float var3) {
        return var0 == 0.0F ? var1 : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
    }

    private static float deobf_lambda_static_25(float var0, float var1, float var2, float var3) {
        return var2 - AuraModule.ease(var3 - var0, 0.0F, var2, var3) + var1;
    }

    private static float deobf_lambda_static_16(float var0, float var1, float var2, float var3) {
        return var2 * (float)Cls_478.id_0256(var0 / var3 * 1.5707963267948966) + var1;
    }

    private static float deobf_lambda_static_3(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 + var1;
    }

    private static float deobf_lambda_static_4(float var0, float var1, float var2, float var3) {
        float var4;
        return -var2 * (var4 = var0 / var3) * (var4 - 2.0F) + var1;
    }

    private static float deobf_lambda_static_6(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 * var4 + var1;
    }

    private static float deobf_lambda_static_26(float var0, float var1, float var2, float var3) {
        return var0 < var3 / 2.0F
            ? id_8798.ease(var0 * 2.0F, 0.0F, var2, var3) * 0.5F + var1
            : AuraModule.ease(var0 * 2.0F - var3, 0.0F, var2, var3) * 0.5F + var2 * 0.5F + var1;
    }

    private static float deobf_lambda_static_7(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 + 1.0F) + var1;
    }

    private static float deobf_lambda_static_9(float var0, float var1, float var2, float var3) {
        float var4;
        return var2 * (var4 = var0 / var3) * var4 * var4 * var4 + var1;
    }

    private static float deobf_lambda_static_2(float var0, float var1, float var2, float var3) {
        return var2 * var0 / var3 + var1;
    }

    private static float deobf_lambda_static_5(float var0, float var1, float var2, float var3) {
        float var4;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F ? var2 / 2.0F * var4 * var4 + var1 : -var2 / 2.0F * (--var4 * (var4 - 2.0F) - 1.0F) + var1;
    }

    private static float deobf_lambda_static_8(float var0, float var1, float var2, float var3) {
        float var4;
        float var5;
        return (var4 = var0 / (var3 / 2.0F)) < 1.0F
            ? var2 / 2.0F * var4 * var4 * var4 + var1
            : var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 + 2.0F) + var1;
    }

    private static float deobf_lambda_static_10(float var0, float var1, float var2, float var3) {
        float var4;
        return -var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 * var4 - 1.0F) + var1;
    }

    private static float deobf_lambda_static_17(float var0, float var1, float var2, float var3) {
        return -var2 / 2.0F * ((float)Cls_478.id_8242(3.141592653589793 * var0 / var3) - 1.0F) + var1;
    }

    float ease(float var1, float var2, float var3, float var4);
}
