package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_494 {
    private Cls_494() {
    }



    public static int id_6429(int var0) {
        int var10000 = Integer.rotateRight(var0 * -877030171 - System.identityHashCode(Cls_494.class), 13);
        return ((var10000 ^ var10000 >>> 17) * 284098169 ^ (var10000 ^ var10000 >>> 17) * 284098169 >>> 14) * -1945728295
            ^ ((var10000 ^ var10000 >>> 17) * 284098169 ^ (var10000 ^ var10000 >>> 17) * 284098169 >>> 14) * -1945728295 >>> 14;
    }

    public static boolean id_8379(int var0, int var1) {
        return ((id_8380(var0, var1) + Thread.currentThread().hashCode()) * -1560189009 & 1) != 0;
    }

    public static int id_8380(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 326990589 ^ var1, 8);
        return ((var10000 ^ var10000 >>> 12) * -839190679 ^ (var10000 ^ var10000 >>> 12) * -839190679 >>> 14) * -1044468547
            ^ ((var10000 ^ var10000 >>> 12) * -839190679 ^ (var10000 ^ var10000 >>> 12) * -839190679 >>> 14) * -1044468547 >>> 15;
    }
}
