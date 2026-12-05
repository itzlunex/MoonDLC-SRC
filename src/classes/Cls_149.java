package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_149 {
    private Cls_149() {
    }



    public static int id_2893(int var0, int var1) {
        return id_2894(Integer.rotateRight(var0 * 1531987049 ^ var1, 9));
    }

    public static boolean id_2895(int var0, int var1) {
        return ((id_2893(var0, var1) ^ (int)System.nanoTime()) * 966902889 & 1) != 0;
    }

    public static int id_2442(int var0) {
        return id_2894(var0 ^ System.identityHashCode(Cls_149.class) ^ (int)Thread.currentThread().getId() * -74892351);
    }

    private static int id_2894(int var0) {
        return ((var0 ^ var0 >>> 12) * -974414869 ^ (var0 ^ var0 >>> 12) * -974414869 >>> 12) * 500913331
            ^ ((var0 ^ var0 >>> 12) * -974414869 ^ (var0 ^ var0 >>> 12) * -974414869 >>> 12) * 500913331 >>> 20;
    }
}
