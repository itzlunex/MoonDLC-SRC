package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_634 {
    private Cls_634() {
    }



    public static int id_1206(int var0) {
        int var10000 = (var0 ^ Cls_634.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 14) * -1326139345 ^ (var10000 ^ var10000 >>> 14) * -1326139345 >>> 7) * 1955524823
            ^ ((var10000 ^ var10000 >>> 14) * -1326139345 ^ (var10000 ^ var10000 >>> 14) * -1326139345 >>> 7) * 1955524823 >>> 17;
    }

    public static int id_1531(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 15) * 1489030071;
        return ((var10000 ^ var10000 >>> 17) * 715353635 ^ (var10000 ^ var10000 >>> 17) * 715353635 >>> 14) * -1936642977
            ^ ((var10000 ^ var10000 >>> 17) * 715353635 ^ (var10000 ^ var10000 >>> 17) * 715353635 >>> 14) * -1936642977 >>> 12;
    }

    public static boolean id_6971(int var0, int var1) {
        return ((id_1531(var0, var1) ^ (int)System.nanoTime()) * 1227124895 & 1) != 0;
    }
}
