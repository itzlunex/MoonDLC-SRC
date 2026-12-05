package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_611 {
    private static final int id_0252 = 2081304629;
    private static final int id_9474 = 1007349168;

    private Cls_611() {
    }



    public static boolean id_7633(int var0, int var1) {
        return ((Cls_444(var0, var1) ^ (int)System.nanoTime()) * -288033765 & 1) != 0;
    }

    public static int Cls_444(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 100336509 ^ var1, 5) ^ id_9474;
        return ((var10000 ^ var10000 >>> 8) * 1774946045 ^ (var10000 ^ var10000 >>> 8) * 1774946045 >>> 15) * -1506254841
            ^ ((var10000 ^ var10000 >>> 8) * 1774946045 ^ (var10000 ^ var10000 >>> 8) * 1774946045 >>> 15) * -1506254841 >>> 21;
    }

    public static int id_7196(int var0) {
        int var10000 = var0 ^ id_0252 ^ System.identityHashCode(Cls_611.class) ^ (int)Thread.currentThread().getId() * -174072441;
        return ((var10000 ^ var10000 >>> 17) * 860713555 ^ (var10000 ^ var10000 >>> 17) * 860713555 >>> 15) * 27961117
            ^ ((var10000 ^ var10000 >>> 17) * 860713555 ^ (var10000 ^ var10000 >>> 17) * 860713555 >>> 15) * 27961117 >>> 18;
    }
}
