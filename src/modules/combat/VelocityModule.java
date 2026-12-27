package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "Velocity", category = ModuleCategory.COMBAT, desc = "Disables knockback")
public class VelocityModule extends ModuleBase {
    public final SliderSetting horizontal = new SliderSetting(this, "Horizontal")
        .min(0.0F)
        .max(100.0F)
        .step(5.0F)
        .defaultValue(0.0F);
    public final SliderSetting vertical = new SliderSetting(this, "Vertical")
        .min(0.0F)
        .max(100.0F)
        .step(5.0F)
        .defaultValue(0.0F);

    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null) {
            return;
        }
        if (mc.player.hurtTime == mc.player.maxHurtTime && mc.player.hurtTime > 0) {
            Vec3d vel = mc.player.getVelocity();
            double h = this.horizontal.getCurrentValue() / 100.0;
            double v = this.vertical.getCurrentValue() / 100.0;
            mc.player.setVelocity(vel.x * h, vel.y * v, vel.z * h);
        }
    }
}
