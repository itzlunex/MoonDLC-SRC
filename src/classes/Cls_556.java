package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_556 {
    private Cls_556() {
    }



    public static int id_2646(int var0) {
        int var10000 = (var0 ^ Cls_556.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 13) * 1955790245 ^ (var10000 ^ var10000 >>> 13) * 1955790245 >>> 13) * 1952412783
            ^ ((var10000 ^ var10000 >>> 13) * 1955790245 ^ (var10000 ^ var10000 >>> 13) * 1955790245 >>> 13) * 1952412783 >>> 15;
    }

    public static boolean id_5837(int var0, int var1) {
        return ((id_8996(var0, var1) ^ (int)System.nanoTime()) * -1421067013 & 1) != 0;
    }

    public static int id_8996(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * -1821688851 ^ var1, 8);
        return ((var10000 ^ var10000 >>> 11) * -2061035977 ^ (var10000 ^ var10000 >>> 11) * -2061035977 >>> 11) * -1372180709
            ^ ((var10000 ^ var10000 >>> 11) * -2061035977 ^ (var10000 ^ var10000 >>> 11) * -2061035977 >>> 11) * -1372180709 >>> 15;
    }
}
