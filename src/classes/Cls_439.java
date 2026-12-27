package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class Cls_439 extends Cls_361 {
    private final Cls_736 id_6583;
    private final Cls_054 id_2241 = new Cls_054();
    private final Cls_054 id_7467 = new Cls_054();

    public Cls_439(Cls_736 var1) {
        this.id_6583 = var1;
    }

    @Override
    public void id_1433(DrawContext var1, int var2, int var3, float var4) {
        MatrixStack var5 = var1.getMatrices();
        boolean var6 = this.id_7468(var2, var3);
        this.id_7467.id_1128();
        this.id_7467.Cls_652(Cls_217.id_4507().getName().equals(this.id_6583.getName()) ? 1.0 : 0.7, 200L, Cls_381.id_4355);
        this.id_2241.id_1128();
        this.id_2241.Cls_652(var6 ? 1.0 : 0.0, 500L, Cls_381.id_2087);
        int var7 = (int)(this.id_6330() * this.id_7467.id_1127() * 255.0);
        Color var8 = Cls_117.id_2408(this.id_6583.id_1627(), var7);
        Color var9 = Cls_117.id_2408(this.id_6583.id_1628(), var7);
        float var10 = this.Cls_264() * 0.2F;
        float var11 = (float)(this.Cls_264() * 0.4F + this.id_2241.id_1127());
        Cls_058.id_1195.id_1877(var5, this.id_6334(), this.id_2805(), this.id_6335(), this.Cls_264(), var10, var8, var9, var8, var9);
        Cls_121.id_1879
            .id_2495(var5, this.id_6583.getName(), this.id_6334() + this.id_6335() / 2.0F, this.id_2805() + this.Cls_264() / 2.0F - var11 / 2.0F, var11, Cls_117.id_2408(this.id_6583.id_4526(), var7));
    }

    @Override
    public void id_2777(double var1, double var3, int var5) {
    }

    private boolean id_7468(float var1, float var2) {
        return Cls_009.id_0290(var1, var2, this.id_6334(), this.id_2805(), this.id_6335(), this.Cls_264());
    }

    @Override
    public void id_2778(double var1, double var3, int var5) {
    }

    @Override
    public void id_2779(int var1, int var2, int var3) {
    }

    public Cls_054 id_7469() {
        return this.id_7467;
    }

    public Cls_736 id_1626() {
        return this.id_6583;
    }

    private static String[] doao5w88k(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_0508(double var1, double var3, double var5, double var7) {
    }

    public Cls_054 id_7470() {
        return this.id_2241;
    }
}
