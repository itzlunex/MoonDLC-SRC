package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_260 {
    private Cls_260() {
    }



    public static int id_5181(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 19) * 68764025;
        return ((var10000 ^ var10000 >>> 18) * -1635926117 ^ (var10000 ^ var10000 >>> 18) * -1635926117 >>> 12) * 557394983
            ^ ((var10000 ^ var10000 >>> 18) * -1635926117 ^ (var10000 ^ var10000 >>> 18) * -1635926117 >>> 12) * 557394983 >>> 19;
    }

    public static boolean id_5182(int var0, int var1) {
        return ((Cls_302(var0, var1) + Thread.currentThread().hashCode()) * 1399667509 & 1) != 0;
    }

    public static int Cls_302(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 7);
        return ((var10000 ^ var10000 >>> 8) * -1976377401 ^ (var10000 ^ var10000 >>> 8) * -1976377401 >>> 12) * -579776381
            ^ ((var10000 ^ var10000 >>> 8) * -1976377401 ^ (var10000 ^ var10000 >>> 8) * -1976377401 >>> 12) * -579776381 >>> 22;
    }
}
