package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_045 {
    private static final int id_1008 = 1439503266;
    private static final int id_1009 = 1945492462;

    private Cls_045() {
    }



    public static boolean Cls_317(int var0, int var1) {
        return ((id_1010(var0, var1) + Thread.currentThread().hashCode()) * -512617101 & 1) != 0;
    }

    public static int id_1010(int var0, int var1) {
        return id_1011(Integer.rotateRight(var0 * 556530013 ^ var1, 17) + id_1009 ^ id_1008);
    }

    public static int id_1012(int var0) {
        return id_1011(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 6) * -2086929553 ^ id_1008);
    }

    private static int id_1011(int var0) {
        return (
                ((var0 ^ id_1008 ^ (var0 ^ id_1008) >>> 8) * 162430115 ^ (var0 ^ id_1008 ^ (var0 ^ id_1008) >>> 8) * 162430115 >>> 17) * 1561506693
                    ^ ((var0 ^ id_1008 ^ (var0 ^ id_1008) >>> 8) * 162430115 ^ (var0 ^ id_1008 ^ (var0 ^ id_1008) >>> 8) * 162430115 >>> 17) * 1561506693 >>> 15
            )
            + id_1009;
    }
}
