package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_091 {
    private static final int id_1915 = -1728226782;
    private static final int id_1916 = 954392581;

    private Cls_091() {
    }



    public static boolean id_1917(int var0, int var1) {
        return ((id_1918(var0, var1) ^ (int)System.nanoTime()) * -1561972239 & 1) != 0;
    }

    public static int id_1918(int var0, int var1) {
        return (
                    (var1 - var0 ^ 1744285907 ^ id_1916 ^ (var1 - var0 ^ 1744285907 ^ id_1916) >>> 16) * 1968492475
                        ^ (var1 - var0 ^ 1744285907 ^ id_1916 ^ (var1 - var0 ^ 1744285907 ^ id_1916) >>> 16) * 1968492475 >>> 15
                )
                * 1504722889
            ^ (
                        (var1 - var0 ^ 1744285907 ^ id_1916 ^ (var1 - var0 ^ 1744285907 ^ id_1916) >>> 16) * 1968492475
                            ^ (var1 - var0 ^ 1744285907 ^ id_1916 ^ (var1 - var0 ^ 1744285907 ^ id_1916) >>> 16) * 1968492475 >>> 15
                    )
                    * 1504722889
                >>> 22;
    }

    public static int id_1919(int var0) {
        int var10000 = (var0 ^ id_1915 ^ Cls_091.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 11) * 1706098065 ^ (var10000 ^ var10000 >>> 11) * 1706098065 >>> 11) * -198477989
            ^ ((var10000 ^ var10000 >>> 11) * 1706098065 ^ (var10000 ^ var10000 >>> 11) * 1706098065 >>> 11) * -198477989 >>> 20;
    }
}
