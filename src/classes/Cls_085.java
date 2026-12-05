package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_085 {
    private static final int id_1727 = 1427581054;
    private static final int id_1728 = -1760884980;

    private Cls_085() {
    }



    public static int id_1729(int var0, int var1) {
        return id_1730(var1 - var0 ^ -341568565 ^ id_1728);
    }

    public static int id_1731(int var0) {
        return id_1730(var0 ^ id_1727 ^ System.identityHashCode(Cls_085.class) ^ (int)Thread.currentThread().getId() * -1855660969);
    }

    private static int id_1730(int var0) {
        return (
                ((var0 ^ id_1727 ^ (var0 ^ id_1727) >>> 16) * 1760401165 ^ (var0 ^ id_1727 ^ (var0 ^ id_1727) >>> 16) * 1760401165 >>> 10) * 822678087
                    ^ ((var0 ^ id_1727 ^ (var0 ^ id_1727) >>> 16) * 1760401165 ^ (var0 ^ id_1727 ^ (var0 ^ id_1727) >>> 16) * 1760401165 >>> 10) * 822678087 >>> 22
            )
            + id_1728;
    }
}
