package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_317 {
    private static final int id_5685 = 395975675;
    private static final int Cls_546 = -444142698;

    private Cls_317() {
    }



    public static int id_5757(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ id_5685) * 58121163 - System.identityHashCode(Cls_317.class), 22);
        return ((var10000 ^ var10000 >>> 12) * 56925797 ^ (var10000 ^ var10000 >>> 12) * 56925797 >>> 7) * -707237429
            ^ ((var10000 ^ var10000 >>> 12) * 56925797 ^ (var10000 ^ var10000 >>> 12) * 56925797 >>> 7) * -707237429 >>> 21;
    }

    public static boolean id_5758(int var0, int var1) {
        return ((Cls_832(var0, var1) + Thread.currentThread().hashCode()) * -150212165 & 1) != 0;
    }

    public static int Cls_832(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 10) ^ Cls_546;
        return ((var10000 ^ var10000 >>> 15) * 628397583 ^ (var10000 ^ var10000 >>> 15) * 628397583 >>> 18) * -1133064299
            ^ ((var10000 ^ var10000 >>> 15) * 628397583 ^ (var10000 ^ var10000 >>> 15) * 628397583 >>> 18) * -1133064299 >>> 12;
    }
}
