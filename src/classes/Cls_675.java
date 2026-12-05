package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_675 {
    private static final int id_10137 = 1141740789;
    private static final int id_4212 = 850760581;

    private Cls_675() {
    }



    public static int id_10138(int var0, int var1) {
        return id_10139((var0 + var1 ^ Integer.rotateLeft(var0, 10)) + id_4212 ^ id_10137);
    }

    public static int id_8339(int var0) {
        return id_10139((var0 ^ Cls_675.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_10137);
    }

    private static int id_10139(int var0) {
        return (
                ((var0 ^ id_10137 ^ (var0 ^ id_10137) >>> 7) * -1351295483 ^ (var0 ^ id_10137 ^ (var0 ^ id_10137) >>> 7) * -1351295483 >>> 19) * 1496916601
                    ^ ((var0 ^ id_10137 ^ (var0 ^ id_10137) >>> 7) * -1351295483 ^ (var0 ^ id_10137 ^ (var0 ^ id_10137) >>> 7) * -1351295483 >>> 19) * 1496916601 >>> 24
            )
            + id_4212;
    }
}
