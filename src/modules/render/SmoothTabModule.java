package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Smooth Tab", category = ModuleCategory.RENDER, desc = "Animates the player list tab sliding in")
public class SmoothTabModule extends ModuleBase {
    private static SmoothTabModule instance;
    public final SliderSetting speedMs = new SliderSetting(this, "Speed (ms)")
        .min(50.0F)
        .max(1000.0F)
        .step(25.0F)
        .defaultValue(250.0F);
    private final TimedAnimation timedAnimation = new TimedAnimation();
    private boolean id_9845 = false;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_9846 = -499527825;
    private static final int id_8401 = -704246085;

    public SmoothTabModule() {
        instance = this;
    }

    private void onTick(TickEvent event) {
        boolean pressed = false;

        if (mc.options != null) {
            block1: {
                pressed = mc.options.playerListKey.isPressed();
                if (pressed) {
                    if (!this.id_9845) {
                        this.id_9845 = true;
                        this.timedAnimation.setValue(0.0);
                        this.timedAnimation.computeTimedAnimation(1.0, (long)this.speedMs.getCurrentValue(), EasingFunction.ELASTIC_OUT);
                        break block1;
                    }
                }

                if (!pressed) {
                    if (this.id_9845) {
                        this.id_9845 = false;
                        this.timedAnimation.computeTimedAnimation(0.0, (long)this.speedMs.getCurrentValue(), EasingFunction.QUINT_IN_OUT);
                    }
                }
            }

            this.timedAnimation.update();
            return;
        }
    }

    public static SmoothTabModule getInstance() {
        return instance;
    }

    public TimedAnimation getTimedAnimation() {
        return this.timedAnimation;
    }
}
