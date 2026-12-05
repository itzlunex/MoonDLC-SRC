package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_088 {
    private static final int id_1800 = -1037350848;
    private static final int Cls_796 = 769892364;

    private Cls_088() {
    }



    public static boolean id_1801(int var0, int var1) {
        return ((id_1802(var0, var1) + Thread.currentThread().hashCode()) * -1583680501 & 1) != 0;
    }

    public static int id_1802(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 5) * -1591846667 + Cls_796 ^ id_1800;
        return ((var10000 ^ var10000 >>> 13) * -1144283775 ^ (var10000 ^ var10000 >>> 13) * -1144283775 >>> 13) * -573068789
            ^ ((var10000 ^ var10000 >>> 13) * -1144283775 ^ (var10000 ^ var10000 >>> 13) * -1144283775 >>> 13) * -573068789 >>> 18
            ^ Cls_796;
    }

    public static int id_1803(int var0) {
        int var10000 = Integer.rotateRight(var0 * -2060249913 - System.identityHashCode(Cls_088.class), 16) ^ id_1800;
        return ((var10000 ^ var10000 >>> 18) * 1334577097 ^ (var10000 ^ var10000 >>> 18) * 1334577097 >>> 12) * -1932236149
            ^ ((var10000 ^ var10000 >>> 18) * 1334577097 ^ (var10000 ^ var10000 >>> 18) * 1334577097 >>> 12) * -1932236149 >>> 18
            ^ Cls_796;
    }
}
