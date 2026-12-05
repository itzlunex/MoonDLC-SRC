package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_229 {
    private static final int id_4706 = 551510779;
    private static final int id_4707 = -1909097084;

    private Cls_229() {
    }



    public static int id_4708(int var0) {
        return id_4709(Integer.rotateRight((var0 ^ id_4706) * 542616181 - System.identityHashCode(Cls_229.class), 10));
    }

    private static int id_4709(int var0) {
        return (
                ((var0 ^ id_4706 ^ (var0 ^ id_4706) >>> 7) * 1415623829 ^ (var0 ^ id_4706 ^ (var0 ^ id_4706) >>> 7) * 1415623829 >>> 15) * -440996747
                    ^ ((var0 ^ id_4706 ^ (var0 ^ id_4706) >>> 7) * 1415623829 ^ (var0 ^ id_4706 ^ (var0 ^ id_4706) >>> 7) * 1415623829 >>> 15) * -440996747 >>> 13
            )
            + id_4707;
    }

    public static boolean id_4710(int var0, int var1) {
        return ((id_4711(var0, var1) + Thread.currentThread().hashCode()) * -1208541489 & 1) != 0;
    }

    public static int id_4711(int var0, int var1) {
        return id_4709(var0 + var1 ^ Integer.rotateLeft(var0, 6) ^ id_4707);
    }
}
