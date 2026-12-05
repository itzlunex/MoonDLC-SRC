package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_083 {
    private static final int id_1715 = -2112790547;
    private static final int id_1716 = -1520412373;

    private Cls_083() {
    }



    public static int id_1717(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ id_1715 ^ (int)System.nanoTime(), 4) * -1986958263;
        return ((var10000 ^ var10000 >>> 12) * 1093701977 ^ (var10000 ^ var10000 >>> 12) * 1093701977 >>> 14) * -1922048713
            ^ ((var10000 ^ var10000 >>> 12) * 1093701977 ^ (var10000 ^ var10000 >>> 12) * 1093701977 >>> 14) * -1922048713 >>> 14;
    }

    public static int id_1718(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 16) ^ id_1716;
        return ((var10000 ^ var10000 >>> 12) * -686187181 ^ (var10000 ^ var10000 >>> 12) * -686187181 >>> 16) * -221804929
            ^ ((var10000 ^ var10000 >>> 12) * -686187181 ^ (var10000 ^ var10000 >>> 12) * -686187181 >>> 16) * -221804929 >>> 18;
    }

    public static boolean id_1719(int var0, int var1) {
        return ((id_1718(var0, var1) + Thread.currentThread().hashCode()) * -454935431 & 1) != 0;
    }
}
