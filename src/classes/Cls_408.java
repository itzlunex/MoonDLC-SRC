package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_2338;

public class Cls_408 {
    public final class_2338 id_7013;
    public final class_1297 id_0505;
    public final int id_7014;
    public final double id_0285;

    public Cls_408(class_2338 var1, int var2, double var3) {
        this.id_7013 = var1;
        this.id_0505 = null;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public Cls_408(class_1297 var1, int var2, double var3) {
        this.id_7013 = null;
        this.id_0505 = var1;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public boolean id_7015() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7013 != null;
    }

    private static String[] u08nyh4xovblv(String var0) {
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
