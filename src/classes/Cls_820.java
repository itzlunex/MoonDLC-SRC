package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_820 {
    private static final int id_8293 = -654985834;
    private static final int id_10191 = -1438201992;

    private Cls_820() {
    }



    public static int id_4091(int var0, int var1) {
        return id_11604(var1 - var0 ^ 1500240030 ^ id_10191);
    }

    public static int id_8691(int var0) {
        return id_11604(var0 ^ id_8293 ^ System.identityHashCode(Cls_820.class) ^ (int)Thread.currentThread().getId() * 1227429701);
    }

    private static int id_11604(int var0) {
        return (
                ((var0 ^ id_8293 ^ (var0 ^ id_8293) >>> 9) * -19255793 ^ (var0 ^ id_8293 ^ (var0 ^ id_8293) >>> 9) * -19255793 >>> 17) * -573115665
                    ^ ((var0 ^ id_8293 ^ (var0 ^ id_8293) >>> 9) * -19255793 ^ (var0 ^ id_8293 ^ (var0 ^ id_8293) >>> 9) * -19255793 >>> 17) * -573115665 >>> 11
            )
            + id_10191;
    }
}
