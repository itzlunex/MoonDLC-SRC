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
        if (id_1560()) {
            throw null;
        }

        this.id_1554 = mc.field_1724 != null && mc.field_1724.method_5765();
        super.nt();
    }

    private void id_1556(Cls_024 var1) {
        boolean var2 = false;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;

        if (mc.field_1724 != null) {
            var2 = mc.field_1724.method_5765();
            if (!this.id_1554) {
                this.id_1554 = var2;
                return;
            }

            if (!var2) {
                var3 = Math.toRadians(mc.field_1724.method_36454());
                var5 = -Math.sin(var3) * this.id_1552.id_0175();
                var7 = this.id_1553.id_0175();
                var9 = Math.cos(var3) * this.id_1552.id_0175();
                mc.field_1724.method_18800(var5, var7, var9);
            }

            this.id_1554 = var2;
            return;
        }
    }

    private static String id_1562(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1712120977 ^ var2 - var5) + Cls_498, 10) ^ id_1557 + var5 * 1026545843);
        }

        return new String(var4);
    }

    private static String[] id_1563(String var0) {
        return var0.split("\u0005\u001f", -1);
    }

    private static boolean id_1560() {
        return Cls_834.id_0025();
    }

    private static String[] dwx4th9fa(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
