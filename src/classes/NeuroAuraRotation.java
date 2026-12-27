package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public final class NeuroAuraRotation implements AuraRotationMode {
    private final NeuroRotationManager neuroRotationManager = NeuroRotationManager.getInstance();
    private final float[] values = new float[22];
    private final float[] values2 = new float[24];
    private final float[] values3 = new float[2];
    private float value;
    private float value2;
    private float yaw;
    private float pitch;
    private float id_1992;
    private float id_10614;
    private boolean id_0342;

    @Override
    public void reset(LivingEntity entity) {
        this.reset();
    }

    @Override
    public void reset() {
        this.value = 0.0F;
        this.value2 = 0.0F;
        this.yaw = 0.0F;
        this.pitch = 0.0F;
        this.id_1992 = 0.0F;
        this.id_10614 = 0.0F;
        this.id_0342 = false;
    }

    @Override
    public RotationAngles computeRotation(RotationAngles d, RotationAngles rotation, LivingEntity c, boolean i, boolean var5) {
        if (d != null && rotation != null && c != null && mc.player != null) {
            RotationAngles e = AngleUtil.rotationTo(c.getBoundingBox().getCenter());
            RotationAngles rotation2 = i ? this.computeRotation(c, e) : e;
            this.id_3768(e);
            float var8 = AngleUtil.angleDifference(d.getYaw(), rotation2.getYaw());
            float var9 = rotation2.getPitch() - d.getPitch();
            float start = id_10617(var8, i ? 86.0F : 42.0F, 0.72F, i ? this.id_1992 * 0.6F : 0.0F);
            float start2 = id_10617(var9, i ? 58.0F : 28.0F, 0.68F, i ? this.id_10614 * 0.6F : 0.0F);
            NeuroFeatureUtil.id_1822(this.values, mc.player, c, d, e, this.value, this.value2, this.neuroRotationManager.id_0926(), i);
            float value = start;
            float value2 = start2;
            if (this.neuroRotationManager.id_4233(this.values, this.values2, this.values3)) {
                float end = Cls_450(this.values3[0] * 90.0F, var8, 90.0F);
                float end2 = Cls_450(this.values3[1] * 45.0F, var9, 60.0F);
                float var16 = this.neuroRotationManager.id_2612();
                float var17 = i ? (var5 ? 0.68F : 0.25F) : 0.92F;
                float delta = Math.min(var17, var16);
                value = MathHelper.lerp(delta, start, end);
                value2 = MathHelper.lerp(delta, start2, end2);
            }

            if (var5 && !i) {
                float max = MathHelper.clamp(3.5F + Math.abs(this.id_1992) * 1.1F, 3.5F, 18.0F);
                float max2 = MathHelper.clamp(2.5F + Math.abs(this.id_10614), 2.5F, 12.0F);
                value = MathHelper.clamp(value, -max, max);
                value2 = MathHelper.clamp(value2, -max2, max2);
            }

            value = id_10618(value, var8);
            value2 = id_10618(value2, var9);
            this.value = value;
            this.value2 = value2;
            return new RotationAngles(d.getYaw() + value, MathHelper.clamp(d.getPitch() + value2, -90.0F, 90.0F));
        } else {
            return d != null ? d : rotation;
        }
    }

    @Override
    public float id_0417() {
        return MathHelper.clamp(this.neuroRotationManager.id_4197() * 0.55F, 4.0F, 12.0F);
    }

    private void id_3768(RotationAngles e) {
        if (!this.id_0342) {
            this.yaw = e.getYaw();
            this.pitch = e.getPitch();
            this.id_1992 = 0.0F;
            this.id_10614 = 0.0F;
            this.id_0342 = true;
        } else {
            float value = AngleUtil.angleDifference(this.yaw, e.getYaw());
            float value2 = e.getPitch() - this.pitch;
            this.id_1992 = MathHelper.lerp(0.65F, this.id_1992, MathHelper.clamp(value, -30.0F, 30.0F));
            this.id_10614 = MathHelper.lerp(0.65F, this.id_10614, MathHelper.clamp(value2, -18.0F, 18.0F));
            this.yaw = e.getYaw();
            this.pitch = e.getPitch();
        }
    }

    @Override
    public float id_0418() {
        return MathHelper.clamp(
            this.neuroRotationManager.id_4234() * 0.55F,
            6.0F,
            18.0F
        );
    }

    private static double id_5710(double var0, double x) {
        double var4 = 0.0;

        block1: {
            if (Double.isFinite(var0)) {
                if (Double.isFinite(x)) {
                    var4 = var0 * 0.75
                        + x * 0.25;
                    break block1;
                }
            }

            var4 = 0.0;
        }

        return var4;
    }

    private RotationAngles computeRotation(LivingEntity c, RotationAngles e) {
        Vec3d velocity = c.getVelocity();
        Vec3d velocity2 = mc.player.getVelocity();
        double var5 = c.getX() - c.prevX;
        double var7 = c.getY() - c.prevY;
        double var9 = c.getZ() - c.prevZ;
        double var11 = id_5710(var5, velocity.x);
        double var13 = id_5710(var7, velocity.y);
        double var15 = id_5710(var9, velocity.z);
        double var17 = (var11 - velocity2.x) * 1.0;
        double value = (var13 - velocity2.y) * 1.0;
        double var21 = (var15 - velocity2.z) * 1.0;
        double var23 = Math.hypot(var17, var21);
        if (var23 > 1.25) {
            double var25 = 1.25 / var23;
            var17 *= var25;
            var21 *= var25;
        }

        value = MathHelper.clamp(value, -0.8, 0.8);
        if (Double.isFinite(var17) && Double.isFinite(value) && Double.isFinite(var21)) {
            Box boundingBox = c.getBoundingBox();
            Vec3d pos = new Vec3d(
                (boundingBox.minX + boundingBox.maxX) * 0.5 + var17,
                (boundingBox.minY + boundingBox.maxY) * 0.5 + value,
                (boundingBox.minZ + boundingBox.maxZ) * 0.5 + var21
            );
            return AngleUtil.rotationTo(pos);
        } else {
            return e;
        }
    }

    private static float Cls_450(float value, float var1, float var2) {
        float max = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        if (Float.isFinite(value)) {
            max = Math.min(var2, Math.abs(var1) * 1.35F + 1.25F);
            var4 = MathHelper.clamp(value, -max, max);
            if (Math.abs(var1) > 2.0F) {
                if (Math.signum(var4) != Math.signum(var1)) {
                    var4 *= 0.15F;
                }
            }

            var5 = var4;
        } else {
            var5 = 0.0F;
        }

        return var5;
    }

    private static float id_10617(float var0, float max2, float var2, float var3) {
        float max = Math.min(max2, 4.0F + Math.abs(var0) * 0.82F);
        float var5 = MathHelper.clamp(var0 * var2, -max, max);
        return MathHelper.clamp(var3 + var5, -max2, max2);
    }

    private static float id_10618(float value, float var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (Math.abs(var1) < 0.05F) {
            return MathHelper.clamp(value, -0.35F, 0.35F);
        }

        float var2 = var1 - value;
        return Math.abs(var2) > Math.abs(var1) + 1.0F ? MathHelper.clamp(value, -Math.abs(var1), Math.abs(var1)) : value;
    }
}
