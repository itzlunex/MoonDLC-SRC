package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_244 {
    private Cls_244() {
    }



    public static int id_4104(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 10) * -387399139;
        return ((var10000 ^ var10000 >>> 8) * -1536799299 ^ (var10000 ^ var10000 >>> 8) * -1536799299 >>> 15) * 2018286447
            ^ ((var10000 ^ var10000 >>> 8) * -1536799299 ^ (var10000 ^ var10000 >>> 8) * -1536799299 >>> 15) * 2018286447 >>> 14;
    }

    public static int id_0640(int var0) {
        int var10000 = (var0 ^ Cls_244.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 16) * 129111765 ^ (var10000 ^ var10000 >>> 16) * 129111765 >>> 14) * -1113798015
            ^ ((var10000 ^ var10000 >>> 16) * 129111765 ^ (var10000 ^ var10000 >>> 16) * 129111765 >>> 14) * -1113798015 >>> 19;
    }
}
