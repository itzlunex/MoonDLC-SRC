package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_564 {
    private Cls_564() {
    }



    public static boolean id_9075(int var0, int var1) {
        return ((id_7541(var0, var1) ^ (int)System.nanoTime()) * 29030031 & 1) != 0;
    }

    public static int id_5681(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_564.class) ^ (int)Thread.currentThread().getId() * 812921615;
        return ((var10000 ^ var10000 >>> 18) * 1590362697 ^ (var10000 ^ var10000 >>> 18) * 1590362697 >>> 14) * 326239309
            ^ ((var10000 ^ var10000 >>> 18) * 1590362697 ^ (var10000 ^ var10000 >>> 18) * 1590362697 >>> 14) * 326239309 >>> 16;
    }

    public static int id_7541(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 7);
        return ((var10000 ^ var10000 >>> 13) * -1798809619 ^ (var10000 ^ var10000 >>> 13) * -1798809619 >>> 13) * 71120023
            ^ ((var10000 ^ var10000 >>> 13) * -1798809619 ^ (var10000 ^ var10000 >>> 13) * -1798809619 >>> 13) * 71120023 >>> 17;
    }
}
