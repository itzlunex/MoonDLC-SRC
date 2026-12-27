package us.m0vy.moondlc.m0vyguard;

import java.util.SplittableRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public final class AdaptiveRotationSmoother implements AuraRotationMode {
    private final SplittableRandom splittableRandom = new SplittableRandom();
    private final HumanizedNoise humanizedNoise = new HumanizedNoise(RotationProfile.ADAPTIVE);
    private final RotationInertia rotationInertia = new RotationInertia();
    private boolean id_6965;
    private float yaw;
    private float pitch;
    private float id_6968;
    private float id_3469;

    @Override
    public void reset(LivingEntity entity) {
        this.reset();
    }

    @Override
    public void reset() {
        this.id_6965 = false;
        this.yaw = 0.0F;
        this.pitch = 0.0F;
        this.id_6968 = 0.0F;
        this.id_3469 = 0.0F;
        this.humanizedNoise.id_0426();
        this.rotationInertia.reset();
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        if (rotation != null && rotation2 != null) {
            this.Cls_270(rotation2);
            boolean var6 = !var5 || !var4;
            this.humanizedNoise.updateWrist();
            float var7 = var6 ? 0.5F : 0.22F;
            float diff = AngleUtil.computeDiff(rotation.getYaw(), rotation2.getYaw() + this.id_6968 * var7);
            float var9 = MathHelper.clamp(rotation2.getPitch() + this.id_3469 * var7, -90.0F, 90.0F);
            float var10 = diff - rotation.getYaw();
            float var11 = var9 - rotation.getPitch();
            float var12 = (float)Math.hypot(var10, var11);
            float var13 = this.humanizedNoise.nextSpeedFactor(var12, var4);
            float var14 = this.humanizedNoise.id_0412(AimAxis.YAW) * 0.04F;
            float var15 = this.humanizedNoise.id_0412(AimAxis.PITCH) * 0.03F;
            float var16 = this.humanizedNoise.id_0415(AimAxis.YAW, var4);
            float var17 = this.humanizedNoise.id_0415(AimAxis.PITCH, var4);
            double var18 = var6 ? 1.02 : 1.03 + this.splittableRandom.nextDouble() * 0.08;
            double var20 = var6 ? 1.05 : 1.05 + this.splittableRandom.nextDouble() * 0.1;
            float var22 = var6 ? 120.0F : 85.0F;
            float var23 = var6 ? 60.0F : 40.0F;
            float var24 = this.Cls_321(var10, var22, 45.0F, var18, var14, var16, var13, var4, var5);
            float var25 = this.Cls_321(var11, var23, 35.0F, var20, var15, var17, var13, var4, var5);
            if (!var4 && !var5) {
                var25 += this.humanizedNoise.Cls_461(var24);
            }

            return new RotationAngles(rotation.getYaw() + var24, MathHelper.clamp(rotation.getPitch() + var25, -90.0F, 90.0F));
        } else {
            return rotation != null ? rotation : rotation2;
        }
    }

    public RotationAngles computeRotation(RotationAngles a, RotationAngles b2) {
        return this.rotationInertia.computeRotation(a, b2);
    }

    private float Cls_321(float var1, float var2, float var3, double var4, float var6, float var7, float var8, boolean var9, boolean var10) {
        if (Float.isFinite(var1) && !(Math.abs(var1) <= 1.0E-5F)) {
            float var11 = Math.abs(var1);
            float var12 = MathHelper.clamp(var11 / var3, 0.0F, 1.0F);
            float var13 = (float)Math.pow(var12, var4);
            float var14;
            if (!var10) {
                var14 = MathHelper.clamp(
                    var7 + var6 * 0.16F + 0.25F,
                    1.1F,
                    1.45F
                );
            } else if (var9) {
                var14 = MathHelper.clamp(var7 + var6 * 0.1F + 0.14F, 1.08F, 1.28F);
            } else {
                float var15 = 0.85F
                    + (float)this.splittableRandom.nextDouble() * 0.14999998F;
                var14 = MathHelper.clamp(
                    var15 * var7 * var8 + var6, 0.9F, 1.25F
                );
            }

            float var20 = !var10
                ? Math.max(var13, 0.82F)
                : (var9 ? Math.max(var13, 0.72F) : Math.max(var13, 0.6F));
            float var16 = var2 * var20 * var14;
            float var17 = Math.min(var11, Math.min(var2, var16));
            return Math.copySign(var17, var1);
        } else {
            return 0.0F;
        }
    }

    @Override
    public float id_0417() {
        return 45.0F;
    }

    @Override
    public float id_0418() {
        return 90.0F;
    }

    private void Cls_270(RotationAngles rotation) {
        if (!this.id_6965) {
            this.yaw = rotation.getYaw();
            this.pitch = rotation.getPitch();
            this.id_6968 = 0.0F;
            this.id_3469 = 0.0F;
            this.id_6965 = true;
        } else {
            float end = MathHelper.clamp(AngleUtil.angleDifference(this.yaw, rotation.getYaw()), -45.0F, 45.0F);
            float end2 = MathHelper.clamp(rotation.getPitch() - this.pitch, -25.0F, 25.0F);
            this.id_6968 = MathHelper.lerp(0.55F, this.id_6968, end);
            this.id_3469 = MathHelper.lerp(0.55F, this.id_3469, end2);
            this.yaw = rotation.getYaw();
            this.pitch = rotation.getPitch();
        }
    }
}
