package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_573 {
    private static final int id_9191 = -1063701718;
    private static final int id_5919 = -1314705140;

    private Cls_573() {
    }



    private static int id_3881(int var0) {
        return (
                ((var0 ^ id_9191 ^ (var0 ^ id_9191) >>> 11) * 1342495601 ^ (var0 ^ id_9191 ^ (var0 ^ id_9191) >>> 11) * 1342495601 >>> 19) * -766430021
                    ^ ((var0 ^ id_9191 ^ (var0 ^ id_9191) >>> 11) * 1342495601 ^ (var0 ^ id_9191 ^ (var0 ^ id_9191) >>> 11) * 1342495601 >>> 19) * -766430021 >>> 14
            )
            + id_5919;
    }

    public static int id_5198(int var0) {
        return id_3881(Integer.rotateLeft(var0 ^ id_9191 ^ (int)System.nanoTime(), 16) * 1866018117);
    }

    public static int id_9192(int var0, int var1) {
        return id_3881(Integer.rotateLeft(var0 ^ var1, 19) * -2088934743 ^ id_5919);
    }
}
