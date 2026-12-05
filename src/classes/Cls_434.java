package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_434 {
    private Cls_434() {
    }



    public static int id_7431(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 19) * 1324081037;
        return ((var10000 ^ var10000 >>> 17) * -94660623 ^ (var10000 ^ var10000 >>> 17) * -94660623 >>> 8) * 1782782359
            ^ ((var10000 ^ var10000 >>> 17) * -94660623 ^ (var10000 ^ var10000 >>> 17) * -94660623 >>> 8) * 1782782359 >>> 19;
    }

    public static int id_7432(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 7);
        return ((var10000 ^ var10000 >>> 15) * -644785339 ^ (var10000 ^ var10000 >>> 15) * -644785339 >>> 18) * -379523511
            ^ ((var10000 ^ var10000 >>> 15) * -644785339 ^ (var10000 ^ var10000 >>> 15) * -644785339 >>> 18) * -379523511 >>> 12;
    }
}
