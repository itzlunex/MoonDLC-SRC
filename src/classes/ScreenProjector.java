package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import us.movy.moondlc.mixin.accessors.GameRendererAccessor;

public class ScreenProjector implements ClientHolder {
    private static float id_9364;
    private static float id_9365;
    private static ProjectionCamera projectionCamera = new ProjectionCamera();
    private static ProjectionCamera projectionCamera2 = new ProjectionCamera();
    private static int depth;

    private static void id_9368(ProjectionCamera projectionCamera, Vector3f vector3f) {
        if (projectionCamera.id_6909) {
            vector3f.rotate(projectionCamera.quaternionf2);
        }

        if (projectionCamera.id_7409) {
            vector3f.rotate(projectionCamera.quaternionf3);
        }

        vector3f.add(projectionCamera.id_7977, projectionCamera.Cls_021, 0.0F);
    }

    private static void captureCamera(ProjectionCamera projectionCamera2) {
        Camera camera = mc.getEntityRenderDispatcher().camera;
        Vec3d pos = camera.getPos();
        projectionCamera2.x = pos.getX();
        projectionCamera2.y = pos.getY();
        projectionCamera2.z = pos.getZ();
        RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()).mul(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()), projectionCamera2.quaternionf);
        projectionCamera2.quaternionf.conjugate();
        projectionCamera2.id_3403 = ((GameRendererAccessor)mc.gameRenderer).callGetFov(camera, mc.getRenderTickCounter().getTickDelta(false), true);
        projectionCamera2.id_7978 = false;
        projectionCamera2.id_6909 = false;
        projectionCamera2.id_7409 = false;
        if ((Boolean)mc.options.getBobView().getValue() && mc.getCameraEntity() instanceof AbstractClientPlayerEntity player) {
            id_9378(projectionCamera2, player);
        }
    }

    private static void id_9378(ProjectionCamera projectionCamera2, AbstractClientPlayerEntity player) {
        float tickDelta = mc.getRenderTickCounter().getTickDelta(false);
        float distanceMoved = player.distanceMoved;
        float lastDistanceMoved = player.lastDistanceMoved;
        float var5 = distanceMoved - lastDistanceMoved;
        float var6 = -(distanceMoved + var5 * tickDelta);
        float var7 = MathHelper.lerp(tickDelta, player.prevStrideDistance, player.strideDistance);
        float var8 = MathHelper.sin(var6 * 3.1415927F) * var7 * 0.5F;
        float var9 = -Math.abs(MathHelper.cos(var6 * 3.1415927F) * var7);
        float var10 = MathHelper.sin(var6 * 3.1415927F) * var7 * 3.0F;
        float var11 = Math.abs(MathHelper.cos(var6 * 3.1415927F - 0.2F) * var7) * 5.0F;
        float var12 = var10 * 0.017453292F;
        float var13 = var11 * 0.017453292F;
        projectionCamera2.id_6909 = var12 != 0.0F;
        if (projectionCamera2.id_6909) {
            projectionCamera2.quaternionf2.setAngleAxis(var12, 0.0F, 0.0F, 1.0F).conjugate();
        }

        projectionCamera2.id_7409 = var13 != 0.0F;
        if (projectionCamera2.id_7409) {
            projectionCamera2.quaternionf3.setAngleAxis(var13, 1.0F, 0.0F, 0.0F).conjugate();
        }

        projectionCamera2.id_7977 = var8;
        projectionCamera2.Cls_021 = -var9;
        projectionCamera2.id_7978 = true;
    }

    public static Vector2f computeVector2f(double x, double y, double z) {
        ProjectionCamera projectionCamera = getProjectionCamera();
        Vector3f vector3f = new Vector3f((float)(projectionCamera.x - x), (float)(projectionCamera.y - y), (float)(projectionCamera.z - z));
        vector3f.rotate(projectionCamera.quaternionf);
        if (projectionCamera.id_7978) {
            id_9368(projectionCamera, vector3f);
        }

        return computeVector2f(vector3f, projectionCamera.id_3403);
    }

    private static ProjectionCamera getProjectionCamera() {
        ProjectionCamera projectionCamera22 = null;

        if (depth <= 0) {
            captureCamera(projectionCamera2);
            projectionCamera22 = projectionCamera2;
        } else {
            projectionCamera22 = projectionCamera;
        }

        return projectionCamera22;
    }

    public static Vector2f computeVector2f(Vec3d position) {
        return computeVector2f(position.getX(), position.getY(), position.getZ());
    }

    private static Vector2f computeVector2f(Vector3f vector3f, double var1) {
        float var3 = mc.getWindow().getScaledWidth() / 2.0F;
        float var4 = mc.getWindow().getScaledHeight() / 2.0F;
        float x = vector3f.x;
        float y = vector3f.y;
        float z = vector3f.z;
        double var8 = var4 / (z * Math.tan(Math.toRadians(var1 / 2.0)));
        return z < 0.0F ? new Vector2f((float)(-x * var8 + var3), (float)(var4 - y * var8)) : new Vector2f(3.4028235E38F, 3.4028235E38F);
    }

    public static void begin() {
        if (depth++ == 0) {
            captureCamera(projectionCamera);
        }
    }

    public static void end() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (depth > 0) {
            depth--;
        }
    }
}
