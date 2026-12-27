package us.m0vy.moondlc.m0vyguard;

public class Cls_009 implements Cls_595 {
    public static float id_0282() {
        float var0 = id_0285((Double)mc.field_1690.method_42495().method_41753()) * 0.6F
            + 0.2F;
        float var1 = var0 * var0 * var0 * 8.0F;
        return var1 * 0.15F;
    }

    public static boolean id_0287(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
        if (var0 < var4 || var2 < var6 || var0 > var4 + var8 || var2 > var6 + var10) {
            return false;
        }

        if (var12 <= 0.0) {
            return true;
        }

        double var14 = id_0288(var4 + var12, Math.min(var0, var4 + var8 - var12));
        double var16 = Math.max(var6 + var12, Math.min(var2, var6 + var10 - var12));
        double var18 = var0 - var14;
        double var20 = var2 - var16;
        double var22 = var18 * var18 + var20 * var20;
        return var22 <= var12 * var12;
    }

    public static boolean id_0126(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
        if (var0 < var2 || var1 < var3 || var0 > var2 + var4 || var1 > var3 + var5) {
            return false;
        }

        if (var6 <= 0.0F) {
            return true;
        }

        float var7 = Math.max(var2 + var6, Math.min(var0, var2 + var4 - var6));
        float var8 = Math.max(var3 + var6, Math.min(var1, var3 + var5 - var6));
        float var9 = var0 - var7;
        float var10 = var1 - var8;
        float var11 = var9 * var9 + var10 * var10;
        return var11 <= var6 * var6;
    }

    public static boolean id_0289(double var0, double var2, double var4, double var6, double var8, double var10) {
        return var0 >= var4 && var2 >= var6 && var0 <= var4 + var8 && var2 <= var6 + var10;
    }

    public static boolean id_0290(float var0, float var1, float var2, float var3, float var4, float var5) {
        return var0 >= var2 && var1 >= var3 && var0 <= var2 + var4 && var1 <= var3 + var5;
    }

    private static String[] id_0292(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    private static double id_0288(double var0, double var2) {
        return Math.max(var0, var2);
    }

    private static float id_0285(Double var0) {
        return var0.floatValue();
    }

    private static String[] xlt9jh9hki(String var0) {
        return var0.split("\u0005\u0011", -1);
    }
}
