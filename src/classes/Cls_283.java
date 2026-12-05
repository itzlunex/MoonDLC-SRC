package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_283 {
    private Cls_283() {
    }



    public static int id_5477(int var0) {
        int var10000 = Integer.rotateRight(var0 * 365829215 - System.identityHashCode(Cls_283.class), 15);
        return ((var10000 ^ var10000 >>> 12) * -157400087 ^ (var10000 ^ var10000 >>> 12) * -157400087 >>> 16) * -701125151
            ^ ((var10000 ^ var10000 >>> 12) * -157400087 ^ (var10000 ^ var10000 >>> 12) * -157400087 >>> 16) * -701125151 >>> 13;
    }

    public static boolean id_5478(int var0, int var1) {
        return ((id_5479(var0, var1) + Thread.currentThread().hashCode()) * 1697619299 & 1) != 0;
    }

    public static int id_5479(int var0, int var1) {
        return (
                    (var1 - var0 ^ -1523880929 ^ (var1 - var0 ^ -1523880929) >>> 12) * 381090989
                        ^ (var1 - var0 ^ -1523880929 ^ (var1 - var0 ^ -1523880929) >>> 12) * 381090989 >>> 14
                )
                * 1651697669
            ^ (
                        (var1 - var0 ^ -1523880929 ^ (var1 - var0 ^ -1523880929) >>> 12) * 381090989
                            ^ (var1 - var0 ^ -1523880929 ^ (var1 - var0 ^ -1523880929) >>> 12) * 381090989 >>> 14
                    )
                    * 1651697669
                >>> 17;
    }
}
