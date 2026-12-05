package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_409 {
    private Cls_409() {
    }



    public static int id_7016(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 13) * -811737143;
        return ((var10000 ^ var10000 >>> 15) * -582562231 ^ (var10000 ^ var10000 >>> 15) * -582562231 >>> 17) * 1915064469
            ^ ((var10000 ^ var10000 >>> 15) * -582562231 ^ (var10000 ^ var10000 >>> 15) * -582562231 >>> 17) * 1915064469 >>> 21;
    }

    public static int id_7017(int var0) {
        int var10000 = (var0 ^ Cls_409.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 18) * 1790444289 ^ (var10000 ^ var10000 >>> 18) * 1790444289 >>> 7) * -1960322589
            ^ ((var10000 ^ var10000 >>> 18) * 1790444289 ^ (var10000 ^ var10000 >>> 18) * 1790444289 >>> 7) * -1960322589 >>> 18;
    }
}
