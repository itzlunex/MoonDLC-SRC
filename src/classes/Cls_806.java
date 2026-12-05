package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_806 {
    private Cls_806() {
    }



    public static int id_7176(int var0) {
        int var10000 = (var0 ^ Cls_806.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 12) * 396372739 ^ (var10000 ^ var10000 >>> 12) * 396372739 >>> 11) * -1365328555
            ^ ((var10000 ^ var10000 >>> 12) * 396372739 ^ (var10000 ^ var10000 >>> 12) * 396372739 >>> 11) * -1365328555 >>> 16;
    }

    public static int id_7510(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -1885785257 ^ var1, 12);
        return ((var10000 ^ var10000 >>> 8) * 299902427 ^ (var10000 ^ var10000 >>> 8) * 299902427 >>> 13) * 2133515227
            ^ ((var10000 ^ var10000 >>> 8) * 299902427 ^ (var10000 ^ var10000 >>> 8) * 299902427 >>> 13) * 2133515227 >>> 15;
    }

    public static boolean id_11258(int var0, int var1) {
        return ((id_7510(var0, var1) ^ (int)System.nanoTime()) * -1040786341 & 1) != 0;
    }
}
