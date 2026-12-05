package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_510 {
    private Cls_510() {
    }



    public static int id_8487(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 8) * 1887620493;
        return ((var10000 ^ var10000 >>> 18) * -833196935 ^ (var10000 ^ var10000 >>> 18) * -833196935 >>> 16) * -802721579
            ^ ((var10000 ^ var10000 >>> 18) * -833196935 ^ (var10000 ^ var10000 >>> 18) * -833196935 >>> 16) * -802721579 >>> 15;
    }

    public static int id_7893(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 13);
        return ((var10000 ^ var10000 >>> 13) * -1669088903 ^ (var10000 ^ var10000 >>> 13) * -1669088903 >>> 11) * -875476627
            ^ ((var10000 ^ var10000 >>> 13) * -1669088903 ^ (var10000 ^ var10000 >>> 13) * -1669088903 >>> 11) * -875476627 >>> 21;
    }
}
