package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Smooth Tab", category = ModuleCategory.Cls_213, desc = "Animates the player list tab sliding in")
public class SmoothTabModule extends ModuleBase {
    private static SmoothTabModule id_9844;
    public final Cls_366 id_5461 = new Cls_366(this, "Speed (ms)")
        .id_0154(50.0F)
        .id_0155(1000.0F)
        .id_0156(25.0F)
        .id_0157(250.0F);
    private final Cls_054 id_6993 = new Cls_054();
    private boolean id_9845 = false;
    private final Cls_255<Cls_024> id_9187 = this::id_9479;
    private static final int id_9846 = -499527825;
    private static final int id_8401 = -704246085;

    public SmoothTabModule() {
        id_9844 = this;
    }

    private void id_9479(Cls_024 var1) {
        boolean var2 = false;

        if (mc.options != null) {
            block1: {
                var2 = mc.options.playerListKey.isPressed();
                if (var2) {
                    if (!this.id_9845) {
                        this.id_9845 = true;
                        this.id_6993.id_0317(0.0);
                        this.id_6993.Cls_652(1.0, (long)this.id_5461.id_1840(), Cls_381.id_2230);
                        break block1;
                    }
                }

                if (!var2) {
                    if (this.id_9845) {
                        this.id_9845 = false;
                        this.id_6993.Cls_652(0.0, (long)this.id_5461.id_1840(), Cls_381.Cls_137);
                    }
                }
            }

            this.id_6993.id_1128();
            return;
        }
    }

    public static SmoothTabModule id_9848() {
        return id_9844;
    }

    public Cls_054 id_2044() {
        return this.id_6993;
    }
}
