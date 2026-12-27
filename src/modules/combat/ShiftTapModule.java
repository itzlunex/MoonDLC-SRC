package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Shift Tap", category = ModuleCategory.id_2772, desc = "Automatically sneaks briefly when attacking")
public class ShiftTapModule extends ModuleBase {
    private int sneakTicks;
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.player == null) {
            return;
        }
        if (mc.options.attackKey.isPressed() && mc.player.getAttackCooldownProgress(0.5F) >= 0.9F) {
            this.sneakTicks = 2;
        }
        if (this.sneakTicks > 0) {
            mc.options.sneakKey.setPressed(true);
            this.sneakTicks--;
        } else {
            mc.options.sneakKey.setPressed(false);
        }
    }
}
