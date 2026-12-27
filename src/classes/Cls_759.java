package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_5611;

public final class Cls_759 implements Cls_596 {
    private Cls_759() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static float id_7073(float var0, float var1, float var2, float var3, double var4) {
        return (float)((var4 - var2) / var3 * (var1 - var0)) + var0;
    }

    public static float id_1806(float var0, float var1, float var2) {
        return (var0 - var1) / (var2 - var1);
    }

    public static boolean id_9637(Cls_492 var0, double var1, double var3) {
        return id_7286(var0.id_0917(), var0.id_1758(), var0.id_8354(), var0.Cls_533(), var1, var3);
    }

    public static boolean id_7286(double var0, double var2, double var4, double var6, double var8, double var10) {
        return var8 >= var0 && var8 < var0 + var4 && var10 >= var2 && var10 < var2 + var6;
    }

    public static float id_10929(float var0, float var1) {
        return (float)Math.ceil(var1 / 2.0F - var0 / 2.0F);
    }

    public static boolean id_10930(double var0, double var2, double var4, double var6, int var8, int var9) {
        return var8 >= var0 && var8 < var0 + var4 && var9 >= var2 && var9 < var2 + var6;
    }

    public static double id_10931(double var0, double var2) {
        return Math.ceil(var2 / 2.0 - var0 / 2.0);
    }

    public static boolean id_10932(Cls_744 var0, double var1, double var3) {
        return id_7286(var0.id_2301(), var0.id_2302(), var0.Cls_437(), var0.id_1008(), var1, var3);
    }

    public static boolean id_10933(double var0, double var2, double var4, double var6, Cls_220 var8) {
        return id_10930(var0, var2, var4, var6, var8.getMouseX(), var8.getMouseY());
    }

    public static class_5611 id_10934() {
        return mc.method_22683() == null
            ? new class_5611(0.0F, 0.0F)
            : new class_5611(
                (float)(mc.field_1729.method_1603() / mc.method_22683().method_4495()), (float)(mc.field_1729.method_1604() / mc.method_22683().method_4495())
            );
    }

    public static float id_10935(float var0, float var1, float var2, float var3, double var4) {
        return (float)(Math.min(1.0, Math.max(0.0, (var4 - var2) / var3)) * (var1 - var0)) + var0;
    }
}
