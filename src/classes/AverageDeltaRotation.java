package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class AverageDeltaRotation implements AuraRotationMode {
    private final float[] id_2205 = new float[30];
    private int id_2206 = 0;
    private int id_2207 = 0;
    private int id_2208 = 0;
    private final Random random = new Random();

    public AverageDeltaRotation() {
        this.reset();
    }

    private float stepAngle(float a, float b, float value) {
        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        float var5 = AngleUtil.angleDifference(a, b);
        if (Math.abs(var5) < 0.5F) {
            return b;
        }

        float var6 = a + var5 * value2;
        float a2 = this.id_2213(a, var6);
        float var8 = AngleUtil.angleDifference(a2, b);
        return Math.abs(var8) < 0.5F ? b : a2;
    }

    @Override
    public void reset(LivingEntity entity) {
        float var2 = mc.player != null ? mc.player.getPitch() : 0.0F;
        Arrays.fill(this.id_2205, var2);
        this.id_2206 = 0;
    }

    @Override
    public void reset() {
        float var1 = mc.player != null ? mc.player.getPitch() : 0.0F;
        Arrays.fill(this.id_2205, var1);
        this.id_2206 = 0;
        this.id_2207 = 0;
        this.id_2208 = 0;
    }

    @Override
    public int id_2215(RotationAngles rotation, RotationAngles rotation2) {
        if (rotation != null && rotation2 != null) {
            float var3 = Math.abs(AngleUtil.angleDifference(rotation.getYaw(), rotation2.getYaw()));
            float var4 = Math.abs(rotation2.getPitch() - rotation.getPitch());
            int value = (int)Math.ceil(Math.max(var3 / 45.0F, var4 / 25.0F));
            return MathHelper.clamp(value, 0, 8);
        } else {
            return 0;
        }
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        if (rotation != null && rotation2 != null) {
            System.arraycopy(this.id_2205, 0, this.id_2205, 1, 29);
            this.id_2205[0] = rotation2.getPitch();
            this.id_2206++;
            if (var4) {
                this.id_2208 = 2;
            } else if (this.id_2208 > 0) {
                this.id_2208--;
            }

            float var6 = (mc.player != null ? mc.player.age : 0) + (mc.getRenderTickCounter() != null ? mc.getRenderTickCounter().getTickDelta(false) : 0.0F);
            float value = (float)(Math.sin(var6 * 0.4000000008323731) * 3.0 + Math.sin(var6 * 0.9500002390239708 + 1.4000004888461306) * 2.0);
            float value2 = (float)(Math.cos(var6 * 0.5 + 0.7000001555309916) * 0.5 + Math.cos(var6 * 0.7800000620494261 + 3.10000031689524) * 1.5);
            int var9 = MathHelper.clamp(10 - this.id_2206, 0, 29);
            float b = this.id_2205[var9] + value2 * 1.5F;
            float pitch = this.stepAngle(rotation.getPitch(), b, this.randomBetween(0.1F, 0.5F));
            float yaw = this.stepAngle(rotation.getYaw(), rotation2.getYaw() + value, this.randomBetween(0.1F, 0.4F));
            boolean var13 = var4 || this.id_2208 > 0;
            if (var13) {
                if (!var5) {
                    yaw = rotation2.getYaw();
                    pitch = rotation2.getPitch();
                }

                value = MathHelper.clamp(value, -0.05F, 0.05F);
                value2 = MathHelper.clamp(value2, -0.05F, 0.05F);
            }

            if (this.id_2206 <= 4 && this.id_2207 % 2 == 0 && mc.player != null && !var4) {
                yaw = mc.player.getYaw();
            }

            if (var4) {
                this.id_2207++;
                this.id_2206 = 0;
            }

            float yaw2 = yaw + value;
            float pitch2 = MathHelper.clamp(pitch + value2, -90.0F, 90.0F);
            return new RotationAngles(yaw2, pitch2);
        } else {
            return rotation != null ? rotation : rotation2;
        }
    }

    @Override
    public float id_0417() {
        return 25.0F;
    }

    @Override
    public float id_0418() {
        return 45.0F;
    }

    private float id_2213(float a, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        int var5 = 0;
        float var6 = 0.0F;

        block1: {
            var3 = AngleUtil.id_2221();
            if (!(var3 <= 1.0E-6F)) {
                if (Float.isFinite(var3)) {
                    var4 = var2 - a;
                    var5 = Math.round(var4 / var3);
                    var6 = a + var5 * var3;
                    break block1;
                }
            }

            var6 = var2;
        }

        return var6;
    }

    private float randomBetween(float var1, float var2) {
        return var1 + this.random.nextFloat() * (var2 - var1);
    }
}
