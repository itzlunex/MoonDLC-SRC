package us.m0vy.moondlc.m0vyguard;

public interface Cls_086 {
    Cls_086 Cls_060 = cubicBezier(0.45, 1.45, 0.49, 1.15);
    Cls_086 id_1732 = cubicBezier(0.27, 1.09, 0.49, 1.06);
    Cls_086 id_1733 = cubicBezier(0.62, -0.16, 0.8, 0.37);
    Cls_086 id_1734 = Cls_086::deobf_lambda_static_0;
    Cls_086 id_1735 = Cls_086::deobf_lambda_static_1;
    Cls_086 id_1736 = Cls_086::deobf_lambda_static_2;
    Cls_086 id_1737 = Cls_086::deobf_lambda_static_3;
    Cls_086 Cls_347 = Cls_086::deobf_lambda_static_4;
    Cls_086 id_1738 = Cls_086::deobf_lambda_static_5;
    Cls_086 id_1739 = Cls_086::deobf_lambda_static_6;
    Cls_086 id_1740 = Cls_086::deobf_lambda_static_7;
    Cls_086 id_0254 = Cls_086::deobf_lambda_static_8;
    Cls_086 id_1741 = Cls_086::deobf_lambda_static_9;
    Cls_086 id_1742 = Cls_086::deobf_lambda_static_10;
    Cls_086 id_1743 = Cls_086::deobf_lambda_static_11;
    Cls_086 id_0791 = Cls_086::deobf_lambda_static_12;
    Cls_086 NoWebModule = Cls_086::deobf_lambda_static_13;
    Cls_086 id_1744 = Cls_086::deobf_lambda_static_14;
    Cls_086 id_1745 = Cls_086::deobf_lambda_static_15;
    Cls_086 id_1746 = Cls_086::deobf_lambda_static_16;
    Cls_086 id_0421 = Cls_086::deobf_lambda_static_17;
    Cls_086 id_1747 = Cls_086::deobf_lambda_static_18;
    Cls_086 id_1748 = Cls_086::deobf_lambda_static_19;
    Cls_086 id_1749 = Cls_086::deobf_lambda_static_20;
    Cls_086 id_1750 = Cls_086::deobf_lambda_static_21;
    Cls_086 Cls_045 = Cls_086::deobf_lambda_static_22;
    Cls_086 Cls_034 = Cls_086::deobf_lambda_static_23;
    Cls_723 id_1751 = new Cls_604();
    Cls_723 id_0219 = new Cls_371();
    Cls_723 id_1752 = new Cls_618();
    Cls_581 CometsModule = new Cls_624();
    Cls_581 id_1753 = new Cls_127();
    Cls_581 id_1537 = new Cls_659();
    Cls_086 id_1754 = Cls_086::deobf_lambda_static_24;
    Cls_086 id_1755 = Cls_086::deobf_lambda_static_25;
    Cls_086 id_1756 = Cls_086::deobf_lambda_static_26;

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
        return -var2 * (float)id_1757.Cls_300(var0 / var3 * 1.5707963267948966) + var2 + var1;
    }

    private static float deobf_lambda_static_18(float var0, float var1, float var2, float var3) {
        return var0 == 0.0F ? var1 : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
    }

    private static float deobf_lambda_static_25(float var0, float var1, float var2, float var3) {
        return var2 - id_1754.ease(var3 - var0, 0.0F, var2, var3) + var1;
    }

    private static float deobf_lambda_static_16(float var0, float var1, float var2, float var3) {
        return var2 * (float)id_1757.Cls_026(var0 / var3 * 1.5707963267948966) + var1;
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
            ? id_1755.ease(var0 * 2.0F, 0.0F, var2, var3) * 0.5F + var1
            : id_1754.ease(var0 * 2.0F - var3, 0.0F, var2, var3) * 0.5F + var2 * 0.5F + var1;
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
        return -var2 / 2.0F * ((float)id_1757.Cls_300(3.141592653589793 * var0 / var3) - 1.0F) + var1;
    }

    static Cls_086 cubicBezier(double var0, double var2, double var4, double var6) {
        return new Cls_167(var0, var4, var2, var6);
    }

    float ease(float var1, float var2, float var3, float var4);
}
