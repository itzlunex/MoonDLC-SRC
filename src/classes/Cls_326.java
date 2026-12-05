package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_326 {
    private static final int id_5179 = -31968280;
    private static final int id_5875 = 1930332642;

    private Cls_326() {
    }



    public static int id_5876(int var0) {
        int var10000 = Integer.rotateRight(var0 * 2071783601 - System.identityHashCode(Cls_326.class), 7) ^ id_5179;
        return ((var10000 ^ var10000 >>> 12) * -1804030633 ^ (var10000 ^ var10000 >>> 12) * -1804030633 >>> 16) * 1443298829
            ^ ((var10000 ^ var10000 >>> 12) * -1804030633 ^ (var10000 ^ var10000 >>> 12) * -1804030633 >>> 16) * 1443298829 >>> 14
            ^ id_5875;
    }

    public static boolean id_5877(int var0, int var1) {
        return ((id_5878(var0, var1) + Thread.currentThread().hashCode()) * -182471389 & 1) != 0;
    }

    public static int id_5878(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 9) * -388563161 + id_5875 ^ id_5179;
        return ((var10000 ^ var10000 >>> 15) * -430151899 ^ (var10000 ^ var10000 >>> 15) * -430151899 >>> 14) * -344398353
            ^ ((var10000 ^ var10000 >>> 15) * -430151899 ^ (var10000 ^ var10000 >>> 15) * -430151899 >>> 14) * -344398353 >>> 12
            ^ id_5875;
    }
}
