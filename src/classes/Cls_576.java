package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_576 {
    private Cls_576() {
    }



    public static int id_4991(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 7);
        return ((var10000 ^ var10000 >>> 10) * 1502695769 ^ (var10000 ^ var10000 >>> 10) * 1502695769 >>> 15) * -1166149143
            ^ ((var10000 ^ var10000 >>> 10) * 1502695769 ^ (var10000 ^ var10000 >>> 10) * 1502695769 >>> 15) * -1166149143 >>> 21;
    }

    public static int id_6052(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 5) * 1603099809;
        return ((var10000 ^ var10000 >>> 12) * 1044909035 ^ (var10000 ^ var10000 >>> 12) * 1044909035 >>> 7) * -322208201
            ^ ((var10000 ^ var10000 >>> 12) * 1044909035 ^ (var10000 ^ var10000 >>> 12) * 1044909035 >>> 7) * -322208201 >>> 21;
    }

    public static boolean id_9211(int var0, int var1) {
        return ((id_4991(var0, var1) + Thread.currentThread().hashCode()) * 521040747 & 1) != 0;
    }
}
