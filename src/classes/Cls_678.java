package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_678 {
    private static final int id_10166 = -1751230838;
    private static final int id_2473 = 1956575610;

    private Cls_678() {
    }



    public static int id_1446(int var0) {
        return id_10167(Integer.rotateLeft(var0 ^ id_10166 ^ (int)System.nanoTime(), 8) * 500726471);
    }

    public static boolean id_6857(int var0, int var1) {
        return ((Cls_664(var0, var1) + Thread.currentThread().hashCode()) * 2064426965 & 1) != 0;
    }

    public static int Cls_664(int var0, int var1) {
        return id_10167(Integer.rotateLeft(var0 ^ var1, 19) * -433298659 ^ id_2473);
    }

    private static int id_10167(int var0) {
        return (
                ((var0 ^ id_10166 ^ (var0 ^ id_10166) >>> 10) * 1451750499 ^ (var0 ^ id_10166 ^ (var0 ^ id_10166) >>> 10) * 1451750499 >>> 20) * 487811147
                    ^ ((var0 ^ id_10166 ^ (var0 ^ id_10166) >>> 10) * 1451750499 ^ (var0 ^ id_10166 ^ (var0 ^ id_10166) >>> 10) * 1451750499 >>> 20) * 487811147 >>> 20
            )
            + id_2473;
    }
}
