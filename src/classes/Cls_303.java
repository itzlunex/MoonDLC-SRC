package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_303 {
    private static final int id_5620 = -729601396;
    private static final int id_5621 = 71812755;

    private Cls_303() {
    }



    public static boolean id_1247(int var0, int var1) {
        return ((id_1092(var0, var1) ^ (int)System.nanoTime()) * -131217871 & 1) != 0;
    }

    public static int id_1092(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 7) ^ id_5621;
        return ((var10000 ^ var10000 >>> 10) * 1200959747 ^ (var10000 ^ var10000 >>> 10) * 1200959747 >>> 16) * 467655623
            ^ ((var10000 ^ var10000 >>> 10) * 1200959747 ^ (var10000 ^ var10000 >>> 10) * 1200959747 >>> 16) * 467655623 >>> 19;
    }

    public static int id_5622(int var0) {
        int var10000 = var0 ^ id_5620 ^ System.identityHashCode(Cls_303.class) ^ (int)Thread.currentThread().getId() * 770483935;
        return ((var10000 ^ var10000 >>> 16) * -392389371 ^ (var10000 ^ var10000 >>> 16) * -392389371 >>> 11) * -1756600045
            ^ ((var10000 ^ var10000 >>> 16) * -392389371 ^ (var10000 ^ var10000 >>> 16) * -392389371 >>> 11) * -1756600045 >>> 21;
    }
}
