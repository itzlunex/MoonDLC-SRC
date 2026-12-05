package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_583 {
    private Cls_583() {
    }



    public static int id_6264(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_583.class) ^ (int)Thread.currentThread().getId() * 1412260951;
        return ((var10000 ^ var10000 >>> 14) * 1705541245 ^ (var10000 ^ var10000 >>> 14) * 1705541245 >>> 7) * 2107799863
            ^ ((var10000 ^ var10000 >>> 14) * 1705541245 ^ (var10000 ^ var10000 >>> 14) * 1705541245 >>> 7) * 2107799863 >>> 16;
    }

    public static boolean id_3493(int var0, int var1) {
        return ((id_9295(var0, var1) ^ (int)System.nanoTime()) * -67499423 & 1) != 0;
    }

    public static int id_9295(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 20);
        return ((var10000 ^ var10000 >>> 11) * 1566386779 ^ (var10000 ^ var10000 >>> 11) * 1566386779 >>> 17) * -1430364143
            ^ ((var10000 ^ var10000 >>> 11) * 1566386779 ^ (var10000 ^ var10000 >>> 11) * 1566386779 >>> 17) * -1430364143 >>> 17;
    }
}
