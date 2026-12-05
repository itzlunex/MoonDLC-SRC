package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_318 {
    private static final int id_5216 = 862975200;
    private static final int id_2181 = -1851151929;

    private Cls_318() {
    }



    public static boolean id_4346(int var0, int var1) {
        return ((id_4389(var0, var1) + Thread.currentThread().hashCode()) * 672658143 & 1) != 0;
    }

    public static int id_4323(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 21) * -1255439087 ^ id_5216;
        return ((var10000 ^ var10000 >>> 18) * -1263263855 ^ (var10000 ^ var10000 >>> 18) * -1263263855 >>> 14) * -1004789217
            ^ ((var10000 ^ var10000 >>> 18) * -1263263855 ^ (var10000 ^ var10000 >>> 18) * -1263263855 >>> 14) * -1004789217 >>> 22
            ^ id_2181;
    }

    public static int id_4389(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 20)) + id_2181 ^ id_5216;
        return ((var10000 ^ var10000 >>> 9) * -1589331135 ^ (var10000 ^ var10000 >>> 9) * -1589331135 >>> 17) * -1811287449
            ^ ((var10000 ^ var10000 >>> 9) * -1589331135 ^ (var10000 ^ var10000 >>> 9) * -1589331135 >>> 17) * -1811287449 >>> 23
            ^ id_2181;
    }
}
