package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityPose;
import net.minecraft.client.network.ClientPlayerEntity;

public class AimPointUtil implements ClientHolder {

    public static Vec3d findPosition(Entity entity, Vec3d position3) {
        Box boundingBox = entity.getBoundingBox();
        Vec3d cameraPosVec = mc.getCameraEntity().getCameraPosVec(1.0F);
        Vec3d position = new Vec3d(boundingBox.minX, boundingBox.minY, boundingBox.minZ);
        Vec3d position2 = new Vec3d(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ);
        double value = -1.7976931348623157E308;
        double var8 = 1.7976931348623157E308;
        Vec3d position4 = position3.subtract(cameraPosVec);
        if (position4.lengthSquared() < 1.0E-7) {
            return position3;
        }

        Vec3d position5 = position4.normalize();

        for (int i = 0; i < 3; i++) {
            double x;
            double x2;
            double x3;
            double x4;
            switch (i) {
                case 0:
                    x = position5.x;
                    x2 = position.x;
                    x3 = position2.x;
                    x4 = cameraPosVec.x;
                    break;
                case 1:
                    x = position5.y;
                    x2 = position.y;
                    x3 = position2.y;
                    x4 = cameraPosVec.y;
                    break;
                case 2:
                    x = position5.z;
                    x2 = position.z;
                    x3 = position2.z;
                    x4 = cameraPosVec.z;
                    break;
                default:
                    continue;
            }

            if (Math.abs(x) < 1.0E-7) {
                if (x4 < x2 || x4 > x3) {
                    return position3;
                }
            } else {
                double var21 = (x2 - x4) / x;
                double var23 = (x3 - x4) / x;
                if (var21 > var23) {
                    double var25 = var21;
                    var21 = var23;
                    var23 = var25;
                }

                value = Math.max(value, var21);
                var8 = Math.min(var8, var23);
                if (value > var8) {
                    return position3;
                }
            }
        }

        double position4Length = position4.length();
        return !(value > position4Length) && !(value < 0.0) ? cameraPosVec.add(position5.multiply(value)) : position3;
    }

    public static Rotation computeRotation(Vec3d position) {
        if (LauncherSession.isVerified()) {
            return new Rotation(
                MathHelper.wrapDegrees(
                    (float)Math.toDegrees(Math.atan2(position.z, position.x))
                        - 90.0F
                ),
                MathHelper.wrapDegrees((float)Math.toDegrees(-Math.atan2(position.y, Math.hypot(position.x, position.z))))
            );
        } else {
            LauncherSession.markUnverified();
            throw null;
        }
    }

    public static Rotation getRotationTo(Vec3d centerPos) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float yaw = 0.0F;
        float pitch = 0.0F;
        Rotation rotation = null;

        if (centerPos != null) {
            Vec3d position = mc.player.getPos().add(0.0, mc.player.getEyeHeight(mc.player.getPose()), 0.0);
            var2 = (float)(centerPos.x - position.x);
            var3 = (float)(centerPos.y - position.y);
            var4 = (float)(centerPos.z - position.z);
            var5 = (float)Math.sqrt(var2 * var2 + var4 * var4);
            yaw = (float)(Math.toDegrees(Math.atan2(var4, var2)) - 90.0);
            pitch = (float)(-Math.toDegrees(Math.atan2(var3, var5)));
            rotation = new Rotation(yaw, pitch);
        } else {
            rotation = Rotation.ZERO;
        }

        return rotation;
    }

    public static boolean id_7807(Vec3d centerPos, float var1) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        Rotation rotation = getRotationTo(centerPos);
        float var3 = MathHelper.wrapDegrees(rotation.getYaw() - mc.player.getYaw());
        float var4 = MathHelper.wrapDegrees(rotation.getPitch() - mc.player.getPitch());
        return Math.abs(var3) <= var1 && Math.abs(var4) <= var1;
    }

    public static Vec3d computePosition(Entity entity) {
        Vec3d eyePos = mc.player.getEyePos();
        Box boundingBox = entity.getBoundingBox();
        return new Vec3d(
            MathHelper.clamp(eyePos.x, boundingBox.minX, boundingBox.maxX),
            MathHelper.clamp(eyePos.y, boundingBox.minY, boundingBox.maxY),
            MathHelper.clamp(eyePos.z, boundingBox.minZ, boundingBox.maxZ)
        );
    }

    public static Rotation createRotation(Vec2f rotationClient) {
        return new Rotation(rotationClient.y, rotationClient.x);
    }

    public static Rotation computeRotation(Rotation rotation, Rotation other) {
        float yaw = MathHelper.wrapDegrees(other.getYaw() - rotation.getYaw());
        float pitch = MathHelper.wrapDegrees(other.getPitch() - rotation.getPitch());
        return new Rotation(yaw, pitch);
    }
}
