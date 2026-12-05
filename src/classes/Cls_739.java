package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_739 {
    private static final int id_10738 = 428678210;
    private static final int id_10739 = 318105305;

    private Cls_739() {
    }



    public static int id_6280(int var0) {
        int var10000 = var0 ^ id_10738 ^ System.identityHashCode(Cls_739.class) ^ (int)Thread.currentThread().getId() * 733965091;
        return ((var10000 ^ var10000 >>> 18) * 1439950253 ^ (var10000 ^ var10000 >>> 18) * 1439950253 >>> 8) * -609406063
            ^ ((var10000 ^ var10000 >>> 18) * 1439950253 ^ (var10000 ^ var10000 >>> 18) * 1439950253 >>> 8) * -609406063 >>> 21;
    }

    public static int id_10740(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 16) ^ id_10739;
        return ((var10000 ^ var10000 >>> 17) * -1646326935 ^ (var10000 ^ var10000 >>> 17) * -1646326935 >>> 17) * -2029430079
            ^ ((var10000 ^ var10000 >>> 17) * -1646326935 ^ (var10000 ^ var10000 >>> 17) * -1646326935 >>> 17) * -2029430079 >>> 18;
    }

    public static boolean id_8879(int var0, int var1) {
        return ((id_10740(var0, var1) ^ (int)System.nanoTime()) * 2105323195 & 1) != 0;
    }
}
