package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class Cls_501 {
    private double id_8410;
    private double id_6335;
    private double id_8411;

    public Cls_501(double var1, double var3, double var5) {
        this.id_8410 = var1;
        this.id_6335 = var3;
        this.id_8411 = var5;
    }

    public double id_8412() {
        return this.id_8410;
    }

    public double Cls_453() {
        return this.id_8411;
    }

    public double id_8413() {
        return this.id_6335;
    }

    public void id_8414(double var1) {
        this.id_8410 = var1;
    }

    public void id_8415(Vec3d var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_8410 = var1.getX();
        this.id_6335 = var1.getY();
        this.id_8411 = var1.getZ();
    }

    public void id_8416(double var1) {
        this.id_6335 = var1;
    }

    public void id_8418(double var1) {
        this.id_8411 = var1;
    }
}
