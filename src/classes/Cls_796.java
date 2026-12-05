package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_796 {
    private static final int id_2477 = -2071442461;
    private static final int Cls_542 = 1575552902;

    private Cls_796() {
    }



    public static int id_3404(int var0, int var1) {
        return (
                    ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477 ^ ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477) >>> 17) * 1565689981
                        ^ ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477 ^ ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477) >>> 17) * 1565689981 >>> 14
                )
                * 1331125993
            ^ (
                        ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477 ^ ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477) >>> 17) * 1565689981
                            ^ ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477 ^ ((var1 - var0 ^ -1574526591) + Cls_542 ^ id_2477) >>> 17) * 1565689981 >>> 14
                    )
                    * 1331125993
                >>> 18
            ^ Cls_542;
    }

    public static int id_1808(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 10) * -979438917 ^ id_2477;
        return ((var10000 ^ var10000 >>> 15) * 710197421 ^ (var10000 ^ var10000 >>> 15) * 710197421 >>> 10) * 1051896943
            ^ ((var10000 ^ var10000 >>> 15) * 710197421 ^ (var10000 ^ var10000 >>> 15) * 710197421 >>> 10) * 1051896943 >>> 19
            ^ Cls_542;
    }
}
