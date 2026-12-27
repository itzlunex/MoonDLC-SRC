package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2338;
import net.minecraft.class_3532;

public final class Cls_116 {
    private static volatile boolean id_2389;
    private static volatile double id_2390;
    private static volatile double id_2391;
    private static volatile double id_0838;
    private static volatile float Cls_392;
    private static volatile float id_2392;

    private Cls_116() {
    }

    private static int id_2393(class_2338 var0) {
        double var1 = var0.method_10263() + 0.5 - id_2390;
        double var3 = var0.method_10264() + 0.5 - id_2391;
        double var5 = var0.method_10260() + 0.5 - id_0838;
        double var7 = var1 * var1 + var5 * var5;
        double var9 = Cls_392 * Cls_392;
        if (!(var7 > var9) && !(Math.abs(var3) > Cls_392)) {
            double var11 = 1.0 - Math.sqrt(var7) / Cls_392;
            return class_3532.method_15340((int)Math.round(var11 * id_2392), 0, 15);
        } else {
            return 0;
        }
    }

    public static void id_2394() {
        id_2389 = false;
    }

    public static void id_2395(double var0, double var2, double var4, float var6, float var7) {
        id_2390 = var0;
        id_2391 = var2;
        id_0838 = var4;
        Cls_392 = var6;
        id_2392 = var7;
        id_2389 = true;
    }

    public static int id_2396(class_2338 var0, int var1) {
        if (id_2389 && var0 != null && !(Cls_392 <= 0.0F) && !(id_2392 <= 0.0F)) {
            int var2 = var1 >> 20 & 15;
            int var3 = var1 >> 4 & 15;
            int var4 = id_2393(var0);
            return var4 <= var3 ? var1 : var2 << 20 | var4 << 4;
        } else {
            return var1;
        }
    }
}
