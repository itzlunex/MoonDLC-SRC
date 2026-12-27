package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;
import us.movy.moondlc.Moondlc;

public class Cls_018 implements Cls_255<Cls_517> {
    public final AuraModule id_0490;

    public Cls_018(AuraModule var1) {
        this.id_0490 = var1;
    }

    @Override
    public int getPriority() {
        return -100;
    }

    public void onEvent(Cls_517 var1) {
        if (Cls_412.mc.field_1724 != null && this.id_0490.id_0491 != null) {
            if (this.id_0490.id_0492.id_0493()) {
                var1.id_0494(false);
            } else if (this.id_0490.id_0495.id_0172(this.id_0490.id_0496) && this.id_0490.id_0497(var1)) {
                var1.id_0494(true);
            } else if (this.id_0490.id_0495.id_0172(this.id_0490.id_0498) && this.id_0490.id_0499(var1) && this.id_0490.id_0500(var1)) {
                var1.id_0494(true);
            }

            if (!this.id_0490.id_0501.id_0172(this.id_0490.id_0502)) {
                Cls_802 var2 = Moondlc.getInstance().getRotationHandler();
                if (var2.id_0503() != null || !var2.id_0504()) {
                    float var3 = var2.id_0505().id_0036();
                    float var4 = var1.id_0506();
                    float var5 = var1.id_0507();
                    if (var4 != 0.0F || var5 != 0.0F) {
                        double var6;
                        if (this.id_0490.id_0501.id_0172(this.id_0490.Cls_780) && var4 > 0.0F && var5 == 0.0F && this.id_0490.id_0491 != null) {
                            double var8 = this.id_0490.id_0491.method_23317() - Cls_412.mc.field_1724.method_23317();
                            double var10 = this.id_0490.id_0491.method_23321() - Cls_412.mc.field_1724.method_23321();
                            var6 = class_3532.method_15338(Math.toDegrees(Math.atan2(var10, var8)) - 90.0);
                        } else {
                            var6 = class_3532.method_15338(Math.toDegrees(id_0508.id_0509(Cls_412.mc.field_1724.method_36454(), var4, var5)));
                        }

                        float[] var12 = Cls_138.id_0510(var6, var3);
                        var1.id_0511(var12[0]);
                        var1.id_0512(var12[1]);
                    }
                }
            }
        }
    }

    private static String[] qi8qdrbrx(String var0) {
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
