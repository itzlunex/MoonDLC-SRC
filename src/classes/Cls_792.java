package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_792 {
    private static final int Cls_200 = -57000009;
    private static final int id_5449 = -1146368378;

    private Cls_792() {
    }



    public static int id_8690(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ Cls_200 ^ (int)System.nanoTime(), 14) * 849243187;
        return ((var10000 ^ var10000 >>> 14) * -1614398665 ^ (var10000 ^ var10000 >>> 14) * -1614398665 >>> 13) * 1354493897
            ^ ((var10000 ^ var10000 >>> 14) * -1614398665 ^ (var10000 ^ var10000 >>> 14) * -1614398665 >>> 13) * 1354493897 >>> 20;
    }

    public static boolean id_11268(int var0, int var1) {
        return ((id_1910(var0, var1) + Thread.currentThread().hashCode()) * -2115046941 & 1) != 0;
    }

    public static int id_1910(int var0, int var1) {
        return (
                    (var1 - var0 ^ 1814822681 ^ id_5449 ^ (var1 - var0 ^ 1814822681 ^ id_5449) >>> 17) * 2042110307
                        ^ (var1 - var0 ^ 1814822681 ^ id_5449 ^ (var1 - var0 ^ 1814822681 ^ id_5449) >>> 17) * 2042110307 >>> 13
                )
                * -526851227
            ^ (
                        (var1 - var0 ^ 1814822681 ^ id_5449 ^ (var1 - var0 ^ 1814822681 ^ id_5449) >>> 17) * 2042110307
                            ^ (var1 - var0 ^ 1814822681 ^ id_5449 ^ (var1 - var0 ^ 1814822681 ^ id_5449) >>> 17) * 2042110307 >>> 13
                    )
                    * -526851227
                >>> 17;
    }
}
