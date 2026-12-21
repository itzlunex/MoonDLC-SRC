package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;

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
        if (mc.field_1724 == null) {
            return;
        }
        if (mc.field_1724.field_6235 == mc.field_1724.field_6254 && mc.field_1724.field_6235 > 0) {
            class_243 vel = mc.field_1724.method_18798();
            double h = this.horizontal.id_1840() / 100.0;
            double v = this.vertical.id_1840() / 100.0;
            mc.field_1724.method_18800(vel.field_1352 * h, vel.field_1351 * v, vel.field_1350 * h);
        }
    }
}
