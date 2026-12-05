package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_818 {
    private static final int id_11601 = 1888713362;
    private static final int id_10125 = 382392475;

    private Cls_818() {
    }



    public static int id_7443(int var0) {
        int var10000 = (var0 ^ Cls_818.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_11601;
        return ((var10000 ^ var10000 >>> 17) * 275463571 ^ (var10000 ^ var10000 >>> 17) * 275463571 >>> 13) * 1234860665
            ^ ((var10000 ^ var10000 >>> 17) * 275463571 ^ (var10000 ^ var10000 >>> 17) * 275463571 >>> 13) * 1234860665 >>> 19
            ^ id_10125;
    }

    public static boolean id_11602(int var0, int var1) {
        return ((id_11603(var0, var1) ^ (int)System.nanoTime()) * 1094420459 & 1) != 0;
    }

    public static int id_11603(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 6) * -1293457123 + id_10125 ^ id_11601;
        return ((var10000 ^ var10000 >>> 17) * -112878819 ^ (var10000 ^ var10000 >>> 17) * -112878819 >>> 11) * -883920635
            ^ ((var10000 ^ var10000 >>> 17) * -112878819 ^ (var10000 ^ var10000 >>> 17) * -112878819 >>> 11) * -883920635 >>> 17
            ^ id_10125;
    }
}
