package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import net.minecraft.util.math.Vec3d;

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

    public double id_2082(int var1) {
        return this.id_10297[var1];
    }

    public void id_1765() {
        this.id_6037 = 0;
    }

    public double id_2083(int var1) {
        return this.id_9928[var1];
    }

    public void id_10300(int var1) {
        int var2 = 0;

        if (var1 > this.StreamSpoofModule.length) {
            var2 = Math.max(var1, this.StreamSpoofModule.length * 2);
            this.StreamSpoofModule = Arrays.copyOf(this.StreamSpoofModule, var2);
            this.id_10297 = Arrays.copyOf(this.id_10297, var2);
            this.id_9928 = Arrays.copyOf(this.id_9928, var2);
            return;
        }
    }

    public void id_2072(Vec3d var1) {
        this.id_10300(this.id_6037 + 1);
        this.StreamSpoofModule[this.id_6037] = var1.x;
        this.id_10297[this.id_6037] = var1.y;
        this.id_9928[this.id_6037] = var1.z;
        this.id_6037++;
    }

    public double id_2081(int var1) {
        return this.StreamSpoofModule[var1];
    }
}
