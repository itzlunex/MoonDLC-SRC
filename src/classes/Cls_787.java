package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_787 {
    private static final int id_9043 = -1440547076;
    private static final int id_11260 = 527510367;

    private Cls_787() {
    }



    public static int Cls_515(int var0) {
        return id_0441(Integer.rotateRight(var0 * 907923513 - System.identityHashCode(Cls_787.class), 17) ^ id_9043);
    }

    public static boolean id_11261(int var0, int var1) {
        return ((id_4386(var0, var1) + Thread.currentThread().hashCode()) * -34970663 & 1) != 0;
    }

    private static int id_0441(int var0) {
        return (
                ((var0 ^ id_9043 ^ (var0 ^ id_9043) >>> 13) * -1082971497 ^ (var0 ^ id_9043 ^ (var0 ^ id_9043) >>> 13) * -1082971497 >>> 13) * 1966974913
                    ^ ((var0 ^ id_9043 ^ (var0 ^ id_9043) >>> 13) * -1082971497 ^ (var0 ^ id_9043 ^ (var0 ^ id_9043) >>> 13) * -1082971497 >>> 13) * 1966974913 >>> 20
            )
            + id_11260;
    }

    public static int id_4386(int var0, int var1) {
        return id_0441(Integer.rotateLeft(var0 ^ var1, 18) * -1117460601 + id_11260 ^ id_9043);
    }
}
