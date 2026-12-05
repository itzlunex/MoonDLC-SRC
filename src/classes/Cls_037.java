package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_037 {
    private static final int id_0963 = 1670867559;
    private static final int id_0964 = -44319417;

    private Cls_037() {
    }



    public static int Cls_558(int var0, int var1) {
        return id_0965(var0 + var1 ^ Integer.rotateLeft(var0, 3) ^ id_0964);
    }

    public static int id_0966(int var0) {
        return id_0965(Integer.rotateRight((var0 ^ id_0963) * 414469847 - System.identityHashCode(Cls_037.class), 15));
    }

    private static int id_0965(int var0) {
        return (
                ((var0 ^ id_0963 ^ (var0 ^ id_0963) >>> 15) * 189237629 ^ (var0 ^ id_0963 ^ (var0 ^ id_0963) >>> 15) * 189237629 >>> 9) * 611933099
                    ^ ((var0 ^ id_0963 ^ (var0 ^ id_0963) >>> 15) * 189237629 ^ (var0 ^ id_0963 ^ (var0 ^ id_0963) >>> 15) * 189237629 >>> 9) * 611933099 >>> 16
            )
            + id_0964;
    }
}
