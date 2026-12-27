package us.m0vy.moondlc.m0vyguard;

import java.util.Random;

public class Cls_507 extends Random {
    private long id_5883;

    public Cls_507(long var1) {
        this.id_5883 = var1;
    }

    public Cls_507() {
        this(System.nanoTime());
    }

    @Override
    protected int next(int var1) {
        this.id_5883 = this.id_5883 ^ this.id_5883 << (13);
        this.id_5883 = this.id_5883 ^ this.id_5883 >>> 17;
        this.id_5883 = this.id_5883 ^ this.id_5883 << 5;
        return (int)(this.id_5883 & (1L << var1) - 1L);
    }

    private static String[] tmzyot6i4scv2o(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double y2pkj7adpovb(Cls_507 var0) {
        return var0.nextDouble();
    }

    public float randomInRange(float var1, float var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + this.nextFloat() * (var2 - var1);
        }
    }

    public int randomInRange(int var1, int var2) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1 != var2 && var1 <= var2 ? eh83sasvc0x(this, var2 - var1 + 1) + var1 : var1;
        }
    }

    public double randomInRange(double var1, double var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + y2pkj7adpovb(this) * (var3 - var1);
        }
    }

    private static int eh83sasvc0x(Cls_507 var0, int var1) {
        return var0.nextInt(var1);
    }
}
