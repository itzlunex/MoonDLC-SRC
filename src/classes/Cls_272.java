package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_272 {
    private static final int id_0504 = 527043184;
    private static final int id_5315 = 1126989471;

    private Cls_272() {
    }



    public static boolean id_5316(int var0, int var1) {
        return ((id_5317(var0, var1) + Thread.currentThread().hashCode()) * -1776489033 & 1) != 0;
    }

    public static int id_0540(int var0) {
        return VisualRangeModule(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 22) * 1186884259 ^ id_0504);
    }

    private static int VisualRangeModule(int var0) {
        return (
                ((var0 ^ id_0504 ^ (var0 ^ id_0504) >>> 9) * -935988629 ^ (var0 ^ id_0504 ^ (var0 ^ id_0504) >>> 9) * -935988629 >>> 13) * -1631544331
                    ^ ((var0 ^ id_0504 ^ (var0 ^ id_0504) >>> 9) * -935988629 ^ (var0 ^ id_0504 ^ (var0 ^ id_0504) >>> 9) * -935988629 >>> 13) * -1631544331 >>> 21
            )
            + id_5315;
    }

    public static int id_5317(int var0, int var1) {
        return VisualRangeModule(Integer.rotateRight(var0 * 1710813001 ^ var1, 14) + id_5315 ^ id_0504);
    }
}
