package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_477 {
    private Cls_477() {
    }



    public static int id_2534(int var0) {
        return Cls_344(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 8) * 1765142203);
    }

    private static int Cls_344(int var0) {
        return ((var0 ^ var0 >>> 10) * -1697961263 ^ (var0 ^ var0 >>> 10) * -1697961263 >>> 18) * -1017733103
            ^ ((var0 ^ var0 >>> 10) * -1697961263 ^ (var0 ^ var0 >>> 10) * -1697961263 >>> 18) * -1017733103 >>> 22;
    }

    public static int id_8233(int var0, int var1) {
        return Cls_344(var0 + var1 ^ Integer.rotateLeft(var0, 7));
    }

    public static boolean id_5833(int var0, int var1) {
        return ((id_8233(var0, var1) + Thread.currentThread().hashCode()) * -1872545381 & 1) != 0;
    }
}
