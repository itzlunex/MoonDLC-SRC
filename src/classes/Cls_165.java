package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_165 {
    private Cls_165() {
    }



    public static boolean id_3156(int var0, int var1) {
        return ((id_3157(var0, var1) + Thread.currentThread().hashCode()) * 735729443 & 1) != 0;
    }

    public static int id_3157(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 583423917 ^ var1, 5);
        return ((var10000 ^ var10000 >>> 11) * 37645615 ^ (var10000 ^ var10000 >>> 11) * 37645615 >>> 16) * -1724359503
            ^ ((var10000 ^ var10000 >>> 11) * 37645615 ^ (var10000 ^ var10000 >>> 11) * 37645615 >>> 16) * -1724359503 >>> 13;
    }

    public static int id_2954(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 8) * 549240799;
        return ((var10000 ^ var10000 >>> 14) * 953094255 ^ (var10000 ^ var10000 >>> 14) * 953094255 >>> 9) * 1534285511
            ^ ((var10000 ^ var10000 >>> 14) * 953094255 ^ (var10000 ^ var10000 >>> 14) * 953094255 >>> 9) * 1534285511 >>> 19;
    }
}
