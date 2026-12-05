package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_333 {
    private static final int id_4483 = 662425740;
    private static final int id_2269 = 627640206;

    private Cls_333() {
    }



    public static int id_6012(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 21)) + id_2269 ^ id_4483;
        return ((var10000 ^ var10000 >>> 8) * -891579615 ^ (var10000 ^ var10000 >>> 8) * -891579615 >>> 17) * 330390629
            ^ ((var10000 ^ var10000 >>> 8) * -891579615 ^ (var10000 ^ var10000 >>> 8) * -891579615 >>> 17) * 330390629 >>> 14
            ^ id_2269;
    }

    public static boolean id_6013(int var0, int var1) {
        return ((id_6012(var0, var1) + Thread.currentThread().hashCode()) * -1638299573 & 1) != 0;
    }

    public static int id_2509(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 7) * 1596445421 ^ id_4483;
        return ((var10000 ^ var10000 >>> 13) * -857525757 ^ (var10000 ^ var10000 >>> 13) * -857525757 >>> 13) * -113767927
            ^ ((var10000 ^ var10000 >>> 13) * -857525757 ^ (var10000 ^ var10000 >>> 13) * -857525757 >>> 13) * -113767927 >>> 13
            ^ id_2269;
    }
}
