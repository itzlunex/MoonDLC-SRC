package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_680 {
    private Cls_680() {
    }



    public static boolean id_10227(int var0, int var1) {
        return ((id_10228(var0, var1) + Thread.currentThread().hashCode()) * -1298153069 & 1) != 0;
    }

    public static int id_8304(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 10) * 1837395439;
        return ((var10000 ^ var10000 >>> 13) * -264777363 ^ (var10000 ^ var10000 >>> 13) * -264777363 >>> 14) * 1653335335
            ^ ((var10000 ^ var10000 >>> 13) * -264777363 ^ (var10000 ^ var10000 >>> 13) * -264777363 >>> 14) * 1653335335 >>> 18;
    }

    public static int id_10228(int var0, int var1) {
        return (
                    (var1 - var0 ^ -1677676744 ^ (var1 - var0 ^ -1677676744) >>> 15) * 214226083
                        ^ (var1 - var0 ^ -1677676744 ^ (var1 - var0 ^ -1677676744) >>> 15) * 214226083 >>> 11
                )
                * -2086627343
            ^ (
                        (var1 - var0 ^ -1677676744 ^ (var1 - var0 ^ -1677676744) >>> 15) * 214226083
                            ^ (var1 - var0 ^ -1677676744 ^ (var1 - var0 ^ -1677676744) >>> 15) * 214226083 >>> 11
                    )
                    * -2086627343
                >>> 19;
    }
}
