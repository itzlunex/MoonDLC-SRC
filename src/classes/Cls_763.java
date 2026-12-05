package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_763 {
    private Cls_763() {
    }



    public static int id_2974(int var0) {
        return id_2045((var0 ^ Cls_763.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }

    private static int id_2045(int var0) {
        return ((var0 ^ var0 >>> 11) * 353377451 ^ (var0 ^ var0 >>> 11) * 353377451 >>> 12) * -681521431
            ^ ((var0 ^ var0 >>> 11) * 353377451 ^ (var0 ^ var0 >>> 11) * 353377451 >>> 12) * -681521431 >>> 20;
    }

    public static boolean id_10961(int var0, int var1) {
        return ((id_6411(var0, var1) ^ (int)System.nanoTime()) * -1447608611 & 1) != 0;
    }

    public static int id_6411(int var0, int var1) {
        return id_2045(var0 + var1 ^ Integer.rotateLeft(var0, 12));
    }
}
