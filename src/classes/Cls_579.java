package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_579 {
    private Cls_579() {
    }



    public static int id_6491(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_579.class) ^ (int)Thread.currentThread().getId() * 138878841;
        return ((var10000 ^ var10000 >>> 16) * -1748540835 ^ (var10000 ^ var10000 >>> 16) * -1748540835 >>> 12) * -141458127
            ^ ((var10000 ^ var10000 >>> 16) * -1748540835 ^ (var10000 ^ var10000 >>> 16) * -1748540835 >>> 12) * -141458127 >>> 13;
    }

    public static int Cls_200(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 12) * -2064182213;
        return ((var10000 ^ var10000 >>> 8) * -392298349 ^ (var10000 ^ var10000 >>> 8) * -392298349 >>> 18) * -1236974947
            ^ ((var10000 ^ var10000 >>> 8) * -392298349 ^ (var10000 ^ var10000 >>> 8) * -392298349 >>> 18) * -1236974947 >>> 15;
    }

    public static boolean id_5784(int var0, int var1) {
        return ((Cls_200(var0, var1) ^ (int)System.nanoTime()) * -325034549 & 1) != 0;
    }
}
