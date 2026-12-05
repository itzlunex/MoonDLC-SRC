package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_013 {
    private static final int id_0458 = 781121073;
    private static final int id_0459 = 2138659441;

    private Cls_013() {
    }



    private static int id_0460(int var0) {
        return (
                ((var0 ^ id_0458 ^ (var0 ^ id_0458) >>> 13) * 533338079 ^ (var0 ^ id_0458 ^ (var0 ^ id_0458) >>> 13) * 533338079 >>> 20) * -38168085
                    ^ ((var0 ^ id_0458 ^ (var0 ^ id_0458) >>> 13) * 533338079 ^ (var0 ^ id_0458 ^ (var0 ^ id_0458) >>> 13) * 533338079 >>> 20) * -38168085 >>> 13
            )
            + id_0459;
    }

    public static int id_0054(int var0) {
        return id_0460((var0 ^ Cls_013.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_0458);
    }

    public static boolean id_0461(int var0, int var1) {
        return ((id_0462(var0, var1) ^ (int)System.nanoTime()) * -84216829 & 1) != 0;
    }

    public static int id_0462(int var0, int var1) {
        return id_0460((var0 + var1 ^ Integer.rotateLeft(var0, 13)) + id_0459 ^ id_0458);
    }
}
