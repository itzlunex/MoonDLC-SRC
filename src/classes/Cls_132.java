package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_132 {
    private static final int id_2680 = 1846618174;
    private static final int id_1153 = -1789079208;

    private Cls_132() {
    }



    public static int id_2681(int var0, int var1) {
        return id_2682(var1 ^ Integer.rotateLeft(var0, var1 & 15) ^ id_1153);
    }

    public static int id_2683(int var0) {
        return id_2682(Integer.rotateLeft(var0 ^ id_2680 ^ (int)System.nanoTime(), 7) * -1619861651);
    }

    private static int id_2682(int var0) {
        return (
                ((var0 ^ id_2680 ^ (var0 ^ id_2680) >>> 10) * -1500400919 ^ (var0 ^ id_2680 ^ (var0 ^ id_2680) >>> 10) * -1500400919 >>> 10) * -936396193
                    ^ ((var0 ^ id_2680 ^ (var0 ^ id_2680) >>> 10) * -1500400919 ^ (var0 ^ id_2680 ^ (var0 ^ id_2680) >>> 10) * -1500400919 >>> 10) * -936396193 >>> 20
            )
            + id_1153;
    }

    public static boolean id_2684(int var0, int var1) {
        return ((id_2681(var0, var1) + Thread.currentThread().hashCode()) * -1157311223 & 1) != 0;
    }
}
