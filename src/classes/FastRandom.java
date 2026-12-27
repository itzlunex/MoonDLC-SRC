package us.m0vy.moondlc.m0vyguard;

import java.util.Random;

public class FastRandom extends Random {
    private long lastTime;

    public FastRandom(long now) {
        this.lastTime = now;
    }

    public FastRandom() {
        this(System.nanoTime());
    }

    @Override
    protected int next(int var1) {
        this.lastTime = this.lastTime ^ this.lastTime << 13;
        this.lastTime = this.lastTime ^ this.lastTime >>> 17;
        this.lastTime = this.lastTime ^ this.lastTime << 5;
        return (int)(this.lastTime & (1L << var1) - 1L);
    }

    public float randomInRange(float var1, float var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return var1 + this.nextFloat() * (var2 - var1);
        }
    }

    public int randomInRange(int var1, int var2) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return var1 != var2 && var1 <= var2 ? this.nextInt(var2 - var1 + 1) + var1 : var1;
        }
    }

    public double randomInRange(double var1, double var3) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return var1 + this.nextDouble() * (var3 - var1);
        }
    }
}
