package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_746;

@ModuleInfo(name = "Physics Auditor", category = ModuleCategory.id_2772, desc = "Enterprise-grade real-time Polar AntiCheat & ML behavioral auditor for Aura debugging")
public class PhysicsAuditorModule extends ModuleBase {
    public final Cls_214 id_5321 = new Cls_214(this, "Aim Kinematics (Jerk/Bézier)").id_0305(true);
    public final Cls_214 id_5322 = new Cls_214(this, "Post-Attack (post(default))").id_0305(true);
    public final Cls_214 Cls_770 = new Cls_214(this, "GCD & Sensitivity").id_0305(true);
    public final Cls_214 id_3757 = new Cls_214(this, "ML & Entropy / Lock").id_0305(true);
    public final Cls_214 id_0069 = new Cls_214(this, "Combat / Reach / Raycast").id_0305(true);
    public final Cls_214 id_5323 = new Cls_214(this, "Clicker Distribution").id_0305(true);
    public final Cls_214 id_5324 = new Cls_214(this, "Protocol & Order").id_0305(true);
    public final Cls_214 id_5325 = new Cls_214(this, "Movement & Gravity").id_0305(true);
    public final Cls_575 id_4005 = new Cls_575(this, "Strictness Profile");
    public final Cls_743 id_5326 = new Cls_743(this.id_4005, "Polar Enterprise").id_1416();
    public final Cls_743 id_1473 = new Cls_743(this.id_4005, "Strict");
    public final Cls_743 id_5327 = new Cls_743(this.id_4005, "Standard");
    public final Cls_743 id_0065 = new Cls_743(this.id_4005, "Lenient");
    public final Cls_214 id_5328 = new Cls_214(this, "Chat Alerts").id_0305(true);
    public final Cls_214 id_0236 = new Cls_214(this, "Sound Alert").id_0305(true);
    public final Cls_214 id_5329 = new Cls_214(this, "Telemetry HUD").id_0305(true);
    public final Cls_214 id_5330 = new Cls_214(this, "Fix Advice in Chat").id_0305(true);
    public final Cls_366 id_5331 = new Cls_366(this, "VL Buffer Threshold").id_0154(1.0F).id_0155(5.0F).id_0156(1.0F).id_0157(1.0F);
    private final Cls_467 TracersModule = new Cls_467();
    private final Cls_655 id_5332 = new Cls_655();
    private final Cls_174 id_0830 = new Cls_174();
    private final Cls_814 id_0072 = new Cls_814();
    private final Cls_262 id_5333 = new Cls_262();
    private final Cls_649 id_5334 = new Cls_649();
    private float id_5335 = 0.0F;
    private float AnticheatDetectModule = 0.0F;
    private boolean id_5336 = false;
    private final Map<String, Float> id_5337 = new HashMap<>();
    private final Map id_5338 = new HashMap();
    private final Cls_255<Cls_024> id_4691 = this::id_5339;
    private final Cls_255<Cls_729> id_1426 = this::id_5340;
    private final Cls_255<Cls_021> id_4917 = this::id_5341;
    private static final int id_5342 = 234282884;
    private static final int id_5343 = -1237121080;

    @Override
    public void nt() {
        id_5344(this);
        this.id_5345("§aEnabled§f. Polar Enterprise ML, Kinematics, Protocol & Statistical Auditing active.");
    }

    @Override
    public void nc() {
        this.id_5346();
    }

    private void id_5339(Cls_024 var1) {
        class_746 var2 = mc.field_1724;
        if (var2 != null && mc.field_1687 != null) {
            if (!this.id_5336) {
                this.id_5335 = var2.method_36454();
                this.AnticheatDetectModule = var2.method_36455();
                this.id_5336 = true;
            }

            this.id_0072.id_5348(var2);
            if (!this.id_5337.isEmpty()) {
                this.id_5337.entrySet().removeIf(PhysicsAuditorModule::id_5349);
            }
        }
    }

    private void id_5340(Cls_729 var1) {
        class_746 var2 = mc.field_1724;
        if (var2 != null && mc.field_1687 != null && this.id_5336) {
            class_2596 var3 = var1.id_2280();
            String var4 = this.id_4005.id_0343() != null ? this.id_4005.id_0343().getName() : "Polar Enterprise";
            if (var3 instanceof class_2828 var5) {
                if (var5.method_36172()) {
                    float var6 = var5.method_12271(this.id_5335);
                    float var7 = var5.method_12270(this.AnticheatDetectModule);
                    float var8 = class_3532.method_15393(var6 - this.id_5335);
                    float var9 = var7 - this.AnticheatDetectModule;
                    if (this.id_5321.id_0179() || this.id_5322.id_0179()) {
                        List var10 = this.TracersModule.id_5350(var2, var8, var9, var4, false);
                        this.id_5351(var10);
                    }

                    if (this.Cls_770.id_0179()) {
                        List var17 = this.id_5332.id_0009(mc, var8, var9, var4);
                        this.id_5351(var17);
                    }

                    if (this.id_3757.id_0179()) {
                        class_1309 var18 = this.Cls_587();
                        List var11 = this.id_0830.id_3315(var2, var18, var6, var7, var8, var9, var4);
                        this.id_5351(var11);
                    }

                    this.id_5335 = var6;
                    this.AnticheatDetectModule = var7;
                }

                if (this.id_5325.id_0179()) {
                    List var16 = this.id_5334.id_5352(mc, var2, var5, var4);
                    this.id_5351(var16);
                }
            }

            if (var3 instanceof class_2824) {
                this.TracersModule.id_5353(this.id_5335, this.AnticheatDetectModule);
                this.id_0830.id_3314(this.id_5335);
                if (this.id_5323.id_0179()) {
                    List var14 = this.id_5333.id_5214(var4);
                    this.id_5351(var14);
                }
            }

            if (this.id_0069.id_0179() || this.id_5324.id_0179()) {
                List var15 = this.id_0072.id_5354(mc, var3, var4);
                this.id_5351(var15);
            }
        }
    }

    private void id_5341(Cls_021 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_5329.id_0179() && mc.field_1724 != null && mc.field_1772 != null) {
            Cls_721 var2 = var1.id_0821();
            int var3 = 6;
            int var4 = 50;
            int var5 = 210;
            int var6 = 138;
            var2.method_25294(var3, var4, var3 + var5, var4 + var6, -804121574);
            var2.method_25294(var3, var4, var3 + var5, var4 + 1, -11905688);
            var2.method_25294(var3, var4, var3 + 1, var4 + var6, -11905688);
            var2.method_25294(var3 + var5 - 1, var4, var3 + var5, var4 + var6, -11905688);
            var2.method_25294(var3, var4 + var6 - 1, var3 + var5, var4 + var6, -11905688);
            var2.method_51433(
                mc.field_1772,
                "§6[Polar ML Auditor] §7Telemetry",
                var3 + 6,
                var4 + 5,
                16777215,
                true
            );
            var2.method_51433(
                mc.field_1772,
                "§8Profile: §f" + (this.id_4005.id_0343() != null ? this.id_4005.id_0343().getName() : "Polar"),
                var3 + 120,
                var4 + 5,
                16777215,
                true
            );
            var2.method_25294(
                var3 + 4, var4 + (16), var3 + var5 - 4, var4 + -801809706 + 801809723, -13813944
            );
            int var7 = var4 + 556415562 + -556415541;
            int var8 = 11;
            float var9 = this.TracersModule.id_5355;
            String var10 = var9 > 120.0F
                ? "§c"
                : (var9 > 80.0F ? "§e" : "§a");
            var2.method_51433(mc.field_1772, "Angular Jerk (j):", var3 + (6), var7, 13421772, true);
            var2.method_51433(
                mc.field_1772, String.format("%s%.1f°/t²", var10, var9), var3 + (130), var7, 16777215, true
            );
            var7 += var8;
            float var11 = this.TracersModule.id_4380;
            String var12 = var11 > 0.99F
                ? "§c"
                : (var11 > 0.97F ? "§e" : "§a");
            var2.method_51433(
                mc.field_1772,
                "Bézier Linearity (R²):",
                var3 + 6,
                var7,
                13421772,
                true
            );
            var2.method_51433(
                mc.field_1772, String.format("%s%.4f", var12, var11), var3 + 130, var7, 16777215, true
            );
            var7 += var8;
            float var13 = this.TracersModule.id_3314;
            String var14 = var13 < 0.15F
                ? "§c"
                : (var13 < 0.35F ? "§e" : "§a");
            var2.method_51433(
                mc.field_1772, "Post-Attack Ratio (R):", var3 + 6, var7, 13421772, true
            );
            var2.method_51433(
                mc.field_1772, String.format("%s%.3f", var14, var13), var3 + 130, var7, 16777215, true
            );
            var7 += var8;
            float var15 = this.id_5332.id_2068 * 100.0F;
            String var16 = var15 > 10.0F
                ? "§c"
                : (var15 > 5.0F ? "§e" : "§a");
            var2.method_51433(mc.field_1772, "GCD Error (%):", var3 + (6), var7, 13421772, true);
            var2.method_51433(mc.field_1772, String.format("%s%.1f%%", var16, var15), var3 + (130), var7, 16777215, true);
            var7 += var8;
            float var17 = this.id_0830.Cls_340;
            String var18 = var17 > 2.8F ? "§c" : (var17 > 2.5F ? "§e" : "§a");
            var2.method_51433(mc.field_1772, "Noise Entropy (H):", var3 + (6), var7, 13421772, true);
            var2.method_51433(mc.field_1772, String.format("%s%.2f", var18, var17), var3 + (130), var7, 16777215, true);
            var7 += var8;
            float var19 = this.id_0830.id_3303;
            String var20 = var19 < 0.025F
                ? "§c"
                : (var19 < 0.06F ? "§e" : "§a");
            var2.method_51433(mc.field_1772, "Target Lock Var (σ²):", var3 + (6), var7, 13421772, true);
            var2.method_51433(
                mc.field_1772,
                String.format("%s%.4f", var20, var19),
                var3 + 130,
                var7,
                16777215,
                true
            );
            var7 += var8;
            double var21 = this.id_5333.id_5202;
            double var23 = this.id_5333.id_2070;
            String var25 = var21 < -1.0 ? "§c" : (var21 < 0.0 ? "§e" : "§a");
            var2.method_51433(
                mc.field_1772, "Kurtosis / Skew:", var3 + 590895201 + -590895195, var7, 13421772, true
            );
            var2.method_51433(
                mc.field_1772, String.format("%s%.2f §7/ §f%.2f", var25, var21, var23), var3 + (130), var7, 16777215, true
            );
            var7 += var8;
            long var26 = this.id_0072.id_1226;
            String var28 = var26 > 0L && var26 < (30L)
                ? "§c"
                : (var26 < (55L) && var26 > 0L ? "§e" : "§a");
            var2.method_51433(mc.field_1772, "Bot-8 Delay (ms):", var3 + 6, var7, 13421772, true);
            var2.method_51433(mc.field_1772, String.format("%s%dms", var28, var26), var3 + 1242248632 + -1242248502, var7, 16777215, true);
            var7 += var8;
            double var29 = this.id_0072.id_5356;
            String var31 = var29 > 45.0
                ? "§c"
                : (var29 > 15.0 ? "§e" : "§a");
            var2.method_51433(mc.field_1772, "Silent Move Angle:", var3 + (6), var7, 13421772, true);
            var2.method_51433(
                mc.field_1772,
                String.format("%s%.1f°", var31, var29),
                var3 + (130),
                var7,
                16777215,
                true
            );
        }
    }

    private void id_5346() {
        if (!Cls_834.id_0025()) {
            this.id_5336 = false;
            this.TracersModule.id_5357();
            id_5358(this.id_5332);
            this.id_0830.id_3333();
            id_5359(this.id_0072);
            id_5360(this.id_5333);
            this.id_5334.id_5361();
            this.id_5337.clear();
            this.id_5338.clear();
            return;
        }

        throw null;
    }

    private class_1309 Cls_587() {
        AuraModule var1 = id_5362();
        return var1 != null && var1.id_0007() ? var1.id_4673() : null;
    }

    private void id_5351(List<Cls_640> var1) {
        if (var1 != null && !var1.isEmpty()) {
            float var2 = Cls_275(this.id_5331);

            for (Cls_640 var4 : var1) {
                String var5 = var4.id_5363();
                float var6 = this.id_5337.getOrDefault(var5, 0.0F) + id_5364(var4);
                this.id_5337.put(var5, var6);
                if (var6 >= var2) {
                    id_5365(this, var4, var6);
                }
            }
        }
    }

    private void id_5345(String var1) {
        if (mc.field_1724 != null) {
            mc.field_1724.method_7353(id_5366("§8[§6PhysicsAuditor§8] §f" + var1), false);
        }
    }

    private void id_4046(Cls_640 var1, float var2) {
        if (!Cls_834.id_0021()) {
            id_5367();
            throw null;
        }

        long var3 = System.currentTimeMillis();
        String var5 = var1.id_5363() + "_" + var1.id_2593();
        Long var6 = (Long)this.id_5338.get(var5);
        if (var6 == null || var3 - var6 >= (1400L)) {
            this.id_5338.put(var5, var3);
            if (this.id_5328.id_0179() && mc.field_1724 != null) {
                String var7 = id_5368(var1, this.id_5330.id_0179());
                id_3718(mc.field_1724, class_2561.method_43470(var7), false);
            }

            if (this.id_0236.id_0179() && mc.field_1724 != null && mc.field_1687 != null) {
                mc.field_1687
                    .method_43128(
                        mc.field_1724,
                        mc.field_1724.method_23317(),
                        mc.field_1724.method_23318(),
                        id_5369(mc.field_1724),
                        (class_3414)class_3417.field_14622.comp_349(),
                        class_3419.field_15248,
                        0.7F,
                        1.85F
                    );
            }
        }
    }

    private static float Cls_275(Cls_366 var0) {
        return var0.id_1840();
    }

    private static float id_5364(Cls_640 var0) {
        return var0.id_5370();
    }

    private static boolean id_5349(Entry var0) {
        float var1 = (Float)var0.getValue() - 0.05F;
        if (var1 <= 0.0F) {
            return true;
        }

        var0.setValue(var1);
        return false;
    }

    private static void id_5365(PhysicsAuditorModule var0, Cls_640 var1, float var2) {
        var0.id_4046(var1, var2);
    }

    private static void id_5367() {
        Cls_834.id_0022();
    }

    private static void id_5358(Cls_655 var0) {
        var0.id_5371();
    }

    private static void id_5360(Cls_262 var0) {
        var0.id_5211();
    }

    private static AuraModule id_5362() {
        return AuraModule.id_4217();
    }

    private static String id_2605(String var0, int var1, int var2, int var3) {
        return Cls_095(var0, var1, var2, var3);
    }

    private static void id_5359(Cls_814 var0) {
        var0.id_5372();
    }

    private static void id_5344(PhysicsAuditorModule var0) {
        var0.id_5346();
    }

    private static String Cls_095(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 544403546) + var2 ^ var5 * -179144779) ^ id_5342) + id_5343);
        }

        return new String(var4);
    }

    private static double id_5369(class_746 var0) {
        return var0.method_23321();
    }

    private static String id_5368(Cls_640 var0, boolean var1) {
        return var0.id_5373(var1);
    }

    private static class_5250 id_5366(String var0) {
        return class_2561.method_43470(var0);
    }

    private static void id_3718(class_746 var0, class_2561 var1, boolean var2) {
        var0.method_7353(var1, var2);
    }

    private static String[] sxt7msv1cd2z(String var0) {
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
