package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "Velocity", category = ModuleCategory.id_2772, desc = "Disables knockback")
public class VelocityModule extends ModuleBase {
    public final Cls_366 horizontal = new Cls_366(this, "Horizontal")
        .id_0154(0.0F)
        .id_0155(100.0F)
        .id_0156(5.0F)
        .id_0157(0.0F);
    public final Cls_366 vertical = new Cls_366(this, "Vertical")
        .id_0154(0.0F)
        .id_0155(100.0F)
        .id_0156(5.0F)
        .id_0157(0.0F);

    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.player == null) {
            return;
        }
        if (mc.player.hurtTime == mc.player.maxHurtTime && mc.player.hurtTime > 0) {
            Vec3d vel = mc.player.getVelocity();
            double h = this.horizontal.id_1840() / 100.0;
            double v = this.vertical.id_1840() / 100.0;
            mc.player.setVelocity(vel.x * h, vel.y * v, vel.z * h);
        }
    }
}
