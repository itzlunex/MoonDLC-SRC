package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_710 {
    private static final int id_10511 = 1123336170;
    private static final int id_4245 = 578711100;

    private Cls_710() {
    }



    public static int id_10512(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 16) * -1225680955 + id_4245 ^ id_10511;
        return ((var10000 ^ var10000 >>> 15) * 1668251751 ^ (var10000 ^ var10000 >>> 15) * 1668251751 >>> 10) * -847799227
            ^ ((var10000 ^ var10000 >>> 15) * 1668251751 ^ (var10000 ^ var10000 >>> 15) * 1668251751 >>> 10) * -847799227 >>> 14
            ^ id_4245;
    }

    public static int id_4979(int var0) {
        int var10000 = Integer.rotateRight(var0 * -865542089 - System.identityHashCode(Cls_710.class), 24) ^ id_10511;
        return ((var10000 ^ var10000 >>> 14) * 1318533681 ^ (var10000 ^ var10000 >>> 14) * 1318533681 >>> 7) * -1019922893
            ^ ((var10000 ^ var10000 >>> 14) * 1318533681 ^ (var10000 ^ var10000 >>> 14) * 1318533681 >>> 7) * -1019922893 >>> 21
            ^ id_4245;
    }

    public static boolean id_10513(int var0, int var1) {
        return ((id_10512(var0, var1) + Thread.currentThread().hashCode()) * 780945969 & 1) != 0;
    }
}
