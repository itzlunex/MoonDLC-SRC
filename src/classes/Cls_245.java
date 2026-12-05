package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_245 {
    private Cls_245() {
    }



    public static int id_2143(int var0) {
        int var10000 = Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 20) * 1660502463;
        return ((var10000 ^ var10000 >>> 18) * -746032259 ^ (var10000 ^ var10000 >>> 18) * -746032259 >>> 12) * -1227036695
            ^ ((var10000 ^ var10000 >>> 18) * -746032259 ^ (var10000 ^ var10000 >>> 18) * -746032259 >>> 12) * -1227036695 >>> 18;
    }

    public static int id_4978(int var0, int var1) {
        int var10000 = Integer.rotateLeft(var0 ^ var1, 13) * -197712081;
        return ((var10000 ^ var10000 >>> 17) * -1030148419 ^ (var10000 ^ var10000 >>> 17) * -1030148419 >>> 11) * -484745171
            ^ ((var10000 ^ var10000 >>> 17) * -1030148419 ^ (var10000 ^ var10000 >>> 17) * -1030148419 >>> 11) * -484745171 >>> 18;
    }
}
