package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_348 {
    private Cls_348() {
    }



    public static boolean id_6161(int var0, int var1) {
        return ((id_6162(var0, var1) + Thread.currentThread().hashCode()) * 1721839635 & 1) != 0;
    }

    public static int id_6163(int var0) {
        int var10000 = Integer.rotateRight(var0 * 264928219 - System.identityHashCode(Cls_348.class), 13);
        return ((var10000 ^ var10000 >>> 13) * 1455384023 ^ (var10000 ^ var10000 >>> 13) * 1455384023 >>> 16) * -271744505
            ^ ((var10000 ^ var10000 >>> 13) * 1455384023 ^ (var10000 ^ var10000 >>> 13) * 1455384023 >>> 16) * -271744505 >>> 22;
    }

    public static int id_6162(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -802130259 ^ var1, 16);
        return ((var10000 ^ var10000 >>> 11) * -1888166263 ^ (var10000 ^ var10000 >>> 11) * -1888166263 >>> 14) * -325499759
            ^ ((var10000 ^ var10000 >>> 11) * -1888166263 ^ (var10000 ^ var10000 >>> 11) * -1888166263 >>> 14) * -325499759 >>> 22;
    }
}
