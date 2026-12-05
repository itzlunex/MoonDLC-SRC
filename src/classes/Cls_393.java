package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_393 {
    private static final int id_0397 = 1603653669;
    private static final int id_6363 = -298763615;

    private Cls_393() {
    }



    public static int id_1341(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ id_0397 ^ (int)System.nanoTime(), 20) * 19820943;
        return ((var10000 ^ var10000 >>> 11) * 612423285 ^ (var10000 ^ var10000 >>> 11) * 612423285 >>> 16) * -557126579
            ^ ((var10000 ^ var10000 >>> 11) * 612423285 ^ (var10000 ^ var10000 >>> 11) * 612423285 >>> 16) * -557126579 >>> 20;
    }

    public static int id_6882(int var0, int var1) {
        return (
                    (var1 - var0 ^ -1174415364 ^ id_6363 ^ (var1 - var0 ^ -1174415364 ^ id_6363) >>> 15) * 921281623
                        ^ (var1 - var0 ^ -1174415364 ^ id_6363 ^ (var1 - var0 ^ -1174415364 ^ id_6363) >>> 15) * 921281623 >>> 12
                )
                * 553642685
            ^ (
                        (var1 - var0 ^ -1174415364 ^ id_6363 ^ (var1 - var0 ^ -1174415364 ^ id_6363) >>> 15) * 921281623
                            ^ (var1 - var0 ^ -1174415364 ^ id_6363 ^ (var1 - var0 ^ -1174415364 ^ id_6363) >>> 15) * 921281623 >>> 12
                    )
                    * 553642685
                >>> 22;
    }

    public static boolean id_6883(int var0, int var1) {
        return ((id_6882(var0, var1) + Thread.currentThread().hashCode()) * 407326129 & 1) != 0;
    }
}
