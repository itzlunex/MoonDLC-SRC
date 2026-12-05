package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_536 {
    private static final int id_8704 = -316028990;
    private static final int id_8705 = -1293921533;

    private Cls_536() {
    }



    public static int id_5587(int var0) {
        int var10000 = (var0 ^ Cls_536.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_8704;
        return ((var10000 ^ var10000 >>> 17) * -1166088255 ^ (var10000 ^ var10000 >>> 17) * -1166088255 >>> 10) * 573541185
            ^ ((var10000 ^ var10000 >>> 17) * -1166088255 ^ (var10000 ^ var10000 >>> 17) * -1166088255 >>> 10) * 573541185 >>> 17
            ^ id_8705;
    }

    public static int id_8706(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 1282342755 ^ var1, 15) + id_8705 ^ id_8704;
        return ((var10000 ^ var10000 >>> 9) * 1553993431 ^ (var10000 ^ var10000 >>> 9) * 1553993431 >>> 10) * 794346799
            ^ ((var10000 ^ var10000 >>> 9) * 1553993431 ^ (var10000 ^ var10000 >>> 9) * 1553993431 >>> 10) * 794346799 >>> 22
            ^ id_8705;
    }

    public static boolean id_8707(int var0, int var1) {
        return ((id_8706(var0, var1) ^ (int)System.nanoTime()) * 1400509811 & 1) != 0;
    }
}
