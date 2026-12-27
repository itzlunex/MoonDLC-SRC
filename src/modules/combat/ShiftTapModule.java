package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Shift Tap", category = ModuleCategory.COMBAT, desc = "Automatically sneaks briefly when attacking")
public class ShiftTapModule extends ModuleBase {
    private int sneakTicks;
    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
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
