package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_810 {
    private Cls_810() {
    }



    public static int id_2766(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 3);
        return ((var10000 ^ var10000 >>> 9) * -599400715 ^ (var10000 ^ var10000 >>> 9) * -599400715 >>> 18) * 334646305
            ^ ((var10000 ^ var10000 >>> 9) * -599400715 ^ (var10000 ^ var10000 >>> 9) * -599400715 >>> 18) * 334646305 >>> 23;
    }

    public static boolean id_11479(int var0, int var1) {
        return ((id_2766(var0, var1) + Thread.currentThread().hashCode()) * -1914804573 & 1) != 0;
    }

    public static int id_8563(int var0) {
        int var10000 = Integer.rotateRight(var0 * -205660369 - System.identityHashCode(Cls_810.class), 22);
        return ((var10000 ^ var10000 >>> 16) * 50366431 ^ (var10000 ^ var10000 >>> 16) * 50366431 >>> 8) * -173857973
            ^ ((var10000 ^ var10000 >>> 16) * 50366431 ^ (var10000 ^ var10000 >>> 16) * 50366431 >>> 8) * -173857973 >>> 13;
    }
}
