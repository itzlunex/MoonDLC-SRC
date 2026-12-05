package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_038 {
    private static final int id_0967 = -1744357309;
    private static final int id_0968 = 929002525;

    private Cls_038() {
    }



    public static boolean id_0969(int var0, int var1) {
        return ((id_0970(var0, var1) ^ (int)System.nanoTime()) * -208534387 & 1) != 0;
    }

    public static int id_0970(int var0, int var1) {
        return id_0971(Integer.rotateRight(var0 * 327026649 ^ var1, 16) + id_0968 ^ id_0967);
    }

    private static int id_0971(int var0) {
        return (
                ((var0 ^ id_0967 ^ (var0 ^ id_0967) >>> 9) * -79854255 ^ (var0 ^ id_0967 ^ (var0 ^ id_0967) >>> 9) * -79854255 >>> 14) * -50592847
                    ^ ((var0 ^ id_0967 ^ (var0 ^ id_0967) >>> 9) * -79854255 ^ (var0 ^ id_0967 ^ (var0 ^ id_0967) >>> 9) * -79854255 >>> 14) * -50592847 >>> 18
            )
            + id_0968;
    }

    public static int id_0972(int var0) {
        return id_0971(var0 ^ System.identityHashCode(Cls_038.class) ^ (int)Thread.currentThread().getId() * -1152447071 ^ id_0967);
    }
}
