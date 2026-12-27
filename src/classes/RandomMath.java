package us.m0vy.moondlc.m0vyguard;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.entity.Entity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderTickCounter;

public class RandomMath implements ClientHolder {
    private static FastRandom fastRandom = new FastRandom();

    public static double lerp(double prevX, double x, double tickDelta) {
        return prevX + (x - prevX) * tickDelta;
    }

    public static float id_11333(float var0, float var1) {
        double var2 = 0.0;
        float bigDecimal2 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        var2 = (double)Math.round(var0 / var1) * var1;
        BigDecimal bigDecimal = new BigDecimal(var2);
        bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        bigDecimal2 = bigDecimal.floatValue();
        return bigDecimal2;
    }

    public static int id_2406(int red, int red2, float var2) {
        return (int)(red + (red2 - red) * var2);
    }

    public static float randomInRange(float var0, float var1) {
        return fastRandom.randomInRange(var0, var1);
    }

    public static double id_11338(double var0, double var2) {
        return fastRandom.randomInRange(var0, var2);
    }

    public static int id_11339(int var0, int var1) {
        return fastRandom.randomInRange(var0, var1);
    }

    public static double id_6227(Entity player) {
        return Math.hypot(player.prevX - player.getX(), player.prevZ - player.getZ()) * 20.0;
    }

    public static float id_1904(float var0, float var1, float var2) {
        return var1 + (var2 - var1) * Math.min(var0 * mc.getRenderTickCounter().getTickDelta(true), 1.0F);
    }

    public static float id_10845(float var0) {
        return 1.0F - (float)Math.pow(1.0F - var0, 3.0);
    }

    public static double computeBigDecimal(double var0, double var2) {
        double var4 = Math.round(var0 / var2) * var2;
        BigDecimal bigDecimal = new BigDecimal(var4);
        bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    public static float id_1903(float x, float dragStartX, float var2) {
        return x + (dragStartX - x) * var2;
    }

    public static float lerpToFrame(double prevX, double x) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return (float)(prevX + (x - prevX) * mc.getRenderTickCounter().getTickDelta(false));
    }
}
