package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_523 {
    private static final int id_8562 = -35439398;
    private static final int id_8563 = -700049923;

    private Cls_523() {
    }



    public static int id_8564(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 14)) + id_8563 ^ id_8562;
        return ((var10000 ^ var10000 >>> 17) * 855568491 ^ (var10000 ^ var10000 >>> 17) * 855568491 >>> 10) * 359080741
            ^ ((var10000 ^ var10000 >>> 17) * 855568491 ^ (var10000 ^ var10000 >>> 17) * 855568491 >>> 10) * 359080741 >>> 12
            ^ id_8563;
    }

    public static int id_1716(int var0) {
        int var10000 = (var0 ^ Cls_523.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_8562;
        return ((var10000 ^ var10000 >>> 14) * 32912345 ^ (var10000 ^ var10000 >>> 14) * 32912345 >>> 10) * -569560387
            ^ ((var10000 ^ var10000 >>> 14) * 32912345 ^ (var10000 ^ var10000 >>> 14) * 32912345 >>> 10) * -569560387 >>> 17
            ^ id_8563;
    }
}
