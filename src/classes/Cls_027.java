package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class Cls_027 implements Cls_412 {
    private static Matrix4f Cls_261 = new Matrix4f();
    private static Matrix4f id_0463 = new Matrix4f();

    private Cls_027() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Vec3d id_0875(Entity var0, float var1) {
        return new Vec3d(
            MathHelper.lerp(var1, var0.prevX, var0.getX()),
            MathHelper.lerp(var1, var0.prevY, var0.getY()),
            MathHelper.lerp(var1, var0.prevZ, var0.getZ())
        );
    }

    public static Vec3d id_0876(Vec3d var0, Vec3d var1, float var2) {
        return new Vec3d(
            MathHelper.lerp(var2, var0.x, var1.getX()),
            MathHelper.lerp(var2, var0.y, var1.getY()),
            MathHelper.lerp(var2, var0.z, var1.getZ())
        );
    }

    public static void id_0877(Matrix4f var0, Matrix4f var1) {
        Cls_261 = new Matrix4f(var0);
        id_0463 = new Matrix4f(var1);
    }

    public static Vec2f id_0878(Vec3d var0) {
        if (var0 != null && Cls_261 != null && id_0463 != null && mc.player != null && mc.gameRenderer != null) {
            Camera var1 = mc.gameRenderer.getCamera();
            Vec3d var2 = var0.subtract(var1.getPos());
            Vector4f var3 = new Vector4f((float)var2.x, (float)var2.y, (float)var2.z, 1.0F);
            var3.mul(Cls_261).mul(id_0463);
            if (var3.w <= 0.0F) {
                return null;
            }

            Vector4f var4 = var3.div(var3.w);
            float var5 = (var4.x + 1.0F) / 2.0F * mc.getWindow().getScaledWidth();
            float var6 = (1.0F - var4.y) / 2.0F * mc.getWindow().getScaledHeight();
            return Float.isFinite(var5) && Float.isFinite(var6) ? new Vec2f(var5, var6) : null;
        } else {
            return null;
        }
    }
}
