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
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Cls_728 implements Cls_596 {
    private static double[] id_9536 = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            id_9536[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3079 = -1191520000;
    private static final int id_10618 = -298013416;

    private Cls_728() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static float id_10628(class_1297 var0) {
        return var0.method_5871();
    }

    private static class_9779 id_6182(class_310 var0) {
        return var0.method_61966();
    }

    private static class_243 id_8774(class_243 var0, class_243 var1) {
        return var0.method_1020(var1);
    }

    public static boolean id_10663(class_243 var0) {
        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = id_8774(var0, var1);
        double var3 = id_1763(var2);
        var2 = id_10664(var2);
        HashSet var5 = new HashSet();
        int var6 = 0;
        double var7 = 0.25;

        for (double var9 = 0.0; var9 <= var3; var9 += var7) {
            class_243 var11 = var1.method_1019(var2.method_1021(var9));
            class_2338 var12 = class_2338.method_49638(var11);
            if (!var5.contains(var12)) {
                var5.add(var12);
                class_2680 var13 = id_1006(mc.field_1687, var12);
                if (!var13.method_26215()) {
                    class_2248 var14 = id_10665(var13);
                    if (!var13.method_27852(class_2246.field_10033)
                        && !var13.method_27852(class_2246.field_10285)
                        && !(var13.method_26204() instanceof class_2533)) {
                        class_265 var15 = var13.method_26220(mc.field_1687, var12);
                        if (!var15.method_1110()) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean var22 = new AtomicBoolean(false);
        class_337 var10 = id_10666(mc.field_1705);
        if (var10 != null) {
            Class<class_337> var23 = class_337.class;

            try {
                Field var24 = var23.getDeclaredField("byName");
                Map<UUID, class_345> var25 = (Map<UUID, class_345>)var24.get(var10);

                for (UUID var27 : var25.keySet()) {
                    class_345 var16 = var25.get(var27);
                    List<class_2561> var17 = id_9507(var16).method_10855();
                    var17.stream().allMatch(varC -> id_8495(var22, varC));
                }
            } catch (Exception var20) {
            }
        }

        return var6 <= (var22.get() ? 3 : (mc.field_1724.method_31548().field_7545 == 0 ? 2 : 1));
    }

    private static class_2561 id_9507(class_345 var0) {
        return var0.method_5414();
    }

    public static boolean id_6630(class_1297 var0, class_243 var1, class_243 var2, class_238 var3, Predicate<class_1297> var4, double var5, class_1297 var7) {
        class_1937 var8 = var0.method_37908();
        double var9 = var5;

        for (class_1297 var12 : var8.method_8333(var0, var3, var4)) {
            class_238 var13 = id_10670(var12).method_1014(id_10628(var12));
            Optional var14 = var13.method_992(var1, var2);
            if (id_10671(var13, var1)) {
                if (var9 >= 0.0) {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (var14.isPresent()) {
                class_243 var15 = (class_243)id_10672(var14);
                double var16 = id_10571(var1, var15);
                if (var12.method_5668() == var0.method_5668()) {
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

    public static boolean id_0444(class_243 var0) {
        return Cls_024(id_10673(mc.field_1687, new class_3959(mc.field_1724.method_33571(), var0, class_3960.field_17558, class_242.field_1348, mc.field_1724)))
            == class_240.field_1333;
    }

    private static class_243 Cls_823(class_238 var0) {
        return var0.method_1005();
    }

    private static boolean id_7337() {
        return Cls_834.id_0021();
    }

    public static double id_8097(double var0, double var2, double var4, double var6, double var8) {
        return Math.pow(1.0 - var0, 3.0) * var2
            + 3.0
                * var0
                * Math.pow(1.0 - var0, 2.0)
                * var4
            + 3.0
                * id_10674(var0, 2.0)
                * (1.0 - var0)
                * var6
            + Math.pow(var0, 3.0) * var8;
    }

    private static class_238 id_10434(class_1297 var0) {
        return var0.method_5829();
    }

    public static float id_3199(double var0, double var2) {
        return (float)(var0 + (var2 - var0) * Math.random());
    }

    private static int id_10104() {
        return Cls_834.id_0661();
    }

    private static class_238 id_2057(class_238 var0, double var1) {
        return var0.method_1014(var1);
    }

    public static float id_3740(float var0, float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = (var0 - var1) % 360.0F;
        if (var2 < -180.0F) {
            var2 += 360.0F;
        } else if (var2 > 180.0F) {
            var2 -= 360.0F;
        }

        return var2;
    }

    private static void CustomFogModule() {
        Cls_834.id_0022();
    }

    public static double id_2992(double var0) {
        if (!id_10676()) {
            Cls_834.id_0022();
        }

        int var2 = (int)(var0 * 10430.378350470453 + 16384.0) & 65535;
        return id_9536[var2];
    }

    public static double id_0904(double var0) {
        int var2 = (int)(var0 * 10430.378350470453) & (65535);
        return id_9536[var2];
    }

    private static double id_1763(class_243 var0) {
        return var0.method_1033();
    }

    private static class_243 Cls_328(class_1297 var0, float var1) {
        return var0.method_5836(var1);
    }

    private static class_2680 id_1006(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    public static float id_9198(double var0, double var2, double var4) {
        if (!Cls_834.id_0021()) {
            CustomFogModule();
            throw null;
        }

        return (float)(var0 + (var2 - var0) * var4);
    }

    private static boolean id_8495(AtomicBoolean var0, class_2561 var1) {
        if (!Cls_834.id_0025()) {
            if (var1.getString().contains("룳ꈣꈃ룲ꈣꈅ")) {
                var0.set(true);
            }

            return true;
        }

        throw null;
    }

    public static int id_2359(String var0, String var1) {
        int var2 = var0.length();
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
                int var10 = id_10677(var0, var6 - 1) == var1.charAt(var8 - 1) ? 0 : 1;
                var4[var8] = Math.min(id_10678(var4[var8] + 1, var4[var8 - 1] + 1), var7 + var10);
                var7 = var9;
            }
        }

        int var16 = var4[var3];
        if (id_10104() == 0) {
            var16 ^= 41216;
        }

        return var16;
    }

    public static boolean id_10679(double var0, float var2, float var3, class_1297 var4, class_1297 var5, boolean var6) {
        if (var5 != null && var4 != null && mc.field_1687 != null) {
            float var7 = id_6182(mc).method_60637(false);
            class_243 var8 = Cls_328(var4, var7);
            class_243 var9 = Cls_823(var5.method_5829());
            if (var6) {
                class_3965 var10 = mc.field_1687.method_17742(new class_3959(var8, var9, class_3960.field_17558, class_242.field_1348, var4));
                if (var10 != null && var10.method_17783() == class_240.field_1332) {
                    double var11 = var10.method_17784().method_1025(var8);
                    double var13 = var9.method_1025(var8);
                    if (var11 < var13) {
                        int var23 = 0;
                        if (Cls_834.id_0661() == 0) {
                            var23 = 0 ^ '谔';
                        }

                        return var23 != 0;
                    }
                }
            }

            class_243 var18 = id_10680(var3, var2);
            class_243 var19 = var8.method_1019(var18.method_1021(var0));
            class_238 var12 = id_2057(id_10434(var4).method_18804(var18.method_1021(var0)), 1.0);
            return id_6630(var4, var8, var19, var12, Cls_728::id_10681, var0 * var0, var5);
        } else {
            return false;
        }
    }

    private static boolean id_10681(class_1297 var0) {
        return !var0.method_7325() && var0.method_5863();
    }

    public static class_243 id_10682(float var0, float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        class_243 var8 = null;

        if (!id_7337()) {
            Cls_834.id_0022();
        }

        var2 = -var1 * 0.017453292F - 3.1415927F;
        var3 = -var0 * 0.017453292F;
        var4 = class_3532.method_15362(var2);
        var5 = class_3532.method_15374(var2);
        var6 = -class_3532.method_15362(var3);
        var7 = class_3532.method_15374(var3);
        var8 = new class_243(var5 * var6, var7, var4 * var6);
        return var8;
    }

    public static class_239 id_10683(double var0, float var2, float var3, class_1297 var4) {
        class_243 var5 = mc.field_1724.method_5836(1.0F);
        class_243 var6 = id_10682(var3, var2);
        class_243 var7 = var5.method_1031(var6.field_1352 * var0, var6.field_1351 * var0, var6.field_1350 * var0);
        return mc.field_1687.method_17742(new class_3959(var5, var7, class_3960.field_17559, class_242.field_1348, var4));
    }

    public static String id_10684(String var0) {
        var0 = var0.replaceAll("\\s+", "");
        if (var0.isEmpty()) {
            return "";
        }

        try {
            double var1 = new id_3301(var0).id_10685().id_10686();
            return String.valueOf(var1);
        } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return var0;
        }
    }

    private static class_2248 id_10665(class_2680 var0) {
        return var0.method_26204();
    }

    private static double id_10674(double var0, double var2) {
        return Math.pow(var0, var2);
    }

    private static class_337 id_10666(class_329 var0) {
        return var0.method_1740();
    }

    private static String id_10667(String var0, int var1, int var2, int var3) {
        return id_10687(var0, var1, var2, var3);
    }

    private static String id_10687(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1867944542 ^ var2 - var5) + id_10618, 4) ^ id_3079 + var5 * 496611235);
        }

        return new String(var4);
    }

    private static class_238 id_10670(class_1297 var0) {
        return var0.method_5829();
    }

    private static boolean id_10676() {
        return Cls_834.id_0021();
    }

    private static class_240 Cls_024(class_3965 var0) {
        return var0.method_17783();
    }

    private static char id_10677(String var0, int var1) {
        return var0.charAt(var1);
    }

    private static int id_10668(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_10678(int var0, int var1) {
        return Math.min(var0, var1);
    }

    private static class_243 id_10664(class_243 var0) {
        return var0.method_1029();
    }

    private static Object id_10672(Optional var0) {
        return var0.get();
    }

    private static class_243 id_10680(float var0, float var1) {
        return id_10682(var0, var1);
    }

    private static boolean id_10671(class_238 var0, class_243 var1) {
        return var0.method_1006(var1);
    }

    private static double id_10571(class_243 var0, class_243 var1) {
        return var0.method_1025(var1);
    }

    private static String[] id_10669(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_3965 id_10673(class_638 var0, class_3959 var1) {
        return var0.method_17742(var1);
    }
}
