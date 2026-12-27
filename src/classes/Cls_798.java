package us.m0vy.moondlc.m0vyguard;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.entity.Entity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderTickCounter;

public class Cls_798 implements Cls_595 {
    private static Cls_507 id_0226 = new Cls_507();

    private static RenderTickCounter id_5586(MinecraftClient var0) {
        return var0.getRenderTickCounter();
    }

    public static double id_1130(double var0, double var2, double var4) {
        return var0 + (var2 - var0) * var4;
    }

    public static float id_11333(float var0, float var1) {
        double var2 = 0.0;
        float var5 = 0.0F;

        if (!id_11334()) {
            id_11335();
            throw null;
        }

        var2 = (double)Math.round(var0 / var1) * var1;
        BigDecimal var4 = new BigDecimal(var2);
        var4 = var4.setScale(2, RoundingMode.HALF_UP);
        var5 = var4.floatValue();
        return var5;
    }

    public static int id_2406(int var0, int var1, float var2) {
        return (int)(var0 + (var1 - var0) * var2);
    }

    public static float id_8574(float var0, float var1) {
        return id_11336(id_0226, var0, var1);
    }

    private static String[] id_11337(String var0) {
        return var0.split("\u0006\u0017", -1);
    }

    public static double id_11338(double var0, double var2) {
        return id_0226.randomInRange(var0, var2);
    }

    private static float id_11336(Cls_507 var0, float var1, float var2) {
        return var0.randomInRange(var1, var2);
    }

    public static int id_11339(int var0, int var1) {
        return id_0226.randomInRange(var0, var1);
    }

    private static void id_11340() {
        Cls_834.id_0022();
    }

    private static boolean id_11334() {
        return Cls_834.id_0021();
    }

    private static void id_11335() {
        Cls_834.id_0022();
    }

    public static double id_6227(Entity var0) {
        return id_4408(var0.prevX - var0.getX(), var0.prevZ - var0.getZ()) * 20.0;
    }

    public static float id_1904(float var0, float var1, float var2) {
        return var1 + (var2 - var1) * Math.min(var0 * id_5586(mc).getTickDelta(true), 1.0F);
    }

    public static float id_10845(float var0) {
        return 1.0F - (float)Math.pow(1.0F - var0, 3.0);
    }

    public static double id_9772(double var0, double var2) {
        double var4 = Math.round(var0 / var2) * var2;
        BigDecimal var6 = new BigDecimal(var4);
        var6 = var6.setScale(2, RoundingMode.HALF_UP);
        return var6.doubleValue();
    }

    private static boolean id_7902() {
        return Cls_834.id_0021();
    }

    public static float id_1903(float var0, float var1, float var2) {
        return var0 + (var1 - var0) * var2;
    }

    public static float id_7414(double var0, double var2) {
        if (!id_7902()) {
            id_11340();
        }

        return (float)(var0 + (var2 - var0) * mc.getRenderTickCounter().getTickDelta(false));
    }

    private static double id_4408(double var0, double var2) {
        return Math.hypot(var0, var2);
    }
}
