package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_273 {
    private Cls_273() {
    }



    public static int id_5318(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_273.class) ^ (int)Thread.currentThread().getId() * 1958896531;
        return ((var10000 ^ var10000 >>> 18) * -268555947 ^ (var10000 ^ var10000 >>> 18) * -268555947 >>> 8) * -1874585591
            ^ ((var10000 ^ var10000 >>> 18) * -268555947 ^ (var10000 ^ var10000 >>> 18) * -268555947 >>> 8) * -1874585591 >>> 18;
    }

    public static int id_5319(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 3);
        return ((var10000 ^ var10000 >>> 10) * 1786230847 ^ (var10000 ^ var10000 >>> 10) * 1786230847 >>> 13) * 483894513
            ^ ((var10000 ^ var10000 >>> 10) * 1786230847 ^ (var10000 ^ var10000 >>> 10) * 1786230847 >>> 13) * 483894513 >>> 17;
    }

    public static boolean id_5320(int var0, int var1) {
        return ((id_5319(var0, var1) ^ (int)System.nanoTime()) * -651405743 & 1) != 0;
    }
}
