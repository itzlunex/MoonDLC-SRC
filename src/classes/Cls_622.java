package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_622 {
    private static final int id_9589 = 1950109004;
    private static final int id_2833 = 1642619401;

    private Cls_622() {
    }



    public static int id_9590(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 20)) + id_2833 ^ id_9589;
        return ((var10000 ^ var10000 >>> 12) * -1448525367 ^ (var10000 ^ var10000 >>> 12) * -1448525367 >>> 12) * 991355347
            ^ ((var10000 ^ var10000 >>> 12) * -1448525367 ^ (var10000 ^ var10000 >>> 12) * -1448525367 >>> 12) * 991355347 >>> 15
            ^ id_2833;
    }

    public static int id_2196(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 18) * 209623645 ^ id_9589;
        return ((var10000 ^ var10000 >>> 18) * -347813037 ^ (var10000 ^ var10000 >>> 18) * -347813037 >>> 11) * 731678869
            ^ ((var10000 ^ var10000 >>> 18) * -347813037 ^ (var10000 ^ var10000 >>> 18) * -347813037 >>> 11) * 731678869 >>> 15
            ^ id_2833;
    }
}
