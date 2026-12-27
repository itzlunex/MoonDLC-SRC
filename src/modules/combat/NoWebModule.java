package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoWeb", category = ModuleCategory.id_2772, desc = "Tweaks or bypasses cobweb slowdown")
public class NoWebModule extends ModuleBase {
    private final Cls_575 id_4989 = new Cls_575(this, "Mode");
    private final Cls_743 id_2222 = new Cls_743(this.id_4989, "Grim");
    private final Cls_743 id_4990 = new Cls_743(this.id_4989, "Ignore Web");
    private final Cls_366 id_4991 = new Cls_366(this, "Web Speed", this::id_3037)
        .id_0154(0.1F)
        .id_0155(1.2F)
        .id_0156(0.01F)
        .id_0157(0.2F);
    private final Cls_214 id_4992 = new Cls_214(this, "SpeedModule Break").id_0305(false);
    private static NoWebModule id_4993;
    private final Cls_255<Cls_024> id_4994 = this::id_4995;
    private static final int id_0019 = -2117551641;
    private static final int id_3307 = 23763665;

    public NoWebModule() {
        id_4993 = this;
    }

    private void id_4995(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.player != null && id_2373.id_4439() && !this.id_4999()) {
            double var2 = this.id_4991.id_0175();
            double var4 = Math.max(
                0.18,
                Math.min(
                    1.15,
                    var2 * 3.8
                )
            );
            double var6 = 0.0;
            double var8 = 0.0;
            double var10 = 0.0;
            if (id_0508.id_4702()) {
                double[] var12 = id_0508.Cls_528(var2);
                var6 = var12[0];
                var8 = var12[1];
            }

            if (mc.options.jumpKey.isPressed()) {
                var10 = var4;
            } else if (mc.options.sneakKey.isPressed()) {
                var10 = -var4;
            }

            mc.player.setVelocity(var6, var10, var8);
        }
    }

    private boolean id_3037() {
        int var5 = !this.id_2222.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 56581;
        }

        return var5 != 0;
    }

    public static NoWebModule id_5004() {
        return id_4993;
    }

    public boolean id_4999() {
        return this.id_4990.id_0328();
    }

    public boolean id_5005() {
        return this.id_4992.id_0179();
    }
}
