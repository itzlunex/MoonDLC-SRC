package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class NoiseAuraRotation implements AuraRotationMode {
    private final SecureRandom secureRandom = new SecureRandom();
    private final PerlinNoise perlinNoise = new PerlinNoise();
    private float id_3979;
    private float id_3980;
    private float id_3981;
    private float id_3982;
    private float id_3983;
    private float id_3984;
    private long lastTime;
    private boolean id_3986;
    private float id_3987;
    private float id_3988;
    private float id_0663;
    private float id_3989;
    private float id_3218;
    private float id_3990;
    private float id_3991;
    private float Cls_738;
    private float id_3992;
    private float id_3993;
    private float id_3994;
    private float id_3995;
    private float id_3996;
    private float id_1175;
    private float id_2770;
    private double id_3997;
    private double id_3998;
    private double id_2884;
    private boolean id_1227;

    public NoiseAuraRotation() {
        this.randomizeParameters();
        this.lastTime = System.nanoTime();
    }

    @Override
    public void reset(LivingEntity entity) {
        this.id_1227 = false;
        this.id_3983 = 0.0F;
        this.id_3984 = 0.0F;
    }

    @Override
    public void reset() {
        if (!LauncherSession.isTampered()) {
            this.id_3979 = 0.0F;
            this.id_3980 = 0.0F;
            this.id_3981 = 0.0F;
            this.id_3982 = 0.0F;
            this.id_3983 = 0.0F;
            this.id_3984 = 0.0F;
            this.id_1227 = false;
            this.randomizeParameters();
            this.lastTime = System.nanoTime();
            return;
        }

        throw null;
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        long now = System.nanoTime();
        float var8 = Math.max(1.0E-4F, Math.min(0.1F, (float)(now - this.lastTime) / 1.0E9F));
        this.lastTime = now;
        if (entity == null) {
            this.id_4003(var8);
            return rotation;
        }

        this.id_3496(entity, var8);
        float var9 = AngleUtil.angleDifference(rotation.getYaw(), rotation2.getYaw());
        float var10 = rotation2.getPitch() + -1.75F - rotation.getPitch();
        float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
        if (var11 < 0.1F) {
            this.id_4003(var8);
            return rotation;
        }

        float var12 = var11 > 1.0E-4F ? var9 / var11 : 0.0F;
        float var13 = var11 > 1.0E-4F ? var10 / var11 : 0.0F;
        float var14 = Math.min(var11 / 10.0F, 1.0F);
        float end = var12 * 1000.0F * var14;
        float end2 = var13 * 1000.0F * var14 * 0.23F;
        float var17 = this.id_3356(var11, var8);
        float var18 = 0.13F * var17;
        if (var18 > 1.0E-4F) {
            float[] values = this.id_4004();
            float var20 = (float)Math.exp(-var8 / 0.04);
            this.id_3981 = this.id_3981 * var20 + values[0] * var18 * Math.abs(end) * (1.0F - var20);
            this.id_3982 = this.id_3982 * var20 + values[1] * var18 * Math.abs(end2) * 2.0F * (1.0F - var20);
            end += this.id_3981;
            end2 += this.id_3982;
        }

        float delta = MathHelper.clamp(1.0F - (float)Math.exp(-35.0 * var8), 0.05F, 0.95F);
        this.id_3979 = MathHelper.lerp(delta, this.id_3979, end);
        this.id_3980 = MathHelper.lerp(delta * 0.75F, this.id_3980, end2);
        float max = Math.max(Math.abs(var9) / var8 * 1.5F, 1.0F);
        float max2 = Math.max(Math.abs(var10) / var8 * 1.5F, 1.0F);
        this.id_3979 = MathHelper.clamp(this.id_3979, -max, max);
        this.id_3980 = MathHelper.clamp(this.id_3980, -max2, max2);
        float var22 = this.id_3979 * var8;
        float var23 = this.id_3980 * var8;
        float var24 = AngleUtil.id_2221();
        if (var24 > 1.0E-4F) {
            this.id_3983 += var22;
            this.id_3984 += var23;
            float var25 = Math.round(this.id_3983 / var24) * var24;
            float var26 = Math.round(this.id_3984 / var24) * var24;
            this.id_3983 = MathHelper.clamp(this.id_3983 - var25, -var24 * 2.0F, var24 * 2.0F);
            this.id_3984 = MathHelper.clamp(this.id_3984 - var26, -var24 * 2.0F, var24 * 2.0F);
            var22 = var25;
            var23 = var26;
        }

        float yaw = rotation.getYaw() + var22;
        float pitch = MathHelper.clamp(rotation.getPitch() + var23, -90.0F, 90.0F);
        return new RotationAngles(yaw, pitch);
    }

    private void id_3496(LivingEntity entity, float var2) {
        float delta = mc.getRenderTickCounter().getTickDelta(true);
        double var4 = MathHelper.lerp(delta, entity.prevX, entity.getX());
        double var6 = MathHelper.lerp(delta, entity.prevY, entity.getY()) + entity.getHeight() * 0.5;
        double var8 = MathHelper.lerp(delta, entity.prevZ, entity.getZ());
        if (!this.id_1227) {
            this.id_3997 = var4;
            this.id_3998 = var6;
            this.id_2884 = var8;
            this.id_1227 = true;
        } else {
            double var10 = MathHelper.clamp(1.0 - Math.exp(-25.0 * var2), 0.05, 0.95);
            this.id_3997 = this.id_3997 + (var4 - this.id_3997) * var10;
            this.id_3998 = this.id_3998 + (var6 - this.id_3998) * var10;
            this.id_2884 = this.id_2884 + (var8 - this.id_2884) * var10;
        }
    }

    private float randomBetween(float min, float max) {
        return min + this.secureRandom.nextFloat() * (max - min);
    }

    private float[] id_4004() {
        double var1 = Math.max(1.0E-10, this.secureRandom.nextDouble());
        double var3 = this.secureRandom.nextDouble();
        double var5 = Math.sqrt(-2.0 * Math.log(var1));
        return new float[]{
            (float)(var5 * Math.cos(6.283185307179586 * var3)),
            (float)(var5 * Math.sin(6.283185307179586 * var3))
        };
    }

    private float id_3356(float var1, float var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.id_3987 += var2;
        if (this.id_3987 >= this.id_3988) {
            this.id_3986 = !this.id_3986;
            this.id_3988 = this.id_3986 ? this.randomBetween(this.id_3218, this.id_3990) : this.randomBetween(this.id_3991, this.Cls_738);
            this.id_3987 = 0.0F;
        }

        float var3 = this.id_3986 ? this.id_3992 : this.id_3993;
        float var4 = this.id_3986 ? 7.0F : 2.5F;
        this.id_0663 = this.id_0663 + (var3 - this.id_0663) * (1.0F - (float)Math.exp((double)(-var4 * var2)));
        float var5 = this.id_0663;
        this.id_3989 = MathHelper.clamp(this.id_3989 + var2 * this.id_3994 * 0.233F, 0.0F, this.id_3995);
        var5 += this.id_3989;
        if (var1 < this.id_3996) {
            var5 *= this.id_2770;
        } else if (var1 < this.id_1175) {
            float delta = (var1 - this.id_3996) / (this.id_1175 - this.id_3996);
            var5 *= MathHelper.lerp(delta, this.id_2770, 1.0F);
        }

        return var5;
    }

    private void randomizeParameters() {
        this.id_3218 = this.randomBetween(0.1F, 0.3F);
        this.id_3990 = this.randomBetween(0.5F, 1.25F);
        this.id_3991 = this.randomBetween(0.5F, 1.0F);
        this.Cls_738 = this.randomBetween(3.0F, 3.25F);
        this.id_3992 = this.randomBetween(0.5F, 1.2F);
        this.id_3993 = this.randomBetween(0.08F, 0.2F);
        this.id_3994 = this.randomBetween(0.018F, 0.023F);
        this.id_3995 = this.randomBetween(0.15F, 0.35F);
        this.id_3996 = this.randomBetween(2.0F, 2.5F);
        this.id_1175 = this.randomBetween(6.0F, 9.0F);
        this.id_2770 = this.randomBetween(
            0.15F, 0.2F
        );
        this.id_3986 = false;
        this.id_3987 = 0.0F;
        this.id_3988 = this.randomBetween(this.id_3991, this.Cls_738);
        this.id_0663 = this.id_3993;
        this.id_3989 = 0.0F;
    }

    private void id_4003(float var1) {
        float var2 = (float)Math.exp(-8.0 * var1);
        this.id_3979 *= var2;
        this.id_3980 *= var2;
        this.id_3981 *= var2;
        this.id_3982 *= var2;
    }
}
