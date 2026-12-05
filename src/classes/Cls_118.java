package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_118 {
    private static final int Cls_787 = -855807661;
    private static final int id_2432 = 1629539284;

    private Cls_118() {
    }



    public static int id_2433(int var0, int var1) {
        return id_2434(var1 - var0 ^ 1066032000 ^ id_2432);
    }

    private static int id_2434(int var0) {
        return (
                ((var0 ^ Cls_787 ^ (var0 ^ Cls_787) >>> 16) * 1071894647 ^ (var0 ^ Cls_787 ^ (var0 ^ Cls_787) >>> 16) * 1071894647 >>> 15) * 642420349
                    ^ ((var0 ^ Cls_787 ^ (var0 ^ Cls_787) >>> 16) * 1071894647 ^ (var0 ^ Cls_787 ^ (var0 ^ Cls_787) >>> 16) * 1071894647 >>> 15) * 642420349 >>> 23
            )
            + id_2432;
    }

    public static int id_0931(int var0) {
        return id_2434(var0 ^ Cls_787 ^ System.identityHashCode(Cls_118.class) ^ (int)Thread.currentThread().getId() * -333870145);
    }
}
