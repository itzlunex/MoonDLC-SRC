package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_436 {
    private static final int id_7450 = 2065565469;
    private static final int id_7451 = 318912049;

    private Cls_436() {
    }



    public static int id_7452(int var0, int var1) {
        return id_7453(Integer.rotateRight(var0 * 1408230903 ^ var1, 11) + id_7451 ^ id_7450);
    }

    public static boolean id_7454(int var0, int var1) {
        return ((id_7452(var0, var1) ^ (int)System.nanoTime()) * 408381601 & 1) != 0;
    }

    public static int id_7455(int var0) {
        return id_7453(var0 ^ System.identityHashCode(Cls_436.class) ^ (int)Thread.currentThread().getId() * 1816233393 ^ id_7450);
    }

    private static int id_7453(int var0) {
        return (
                ((var0 ^ id_7450 ^ (var0 ^ id_7450) >>> 12) * -656363779 ^ (var0 ^ id_7450 ^ (var0 ^ id_7450) >>> 12) * -656363779 >>> 9) * -2141900183
                    ^ ((var0 ^ id_7450 ^ (var0 ^ id_7450) >>> 12) * -656363779 ^ (var0 ^ id_7450 ^ (var0 ^ id_7450) >>> 12) * -656363779 >>> 9) * -2141900183 >>> 20
            )
            + id_7451;
    }
}
