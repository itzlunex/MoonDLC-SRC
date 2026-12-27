package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Vehicle Boost", category = ModuleCategory.COMBAT, desc = "Boosts player velocity when leaving a vehicle")
public class VehicleBoostModule extends ModuleBase {
    public final SliderSetting horizontalSpeed = new SliderSetting(this, "Horizontal Speed")
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    public final SliderSetting verticalSpeed = new SliderSetting(this, "Vertical Speed")
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private boolean hasVehicle = false;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_1557 = 1293303626;
    private static final int Cls_498 = -681790393;

    @Override
    public void onEnable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.hasVehicle = mc.player != null && mc.player.hasVehicle();
        super.onEnable();
    }

    private void onTick(TickEvent event) {
        boolean hasVehicle = false;
        double var3 = 0.0;
        double x = 0.0;
        double verticalSpeed = 0.0;
        double z = 0.0;

        if (mc.player != null) {
            hasVehicle = mc.player.hasVehicle();
            if (!this.hasVehicle) {
                this.hasVehicle = hasVehicle;
                return;
            }

            if (!hasVehicle) {
                var3 = Math.toRadians(mc.player.getYaw());
                x = -Math.sin(var3) * this.horizontalSpeed.getValue();
                verticalSpeed = this.verticalSpeed.getValue();
                z = Math.cos(var3) * this.horizontalSpeed.getValue();
                mc.player.setVelocity(x, verticalSpeed, z);
            }

            this.hasVehicle = hasVehicle;
            return;
        }
    }
}
