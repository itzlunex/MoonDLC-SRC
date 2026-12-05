package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_378 {
    private static final int id_6469 = 128976272;
    private static final int id_6470 = 304464109;

    private Cls_378() {
    }



    public static int id_6471(int var0) {
        return id_1093(var0 ^ System.identityHashCode(Cls_378.class) ^ (int)Thread.currentThread().getId() * -405600635 ^ id_6469);
    }

    public static int id_1047(int var0, int var1) {
        return id_1093(Integer.rotateRight(var0 * 382095803 ^ var1, 8) + id_6470 ^ id_6469);
    }

    private static int id_1093(int var0) {
        return (
                ((var0 ^ id_6469 ^ (var0 ^ id_6469) >>> 12) * -1421554449 ^ (var0 ^ id_6469 ^ (var0 ^ id_6469) >>> 12) * -1421554449 >>> 18) * 2001665087
                    ^ ((var0 ^ id_6469 ^ (var0 ^ id_6469) >>> 12) * -1421554449 ^ (var0 ^ id_6469 ^ (var0 ^ id_6469) >>> 12) * -1421554449 >>> 18) * 2001665087 >>> 20
            )
            + id_6470;
    }

    public static boolean id_6472(int var0, int var1) {
        return ((id_1047(var0, var1) ^ (int)System.nanoTime()) * -882681197 & 1) != 0;
    }
}
