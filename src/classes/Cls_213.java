package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_213 {
    private static final int id_4408 = 2039162779;
    private static final int id_4409 = -126497571;

    private Cls_213() {
    }



    public static int id_4410(int var0, int var1) {
        return id_4411((var1 ^ Integer.rotateLeft(var0, var1 & 20)) + id_4409 ^ id_4408);
    }

    private static int id_4411(int var0) {
        return (
                ((var0 ^ id_4408 ^ (var0 ^ id_4408) >>> 11) * -935932259 ^ (var0 ^ id_4408 ^ (var0 ^ id_4408) >>> 11) * -935932259 >>> 9) * -216159289
                    ^ ((var0 ^ id_4408 ^ (var0 ^ id_4408) >>> 11) * -935932259 ^ (var0 ^ id_4408 ^ (var0 ^ id_4408) >>> 11) * -935932259 >>> 9) * -216159289 >>> 14
            )
            + id_4409;
    }

    public static int id_4412(int var0) {
        return id_4411(var0 ^ System.identityHashCode(Cls_213.class) ^ (int)Thread.currentThread().getId() * -670547937 ^ id_4408);
    }

    public static boolean id_4413(int var0, int var1) {
        return ((id_4410(var0, var1) ^ (int)System.nanoTime()) * -1361817455 & 1) != 0;
    }
}
