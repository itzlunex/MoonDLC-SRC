package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_254 {
    private Cls_254() {
    }



    public static int Cls_589(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_254.class) ^ (int)Thread.currentThread().getId() * -337512559;
        return ((var10000 ^ var10000 >>> 12) * -906764999 ^ (var10000 ^ var10000 >>> 12) * -906764999 >>> 9) * -1535507755
            ^ ((var10000 ^ var10000 >>> 12) * -906764999 ^ (var10000 ^ var10000 >>> 12) * -906764999 >>> 9) * -1535507755 >>> 21;
    }

    public static int id_5123(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 9);
        return ((var10000 ^ var10000 >>> 10) * -505961101 ^ (var10000 ^ var10000 >>> 10) * -505961101 >>> 14) * -1932663811
            ^ ((var10000 ^ var10000 >>> 10) * -505961101 ^ (var10000 ^ var10000 >>> 10) * -505961101 >>> 14) * -1932663811 >>> 20;
    }
}
