package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_360 {
    private static final int id_3923 = -1203770698;
    private static final int id_6322 = 880894481;

    private Cls_360() {
    }



    public static boolean id_5838(int var0, int var1) {
        return ((id_6323(var0, var1) + Thread.currentThread().hashCode()) * -569133451 & 1) != 0;
    }

    public static int id_6324(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 6) * 1577891205 ^ id_3923;
        return ((var10000 ^ var10000 >>> 15) * 885459887 ^ (var10000 ^ var10000 >>> 15) * 885459887 >>> 16) * -815472539
            ^ ((var10000 ^ var10000 >>> 15) * 885459887 ^ (var10000 ^ var10000 >>> 15) * 885459887 >>> 16) * -815472539 >>> 15
            ^ id_6322;
    }

    public static int id_6323(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 17)) + id_6322 ^ id_3923;
        return ((var10000 ^ var10000 >>> 9) * 1128725165 ^ (var10000 ^ var10000 >>> 9) * 1128725165 >>> 11) * 1212524071
            ^ ((var10000 ^ var10000 >>> 9) * 1128725165 ^ (var10000 ^ var10000 >>> 9) * 1128725165 >>> 11) * 1212524071 >>> 19
            ^ id_6322;
    }
}
