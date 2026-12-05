package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_286 {
    private Cls_286() {
    }



    public static int id_5495(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -1265000385 ^ var1, 12);
        return ((var10000 ^ var10000 >>> 10) * -1720982345 ^ (var10000 ^ var10000 >>> 10) * -1720982345 >>> 18) * -734678955
            ^ ((var10000 ^ var10000 >>> 10) * -1720982345 ^ (var10000 ^ var10000 >>> 10) * -1720982345 >>> 18) * -734678955 >>> 14;
    }

    public static int id_1151(int var0) {
        int var10000 = (var0 ^ Cls_286.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 11) * -1756958029 ^ (var10000 ^ var10000 >>> 11) * -1756958029 >>> 13) * -1933652511
            ^ ((var10000 ^ var10000 >>> 11) * -1756958029 ^ (var10000 ^ var10000 >>> 11) * -1756958029 >>> 13) * -1933652511 >>> 20;
    }
}
