package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_122 {
    private static final int id_2605 = -738961294;
    private static final int Cls_469 = 626174196;

    private Cls_122() {
    }



    public static int id_2606(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 15) * -327557455 ^ id_2605;
        return ((var10000 ^ var10000 >>> 11) * 256555133 ^ (var10000 ^ var10000 >>> 11) * 256555133 >>> 9) * -1492514249
            ^ ((var10000 ^ var10000 >>> 11) * 256555133 ^ (var10000 ^ var10000 >>> 11) * 256555133 >>> 9) * -1492514249 >>> 15
            ^ Cls_469;
    }

    public static int id_2607(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 10)) + Cls_469 ^ id_2605;
        return ((var10000 ^ var10000 >>> 12) * -236965673 ^ (var10000 ^ var10000 >>> 12) * -236965673 >>> 16) * 251706065
            ^ ((var10000 ^ var10000 >>> 12) * -236965673 ^ (var10000 ^ var10000 >>> 12) * -236965673 >>> 16) * 251706065 >>> 15
            ^ Cls_469;
    }
}
