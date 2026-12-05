package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_256 {
    private static final int id_5124 = 1808165963;
    private static final int id_5125 = 822822521;

    private Cls_256() {
    }



    public static int id_1308(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 15)) + id_5125 ^ id_5124;
        return ((var10000 ^ var10000 >>> 16) * 1258482975 ^ (var10000 ^ var10000 >>> 16) * 1258482975 >>> 15) * -531022127
            ^ ((var10000 ^ var10000 >>> 16) * 1258482975 ^ (var10000 ^ var10000 >>> 16) * 1258482975 >>> 15) * -531022127 >>> 18
            ^ id_5125;
    }

    public static boolean id_4135(int var0, int var1) {
        return ((id_1308(var0, var1) + Thread.currentThread().hashCode()) * -1758994079 & 1) != 0;
    }

    public static int id_5126(int var0) {
        int var10000 = Integer.rotateRight(var0 * 965806165 - System.identityHashCode(Cls_256.class), 8) ^ id_5124;
        return ((var10000 ^ var10000 >>> 15) * 628913423 ^ (var10000 ^ var10000 >>> 15) * 628913423 >>> 10) * -636017429
            ^ ((var10000 ^ var10000 >>> 15) * 628913423 ^ (var10000 ^ var10000 >>> 15) * 628913423 >>> 10) * -636017429 >>> 22
            ^ id_5125;
    }
}
