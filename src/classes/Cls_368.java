package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_368 {
    private Cls_368() {
    }



    public static int id_6408(int var0, int var1) {
        return id_6409(Integer.rotateRight(var0 * 457163187 ^ var1, 11));
    }

    public static int id_0035(int var0) {
        return id_6409(var0 ^ System.identityHashCode(Cls_368.class) ^ (int)Thread.currentThread().getId() * 791966345);
    }

    private static int id_6409(int var0) {
        return ((var0 ^ var0 >>> 11) * 888767455 ^ (var0 ^ var0 >>> 11) * 888767455 >>> 13) * 512753969
            ^ ((var0 ^ var0 >>> 11) * 888767455 ^ (var0 ^ var0 >>> 11) * 888767455 >>> 13) * 512753969 >>> 20;
    }
}
