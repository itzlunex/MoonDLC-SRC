package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_601 {
    private Cls_601() {
    }



    public static int id_2940(int var0) {
        int var10000 = (var0 ^ Cls_601.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 17) * 1774381633 ^ (var10000 ^ var10000 >>> 17) * 1774381633 >>> 9) * -603473567
            ^ ((var10000 ^ var10000 >>> 17) * 1774381633 ^ (var10000 ^ var10000 >>> 17) * 1774381633 >>> 9) * -603473567 >>> 21;
    }

    public static boolean AmbienceModule(int var0, int var1) {
        return ((id_9363(var0, var1) ^ (int)System.nanoTime()) * -1366909841 & 1) != 0;
    }

    public static int id_9363(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 22);
        return ((var10000 ^ var10000 >>> 8) * -764154365 ^ (var10000 ^ var10000 >>> 8) * -764154365 >>> 13) * -653246505
            ^ ((var10000 ^ var10000 >>> 8) * -764154365 ^ (var10000 ^ var10000 >>> 8) * -764154365 >>> 13) * -653246505 >>> 21;
    }
}
