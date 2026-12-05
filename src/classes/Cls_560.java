package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_560 {
    private static final int id_9046 = -1949010987;
    private static final int id_9047 = -1425787970;

    private Cls_560() {
    }



    public static int id_8219(int var0, int var1) {
        return id_9048(Integer.rotateRight(var0 * -1817288291 ^ var1, 7) ^ id_9047);
    }

    public static boolean id_7816(int var0, int var1) {
        return ((id_8219(var0, var1) ^ (int)System.nanoTime()) * -731473235 & 1) != 0;
    }

    public static int id_3272(int var0) {
        return id_9048((var0 ^ id_9046 ^ Cls_560.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }

    private static int id_9048(int var0) {
        return (
                ((var0 ^ id_9046 ^ (var0 ^ id_9046) >>> 12) * -1658363711 ^ (var0 ^ id_9046 ^ (var0 ^ id_9046) >>> 12) * -1658363711 >>> 16) * 1278579957
                    ^ ((var0 ^ id_9046 ^ (var0 ^ id_9046) >>> 12) * -1658363711 ^ (var0 ^ id_9046 ^ (var0 ^ id_9046) >>> 12) * -1658363711 >>> 16) * 1278579957 >>> 17
            )
            + id_9047;
    }
}
