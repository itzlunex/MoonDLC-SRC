package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.mixin.accessors.MinecraftClientAccessor;

@ModuleInfo(name = "Tape Mouse", category = ModuleCategory.PLAYER, desc = "Automatically holds down mouse buttons")
public class TapeMouseModule extends ModuleBase {
    private final BooleanSetting attack = new BooleanSetting(this, "Attack").defaultValue(true);
    private final BooleanSetting use = new BooleanSetting(this, "Use").defaultValue(false);
    private final SliderSetting attackDelay = new SliderSetting(this, "Attack delay", this::PositionRenderModule)
        .min(1.0F)
        .max(20.0F)
        .step(1.0F)
        .defaultValue(10.0F);
    private final SliderSetting useDelay = new SliderSetting(this, "Use delay", this::id_1944)
        .min(1.0F)
        .max(20.0F)
        .step(1.0F)
        .defaultValue(10.0F);
    private final Timer timer = new Timer();
    private final Timer timer2 = new Timer();
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_7261 = -102266505;
    private static final int Cls_245 = -1126216868;

    private boolean id_1944() {
        return !this.use.isEnabled();
    }

    private void onTick(TickEvent event) {
        if (mc.player != null) {
            if (this.attack.isEnabled()) {
                this.runIfElapsed(this.attackDelay.getValue(), this.timer, TapeMouseModule::invokeDoAttack);
            }

            if (this.use.isEnabled()) {
                this.runIfElapsed(this.useDelay.getValue(), this.timer2, TapeMouseModule::invokeDoItemUse);
            }

            return;
        }
    }

    private boolean PositionRenderModule() {
        return !this.attack.isEnabled();
    }

    private void runIfElapsed(float attackDelay, Timer timer, Runnable action) {
        if (timer.hasElapsed((long)(attackDelay * 50.0F))) {
            action.run();
            timer.reset();
        }
    }

    private static void invokeDoItemUse() {
        ((MinecraftClientAccessor)mc).invokeDoItemUse();
    }

    private static void invokeDoAttack() {
        ((MinecraftClientAccessor)mc).invokeDoAttack();
    }
}
