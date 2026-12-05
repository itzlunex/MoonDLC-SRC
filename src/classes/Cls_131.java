package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_131 {
    private Cls_131() {
    }



    public static int id_2677(int var0, int var1) {
        return id_2678(Integer.rotateLeft(var0 ^ var1, 13) * -1692030981);
    }

    private static int id_2678(int var0) {
        return ((var0 ^ var0 >>> 10) * -1323743303 ^ (var0 ^ var0 >>> 10) * -1323743303 >>> 9) * -610797743
            ^ ((var0 ^ var0 >>> 10) * -1323743303 ^ (var0 ^ var0 >>> 10) * -1323743303 >>> 9) * -610797743 >>> 22;
    }

    public static boolean id_2679(int var0, int var1) {
        return ((id_2677(var0, var1) + Thread.currentThread().hashCode()) * -1008554763 & 1) != 0;
    }

    public static int ModuleBase(int var0) {
        return id_2678(Integer.rotateRight(var0 * -502685649 - System.identityHashCode(Cls_131.class), 8));
    }
}
