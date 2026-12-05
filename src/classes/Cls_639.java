package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_639 {
    private Cls_639() {
    }



    public static int id_4936(int var0) {
        return id_8360(var0 ^ System.identityHashCode(Cls_639.class) ^ (int)Thread.currentThread().getId() * -521869109);
    }

    private static int id_8360(int var0) {
        return ((var0 ^ var0 >>> 10) * 146773689 ^ (var0 ^ var0 >>> 10) * 146773689 >>> 11) * 1625018327
            ^ ((var0 ^ var0 >>> 10) * 146773689 ^ (var0 ^ var0 >>> 10) * 146773689 >>> 11) * 1625018327 >>> 13;
    }

    public static int id_9656(int var0, int var1) {
        return id_8360(var1 ^ Integer.rotateLeft(var0, var1 & 21));
    }

    public static boolean id_6603(int var0, int var1) {
        return ((id_9656(var0, var1) ^ (int)System.nanoTime()) * 1611965535 & 1) != 0;
    }
}
