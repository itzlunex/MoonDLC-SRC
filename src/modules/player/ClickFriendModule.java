package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Click Friend", category = ModuleCategory.id_2774, desc = "Middle click on a player to add/remove them as a friend")
public class ClickFriendModule extends ModuleBase {
    private final Cls_255<Cls_548> id_10262 = ClickFriendModule::id_10263;

    private static void id_10263(Cls_548 var0) {
        if (var0.id_5077() == 1 && var0.id_5076() == 2 && mc.crosshairTarget != null && mc.crosshairTarget.getType() == Type.ENTITY) {
            EntityHitResult var1 = (EntityHitResult)mc.crosshairTarget;
            if (var1.getEntity() instanceof PlayerEntity var2) {
                Cls_769 var7 = Moondlc.getInstance().getFriendManager();
                String var4 = var2.getName().getString();
                if (var7.id_0177(var4)) {
                    var7.id_7625(var4);
                } else {
                    var7.id_7603(var4);
                }
            }
        }
    }
}
