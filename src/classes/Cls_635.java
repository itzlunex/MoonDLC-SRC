package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_635 {
    private Cls_635() {
    }



    public static int id_7798(int var0) {
        int var10000 = Integer.rotateRight(var0 * 119908007 - System.identityHashCode(Cls_635.class), 16);
        return ((var10000 ^ var10000 >>> 18) * 19208355 ^ (var10000 ^ var10000 >>> 18) * 19208355 >>> 12) * -324598899
            ^ ((var10000 ^ var10000 >>> 18) * 19208355 ^ (var10000 ^ var10000 >>> 18) * 19208355 >>> 12) * -324598899 >>> 13;
    }

    public static boolean id_9621(int var0, int var1) {
        return ((id_5041(var0, var1) + Thread.currentThread().hashCode()) * 853296089 & 1) != 0;
    }

    public static int id_5041(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 20);
        return ((var10000 ^ var10000 >>> 15) * -1049453985 ^ (var10000 ^ var10000 >>> 15) * -1049453985 >>> 13) * -1560198475
            ^ ((var10000 ^ var10000 >>> 15) * -1049453985 ^ (var10000 ^ var10000 >>> 15) * -1049453985 >>> 13) * -1560198475 >>> 15;
    }
}
