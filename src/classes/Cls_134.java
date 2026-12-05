package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_134 {
    private static final int id_2716 = 1953868771;
    private static final int id_2717 = 578329032;

    private Cls_134() {
    }



    public static int id_2718(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 601353507 ^ var1, 8) + id_2717 ^ id_2716;
        return ((var10000 ^ var10000 >>> 12) * 1675099573 ^ (var10000 ^ var10000 >>> 12) * 1675099573 >>> 10) * 1368694999
            ^ ((var10000 ^ var10000 >>> 12) * 1675099573 ^ (var10000 ^ var10000 >>> 12) * 1675099573 >>> 10) * 1368694999 >>> 18
            ^ id_2717;
    }

    public static int id_1607(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_134.class) ^ (int)Thread.currentThread().getId() * -94502581 ^ id_2716;
        return ((var10000 ^ var10000 >>> 15) * 1402278159 ^ (var10000 ^ var10000 >>> 15) * 1402278159 >>> 11) * 1856024721
            ^ ((var10000 ^ var10000 >>> 15) * 1402278159 ^ (var10000 ^ var10000 >>> 15) * 1402278159 >>> 11) * 1856024721 >>> 21
            ^ id_2717;
    }
}
