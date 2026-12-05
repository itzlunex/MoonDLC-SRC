package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_296 {
    private static final int id_1700 = -388773726;
    private static final int id_5530 = -941057879;

    private Cls_296() {
    }



    public static int id_1536(int var0) {
        return id_5531(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 9) * 1777280069 ^ id_1700);
    }

    private static int id_5531(int var0) {
        return (
                ((var0 ^ id_1700 ^ (var0 ^ id_1700) >>> 8) * 19979345 ^ (var0 ^ id_1700 ^ (var0 ^ id_1700) >>> 8) * 19979345 >>> 10) * -709818285
                    ^ ((var0 ^ id_1700 ^ (var0 ^ id_1700) >>> 8) * 19979345 ^ (var0 ^ id_1700 ^ (var0 ^ id_1700) >>> 8) * 19979345 >>> 10) * -709818285 >>> 14
            )
            + id_5530;
    }

    public static int id_5532(int var0, int var1) {
        return id_5531(Integer.rotateRight(var0 * -1157999631 ^ var1, 11) + id_5530 ^ id_1700);
    }
}
