package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_758 {
    private static final int id_6597 = -2102877777;
    private static final int id_0676 = 2050123106;

    private Cls_758() {
    }



    public static int id_2421(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ id_6597 ^ (int)System.nanoTime(), 15) * 1841719789;
        return ((var10000 ^ var10000 >>> 17) * 643407537 ^ (var10000 ^ var10000 >>> 17) * 643407537 >>> 14) * -1074181693
            ^ ((var10000 ^ var10000 >>> 17) * 643407537 ^ (var10000 ^ var10000 >>> 17) * 643407537 >>> 14) * -1074181693 >>> 16;
    }

    public static boolean Cls_250(int var0, int var1) {
        return ((id_10928(var0, var1) + Thread.currentThread().hashCode()) * -1299774737 & 1) != 0;
    }

    public static int id_10928(int var0, int var1) {
        return (
                    (var1 - var0 ^ 1999256562 ^ id_0676 ^ (var1 - var0 ^ 1999256562 ^ id_0676) >>> 12) * -1558164083
                        ^ (var1 - var0 ^ 1999256562 ^ id_0676 ^ (var1 - var0 ^ 1999256562 ^ id_0676) >>> 12) * -1558164083 >>> 12
                )
                * 2106354385
            ^ (
                        (var1 - var0 ^ 1999256562 ^ id_0676 ^ (var1 - var0 ^ 1999256562 ^ id_0676) >>> 12) * -1558164083
                            ^ (var1 - var0 ^ 1999256562 ^ id_0676 ^ (var1 - var0 ^ 1999256562 ^ id_0676) >>> 12) * -1558164083 >>> 12
                    )
                    * 2106354385
                >>> 15;
    }
}
