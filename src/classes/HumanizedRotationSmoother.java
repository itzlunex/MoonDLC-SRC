package us.m0vy.moondlc.m0vyguard;

import java.util.SplittableRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public final class HumanizedRotationSmoother implements AuraRotationMode {
    private final SplittableRandom splittableRandom = new SplittableRandom();
    private final HumanizedNoise humanizedNoise = new HumanizedNoise(RotationProfile.HUMANIZED);
    private boolean id_0384;
    private float yaw;
    private float id_0386;
    private float id_0387;
    private float id_0388;
    private float id_0389;
    private float id_0390;
    private float pitch;
    private float id_0392;
    private int id_0393;
    private final RotationInertia rotationInertia = new RotationInertia();

    @Override
    public void reset(LivingEntity entity) {
        this.reset();
    }

    public RotationAngles computeRotation(RotationAngles a, RotationAngles b2) {
        return this.rotationInertia.computeRotation(a, b2);
    }

    @Override
    public void reset() {
        this.id_0384 = false;
        this.yaw = 0.0F;
        this.id_0386 = 0.0F;
        this.id_0387 = 0.0F;
        this.id_0388 = 0.0F;
        this.id_0389 = 0.0F;
        this.id_0390 = 0.0F;
        this.pitch = 0.0F;
        this.id_0392 = 0.0F;
        this.id_0393 = 0;
        this.humanizedNoise.id_0426();
        this.rotationInertia.reset();
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        if (rotation != null && rotation2 != null && entity != null && mc.player != null) {
            boolean var6 = var4 || !var5;
            this.humanizedNoise.updateWrist();
            double var7 = entity.getX() - mc.player.getX();
            double var9 = entity.getZ() - mc.player.getZ();
            double var11 = var7 * var7 + var9 * var9;
            float b = this.id_0405(rotation, rotation2, var11, var6);
            b = AngleUtil.computeDiff(rotation.getYaw(), b);
            float pitch = MathHelper.clamp(rotation2.getPitch(), -90.0F, 90.0F);
            float var15 = b - rotation.getYaw();
            float var16 = pitch - rotation.getPitch();
            float var17 = (float)Math.hypot(var15, var16);
            if (var6) {
                this.id_0392 = 0.0F;
                this.id_0393 = 0;
            } else if (var17 > 25.0F && this.id_0393 <= 0 && this.splittableRandom.nextDouble() < 0.18) {
                this.id_0392 = (float)(this.splittableRandom.nextDouble() * 2.5 - 1.25);
                this.id_0393 = this.splittableRandom.nextInt(4, 10);
            } else if (this.id_0393 > 0) {
                this.id_0393--;
                this.id_0392 *= 0.65F;
            } else {
                this.id_0392 = 0.0F;
            }

            float var18 = var6 ? 0.0F : this.id_0408(var17, var11, var4, var5);
            this.id_0409(var18);
            this.id_0410(entity, b + this.id_0392, pitch, var18);
            float var19 = this.humanizedNoise.nextSpeedFactor(var17, var6);
            float var20 = this.humanizedNoise.id_0412(AimAxis.YAW) * 0.07F;
            float var21 = this.humanizedNoise.id_0412(AimAxis.PITCH) * 0.055F;
            float var22 = this.humanizedNoise.id_0415(AimAxis.YAW, var6);
            float var23 = this.humanizedNoise.id_0415(AimAxis.PITCH, var6);
            float var24 = this.id_0416(this.id_0390 - rotation.getYaw(), 20.0F, 54.0F, 42.0F, var19, var20, var22, var6, var5);
            float var25 = this.id_0416(this.pitch - rotation.getPitch(), 14.0F, 42.0F, 28.0F, var19, var21, var23, var6, var5);
            if (!var6) {
                var25 += this.humanizedNoise.Cls_461(var24);
            }

            float yaw = rotation.getYaw() + var24;
            float pitch2 = MathHelper.clamp(rotation.getPitch() + var25, -90.0F, 90.0F);
            return new RotationAngles(yaw, pitch2);
        } else {
            return rotation != null ? rotation : rotation2;
        }
    }

    private float id_0408(float var1, double var2, boolean var4, boolean var5) {
        if (!(var2 < 0.1599999964237213) && (var4 || var5)) {
            float var6 = 1.0F - MathHelper.clamp(var1 / 14.0F, 0.0F, 1.0F);
            return var6 * var6 * (var4 ? 0.35F : 0.65F);
        } else {
            return 0.0F;
        }
    }

    @Override
    public float id_0417() {
        return 14.0F;
    }

    @Override
    public float id_0418() {
        return 22.0F;
    }

    private void id_0410(LivingEntity entity, float var2, float pitch, float var4) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (var4 <= 1.0E-5F) {
            this.id_0390 = var2;
            this.pitch = pitch;
        } else {
            float var5 = var2 + this.id_0386 * var4;
            float pitch2 = MathHelper.clamp(
                pitch + this.id_0387 * var4,
                -90.0F,
                90.0F
            );
            if (this.isPresent(entity, var5, pitch2)) {
                this.id_0390 = var5;
                this.pitch = pitch2;
            } else {
                this.id_0386 = this.id_0386 * 0.5F;
                this.id_0387 = this.id_0387 * 0.5F;
                var5 = var2 + this.id_0386 * var4;
                pitch2 = MathHelper.clamp(
                    pitch + this.id_0387 * var4, -90.0F, 90.0F
                );
                if (this.isPresent(entity, var5, pitch2)) {
                    this.id_0390 = var5;
                    this.pitch = pitch2;
                } else {
                    this.id_0386 = 0.0F;
                    this.id_0387 = 0.0F;
                    this.id_0388 = 0.0F;
                    this.id_0389 = 0.0F;
                    this.id_0390 = var2;
                    this.pitch = pitch;
                }
            }
        }
    }

    private float id_0405(RotationAngles rotation, RotationAngles rotation2, double var3, boolean var5) {
        if (var5) {
            this.yaw = rotation2.getYaw();
            this.id_0384 = true;
            return this.yaw;
        } else if (var3 >= 0.1599999964237213) {
            this.yaw = rotation2.getYaw();
            this.id_0384 = true;
            return this.yaw;
        } else {
            return this.id_0384 ? this.yaw : rotation.getYaw();
        }
    }

    private float nextSigned() {
        return (float)(this.splittableRandom.nextDouble() * 2.0 - 1.0);
    }

    private float id_0416(float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9) {
        float var10 = Math.abs(var1);
        if (var10 <= 1.0E-5F) {
            return 0.0F;
        }

        float var11 = MathHelper.clamp(var10 / var4, 0.0F, 1.0F);
        float var12 = var11 * var11 * (3.0F - 2.0F * var11);
        float var13 = Math.min(var10, var2 + (var3 - var2) * var12);
        float var14;
        if (!var8 && var9) {
            float var15 = 0.78F + (float)this.splittableRandom.nextDouble() * 0.22000003F;
            var14 = MathHelper.clamp(var15 * var5 * var7 + var6, 0.65F, 1.08F);
        } else {
            var14 = MathHelper.clamp(var7 + var6 * 0.18F, 0.92F, 1.15F);
        }

        float var17;
        if (!var8 && var9) {
            var17 = Math.min(var10, Math.min(var3, var13 * var14));
        } else {
            float var16 = Math.max(var13 * var14, var10 * 0.93F);
            var17 = Math.min(var10, Math.min(var3, var16));
        }

        return Math.copySign(var17, var1);
    }

    private void id_0409(float var1) {
        if (var1 <= 1.0E-5F) {
            this.id_0386 *= 0.5F;
            this.id_0387 *= 0.5F;
            this.id_0388 = 0.0F;
            this.id_0389 = 0.0F;
        } else {
            float var2 = this.nextSigned() * (0.22F + var1 * 0.22F);
            float var3 = this.nextSigned() * (0.15F + var1 * 0.15F);
            this.id_0388 = MathHelper.clamp(this.id_0388 * 0.68F + var2, -0.65F, 0.65F);
            this.id_0389 = MathHelper.clamp(this.id_0389 * 0.68F + var3, -0.45F, 0.45F);
            this.id_0386 = MathHelper.clamp(this.id_0386 + this.id_0388, -4.1F, 4.1F);
            this.id_0387 = MathHelper.clamp(this.id_0387 + this.id_0389, -2.85F, 2.85F);
        }
    }

    private boolean isPresent(LivingEntity entity, float var2, float pitch2) {
        Box boundingBox = entity.getBoundingBox();
        double var5 = Math.min(0.0125, Math.max(0.0, boundingBox.getLengthX() * 0.25));
        double var7 = Math.min(0.0125, Math.max(0.0, boundingBox.getLengthY() * 0.25));
        double var9 = Math.min(0.0125, Math.max(0.0, boundingBox.getLengthZ() * 0.25));
        Box box = new Box(
            boundingBox.minX + var5, boundingBox.minY + var7, boundingBox.minZ + var9, boundingBox.maxX - var5, boundingBox.maxY - var7, boundingBox.maxZ - var9
        );
        Vec3d eyePos = mc.player.getEyePos();
        if (box.contains(eyePos)) {
            return true;
        }

        float value = pitch2 * 0.017453292F;
        float value2 = -var2 * 0.017453292F;
        float var15 = MathHelper.cos(value);
        Vec3d position = new Vec3d(MathHelper.sin(value2) * var15, -MathHelper.sin(value), MathHelper.cos(value2) * var15);
        double value3 = eyePos.distanceTo(box.getCenter()) + Math.max(box.getLengthX(), Math.max(box.getLengthY(), box.getLengthZ())) + 1.0;
        return box.raycast(eyePos, eyePos.add(position.multiply(value3))).isPresent();
    }
}
