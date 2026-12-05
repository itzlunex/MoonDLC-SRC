package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_778 {
    private Cls_778() {
    }



    public static int id_3077(int var0, int var1) {
        return id_11190(var1 ^ Integer.rotateLeft(var0, var1 & 15));
    }

    public static int id_8827(int var0) {
        return id_11190(var0 ^ System.identityHashCode(Cls_778.class) ^ (int)Thread.currentThread().getId() * 215304085);
    }

    private static int id_11190(int var0) {
        return ((var0 ^ var0 >>> 10) * -1857147051 ^ (var0 ^ var0 >>> 10) * -1857147051 >>> 20) * 93425797
            ^ ((var0 ^ var0 >>> 10) * -1857147051 ^ (var0 ^ var0 >>> 10) * -1857147051 >>> 20) * 93425797 >>> 17;
    }
}
