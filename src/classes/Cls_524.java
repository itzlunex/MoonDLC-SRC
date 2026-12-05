package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_524 {
    private static final int id_8565 = 2141628234;
    private static final int id_3717 = -1724324952;

    private Cls_524() {
    }



    private static int id_8438(int var0) {
        return (
                ((var0 ^ id_8565 ^ (var0 ^ id_8565) >>> 14) * -2124621953 ^ (var0 ^ id_8565 ^ (var0 ^ id_8565) >>> 14) * -2124621953 >>> 16) * -301659173
                    ^ ((var0 ^ id_8565 ^ (var0 ^ id_8565) >>> 14) * -2124621953 ^ (var0 ^ id_8565 ^ (var0 ^ id_8565) >>> 14) * -2124621953 >>> 16) * -301659173 >>> 18
            )
            + id_3717;
    }

    public static int id_2437(int var0, int var1) {
        return id_8438(Integer.rotateRight(var0 * 717902701 ^ var1, 18) + id_3717 ^ id_8565);
    }

    public static boolean id_8566(int var0, int var1) {
        return ((id_2437(var0, var1) ^ (int)System.nanoTime()) * 448555019 & 1) != 0;
    }

    public static int id_2861(int var0) {
        return id_8438(var0 ^ System.identityHashCode(Cls_524.class) ^ (int)Thread.currentThread().getId() * 2104394781 ^ id_8565);
    }
}
