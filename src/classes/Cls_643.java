package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_643 {
    private Cls_643() {
    }



    public static boolean id_8824(int var0, int var1) {
        return ((id_9753(var0, var1) + Thread.currentThread().hashCode()) * 1692739405 & 1) != 0;
    }

    public static int id_9753(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 22);
        return ((var10000 ^ var10000 >>> 10) * -1352932413 ^ (var10000 ^ var10000 >>> 10) * -1352932413 >>> 15) * -20391041
            ^ ((var10000 ^ var10000 >>> 10) * -1352932413 ^ (var10000 ^ var10000 >>> 10) * -1352932413 >>> 15) * -20391041 >>> 23;
    }

    public static int id_9754(int var0) {
        int var10000 = Integer.rotateRight(var0 * 1685517507 - System.identityHashCode(Cls_643.class), 12);
        return ((var10000 ^ var10000 >>> 18) * -133864413 ^ (var10000 ^ var10000 >>> 18) * -133864413 >>> 11) * 1770107141
            ^ ((var10000 ^ var10000 >>> 18) * -133864413 ^ (var10000 ^ var10000 >>> 18) * -133864413 >>> 11) * 1770107141 >>> 13;
    }
}
