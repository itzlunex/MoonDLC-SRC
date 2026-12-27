package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import us.movy.moondlc.Moondlc;

public class TargetUtil implements ClientAccess {

    public static LivingEntity getEntity() {
        return Moondlc.getInstance().getTargetManager().Cls_115();
    }
}
