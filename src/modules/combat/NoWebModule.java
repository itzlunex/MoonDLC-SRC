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

    private static String id_4998(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1768375719) + var5 ^ id_0019, 19) ^ var2 + id_3307);
        }

        return new String(var4);
    }

    private void id_4995(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && id_2373.id_4439() && !this.id_4999()) {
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

            if (mc.field_1690.field_1903.method_1434()) {
                var10 = var4;
            } else if (mc.field_1690.field_1832.method_1434()) {
                var10 = -var4;
            }

            mc.field_1724.method_18800(var6, var10, var8);
        }
    }

    private static boolean id_5000(Cls_743 var0) {
        return var0.id_0328();
    }

    private static String[] id_5002(String var0) {
        return var0.split("\u0006\u000e", -1);
    }

    private static String[] ih2o647fk(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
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
        return id_5000(this.id_4990);
    }

    public boolean id_5005() {
        return this.id_4992.id_0179();
    }
}
