package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_566 {
    private static final int id_9115 = -54814077;
    private static final int id_9116 = -258083403;

    private Cls_566() {
    }



    public static boolean id_9117(int var0, int var1) {
        return ((id_3352(var0, var1) + Thread.currentThread().hashCode()) * -1589746127 & 1) != 0;
    }

    public static int id_3868(int var0) {
        int var10000 = Integer.rotateRight(var0 * 428414661 - System.identityHashCode(Cls_566.class), 12) ^ id_9115;
        return ((var10000 ^ var10000 >>> 17) * 1937691265 ^ (var10000 ^ var10000 >>> 17) * 1937691265 >>> 8) * 830304439
            ^ ((var10000 ^ var10000 >>> 17) * 1937691265 ^ (var10000 ^ var10000 >>> 17) * 1937691265 >>> 8) * 830304439 >>> 14
            ^ id_9116;
    }

    public static int id_3352(int var0, int var1) {
        return (
                    ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115 ^ ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115) >>> 9) * -1577416101
                        ^ ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115 ^ ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115) >>> 9) * -1577416101 >>> 17
                )
                * 1757248425
            ^ (
                        ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115 ^ ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115) >>> 9) * -1577416101
                            ^ ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115 ^ ((var1 - var0 ^ 649518070) + id_9116 ^ id_9115) >>> 9) * -1577416101 >>> 17
                    )
                    * 1757248425
                >>> 14
            ^ id_9116;
    }
}
