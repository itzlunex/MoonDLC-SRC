package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_779 {
    private static final int id_8841 = -781301404;
    private static final int id_8131 = 1782014574;

    private Cls_779() {
    }



    public static int id_4001(int var0) {
        int var10000 = var0 ^ id_8841 ^ System.identityHashCode(Cls_779.class) ^ (int)Thread.currentThread().getId() * -140404387;
        return ((var10000 ^ var10000 >>> 12) * 1989991259 ^ (var10000 ^ var10000 >>> 12) * 1989991259 >>> 10) * -1040885721
            ^ ((var10000 ^ var10000 >>> 12) * 1989991259 ^ (var10000 ^ var10000 >>> 12) * 1989991259 >>> 10) * -1040885721 >>> 18;
    }

    public static int id_4008(int var0, int var1) {
        int var10000 = Integer.rotateRight(var0 * 1749579991 ^ var1, 7) ^ id_8131;
        return ((var10000 ^ var10000 >>> 17) * -293685313 ^ (var10000 ^ var10000 >>> 17) * -293685313 >>> 14) * -783307667
            ^ ((var10000 ^ var10000 >>> 17) * -293685313 ^ (var10000 ^ var10000 >>> 17) * -293685313 >>> 14) * -783307667 >>> 18;
    }
}
