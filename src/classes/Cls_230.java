package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_230 {
    private Cls_230() {
    }



    public static int id_0896(int var0) {
        int var10000 = Integer.rotateRight(var0 * -1245288993 - System.identityHashCode(Cls_230.class), 17);
        return ((var10000 ^ var10000 >>> 14) * 558888143 ^ (var10000 ^ var10000 >>> 14) * 558888143 >>> 7) * 1789435049
            ^ ((var10000 ^ var10000 >>> 14) * 558888143 ^ (var10000 ^ var10000 >>> 14) * 558888143 >>> 7) * 1789435049 >>> 18;
    }

    public static boolean id_2056(int var0, int var1) {
        return ((id_1464(var0, var1) + Thread.currentThread().hashCode()) * 553414605 & 1) != 0;
    }

    public static int id_1464(int var0, int var1) {
        return (
                    (var1 - var0 ^ 1468222374 ^ (var1 - var0 ^ 1468222374) >>> 16) * -198669379
                        ^ (var1 - var0 ^ 1468222374 ^ (var1 - var0 ^ 1468222374) >>> 16) * -198669379 >>> 9
                )
                * -986975993
            ^ (
                        (var1 - var0 ^ 1468222374 ^ (var1 - var0 ^ 1468222374) >>> 16) * -198669379
                            ^ (var1 - var0 ^ 1468222374 ^ (var1 - var0 ^ 1468222374) >>> 16) * -198669379 >>> 9
                    )
                    * -986975993
                >>> 13;
    }
}
