package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_355 {
    private static final int id_6256 = -1913990904;
    private static final int id_6257 = -182426289;

    private Cls_355() {
    }



    public static int id_5851(int var0, int var1) {
        return (
                    ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256 ^ ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256) >>> 13) * -1204422571
                        ^ ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256 ^ ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256) >>> 13) * -1204422571 >>> 15
                )
                * 140816087
            ^ (
                        ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256 ^ ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256) >>> 13) * -1204422571
                            ^ ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256 ^ ((var1 - var0 ^ -1939691493) + id_6257 ^ id_6256) >>> 13) * -1204422571 >>> 15
                    )
                    * 140816087
                >>> 15
            ^ id_6257;
    }

    public static boolean id_2515(int var0, int var1) {
        return ((id_5851(var0, var1) + Thread.currentThread().hashCode()) * -208082815 & 1) != 0;
    }

    public static int id_6258(int var0) {
        int var10000 = Integer.rotateRight(var0 * 962549847 - System.identityHashCode(Cls_355.class), 14) ^ id_6256;
        return ((var10000 ^ var10000 >>> 12) * 624797513 ^ (var10000 ^ var10000 >>> 12) * 624797513 >>> 11) * 978061165
            ^ ((var10000 ^ var10000 >>> 12) * 624797513 ^ (var10000 ^ var10000 >>> 12) * 624797513 >>> 11) * 978061165 >>> 15
            ^ id_6257;
    }
}
