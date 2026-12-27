package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Timer", category = ModuleCategory.MOVEMENT, desc = "Changes the game tick speed")
public class TimerModule extends ModuleBase {
    private final SliderSetting multiplier = new SliderSetting(this, "Multiplier")
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int TotemAnimationModule = 1812005206;
    private static final int id_9413 = -1207742340;

    @Override
    public void onDisable() {
        PlayerUtil.id_8787();
    }

    private void onTick(TickEvent event) {
        if (mc.player != null) {
            if (mc.world != null) {
                PlayerUtil.setMultiplier2(this.multiplier.getValue());
                return;
            }
        }
    }
}
