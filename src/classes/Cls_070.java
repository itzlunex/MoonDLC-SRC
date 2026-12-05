package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_070 {
    private Cls_070() {
    }



    public static int id_1482(int var0) {
        return id_1483(var0 ^ System.identityHashCode(Cls_070.class) ^ (int)Thread.currentThread().getId() * 497805547);
    }

    private static int id_1483(int var0) {
        return ((var0 ^ var0 >>> 8) * -299393679 ^ (var0 ^ var0 >>> 8) * -299393679 >>> 19) * -2028562701
            ^ ((var0 ^ var0 >>> 8) * -299393679 ^ (var0 ^ var0 >>> 8) * -299393679 >>> 19) * -2028562701 >>> 19;
    }

    public static int id_1484(int var0, int var1) {
        return id_1483(var1 ^ Integer.rotateLeft(var0, var1 & 17));
    }

    public static boolean id_1485(int var0, int var1) {
        return ((id_1484(var0, var1) ^ (int)System.nanoTime()) * 1365560969 & 1) != 0;
    }
}
