package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_699 {
    private static final int id_8404 = -854981385;
    private static final int id_1222 = 1941917502;

    private Cls_699() {
    }



    public static int id_9550(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ id_8404 ^ (int)System.nanoTime(), 18) * 1505612981;
        return ((var10000 ^ var10000 >>> 11) * -482351511 ^ (var10000 ^ var10000 >>> 11) * -482351511 >>> 9) * 1465277407
            ^ ((var10000 ^ var10000 >>> 11) * -482351511 ^ (var10000 ^ var10000 >>> 11) * -482351511 >>> 9) * 1465277407 >>> 20;
    }

    public static boolean id_10342(int var0, int var1) {
        return ((id_6262(var0, var1) + Thread.currentThread().hashCode()) * 859653819 & 1) != 0;
    }

    public static int id_6262(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 11) ^ id_1222;
        return ((var10000 ^ var10000 >>> 16) * 281941543 ^ (var10000 ^ var10000 >>> 16) * 281941543 >>> 17) * 2065365231
            ^ ((var10000 ^ var10000 >>> 16) * 281941543 ^ (var10000 ^ var10000 >>> 16) * 281941543 >>> 17) * 2065365231 >>> 15;
    }
}
