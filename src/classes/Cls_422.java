package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_422 {
    private static final int id_7169 = 94825937;
    private static final int id_7170 = -1144130574;

    private Cls_422() {
    }



    public static int id_3794(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 15) * 700590807 + id_7170 ^ id_7169;
        return ((var10000 ^ var10000 >>> 12) * -55885773 ^ (var10000 ^ var10000 >>> 12) * -55885773 >>> 14) * 99757977
            ^ ((var10000 ^ var10000 >>> 12) * -55885773 ^ (var10000 ^ var10000 >>> 12) * -55885773 >>> 14) * 99757977 >>> 15
            ^ id_7170;
    }

    public static int id_3994(int var0) {
        int var10000 = Integer.rotateRight(var0 * 1191197911 - System.identityHashCode(Cls_422.class), 13) ^ id_7169;
        return ((var10000 ^ var10000 >>> 13) * 504862019 ^ (var10000 ^ var10000 >>> 13) * 504862019 >>> 11) * 1145290535
            ^ ((var10000 ^ var10000 >>> 13) * 504862019 ^ (var10000 ^ var10000 >>> 13) * 504862019 >>> 11) * 1145290535 >>> 17
            ^ id_7170;
    }
}
