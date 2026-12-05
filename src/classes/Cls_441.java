package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_441 {
    private Cls_441() {
    }



    public static int id_3807(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_441.class) ^ (int)Thread.currentThread().getId() * 637751327;
        return ((var10000 ^ var10000 >>> 18) * 974199405 ^ (var10000 ^ var10000 >>> 18) * 974199405 >>> 12) * 941624543
            ^ ((var10000 ^ var10000 >>> 18) * 974199405 ^ (var10000 ^ var10000 >>> 18) * 974199405 >>> 12) * 941624543 >>> 19;
    }

    public static int id_7472(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 14);
        return ((var10000 ^ var10000 >>> 8) * -1090079721 ^ (var10000 ^ var10000 >>> 8) * -1090079721 >>> 16) * 816335871
            ^ ((var10000 ^ var10000 >>> 8) * -1090079721 ^ (var10000 ^ var10000 >>> 8) * -1090079721 >>> 16) * 816335871 >>> 16;
    }
}
