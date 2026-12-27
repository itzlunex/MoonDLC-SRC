package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.class_1267;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;

public final class Cls_238 implements Cls_412 {
    public static boolean id_3784;
    public static int id_4869;
    public static int id_4870;
    private static final int id_4871 = 732626635;
    private static final int id_4872 = -742700177;

    private Cls_238() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static boolean id_4875() {
        return id_4876() || id_4877() || Cls_808();
    }

    public static boolean id_4878() {
        return id_4879("sunw");
    }

    private static String id_3564(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static String id_3066(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    public static boolean id_3048() {
        return id_4879("mineblaze") || id_4879("dexland");
    }

    private static boolean id_4881() {
        return id_4882();
    }

    private static void id_4883(ArrayList var0, String var1) {
        var0.add(id_4884(var1));
    }

    public static boolean id_4885() {
        if (!Cls_834.id_0021()) {
            id_4886();
            throw null;
        } else {
            return id_4879("sunmc");
        }
    }

    public static boolean id_4887() {
        return id_4879("holy")
            || id_4879(id_3066("몹싯樟鉉㯭", -1657912899, id_4888(-1951684055, 8), 21019081))
            || id_4879("playhw");
    }

    public static boolean id_4889() {
        return id_4879("funsky");
    }

    public static boolean id_4890() {
        int var4 = id_4879("cherry.pizza") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 27400;
        }

        return var4 != 0;
    }

    public static boolean id_4893() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_4894() || id_4881() || Cls_288();
        }
    }

    public static boolean id_4879(String var0) {
        return id_4895().toLowerCase().contains(var0.toLowerCase());
    }

    private static String id_4896(String var0, boolean var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0 = var0.replace("-", "");
        ArrayList<Cls_215> var2 = new ArrayList<>();
        String[] var13 = new String[id_4897(184549376, 9)];
        var13[0] = "legacy";
        var13[1] = "bars";
        var13[2] = "world";
        var13[3] = "best";
        var13[4] = id_4880("ℶ奺\uf18d\u09d3ꁴ", id_4898(-1908685227) ^ 1050154398, -1727141678, -425190538);
        var13[5] = "time";
        var13[6] = "shine";
        var13[7] = "sky";
        var13[8] = "lands";
        var13[9] = id_4880("쿹랥Ὑ\ue705", id_4899(-1240969335) ^ 1556170258, -1233445155, -425190538);
        var13[10] = "trainer";
        var13[11] = "server";
        var13[12] = "blaze";
        var13[id_4900(925208745) ^ -1794530079] = "mine";
        var13[14] = id_4880("Ⴗ棥쀋㡋", id_4901(1858160569, 28), 399972655, -425190538);
        var13[15] = "cube";
        var13[16] = "grief";
        var13[17] = "craft";
        var13[18] = id_4880(
            "ɾ稴틝⪝", -1713242597, -1906215473, id_4902(-1180039459, 2)
        );
        var13[19] = "force";
        var13[20] = "project";
        var13[21] = "lite";
        String[] var3 = var13;
        Arrays.stream(var3).forEach(s -> id_4883(var2, s));
        Arrays.stream(new Cls_215[]{new Cls_215("mc", "MC", "-MC"), new Cls_215("hvh", "HVH", "-HVH"), new Cls_215("pvp", "PVP", "PVP")}).forEach(var2::add);
        if (mc.method_1542() && !var1) {
            var0 = "LocalHost";
        }

        if (id_4885()) {
            var0 = var1 ? "SR" : "SunRise";
        }

        if (id_4903()) {
            var0 = var1 ? "S-X" : "SaturnX";
        }

        if (id_4878()) {
            var0 = var1 ? "SW" : "SunWay";
        }

        for (Cls_215 var5 : var2) {
            if (var0.contains(var5.id_4417)) {
                if (var1) {
                    var0 = var0.substring(0, 1).toUpperCase() + var5.id_4419;
                } else {
                    var0 = var0.replace(var5.id_4417, var5.id_4418);
                    var0 = var0.substring(0, 1).toUpperCase() + var0.substring(1);
                }

                return var0;
            }
        }

        return var0.substring(0, 1).toUpperCase() + var0.substring(1);
    }

    public static String id_4904() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return mc.field_1724 != null && mc.field_1724.field_3944.method_45734() != null
                ? mc.field_1724.field_3944.method_45734().field_3761
                : id_4880("\udde0ꖫൟ\uf500岺②", -1947631799, id_4905(1211209029, 23), 614101335);
        }
    }

    private static boolean id_4876() {
        return id_0625();
    }

    private static boolean id_4906(String var0) {
        return id_4879(var0);
    }

    private static String id_4907(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static boolean id_4877() {
        return id_4908();
    }

    private static int id_4905(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4895() {
        return id_4904();
    }

    private static boolean id_3549(String var0) {
        return id_4879(var0);
    }

    private static void id_4886() {
        Cls_834.id_0022();
    }

    private static int id_4909(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_4897(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_4910() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515();
            class_2248 var1 = mc.field_1687.method_8320(var0.method_10087(1)).method_26204();
            class_2248 var2 = mc.field_1687.method_8320(new class_2338(var0.method_10263(), 0, var0.method_10260())).method_26204();
            if (id_0625() && mc.field_1687.method_8407() == class_1267.field_5802) {
                return false;
            } else if (!id_0625() && !id_4908()) {
                return mc.field_1687.method_27983() != class_1937.field_25179 ? false : var2 == class_2246.field_9987 || var1 == class_2246.field_9987;
            } else {
                return var1 == class_2246.field_10124 || var2 == class_2246.field_10124;
            }
        } else {
            return false;
        }
    }

    private static String id_4911(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static String[] xhk01gxslx(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    private static int id_4902(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4912(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static String id_4913(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static int id_4900(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_4914(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static int id_4901(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4915(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static boolean id_4894() {
        return id_0625();
    }

    private static Cls_215 id_4884(String var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return new Cls_215(var0, var0.substring(0, 1).toUpperCase() + var0.substring(1), var0.substring(0, 1).toUpperCase());
    }

    public static boolean id_0625() {
        return id_4879("funtime") || id_4916("playft");
    }

    public static boolean id_4908() {
        return id_4906("spooky");
    }

    private static boolean Cls_288() {
        return id_4889();
    }

    private static String id_4917(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static String id_4918(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static int id_4888(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static String id_1029(boolean var0) {
        String var1 = id_4904();
        String[] var2 = var1.split("\\.");
        if (mc.method_1542()) {
            return id_4896(var1, var0);
        } else if (var2.length == 3) {
            return id_4896(var2[1], var0);
        } else if (var2.length == 2) {
            return id_4896(var2[0], var0);
        } else {
            return var1.contains(":")
                ? var1.split(id_4880("ຣ", 2054191, id_4909(1748728561, 26), 1346074502))[0]
                : var1;
        }
    }

    private static String id_0552(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    public static boolean id_4903() {
        return id_3549("saturn");
    }

    public static boolean id_4882() {
        int var4 = !id_4879("reallyworld") && !id_4879("playrw") ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 64521;
        }

        return var4 != 0;
    }

    private static String id_2479(String var0, int var1, int var2, int var3) {
        return id_4880(var0, var1, var2, var3);
    }

    private static boolean Cls_808() {
        return id_4889();
    }

    private static String id_4880(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1851814037 ^ var2 ^ var5 * -1031052565 ^ id_4871, 13) ^ id_4872);
        }

        return new String(var4);
    }

    private static int id_4899(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_4898(int var0) {
        return Integer.reverse(var0);
    }

    public static void id_4919(int var0) {
        id_4869 = var0;
    }

    public static void id_4920(boolean var0) {
        id_3784 = (boolean)var0;
    }

    private static boolean id_4916(String var0) {
        return id_4879(var0);
    }
}
