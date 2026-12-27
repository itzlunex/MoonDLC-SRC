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

    private static Unsafe id_0488() {
        try {
            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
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
