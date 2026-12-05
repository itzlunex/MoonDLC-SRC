package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_598 {
    private Cls_598() {
    }



    public static int id_8749(int var0) {
        return id_9358(Integer.rotateRight(var0 * -1843701179 - System.identityHashCode(Cls_598.class), 5));
    }

    public static int id_9359(int var0, int var1) {
        return id_9358(Integer.rotateLeft(var0 ^ var1, 6) * 1013560977);
    }

    private static int id_9358(int var0) {
        return ((var0 ^ var0 >>> 8) * -2017209867 ^ (var0 ^ var0 >>> 8) * -2017209867 >>> 19) * 951361321
            ^ ((var0 ^ var0 >>> 8) * -2017209867 ^ (var0 ^ var0 >>> 8) * -2017209867 >>> 19) * 951361321 >>> 12;
    }
}
