package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_162 {
    private static final int id_3141 = 1104911871;
    private static final int Cls_230 = 993759067;

    private Cls_162() {
    }



    public static boolean id_3142(int var0, int var1) {
        return ((id_3143(var0, var1) ^ (int)System.nanoTime()) * 1282286697 & 1) != 0;
    }

    public static int id_3143(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 11) * -1155292481 + Cls_230 ^ id_3141;
        return ((var10000 ^ var10000 >>> 12) * 1803987471 ^ (var10000 ^ var10000 >>> 12) * 1803987471 >>> 15) * 144277923
            ^ ((var10000 ^ var10000 >>> 12) * 1803987471 ^ (var10000 ^ var10000 >>> 12) * 1803987471 >>> 15) * 144277923 >>> 20
            ^ Cls_230;
    }

    public static int id_0605(int var0) {
        int var10000 = (var0 ^ Cls_162.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_3141;
        return ((var10000 ^ var10000 >>> 17) * -2048333595 ^ (var10000 ^ var10000 >>> 17) * -2048333595 >>> 14) * 431845655
            ^ ((var10000 ^ var10000 >>> 17) * -2048333595 ^ (var10000 ^ var10000 >>> 17) * -2048333595 >>> 14) * 431845655 >>> 22
            ^ Cls_230;
    }
}
