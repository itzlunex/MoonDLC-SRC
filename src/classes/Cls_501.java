package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;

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

    public void id_8415(class_243 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_8410 = var1.method_10216();
        this.id_6335 = var1.method_10214();
        this.id_8411 = var1.method_10215();
    }

    public void id_8416(double var1) {
        this.id_6335 = var1;
    }

    public void id_8418(double var1) {
        this.id_8411 = var1;
    }

    private static String[] vlc4fgn1w3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
