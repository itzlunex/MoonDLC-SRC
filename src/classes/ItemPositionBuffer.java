package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import net.minecraft.util.math.Vec3d;

public final class ItemPositionBuffer {
    public double[] xs;
    public double[] ys;
    public double[] zs;
    public int size;

    public ItemPositionBuffer(int var1) {
        this.xs = new double[var1];
        this.ys = new double[var1];
        this.zs = new double[var1];
    }

    public int getSize() {
        return this.size;
    }

    public double getY(int j) {
        return this.ys[j];
    }

    public void updateSize() {
        this.size = 0;
    }

    public double getZ(int j) {
        return this.zs[j];
    }

    public void id_10300(int var1) {
        int var2 = 0;

        if (var1 > this.xs.length) {
            var2 = Math.max(var1, this.xs.length * 2);
            this.xs = Arrays.copyOf(this.xs, var2);
            this.ys = Arrays.copyOf(this.ys, var2);
            this.zs = Arrays.copyOf(this.zs, var2);
            return;
        }
    }

    public void add(Vec3d position) {
        this.id_10300(this.size + 1);
        this.xs[this.size] = position.x;
        this.ys[this.size] = position.y;
        this.zs[this.size] = position.z;
        this.size++;
    }

    public double getX(int j) {
        return this.xs[j];
    }
}
