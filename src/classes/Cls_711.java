package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_711 {
    private static final int id_10514 = -855029194;
    private static final int id_5150 = -1166882049;

    private Cls_711() {
    }



    public static int id_10515(int var0, int var1) {
        return id_9496((var0 + var1 ^ Integer.rotateLeft(var0, 10)) + id_5150 ^ id_10514);
    }

    public static int id_5330(int var0) {
        return id_9496(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 11) * -580079469 ^ id_10514);
    }

    private static int id_9496(int var0) {
        return (
                ((var0 ^ id_10514 ^ (var0 ^ id_10514) >>> 13) * 1583648341 ^ (var0 ^ id_10514 ^ (var0 ^ id_10514) >>> 13) * 1583648341 >>> 20) * 1629058011
                    ^ ((var0 ^ id_10514 ^ (var0 ^ id_10514) >>> 13) * 1583648341 ^ (var0 ^ id_10514 ^ (var0 ^ id_10514) >>> 13) * 1583648341 >>> 20) * 1629058011 >>> 23
            )
            + id_5150;
    }
}
