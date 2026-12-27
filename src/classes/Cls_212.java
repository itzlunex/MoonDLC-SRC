package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_243;

public class Cls_212 extends Cls_395 {
    private final class_1309 id_4403;
    private class_243 id_4404;
    private final class_1671 id_0066;

    public Cls_212(class_1309 var1, class_243 var2, class_1671 var3) {
        this.id_4403 = var1;
        this.id_4404 = var2;
        this.id_0066 = var3;
    }

    public void id_2655(class_243 var1) {
        this.id_4404 = var1;
    }

    public class_1671 id_4405() {
        return this.id_0066;
    }

    public class_1309 id_4406() {
        return this.id_4403;
    }

    private static String[] sz6ohlg48(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public class_243 id_4407() {
        return this.id_4404;
    }
}
