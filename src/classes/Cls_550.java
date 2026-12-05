package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_550 {
    private Cls_550() {
    }



    public static int Cls_304(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 6) * 41102119;
        return ((var10000 ^ var10000 >>> 11) * -167225511 ^ (var10000 ^ var10000 >>> 11) * -167225511 >>> 12) * -1436342199
            ^ ((var10000 ^ var10000 >>> 11) * -167225511 ^ (var10000 ^ var10000 >>> 11) * -167225511 >>> 12) * -1436342199 >>> 16;
    }

    public static boolean id_7032(int var0, int var1) {
        return ((id_8971(var0, var1) + Thread.currentThread().hashCode()) * 1880029325 & 1) != 0;
    }

    public static int id_8971(int var0, int var1) {
        return (
                    (var1 - var0 ^ -1274462026 ^ (var1 - var0 ^ -1274462026) >>> 15) * -1026775663
                        ^ (var1 - var0 ^ -1274462026 ^ (var1 - var0 ^ -1274462026) >>> 15) * -1026775663 >>> 16
                )
                * 717009275
            ^ (
                        (var1 - var0 ^ -1274462026 ^ (var1 - var0 ^ -1274462026) >>> 15) * -1026775663
                            ^ (var1 - var0 ^ -1274462026 ^ (var1 - var0 ^ -1274462026) >>> 15) * -1026775663 >>> 16
                    )
                    * 717009275
                >>> 18;
    }
}
