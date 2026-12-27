package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public interface AuraRotationMode extends ClientAccess {
    int id_4258 = 8;

    default void reset(LivingEntity target) {
    }

    default boolean id_5496(RotationAngles rotation2, RotationAngles rotation, LivingEntity target) {
        return true;
    }

    default void reset() {
    }

    default int id_2215(RotationAngles a, RotationAngles rotation) {
        if (a != null && rotation != null) {
            float var3 = Math.abs(AngleUtil.angleDifference(a.getYaw(), rotation.getYaw()));
            float var4 = Math.abs(rotation.getPitch() - a.getPitch());
            float var5 = Math.max(1.0F, this.id_0418());
            float var6 = Math.max(1.0F, this.id_0417());
            int value = (int)Math.ceil(Math.max(var3 / var5, var4 / var6));
            return MathHelper.clamp(value, 0, 8);
        } else {
            return 0;
        }
    }

    RotationAngles computeRotation(RotationAngles a, RotationAngles rotation, LivingEntity target, boolean var4, boolean var5);

    default float id_0417() {
        return 18.0F;
    }

    default float id_0418() {
        return 30.0F;
    }
}
