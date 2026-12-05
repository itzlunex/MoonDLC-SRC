package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_103 {
    private static final int id_0437 = 115917149;
    private static final int id_2031 = -350012041;

    private Cls_103() {
    }



    public static int id_2032(int var0) {
        return id_2033(Integer.rotateRight(var0 * 1197341071 - System.identityHashCode(Cls_103.class), 6) ^ id_0437);
    }

    public static int id_2034(int var0, int var1) {
        return id_2033((var1 - var0 ^ 1363399526) + id_2031 ^ id_0437);
    }

    private static int id_2033(int var0) {
        return (
                ((var0 ^ id_0437 ^ (var0 ^ id_0437) >>> 11) * -182899971 ^ (var0 ^ id_0437 ^ (var0 ^ id_0437) >>> 11) * -182899971 >>> 17) * -677295015
                    ^ ((var0 ^ id_0437 ^ (var0 ^ id_0437) >>> 11) * -182899971 ^ (var0 ^ id_0437 ^ (var0 ^ id_0437) >>> 11) * -182899971 >>> 17) * -677295015 >>> 11
            )
            + id_2031;
    }
}
