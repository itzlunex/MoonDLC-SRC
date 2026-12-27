package us.m0vy.moondlc.m0vyguard;

public final class Cls_438 {
    public final double id_0659;
    public final double id_0587;
    public final double id_0660;
    public final float id_0713;
    public final long id_0631;

    public Cls_438(double var1, double var3, double var5, float var7, long var8) {
        this.id_0659 = var1;
        this.id_0587 = var3;
        this.id_0660 = var5;
        this.id_0713 = var7;
        this.id_0631 = var8;
    }

    private static String[] q1b3nc7nk2wp(String var0) {
        return var0.split("\u0007\u0018", -1);
    }

    public double id_0689(double var1, double var3, double var5) {
        double var7 = this.id_0659 - var1;
        double var9 = this.id_0587 - var3;
        double var11 = this.id_0660 - var5;
        return id_7465(var7 * var7 + var9 * var9 + var11 * var11);
    }

    private static double id_7465(double var0) {
        return Math.sqrt(var0);
    }
}
