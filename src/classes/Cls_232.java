package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class Cls_232 {
    public static List id_4777 = new java.util.concurrent.CopyOnWriteArrayList<>();
    private static final int id_4778 = 1054615740;
    private static final int id_4779 = -13339319;

    private Cls_232() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static String id_4780(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -341654297 ^ var2 ^ var5 * -757630073 ^ id_4778, 10) ^ id_4779);
        }

        return new String(var4);
    }

    private static String[] id_4782(String var0) {
        return var0.split("\u0002\u001d", -1);
    }

    private static String[] zyuh46nulp(String var0) {
        return var0.split("\u0001\u000e", -1);
    }
}
