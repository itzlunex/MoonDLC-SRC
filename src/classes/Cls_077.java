package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import net.minecraft.client.MinecraftClient;
import sun.misc.Unsafe;

public final class Cls_077 {
    private static final Unsafe id_1529 = id_0488();
    private static final Object HitSoundModule = null;
    private static final long id_1530 = 0L;
    private static final int id_1531 = -1907304219;
    private static final int id_1532 = 1235556275;

    private Cls_077() {
    }

    private static void id_1535() {
        Cls_834.id_0022();
    }

    private static String id_1537(String var0, int var1, int var2, int var3) {
        return id_1538(var0, var1, var2, var3);
    }

    private static String id_1538(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1712602714) + var2 ^ var5 * 146580665) ^ id_1531) + id_1532);
        }

        return new String(var4);
    }

    private static Unsafe id_0488() {
        try {
            if (!Cls_834.id_0021()) {
                id_1535();
            }

            Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
            var0.setAccessible(true);
            return (Unsafe)var0.get(null);
        } catch (ReflectiveOperationException var3) {
            throw new IllegalStateException("Failed to access Unsafe", var3);
        }
    }

    public static void id_1546(MinecraftClient var0) {
        id_1529.putObjectVolatile(HitSoundModule, id_1530, var0);
    }
}
