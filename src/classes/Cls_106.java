package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_106 {
    private Cls_106() {
    }



    private static int id_2222(int var0) {
        return ((var0 ^ var0 >>> 9) * 1241668445 ^ (var0 ^ var0 >>> 9) * 1241668445 >>> 9) * -593239947
            ^ ((var0 ^ var0 >>> 9) * 1241668445 ^ (var0 ^ var0 >>> 9) * 1241668445 >>> 9) * -593239947 >>> 22;
    }

    public static int id_2223(int var0) {
        return id_2222(Integer.rotateRight(var0 * 1611875405 - System.identityHashCode(Cls_106.class), 11));
    }

    public static int id_2224(int var0, int var1) {
        return id_2222(Integer.rotateLeft(var0 ^ var1, 14) * 1554615207);
    }
}
