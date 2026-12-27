package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class SmoothAuraRotation implements AuraRotationMode {
    private final SecureRandom secureRandom = new SecureRandom();
    private int id_1465;
    private int id_1466;
    private float id_1467;
    private float id_1468;

    @Override
    public void reset(LivingEntity entity) {
        this.id_1466 = 0;
    }

    @Override
    public void reset() {
        this.id_1465 = 0;
        this.id_1466 = 0;
        this.id_1467 = 0.0F;
        this.id_1468 = 0.0F;
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        this.id_1465++;
        this.id_1466++;
        float var6 = AngleUtil.angleDifference(rotation.getYaw(), rotation2.getYaw());
        float var7 = rotation2.getPitch() - rotation.getPitch();
        if (this.id_1465 % 5 == 0) {
            float end = var5 ? this.randomBetween(-1.0F, 1.0F) : this.randomBetween(-3.0F, 3.0F);
            float end2 = var5 ? this.randomBetween(-0.5F, 0.5F) : this.randomBetween(-1.5F, 1.5F);
            if (Math.abs(var6) < 8.0F && Math.abs(var7) < 6.0F) {
                end *= 0.2F;
                end2 *= 0.2F;
            }

            float delta = this.id_1466 > 20 ? 0.45F : 0.25F;
            this.id_1467 = MathHelper.lerp(delta, this.id_1467, end);
            this.id_1468 = MathHelper.lerp(delta, this.id_1468, end2);
        }

        float max = var4 ? this.randomBetween(80.0F, 130.0F) : this.randomBetween(50.0F, 80.0F);
        float max2 = var4 ? this.randomBetween(50.0F, 80.0F) : this.randomBetween(30.0F, 50.0F);
        float var16 = MathHelper.clamp(var6 + this.id_1467, -max, max);
        float var11 = MathHelper.clamp(var7 + this.id_1468, -max2, max2);
        float yaw = rotation.getYaw() + var16;
        float pitch = MathHelper.clamp(rotation.getPitch() + var11, -90.0F, 90.0F);
        return new RotationAngles(yaw, pitch);
    }

    private float randomBetween(float var1, float var2) {
        float var3 = 0.0F;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        var3 = var1 + this.secureRandom.nextFloat() * (var2 - var1);
        return var3;
    }
}
