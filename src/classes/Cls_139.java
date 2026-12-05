package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_139 {
    private static final int id_2766 = 1696584711;
    private static final int id_2767 = -239918004;

    private Cls_139() {
    }



    private static int id_2768(int var0) {
        return (
                ((var0 ^ id_2766 ^ (var0 ^ id_2766) >>> 9) * 61582155 ^ (var0 ^ id_2766 ^ (var0 ^ id_2766) >>> 9) * 61582155 >>> 16) * -2035515551
                    ^ ((var0 ^ id_2766 ^ (var0 ^ id_2766) >>> 9) * 61582155 ^ (var0 ^ id_2766 ^ (var0 ^ id_2766) >>> 9) * 61582155 >>> 16) * -2035515551 >>> 16
            )
            + id_2767;
    }

    public static int id_2769(int var0) {
        return id_2768((var0 ^ id_2766 ^ Cls_139.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }

    public static boolean id_2770(int var0, int var1) {
        return ((id_2771(var0, var1) ^ (int)System.nanoTime()) * -120366457 & 1) != 0;
    }

    public static int id_2771(int var0, int var1) {
        return id_2768(var1 ^ Integer.rotateLeft(var0, var1 & 11) ^ id_2767);
    }
}
