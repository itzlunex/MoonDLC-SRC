package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_406 {
    private static final int id_3094 = -45851744;
    private static final int id_7006 = -572421484;

    private Cls_406() {
    }



    public static int id_7007(int var0, int var1) {
        return id_7008((var0 + var1 ^ Integer.rotateLeft(var0, 4)) + id_7006 ^ id_3094);
    }

    private static int id_7008(int var0) {
        return (
                ((var0 ^ id_3094 ^ (var0 ^ id_3094) >>> 8) * 1984808281 ^ (var0 ^ id_3094 ^ (var0 ^ id_3094) >>> 8) * 1984808281 >>> 12) * -246500665
                    ^ ((var0 ^ id_3094 ^ (var0 ^ id_3094) >>> 8) * 1984808281 ^ (var0 ^ id_3094 ^ (var0 ^ id_3094) >>> 8) * 1984808281 >>> 12) * -246500665 >>> 16
            )
            + id_7006;
    }

    public static int id_7009(int var0) {
        return id_7008((var0 ^ Cls_406.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_3094);
    }
}
