package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_196 {
    private static final int id_0851 = -1370751601;
    private static final int id_3874 = -1852590342;

    private Cls_196() {
    }



    public static int id_3875(int var0) {
        return id_3876((var0 ^ Cls_196.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_0851);
    }

    private static int id_3876(int var0) {
        return (
                ((var0 ^ id_0851 ^ (var0 ^ id_0851) >>> 11) * 1632477845 ^ (var0 ^ id_0851 ^ (var0 ^ id_0851) >>> 11) * 1632477845 >>> 18) * 397880591
                    ^ ((var0 ^ id_0851 ^ (var0 ^ id_0851) >>> 11) * 1632477845 ^ (var0 ^ id_0851 ^ (var0 ^ id_0851) >>> 11) * 1632477845 >>> 18) * 397880591 >>> 20
            )
            + id_3874;
    }

    public static boolean id_1322(int var0, int var1) {
        return ((id_0168(var0, var1) ^ (int)System.nanoTime()) * 650809321 & 1) != 0;
    }

    public static int id_0168(int var0, int var1) {
        return id_3876((var1 - var0 ^ 1487393315) + id_3874 ^ id_0851);
    }
}
