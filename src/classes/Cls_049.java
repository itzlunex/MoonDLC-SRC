package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_049 {
    private static final int Cls_172 = -2076914319;
    private static final int id_1071 = 1795777738;

    private Cls_049() {
    }



    public static int id_1072(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ Cls_172) * 16175439 - System.identityHashCode(Cls_049.class), 24);
        return ((var10000 ^ var10000 >>> 13) * -245649539 ^ (var10000 ^ var10000 >>> 13) * -245649539 >>> 10) * 160094057
            ^ ((var10000 ^ var10000 >>> 13) * -245649539 ^ (var10000 ^ var10000 >>> 13) * -245649539 >>> 10) * 160094057 >>> 14;
    }

    public static int id_1073(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 13) ^ id_1071;
        return ((var10000 ^ var10000 >>> 16) * -1636196101 ^ (var10000 ^ var10000 >>> 16) * -1636196101 >>> 18) * 1693078463
            ^ ((var10000 ^ var10000 >>> 16) * -1636196101 ^ (var10000 ^ var10000 >>> 16) * -1636196101 >>> 18) * 1693078463 >>> 22;
    }
}
