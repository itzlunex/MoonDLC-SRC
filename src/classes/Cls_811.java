package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_811 {
    private static final int id_11480 = -533381422;
    private static final int id_10798 = -85574015;

    private Cls_811() {
    }



    public static int id_10688(int var0) {
        return id_10042((var0 ^ Cls_811.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_11480);
    }

    private static int id_10042(int var0) {
        return (
                ((var0 ^ id_11480 ^ (var0 ^ id_11480) >>> 9) * -715059863 ^ (var0 ^ id_11480 ^ (var0 ^ id_11480) >>> 9) * -715059863 >>> 9) * -61883743
                    ^ ((var0 ^ id_11480 ^ (var0 ^ id_11480) >>> 9) * -715059863 ^ (var0 ^ id_11480 ^ (var0 ^ id_11480) >>> 9) * -715059863 >>> 9) * -61883743 >>> 16
            )
            + id_10798;
    }

    public static int id_10989(int var0, int var1) {
        return id_10042((var1 - var0 ^ -142566593) + id_10798 ^ id_11480);
    }
}
