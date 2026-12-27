package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_2848.class_2849;
import net.minecraft.class_3675.class_306;

@ModuleInfo(name = "ElytraHelper", category = ModuleCategory.id_2773, desc = "Provides helper utilities for safer elytra flight")
public class ElytraHelperModule extends ModuleBase {
    private final Cls_095 id_11018 = new Cls_095(this, "Firework Key").id_1937(-1);
    private final Cls_214 id_11019 = new Cls_214(this, "Auto Start").id_0305(true);
    private final Cls_214 id_1535 = new Cls_214(this, "Fast Start", this::id_7846).id_0305(true);
    private final Cls_214 id_1096 = new Cls_214(this, "Combat Relaunch").id_0305(true);
    private final Cls_366 id_8155 = new Cls_366(this, "Relaunch Delay", this::id_11020)
        .id_0154(0.0F)
        .id_0155(1000.0F)
        .id_0156(25.0F)
        .id_0157(175.0F);
    private final Cls_214 id_10360 = new Cls_214(this, "Relaunch Firework", this::id_6413).id_0305(true);
    private final Cls_214 id_3672 = new Cls_214(this, "Auto Firework").id_0305(false);
    private final Cls_366 id_4740 = new Cls_366(this, "Delay", this::Cls_233)
        .id_0154(100.0F)
        .id_0155(2000.0F)
        .id_0156(25.0F)
        .id_0157(650.0F);
    private final Cls_214 id_11021 = new Cls_214(this, "Only With Target", this::id_5484).id_0305(false);
    private final Cls_214 id_4956 = new Cls_214(this, "Only While Gliding", this::id_11022).id_0305(true);
    private final Cls_447 Cls_553 = new Cls_447();
    private final Cls_447 id_7161 = new Cls_447();
    private boolean id_11023 = false;
    private boolean id_0915 = false;
    private boolean Cls_719 = false;
    private Cls_228 id_2692 = Cls_228.id_4674;
    private boolean id_2795;
    private final Cls_255<Cls_024> id_0218 = this::id_9045;
    private static final int id_5755 = -869962450;
    private static final int Cls_148 = 1413921618;

    @Override
    public void nt() {
        this.id_11023 = false;
        this.id_0915 = false;
        this.Cls_719 = false;
        this.id_2692 = Cls_228.id_4674;
        this.id_2795 = false;
        this.Cls_553.id_0237();
        id_11024(this.id_7161);
    }

    @Override
    public void nc() {
        this.id_11023 = false;
        this.id_0915 = false;
        this.Cls_719 = false;
        this.id_11025();
        this.id_2692 = Cls_228.id_4674;
        this.id_2795 = false;
    }

    private boolean id_11020() {
        return !this.id_1096.id_0179();
    }

    private void id_9045(Cls_024 var1) {
        boolean var2 = false;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 == null) {
            return;
        }

        if (mc.field_1687 != null) {
            if (!this.id_11028()) {
                var2 = this.id_11029();
                if (!var2) {
                    this.id_8968();
                }

                this.id_11030();
                this.id_11031();
                return;
            }

            return;
        }
    }

    private boolean id_6413() {
        return !this.id_1096.id_0179();
    }

    private boolean id_11022() {
        return !this.id_3672.id_0179();
    }

    private boolean Cls_233() {
        return !this.id_3672.id_0179();
    }

    private boolean id_11029() {
        boolean var1 = false;
        boolean var2 = false;

        block1: {
            if (id_11033(this.id_1096)) {
                var1 = mc.field_1724
                    .method_6118(
                        class_1304.field_6174
                    )
                    .method_31574(
                        class_1802.field_8833
                    );
                if (var1) {
                    if (!mc.field_1724.method_5799()) {
                        if (!mc.field_1724.method_5869()) {
                            if (!mc.field_1724.method_5771()) {
                                if (!mc.field_1724.method_6128()) {
                                    if (this.id_0915) {
                                        if (mc.field_1724.method_24828()) {
                                            var2 = true;
                                            break block1;
                                        }

                                        this.id_11032(
                                            this.Cls_719
                                        );
                                        this.id_11023 = true;
                                        this.id_0915 = false;
                                        this.Cls_719 = false;
                                        this.id_7161.id_0237();
                                        var2 = true;
                                        break block1;
                                    }

                                    if (!mc.field_1724.method_24828()) {
                                        var2 = false;
                                        break block1;
                                    }

                                    if (this.id_7161.Cls_363((long)this.id_8155.id_0175())) {
                                        id_11034(mc.field_1724);
                                        this.id_0915 = true;
                                        this.Cls_719 = this.id_10360.id_0179();
                                        this.id_11023 = true;
                                        id_11035(this.id_7161);
                                        var2 = true;
                                        break block1;
                                    }

                                    var2 = true;
                                    break block1;
                                }

                                this.id_0915 = false;
                                this.Cls_719 = false;
                                var2 = false;
                                break block1;
                            }
                        }
                    }
                }

                this.id_0915 = false;
                this.Cls_719 = false;
                var2 = false;
            } else {
                this.id_0915 = false;
                this.Cls_719 = false;
                var2 = false;
            }
        }

        return var2;
    }

    private void id_11032(boolean var1) {
        if (this.id_2692 == Cls_228.id_4674) {
            if (mc.field_1724 != null) {
                if (!mc.field_1724.method_24828()) {
                    this.id_2795 = (boolean)var1;
                    mc.field_1690.field_1903.method_23481(false);
                    this.id_2692 = Cls_228.id_4675;
                    return;
                }
            }
        }
    }

    private void id_8968() {
        boolean var1 = id_9495(mc.field_1724.method_6118(class_1304.field_6174), class_1802.field_8833);
        if (!var1) {
            this.id_11023 = false;
        } else if (mc.field_1724.method_24828() || mc.field_1724.method_5799() || mc.field_1724.method_5869() || mc.field_1724.method_5771()) {
            this.id_11023 = false;
        } else if (this.id_11019.id_0179() && !mc.field_1724.method_6128() && !(mc.field_1724.field_6017 <= 0.0F)) {
            id_7673(this, this.id_1535.id_0179() && !this.id_11023);
            this.id_11023 = true;
        }
    }

    private boolean id_11028() {
        boolean var1 = false;

        block1: {
            if (this.id_2692 != Cls_228.id_4674) {
                if (mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)) {
                    if (!mc.field_1724.method_24828()) {
                        if (!id_11036(mc.field_1724)) {
                            if (!mc.field_1724.method_5869()) {
                                if (!mc.field_1724.method_5771()) {
                                    if (this.id_2692 != Cls_228.id_4675) {
                                        this.id_11025();
                                        this.id_2692 = Cls_228.id_4674;
                                        var1 = true;
                                        break block1;
                                    }

                                    mc.field_1724.method_23669();
                                    mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12982));
                                    id_8328(mc.field_1690.field_1903, true);
                                    if (this.id_2795) {
                                        id_10626(this);
                                        this.Cls_553.id_0237();
                                    }

                                    this.id_2795 = false;
                                    this.id_2692 = Cls_228.id_4676;
                                    var1 = true;
                                    break block1;
                                }
                            }
                        }
                    }
                }

                id_2667(this);
                this.id_2692 = Cls_228.id_4674;
                this.id_2795 = false;
                var1 = true;
            } else {
                var1 = false;
            }
        }

        return var1;
    }

    private void id_11025() {
        if (mc.field_1690 != null) {
            if (mc.method_22683() != null) {
                id_5726(mc.field_1690.field_1903, id_6689(mc.method_22683().method_4490(), id_8539(mc.field_1690.field_1903.method_1429())));
                return;
            }
        }
    }

    private void id_11030() {
        if (!mc.field_1724.method_6128()) {
            return;
        }

        if (this.id_11018.id_1934() != -1) {
            if (Cls_119.id_0080(this.id_11018.id_1934())) {
                if (this.Cls_553.Cls_363(500L)) {
                    this.id_11037();
                    this.Cls_553.id_0237();
                }
            }
        }
    }

    private void id_11031() {
        if (id_7897(this.id_3672)) {
            if (!this.id_4956.id_0179() || mc.field_1724.method_6128()) {
                class_1309 var1 = id_11038().id_4673();
                boolean var2 = var1 != null;
                if (!this.id_11021.id_0179() || var2) {
                    if (id_11039(this.Cls_553, (long)id_11040(this.id_4740))) {
                        double var3 = Math.hypot(id_11041(mc.field_1724).field_1352, mc.field_1724.method_18798().field_1350)
                            * 20.0;
                        if (var2) {
                            double var5 = id_11042(mc.field_1724.method_19538(), var1.method_19538());
                            double var7 = Math.hypot(var1.method_18798().field_1352, id_0495(var1).field_1350)
                                * 20.0;
                            if (var5 < 5.0
                                && var3 > var7 * 0.9) {
                                return;
                            }
                        } else if (var3 > 22.0) {
                            return;
                        }

                        this.id_11037();
                        id_4149(this.Cls_553);
                    }
                }
            }
        }
    }

    private void id_11037() {
        if (!id_11043()) {
            Cls_835();
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1761 != null) {
            int var1 = -1;

            for (int var2 = 0; var2 < (9); var2++) {
                class_1799 var3 = mc.field_1724.method_31548().method_5438(var2);
                if (!var3.method_7960() && var3.method_7909() == class_1802.field_8639) {
                    var1 = var2;
                    break;
                }
            }

            if (var1 != -1) {
                int var7 = mc.field_1724.method_31548().field_7545;
                mc.field_1724.method_31548().field_7545 = var1;
                id_11044(mc.field_1761, mc.field_1724, class_1268.field_5808);
                mc.field_1724.method_6104(class_1268.field_5808);
                mc.field_1724.method_31548().field_7545 = var7;
            }
        }
    }

    private static void id_10626(ElytraHelperModule var0) {
        var0.id_11037();
    }

    private static void Cls_835() {
        Cls_834.id_0022();
    }

    private static boolean id_7897(Cls_214 var0) {
        return var0.id_0179();
    }

    private static class_1269 id_11044(class_636 var0, class_1657 var1, class_1268 var2) {
        return var0.method_2919(var1, var2);
    }

    private static String Cls_775(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 772766585) + var2 ^ var5 * -1754083523) ^ id_5755) + Cls_148);
        }

        return new String(var4);
    }

    private static void id_11035(Cls_447 var0) {
        var0.id_0237();
    }

    private static boolean id_6689(long var0, int var2) {
        return class_3675.method_15987(var0, var2);
    }

    private static boolean id_11036(class_746 var0) {
        return var0.method_5799();
    }

    private static int id_8539(class_306 var0) {
        return var0.method_1444();
    }

    private static String[] id_7978(String var0) {
        return var0.split("\u0007\u001d", -1);
    }

    private static boolean id_11039(Cls_447 var0, long var1) {
        return var0.Cls_363(var1);
    }

    private static AuraModule id_11038() {
        return AuraModule.id_4217();
    }

    private static double id_11042(class_243 var0, class_243 var1) {
        return var0.method_1022(var1);
    }

    private static float id_11040(Cls_366 var0) {
        return var0.id_0175();
    }

    private static void id_5726(class_304 var0, boolean var1) {
        var0.method_23481(var1);
    }

    private static class_243 id_11041(class_746 var0) {
        return var0.method_18798();
    }

    private static boolean id_11043() {
        return Cls_834.id_0021();
    }

    private static boolean id_11033(Cls_214 var0) {
        return var0.id_0179();
    }

    private static void id_11034(class_746 var0) {
        var0.method_6043();
    }

    private static void id_11024(Cls_447 var0) {
        var0.id_0237();
    }

    private static void id_8328(class_304 var0, boolean var1) {
        var0.method_23481(var1);
    }

    private static boolean id_9495(class_1799 var0, class_1792 var1) {
        return var0.method_31574(var1);
    }

    private static void id_2667(ElytraHelperModule var0) {
        var0.id_11025();
    }

    private boolean id_7846() {
        return !this.id_11019.id_0179();
    }

    private static void id_4149(Cls_447 var0) {
        var0.id_0237();
    }

    private boolean id_5484() {
        return !this.id_3672.id_0179();
    }

    private static void id_7673(ElytraHelperModule var0, boolean var1) {
        var0.id_11032((boolean)var1);
    }

    private static class_243 id_0495(class_1309 var0) {
        return var0.method_18798();
    }
}
