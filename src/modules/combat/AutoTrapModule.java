package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Trap", category = ModuleCategory.id_2772, desc = "Automatically places traps around targets")
public class AutoTrapModule extends Cls_672 {
    private static AutoTrapModule id_0037 = new AutoTrapModule();
    public boolean id_4616 = false;
    private final Cls_255<Cls_024> id_4650 = new Cls_689(this);

    private AutoTrapModule() {
    }

    @Override
    public void nc() {
        this.id_4616 = false;
        super.nc();
    }

    private static String[] oetlmm0rwh5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private float id_0974(float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (id_4655()) {
            throw null;
        }

        var2 = var1 % 360.0F;
        if (var2 >= 180.0F) {
            var2 -= 360.0F;
        }

        if (var2 < -180.0F) {
            var2 += 360.0F;
        }

        var3 = var2;
        return var3;
    }

    private double id_4656(class_1657 var1) {
        class_310 var2 = id_4657();
        if (var2.field_1724 == null) {
            return 360.0;
        }

        class_243 var3 = id_4658(var2.field_1724);
        double var4 = var1.method_23317() - var3.field_1352;
        double var6 = var1.method_23318()
            + var1.method_5829().method_17940() / 2.0
            - var3.field_1351;
        double var8 = var1.method_23321() - var3.field_1350;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
        float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
        float var14 = Math.abs(this.id_0974(id_4659(var2.field_1724) - var12));
        float var15 = id_4660(var2.field_1724.method_36455() - var13);
        return Math.sqrt(var14 * var14 + var15 * var15);
    }

    private static class_2561 id_4661(class_1657 var0) {
        return var0.method_5477();
    }

    private static float id_4660(float var0) {
        return Math.abs(var0);
    }

    private static boolean id_4662(class_1657 var0) {
        return var0.method_5805();
    }

    private static boolean id_4663(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_4665(AutoTrapModule var0) {
        return var0 != null && var0.id_0007();
    }

    private static class_243 id_4658(class_746 var0) {
        return var0.method_33571();
    }

    private static Cls_769 id_4666(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static double id_4667(AutoTrapModule var0, class_1657 var1) {
        return var0.id_4656(var1);
    }

    private static float id_4668(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_4655() {
        return Cls_834.id_0025();
    }

    private static float id_4659(class_746 var0) {
        return var0.method_36454();
    }

    private static class_310 id_4657() {
        return class_310.method_1551();
    }

    public boolean id_4669() {
        return this.id_0007() && this.id_4616;
    }

    public static boolean id_4670() {
        return id_4665(id_0037) && id_0037.id_4616;
    }

    public static AutoTrapModule id_4671() {
        return id_0037;
    }

    public class_1657 id_4672() {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null && var1.field_1687 != null) {
            AuraModule var2 = AuraModule.id_4217();
            if (var2.id_0007() && var2.id_4673() instanceof class_1657 var3 && id_4662(var3) && !var3.method_7325() && !AntiBotModule.id_3137(var3)) {
                double var17 = var1.field_1724.method_5858(var3);
                double var6 = this.id_3431.id_0175() + 1.0;
                if (var17 <= var6 * var6) {
                    return var3;
                }
            }

            class_1657 var16 = null;
            double var18 = 180.0;
            double var19 = id_4668(this.id_3431) * this.id_3431.id_0175();

            for (class_1657 var9 : var1.field_1687.method_18456()) {
                if (var9 != var1.field_1724
                    && var9.method_5805()
                    && !var9.method_7325()
                    && !AntiBotModule.id_3137(var9)
                    && !id_4663(id_4666(Moondlc.getInstance()), id_4661(var9).getString())) {
                    double var10 = var1.field_1724.method_5858(var9);
                    if (var10 <= var19) {
                        double var12 = id_4667(this, var9);
                        if (var12 < var18) {
                            var18 = var12;
                            var16 = var9;
                        }
                    }
                }
            }

            return var16;
        } else {
            return null;
        }
    }
}
