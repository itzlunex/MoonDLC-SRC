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

public class Cls_602 implements Cls_595 {
    private static float id_9364;
    private static float id_9365;
    private static Cls_468 id_9366 = new Cls_468();
    private static Cls_468 id_9367 = new Cls_468();
    private static int id_5349;

    private static void id_9368(Cls_468 var0, Vector3f var1) {
        if (var0.id_6909) {
            id_6219(var1, var0.id_3007);
        }

        if (var0.id_7409) {
            id_9369(var1, var0.id_0131);
        }

        var1.add(var0.id_7977, var0.Cls_021, 0.0F);
    }

    private static double id_9370(Vec3d var0) {
        return var0.getZ();
    }

    private static boolean id_9371() {
        return Cls_834.id_0025();
    }

    private static Vector2f id_9372(double var0, double var2, double var4) {
        return id_1059(var0, var2, var4);
    }

    private static Cls_468 id_9373() {
        return id_9374();
    }

    private static Vector3f id_9369(Vector3f var0, Quaternionfc var1) {
        return var0.rotate(var1);
    }

    private static void Cls_341(Cls_468 var0) {
        id_9375(var0);
    }

    private static Vector2f id_9376(Vector3f var0, double var1) {
        return id_9377(var0, var1);
    }

    private static void id_9375(Cls_468 var0) {
        Camera var1 = mc.getEntityRenderDispatcher().camera;
        Vec3d var2 = var1.getPos();
        var0.id_6318 = var2.getX();
        var0.id_7976 = var2.getY();
        var0.id_2888 = var2.getZ();
        RotationAxis.POSITIVE_Y.rotationDegrees(-var1.getYaw()).mul(RotationAxis.POSITIVE_X.rotationDegrees(var1.getPitch()), var0.id_6874);
        var0.id_6874.conjugate();
        var0.id_3403 = ((GameRendererAccessor)mc.gameRenderer).callGetFov(var1, mc.getRenderTickCounter().getTickDelta(false), true);
        var0.id_7978 = false;
        var0.id_6909 = false;
        var0.id_7409 = false;
        if ((Boolean)mc.options.getBobView().getValue() && mc.getCameraEntity() instanceof AbstractClientPlayerEntity var3) {
            id_9378(var0, var3);
        }
    }

    private static void id_9378(Cls_468 var0, AbstractClientPlayerEntity var1) {
        float var2 = mc.getRenderTickCounter().getTickDelta(false);
        float var3 = var1.distanceMoved;
        float var4 = var1.lastDistanceMoved;
        float var5 = var3 - var4;
        float var6 = -(var3 + var5 * var2);
        float var7 = MathHelper.lerp(var2, var1.prevStrideDistance, var1.strideDistance);
        float var8 = MathHelper.sin(var6 * 3.1415927F) * var7 * 0.5F;
        float var9 = -Math.abs(MathHelper.cos(var6 * 3.1415927F) * var7);
        float var10 = MathHelper.sin(var6 * 3.1415927F) * var7 * 3.0F;
        float var11 = Math.abs(MathHelper.cos(var6 * 3.1415927F - 0.2F) * var7) * 5.0F;
        float var12 = var10 * 0.017453292F;
        float var13 = var11 * 0.017453292F;
        var0.id_6909 = var12 != 0.0F;
        if (var0.id_6909) {
            var0.id_3007.setAngleAxis(var12, 0.0F, 0.0F, 1.0F).conjugate();
        }

        var0.id_7409 = var13 != 0.0F;
        if (var0.id_7409) {
            var0.id_0131.setAngleAxis(var13, 1.0F, 0.0F, 0.0F).conjugate();
        }

        var0.id_7977 = var8;
        var0.Cls_021 = -var9;
        var0.id_7978 = true;
    }

    public static Vector2f id_1059(double var0, double var2, double var4) {
        Cls_468 var6 = id_9373();
        Vector3f var7 = new Vector3f((float)(var6.id_6318 - var0), (float)(var6.id_7976 - var2), (float)(var6.id_2888 - var4));
        id_9379(var7, var6.id_6874);
        if (var6.id_7978) {
            id_9368(var6, var7);
        }

        return id_9376(var7, var6.id_3403);
    }

    private static Cls_468 id_9374() {
        Cls_468 var0 = null;

        if (id_5349 <= 0) {
            id_4581(id_9367);
            var0 = id_9367;
        } else {
            var0 = id_9366;
        }

        return var0;
    }

    private static Vector3f id_9379(Vector3f var0, Quaternionfc var1) {
        return var0.rotate(var1);
    }

    private static String[] ukp0aiw5rc4fi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_4581(Cls_468 var0) {
        id_9375(var0);
    }

    public static Vector2f FlameHandsModule(Vec3d var0) {
        return id_9372(var0.getX(), var0.getY(), id_9370(var0));
    }

    private static Vector2f id_9377(Vector3f var0, double var1) {
        float var3 = mc.getWindow().getScaledWidth() / 2.0F;
        float var4 = mc.getWindow().getScaledHeight() / 2.0F;
        float var5 = var0.x;
        float var6 = var0.y;
        float var7 = var0.z;
        double var8 = var4 / (var7 * Math.tan(Math.toRadians(var1 / 2.0)));
        return var7 < 0.0F ? new Vector2f((float)(-var5 * var8 + var3), (float)(var4 - var6 * var8)) : new Vector2f(3.4028235E38F, 3.4028235E38F);
    }

    public static void id_1060() {
        if (id_5349++ == 0) {
            Cls_341(id_9366);
        }
    }

    public static void id_1061() {
        if (id_9371()) {
            throw null;
        }

        if (id_5349 > 0) {
            id_5349--;
        }
    }

    private static Vector3f id_6219(Vector3f var0, Quaternionfc var1) {
        return var0.rotate(var1);
    }
}
