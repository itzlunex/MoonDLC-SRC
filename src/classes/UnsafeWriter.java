package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import net.minecraft.client.MinecraftClient;
import sun.misc.Unsafe;

public final class UnsafeWriter {
    private static final Unsafe UNSAFE = getUnsafe();
    private static final Object HitSoundModule = null;
    private static final long id_1530 = 0L;
    private static final int id_1531 = -1907304219;
    private static final int id_1532 = 1235556275;

    private UnsafeWriter() {
    }

    private static Unsafe getUnsafe() {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
            }

            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return (Unsafe)declaredField.get(null);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Failed to access Unsafe", exception);
        }
    }

    public static void putObjectVolatile(MinecraftClient client) {
        UNSAFE.putObjectVolatile(HitSoundModule, id_1530, client);
    }
}
