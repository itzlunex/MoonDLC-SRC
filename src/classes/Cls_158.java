package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_158 {
    private static final int id_2982 = 1373216398;
    private static final int id_2983 = 1504808598;

    private Cls_158() {
    }



    public static int id_0164(int var0) {
        int var10000 = Integer.rotateRight(var0 * -1770599183 - System.identityHashCode(Cls_158.class), 8) ^ id_2982;
        return ((var10000 ^ var10000 >>> 18) * -2015881929 ^ (var10000 ^ var10000 >>> 18) * -2015881929 >>> 11) * -836399823
            ^ ((var10000 ^ var10000 >>> 18) * -2015881929 ^ (var10000 ^ var10000 >>> 18) * -2015881929 >>> 11) * -836399823 >>> 17
            ^ id_2983;
    }

    public static int id_2984(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 12)) + id_2983 ^ id_2982;
        return ((var10000 ^ var10000 >>> 12) * -867574085 ^ (var10000 ^ var10000 >>> 12) * -867574085 >>> 18) * 1773118291
            ^ ((var10000 ^ var10000 >>> 12) * -867574085 ^ (var10000 ^ var10000 >>> 12) * -867574085 >>> 18) * 1773118291 >>> 18
            ^ id_2983;
    }
}
