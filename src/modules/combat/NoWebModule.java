package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoWeb", category = ModuleCategory.COMBAT, desc = "Tweaks or bypasses cobweb slowdown")
public class NoWebModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption grim = new ModeOption(this.mode, "Grim");
    private final ModeOption ignoreWeb = new ModeOption(this.mode, "Ignore Web");
    private final SliderSetting webSpeed = new SliderSetting(this, "Web Speed", this::id_3037)
        .min(0.1F)
        .max(1.2F)
        .step(0.01F)
        .defaultValue(0.2F);
    private final BooleanSetting noBreak = new BooleanSetting(this, "No Break").defaultValue(false);
    private static NoWebModule instance;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_0019 = -2117551641;
    private static final int id_3307 = 23763665;

    public NoWebModule() {
        instance = this;
    }

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null && AttackConditions.id_4439() && !this.isIgnoreWeb()) {
            double speed = this.webSpeed.getValue();
            double y2 = Math.max(
                0.18,
                Math.min(
                    1.15,
                    speed * 3.8
                )
            );
            double x = 0.0;
            double z = 0.0;
            double y = 0.0;
            if (MovementUtil.id_4702()) {
                double[] values = MovementUtil.Cls_528(speed);
                x = values[0];
                z = values[1];
            }

            if (mc.options.jumpKey.isPressed()) {
                y = y2;
            } else if (mc.options.sneakKey.isPressed()) {
                y = -y2;
            }

            mc.player.setVelocity(x, y, z);
        }
    }

    private boolean id_3037() {
        int var5 = !this.grim.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 56581;
        }

        return var5 != 0;
    }

    public static NoWebModule getInstance() {
        return instance;
    }

    public boolean isIgnoreWeb() {
        return this.ignoreWeb.isSelected();
    }

    public boolean isNoBreak() {
        return this.noBreak.isEnabled();
    }
}
