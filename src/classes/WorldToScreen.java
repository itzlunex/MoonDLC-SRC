package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class WorldToScreen implements ClientAccess {
    private static float id_1056;
    private static float id_1057;

    public static Vector2f computeVector2f(double x, double y, double z) {
        return ScreenProjector.computeVector2f(x, y, z);
    }

    public static void begin() {
        ScreenProjector.begin();
    }

    public static void end() {
        ScreenProjector.end();
    }

    public static Vector2f computeVector2f(Vec3d position) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return computeVector2f(position.getX(), position.getY(), position.getZ());
        }
    }
}
