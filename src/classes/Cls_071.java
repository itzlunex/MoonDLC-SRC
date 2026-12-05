package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_071 {
    private Cls_071() {
    }



    public static int id_1486(int var0) {
        int var10000 = (var0 ^ Cls_071.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 16) * -1781926619 ^ (var10000 ^ var10000 >>> 16) * -1781926619 >>> 13) * -2036374707
            ^ ((var10000 ^ var10000 >>> 16) * -1781926619 ^ (var10000 ^ var10000 >>> 16) * -1781926619 >>> 13) * -2036374707 >>> 15;
    }

    public static int id_1487(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 14) * -969099661;
        return ((var10000 ^ var10000 >>> 12) * -73961787 ^ (var10000 ^ var10000 >>> 12) * -73961787 >>> 13) * 1611064381
            ^ ((var10000 ^ var10000 >>> 12) * -73961787 ^ (var10000 ^ var10000 >>> 12) * -73961787 >>> 13) * 1611064381 >>> 17;
    }
}
