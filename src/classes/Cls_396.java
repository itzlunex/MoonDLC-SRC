package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_396 {
    private static final int id_6949 = -1737644737;
    private static final int Cls_390 = 428992861;

    private Cls_396() {
    }



    public static boolean id_6950(int var0, int var1) {
        return ((id_6951(var0, var1) ^ (int)System.nanoTime()) * -683979801 & 1) != 0;
    }

    private static int id_5400(int var0) {
        return (
                ((var0 ^ id_6949 ^ (var0 ^ id_6949) >>> 11) * 465823689 ^ (var0 ^ id_6949 ^ (var0 ^ id_6949) >>> 11) * 465823689 >>> 19) * -577833155
                    ^ ((var0 ^ id_6949 ^ (var0 ^ id_6949) >>> 11) * 465823689 ^ (var0 ^ id_6949 ^ (var0 ^ id_6949) >>> 11) * 465823689 >>> 19) * -577833155 >>> 14
            )
            + Cls_390;
    }

    public static int id_6951(int var0, int var1) {
        return id_5400(Integer.rotateRight(var0 * 2108642697 ^ var1, 11) ^ Cls_390);
    }

    public static int id_6952(int var0) {
        return id_5400((var0 ^ id_6949 ^ Cls_396.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }
}
