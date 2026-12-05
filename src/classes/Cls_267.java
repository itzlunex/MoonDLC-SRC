package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_267 {
    private static final int id_3503 = 1180607440;
    private static final int id_5246 = -2110329183;

    private Cls_267() {
    }



    public static int id_5247(int var0, int var1) {
        return id_5248((var0 + var1 ^ Integer.rotateLeft(var0, 15)) + id_5246 ^ id_3503);
    }

    public static boolean Cls_394(int var0, int var1) {
        return ((id_5247(var0, var1) + Thread.currentThread().hashCode()) * 767256645 & 1) != 0;
    }

    private static int id_5248(int var0) {
        return (
                ((var0 ^ id_3503 ^ (var0 ^ id_3503) >>> 13) * 1349220177 ^ (var0 ^ id_3503 ^ (var0 ^ id_3503) >>> 13) * 1349220177 >>> 15) * -707503297
                    ^ ((var0 ^ id_3503 ^ (var0 ^ id_3503) >>> 13) * 1349220177 ^ (var0 ^ id_3503 ^ (var0 ^ id_3503) >>> 13) * 1349220177 >>> 15) * -707503297 >>> 18
            )
            + id_5246;
    }

    public static int id_0160(int var0) {
        return id_5248(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 8) * -310459257 ^ id_3503);
    }
}
