package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_309 {
    private Cls_309() {
    }



    public static int id_4966(int var0) {
        int var10000 = (var0 ^ Cls_309.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 12) * 9863945 ^ (var10000 ^ var10000 >>> 12) * 9863945 >>> 16) * 1249618325
            ^ ((var10000 ^ var10000 >>> 12) * 9863945 ^ (var10000 ^ var10000 >>> 12) * 9863945 >>> 16) * 1249618325 >>> 14;
    }

    public static int id_5682(int var0, int var1) {
        int var10000 = var0 + var1 ^ Integer.rotateLeft(var0, 13);
        return ((var10000 ^ var10000 >>> 9) * -299749711 ^ (var10000 ^ var10000 >>> 9) * -299749711 >>> 11) * 894200577
            ^ ((var10000 ^ var10000 >>> 9) * -299749711 ^ (var10000 ^ var10000 >>> 9) * -299749711 >>> 11) * 894200577 >>> 23;
    }
}
