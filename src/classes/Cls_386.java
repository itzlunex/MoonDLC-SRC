package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_386 {
    private static final int id_1231 = -366567804;
    private static final int id_4307 = 1422178436;

    private Cls_386() {
    }



    public static int id_1255(int var0) {
        int var10000 = Integer.rotateRight((var0 ^ id_1231) * 995921589 - System.identityHashCode(Cls_386.class), 11);
        return ((var10000 ^ var10000 >>> 17) * -1048264427 ^ (var10000 ^ var10000 >>> 17) * -1048264427 >>> 13) * 936785155
            ^ ((var10000 ^ var10000 >>> 17) * -1048264427 ^ (var10000 ^ var10000 >>> 17) * -1048264427 >>> 13) * 936785155 >>> 19;
    }

    public static int id_6710(int var0, int var1) {
        int var10000 = var1 ^ Integer.rotateLeft(var0, var1 & 17) ^ id_4307;
        return ((var10000 ^ var10000 >>> 8) * -1692005051 ^ (var10000 ^ var10000 >>> 8) * -1692005051 >>> 18) * -79919355
            ^ ((var10000 ^ var10000 >>> 8) * -1692005051 ^ (var10000 ^ var10000 >>> 8) * -1692005051 >>> 18) * -79919355 >>> 21;
    }
}
