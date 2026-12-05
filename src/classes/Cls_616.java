package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_616 {
    private static final int id_3309 = 432879960;
    private static final int id_0939 = -2060620953;

    private Cls_616() {
    }



    private static int id_9549(int var0) {
        return (
                ((var0 ^ id_3309 ^ (var0 ^ id_3309) >>> 16) * 2145368751 ^ (var0 ^ id_3309 ^ (var0 ^ id_3309) >>> 16) * 2145368751 >>> 15) * 377593217
                    ^ ((var0 ^ id_3309 ^ (var0 ^ id_3309) >>> 16) * 2145368751 ^ (var0 ^ id_3309 ^ (var0 ^ id_3309) >>> 16) * 2145368751 >>> 15) * 377593217 >>> 11
            )
            + id_0939;
    }

    public static int id_8816(int var0, int var1) {
        return id_9549(var0 + var1 ^ Integer.rotateLeft(var0, 12) ^ id_0939);
    }

    public static int id_5397(int var0) {
        return id_9549(Integer.rotateRight((var0 ^ id_3309) * 1174779963 - System.identityHashCode(Cls_616.class), 26));
    }
}
