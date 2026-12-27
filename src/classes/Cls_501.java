package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class Cls_501 {
    private double x;
    private double y;
    private double z;

    public Cls_501(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        return this.x;
    }

    public double getZ() {
        return this.z;
    }

    public double getY() {
        return this.y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void id_8415(Vec3d position) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.x = position.getX();
        this.y = position.getY();
        this.z = position.getZ();
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setZ(double z) {
        this.z = z;
    }
}
