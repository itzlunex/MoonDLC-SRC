package us.m0vy.moondlc.m0vyguard;

public interface Cls_195 {
    Cls_195 id_2354 = generate(0.44999998807907104, 1.4500000476837158, 0.49000000953674316, 1.149999976158142);
    Cls_195 id_3843 = generate(0.44999998807907104, 1.4500000476837158, 0.4300000071525574, 0.9100000262260437);
    Cls_195 id_2091 = generate(0.10000000149011612, 1.0700000524520874, 0.3400000035762787, 1.0399999618530273);
    Cls_195 id_3844 = generate(0.27000001072883606, 1.090000033378601, 0.49000000953674316, 1.059999942779541);
    Cls_195 id_3845 = generate(0.62, -0.16, 0.8, 0.37);
    Cls_195 id_3846 = generate(0.25, 1.07, 0.11, 1.1);
    Cls_195 id_3847 = generate(0.42, 0.0, 0.58, 1.0);
    Cls_195 id_3848 = Cls_195::deobf_lambda_static_0;
    Cls_195 id_3849 = Cls_195::deobf_lambda_static_1;
    Cls_195 id_3850 = Cls_195::deobf_lambda_static_2;
    Cls_195 id_3851 = Cls_195::deobf_lambda_static_3;
    Cls_195 id_3852 = Cls_195::deobf_lambda_static_4;
    Cls_195 id_3853 = Cls_195::deobf_lambda_static_5;
    Cls_195 id_3854 = Cls_195::deobf_lambda_static_6;
    Cls_195 id_3855 = Cls_195::deobf_lambda_static_7;
    Cls_195 Cls_112 = Cls_195::deobf_lambda_static_8;
    Cls_195 id_3856 = Cls_195::deobf_lambda_static_9;
    Cls_195 id_3206 = Cls_195::deobf_lambda_static_10;
    Cls_195 id_0398 = Cls_195::deobf_lambda_static_11;
    Cls_195 id_3857 = Cls_195::deobf_lambda_static_12;
    Cls_195 id_3858 = Cls_195::deobf_lambda_static_13;
    Cls_195 id_0698 = Cls_195::deobf_lambda_static_14;
    Cls_195 id_2033 = Cls_195::deobf_lambda_static_15;
    Cls_195 Cls_224 = Cls_195::deobf_lambda_static_16;
    Cls_195 id_3859 = Cls_195::deobf_lambda_static_17;
    Cls_195 id_3860 = Cls_195::deobf_lambda_static_18;
    Cls_195 id_3861 = Cls_195::deobf_lambda_static_19;
    Cls_195 id_3862 = Cls_195::deobf_lambda_static_20;
    Cls_195 id_3863 = Cls_195::deobf_lambda_static_21;
    Cls_195 id_3864 = Cls_195::deobf_lambda_static_22;
    Cls_195 id_3865 = Cls_195::deobf_lambda_static_23;
    Cls_776 id_3866 = new Cls_032();
    Cls_776 id_3867 = new Cls_673();
    Cls_776 id_3868 = new Cls_704();
    Cls_512 id_3869 = new Cls_697();
    Cls_512 id_3870 = new Cls_044();
    Cls_512 id_3871 = new Cls_186();
    Cls_195 id_3872 = Cls_195::deobf_lambda_static_24;
    Cls_195 id_3873 = Cls_195::deobf_lambda_static_25;
    Cls_195 DashModule = Cls_195::deobf_lambda_static_26;

    static Cls_195 generate(double var0, double var2, double var4, double var6) {
        return new Cls_125(var0, var4, var2, var6);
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
        return -var2 * (float)Cls_728.id_2992(var0 / var3 * 1.5707963267948966) + var2 + var1;
    }

    private static float deobf_lambda_static_18(float var0, float var1, float var2, float var3) {
        return var0 == 0.0F ? var1 : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
    }

    private static float deobf_lambda_static_25(float var0, float var1, float var2, float var3) {
        return var2 - id_3872.ease(var3 - var0, 0.0F, var2, var3) + var1;
    }

    private static float deobf_lambda_static_16(float var0, float var1, float var2, float var3) {
        return var2 * (float)Cls_728.id_0904(var0 / var3 * 1.5707963267948966) + var1;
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
            ? id_3873.ease(var0 * 2.0F, 0.0F, var2, var3) * 0.5F + var1
            : id_3872.ease(var0 * 2.0F - var3, 0.0F, var2, var3) * 0.5F + var2 * 0.5F + var1;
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
        return -var2 / 2.0F * ((float)Cls_728.id_2992(3.141592653589793 * var0 / var3) - 1.0F) + var1;
    }

    float ease(float var1, float var2, float var3, float var4);
}
