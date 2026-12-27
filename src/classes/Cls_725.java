package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_284;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public class Cls_725 extends Cls_733 implements Cls_079 {
    private class_284 id_7378;
    private class_284 id_7911;
    private class_284 id_4709;
    private class_284 id_10650;
    private class_284 id_10651;

    public Cls_725(class_2960 var1) {
        super(var1, class_290.field_1575);
    }

    @Override
    protected void id_3644() {
        this.id_7378 = this.id_1958("Resolution");
        this.id_7911 = this.id_1958("Offset");
        this.id_4709 = this.id_1958("Saturation");
        this.id_10650 = this.id_1958("TintIntensity");
        this.id_10651 = this.id_1958("TintColor");
        super.id_3644();
    }

    public void id_7192(float var1) {
        this.id_7911.method_1251(var1);
        this.id_7378.method_1255(1.0F / Cls_182.method_4486(), 1.0F / Cls_182.method_4502());
        this.id_4709.method_1251(1.0F);
        this.id_10650.method_1251(0.0F);
        this.id_10651.method_1249(1.0F, 1.0F, 1.0F);
    }

    private static String[] b3p194k4uv(String var0) {
        return var0.split("\u0005\u0018", -1);
    }

    public void FakePlayerModule(float var1, int var2, int var3) {
        if (this.id_7911 == null || this.id_7378 == null || this.id_4709 == null || this.id_10650 == null || this.id_10651 == null) {
            return;
        }
        this.id_7911.method_1251(var1);
        float var4 = var2 > 0 ? 1.0F / var2 : 0.0F;
        float var5 = var3 > 0 ? 1.0F / var3 : 0.0F;
        this.id_7378.method_1255(var4, var5);
        this.id_4709.method_1251(1.0F);
        this.id_10650.method_1251(0.0F);
        this.id_10651.method_1249(1.0F, 1.0F, 1.0F);
    }
}
