package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_324 {
    private static final int id_5869 = -1842771168;
    private static final int id_2155 = 1884197542;

    private Cls_324() {
    }



    public static int id_5870(int var0) {
        int var10000 = (var0 ^ Cls_324.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_5869;
        return ((var10000 ^ var10000 >>> 17) * 952930299 ^ (var10000 ^ var10000 >>> 17) * 952930299 >>> 14) * 1941822737
            ^ ((var10000 ^ var10000 >>> 17) * 952930299 ^ (var10000 ^ var10000 >>> 17) * 952930299 >>> 14) * 1941822737 >>> 19
            ^ id_2155;
    }

    public static int id_5871(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -1450787731 ^ var1, 10) + id_2155 ^ id_5869;
        return ((var10000 ^ var10000 >>> 12) * -543510509 ^ (var10000 ^ var10000 >>> 12) * -543510509 >>> 14) * -1871412155
            ^ ((var10000 ^ var10000 >>> 12) * -543510509 ^ (var10000 ^ var10000 >>> 12) * -543510509 >>> 14) * -1871412155 >>> 13
            ^ id_2155;
    }
}
