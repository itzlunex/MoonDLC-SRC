package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import net.minecraft.class_243;

public final class Cls_690 {
    public double[] StreamSpoofModule;
    public double[] id_10297;
    public double[] id_9928;
    public int id_6037;

    public Cls_690(int var1) {
        this.StreamSpoofModule = new double[var1];
        this.id_10297 = new double[var1];
        this.id_9928 = new double[var1];
    }

    public int id_2073() {
        return this.id_6037;
    }

    private static void id_6539(Cls_690 var0, int var1) {
        var0.id_10300(var1);
    }

    public double id_2082(int var1) {
        return this.id_10297[var1];
    }

    public void id_1765() {
        this.id_6037 = 0;
    }

    public double id_2083(int var1) {
        return this.id_9928[var1];
    }

    private static String[] id_10301(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_10300(int var1) {
        int var2 = 0;

        if (var1 > this.StreamSpoofModule.length) {
            var2 = Math.max(var1, this.StreamSpoofModule.length * 2);
            this.StreamSpoofModule = Cls_176(this.StreamSpoofModule, var2);
            this.id_10297 = Arrays.copyOf(this.id_10297, var2);
            this.id_9928 = Arrays.copyOf(this.id_9928, var2);
            return;
        }
    }

    public void id_2072(class_243 var1) {
        id_6539(this, this.id_6037 + 1);
        this.StreamSpoofModule[this.id_6037] = var1.field_1352;
        this.id_10297[this.id_6037] = var1.field_1351;
        this.id_9928[this.id_6037] = var1.field_1350;
        this.id_6037++;
    }

    public double id_2081(int var1) {
        return this.StreamSpoofModule[var1];
    }

    private static double[] Cls_176(double[] var0, int var1) {
        return Arrays.copyOf(var0, var1);
    }
}
