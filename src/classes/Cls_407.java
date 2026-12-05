package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_407 {
    private static final int id_7010 = -1517325445;
    private static final int id_6319 = 258689188;

    private Cls_407() {
    }



    public static int id_4598(int var0) {
        int var10000 = (var0 ^ id_7010 ^ Cls_407.class.getName().hashCode()) + Thread.currentThread().hashCode();
        return ((var10000 ^ var10000 >>> 11) * -1348849893 ^ (var10000 ^ var10000 >>> 11) * -1348849893 >>> 10) * 91236939
            ^ ((var10000 ^ var10000 >>> 11) * -1348849893 ^ (var10000 ^ var10000 >>> 11) * -1348849893 >>> 10) * 91236939 >>> 16;
    }

    public static boolean id_7011(int var0, int var1) {
        return ((id_7012(var0, var1) ^ (int)System.nanoTime()) * 1943300129 & 1) != 0;
    }

    public static int id_7012(int var0, int var1) {
        return (
                    (var1 - var0 ^ -2094763144 ^ id_6319 ^ (var1 - var0 ^ -2094763144 ^ id_6319) >>> 16) * -1886086023
                        ^ (var1 - var0 ^ -2094763144 ^ id_6319 ^ (var1 - var0 ^ -2094763144 ^ id_6319) >>> 16) * -1886086023 >>> 15
                )
                * 1058804699
            ^ (
                        (var1 - var0 ^ -2094763144 ^ id_6319 ^ (var1 - var0 ^ -2094763144 ^ id_6319) >>> 16) * -1886086023
                            ^ (var1 - var0 ^ -2094763144 ^ id_6319 ^ (var1 - var0 ^ -2094763144 ^ id_6319) >>> 16) * -1886086023 >>> 15
                    )
                    * 1058804699
                >>> 20;
    }
}
