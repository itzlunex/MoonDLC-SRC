package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public interface Cls_288 extends Cls_412 {
    int id_4258 = 8;

    default void Cls_787(LivingEntity var1) {
    }

    default boolean id_5496(Cls_772 var1, Cls_772 var2, LivingEntity var3) {
        return true;
    }

    default void id_0401() {
    }

    default int id_2215(Cls_772 var1, Cls_772 var2) {
        if (var1 != null && var2 != null) {
            float var3 = Math.abs(id_0406.id_1475(var1.id_0036(), var2.id_0036()));
            float var4 = Math.abs(var2.id_0029() - var1.id_0029());
            float var5 = Math.max(1.0F, this.id_0418());
            float var6 = Math.max(1.0F, this.id_0417());
            int var7 = (int)Math.ceil(Math.max(var3 / var5, var4 / var6));
            return MathHelper.clamp(var7, 0, 8);
        } else {
            return 0;
        }
    }

    Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, LivingEntity var3, boolean var4, boolean var5);

    default float id_0417() {
        return 18.0F;
    }

    default float id_0418() {
        return 30.0F;
    }
}
