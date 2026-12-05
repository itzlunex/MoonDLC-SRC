package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_198 {
    private static final int id_3938 = 1946932376;
    private static final int id_3939 = -528192715;

    private Cls_198() {
    }



    public static int id_2288(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_198.class) ^ (int)Thread.currentThread().getId() * -556544313 ^ id_3938;
        return ((var10000 ^ var10000 >>> 18) * -1342165455 ^ (var10000 ^ var10000 >>> 18) * -1342165455 >>> 14) * 126093107
            ^ ((var10000 ^ var10000 >>> 18) * -1342165455 ^ (var10000 ^ var10000 >>> 18) * -1342165455 >>> 14) * 126093107 >>> 21
            ^ id_3939;
    }

    public static int id_0322(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 5) * -1146491 + id_3939 ^ id_3938;
        return ((var10000 ^ var10000 >>> 8) * -1357989133 ^ (var10000 ^ var10000 >>> 8) * -1357989133 >>> 9) * 1865492013
            ^ ((var10000 ^ var10000 >>> 8) * -1357989133 ^ (var10000 ^ var10000 >>> 8) * -1357989133 >>> 9) * 1865492013 >>> 22
            ^ id_3939;
    }

    public static boolean id_3940(int var0, int var1) {
        return ((id_0322(var0, var1) ^ (int)System.nanoTime()) * -1927940077 & 1) != 0;
    }
}
