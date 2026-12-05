package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_279 {
    private static final int id_5444 = 1443965148;
    private static final int id_5445 = -567346144;

    private Cls_279() {
    }



    public static int id_2981(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 15)) + id_5445 ^ id_5444;
        return ((var10000 ^ var10000 >>> 15) * -905060007 ^ (var10000 ^ var10000 >>> 15) * -905060007 >>> 9) * -923293583
            ^ ((var10000 ^ var10000 >>> 15) * -905060007 ^ (var10000 ^ var10000 >>> 15) * -905060007 >>> 9) * -923293583 >>> 21
            ^ id_5445;
    }

    public static int id_2976(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 6) * -1903543567 ^ id_5444;
        return ((var10000 ^ var10000 >>> 13) * -1864121213 ^ (var10000 ^ var10000 >>> 13) * -1864121213 >>> 8) * 101927917
            ^ ((var10000 ^ var10000 >>> 13) * -1864121213 ^ (var10000 ^ var10000 >>> 13) * -1864121213 >>> 8) * 101927917 >>> 15
            ^ id_5445;
    }

    public static boolean id_2273(int var0, int var1) {
        return ((id_2981(var0, var1) + Thread.currentThread().hashCode()) * -1510926833 & 1) != 0;
    }
}
