package us.m0vy.moondlc.m0vyguard;

import java.util.Locale;
import java.util.Objects;

public final class Cls_722 {
    private static final int id_0704 = 425468758;
    private static final int id_2704 = -1159213958;

    private Cls_722() {
    }

    private static boolean Cls_102() {
        return Cls_834.id_0025();
    }

    private static String id_2907(String var0, int var1, int var2, int var3) {
        return id_10644(var0, var1, var2, var3);
    }

    public static String id_5778(String var0, String var1, Object... var2) {
        return id_4420(var0, var1, var2);
    }

    private static String id_10645(String var0, String var1, String var2) {
        return var0.replaceAll(var1, var2);
    }

    private static String id_10644(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1261058873 ^ var2 ^ var5 * 1704185759 ^ id_0704, 15) ^ id_2704);
        }

        return new String(var4);
    }

    public static String id_10646(String var0) {
        return var0;
    }

    private static int id_10647(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2613(Cls_281 var0) {
        return var0.id_5461();
    }

    private static int id_1879(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static String id_8529(Cls_520 var0, String var1) {
        return var1;
    }

    public static String id_5779(String var0) {
        String var1 = id_10645(Objects.toString(var0, "").trim().toLowerCase(Locale.ROOT), "[^a-z0-9]+", "_")
            .replaceAll("_+", id_10644("溩", -1845128025, id_10647(53126597) ^ -1448895243, -1888668500));
        if (var1.startsWith(id_10644("컬", 1925334611, -1437924088, id_1879(1294672859, 18)))) {
            var1 = var1.substring(1);
        }

        if (var1.endsWith("_")) {
            var1 = var1.substring(0, var1.length() - 1);
        }

        return var1;
    }

    public static String id_4420(String var0, String var1, Object... var2) {
        if (Cls_102()) {
            throw null;
        }

        if (var1 == null) {
            return "";
        }

        if (var2 != null && var2.length != 0) {
            try {
                return String.format(Locale.ROOT, var1, var2);
            } catch (Exception var6) {
                return var1;
            }
        } else {
            return var1;
        }
    }

    public static String id_5463(Cls_281 var0) {
        return var0 == null ? "" : id_2613(var0);
    }

    public static String id_0138(Cls_005 var0) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var0 == null) {
            return "";
        }

        String var1 = id_10383(var0);
        return var1 != null && !var1.isBlank() ? var1 : var1;
    }

    private static String[] id_4973(String var0) {
        return var0.split("\u0002\u0018", -1);
    }

    private static String id_10383(Cls_005 var0) {
        return var0.id_0104();
    }
}
