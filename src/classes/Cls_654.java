package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_654 {
    private static final int id_1292 = -310562959;
    private static final int id_6660 = -1251479656;

    private Cls_654() {
    }



    public static int id_2693(int var0) {
        return id_9931(var0 ^ System.identityHashCode(Cls_654.class) ^ (int)Thread.currentThread().getId() * 30494701 ^ id_1292);
    }

    public static int id_9932(int var0, int var1) {
        return id_9931(Integer.rotateRight(var0 * -1881779413 ^ var1, 15) + id_6660 ^ id_1292);
    }

    private static int id_9931(int var0) {
        return (
                ((var0 ^ id_1292 ^ (var0 ^ id_1292) >>> 10) * 12130815 ^ (var0 ^ id_1292 ^ (var0 ^ id_1292) >>> 10) * 12130815 >>> 17) * 1864043867
                    ^ ((var0 ^ id_1292 ^ (var0 ^ id_1292) >>> 10) * 12130815 ^ (var0 ^ id_1292 ^ (var0 ^ id_1292) >>> 10) * 12130815 >>> 17) * 1864043867 >>> 11
            )
            + id_6660;
    }
}
