package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_495 {
    private static final int id_3265 = 934946790;
    private static final int id_2272 = -1794646343;

    private Cls_495() {
    }



    public static int id_1033(int var0) {
        int var10000 = Integer.rotateRight(var0 * -129638323 - System.identityHashCode(Cls_495.class), 22) ^ id_3265;
        return ((var10000 ^ var10000 >>> 18) * -890622981 ^ (var10000 ^ var10000 >>> 18) * -890622981 >>> 13) * -232948247
            ^ ((var10000 ^ var10000 >>> 18) * -890622981 ^ (var10000 ^ var10000 >>> 18) * -890622981 >>> 13) * -232948247 >>> 17
            ^ id_2272;
    }

    public static int id_8381(int var0, int var1) {
        int var10000 = (var0 + var1 ^ Integer.rotateLeft(var0, 13)) + id_2272 ^ id_3265;
        return ((var10000 ^ var10000 >>> 10) * -168048167 ^ (var10000 ^ var10000 >>> 10) * -168048167 >>> 18) * 1887703883
            ^ ((var10000 ^ var10000 >>> 10) * -168048167 ^ (var10000 ^ var10000 >>> 10) * -168048167 >>> 18) * 1887703883 >>> 22
            ^ id_2272;
    }

    public static boolean id_8382(int var0, int var1) {
        return ((id_8381(var0, var1) + Thread.currentThread().hashCode()) * 1555780421 & 1) != 0;
    }
}
