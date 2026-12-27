package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2833;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "Boat Tp", category = ModuleCategory.id_2773, desc = "Teleports player and boat to looked block on key press")
public class BoatTpModule extends ModuleBase {
    public final Cls_095 id_2819 = new Cls_095(this, "Teleport Key").id_1937(-1);
    public final Cls_366 id_2820 = new Cls_366(this, "Range")
        .id_0154(10.0F)
        .id_0155(250.0F)
        .id_0156(5.0F)
        .id_0157(100.0F);
    public final Cls_366 id_2821 = new Cls_366(this, "Step Size")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(8.0F);
    private final Cls_255<Cls_757> id_2822 = this::id_2823;
    private static final int id_2824 = 112925214;
    private static final int id_2825 = -628429150;

    private static class_2338 id_2827(class_3965 var0) {
        return var0.method_17777();
    }

    private static class_310 id_2829() {
        return class_310.method_1551();
    }

    private static String id_2832(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 671689750) + id_2824 ^ Integer.reverse(var2 + var5 * -37515153), 14) - id_2825);
        }

        return new String(var4);
    }

    private static class_243 id_2833(class_746 var0) {
        return var0.method_33571();
    }

    private class_243 id_2834(double var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            class_310 var3 = id_2829();
            if (var3.field_1724 == null) {
                return null;
            } else {
                class_243 var4 = id_2833(var3.field_1724);
                class_243 var5 = var3.field_1724.method_5828(1.0F);
                class_243 var6 = var4.method_1019(var5.method_1021(var1));
                class_3965 var7 = var3.field_1687.method_17742(new class_3959(var4, var6, class_3960.field_17558, class_242.field_1348, var3.field_1724));
                if (var7 != null && var7.method_17783() == class_240.field_1332) {
                    class_2338 var8 = id_2827(var7);
                    class_2338 var9 = var8.method_10093(var7.method_17780());
                    return class_243.method_24955(var9);
                } else {
                    return null;
                }
            }
        }
    }

    private void id_2823(Cls_757 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (var1.id_2835() == 1 && this.id_2819.id_1934() != -1 && var1.id_2836() == this.id_2819.id_1934()) {
                class_1297 var2 = mc.field_1724.method_5854();
                if (var2 != null) {
                    class_243 var3 = this.id_2834(this.id_2820.id_0175());
                    if (var3 != null) {
                        class_243 var4 = var2.method_19538();
                        double var5 = var4.method_1022(var3);
                        double var7 = this.id_2821.id_0175();
                        int var9 = (int)Math.ceil(var5 / var7);

                        for (int var10 = 1; var10 <= var9; var10++) {
                            double var11 = (double)var10 / var9;
                            double var13 = var4.field_1352 + (var3.field_1352 - var4.field_1352) * var11;
                            double var15 = var4.field_1351 + (var3.field_1351 - var4.field_1351) * var11;
                            double var17 = var4.field_1350 + (var3.field_1350 - var4.field_1350) * var11;
                            var2.method_5814(var13, var15, var17);
                            mc.field_1724.method_5814(var13, var15, var17);
                            mc.field_1724
                                .field_3944
                                .method_52787(new class_2833(var2.method_19538(), var2.method_36454(), var2.method_36455(), var2.method_24828()));
                            mc.field_1724.field_3944.method_52787(new class_2829(var13, var15, var17, true, false));
                        }

                        id_0847.id_0848(class_2561.method_30163("§a[BoatTp] Teleported " + String.format("%.1f", var5) + " blocks."));
                    } else {
                        id_0847.id_0848(class_2561.method_30163("§c[BoatTp] Cannot find target block to teleport to."));
                    }
                } else {
                    id_0847.id_0848(class_2561.method_30163("§c[BoatTp] You must be in a boat/vehicle to teleport."));
                }
            }
        }
    }

    private static String[] csrv44p5mspw(String var0) {
        return var0.split("\u0006\u000e", -1);
    }
}
