package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_291 {
    private static final int id_5499 = -1480202543;
    private static final int id_5500 = 2011395131;

    private Cls_291() {
    }



    public static int id_1836(int var0) {
        int var10000 = Integer.rotateRight(var0 * 2036470109 - System.identityHashCode(Cls_291.class), 20) ^ id_5499;
        return ((var10000 ^ var10000 >>> 18) * 395052095 ^ (var10000 ^ var10000 >>> 18) * 395052095 >>> 14) * 1513304187
            ^ ((var10000 ^ var10000 >>> 18) * 395052095 ^ (var10000 ^ var10000 >>> 18) * 395052095 >>> 14) * 1513304187 >>> 21
            ^ id_5500;
    }

    public static int id_5501(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 13)) + id_5500 ^ id_5499;
        return ((var10000 ^ var10000 >>> 14) * 2130485033 ^ (var10000 ^ var10000 >>> 14) * 2130485033 >>> 13) * 254314115
            ^ ((var10000 ^ var10000 >>> 14) * 2130485033 ^ (var10000 ^ var10000 >>> 14) * 2130485033 >>> 13) * 254314115 >>> 21
            ^ id_5500;
    }

    public static boolean id_5502(int var0, int var1) {
        return ((id_5501(var0, var1) + Thread.currentThread().hashCode()) * -1101382091 & 1) != 0;
    }
}
