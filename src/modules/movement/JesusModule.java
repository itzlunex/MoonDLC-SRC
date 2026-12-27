package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_243;
import net.minecraft.class_746;

@ModuleInfo(name = "Jesus", category = ModuleCategory.id_2773, desc = "Walk on water and lava")
public class JesusModule extends ModuleBase {
    private final Cls_575 id_4681 = new Cls_575(this, "Mode");
    private final Cls_743 id_0064 = new Cls_743(this.id_4681, "Solid");
    private final Cls_743 id_4682 = new Cls_743(this.id_4681, "Dolphin");
    private final Cls_743 Cls_581 = new Cls_743(this.id_4681, "Bounce");
    private final Cls_743 Cls_589 = new Cls_743(this.id_4681, "MetaHvH");
    private final Cls_255<Cls_024> id_4683 = this::id_4684;
    private static final int id_4685 = 213388326;
    private static final int id_4686 = 259506200;

    private static void id_4689(double var0) {
    }

    private static class_243 id_4691(class_746 var0) {
        return var0.method_18798();
    }

    private void id_4684(Cls_024 var1) {
        if (mc.field_1724 != null) {
            if (this.Cls_589.id_0328()) {
                this.id_4692();
                return;
            }

            if (this.id_0064.id_0328()) {
                if (mc.field_1724.method_5799()) {
                    if (!mc.field_1724.method_5869()) {
                        mc.field_1724
                            .method_18800(
                                mc.field_1724.method_18798().field_1352,
                                0.1,
                                mc.field_1724.method_18798().field_1350
                            );
                    }
                }
            }

            return;
        }
    }

    private static class_243 id_4693(class_746 var0) {
        return var0.method_18798();
    }

    private boolean id_4695(String var1) {
        return var1.contains("Melon") || var1.contains("Slice") || id_4696(var1, "Ломтик Дыни");
    }

    private static int id_4697(class_1293 var0) {
        return var0.method_5578();
    }

    private static String id_4698(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1772340292) + var2 ^ var5 * -679791803) ^ id_4685) + id_4686);
        }

        return new String(var4);
    }

    private void id_4692() {
        if (mc.field_1724 != null && (mc.field_1724.method_5799() || mc.field_1724.method_5771())) {
            class_1293 var1 = mc.field_1724.method_6112(class_1294.field_5904);
            class_1293 var2 = mc.field_1724.method_6112(class_1294.field_5909);
            String var3 = mc.field_1724.method_6079().method_7964().getString();
            float var4;
            if (id_4699(this, var3) && var1 != null && id_4700(var1) == 2) {
                var4 = 0.49254498F;
            } else if (var1 != null) {
                if (var1.method_5578() == 2) {
                    var4 = 0.506F;
                } else if (id_4697(var1) == 1) {
                    var4 = 0.44F;
                } else {
                    var4 = 0.44F * (1.0F + 0.1F * (var1.method_5578() + 1));
                }
            } else {
                var4 = 0.2992F;
            }

            if (var2 != null) {
                var4 *= 0.85F;
            }

            id_4689(var4);
            if (!id_0508.id_4702()) {
                mc.field_1724.method_18800(0.0, mc.field_1724.method_18798().field_1351, 0.0);
            }

            id_4703(
                mc.field_1724,
                id_4691(mc.field_1724).field_1352,
                mc.field_1690.field_1903.method_1434()
                    ? 0.019
                    : 0.003,
                id_4693(mc.field_1724).field_1350
            );
        }
    }

    private static boolean id_4699(JesusModule var0, String var1) {
        return var0.id_4695(var1);
    }

    private static int id_4700(class_1293 var0) {
        return var0.method_5578();
    }

    private static String[] Cls_425(String var0) {
        return var0.split("\u0001\u0016", -1);
    }

    private static String[] p2mglt1ga(String var0) {
        return var0.split("\b\u0019", -1);
    }

    private static boolean id_4696(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    private static void id_4703(class_746 var0, double var1, double var3, double var5) {
        var0.method_18800(var1, var3, var5);
    }
}
