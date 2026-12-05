package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_516 {
    private static final int id_8510 = 560166317;
    private static final int id_4758 = -1893592991;

    private Cls_516() {
    }



    public static int id_7426(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ id_8510) * 1113382827 - System.identityHashCode(Cls_516.class), 26);
        return ((var10000 ^ var10000 >>> 15) * 747900515 ^ (var10000 ^ var10000 >>> 15) * 747900515 >>> 8) * 347408841
            ^ ((var10000 ^ var10000 >>> 15) * 747900515 ^ (var10000 ^ var10000 >>> 15) * 747900515 >>> 8) * 347408841 >>> 17;
    }

    public static boolean id_7024(int var0, int var1) {
        return ((id_0963(var0, var1) + Thread.currentThread().hashCode()) * -731717521 & 1) != 0;
    }

    public static int id_0963(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 19) ^ id_4758;
        return ((var10000 ^ var10000 >>> 14) * -1241630609 ^ (var10000 ^ var10000 >>> 14) * -1241630609 >>> 13) * -1628505099
            ^ ((var10000 ^ var10000 >>> 14) * -1241630609 ^ (var10000 ^ var10000 >>> 14) * -1241630609 >>> 13) * -1628505099 >>> 23;
    }
}
