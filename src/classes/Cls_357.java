package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_357 {
    private static final int Cls_753 = -2108126520;
    private static final int Cls_262 = -1791696699;

    private Cls_357() {
    }



    public static int id_6273(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 7)) + Cls_262 ^ Cls_753;
        return ((var10000 ^ var10000 >>> 17) * -1418962063 ^ (var10000 ^ var10000 >>> 17) * -1418962063 >>> 15) * 1914554765
            ^ ((var10000 ^ var10000 >>> 17) * -1418962063 ^ (var10000 ^ var10000 >>> 17) * -1418962063 >>> 15) * 1914554765 >>> 16
            ^ Cls_262;
    }

    public static int id_2990(int var0) {
        int var10000 = (var0 ^ Cls_357.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ Cls_753;
        return ((var10000 ^ var10000 >>> 11) * 865330291 ^ (var10000 ^ var10000 >>> 11) * 865330291 >>> 14) * -1858895031
            ^ ((var10000 ^ var10000 >>> 11) * 865330291 ^ (var10000 ^ var10000 >>> 11) * 865330291 >>> 14) * -1858895031 >>> 13
            ^ Cls_262;
    }
}
