package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_056 {
    private Cls_056() {
    }



    public static int id_1183(int var0) {
        int var10000 = Integer.rotateRight(var0 * -345851853 - System.identityHashCode(Cls_056.class), 19);
        return ((var10000 ^ var10000 >>> 11) * -1290833021 ^ (var10000 ^ var10000 >>> 11) * -1290833021 >>> 8) * -1345133607
            ^ ((var10000 ^ var10000 >>> 11) * -1290833021 ^ (var10000 ^ var10000 >>> 11) * -1290833021 >>> 8) * -1345133607 >>> 16;
    }

    public static int id_1184(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 778774707 ^ var1, 14);
        return ((var10000 ^ var10000 >>> 8) * 1414495945 ^ (var10000 ^ var10000 >>> 8) * 1414495945 >>> 12) * 1780145533
            ^ ((var10000 ^ var10000 >>> 8) * 1414495945 ^ (var10000 ^ var10000 >>> 8) * 1414495945 >>> 12) * 1780145533 >>> 12;
    }

    public static boolean id_1185(int var0, int var1) {
        return ((id_1184(var0, var1) + Thread.currentThread().hashCode()) * -1548836139 & 1) != 0;
    }
}
