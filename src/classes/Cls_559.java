package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_559 {
    private static final int id_6371 = 769663105;
    private static final int id_9045 = 1532052926;

    private Cls_559() {
    }



    public static int id_5380(int var0) {
        int var10000 = Integer.rotateRight(var0 * -1374735257 - System.identityHashCode(Cls_559.class), 7) ^ id_6371;
        return ((var10000 ^ var10000 >>> 14) * -840191853 ^ (var10000 ^ var10000 >>> 14) * -840191853 >>> 13) * -603330253
            ^ ((var10000 ^ var10000 >>> 14) * -840191853 ^ (var10000 ^ var10000 >>> 14) * -840191853 >>> 13) * -603330253 >>> 13
            ^ id_9045;
    }

    public static int id_7495(int var0, int var1) {
        return (
                    ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371 ^ ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371) >>> 12) * 304732979
                        ^ ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371 ^ ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371) >>> 12) * 304732979 >>> 17
                )
                * 1733085285
            ^ (
                        ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371 ^ ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371) >>> 12) * 304732979
                            ^ ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371 ^ ((var1 - var0 ^ -817687461) + id_9045 ^ id_6371) >>> 12) * 304732979 >>> 17
                    )
                    * 1733085285
                >>> 12
            ^ id_9045;
    }
}
