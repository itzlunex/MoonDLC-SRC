package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_786 {
    private static final int id_11258 = -159745402;
    private static final int id_8210 = -483644554;

    private Cls_786() {
    }



    public static int id_6697(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 12) * 1253714609 ^ id_11258;
        return ((var10000 ^ var10000 >>> 18) * -896901309 ^ (var10000 ^ var10000 >>> 18) * -896901309 >>> 8) * 1990991895
            ^ ((var10000 ^ var10000 >>> 18) * -896901309 ^ (var10000 ^ var10000 >>> 18) * -896901309 >>> 8) * 1990991895 >>> 21
            ^ id_8210;
    }

    public static boolean id_4275(int var0, int var1) {
        return ((id_11259(var0, var1) + Thread.currentThread().hashCode()) * 889628879 & 1) != 0;
    }

    public static int id_11259(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -93556427 ^ var1, 20) + id_8210 ^ id_11258;
        return ((var10000 ^ var10000 >>> 14) * -1450904763 ^ (var10000 ^ var10000 >>> 14) * -1450904763 >>> 10) * -797811793
            ^ ((var10000 ^ var10000 >>> 14) * -1450904763 ^ (var10000 ^ var10000 >>> 14) * -1450904763 >>> 10) * -797811793 >>> 18
            ^ id_8210;
    }
}
