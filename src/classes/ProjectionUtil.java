package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class ProjectionUtil implements ClientAccess {
    private static Matrix4f matrix = new Matrix4f();
    private static Matrix4f matrix2 = new Matrix4f();

    private ProjectionUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Vec3d createPosition(Entity entity, float delta) {
        return new Vec3d(
            MathHelper.lerp(delta, entity.prevX, entity.getX()),
            MathHelper.lerp(delta, entity.prevY, entity.getY()),
            MathHelper.lerp(delta, entity.prevZ, entity.getZ())
        );
    }

    public static Vec3d createPosition(Vec3d position, Vec3d position2, float delta) {
        return new Vec3d(
            MathHelper.lerp(delta, position.x, position2.getX()),
            MathHelper.lerp(delta, position.y, position2.getY()),
            MathHelper.lerp(delta, position.z, position2.getZ())
        );
    }

    public static void id_0877(Matrix4f matrix3, Matrix4f matrix4) {
        matrix = new Matrix4f(matrix3);
        matrix2 = new Matrix4f(matrix4);
    }

    public static Vec2f computeVec2f(Vec3d position) {
        if (position != null && matrix != null && matrix2 != null && mc.player != null && mc.gameRenderer != null) {
            Camera camera = mc.gameRenderer.getCamera();
            Vec3d position2 = position.subtract(camera.getPos());
            Vector4f vector4f = new Vector4f((float)position2.x, (float)position2.y, (float)position2.z, 1.0F);
            vector4f.mul(matrix).mul(matrix2);
            if (vector4f.w <= 0.0F) {
                return null;
            }

            Vector4f vector4f2 = vector4f.div(vector4f.w);
            float x = (vector4f2.x + 1.0F) / 2.0F * mc.getWindow().getScaledWidth();
            float y = (1.0F - vector4f2.y) / 2.0F * mc.getWindow().getScaledHeight();
            return Float.isFinite(x) && Float.isFinite(y) ? new Vec2f(x, y) : null;
        } else {
            return null;
        }
    }
}
