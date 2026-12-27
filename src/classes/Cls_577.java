package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_638;

public class Cls_577 {
    private double id_4132;
    private double id_9212;
    private double id_9213;
    private double id_9214;
    private double id_9215;
    private double id_6570;
    private final int id_9216;
    private final String id_9217;
    private final long id_4619;
    private float id_0335 = 255.0F;

    public Cls_577(double var1, double var3, double var5, int var7, String var8) {
        this.id_4132 = var1;
        this.id_9212 = var3;
        this.id_9213 = var5;
        this.id_9214 = Cls_478.id_0264(
            -0.005, 0.005
        );
        this.id_9215 = Cls_478.id_0264(0.0, 0.005);
        this.id_6570 = Cls_478.id_0264(
            -0.005, 0.005
        );
        this.id_9216 = var7;
        this.id_9217 = var8;
        this.id_4619 = System.currentTimeMillis();
    }

    public Cls_577(class_243 var1, int var2, String var3) {
        this(var1.field_1352, var1.field_1351, var1.field_1350, var2, var3);
    }

    public class_243 id_9218() {
        return new class_243(this.id_4132, this.id_9212, this.id_9213);
    }

    private static class_2680 id_9219(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    private boolean id_8142(double var1, double var3, double var5) {
        if (id_3001()) {
            throw null;
        }

        if (Cls_412.mc.field_1687 == null) {
            return false;
        }

        class_2338 var7 = class_2338.method_49637(var1, var3, var5);
        class_2680 var8 = id_9219(Cls_412.mc.field_1687, var7);
        return !Cls_569(id_3664(var8, Cls_412.mc.field_1687, var7));
    }

    public void id_0675(boolean var1, float var2) {
        if (var1) {
            this.id_9221(Math.max(0.055F, var2 + 0.018F));
        } else {
            this.id_9222();
        }
    }

    public void id_0676(int var1, int var2) {
        if (!id_9223()) {
            Cls_834.id_0022();
        }

        long var3 = System.currentTimeMillis() - this.id_4619;
        if (var3 < var1) {
            this.id_0335 = 255.0F * ((float)var3 / var1);
        } else if (var3 > var2 - var1) {
            float var5 = (float)(var3 - (var2 - var1)) / var1;
            this.id_0335 = 255.0F * (1.0F - class_3532.method_15363(var5, 0.0F, 1.0F));
        } else {
            this.id_0335 = 255.0F;
        }
    }

    public String id_0677() {
        return this.id_9217;
    }

    public int id_0685() {
        return this.id_9216;
    }

    public double id_0681() {
        return this.id_9212;
    }

    public double id_0680() {
        return this.id_4132;
    }

    public double id_0682() {
        return this.id_9213;
    }

    public float id_0678() {
        return this.id_0335;
    }

    public boolean id_0674(int var1) {
        boolean var2 = System.currentTimeMillis() - this.id_4619 >= var1 && this.id_0335 <= 0.0F;
        if (Cls_412.mc.field_1724 == null) {
            return true;
        }

        double var3 = this.id_4132 - Cls_412.mc.field_1724.method_23317();
        double var5 = this.id_9212 - Cls_412.mc.field_1724.method_23318();
        double var7 = this.id_9213 - Cls_412.mc.field_1724.method_23321();
        return var3 * var3 + var5 * var5 + var7 * var7 >= 6400.0 || var2;
    }

    private static class_265 id_3664(class_2680 var0, class_1922 var1, class_2338 var2) {
        return var0.method_26220(var1, var2);
    }

    private static boolean id_6615() {
        return Cls_834.id_0021();
    }

    private static boolean id_3001() {
        return Cls_834.id_0025();
    }

    private static boolean Cls_569(class_265 var0) {
        return var0.method_1110();
    }

    private static boolean id_9223() {
        return Cls_834.id_0021();
    }

    private static String[] id_9226(String var0) {
        return var0.split("\u0007\u001f", -1);
    }

    private double id_9228(double var1, double var3, double var5) {
        return TrailsModule.id_0671(var1, var3, var5, 5);
    }

    private void id_9221(float var1) {
        if (!id_6615()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_9215 = id_9229(-0.2, this.id_9215 - 0.002);
        double var2 = this.id_4132 + this.id_9214;
        double var4 = this.id_9212 + this.id_9215;
        double var6 = this.id_9213 + this.id_6570;
        if (this.id_8142(var2, this.id_9212, this.id_9213)) {
            this.id_9214 = -this.id_9214 * 0.8;
        }

        if (this.id_8142(this.id_4132, this.id_9212, var6)) {
            this.id_6570 = -this.id_6570 * 0.8;
        }

        double var8 = this.id_9228(this.id_4132, var4 - var1, this.id_9213);
        if (!Double.isNaN(var8) && this.id_9215 < 0.0 && var4 - var1 <= var8) {
            this.id_9212 = var8 + var1 + 0.001;
            this.id_9214 = this.id_9214 * 0.7;
            this.id_9215 = 0.0;
            this.id_6570 = this.id_6570 * 0.7;
        } else if (this.id_9215 > 0.0 && this.id_8142(this.id_4132, var4 + var1, this.id_9213)) {
            this.id_9215 = -this.id_9215 * 0.18;
            this.id_9212 = this.id_9212 + this.id_9215;
        } else {
            this.id_9212 = this.id_9212 + this.id_9215;
        }

        this.id_4132 = this.id_4132 + this.id_9214;
        this.id_9213 = this.id_9213 + this.id_6570;
        this.id_9214 = this.id_9214 * 0.99;
        this.id_9215 = this.id_9215 * 0.99;
        this.id_6570 = this.id_6570 * 0.99;
    }

    private static double id_9229(double var0, double var2) {
        return Math.max(var0, var2);
    }

    private void id_9222() {
        this.id_4132 = this.id_4132 + this.id_9214;
        this.id_9212 = this.id_9212 + this.id_9215;
        this.id_9213 = this.id_9213 + this.id_6570;
        this.id_9214 *= 0.999;
        this.id_9215 *= 0.999;
        this.id_6570 *= 0.999;
    }

    private static String[] oidcea6er5(String var0) {
        return var0.split("\u0005\u001e", -1);
    }
}
