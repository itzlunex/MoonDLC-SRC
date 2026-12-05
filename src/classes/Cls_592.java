package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_592 {
    private static final int Cls_280 = 1924631281;
    private static final int id_1699 = -418035522;

    private Cls_592() {
    }



    public static int id_9345(int var0, int var1) {
        return id_9346((var1 - var0 ^ 2121166521) + id_1699 ^ Cls_280);
    }

    public static boolean id_7486(int var0, int var1) {
        return ((id_9345(var0, var1) ^ (int)System.nanoTime()) * 1704998471 & 1) != 0;
    }

    public static int id_2670(int var0) {
        return id_9346((var0 ^ Cls_592.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ Cls_280);
    }

    private static int id_9346(int var0) {
        return (
                ((var0 ^ Cls_280 ^ (var0 ^ Cls_280) >>> 8) * -1316777321 ^ (var0 ^ Cls_280 ^ (var0 ^ Cls_280) >>> 8) * -1316777321 >>> 9) * 89564357
                    ^ ((var0 ^ Cls_280 ^ (var0 ^ Cls_280) >>> 8) * -1316777321 ^ (var0 ^ Cls_280 ^ (var0 ^ Cls_280) >>> 8) * -1316777321 >>> 9) * 89564357 >>> 22
            )
            + id_1699;
    }
}
