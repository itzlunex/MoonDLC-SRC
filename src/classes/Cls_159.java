package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_159 {
    private static final int id_2985 = -1147420359;
    private static final int ChamsModule = -256824338;

    private Cls_159() {
    }



    public static int id_2986(int var0, int var1) {
        return id_2987(Integer.rotateLeft(var0 ^ var1, 12) * 1835548329 + ChamsModule ^ id_2985);
    }

    public static int id_2988(int var0) {
        return id_2987(Integer.rotateRight(var0 * 680997093 - System.identityHashCode(Cls_159.class), 12) ^ id_2985);
    }

    private static int id_2987(int var0) {
        return (
                ((var0 ^ id_2985 ^ (var0 ^ id_2985) >>> 14) * -704482813 ^ (var0 ^ id_2985 ^ (var0 ^ id_2985) >>> 14) * -704482813 >>> 10) * 1382821753
                    ^ ((var0 ^ id_2985 ^ (var0 ^ id_2985) >>> 14) * -704482813 ^ (var0 ^ id_2985 ^ (var0 ^ id_2985) >>> 14) * -704482813 >>> 10) * 1382821753 >>> 22
            )
            + ChamsModule;
    }
}
