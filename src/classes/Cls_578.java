package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_578 {
    private static final int id_9230 = 490026437;
    private static final int id_9231 = 773186941;

    private Cls_578() {
    }



    public static int id_9232(int var0, int var1) {
        return (
                    (var1 - var0 ^ -1825910460 ^ id_9231 ^ (var1 - var0 ^ -1825910460 ^ id_9231) >>> 16) * -507529737
                        ^ (var1 - var0 ^ -1825910460 ^ id_9231 ^ (var1 - var0 ^ -1825910460 ^ id_9231) >>> 16) * -507529737 >>> 17
                )
                * -1292867679
            ^ (
                        (var1 - var0 ^ -1825910460 ^ id_9231 ^ (var1 - var0 ^ -1825910460 ^ id_9231) >>> 16) * -507529737
                            ^ (var1 - var0 ^ -1825910460 ^ id_9231 ^ (var1 - var0 ^ -1825910460 ^ id_9231) >>> 16) * -507529737 >>> 17
                    )
                    * -1292867679
                >>> 22;
    }

    public static int id_9233(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ id_9230 ^ (int)System.nanoTime(), 7) * -1825422221;
        return ((var10000 ^ var10000 >>> 13) * -434852357 ^ (var10000 ^ var10000 >>> 13) * -434852357 >>> 14) * 2080572251
            ^ ((var10000 ^ var10000 >>> 13) * -434852357 ^ (var10000 ^ var10000 >>> 13) * -434852357 >>> 14) * 2080572251 >>> 14;
    }
}
