package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2830;

@ModuleInfo(name = "NoClip", category = ModuleCategory.id_2773, desc = "Attempts to phase through blocks and desync position safely")
public class NoClipModule extends ModuleBase {
    private final List<class_2596> id_8163 = new CopyOnWriteArrayList<>();
    private boolean id_9630 = false;
    private boolean id_3414 = false;
    private final Cls_255<Cls_729> id_9817 = this::Cls_316;
    private final Cls_255<Cls_301> id_7827 = NoClipModule::id_0725;
    private final Cls_255<Cls_024> id_8017 = this::id_5186;

    @Override
    public void nt() {
        this.id_8163.clear();
        this.id_9630 = false;
        this.id_3414 = false;
    }

    @Override
    public void nc() {
        if (!this.id_3414 && this.id_9630 && mc.field_1724 != null && mc.field_1724.field_3944 != null) {
            double var1 = mc.field_1724.method_23317();
            double var3 = mc.field_1724.method_23318();
            double var5 = mc.field_1724.method_23321();
            float var7 = id_10733(mc.field_1724);
            float var8 = id_10734(mc.field_1724);
            mc.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        var1 - 5000.0,
                        var3,
                        var5 - 5000.0,
                        var7,
                        var8,
                        false,
                        false
                    )
                );
            mc.field_1724.field_3944.method_52787(new class_2830(var1, var3, var5, var7, var8, id_0300(mc.field_1724), false));
        }

        if (mc.field_1724 != null && mc.field_1724.field_3944 != null && !this.id_8163.isEmpty()) {
            boolean var14 = Cls_768.id_4385;

            try {
                Cls_768.id_4385 = true;

                for (class_2596 var15 : this.id_8163) {
                    mc.field_1724.field_3944.method_52787(var15);
                }
            } finally {
                Cls_768.id_4385 = var14;
            }

            this.id_8163.clear();
        }
    }

    private static float id_10733(class_746 var0) {
        return var0.method_36454();
    }

    private static float id_10734(class_746 var0) {
        return var0.method_36455();
    }

    private static String[] id_10736(String var0) {
        return var0.split("\u0006\u001c", -1);
    }

    private void Cls_316(Cls_729 var1) {
        if (mc.field_1724 != null) {
            class_2596 var2 = var1.id_2280();
            if (var2 instanceof class_2828) {
                this.id_8163.add(var2);
                var1.id_4322();
            }
        }
    }

    private static boolean id_0300(class_746 var0) {
        return var0.method_24828();
    }

    private void id_5186(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            mc.field_1724.method_18800(mc.field_1724.method_18798().field_1352, 0.0, mc.field_1724.method_18798().field_1350);
            class_238 var2 = mc.field_1724.method_5829().method_1014(0.001);
            int var3 = class_3532.method_15357(var2.field_1323);
            int var4 = class_3532.method_15357(var2.field_1322);
            int var5 = class_3532.method_15357(var2.field_1321);
            int var6 = class_3532.method_15357(var2.field_1320);
            int var7 = class_3532.method_15357(var2.field_1325);
            int var8 = class_3532.method_15357(var2.field_1324);
            long var9 = 0L;
            long var11 = 0L;

            for (int var13 = var3; var13 <= var6; var13++) {
                for (int var14 = var4; var14 <= var7; var14++) {
                    for (int var15 = var5; var15 <= var8; var15++) {
                        class_2338 var16 = new class_2338(var13, var14, var15);
                        class_2680 var17 = mc.field_1687.method_8320(var16);
                        var9++;
                        if (var17.method_51367()) {
                            var11++;
                        }
                    }
                }
            }

            boolean var27 = var11 == 0L;
            boolean var28 = var11 > 0L && var11 < var9;
            if (!this.id_9630 && var28) {
                double var29 = mc.field_1724.method_23317();
                double var30 = mc.field_1724.method_23318();
                double var19 = mc.field_1724.method_23321();
                float var21 = mc.field_1724.method_36454();
                float var22 = mc.field_1724.method_36455();
                boolean var23 = mc.field_1724.method_24828();

                for (int var24 = 0; var24 < 2; var24++) {
                    mc.field_1724.field_3944.method_52787(new class_2830(var29, var30, var19, var21, var22, var23, false));
                }

                this.id_9630 = true;
            } else {
                if (this.id_9630 && var27) {
                    this.id_3414 = true;
                    this.id_3000();
                }
            }
        }
    }

    private static void id_0725(Cls_301 var0) {
        var0.id_4322();
    }

    private static String[] nxryv4u1zbon(String var0) {
        return var0.split("\u0007\u001a", -1);
    }
}
