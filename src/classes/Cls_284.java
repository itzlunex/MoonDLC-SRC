package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_284 {
    private static final int id_4694 = 1998161978;
    private static final int id_5480 = 1438539869;

    private Cls_284() {
    }



    public static int id_2272(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_284.class) ^ (int)Thread.currentThread().getId() * 1107716877 ^ id_4694;
        return ((var10000 ^ var10000 >>> 16) * -1415866425 ^ (var10000 ^ var10000 >>> 16) * -1415866425 >>> 11) * 1116768669
            ^ ((var10000 ^ var10000 >>> 16) * -1415866425 ^ (var10000 ^ var10000 >>> 16) * -1415866425 >>> 11) * 1116768669 >>> 15
            ^ id_5480;
    }

    public static int id_5481(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 1232007719 ^ var1, 5) + id_5480 ^ id_4694;
        return ((var10000 ^ var10000 >>> 13) * 1925827083 ^ (var10000 ^ var10000 >>> 13) * 1925827083 >>> 14) * -1407568155
            ^ ((var10000 ^ var10000 >>> 13) * 1925827083 ^ (var10000 ^ var10000 >>> 13) * 1925827083 >>> 14) * -1407568155 >>> 15
            ^ id_5480;
    }
}
