package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_537 {
    private Cls_537() {
    }



    public static int id_7702(int var0) {
        return id_8708(var0 ^ System.identityHashCode(Cls_537.class) ^ (int)Thread.currentThread().getId() * -122320747);
    }

    private static int id_8708(int var0) {
        return ((var0 ^ var0 >>> 12) * -577691619 ^ (var0 ^ var0 >>> 12) * -577691619 >>> 17) * -193813905
            ^ ((var0 ^ var0 >>> 12) * -577691619 ^ (var0 ^ var0 >>> 12) * -577691619 >>> 17) * -193813905 >>> 12;
    }

    public static int id_8709(int var0, int var1) {
        return id_8708(Integer.rotateRight(var0 * -2115136629 ^ var1, 10));
    }
}
