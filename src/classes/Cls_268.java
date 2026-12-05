package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_268 {
    private static final int id_5249 = -1241220856;
    private static final int id_4031 = 1395610719;

    private Cls_268() {
    }



    public static boolean id_5250(int var0, int var1) {
        return ((id_3351(var0, var1) + Thread.currentThread().hashCode()) * -576435227 & 1) != 0;
    }

    public static int id_3097(int var0) {
        int var10000 = Integer.rotateRight(var0 * 1403516195 - System.identityHashCode(Cls_268.class), 5) ^ id_5249;
        return ((var10000 ^ var10000 >>> 12) * 687368311 ^ (var10000 ^ var10000 >>> 12) * 687368311 >>> 12) * 1892369329
            ^ ((var10000 ^ var10000 >>> 12) * 687368311 ^ (var10000 ^ var10000 >>> 12) * 687368311 >>> 12) * 1892369329 >>> 16
            ^ id_4031;
    }

    public static int id_3351(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 5) * -442516641 + id_4031 ^ id_5249;
        return ((var10000 ^ var10000 >>> 9) * 499441795 ^ (var10000 ^ var10000 >>> 9) * 499441795 >>> 10) * 1401500041
            ^ ((var10000 ^ var10000 >>> 9) * 499441795 ^ (var10000 ^ var10000 >>> 9) * 499441795 >>> 10) * 1401500041 >>> 19
            ^ id_4031;
    }
}
