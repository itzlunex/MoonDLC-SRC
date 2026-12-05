package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_374 {
    private static final int Cls_619 = 1022685081;
    private static final int id_6094 = 253319181;

    private Cls_374() {
    }



    public static int id_6424(int var0, int var1) {
        return (
                    (var1 - var0 ^ -717204475 ^ id_6094 ^ (var1 - var0 ^ -717204475 ^ id_6094) >>> 9) * 543792259
                        ^ (var1 - var0 ^ -717204475 ^ id_6094 ^ (var1 - var0 ^ -717204475 ^ id_6094) >>> 9) * 543792259 >>> 17
                )
                * -1023943335
            ^ (
                        (var1 - var0 ^ -717204475 ^ id_6094 ^ (var1 - var0 ^ -717204475 ^ id_6094) >>> 9) * 543792259
                            ^ (var1 - var0 ^ -717204475 ^ id_6094 ^ (var1 - var0 ^ -717204475 ^ id_6094) >>> 9) * 543792259 >>> 17
                    )
                    * -1023943335
                >>> 16;
    }

    public static boolean id_6425(int var0, int var1) {
        return ((id_6424(var0, var1) + Thread.currentThread().hashCode()) * -1708572391 & 1) != 0;
    }

    public static int id_6426(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ Cls_619 ^ (int)System.nanoTime(), 6) * 1329049655;
        return ((var10000 ^ var10000 >>> 15) * 1362961347 ^ (var10000 ^ var10000 >>> 15) * 1362961347 >>> 15) * -221106487
            ^ ((var10000 ^ var10000 >>> 15) * 1362961347 ^ (var10000 ^ var10000 >>> 15) * 1362961347 >>> 15) * -221106487 >>> 21;
    }
}
