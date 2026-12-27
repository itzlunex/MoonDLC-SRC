package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Timer", category = ModuleCategory.id_2773, desc = "Changes the game tick speed")
public class TimerModule extends ModuleBase {
    private final Cls_366 id_6809 = new Cls_366(this, "Multiplier")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_255<Cls_024> id_9411 = this::id_9412;
    private static final int TotemAnimationModule = 1812005206;
    private static final int id_9413 = -1207742340;

    @Override
    public void nc() {
        Cls_557.id_8787();
    }

    private void id_9412(Cls_024 var1) {
        if (mc.player != null) {
            if (mc.world != null) {
                Cls_557.id_5332(this.id_6809.id_0175());
                return;
            }
        }
    }
}
