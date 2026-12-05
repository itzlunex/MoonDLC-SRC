package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_387 {
    private Cls_387() {
    }



    public static int id_6711(int var0, int var1) {
        return id_6712(var1 - var0 ^ -678565710);
    }

    public static int Cls_369(int var0) {
        return id_6712(Integer.rotateRight(var0 * -1777013599 - System.identityHashCode(Cls_387.class), 12));
    }

    public static boolean Cls_798(int var0, int var1) {
        return ((id_6711(var0, var1) + Thread.currentThread().hashCode()) * -1673025047 & 1) != 0;
    }

    private static int id_6712(int var0) {
        return ((var0 ^ var0 >>> 7) * -983457949 ^ (var0 ^ var0 >>> 7) * -983457949 >>> 19) * -670416249
            ^ ((var0 ^ var0 >>> 7) * -983457949 ^ (var0 ^ var0 >>> 7) * -983457949 >>> 19) * -670416249 >>> 15;
    }
}
