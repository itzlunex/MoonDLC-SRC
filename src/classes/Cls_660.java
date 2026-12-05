package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_660 {
    private static final int id_9979 = 764912064;
    private static final int id_4641 = 643026563;

    private Cls_660() {
    }



    public static int id_9980(int var0, int var1) {
        return id_7281((var1 ^ Integer.rotateLeft(var0, var1 & 13)) + id_4641 ^ id_9979);
    }

    private static int id_7281(int var0) {
        return (
                ((var0 ^ id_9979 ^ (var0 ^ id_9979) >>> 16) * 233637355 ^ (var0 ^ id_9979 ^ (var0 ^ id_9979) >>> 16) * 233637355 >>> 14) * 1022812873
                    ^ ((var0 ^ id_9979 ^ (var0 ^ id_9979) >>> 16) * 233637355 ^ (var0 ^ id_9979 ^ (var0 ^ id_9979) >>> 16) * 233637355 >>> 14) * 1022812873 >>> 16
            )
            + id_4641;
    }

    public static boolean id_9981(int var0, int var1) {
        return ((id_9980(var0, var1) ^ (int)System.nanoTime()) * 1189177699 & 1) != 0;
    }

    public static int id_4187(int var0) {
        return id_7281(var0 ^ System.identityHashCode(Cls_660.class) ^ (int)Thread.currentThread().getId() * -1898633275 ^ id_9979);
    }
}
