package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_237 {
    private static final int id_4865 = -1389355134;
    private static final int id_4866 = -1943902612;

    private Cls_237() {
    }



    public static int id_4867(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 4) * -1499228579 ^ id_4865;
        return ((var10000 ^ var10000 >>> 17) * -323887031 ^ (var10000 ^ var10000 >>> 17) * -323887031 >>> 11) * -190501553
            ^ ((var10000 ^ var10000 >>> 17) * -323887031 ^ (var10000 ^ var10000 >>> 17) * -323887031 >>> 11) * -190501553 >>> 19
            ^ id_4866;
    }

    public static int id_4868(int var0, int var1) {
        int var10000 = (var1 ^ Integer.rotateLeft(var0, var1 & 20)) + id_4866 ^ id_4865;
        return ((var10000 ^ var10000 >>> 9) * 968160423 ^ (var10000 ^ var10000 >>> 9) * 968160423 >>> 11) * -1261726289
            ^ ((var10000 ^ var10000 >>> 9) * 968160423 ^ (var10000 ^ var10000 >>> 9) * 968160423 >>> 11) * -1261726289 >>> 23
            ^ id_4866;
    }
}
