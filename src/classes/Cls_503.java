package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_503 {
    private Cls_503() {
    }



    public static int id_3527(int var0) {
        return id_8432(Integer.rotateRight(var0 * 1737409981 - System.identityHashCode(Cls_503.class), 12));
    }

    public static boolean id_8433(int var0, int var1) {
        return ((id_8434(var0, var1) + Thread.currentThread().hashCode()) * 1243552359 & 1) != 0;
    }

    public static int id_8434(int var0, int var1) {
        return id_8432(var1 - var0 ^ 1891585658);
    }

    private static int id_8432(int var0) {
        return ((var0 ^ var0 >>> 16) * -1890514789 ^ (var0 ^ var0 >>> 16) * -1890514789 >>> 11) * -714350951
            ^ ((var0 ^ var0 >>> 16) * -1890514789 ^ (var0 ^ var0 >>> 16) * -1890514789 >>> 11) * -714350951 >>> 13;
    }
}
