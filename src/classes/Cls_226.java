package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_226 {
    private Cls_226() {
    }



    public static int BlockESPModule(int var0) {
        return id_4647(Integer.rotateRight(var0 * -345841947 - System.identityHashCode(Cls_226.class), 6));
    }

    public static boolean id_4648(int var0, int var1) {
        return ((id_4649(var0, var1) + Thread.currentThread().hashCode()) * 496201259 & 1) != 0;
    }

    private static int id_4647(int var0) {
        return ((var0 ^ var0 >>> 12) * 107756283 ^ (var0 ^ var0 >>> 12) * 107756283 >>> 10) * 378019771
            ^ ((var0 ^ var0 >>> 12) * 107756283 ^ (var0 ^ var0 >>> 12) * 107756283 >>> 10) * 378019771 >>> 11;
    }

    public static int id_4649(int var0, int var1) {
        return id_4647(Integer.rotateLeft(var0 ^ var1, 15) * -1671343211);
    }
}
