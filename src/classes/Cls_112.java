package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_112 {
    private Cls_112() {
    }



    public static int id_2289(int var0) {
        int var10000 = (var0 ^ Cls_112.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 13) * -1939326813 ^ (var10000 ^ var10000 >>> 13) * -1939326813 >>> 12) * -399127075
            ^ ((var10000 ^ var10000 >>> 13) * -1939326813 ^ (var10000 ^ var10000 >>> 13) * -1939326813 >>> 12) * -399127075 >>> 21;
    }

    public static boolean id_2290(int var0, int var1) {
        return ((id_2291(var0, var1) ^ (int)System.nanoTime()) * 1022425157 & 1) != 0;
    }

    public static int id_2291(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 14);
        return ((var10000 ^ var10000 >>> 10) * 2006441957 ^ (var10000 ^ var10000 >>> 10) * 2006441957 >>> 9) * -494994611
            ^ ((var10000 ^ var10000 >>> 10) * 2006441957 ^ (var10000 ^ var10000 >>> 10) * 2006441957 >>> 9) * -494994611 >>> 20;
    }
}
