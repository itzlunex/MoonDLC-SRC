package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_382 {
    private Cls_382() {
    }



    private static int id_6621(int var0) {
        return ((var0 ^ var0 >>> 8) * -1354117355 ^ (var0 ^ var0 >>> 8) * -1354117355 >>> 18) * 537384505
            ^ ((var0 ^ var0 >>> 8) * -1354117355 ^ (var0 ^ var0 >>> 8) * -1354117355 >>> 18) * 537384505 >>> 16;
    }

    public static int id_0826(int var0) {
        return id_6621(Integer.rotateRight(var0 * -367674765 - System.identityHashCode(Cls_382.class), 23));
    }

    public static int id_6622(int var0, int var1) {
        return id_6621(Integer.rotateLeft(var0 ^ var1, 15) * 1113293937);
    }
}
