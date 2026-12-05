package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_835 {
    private static final int id_9788 = -249615632;
    private static final int id_9517 = -698936924;

    private Cls_835() {
    }



    public static int id_5304(int var0) {
        return Cls_346(Integer.rotateLeft(var0 ^ (int)System.nanoTime(), 13) * 2135096579 ^ id_9788);
    }

    private static int Cls_346(int var0) {
        return (
                ((var0 ^ id_9788 ^ (var0 ^ id_9788) >>> 13) * 1699236995 ^ (var0 ^ id_9788 ^ (var0 ^ id_9788) >>> 13) * 1699236995 >>> 10) * 1635505705
                    ^ ((var0 ^ id_9788 ^ (var0 ^ id_9788) >>> 13) * 1699236995 ^ (var0 ^ id_9788 ^ (var0 ^ id_9788) >>> 13) * 1699236995 >>> 10) * 1635505705 >>> 17
            )
            + id_9517;
    }

    public static int id_11690(int var0, int var1) {
        return Cls_346(Integer.rotateRight(var0 * -2143854233 ^ var1, 14) + id_9517 ^ id_9788);
    }
}
