package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2533;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Cls_478 implements Cls_412 {
    private static double[] id_8234 = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            id_8234[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3594 = -1244664419;
    private static final int id_8235 = -353673032;

    private Cls_478() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static int id_4952(String var0, String var1) {
        int var2 = id_2844(var0);
        int var3 = var1.length();
        int[] var4 = new int[var3 + 1];
        int var5 = 0;

        while (var5 <= var3) {
            var4[var5] = var5++;
        }

        for (int var6 = 1; var6 <= var2; var6++) {
            int var7 = var4[0];
            var4[0] = var6;

            for (int var8 = 1; var8 <= var3; var8++) {
                int var9 = var4[var8];
                int var10 = var0.charAt(var6 - 1) == var1.charAt(var8 - 1) ? 0 : 1;
                var4[var8] = Math.min(Math.min(var4[var8] + 1, var4[var8 - 1] + 1), var7 + var10);
                var7 = var9;
            }
        }

        return var4[var3];
    }

    private static class_243 id_8236(class_238 var0) {
        return var0.method_1005();
    }

    public static class_239 id_8237(double var0, float var2, float var3, class_1297 var4) {
        class_243 var5 = mc.field_1724.method_5836(1.0F);
        class_243 var6 = id_8238(var3, var2);
        class_243 var7 = var5.method_1031(var6.field_1352 * var0, var6.field_1351 * var0, var6.field_1350 * var0);
        return mc.field_1687.method_17742(new class_3959(var5, var7, class_3960.field_17559, class_242.field_1348, var4));
    }

    private static class_2680 id_5379(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    public static boolean id_8239(class_1297 var0, class_243 var1, class_243 var2, class_238 var3, Predicate var4, double var5, class_1297 var7) {
        if (!Cls_834.id_0021()) {
            Cls_607();
            throw null;
        }

        class_1937 var8 = var0.method_37908();
        double var9 = var5;

        for (class_1297 var12 : var8.method_8333(var0, var3, (java.util.function.Predicate<class_1297>)var4)) {
            class_238 var13 = var12.method_5829().method_1014(id_8240(var12));
            Optional var14 = id_7684(var13, var1, var2);
            if (var13.method_1006(var1)) {
                if (var9 >= 0.0) {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (var14.isPresent()) {
                class_243 var15 = (class_243)var14.get();
                double var16 = var1.method_1025(var15);
                if (var12.method_5668() == id_7581(var0)) {
                    if (var9 == 0.0 && var12 == var7) {
                        return true;
                    }
                } else {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = var16;
                }
            }
        }

        return false;
    }

    private static float id_7419(float var0) {
        return class_3532.method_15362(var0);
    }

    private static int TimerModule(int var0) {
        return Integer.reverse(var0);
    }

    public static double id_0256(double var0) {
        if (!Cls_834.id_0021()) {
            id_8241();
            throw null;
        } else {
            int var2 = (int)(var0 * 10430.378350470453) & 65535;
            return id_8234[var2];
        }
    }

    public static double id_8242(double var0) {
        int var2 = (int)(var0 * 10430.378350470453 + 16384.0)
            & 65535;
        return id_8234[var2];
    }

    private static boolean id_4937() {
        return Cls_834.id_0021();
    }

    private static Optional id_7684(class_238 var0, class_243 var1, class_243 var2) {
        return var0.method_992(var1, var2);
    }

    public static float Cls_010(float var0, float var1) {
        float var2 = (var0 - var1) % Float.intBitsToFloat(id_8244(70991872, 4));
        if (var2 < -180.0F) {
            var2 += 360.0F;
        } else if (var2 > 180.0F) {
            var2 -= 360.0F;
        }

        return var2;
    }

    private static class_243 id_2511(class_243 var0, class_243 var1) {
        return var0.method_1019(var1);
    }

    public static float id_0264(double var0, double var2) {
        float var4 = 0.0F;

        if (!id_4937()) {
            Cls_834.id_0022();
        }

        var4 = (float)(var0 + (var2 - var0) * Math.random());
        return var4;
    }

    private static class_3965 id_7094(class_638 var0, class_3959 var1) {
        return var0.method_17742(var1);
    }

    public static float id_3554(double var0, double var2, double var4) {
        if (!id_8247()) {
            Cls_834.id_0022();
            throw null;
        }

        return (float)(var0 + (var2 - var0) * var4);
    }

    public static double id_1979(double var0, double var2, double var4, double var6, double var8) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return Math.pow(1.0 - var0, 3.0) * var2
                + 3.0
                    * var0
                    * Math.pow(1.0 - var0, 2.0)
                    * var4
                + 3.0
                    * Math.pow(var0, 2.0)
                    * (1.0 - var0)
                    * var6
                + Math.pow(var0, 3.0) * var8;
        }
    }

    private static String[] id_8250(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    private static class_243 id_2687(class_243 var0, double var1) {
        return var0.method_1021(var1);
    }

    private static class_1297 id_7581(class_1297 var0) {
        return var0.method_5668();
    }

    private static class_240 id_7288(class_239 var0) {
        return var0.method_17783();
    }

    private static int id_2844(String var0) {
        return var0.length();
    }

    public static boolean id_8251(class_243 var0) {
        return mc.field_1687.method_17742(new class_3959(id_8252(mc.field_1724), var0, class_3960.field_17558, class_242.field_1348, mc.field_1724)).method_17783()
            == class_240.field_1333;
    }

    public static String id_8253(String var0) {
        var0 = var0.replaceAll("\\s+", "");
        if (var0.isEmpty()) {
            return "";
        }

        try {
            double var1 = new id_2213(var0).id_8254().id_8255();
            return String.valueOf(var1);
        } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return var0;
        }
    }

    private static boolean id_8256(class_265 var0) {
        return var0.method_1110();
    }

    private static String[] dowbr979xnho22(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static boolean id_8258(class_243 var0) {
        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = var0.method_1020(var1);
        double var3 = id_8259(var2);
        var2 = var2.method_1029();
        HashSet var5 = new HashSet();
        int var6 = 0;
        double var7 = 0.25;

        for (double var9 = 0.0; var9 <= var3; var9 += var7) {
            class_243 var11 = var1.method_1019(var2.method_1021(var9));
            class_2338 var12 = class_2338.method_49638(var11);
            if (!var5.contains(var12)) {
                var5.add(var12);
                class_2680 var13 = id_5379(mc.field_1687, var12);
                if (!var13.method_26215()) {
                    class_2248 var14 = var13.method_26204();
                    if (!var13.method_27852(class_2246.field_10033)
                        && !var13.method_27852(class_2246.field_10285)
                        && !(var13.method_26204() instanceof class_2533)) {
                        class_265 var15 = var13.method_26220(mc.field_1687, var12);
                        if (!id_8256(var15)) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean var22 = new AtomicBoolean(false);
        class_337 var10 = mc.field_1705.method_1740();
        if (var10 != null) {
            Class<class_337> var23 = class_337.class;

            try {
                Field var24 = var23.getDeclaredField("byName");
                Map<UUID, class_345> var25 = (Map<UUID, class_345>)var24.get(var10);

                for (UUID var27 : var25.keySet()) {
                    class_345 var16 = (class_345)var25.get(var27);
                    List<class_2561> var17 = var16.method_5414().method_10855();
                    var17.stream().allMatch(x -> Cls_478.id_8264(var22, x));
                }
            } catch (Exception var20) {
            }
        }

        return var6 <= (var22.get() ? 3 : (mc.field_1724.method_31548().field_7545 == 0 ? 2 : 1));
    }

    private static boolean id_8264(AtomicBoolean var0, class_2561 var1) {
        if (var1.getString().contains("룳ꈣꈃ룲ꈣꈅ")) {
            var0.set(true);
        }

        return true;
    }

    public static class_243 id_8238(float var0, float var1) {
        float var2 = -var1 * 0.017453292F - 3.1415927F;
        float var3 = -var0 * 0.017453292F;
        float var4 = id_7419(var2);
        float var5 = id_8265(var2);
        float var6 = -class_3532.method_15362(var3);
        float var7 = class_3532.method_15374(var3);
        return new class_243(var5 * var6, var7, var4 * var6);
    }

    private static class_243 id_8266(class_239 var0) {
        return var0.method_17784();
    }

    private static boolean id_8267(class_1297 var0) {
        return !var0.method_7325() && var0.method_5863();
    }

    private static void id_8241() {
        Cls_834.id_0022();
    }

    private static class_243 id_8252(class_746 var0) {
        return var0.method_33571();
    }

    private static boolean id_8247() {
        return Cls_834.id_0021();
    }

    private static class_243 id_8268(float var0, float var1) {
        return id_8238(var0, var1);
    }

    private static class_238 id_8269(class_1297 var0) {
        return var0.method_5829();
    }

    private static class_238 id_8270(class_238 var0, class_243 var1) {
        return var0.method_18804(var1);
    }

    private static float id_8265(float var0) {
        return class_3532.method_15374(var0);
    }

    private static double id_8259(class_243 var0) {
        return var0.method_1033();
    }

    private static void Cls_607() {
        Cls_834.id_0022();
    }

    private static String id_8261(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -926887347) + id_3594 ^ Integer.reverse(var2 + var5 * 870221835), 18) - id_8235);
        }

        return new String(var4);
    }

    private static float id_8240(class_1297 var0) {
        return var0.method_5871();
    }

    private static int id_8244(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_8271(double var0, float var2, float var3, class_1297 var4, class_1297 var5, boolean var6) {
        if (var5 != null && var4 != null && mc.field_1687 != null) {
            float var7 = mc.method_61966().method_60637(false);
            class_243 var8 = var4.method_5836(var7);
            class_243 var9 = id_8236(var5.method_5829());
            if (var6) {
                class_3965 var10 = id_7094(mc.field_1687, new class_3959(var8, var9, class_3960.field_17558, class_242.field_1348, var4));
                if (var10 != null && id_7288(var10) == class_240.field_1332) {
                    double var11 = id_8266(var10).method_1025(var8);
                    double var13 = var9.method_1025(var8);
                    if (var11 < var13) {
                        int var22 = 0;
                        if (Cls_834.id_0661() == 0) {
                            var22 = 0 ^ 24432;
                        }

                        return var22 != 0;
                    }
                }
            }

            class_243 var17 = id_8268(var3, var2);
            class_243 var18 = id_2511(var8, var17.method_1021(var0));
            class_238 var12 = id_8270(id_8269(var4), id_2687(var17, var0)).method_1014(1.0);
            return id_8239(var4, var8, var18, var12, e -> Cls_478.id_8267((class_1297)e), var0 * var0, var5);
        } else {
            return false;
        }
    }
}
