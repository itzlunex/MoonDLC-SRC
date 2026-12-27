package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_284;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public class Cls_755 extends Cls_733 {
    private class_284 Cls_268;
    private class_284 id_10926;

    public Cls_755(class_2960 var1) {
        super(var1, class_290.field_1576);
    }

    @Override
    protected void id_3644() {
        this.Cls_268 = this.id_1958("Size");
        this.id_10926 = this.id_1958("Progress");
    }

    public void id_10927(float var1, float var2, float var3) {
        if (this.Cls_268 == null) {
            this.Cls_268 = this.id_1958("Size");
        }

        if (this.id_10926 == null) {
            this.id_10926 = this.id_1958("Progress");
        }

        if (this.Cls_268 != null) {
            this.Cls_268.method_1255(var1, var2);
        }

        if (this.id_10926 != null) {
            this.id_10926.method_1251(var3);
        }
    }

    private static String[] isutduya(String var0) {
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
