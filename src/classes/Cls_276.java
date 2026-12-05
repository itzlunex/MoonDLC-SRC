package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_276 {
    private static final int id_5393 = 497338947;
    private static final int id_5394 = -1597614849;

    private Cls_276() {
    }



    public static boolean id_2972(int var0, int var1) {
        return ((id_5395(var0, var1) ^ (int)System.nanoTime()) * -1087963227 & 1) != 0;
    }

    public static int Cls_816(int var0) {
        int var10000 = var0 ^ id_5393 ^ System.identityHashCode(Cls_276.class) ^ (int)Thread.currentThread().getId() * 723963953;
        return ((var10000 ^ var10000 >>> 15) * 105807561 ^ (var10000 ^ var10000 >>> 15) * 105807561 >>> 7) * 815423699
            ^ ((var10000 ^ var10000 >>> 15) * 105807561 ^ (var10000 ^ var10000 >>> 15) * 105807561 >>> 7) * 815423699 >>> 21;
    }

    public static int id_5395(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 777664333 ^ var1, 12) ^ id_5394;
        return ((var10000 ^ var10000 >>> 14) * -654452619 ^ (var10000 ^ var10000 >>> 14) * -654452619 >>> 11) * 1914318959
            ^ ((var10000 ^ var10000 >>> 14) * -654452619 ^ (var10000 ^ var10000 >>> 14) * -654452619 >>> 11) * 1914318959 >>> 22;
    }
}
