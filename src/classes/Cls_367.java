package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_367 {
    private static final int id_4572 = -1035971186;
    private static final int id_6405 = -1884141614;

    private Cls_367() {
    }



    public static int id_6406(int var0) {
        int var10000 = (var0 ^ Cls_367.class.getName().hashCode()) + Thread.currentThread().hashCode() ^ id_4572;
        return ((var10000 ^ var10000 >>> 12) * -1891319147 ^ (var10000 ^ var10000 >>> 12) * -1891319147 >>> 15) * 460157815
            ^ ((var10000 ^ var10000 >>> 12) * -1891319147 ^ (var10000 ^ var10000 >>> 12) * -1891319147 >>> 15) * 460157815 >>> 14
            ^ id_6405;
    }

    public static boolean id_6407(int var0, int var1) {
        return ((id_2484(var0, var1) ^ (int)System.nanoTime()) * -498970799 & 1) != 0;
    }

    public static int id_2484(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 19) * -263682219 + id_6405 ^ id_4572;
        return ((var10000 ^ var10000 >>> 14) * 1621475149 ^ (var10000 ^ var10000 >>> 14) * 1621475149 >>> 18) * -525702189
            ^ ((var10000 ^ var10000 >>> 14) * 1621475149 ^ (var10000 ^ var10000 >>> 14) * 1621475149 >>> 18) * -525702189 >>> 23
            ^ id_6405;
    }
}
