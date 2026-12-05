package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_145 {
    private static final int id_2838 = 2143538856;
    private static final int id_2839 = 1257197772;

    private Cls_145() {
    }



    public static int id_2840(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 5) * -1289546149 ^ id_2839;
        return ((var10000 ^ var10000 >>> 10) * 1412663793 ^ (var10000 ^ var10000 >>> 10) * 1412663793 >>> 9) * -1789280361
            ^ ((var10000 ^ var10000 >>> 10) * 1412663793 ^ (var10000 ^ var10000 >>> 10) * 1412663793 >>> 9) * -1789280361 >>> 18;
    }

    public static int id_0471(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ id_2838) * 382271497 - System.identityHashCode(Cls_145.class), 14);
        return ((var10000 ^ var10000 >>> 11) * 1591277079 ^ (var10000 ^ var10000 >>> 11) * 1591277079 >>> 13) * 2008578451
            ^ ((var10000 ^ var10000 >>> 11) * 1591277079 ^ (var10000 ^ var10000 >>> 11) * 1591277079 >>> 13) * 2008578451 >>> 15;
    }
}
