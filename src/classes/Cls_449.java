package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityPose;
import net.minecraft.client.network.ClientPlayerEntity;

public class Cls_449 implements Cls_595 {
    private static double Cls_312(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    private static String[] id_7799(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static Vec3d id_7800(Entity var0, Vec3d var1) {
        Box var2 = var0.getBoundingBox();
        Vec3d var3 = mc.getCameraEntity().getCameraPosVec(1.0F);
        Vec3d var4 = new Vec3d(var2.minX, var2.minY, var2.minZ);
        Vec3d var5 = new Vec3d(var2.maxX, var2.maxY, var2.maxZ);
        double var6 = -1.7976931348623157E308;
        double var8 = 1.7976931348623157E308;
        Vec3d var10 = var1.subtract(var3);
        if (var10.lengthSquared() < 1.0E-7) {
            return var1;
        }

        Vec3d var11 = var10.normalize();

        for (int var12 = 0; var12 < 3; var12++) {
            double var13;
            double var15;
            double var17;
            double var19;
            switch (var12) {
                case 0:
                    var13 = var11.x;
                    var15 = var4.x;
                    var17 = var5.x;
                    var19 = var3.x;
                    break;
                case 1:
                    var13 = var11.y;
                    var15 = var4.y;
                    var17 = var5.y;
                    var19 = var3.y;
                    break;
                case 2:
                    var13 = var11.z;
                    var15 = var4.z;
                    var17 = var5.z;
                    var19 = var3.z;
                    break;
                default:
                    continue;
            }

            if (Math.abs(var13) < 1.0E-7) {
                if (var19 < var15 || var19 > var17) {
                    return var1;
                }
            } else {
                double var21 = (var15 - var19) / var13;
                double var23 = (var17 - var19) / var13;
                if (var21 > var23) {
                    double var25 = var21;
                    var21 = var23;
                    var23 = var25;
                }

                var6 = Math.max(var6, var21);
                var8 = Math.min(var8, var23);
                if (var6 > var8) {
                    return var1;
                }
            }
        }

        double var27 = var10.length();
        return !(var6 > var27) && !(var6 < 0.0) ? var3.add(var11.multiply(var6)) : var1;
    }

    private static double id_7801(double var0) {
        return Math.toDegrees(var0);
    }

    private static float id_7802(ClientPlayerEntity var0, EntityPose var1) {
        return var0.getEyeHeight(var1);
    }

    private static String[] ye98569g(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    private static EntityPose id_7803(ClientPlayerEntity var0) {
        return var0.getPose();
    }

    public static Cls_356 id_5765(Vec3d var0) {
        if (Cls_834.id_0021()) {
            return new Cls_356(
                MathHelper.wrapDegrees(
                    (float)Math.toDegrees(Math.atan2(var0.z, var0.x))
                        - 90.0F
                ),
                MathHelper.wrapDegrees((float)Math.toDegrees(-Math.atan2(var0.y, Math.hypot(var0.x, var0.z))))
            );
        } else {
            Cls_834.id_0022();
            throw null;
        }
    }

    private static float Cls_736(float var0) {
        return MathHelper.wrapDegrees(var0);
    }

    public static Cls_356 id_7805(Vec3d var0) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        Cls_356 var8 = null;

        if (var0 != null) {
            Vec3d var1 = mc.player.getPos().add(0.0, id_7802(mc.player, id_7803(mc.player)), 0.0);
            var2 = (float)(var0.x - var1.x);
            var3 = (float)(var0.y - var1.y);
            var4 = (float)(var0.z - var1.z);
            var5 = (float)Math.sqrt(var2 * var2 + var4 * var4);
            var6 = (float)(Math.toDegrees(Math.atan2(var4, var2)) - 90.0);
            var7 = (float)(-id_7801(Math.atan2(var3, var5)));
            var8 = new Cls_356(var6, var7);
        } else {
            var8 = Cls_356.id_6260;
        }

        return var8;
    }

    private static float id_7806(float var0) {
        return MathHelper.wrapDegrees(var0);
    }

    public static boolean id_7807(Vec3d var0, float var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_356 var2 = id_7805(var0);
        float var3 = id_7806(var2.id_4529() - mc.player.getYaw());
        float var4 = Cls_736(var2.id_6263() - mc.player.getPitch());
        return Math.abs(var3) <= var1 && Math.abs(var4) <= var1;
    }

    public static Vec3d id_7808(Entity var0) {
        Vec3d var1 = mc.player.getEyePos();
        Box var2 = var0.getBoundingBox();
        return new Vec3d(
            Cls_312(var1.x, var2.minX, var2.maxX),
            id_4536(var1.y, var2.minY, var2.maxY),
            MathHelper.clamp(var1.z, var2.minZ, var2.maxZ)
        );
    }

    private static double id_4536(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    public static Cls_356 id_6030(Vec2f var0) {
        return new Cls_356(var0.y, var0.x);
    }

    public static Cls_356 Cls_002(Cls_356 var0, Cls_356 var1) {
        float var2 = MathHelper.wrapDegrees(var1.id_4529() - var0.id_4529());
        float var3 = MathHelper.wrapDegrees(var1.id_6263() - var0.id_6263());
        return new Cls_356(var2, var3);
    }
}
