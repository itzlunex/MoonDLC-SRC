package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_5250;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_9013;
import net.minecraft.class_9015;
import net.minecraft.class_9025;
import net.minecraft.class_9362;

public final class Cls_557 implements Cls_412 {
    private static float id_5279;
    private static final int id_6426 = -989386861;
    private static final int id_8997 = -2121394110;

    private Cls_557() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static boolean Cls_168() {
        return Cls_834.id_0025();
    }

    public static void id_5332(float var0) {
        id_5279 = var0;
    }

    private static class_238 id_8999(class_1309 var0) {
        return var0.method_5829();
    }

    public static void id_8787() {
        id_5279 = 1.0F;
    }

    public static float Cls_504() {
        return id_5279;
    }

    private static class_238 id_8812(class_238 var0, double var1, double var3, double var5) {
        return var0.method_1009(var1, var3, var5);
    }

    private static double Cls_005(double var0) {
        return Math.cos(var0);
    }

    private static float id_0557(class_746 var0) {
        return var0.method_36454();
    }

    private static class_269 id_8884(class_1657 var0) {
        return var0.method_7327();
    }

    public static boolean id_3210() {
        if (mc.field_1724 == null) {
            return false;
        }

        class_1799 var0 = mc.field_1724.method_6047();
        class_1792 var1 = var0.method_7909();
        return id_9001(var0) ? false : var1 instanceof class_1829 || var1 instanceof class_1743 || var1 instanceof class_1835 || var1 instanceof class_9362;
    }

    private static boolean id_9002() {
        return Cls_834.id_0021();
    }

    public static boolean id_5403() {
        return mc.field_1724 != null && mc.field_1687 != null && mc.field_1724.field_3913 != null
            ? mc.field_1724.field_6250 != 0.0 || mc.field_1724.field_3913.field_3907 != 0.0
            : false;
    }

    public static class_2248 id_7901() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515().method_10084();
            return id_9003(var0, mc.field_1687);
        } else {
            return null;
        }
    }

    public static boolean id_4171(class_1309 var0) {
        return id_9004(var0, 0.0F);
    }

    public static double id_2209(float var0, double var1, double var3) {
        if (var1 < 0.0) {
            var0 += 180.0F;
        }

        float var5 = 1.0F;
        if (var1 < 0.0) {
            var5 = -0.5F;
        } else if (var1 > 0.0) {
            var5 = 0.5F;
        }

        if (var3 > 0.0) {
            var0 -= 90.0F * var5;
        }

        if (var3 < 0.0) {
            var0 += 90.0F * var5;
        }

        return Math.toRadians(var0);
    }

    private static double id_2635(double var0) {
        return Math.cos(var0);
    }

    public static class_2248 id_1726() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515();
            return id_9003(var0, mc.field_1687);
        } else {
            return null;
        }
    }

    public static class_2248 id_8746(double var0, double var2, double var4) {
        return !id_9005()
            ? class_2246.field_10124
            : mc.field_1687.method_8320(class_2338.method_49638(mc.field_1724.method_19538().method_1031(var0, var2, var4))).method_26204();
    }

    public static class_2248 id_9006(class_1297 var0) {
        if (var0 == null) {
            return null;
        }

        class_2338 var1 = var0.method_24515();
        return id_9003(var1, var0.method_37908());
    }

    public static class_2248 id_9007(class_1297 var0) {
        if (var0 == null) {
            return null;
        }

        class_2338 var1 = var0.method_24515().method_10069(0, Math.round(var0.method_17682()), 0).method_10084();
        return id_9003(var1, var0.method_37908());
    }

    public static void id_9008(double var0) {
        double var2 = mc.field_1724.field_3913.field_3905;
        double var4 = mc.field_1724.field_3913.field_3907;
        float var6 = id_0557(mc.field_1724);
        if (var2 == 0.0 && var4 == 0.0) {
            id_9009(mc.field_1724, 0.0, mc.field_1724.method_18798().field_1351, 0.0);
        } else {
            if (var2 != 0.0) {
                if (var4 > 0.0) {
                    var6 += var2 > 0.0 ? -45.0F : 45.0F;
                } else if (var4 < 0.0) {
                    var6 += var2 > 0.0 ? 45.0F : -45.0F;
                }

                var4 = 0.0;
                var2 = var2 > 0.0 ? 1.0 : -1.0;
            }

            double var7 = var2 * var0 * Cls_005(id_9010(var6 + 90.0))
                + var4 * var0 * id_8575(Math.toRadians(var6 + 90.0));
            double var9 = var2 * var0 * Math.sin(Math.toRadians(var6 + 90.0))
                - var4 * var0 * id_2635(Math.toRadians(var6 + 90.0));
            mc.field_1724.method_18800(var7, mc.field_1724.method_18798().field_1351, var9);
        }
    }

    public static boolean id_9004(class_1309 var0, float var1) {
        class_238 var2 = mc.field_1724.method_5829();
        class_238 var3 = id_8812(id_8999(var0), var1, 0.0, var1);
        return var2.field_1320 > var3.field_1323
            && var2.field_1325 > var3.field_1322
            && var2.field_1324 > var3.field_1321
            && var2.field_1323 < var3.field_1320
            && var2.field_1322 < var3.field_1325
            && var2.field_1321 < var3.field_1324;
    }

    public static class_2248 id_9011() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515().method_10074().method_10084();
            return id_9003(var0, mc.field_1687);
        } else {
            return null;
        }
    }

    public static double id_9012() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return Math.hypot(mc.field_1724.method_18798().field_1352, mc.field_1724.method_18798().field_1350);
    }

    public static class_2248 id_9013(class_1297 var0) {
        if (var0 == null) {
            return null;
        }

        class_2338 var1 = var0.method_24515().method_10074();
        return id_9003(var1, var0.method_37908());
    }

    public static class_2248 id_9014() {
        return id_8746(0.0, 0.0, 0.0);
    }

    private static String id_9015(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1821958596) + var2 ^ var5 * -1868137587) ^ id_6426) + id_8997);
        }

        return new String(var4);
    }

    private static void id_9009(class_746 var0, double var1, double var3, double var5) {
        var0.method_18800(var1, var3, var5);
    }

    private static double id_9010(double var0) {
        return Math.toRadians(var0);
    }

    public static class_2248 id_9003(class_2338 var0, class_1937 var1) {
        return var1.method_8320(var0).method_26204();
    }

    public static float id_9016(class_1657 var0) {
        if (!id_9002()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0 == null) {
            return 0.0F;
        }

        if (!Cls_238.id_4893()) {
            return var0.method_6032() + id_9017(var0);
        }

        class_266 var1 = id_8884(var0).method_1189(class_8646.field_45158);
        if (var1 != null) {
            class_9013 var2 = id_9018(id_9019(var0), var0, var1);
            String var3 = id_9020(class_9013.method_55398(var2, var1.method_55380(class_9025.field_47566)));
            String var4 = var3.replaceAll("[^0-9.]", "");

            try {
                return Float.parseFloat(var4);
            } catch (NumberFormatException var8) {
            }
        }

        return TargetEspModule(var0);
    }

    public static boolean id_9005() {
        if (Cls_168()) {
            throw null;
        } else {
            return mc.field_1724 != null && mc.field_1687 != null;
        }
    }

    private static float id_9017(class_1657 var0) {
        return var0.method_6067();
    }

    private static class_269 id_9019(class_1657 var0) {
        return var0.method_7327();
    }

    private static float TargetEspModule(class_1657 var0) {
        return var0.method_6063();
    }

    private static String[] fiigi865(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static String id_9020(class_5250 var0) {
        return var0.getString();
    }

    private static double id_8575(double var0) {
        return Math.sin(var0);
    }

    private static class_9013 id_9018(class_269 var0, class_9015 var1, class_266 var2) {
        return var0.method_55430(var1, var2);
    }

    private static boolean id_9001(class_1799 var0) {
        return var0.method_7960();
    }
}
