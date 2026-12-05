package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_463 {
    private static final int id_7924 = 678696311;
    private static final int id_6194 = 1010816297;

    private Cls_463() {
    }



    private static int id_7925(int var0) {
        return (
                ((var0 ^ id_7924 ^ (var0 ^ id_7924) >>> 7) * -1685226459 ^ (var0 ^ id_7924 ^ (var0 ^ id_7924) >>> 7) * -1685226459 >>> 11) * 671639923
                    ^ ((var0 ^ id_7924 ^ (var0 ^ id_7924) >>> 7) * -1685226459 ^ (var0 ^ id_7924 ^ (var0 ^ id_7924) >>> 7) * -1685226459 >>> 11) * 671639923 >>> 23
            )
            + id_6194;
    }

    public static int id_3216(int var0) {
        return id_7925(Integer.rotateRight(var0 * -1159332129 - System.identityHashCode(Cls_463.class), 14) ^ id_7924);
    }

    public static boolean id_3264(int var0, int var1) {
        return ((id_3265(var0, var1) + Thread.currentThread().hashCode()) * 1721179839 & 1) != 0;
    }

    public static int id_3265(int var0, int var1) {
        return id_7925((var1 - var0 ^ 2090285121) + id_6194 ^ id_7924);
    }
}
