package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;

public final class Cls_233 {
    public double id_1043;
    public double id_1045;
    public double id_1047;
    public double id_1044;
    public double id_1046;
    public double id_1048;
    public double id_4783;
    public double id_4784;
    public double id_4785;
    public final float id_2547;
    public final int id_1051;
    public final long id_4786;
    public final PearlParticlesModule id_4787;

    public Cls_233(PearlParticlesModule var1, class_243 var2, double var3, double var5, double var7, float var9, int var10) {
        this.id_4787 = var1;
        this.id_1043 = var2.field_1352;
        this.id_1045 = var2.field_1351;
        this.id_1047 = var2.field_1350;
        this.id_1044 = var2.field_1352;
        this.id_1046 = var2.field_1351;
        this.id_1048 = var2.field_1350;
        this.id_4783 = var3;
        this.id_4784 = var5;
        this.id_4785 = var7;
        this.id_2547 = var9;
        this.id_1051 = var10;
        this.id_4786 = System.currentTimeMillis();
    }

    public boolean Cls_449() {
        this.id_1043 = this.id_1044;
        this.id_1045 = this.id_1046;
        this.id_1047 = this.id_1048;
        this.id_1044 = this.id_1044 + this.id_4783;
        this.id_1046 = this.id_1046 + this.id_4784;
        this.id_1048 = this.id_1048 + this.id_4785;
        this.id_4784 = this.id_4784 - this.id_2547;
        this.id_4783 *= 0.96;
        this.id_4784 *= 0.96;
        this.id_4785 *= 0.96;
        return System.currentTimeMillis() - this.id_4786 >= Math.round(this.id_4787.id_1017.id_0175() * 1000.0F);
    }

    private static String[] id_4790(String var0) {
        return var0.split("\u0006\u0013", -1);
    }

    public float id_1049() {
        long var1 = System.currentTimeMillis() - this.id_4786;
        long var3 = Math.max(1L, Math.round(this.id_4787.id_1017.id_0175() * 1000.0F));
        return Math.min(1.0F, (float)var1 / (float)var3);
    }
}
