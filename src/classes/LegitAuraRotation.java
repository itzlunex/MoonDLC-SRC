package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class LegitAuraRotation implements AuraRotationMode {
    private final SecureRandom secureRandom = new SecureRandom();
    private float id_6980 = 0.0F;
    private float id_6981 = 0.0F;

    @Override
    public void reset() {
        if (LauncherSession.isVerified()) {
            this.id_6980 = 0.0F;
            this.id_6981 = 0.0F;
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    @Override
    public RotationAngles computeRotation(RotationAngles rotation, RotationAngles rotation2, LivingEntity entity, boolean var4, boolean var5) {
        if (rotation != null && rotation2 != null) {
            float value = AngleUtil.angleDifference(rotation.getYaw(), rotation2.getYaw());
            float value2 = rotation2.getPitch() - rotation.getPitch();
            float var8 = (float)Math.hypot(value, value2);
            float end;
            if (!var5) {
                end = this.randomBetween(45.0F, 65.0F);
            } else if (var4) {
                end = this.randomBetween(35.0F, 50.0F);
            } else {
                end = this.randomBetween(28.0F, 42.0F);
            }

            this.id_6980 = MathHelper.lerp(0.35F, this.id_6980, end);
            this.id_6981 = MathHelper.lerp(0.3F, this.id_6981, end * 0.75F);
            float var10 = MathHelper.clamp(value, -this.id_6980, this.id_6980);
            float var11 = MathHelper.clamp(value2, -this.id_6981, this.id_6981);
            if (var8 < 8.0F) {
                float var12 = Math.max(0.45F, var8 / 8.0F);
                var10 *= var12;
                var11 *= var12;
            }

            float yaw = rotation.getYaw() + var10;
            float pitch = MathHelper.clamp(rotation.getPitch() + var11, -90.0F, 90.0F);
            return new RotationAngles(yaw, pitch);
        } else {
            return rotation != null ? rotation : rotation2;
        }
    }

    private float randomBetween(float var1, float var2) {
        return var1 + this.secureRandom.nextFloat() * (var2 - var1);
    }
}
