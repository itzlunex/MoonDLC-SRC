package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_509 {
    private Cls_509() {
    }



    public static int id_4111(int var0) {
        int var10000 = Integer.rotateRight(var0 * -1825953235 - System.identityHashCode(Cls_509.class), 16);
        return ((var10000 ^ var10000 >>> 18) * -661745811 ^ (var10000 ^ var10000 >>> 18) * -661745811 >>> 7) * 1347846047
            ^ ((var10000 ^ var10000 >>> 18) * -661745811 ^ (var10000 ^ var10000 >>> 18) * -661745811 >>> 7) * 1347846047 >>> 19;
    }

    public static int id_8486(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 12);
        return ((var10000 ^ var10000 >>> 10) * 725355525 ^ (var10000 ^ var10000 >>> 10) * 725355525 >>> 12) * -2095429569
            ^ ((var10000 ^ var10000 >>> 10) * 725355525 ^ (var10000 ^ var10000 >>> 10) * 725355525 >>> 12) * -2095429569 >>> 22;
    }
}
