package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_459 {
    private Cls_459() {
    }



    public static int id_4537(int var0) {
        return id_7900(var0 ^ System.identityHashCode(Cls_459.class) ^ (int)Thread.currentThread().getId() * 450125997);
    }

    private static int id_7900(int var0) {
        return ((var0 ^ var0 >>> 10) * 176344151 ^ (var0 ^ var0 >>> 10) * 176344151 >>> 18) * 846988399
            ^ ((var0 ^ var0 >>> 10) * 176344151 ^ (var0 ^ var0 >>> 10) * 176344151 >>> 18) * 846988399 >>> 16;
    }

    public static int id_3856(int var0, int var1) {
        return id_7900(var1 ^ Integer.rotateLeft(var0, var1 & 17));
    }

    public static boolean Cls_440(int var0, int var1) {
        return ((id_3856(var0, var1) ^ (int)System.nanoTime()) * 674634687 & 1) != 0;
    }
}
