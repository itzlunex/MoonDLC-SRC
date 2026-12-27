package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2561;

public class Cls_481 {
    private Cls_258 id_8275;
    private float id_7895;

    public Cls_481(Cls_258 var1, float var2) {
        this.id_8275 = var1;
        this.id_7895 = var2;
    }

    public float id_0239() {
        float var1 = 0.0F;

        if (!Cls_834.id_0025()) {
            var1 = this.id_7895 * 0.7F;
            return var1;
        }

        throw null;
    }

    public float id_0234(String var1) {
        return this.id_8275.id_4633(var1, this.id_7895);
    }

    private static float id_2416(Cls_258 var0, class_2561 var1, float var2) {
        return var0.id_5150(var1, var2);
    }

    public float id_8276() {
        return this.id_7895;
    }

    public Cls_258 id_0250() {
        return this.id_8275;
    }

    private static String[] roi8o9ob9lt(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_8277(class_2561 var1) {
        return id_2416(this.id_8275, var1, this.id_7895);
    }
}
