package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_829 {
    private static final int id_4437 = 745671093;
    private static final int id_11624 = 600705043;

    private Cls_829() {
    }



    public static int id_9023(int var0, int var1) {
        return id_11625((var1 ^ Integer.rotateLeft(var0, var1 & 13)) + id_11624 ^ id_4437);
    }

    private static int id_11625(int var0) {
        return (
                ((var0 ^ id_4437 ^ (var0 ^ id_4437) >>> 12) * 319099609 ^ (var0 ^ id_4437 ^ (var0 ^ id_4437) >>> 12) * 319099609 >>> 17) * -1029822823
                    ^ ((var0 ^ id_4437 ^ (var0 ^ id_4437) >>> 12) * 319099609 ^ (var0 ^ id_4437 ^ (var0 ^ id_4437) >>> 12) * 319099609 >>> 17) * -1029822823 >>> 12
            )
            + id_11624;
    }

    public static int id_2363(int var0) {
        return id_11625(var0 ^ System.identityHashCode(Cls_829.class) ^ (int)Thread.currentThread().getId() * -785407103 ^ id_4437);
    }

    public static boolean id_8794(int var0, int var1) {
        return ((id_9023(var0, var1) ^ (int)System.nanoTime()) * 1513738805 & 1) != 0;
    }
}
