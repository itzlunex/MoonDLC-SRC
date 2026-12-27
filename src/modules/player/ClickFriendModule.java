package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Click Friend", category = ModuleCategory.PLAYER, desc = "Middle click on a player to add/remove them as a friend")
public class ClickFriendModule extends ModuleBase {
    private final EventListener<MouseButtonEvent> mouseButtonListener = ClickFriendModule::onMouseButton;

    private static void onMouseButton(MouseButtonEvent event) {
        if (event.getAction() == 1 && event.getButton() == 2 && mc.crosshairTarget != null && mc.crosshairTarget.getType() == Type.ENTITY) {
            EntityHitResult crosshairTarget = (EntityHitResult)mc.crosshairTarget;
            if (crosshairTarget.getEntity() instanceof PlayerEntity player) {
                FriendManager friendManager = Moondlc.getInstance().getFriendManager();
                String name = player.getName().getString();
                if (friendManager.isFriend(name)) {
                    friendManager.toggleFriend(name);
                } else {
                    friendManager.addFriend(name);
                }
            }
        }
    }
}
