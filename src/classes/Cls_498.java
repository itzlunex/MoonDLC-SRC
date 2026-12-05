package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_498 {
    private Cls_498() {
    }



    public static int id_5593(int var0) {
        return id_8396(var0 ^ System.identityHashCode(Cls_498.class) ^ (int)Thread.currentThread().getId() * 829226997);
    }

    public static int Cls_727(int var0, int var1) {
        return id_8396(Integer.rotateRight(var0 * 1429724483 ^ var1, 7));
    }

    public static boolean id_8397(int var0, int var1) {
        return ((Cls_727(var0, var1) ^ (int)System.nanoTime()) * 1832069759 & 1) != 0;
    }

    private static int id_8396(int var0) {
        return ((var0 ^ var0 >>> 13) * 1360008293 ^ (var0 ^ var0 >>> 13) * 1360008293 >>> 9) * 913647129
            ^ ((var0 ^ var0 >>> 13) * 1360008293 ^ (var0 ^ var0 >>> 13) * 1360008293 >>> 9) * 913647129 >>> 14;
    }
}
