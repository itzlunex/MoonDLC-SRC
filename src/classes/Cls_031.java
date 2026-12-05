package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_031 {
    private static final int id_0899 = -1074181947;
    private static final int Cls_591 = -625223760;

    private Cls_031() {
    }



    public static int id_0900(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ id_0899 ^ (int)System.nanoTime(), 9) * 924167989;
        return ((var10000 ^ var10000 >>> 12) * -45159145 ^ (var10000 ^ var10000 >>> 12) * -45159145 >>> 7) * 35113073
            ^ ((var10000 ^ var10000 >>> 12) * -45159145 ^ (var10000 ^ var10000 >>> 12) * -45159145 >>> 7) * 35113073 >>> 16;
    }

    public static boolean id_0901(int var0, int var1) {
        return ((id_0902(var0, var1) + Thread.currentThread().hashCode()) * 461111941 & 1) != 0;
    }

    public static int id_0902(int var0, int var1) {
        return (
                    (var1 - var0 ^ -795304751 ^ Cls_591 ^ (var1 - var0 ^ -795304751 ^ Cls_591) >>> 8) * 977985051
                        ^ (var1 - var0 ^ -795304751 ^ Cls_591 ^ (var1 - var0 ^ -795304751 ^ Cls_591) >>> 8) * 977985051 >>> 12
                )
                * 1273099731
            ^ (
                        (var1 - var0 ^ -795304751 ^ Cls_591 ^ (var1 - var0 ^ -795304751 ^ Cls_591) >>> 8) * 977985051
                            ^ (var1 - var0 ^ -795304751 ^ Cls_591 ^ (var1 - var0 ^ -795304751 ^ Cls_591) >>> 8) * 977985051 >>> 12
                    )
                    * 1273099731
                >>> 13;
    }
}
