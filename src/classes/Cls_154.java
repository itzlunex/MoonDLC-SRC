package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_154 {
    private static final int id_2956 = -1894089416;
    private static final int id_2957 = -344803890;

    private Cls_154() {
    }



    public static int id_2958(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 16) * -731376451 ^ id_2956;
        return ((var10000 ^ var10000 >>> 14) * -1660885283 ^ (var10000 ^ var10000 >>> 14) * -1660885283 >>> 16) * -869229771
            ^ ((var10000 ^ var10000 >>> 14) * -1660885283 ^ (var10000 ^ var10000 >>> 14) * -1660885283 >>> 16) * -869229771 >>> 14
            ^ id_2957;
    }

    public static int id_2959(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -699986465 ^ var1, 18) + id_2957 ^ id_2956;
        return ((var10000 ^ var10000 >>> 12) * -1994149519 ^ (var10000 ^ var10000 >>> 12) * -1994149519 >>> 11) * 1937646987
            ^ ((var10000 ^ var10000 >>> 12) * -1994149519 ^ (var10000 ^ var10000 >>> 12) * -1994149519 >>> 11) * 1937646987 >>> 23
            ^ id_2957;
    }

    public static boolean id_2960(int var0, int var1) {
        return ((id_2959(var0, var1) + Thread.currentThread().hashCode()) * -1668105235 & 1) != 0;
    }
}
