package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_694 {
    private static final int id_6869 = -413683998;
    private static final int id_2084 = -1514168757;

    private Cls_694() {
    }



    public static int id_4293(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 21) * 464774979 ^ id_6869;
        return ((var10000 ^ var10000 >>> 11) * -1966120213 ^ (var10000 ^ var10000 >>> 11) * -1966120213 >>> 12) * 20448283
            ^ ((var10000 ^ var10000 >>> 11) * -1966120213 ^ (var10000 ^ var10000 >>> 11) * -1966120213 >>> 12) * 20448283 >>> 21
            ^ id_2084;
    }

    public static boolean id_10319(int var0, int var1) {
        return ((id_10320(var0, var1) + Thread.currentThread().hashCode()) * 1901330451 & 1) != 0;
    }

    public static int id_10320(int var0, int var1) {
        return (
                    ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869 ^ ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869) >>> 13) * -1995535005
                        ^ ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869 ^ ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869) >>> 13) * -1995535005 >>> 18
                )
                * -1900490223
            ^ (
                        ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869 ^ ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869) >>> 13) * -1995535005
                            ^ ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869 ^ ((var1 - var0 ^ -1104592225) + id_2084 ^ id_6869) >>> 13) * -1995535005 >>> 18
                    )
                    * -1900490223
                >>> 19
            ^ id_2084;
    }
}
