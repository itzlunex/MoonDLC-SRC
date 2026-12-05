package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_302 {
    private static final int id_1958 = 1594671678;
    private static final int id_5583 = -1283136838;

    private Cls_302() {
    }



    public static int id_2903(int var0) {
        return id_5584(Integer.rotateRight((var0 ^ id_1958) * 454572355 - System.identityHashCode(Cls_302.class), 13));
    }

    private static int id_5584(int var0) {
        return (
                ((var0 ^ id_1958 ^ (var0 ^ id_1958) >>> 10) * -133352997 ^ (var0 ^ id_1958 ^ (var0 ^ id_1958) >>> 10) * -133352997 >>> 17) * -529562047
                    ^ ((var0 ^ id_1958 ^ (var0 ^ id_1958) >>> 10) * -133352997 ^ (var0 ^ id_1958 ^ (var0 ^ id_1958) >>> 10) * -133352997 >>> 17) * -529562047 >>> 21
            )
            + id_5583;
    }

    public static int id_5585(int var0, int var1) {
        return id_5584(var0 + var1 ^ Integer.rotateLeft(var0, 3) ^ id_5583);
    }
}
