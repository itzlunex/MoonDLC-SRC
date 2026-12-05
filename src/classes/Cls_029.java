package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_029 {
    private Cls_029() {
    }



    private static int id_0882(int var0) {
        return ((var0 ^ var0 >>> 8) * 581948567 ^ (var0 ^ var0 >>> 8) * 581948567 >>> 9) * -895555347
            ^ ((var0 ^ var0 >>> 8) * 581948567 ^ (var0 ^ var0 >>> 8) * 581948567 >>> 9) * -895555347 >>> 20;
    }

    public static int id_0883(int var0, int var1) {
        return id_0882(var0 + var1 ^ Integer.rotateLeft(var0, 3));
    }

    public static boolean id_0884(int var0, int var1) {
        return ((id_0883(var0, var1) ^ (int)System.nanoTime()) * 1470973161 & 1) != 0;
    }

    public static int id_0885(int var0) {
        return id_0882((var0 ^ Cls_029.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }
}
