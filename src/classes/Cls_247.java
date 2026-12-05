package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_247 {
    private Cls_247() {
    }



    private static int id_4981(int var0) {
        return ((var0 ^ var0 >>> 9) * 609242547 ^ (var0 ^ var0 >>> 9) * 609242547 >>> 17) * -689879789
            ^ ((var0 ^ var0 >>> 9) * 609242547 ^ (var0 ^ var0 >>> 9) * 609242547 >>> 17) * -689879789 >>> 17;
    }

    public static boolean id_1421(int var0, int var1) {
        return ((id_3991(var0, var1) ^ (int)System.nanoTime()) * 1149779845 & 1) != 0;
    }

    public static int id_3991(int var0, int var1) {
        return id_4981(var1 ^ Integer.rotateLeft(var0, var1 & 16));
    }

    public static int id_3565(int var0) {
        return id_4981(var0 ^ System.identityHashCode(Cls_247.class) ^ (int)Thread.currentThread().getId() * 98515665);
    }
}
