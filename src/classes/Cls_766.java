package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class Cls_766 implements Cls_595 {
    private static Pattern id_11091 = Pattern.compile("^[a-zA-Z0-9_]{3,16}$");

    public static boolean Cls_659(class_1297 var0) {
        return id_11094(var0, 0.0F);
    }

    public static boolean id_2260() {
        if (mc.field_1724 != null && id_5636(mc.field_1724)) {
            class_1799 var0 = mc.field_1724.method_6030();
            if (var0.method_7960()) {
                return false;
            }

            if (id_0014(var0).method_57832(class_9334.field_50075)) {
                return true;
            }

            class_1839 var1 = var0.method_7976();
            return var1 == class_1839.field_8950 || var1 == class_1839.field_8946;
        } else {
            return false;
        }
    }

    private static String[] id_11095(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_3536(class_238 var0, class_2338 var1) {
        return id_11096(var0, var1);
    }

    public static boolean id_11097(class_243 var0) {
        class_3965 var1 = mc.field_1687
            .method_17742(new class_3959(Cls_205(mc).method_33571(), var0, class_3960.field_17559, class_242.field_1348, mc.method_1560()));
        return var1 == null || var1.method_17783() == class_240.field_1333;
    }

    private static class_238 id_10505(class_746 var0) {
        return var0.method_5829();
    }

    private static class_2338 id_11098(class_746 var0) {
        return var0.method_24515();
    }

    public static boolean id_11099() {
        if (mc.field_1724 == null) {
            int var4 = 0;
            if (Cls_834.id_0661() == 0) {
                var4 = 0 ^ 'ꊑ';
            }

            return var4 != 0;
        } else {
            return mc.field_1687 == null
                ? false
                : id_10188(mc.field_1724) || mc.field_1687.method_8320(mc.field_1724.method_24515().method_10069(0, 0, 0)).method_26204() == class_2246.field_10382;
        }
    }

    public static boolean id_11094(class_1297 var0, float var1) {
        class_238 var2 = mc.field_1724.method_5829();
        class_238 var3 = var0.method_5829().method_1009(var1, 0.0, var1);
        int var8 = var2.field_1320 > var3.field_1323
                && var2.field_1325 > var3.field_1322
                && var2.field_1324 > var3.field_1321
                && var2.field_1323 < var3.field_1320
                && var2.field_1322 < var3.field_1325
                && var2.field_1321 < var3.field_1324
            ? 1
            : 0;
        if (Cls_834.id_0661() == 0) {
            var8 ^= 32320;
        }

        return var8 != 0;
    }

    private static int id_11100(class_2338 var0) {
        return var0.method_10264();
    }

    private static boolean id_11096(class_238 var0, class_2338 var1) {
        return var0.method_994(new class_238(var1)) && mc.field_1687 != null && id_11101(id_8817(mc.field_1687, var1)) == class_2246.field_10343;
    }

    private static class_2248 id_11101(class_2680 var0) {
        return var0.method_26204();
    }

    private static boolean Cls_041(Matcher var0) {
        return var0.matches();
    }

    private static boolean id_10188(class_746 var0) {
        return var0.method_5869();
    }

    private static class_1297 Cls_205(class_310 var0) {
        return var0.method_1560();
    }

    private static class_2680 id_8817(class_638 var0, class_2338 var1) {
        return var0.method_8320(var1);
    }

    public static boolean id_3208(String var0) {
        return Cls_041(id_11091.matcher(var0));
    }

    public static boolean id_2064() {
        boolean var2 = false;

        if (mc.field_1724 != null) {
            class_238 var0 = id_10505(mc.field_1724);
            class_2338 var1 = id_11098(mc.field_1724);
            var2 = id_11102(var1).stream().anyMatch(varP -> id_3536(var0, varP));
        } else {
            var2 = false;
        }

        return var2;
    }

    private static class_9323 id_0014(class_1799 var0) {
        return var0.method_57353();
    }

    public static class_2248 id_0967(float var0, float var1, float var2) {
        class_243 var3 = mc.field_1724.method_19538();
        return mc.field_1687
            .method_8320(new class_2338(new class_2382((int)(var3.field_1352 + var0), (int)(var3.field_1351 + var1), (int)(var3.field_1350 + var2))))
            .method_26204();
    }

    private static boolean id_5636(class_746 var0) {
        return var0.method_6115();
    }

    public static List<class_2338> id_11102(class_2338 var0) {
        ArrayList var1 = new ArrayList();

        for (int var2 = var0.method_10263() - 2; var2 <= var0.method_10263() + 2; var2++) {
            for (int var3 = id_11100(var0) - 1; var3 <= var0.method_10264() + 4; var3++) {
                for (int var4 = var0.method_10260() - 2; var4 <= var0.method_10260() + 2; var4++) {
                    var1.add(new class_2338(var2, var3, var4));
                }
            }
        }

        return var1;
    }
}
