package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_098 {
    private static final int id_2000 = -36605862;
    private static final int id_2001 = 69279842;

    private Cls_098() {
    }



    public static boolean id_2002(int var0, int var1) {
        return ((id_2003(var0, var1) + Thread.currentThread().hashCode()) * -436206597 & 1) != 0;
    }

    public static int id_2004(int var0) {
        return ModernClickGUIModule(Integer.rotateRight(var0 * -910774625 - System.identityHashCode(Cls_098.class), 14) ^ id_2000);
    }

    private static int ModernClickGUIModule(int var0) {
        return (
                ((var0 ^ id_2000 ^ (var0 ^ id_2000) >>> 16) * 294056371 ^ (var0 ^ id_2000 ^ (var0 ^ id_2000) >>> 16) * 294056371 >>> 12) * 1740493997
                    ^ ((var0 ^ id_2000 ^ (var0 ^ id_2000) >>> 16) * 294056371 ^ (var0 ^ id_2000 ^ (var0 ^ id_2000) >>> 16) * 294056371 >>> 12) * 1740493997 >>> 22
            )
            + id_2001;
    }

    public static int id_2003(int var0, int var1) {
        return ModernClickGUIModule((var1 - var0 ^ 896228466) + id_2001 ^ id_2000);
    }
}
