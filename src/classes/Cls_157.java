package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_157 {
    private Cls_157() {
    }



    public static int id_2963(int var0, int var1) {
        return Cls_185(Integer.rotateLeft(var0 ^ var1, 17) * -97499131);
    }

    public static int id_2964(int var0) {
        return Cls_185(Integer.rotateRight(var0 * -1044619083 - System.identityHashCode(Cls_157.class), 13));
    }

    private static int Cls_185(int var0) {
        return ((var0 ^ var0 >>> 7) * 83281179 ^ (var0 ^ var0 >>> 7) * 83281179 >>> 12) * -1682851631
            ^ ((var0 ^ var0 >>> 7) * 83281179 ^ (var0 ^ var0 >>> 7) * 83281179 >>> 12) * -1682851631 >>> 19;
    }

    public static boolean LineGlyphsModule(int var0, int var1) {
        return ((id_2963(var0, var1) + Thread.currentThread().hashCode()) * 580851831 & 1) != 0;
    }
}
