package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_555 {
    private static final int id_8973 = 1238934320;
    private static final int id_1335 = 1419481321;

    private Cls_555() {
    }



    public static int id_0294(int var0) {
        return id_8974((var0 ^ id_8973 ^ Cls_555.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }

    public static boolean id_3669(int var0, int var1) {
        return ((id_8975(var0, var1) ^ (int)System.nanoTime()) * -925580819 & 1) != 0;
    }

    private static int id_8974(int var0) {
        return (
                ((var0 ^ id_8973 ^ (var0 ^ id_8973) >>> 7) * 1043868967 ^ (var0 ^ id_8973 ^ (var0 ^ id_8973) >>> 7) * 1043868967 >>> 17) * -2104724177
                    ^ ((var0 ^ id_8973 ^ (var0 ^ id_8973) >>> 7) * 1043868967 ^ (var0 ^ id_8973 ^ (var0 ^ id_8973) >>> 7) * 1043868967 >>> 17) * -2104724177 >>> 19
            )
            + id_1335;
    }

    public static int id_8975(int var0, int var1) {
        return id_8974(Integer.rotateRight(var0 * -249433697 ^ var1, 16) ^ id_1335);
    }
}
