package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_078 {
    private static final int id_1547 = -293828049;
    private static final int id_1548 = 986017178;

    private Cls_078() {
    }



    public static boolean id_1549(int var0, int var1) {
        return ((id_1550(var0, var1) ^ (int)System.nanoTime()) * 1976909961 & 1) != 0;
    }

    public static int id_1550(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 1120686001 ^ var1, 12) ^ id_1548;
        return ((var10000 ^ var10000 >>> 16) * 1764386157 ^ (var10000 ^ var10000 >>> 16) * 1764386157 >>> 9) * 1556411309
            ^ ((var10000 ^ var10000 >>> 16) * 1764386157 ^ (var10000 ^ var10000 >>> 16) * 1764386157 >>> 9) * 1556411309 >>> 22;
    }

    public static int id_1551(int var0) {
        int var10000 = var0 ^ id_1547 ^ System.identityHashCode(Cls_078.class) ^ (int)Thread.currentThread().getId() * -957136595;
        return ((var10000 ^ var10000 >>> 15) * 1342590015 ^ (var10000 ^ var10000 >>> 15) * 1342590015 >>> 7) * -1042161515
            ^ ((var10000 ^ var10000 >>> 15) * 1342590015 ^ (var10000 ^ var10000 >>> 15) * 1342590015 >>> 7) * -1042161515 >>> 15;
    }
}
