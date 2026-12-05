package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_403 {
    private static final int id_6999 = -1457214446;
    private static final int id_7000 = 1941995743;

    private Cls_403() {
    }



    private static int id_7001(int var0) {
        return (
                ((var0 ^ id_6999 ^ (var0 ^ id_6999) >>> 12) * -1344188341 ^ (var0 ^ id_6999 ^ (var0 ^ id_6999) >>> 12) * -1344188341 >>> 19) * -786363263
                    ^ ((var0 ^ id_6999 ^ (var0 ^ id_6999) >>> 12) * -1344188341 ^ (var0 ^ id_6999 ^ (var0 ^ id_6999) >>> 12) * -1344188341 >>> 19) * -786363263 >>> 12
            )
            + id_7000;
    }

    public static int id_7002(int var0, int var1) {
        return id_7001(var1 - var0 ^ 1579921219 ^ id_7000);
    }

    public static boolean id_4924(int var0, int var1) {
        return ((id_7002(var0, var1) ^ (int)System.nanoTime()) * -229604739 & 1) != 0;
    }

    public static int id_2116(int var0) {
        return id_7001(var0 ^ id_6999 ^ System.identityHashCode(Cls_403.class) ^ (int)Thread.currentThread().getId() * -265975993);
    }
}
