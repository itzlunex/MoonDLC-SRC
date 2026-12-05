package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_380 {
    private static final int id_6608 = -1895313205;
    private static final int id_6609 = -1771453576;

    private Cls_380() {
    }



    public static int id_6466(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 5)) + id_6609 ^ id_6608;
        return ((var10000 ^ var10000 >>> 16) * 1332794745 ^ (var10000 ^ var10000 >>> 16) * 1332794745 >>> 17) * 1968830845
            ^ ((var10000 ^ var10000 >>> 16) * 1332794745 ^ (var10000 ^ var10000 >>> 16) * 1332794745 >>> 17) * 1968830845 >>> 20
            ^ id_6609;
    }

    public static int id_6610(int var0) {
        int var10000 = (var0 ^ Cls_380.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_6608;
        return ((var10000 ^ var10000 >>> 11) * 130950681 ^ (var10000 ^ var10000 >>> 11) * 130950681 >>> 11) * 747139047
            ^ ((var10000 ^ var10000 >>> 11) * 130950681 ^ (var10000 ^ var10000 >>> 11) * 130950681 >>> 11) * 747139047 >>> 16
            ^ id_6609;
    }

    public static boolean id_5577(int var0, int var1) {
        return ((id_6466(var0, var1) ^ (int)System.nanoTime()) * -83911793 & 1) != 0;
    }
}
