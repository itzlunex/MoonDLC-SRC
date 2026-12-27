package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;

public class Cls_265 extends Cls_384 {
    private final class_1297 id_5241;

    public Cls_265(class_1297 var1) {
        this.id_5241 = var1;
    }

    public class_1297 id_5242() {
        return this.id_5241;
    }

    private static String[] m7ooe838upw(String var0) {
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
