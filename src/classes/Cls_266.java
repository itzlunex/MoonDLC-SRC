package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_266 {
    private Cls_266() {
    }



    public static boolean id_5243(int var0, int var1) {
        return ((id_5244(var0, var1) ^ (int)System.nanoTime()) * -1644263203 & 1) != 0;
    }

    public static int id_5245(int var0) {
        int var10000 = (var0 ^ Cls_266.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 13) * 832998269 ^ (var10000 ^ var10000 >>> 13) * 832998269 >>> 15) * -986377863
            ^ ((var10000 ^ var10000 >>> 13) * 832998269 ^ (var10000 ^ var10000 >>> 13) * 832998269 >>> 15) * -986377863 >>> 20;
    }

    public static int id_5244(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 15);
        return ((var10000 ^ var10000 >>> 14) * 76834915 ^ (var10000 ^ var10000 >>> 14) * 76834915 >>> 15) * 1558851493
            ^ ((var10000 ^ var10000 >>> 14) * 76834915 ^ (var10000 ^ var10000 >>> 14) * 76834915 >>> 15) * 1558851493 >>> 21;
    }
}
