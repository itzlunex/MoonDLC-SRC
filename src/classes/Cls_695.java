package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_695 {
    private static final int id_2107 = 2109609850;
    private static final int id_10321 = 1667439138;

    private Cls_695() {
    }



    public static int id_2809(int var0) {
        return id_10322(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 18) * 1616180863 ^ id_2107);
    }

    public static int id_10323(int var0, int var1) {
        return id_10322((var0 + var1 ^ Integer.rotateLeft(var0, 15)) + id_10321 ^ id_2107);
    }

    private static int id_10322(int var0) {
        return (
                ((var0 ^ id_2107 ^ (var0 ^ id_2107) >>> 7) * -621018649 ^ (var0 ^ id_2107 ^ (var0 ^ id_2107) >>> 7) * -621018649 >>> 15) * -2072624511
                    ^ ((var0 ^ id_2107 ^ (var0 ^ id_2107) >>> 7) * -621018649 ^ (var0 ^ id_2107 ^ (var0 ^ id_2107) >>> 7) * -621018649 >>> 15) * -2072624511 >>> 23
            )
            + id_10321;
    }
}
