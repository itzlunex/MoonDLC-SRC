package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_587 {
    private Cls_587() {
    }



    public static int id_9319(int var0, int var1) {
        return id_9320(var1 - var0 ^ 1791619991);
    }

    public static int id_5019(int var0) {
        return id_9320((var0 ^ Cls_587.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }

    private static int id_9320(int var0) {
        return ((var0 ^ var0 >>> 14) * 337598663 ^ (var0 ^ var0 >>> 14) * 337598663 >>> 18) * 629497301
            ^ ((var0 ^ var0 >>> 14) * 337598663 ^ (var0 ^ var0 >>> 14) * 337598663 >>> 18) * 629497301 >>> 23;
    }

    public static boolean id_9321(int var0, int var1) {
        return ((id_9319(var0, var1) ^ (int)System.nanoTime()) * -1606492775 & 1) != 0;
    }
}
