package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_487 {
    private static final int id_4420 = -1844441961;
    private static final int id_8295 = 854318856;

    private Cls_487() {
    }



    public static int id_5943(int var0) {
        int var10000 = Integer.rotateRight(var0 * -939464427 - System.identityHashCode(Cls_487.class), 11) ^ id_4420;
        return ((var10000 ^ var10000 >>> 12) * 159875429 ^ (var10000 ^ var10000 >>> 12) * 159875429 >>> 14) * 1945504593
            ^ ((var10000 ^ var10000 >>> 12) * 159875429 ^ (var10000 ^ var10000 >>> 12) * 159875429 >>> 14) * 1945504593 >>> 21
            ^ id_8295;
    }

    public static int id_7171(int var0, int var1) {
        return (
                    ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420 ^ ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420) >>> 9) * 1951567053
                        ^ ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420 ^ ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420) >>> 9) * 1951567053 >>> 12
                )
                * -2096032183
            ^ (
                        ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420 ^ ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420) >>> 9) * 1951567053
                            ^ ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420 ^ ((var1 - var0 ^ -1975950323) + id_8295 ^ id_4420) >>> 9) * 1951567053 >>> 12
                    )
                    * -2096032183
                >>> 22
            ^ id_8295;
    }

    public static boolean id_8296(int var0, int var1) {
        return ((id_7171(var0, var1) + Thread.currentThread().hashCode()) * 1059250615 & 1) != 0;
    }
}
