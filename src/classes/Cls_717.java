package us.m0vy.moondlc.m0vyguard;

public class Cls_717 {
    private double Cls_479;
    private double id_10602;
    private double id_10603;
    private double id_8197;
    private double id_4333;
    private boolean id_10483;

    public Cls_717(double var1, double var3, double var5, double var7, double var9, boolean var11) {
        this.Cls_479 = var1;
        this.id_10602 = var3;
        this.id_10603 = var5;
        this.id_8197 = var7;
        this.id_4333 = var9;
        this.id_10483 = var11;
    }

    public Cls_717 Cls_045(double var1) {
        this.id_8197 = var1;
        return this;
    }

    public double id_10604() {
        return this.Cls_479;
    }

    public double id_10605() {
        return this.id_10602;
    }

    public double id_10606() {
        return this.id_10603;
    }

    private static String[] miwo79waa7(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_10607() {
        return this.id_10483;
    }

    public Cls_717 id_10608(double var1) {
        this.id_10602 = var1;
        return this;
    }

    public Cls_717 id_10609(double var1) {
        this.id_10603 = var1;
        return this;
    }

    public Cls_717 id_6418(double var1) {
        this.Cls_479 = var1;
        return this;
    }

    public Cls_717 id_10610(double var1) {
        this.id_4333 = var1;
        return this;
    }

    public double id_0560() {
        return this.id_4333;
    }

    public double id_0371() {
        return this.id_8197;
    }

    public Cls_717 id_9622(boolean var1) {
        this.id_10483 = var1;
        return this;
    }
}
