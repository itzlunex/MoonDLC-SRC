package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_614 {
    private static final int id_3724 = -314693516;
    private static final int id_6844 = 1980102855;

    private Cls_614() {
    }



    public static int id_7377(int var0) {
        return id_2417((var0 ^ Cls_614.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_3724);
    }

    public static boolean id_7372(int var0, int var1) {
        return ((id_9490(var0, var1) ^ (int)System.nanoTime()) * -1366402213 & 1) != 0;
    }

    private static int id_2417(int var0) {
        return (
                ((var0 ^ id_3724 ^ (var0 ^ id_3724) >>> 13) * 750796321 ^ (var0 ^ id_3724 ^ (var0 ^ id_3724) >>> 13) * 750796321 >>> 19) * 46768655
                    ^ ((var0 ^ id_3724 ^ (var0 ^ id_3724) >>> 13) * 750796321 ^ (var0 ^ id_3724 ^ (var0 ^ id_3724) >>> 13) * 750796321 >>> 19) * 46768655 >>> 23
            )
            + id_6844;
    }

    public static int id_9490(int var0, int var1) {
        return id_2417((var0 + var1 ^ Integer.rotateLeft(var0, 4)) + id_6844 ^ id_3724);
    }
}
