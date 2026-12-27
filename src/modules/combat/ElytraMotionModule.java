package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_2848.class_2849;

@ModuleInfo(name = "ElytraMotion", category = ModuleCategory.id_2772, desc = "Freezes player when flying on elytra and close to Aura target")
public class ElytraMotionModule extends ModuleBase {
    private final Cls_366 id_8435 = new Cls_366(this, "Distance")
        .id_0154(0.1F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(3.0F);
    private final Cls_214 id_4436 = new Cls_214(this, "Swap Chestplate").id_0305(true);
    private final Cls_214 id_5639 = new Cls_214(this, "Use Firework", this::id_8436).id_0305(true);
    private final Cls_214 Cls_255 = new Cls_214(this, "Legit", this::Cls_827).id_0305(false);
    private boolean id_6793 = false;
    private final Cls_255<Cls_024> id_5525 = this::id_6399;
    private static final int id_8437 = 735873918;
    private static final int id_8438 = -1210306737;

    @Override
    public void nt() {
        this.id_6793 = false;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_6793) {
            id_2036(this);
            this.id_6793 = false;
        }
    }

    private boolean id_8436() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_4436.id_0179();
        }
    }

    private void id_8442() {
        int var1 = 0;

        if (mc.field_1724 == null) {
            return;
        }

        if (mc.field_1761 != null) {
            class_1792[] var10001 = new class_1792[6];
            var10001[0] = class_1802.field_22028;
            var10001[1] = class_1802.field_8058;
            var10001[2] = class_1802.field_8523;
            var10001[3] = class_1802.field_8678;
            var10001[4] = class_1802.field_8873;
            var10001[5] = class_1802.field_8577;
            var1 = id_7490(this, var10001);
            if (var1 != -1) {
                mc.field_1761
                    .method_2906(
                        mc.field_1724.field_7512.field_7763, var1, 6, class_1713.field_7791, mc.field_1724
                    );
            }

            return;
        }
    }

    private void id_8443() {
        int var1 = 0;

        if (mc.field_1724 != null) {
            if (mc.field_1761 != null) {
                var1 = this.id_7086(class_1802.field_8833);
                if (var1 != -1) {
                    mc.field_1761
                        .method_2906(mc.field_1724.field_7512.field_7763, var1, 6, class_1713.field_7791, mc.field_1724);
                    if (!mc.field_1724.method_6128()) {
                        mc.field_1724.method_23669();
                        mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12982));
                        if (this.id_5639.id_0179()) {
                            this.id_0516();
                        }
                    }
                }

                return;
            }
        }
    }

    private boolean Cls_827() {
        return !this.id_4436.id_0179() || !this.id_5639.id_0179();
    }

    private static void id_8444() {
        Cls_834.id_0022();
    }

    private static class_1799 id_8445(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static int Cls_004(class_2371 var0) {
        return var0.size();
    }

    private static String[] pgnrxaoirl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_0516() {
        if (!Cls_834.id_0021()) {
            id_8444();
        }

        int var1 = -1;

        for (int var2 = 0; var2 < 9; var2++) {
            class_1799 var3 = id_8445(mc.field_1724.method_31548(), var2);
            if (!var3.method_7960() && var3.method_7909() == class_1802.field_8639) {
                var1 = var2;
                break;
            }
        }

        if (var1 != -1) {
            int var7 = mc.field_1724.method_31548().field_7545;
            mc.field_1724.method_31548().field_7545 = var1;
            mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
            mc.field_1724.method_6104(class_1268.field_5808);
            mc.field_1724.method_31548().field_7545 = var7;
        }
    }

    private int id_7086(class_1792... var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 == null) {
            return -1;
        }

        for (class_1792 var5 : var1) {
            for (int var6 = 0; var6 < Cls_004(mc.field_1724.field_7512.field_7761); var6++) {
                class_1799 var7 = mc.field_1724.field_7512.method_7611(var6).method_7677();
                if (!var7.method_7960() && var7.method_7909() == var5) {
                    return var6;
                }
            }
        }

        return -1;
    }

    private static String id_3728(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 925379457 ^ var2 - var5) + id_8438, 12) ^ id_8437 + var5 * -1796832797);
        }

        return new String(var4);
    }

    private static void id_2036(ElytraMotionModule var0) {
        var0.id_8443();
    }

    private static int id_7490(ElytraMotionModule var0, class_1792[] var1) {
        return var0.id_7086(var1);
    }

    private void id_6399(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_1309 var2 = AuraModule.id_4217().id_4673();
            if (var2 == null) {
                if (this.id_6793) {
                    this.id_8443();
                    this.id_6793 = false;
                }
            } else {
                class_243 var3 = var2.method_19538();
                float var4 = (float)var3.method_1022(mc.field_1724.method_33571());
                boolean var5 = mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
                if (var4 < this.id_8435.id_0175() && (this.id_6793 || mc.field_1724.method_6128())) {
                    if (var5 && this.id_4436.id_0179()) {
                        this.id_8442();
                        this.id_6793 = true;
                    }

                    mc.field_1724.method_18799(class_243.field_1353);
                } else if (this.id_6793) {
                    this.id_8443();
                    this.id_6793 = false;
                }
            }
        }
    }
}
