package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_310 {
    private static final int id_5683 = -1758573542;
    private static final int id_5684 = -1879580770;

    private Cls_310() {
    }



    public static int id_5685(int var0) {
        return id_5686(Integer.rotateRight((var0 ^ id_5683) * 2022099195 - System.identityHashCode(Cls_310.class), 22));
    }

    private static int id_5686(int var0) {
        return (
                ((var0 ^ id_5683 ^ (var0 ^ id_5683) >>> 9) * 1678029569 ^ (var0 ^ id_5683 ^ (var0 ^ id_5683) >>> 9) * 1678029569 >>> 17) * -666257533
                    ^ ((var0 ^ id_5683 ^ (var0 ^ id_5683) >>> 9) * 1678029569 ^ (var0 ^ id_5683 ^ (var0 ^ id_5683) >>> 9) * 1678029569 >>> 17) * -666257533 >>> 20
            )
            + id_5684;
    }

    public static int id_5687(int var0, int var1) {
        return id_5686(Integer.rotateRight(var0 * -1209459587 ^ var1, 6) ^ id_5684);
    }

    public static boolean id_5688(int var0, int var1) {
        return ((id_5687(var0, var1) + Thread.currentThread().hashCode()) * -561690709 & 1) != 0;
    }
}
