package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Shift Tap", category = ModuleCategory.id_2772, desc = "Automatically sneaks briefly when attacking")
public class ShiftTapModule extends ModuleBase {
    private int sneakTicks;
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.field_1724 == null) {
            return;
        }
        if (mc.field_1690.field_1886.method_1434() && mc.field_1724.method_7261(0.5F) >= 0.9F) {
            this.sneakTicks = 2;
        }
        if (this.sneakTicks > 0) {
            mc.field_1690.field_1832.method_23481(true);
            this.sneakTicks--;
        } else {
            mc.field_1690.field_1832.method_23481(false);
        }
    }
}
