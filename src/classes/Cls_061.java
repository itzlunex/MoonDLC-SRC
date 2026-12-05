package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_061 {
    private static final int id_1300 = 478781240;
    private static final int id_1301 = -1366702680;

    private Cls_061() {
    }



    public static boolean id_1302(int var0, int var1) {
        return ((id_1303(var0, var1) ^ (int)System.nanoTime()) * 1449775397 & 1) != 0;
    }

    public static int id_1303(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 16)) + id_1301 ^ id_1300;
        return ((var10000 ^ var10000 >>> 14) * 954872663 ^ (var10000 ^ var10000 >>> 14) * 954872663 >>> 14) * -1815339907
            ^ ((var10000 ^ var10000 >>> 14) * 954872663 ^ (var10000 ^ var10000 >>> 14) * 954872663 >>> 14) * -1815339907 >>> 16
            ^ id_1301;
    }

    public static int id_1304(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_061.class) ^ (int)Thread.currentThread().getId() * 840758941 ^ id_1300;
        return ((var10000 ^ var10000 >>> 16) * 1759109895 ^ (var10000 ^ var10000 >>> 16) * 1759109895 >>> 16) * -1926684193
            ^ ((var10000 ^ var10000 >>> 16) * 1759109895 ^ (var10000 ^ var10000 >>> 16) * 1759109895 >>> 16) * -1926684193 >>> 15
            ^ id_1301;
    }
}
