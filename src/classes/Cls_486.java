package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_486 {
    private Cls_486() {
    }



    public static int id_8294(int var0) {
        return id_5321(var0 ^ System.identityHashCode(Cls_486.class) ^ (int)Thread.currentThread().getId() * -472933691);
    }

    public static int id_2908(int var0, int var1) {
        return id_5321(var1 ^ Integer.rotateLeft(var0, var1 & 9));
    }

    private static int id_5321(int var0) {
        return ((var0 ^ var0 >>> 12) * 756120305 ^ (var0 ^ var0 >>> 12) * 756120305 >>> 18) * 1554749225
            ^ ((var0 ^ var0 >>> 12) * 756120305 ^ (var0 ^ var0 >>> 12) * 756120305 >>> 18) * 1554749225 >>> 13;
    }
}
