package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_777 {
    private static final int id_11187 = -20655071;
    private static final int id_3228 = 1044039831;

    private Cls_777() {
    }



    public static int id_5579(int var0) {
        int var10000 = (var0 ^ id_11187 ^ Cls_777.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 17) * -2067951287 ^ (var10000 ^ var10000 >>> 17) * -2067951287 >>> 7) * 1398727641
            ^ ((var10000 ^ var10000 >>> 17) * -2067951287 ^ (var10000 ^ var10000 >>> 17) * -2067951287 >>> 7) * 1398727641 >>> 15;
    }

    public static boolean id_11188(int var0, int var1) {
        return ((id_11189(var0, var1) ^ (int)System.nanoTime()) * -1547747377 & 1) != 0;
    }

    public static int id_11189(int var0, int var1) {
        return (
                    (var1 - var0 ^ -905462607 ^ id_3228 ^ (var1 - var0 ^ -905462607 ^ id_3228) >>> 11) * -1593878197
                        ^ (var1 - var0 ^ -905462607 ^ id_3228 ^ (var1 - var0 ^ -905462607 ^ id_3228) >>> 11) * -1593878197 >>> 17
                )
                * -915175125
            ^ (
                        (var1 - var0 ^ -905462607 ^ id_3228 ^ (var1 - var0 ^ -905462607 ^ id_3228) >>> 11) * -1593878197
                            ^ (var1 - var0 ^ -905462607 ^ id_3228 ^ (var1 - var0 ^ -905462607 ^ id_3228) >>> 11) * -1593878197 >>> 17
                    )
                    * -915175125
                >>> 18;
    }
}
