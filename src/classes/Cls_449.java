package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_746;

public class Cls_449 implements Cls_595 {
    private static double Cls_312(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private static String[] id_7799(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static class_243 id_7800(class_1297 var0, class_243 var1) {
        class_238 var2 = var0.method_5829();
        class_243 var3 = mc.method_1560().method_5836(1.0F);
        class_243 var4 = new class_243(var2.field_1323, var2.field_1322, var2.field_1321);
        class_243 var5 = new class_243(var2.field_1320, var2.field_1325, var2.field_1324);
        double var6 = -1.7976931348623157E308;
        double var8 = 1.7976931348623157E308;
        class_243 var10 = var1.method_1020(var3);
        if (var10.method_1027() < 1.0E-7) {
            return var1;
        }

        class_243 var11 = var10.method_1029();

        for (int var12 = 0; var12 < 3; var12++) {
            double var13;
            double var15;
            double var17;
            double var19;
            switch (var12) {
                case 0:
                    var13 = var11.field_1352;
                    var15 = var4.field_1352;
                    var17 = var5.field_1352;
                    var19 = var3.field_1352;
                    break;
                case 1:
                    var13 = var11.field_1351;
                    var15 = var4.field_1351;
                    var17 = var5.field_1351;
                    var19 = var3.field_1351;
                    break;
                case 2:
                    var13 = var11.field_1350;
                    var15 = var4.field_1350;
                    var17 = var5.field_1350;
                    var19 = var3.field_1350;
                    break;
                default:
                    continue;
            }

            if (Math.abs(var13) < 1.0E-7) {
                if (var19 < var15 || var19 > var17) {
                    return var1;
                }
            } else {
                double var21 = (var15 - var19) / var13;
                double var23 = (var17 - var19) / var13;
                if (var21 > var23) {
                    double var25 = var21;
                    var21 = var23;
                    var23 = var25;
                }

                var6 = Math.max(var6, var21);
                var8 = Math.min(var8, var23);
                if (var6 > var8) {
                    return var1;
                }
            }
        }

        double var27 = var10.method_1033();
        return !(var6 > var27) && !(var6 < 0.0) ? var3.method_1019(var11.method_1021(var6)) : var1;
    }

    private static double id_7801(double var0) {
        return Math.toDegrees(var0);
    }

    private static float id_7802(class_746 var0, class_4050 var1) {
        return var0.method_18381(var1);
    }

    private static String[] ye98569g(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    private static class_4050 id_7803(class_746 var0) {
        return var0.method_18376();
    }

    public static Cls_356 id_5765(class_243 var0) {
        if (Cls_834.id_0021()) {
            return new Cls_356(
                class_3532.method_15393(
                    (float)Math.toDegrees(Math.atan2(var0.field_1350, var0.field_1352))
                        - 90.0F
                ),
                class_3532.method_15393((float)Math.toDegrees(-Math.atan2(var0.field_1351, Math.hypot(var0.field_1352, var0.field_1350))))
            );
        } else {
            Cls_834.id_0022();
            throw null;
        }
    }

    private static float Cls_736(float var0) {
        return class_3532.method_15393(var0);
    }

    public static Cls_356 id_7805(class_243 var0) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        Cls_356 var8 = null;

        if (var0 != null) {
            class_243 var1 = mc.field_1724.method_19538().method_1031(0.0, id_7802(mc.field_1724, id_7803(mc.field_1724)), 0.0);
            var2 = (float)(var0.field_1352 - var1.field_1352);
            var3 = (float)(var0.field_1351 - var1.field_1351);
            var4 = (float)(var0.field_1350 - var1.field_1350);
            var5 = (float)Math.sqrt(var2 * var2 + var4 * var4);
            var6 = (float)(Math.toDegrees(Math.atan2(var4, var2)) - 90.0);
            var7 = (float)(-id_7801(Math.atan2(var3, var5)));
            var8 = new Cls_356(var6, var7);
        } else {
            var8 = Cls_356.id_6260;
        }

        return var8;
    }

    private static float id_7806(float var0) {
        return class_3532.method_15393(var0);
    }

    public static boolean id_7807(class_243 var0, float var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_356 var2 = id_7805(var0);
        float var3 = id_7806(var2.id_4529() - mc.field_1724.method_36454());
        float var4 = Cls_736(var2.id_6263() - mc.field_1724.method_36455());
        return Math.abs(var3) <= var1 && Math.abs(var4) <= var1;
    }

    public static class_243 id_7808(class_1297 var0) {
        class_243 var1 = mc.field_1724.method_33571();
        class_238 var2 = var0.method_5829();
        return new class_243(
            Cls_312(var1.field_1352, var2.field_1323, var2.field_1320),
            id_4536(var1.field_1351, var2.field_1322, var2.field_1325),
            class_3532.method_15350(var1.field_1350, var2.field_1321, var2.field_1324)
        );
    }

    private static double id_4536(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    public static Cls_356 id_6030(class_241 var0) {
        return new Cls_356(var0.field_1342, var0.field_1343);
    }

    public static Cls_356 Cls_002(Cls_356 var0, Cls_356 var1) {
        float var2 = class_3532.method_15393(var1.id_4529() - var0.id_4529());
        float var3 = class_3532.method_15393(var1.id_6263() - var0.id_6263());
        return new Cls_356(var2, var3);
    }
}
