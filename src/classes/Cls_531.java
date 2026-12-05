package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_531 {
    private Cls_531() {
    }



    public static int id_8619(int var0, int var1) {
        return id_8362(var1 - var0 ^ 873566198);
    }

    public static int id_2660(int var0) {
        return id_8362((var0 ^ Cls_531.class.getName().hashCode()) + Thread.currentThread().hashCode());
    }

    private static int id_8362(int var0) {
        return ((var0 ^ var0 >>> 14) * 1471443603 ^ (var0 ^ var0 >>> 14) * 1471443603 >>> 17) * 886159543
            ^ ((var0 ^ var0 >>> 14) * 1471443603 ^ (var0 ^ var0 >>> 14) * 1471443603 >>> 17) * 886159543 >>> 24;
    }
}
