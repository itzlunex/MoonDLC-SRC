package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_416 {
    private Cls_416() {
    }



    public static int id_1593(int var0) {
        int var10000 = var0 ^ System.identityHashCode(Cls_416.class) ^ (int)Thread.currentThread().getId() * 2135314241;
        return ((var10000 ^ var10000 >>> 13) * 1495067777 ^ (var10000 ^ var10000 >>> 13) * 1495067777 >>> 8) * 1078044973
            ^ ((var10000 ^ var10000 >>> 13) * 1495067777 ^ (var10000 ^ var10000 >>> 13) * 1495067777 >>> 8) * 1078044973 >>> 17;
    }

    public static int id_7061(int var0, int var1) {
        return (
                    (var1 - var0 ^ 174472374 ^ (var1 - var0 ^ 174472374) >>> 17) * -1823566985
                        ^ (var1 - var0 ^ 174472374 ^ (var1 - var0 ^ 174472374) >>> 17) * -1823566985 >>> 16
                )
                * 1332710699
            ^ (
                        (var1 - var0 ^ 174472374 ^ (var1 - var0 ^ 174472374) >>> 17) * -1823566985
                            ^ (var1 - var0 ^ 174472374 ^ (var1 - var0 ^ 174472374) >>> 17) * -1823566985 >>> 16
                    )
                    * 1332710699
                >>> 19;
    }
}
