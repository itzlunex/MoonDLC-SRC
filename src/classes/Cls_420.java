package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_420 {
    private static final int id_7163 = -443184758;
    private static final int id_7164 = 2065488546;

    private Cls_420() {
    }



    public static int id_7165(int var0) {
        int var10000 = Integer.rotateRight(var0 * -57382705 - System.identityHashCode(Cls_420.class), 22) ^ id_7163;
        return ((var10000 ^ var10000 >>> 15) * -1462624445 ^ (var10000 ^ var10000 >>> 15) * -1462624445 >>> 13) * -960449681
            ^ ((var10000 ^ var10000 >>> 15) * -1462624445 ^ (var10000 ^ var10000 >>> 15) * -1462624445 >>> 13) * -960449681 >>> 20
            ^ id_7164;
    }

    public static int id_7166(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 21)) + id_7164 ^ id_7163;
        return ((var10000 ^ var10000 >>> 10) * 10434563 ^ (var10000 ^ var10000 >>> 10) * 10434563 >>> 9) * -1704924911
            ^ ((var10000 ^ var10000 >>> 10) * 10434563 ^ (var10000 ^ var10000 >>> 10) * 10434563 >>> 9) * -1704924911 >>> 20
            ^ id_7164;
    }
}
