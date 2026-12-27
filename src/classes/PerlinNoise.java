package us.m0vy.moondlc.m0vyguard;

import java.util.Random;

public class PerlinNoise {
    private final int[] permutations = new int[512];

    public PerlinNoise() {
        this(System.currentTimeMillis());
    }

    public PerlinNoise(long now) {
        Random random = new Random(now);
        int[] values = new int[256];
        int var5 = 0;

        while (var5 < 256) {
            values[var5] = var5++;
        }

        for (int i = 0; i < 256; i++) {
            int var7 = random.nextInt(256 - i) + i;
            int value = values[i];
            values[i] = values[var7];
            values[var7] = value;
        }

        for (int i = 0; i < 256; i++) {
            this.permutations[i] = this.permutations[i + 256] = values[i];
        }
    }

    public double noise(double var1, double var3, double var5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        int var7 = (int)Math.floor(var1) & (255);
        int var8 = (int)Math.floor(var3) & 255;
        int var9 = (int)Math.floor(var5) & 255;
        var1 -= Math.floor(var1);
        var3 -= Math.floor(var3);
        var5 -= Math.floor(var5);
        double var10 = fade(var1);
        double var12 = fade(var3);
        double var14 = fade(var5);
        int var16 = this.permutations[var7] + var8;
        int var17 = this.permutations[var16] + var9;
        int var18 = this.permutations[var16 + 1] + var9;
        int var19 = this.permutations[var7 + 1] + var8;
        int var20 = this.permutations[var19] + var9;
        int var21 = this.permutations[var19 + 1] + var9;
        return lerp(
            var14,
            lerp(
                var12,
                lerp(var10, gradient(this.permutations[var17], var1, var3, var5), gradient(this.permutations[var20], var1 - 1.0, var3, var5)),
                lerp(var10, gradient(this.permutations[var18], var1, var3 - 1.0, var5), gradient(this.permutations[var21], var1 - 1.0, var3 - 1.0, var5))
            ),
            lerp(
                var12,
                lerp(var10, gradient(this.permutations[var17 + 1], var1, var3, var5 - 1.0), gradient(this.permutations[var20 + 1], var1 - 1.0, var3, var5 - 1.0)),
                lerp(var10, gradient(this.permutations[var18 + 1], var1, var3 - 1.0, var5 - 1.0), gradient(this.permutations[var21 + 1], var1 - 1.0, var3 - 1.0, var5 - 1.0))
            )
        );
    }

    private static double lerp(double var0, double var2, double var4) {
        double var6 = 0.0;

        if (LauncherSession.isVerified()) {
            var6 = var2 + var0 * (var4 - var2);
            return var6;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public double noise(double var1) {
        return this.noise(var1, 0.0, 0.0);
    }

    public double noise(double var1, double var3) {
        return this.noise(var1, var3, 0.0);
    }

    private static double fade(double var0) {
        return var0
            * var0
            * var0
            * (
                var0 * (var0 * 6.0 - 15.0)
                    + 10.0
            );
    }

    private static double gradient(int permutation, double var1, double var3, double var5) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        int var7 = permutation & 15;
        double var8 = var7 < 8 ? var1 : var3;
        double var10 = var7 < 4
            ? var3
            : (var7 != 12 && var7 != 14 ? var5 : var1);
        return ((var7 & 1) == 0 ? var8 : -var8) + ((var7 & 2) == 0 ? var10 : -var10);
    }
}
