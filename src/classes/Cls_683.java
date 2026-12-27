package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_284;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public class Cls_683 extends Cls_733 {
    private class_284 Cls_524;
    private class_284 id_7718;

    public Cls_683(class_2960 var1) {
        super(var1, class_290.field_1575);
    }

    public void id_4158(float var1, Cls_349 var2) {
        if (this.Cls_524 != null) {
            this.Cls_524.method_1251(var1);
        }

        if (this.id_7718 != null && var2 != null) {
            this.id_7718.method_1249(var2.id_0349() / 255.0F, var2.id_0325() / 255.0F, var2.id_0352() / 255.0F);
        }
    }

    @Override
    protected void id_3644() {
        this.Cls_524 = this.id_1958("Time");
        this.id_7718 = this.id_1958("Accent");
    }

    private static String[] k810x5hfct(String var0) {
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
