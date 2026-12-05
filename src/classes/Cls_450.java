package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_450 {
    private static final int id_3164 = -326651032;
    private static final int id_6472 = -648350940;

    private Cls_450() {
    }



    public static int Cls_627(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ id_3164) * -1255362389 - System.identityHashCode(Cls_450.class), 24);
        return ((var10000 ^ var10000 >>> 13) * 51896395 ^ (var10000 ^ var10000 >>> 13) * 51896395 >>> 14) * -658167095
            ^ ((var10000 ^ var10000 >>> 13) * 51896395 ^ (var10000 ^ var10000 >>> 13) * 51896395 >>> 14) * -658167095 >>> 13;
    }

    public static int Cls_075(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 13) * 322449593 ^ id_6472;
        return ((var10000 ^ var10000 >>> 15) * -695423833 ^ (var10000 ^ var10000 >>> 15) * -695423833 >>> 9) * -826725413
            ^ ((var10000 ^ var10000 >>> 15) * -695423833 ^ (var10000 ^ var10000 >>> 15) * -695423833 >>> 9) * -826725413 >>> 12;
    }

    public static boolean id_1832(int var0, int var1) {
        return ((Cls_075(var0, var1) + Thread.currentThread().hashCode()) * -1790026803 & 1) != 0;
    }
}
