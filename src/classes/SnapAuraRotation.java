package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class SnapAuraRotation implements AuraRotationMode {
    private final SecureRandom secureRandom = new SecureRandom();
    private float id_6116;
    private float id_6117;
    private float id_0094 = 0.0F;
    private float id_6118 = 0.0F;

    @Override
    public void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_6116 = 0.0F;
        this.id_6117 = 0.0F;
        this.id_0094 = 0.0F;
        this.id_6118 = 0.0F;
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        if (rotation != null && rotation2 != null) {
            this.id_6116 += 0.065F;
            this.id_6117 += 0.045F;
            float var6 = (float)(Math.sin(this.id_6116) * 0.800000011920929 + Math.cos(this.id_6116 * 0.5) * 0.4000000059604645);
            float var7 = (float)(Math.cos(this.id_6117) * 0.5);
            float diff = AngleUtil.computeDiff(rotation.getYaw(), rotation2.getYaw() + var6);
            float var9 = MathHelper.clamp(rotation2.getPitch() + var7, -90.0F, 90.0F);
            float value = diff - rotation.getYaw();
            float value2 = var9 - rotation.getPitch();
            float var12 = (float)Math.hypot(value, value2);
            float end = var5 ? this.randomBetween(40.0F, 60.0F) : this.randomBetween(55.0F, 85.0F);
            float end2 = var5 ? this.randomBetween(25.0F, 40.0F) : this.randomBetween(35.0F, 55.0F);
            this.id_0094 = MathHelper.lerp(0.3F, this.id_0094, end);
            this.id_6118 = MathHelper.lerp(0.3F, this.id_6118, end2);
            float var15 = MathHelper.clamp(value, -this.id_0094, this.id_0094);
            float var16 = MathHelper.clamp(value2, -this.id_6118, this.id_6118);
            if (var12 < 6.0F) {
                float var17 = Math.max(0.4F, var12 / 6.0F);
                var15 *= var17;
                var16 *= var17;
            }

            float yaw = rotation.getYaw() + var15;
            float pitch = MathHelper.clamp(rotation.getPitch() + var16, -90.0F, 90.0F);
            return new RotationAngles(yaw, pitch);
        } else {
            return rotation != null ? rotation : rotation2;
        }
    }

    private float randomBetween(float var1, float var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return var1 + this.secureRandom.nextFloat() * (var2 - var1);
        }
    }
}
