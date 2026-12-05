package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_458 {
    private Cls_458() {
    }



    public static int id_7899(int var0) {
        int var10000 = (var0 ^ Cls_458.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 11) * -1683953411 ^ (var10000 ^ var10000 >>> 11) * -1683953411 >>> 12) * 1790338177
            ^ ((var10000 ^ var10000 >>> 11) * -1683953411 ^ (var10000 ^ var10000 >>> 11) * -1683953411 >>> 12) * 1790338177 >>> 18;
    }

    public static int id_4734(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 17);
        return ((var10000 ^ var10000 >>> 8) * 2065023085 ^ (var10000 ^ var10000 >>> 8) * 2065023085 >>> 11) * 1847580455
            ^ ((var10000 ^ var10000 >>> 8) * 2065023085 ^ (var10000 ^ var10000 >>> 8) * 2065023085 >>> 11) * 1847580455 >>> 16;
    }

    public static boolean id_2685(int var0, int var1) {
        return ((id_4734(var0, var1) ^ (int)System.nanoTime()) * -1377871591 & 1) != 0;
    }
}
