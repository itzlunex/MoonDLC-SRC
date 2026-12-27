package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_5611;

public final class Cls_066 {
    private Cls_066() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static boolean id_1350(Cls_797 var0, double var1, double var3) {
        return id_1351(var0.id_1352(), var0.id_1353(), var0.id_1354(), var0.id_1355(), var1, var3);
    }

    public static float id_1356(float var0, float var1, float var2, float var3, double var4) {
        return (float)((var4 - var2) / var3 * (var1 - var0)) + var0;
    }

    public static class_5611 id_1357() {
        return new class_5611((float)(Cls_412.mc.field_1729.method_1603() / Cls_341.id_1358.id_1359()), (float)(Cls_412.mc.field_1729.method_1604() / Cls_341.id_1358.id_1359()));
    }

    public static float Cls_357(float var0, float var1, float var2, float var3, double var4) {
        return (float)(Math.min(1.0, Math.max(0.0, (var4 - var2) / var3)) * (var1 - var0)) + var0;
    }

    public static boolean id_1351(double var0, double var2, double var4, double var6, double var8, double var10) {
        return var8 >= var0 && var8 < var0 + var4 && var10 >= var2 && var10 < var2 + var6;
    }

    public static boolean id_1360(double var0, double var2, double var4, double var6, int var8, int var9) {
        return var8 >= var0 && var8 < var0 + var4 && var9 >= var2 && var9 < var2 + var6;
    }

    public static boolean id_1361(double var0, double var2, double var4, double var6, Cls_128 var8) {
        return id_1360(var0, var2, var4, var6, var8.getMouseX(), var8.getMouseY());
    }

    public static boolean id_1362(Cls_735 var0, double var1, double var3) {
        return id_1351(var0.id_1363(), var0.AutoWebModule(), var0.id_1364(), var0.id_1365(), var1, var3);
    }

    public static double id_1366(double var0, double var2) {
        return Math.ceil(var2 / 2.0 - var0 / 2.0);
    }

    public static float id_1367(float var0, float var1) {
        return (float)Math.ceil(var1 / 2.0F - var0 / 2.0F);
    }

    public static float id_1368(float var0, float var1, float var2) {
        return (var0 - var1) / (var2 - var1);
    }
}
