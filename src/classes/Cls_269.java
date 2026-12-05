package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_269 {
    private Cls_269() {
    }



    public static int id_5251(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 19);
        return ((var10000 ^ var10000 >>> 10) * 762513855 ^ (var10000 ^ var10000 >>> 10) * 762513855 >>> 14) * -72204511
            ^ ((var10000 ^ var10000 >>> 10) * 762513855 ^ (var10000 ^ var10000 >>> 10) * 762513855 >>> 14) * -72204511 >>> 18;
    }

    public static int id_5252(int var0) {
        int var10000 = (var0 ^ Cls_269.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 13) * 1293812741 ^ (var10000 ^ var10000 >>> 13) * 1293812741 >>> 16) * 1102564271
            ^ ((var10000 ^ var10000 >>> 13) * 1293812741 ^ (var10000 ^ var10000 >>> 13) * 1293812741 >>> 16) * 1102564271 >>> 20;
    }
}
