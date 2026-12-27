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
            return var1 != var2 && var1 <= var2 ? this.nextInt(var2 - var1 + 1) + var1 : var1;
        }
    }

    public double randomInRange(double var1, double var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + this.nextDouble() * (var3 - var1);
        }
    }
}
