package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_594 {
    private static final int id_6086 = 1599277344;
    private static final int id_9349 = -1969307590;

    private Cls_594() {
    }



    public static int id_3021(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ id_6086) * 237219151 - System.identityHashCode(Cls_594.class), 8);
        return ((var10000 ^ var10000 >>> 12) * -77533377 ^ (var10000 ^ var10000 >>> 12) * -77533377 >>> 16) * 1436349753
            ^ ((var10000 ^ var10000 >>> 12) * -77533377 ^ (var10000 ^ var10000 >>> 12) * -77533377 >>> 16) * 1436349753 >>> 13;
    }

    public static int id_7659(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 15) * 190194667 ^ id_9349;
        return ((var10000 ^ var10000 >>> 9) * -192360497 ^ (var10000 ^ var10000 >>> 9) * -192360497 >>> 9) * -602690997
            ^ ((var10000 ^ var10000 >>> 9) * -192360497 ^ (var10000 ^ var10000 >>> 9) * -192360497 >>> 9) * -602690997 >>> 16;
    }
}
