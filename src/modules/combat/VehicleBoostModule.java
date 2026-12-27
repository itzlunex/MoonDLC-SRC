package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Vehicle Boost", category = ModuleCategory.id_2772, desc = "Boosts player velocity when leaving a vehicle")
public class VehicleBoostModule extends ModuleBase {
    public final Cls_366 id_1552 = new Cls_366(this, "Horizontal Speed")
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_366 id_1553 = new Cls_366(this, "Vertical Speed")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private boolean id_1554 = false;
    private final Cls_255<Cls_024> id_1555 = this::id_1556;
    private static final int id_1557 = 1293303626;
    private static final int Cls_498 = -681790393;

    @Override
    public void nt() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_1554 = mc.player != null && mc.player.hasVehicle();
        super.nt();
    }

    private void id_1556(Cls_024 var1) {
        boolean var2 = false;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;

        if (mc.player != null) {
            var2 = mc.player.hasVehicle();
            if (!this.id_1554) {
                this.id_1554 = var2;
                return;
            }

            if (!var2) {
                var3 = Math.toRadians(mc.player.getYaw());
                var5 = -Math.sin(var3) * this.id_1552.id_0175();
                var7 = this.id_1553.id_0175();
                var9 = Math.cos(var3) * this.id_1552.id_0175();
                mc.player.setVelocity(var5, var7, var9);
            }

            this.id_1554 = var2;
            return;
        }
    }
}
