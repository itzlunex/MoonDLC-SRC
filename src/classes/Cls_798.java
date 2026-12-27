package us.m0vy.moondlc.m0vyguard;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.entity.Entity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderTickCounter;

public class Cls_798 implements Cls_595 {
    private static Cls_507 id_0226 = new Cls_507();

    public static double id_1130(double var0, double var2, double var4) {
        return var0 + (var2 - var0) * var4;
    }

    public static float id_11333(float var0, float var1) {
        double var2 = 0.0;
        float var5 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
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
        return id_0226.randomInRange(var0, var1);
    }

    public static double id_11338(double var0, double var2) {
        return id_0226.randomInRange(var0, var2);
    }

    public static int id_11339(int var0, int var1) {
        return id_0226.randomInRange(var0, var1);
    }

    public static double id_6227(Entity var0) {
        return Math.hypot(var0.prevX - var0.getX(), var0.prevZ - var0.getZ()) * 20.0;
    }

    public static float id_1904(float var0, float var1, float var2) {
        return var1 + (var2 - var1) * Math.min(var0 * mc.getRenderTickCounter().getTickDelta(true), 1.0F);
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

    public static float id_1903(float var0, float var1, float var2) {
        return var0 + (var1 - var0) * var2;
    }

    public static float id_7414(double var0, double var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return (float)(var0 + (var2 - var0) * mc.getRenderTickCounter().getTickDelta(false));
    }
}
