package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_094 {
    private static final int id_1927 = -1705984646;
    private static final int id_1928 = 1578797874;

    private Cls_094() {
    }



    public static int Cls_582(int var0) {
        return id_1929(var0 ^ System.identityHashCode(Cls_094.class) ^ (int)Thread.currentThread().getId() * -597527451 ^ id_1927);
    }

    private static int id_1929(int var0) {
        return (
                ((var0 ^ id_1927 ^ (var0 ^ id_1927) >>> 14) * 2128727983 ^ (var0 ^ id_1927 ^ (var0 ^ id_1927) >>> 14) * 2128727983 >>> 13) * 1178397765
                    ^ ((var0 ^ id_1927 ^ (var0 ^ id_1927) >>> 14) * 2128727983 ^ (var0 ^ id_1927 ^ (var0 ^ id_1927) >>> 14) * 2128727983 >>> 13) * 1178397765 >>> 12
            )
            + id_1928;
    }

    public static boolean id_1930(int var0, int var1) {
        return ((id_1931(var0, var1) ^ (int)System.nanoTime()) * 496191465 & 1) != 0;
    }

    public static int id_1931(int var0, int var1) {
        return id_1929(Integer.rotateRight(var0 * -1586967885 ^ var1, 9) + id_1928 ^ id_1927);
    }
}
