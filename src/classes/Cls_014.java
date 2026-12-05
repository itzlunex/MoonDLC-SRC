package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_014 {
    private Cls_014() {
    }



    public static int id_0463(int var0) {
        return id_0464(Integer.rotateRight(var0 * -508268749 - System.identityHashCode(Cls_014.class), 15));
    }

    public static int id_0465(int var0, int var1) {
        return id_0464(Integer.rotateLeft(var0 ^ var1, 12) * -828897925);
    }

    private static int id_0464(int var0) {
        return ((var0 ^ var0 >>> 11) * 1234435911 ^ (var0 ^ var0 >>> 11) * 1234435911 >>> 16) * -248840823
            ^ ((var0 ^ var0 >>> 11) * 1234435911 ^ (var0 ^ var0 >>> 11) * 1234435911 >>> 16) * -248840823 >>> 11;
    }
}
