package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_637 {
    private static final int id_0470 = 1143377732;
    private static final int id_9629 = -290378369;

    private Cls_637() {
    }



    public static int Cls_615(int var0, int var1) {
        return id_9630(Integer.rotateRight(var0 * 600942611 ^ var1, 8) + id_9629 ^ id_0470);
    }

    private static int id_9630(int var0) {
        return (
                ((var0 ^ id_0470 ^ (var0 ^ id_0470) >>> 15) * 1257130395 ^ (var0 ^ id_0470 ^ (var0 ^ id_0470) >>> 15) * 1257130395 >>> 14) * -1199598405
                    ^ ((var0 ^ id_0470 ^ (var0 ^ id_0470) >>> 15) * 1257130395 ^ (var0 ^ id_0470 ^ (var0 ^ id_0470) >>> 15) * 1257130395 >>> 14) * -1199598405 >>> 13
            )
            + id_9629;
    }

    public static int id_4857(int var0) {
        return id_9630(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 20) * 1788998493 ^ id_0470);
    }

    public static boolean id_9631(int var0, int var1) {
        return ((Cls_615(var0, var1) + Thread.currentThread().hashCode()) * -1936207469 & 1) != 0;
    }
}
