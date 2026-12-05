package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_197 {
    private static final int id_3674 = 1548491299;
    private static final int id_3877 = 550014285;

    private Cls_197() {
    }



    public static boolean id_3878(int var0, int var1) {
        return ((Cls_821(var0, var1) + Thread.currentThread().hashCode()) * -226767123 & 1) != 0;
    }

    public static int Cls_821(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 10)) + id_3877 ^ id_3674;
        return ((var10000 ^ var10000 >>> 17) * -1939832943 ^ (var10000 ^ var10000 >>> 17) * -1939832943 >>> 18) * 117736827
            ^ ((var10000 ^ var10000 >>> 17) * -1939832943 ^ (var10000 ^ var10000 >>> 17) * -1939832943 >>> 18) * 117736827 >>> 19
            ^ id_3877;
    }

    public static int id_3879(int var0) {
        int var10000 = Integer.rotateRight(var0 * -358752055 - System.identityHashCode(Cls_197.class), 17) ^ id_3674;
        return ((var10000 ^ var10000 >>> 12) * 1464914093 ^ (var10000 ^ var10000 >>> 12) * 1464914093 >>> 16) * 1817667925
            ^ ((var10000 ^ var10000 >>> 12) * 1464914093 ^ (var10000 ^ var10000 >>> 12) * 1464914093 >>> 16) * 1817667925 >>> 14
            ^ id_3877;
    }
}
