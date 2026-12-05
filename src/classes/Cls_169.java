package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_169 {
    private Cls_169() {
    }



    public static boolean id_3282(int var0, int var1) {
        return ((id_3283(var0, var1) + Thread.currentThread().hashCode()) * 505782689 & 1) != 0;
    }

    public static int id_3284(int var0) {
        return Cls_034(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 6) * 1192355015);
    }

    private static int Cls_034(int var0) {
        return ((var0 ^ var0 >>> 10) * -2121933393 ^ (var0 ^ var0 >>> 10) * -2121933393 >>> 11) * -1653409111
            ^ ((var0 ^ var0 >>> 10) * -2121933393 ^ (var0 ^ var0 >>> 10) * -2121933393 >>> 11) * -1653409111 >>> 12;
    }

    public static int id_3283(int var0, int var1) {
        return Cls_034(var0 + var1 ^ Integer.rotateLeft(var0, 10));
    }
}
