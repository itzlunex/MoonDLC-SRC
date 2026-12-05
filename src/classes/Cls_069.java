package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_069 {
    private static final int id_1477 = 1692133162;
    private static final int id_1478 = 1757983670;

    private Cls_069() {
    }



    public static int id_1479(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 19) * 283387795 ^ id_1477;
        return ((var10000 ^ var10000 >>> 14) * 1476872289 ^ (var10000 ^ var10000 >>> 14) * 1476872289 >>> 8) * 1115950565
            ^ ((var10000 ^ var10000 >>> 14) * 1476872289 ^ (var10000 ^ var10000 >>> 14) * 1476872289 >>> 8) * 1115950565 >>> 14
            ^ id_1478;
    }

    public static boolean id_1480(int var0, int var1) {
        return ((id_1481(var0, var1) + Thread.currentThread().hashCode()) * 381713021 & 1) != 0;
    }

    public static int id_1481(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 17)) + id_1478 ^ id_1477;
        return ((var10000 ^ var10000 >>> 11) * 1889100883 ^ (var10000 ^ var10000 >>> 11) * 1889100883 >>> 12) * -765032275
            ^ ((var10000 ^ var10000 >>> 11) * 1889100883 ^ (var10000 ^ var10000 >>> 11) * 1889100883 >>> 12) * -765032275 >>> 14
            ^ id_1478;
    }
}
