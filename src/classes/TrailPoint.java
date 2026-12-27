package us.m0vy.moondlc.m0vyguard;

public final class TrailPoint {
    public final double x;
    public final double y;
    public final double z;
    public final float height;
    public final long lastTime;

    public TrailPoint(double x, double y, double z, float height, long now) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.height = height;
        this.lastTime = now;
    }

    public double distanceTo(double x, double y, double z) {
        double var7 = this.x - x;
        double var9 = this.y - y;
        double var11 = this.z - z;
        return Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
    }
}
