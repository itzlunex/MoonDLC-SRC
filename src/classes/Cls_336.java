package us.m0vy.moondlc.m0vyguard;

import java.util.Random;

public class Cls_336 {
    private final int[] id_4400 = new int[512];

    public Cls_336() {
        this(System.currentTimeMillis());
    }

    public Cls_336(long var1) {
        Random var3 = new Random(var1);
        int[] var4 = new int[256];
        int var5 = 0;

        while (var5 < 256) {
            var4[var5] = var5++;
        }

        for (int var6 = 0; var6 < (256); var6++) {
            int var7 = var3.nextInt(256 - var6) + var6;
            int var8 = var4[var6];
            var4[var6] = var4[var7];
            var4[var7] = var8;
        }

        for (int var9 = 0; var9 < (256); var9++) {
            this.id_4400[var9] = this.id_4400[var9 + (256)] = var4[var9];
        }
    }

    public double id_6035(double var1, double var3, double var5) {
        if (!Cls_834.id_0021()) {
            id_6036();
        }

        int var7 = (int)id_6037(var1) & (id_6038(-977226727) ^ -1741880484);
        int var8 = (int)Math.floor(var3) & (255);
        int var9 = (int)Math.floor(var5) & 255;
        var1 -= Math.floor(var1);
        var3 -= Math.floor(var3);
        var5 -= id_6039(var5);
        double var10 = id_1766(var1);
        double var12 = id_6040(var3);
        double var14 = id_1766(var5);
        int var16 = this.id_4400[var7] + var8;
        int var17 = this.id_4400[var16] + var9;
        int var18 = this.id_4400[var16 + 1] + var9;
        int var19 = this.id_4400[var7 + 1] + var8;
        int var20 = this.id_4400[var19] + var9;
        int var21 = this.id_4400[var19 + 1] + var9;
        return id_6041(
            var14,
            id_6041(
                var12,
                id_6041(var10, id_6042(this.id_4400[var17], var1, var3, var5), id_6042(this.id_4400[var20], var1 - 1.0, var3, var5)),
                id_6041(var10, id_6042(this.id_4400[var18], var1, var3 - 1.0, var5), id_6043(this.id_4400[var21], var1 - 1.0, var3 - 1.0, var5))
            ),
            id_6041(
                var12,
                id_6041(var10, id_6042(this.id_4400[var17 + 1], var1, var3, var5 - 1.0), id_6042(this.id_4400[var20 + 1], var1 - 1.0, var3, var5 - 1.0)),
                id_6041(var10, id_6044(this.id_4400[var18 + 1], var1, var3 - 1.0, var5 - 1.0), id_6042(this.id_4400[var21 + 1], var1 - 1.0, var3 - 1.0, var5 - 1.0))
            )
        );
    }

    private static double id_6041(double var0, double var2, double var4) {
        double var6 = 0.0;

        if (Cls_834.id_0021()) {
            var6 = var2 + var0 * (var4 - var2);
            return var6;
        }

        Cls_834.id_0022();
        throw null;
    }

    public double id_6045(double var1) {
        return this.id_6035(var1, 0.0, 0.0);
    }

    public double id_2957(double var1, double var3) {
        return id_6046(this, var1, var3, 0.0);
    }

    private static double id_1766(double var0) {
        return var0
            * var0
            * var0
            * (
                var0 * (var0 * 6.0 - 15.0)
                    + 10.0
            );
    }

    private static double id_6043(int var0, double var1, double var3, double var5) {
        return id_6042(var0, var1, var3, var5);
    }

    private static double id_6044(int var0, double var1, double var3, double var5) {
        return id_6042(var0, var1, var3, var5);
    }

    private static String[] tvevpmxx5(String var0) {
        return var0.split("\u0007\u0012", -1);
    }

    private static void id_6036() {
        Cls_834.id_0022();
    }

    private static double id_6040(double var0) {
        return id_1766(var0);
    }

    private static double id_6042(int var0, double var1, double var3, double var5) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var7 = var0 & (15);
        double var8 = var7 < 8 ? var1 : var3;
        double var10 = var7 < 4
            ? var3
            : (var7 != 12 && var7 != 14 ? var5 : var1);
        return ((var7 & 1) == 0 ? var8 : -var8) + ((var7 & 2) == 0 ? var10 : -var10);
    }

    private static double id_6037(double var0) {
        return Math.floor(var0);
    }

    private static int id_6038(int var0) {
        return Integer.reverse(var0);
    }

    private static double id_6046(Cls_336 var0, double var1, double var3, double var5) {
        return var0.id_6035(var1, var3, var5);
    }

    private static double id_6039(double var0) {
        return Math.floor(var0);
    }
}
