package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_284;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public class Cls_826 extends Cls_603 implements Cls_144 {
    private class_284 id_3253;
    private class_284 id_10928;
    private class_284 id_3233;
    private class_284 id_11617;
    private class_284 id_8048;

    public Cls_826(class_2960 var1) {
        super(var1, class_290.field_1575);
    }

    @Override
    protected void id_9384() {
        this.id_3253 = this.id_2891("Resolution");
        this.id_10928 = this.id_2891("Offset");
        this.id_3233 = this.id_2891("Saturation");
        this.id_11617 = this.id_2891("TintIntensity");
        this.id_8048 = this.id_2891("TintColor");
        super.id_9384();
    }

    public void id_5516(float var1, int var2, int var3) {
        this.id_10928.method_1251(var1);
        float var4 = var2 > 0 ? 1.0F / var2 : 0.0F;
        float var5 = var3 > 0 ? 1.0F / var3 : 0.0F;
        this.id_3253.method_1255(var4, var5);
        this.id_3233.method_1251(1.0F);
        this.id_11617.method_1251(0.0F);
        this.id_8048.method_1249(1.0F, 1.0F, 1.0F);
    }

    public void Cls_292(float var1) {
        this.id_10928.method_1251(var1);
        this.id_3253.method_1255(1.0F / id_2837.method_4486(), 1.0F / id_2837.method_4502());
        this.id_3233.method_1251(1.0F);
        this.id_11617.method_1251(0.0F);
        this.id_8048.method_1249(1.0F, 1.0F, 1.0F);
    }

    private static String[] a458cz60u(String var0) {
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
