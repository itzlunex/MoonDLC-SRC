package us.m0vy.moondlc.m0vyguard;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_1835;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_9362;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hitbox", category = ModuleCategory.id_2772, desc = "Expands targeting bounds with reach-safe aim correction")
public final class HitboxModule extends ModuleBase {
    private static HitboxModule id_3025;
    private final Cls_575 id_3026 = new Cls_575(this, "Target Scope");
    private final Cls_743 id_3027 = new Cls_743(this.id_3026, "Players").id_1416();
    private final Cls_743 id_3028 = new Cls_743(this.id_3026, "Creatures");
    private final Cls_743 id_3029 = new Cls_743(this.id_3026, "Any Living");
    private final Cls_214 id_2874 = new Cls_214(this, "Combat Item Check").id_0305(false);
    private final Cls_214 id_3030 = new Cls_214(this, "Protected Players Only", this::id_3031).id_0305(false);
    private final Cls_214 id_3032 = new Cls_214(this, "Remember Struck Target").id_0305(false);
    private final Cls_366 id_3033 = new Cls_366(this, "Target Memory", this::id_3034)
        .id_0154(1.0F)
        .id_0155(7.0F)
        .id_0156(0.5F)
        .id_0157(3.0F);
    private final Cls_214 id_3035 = new Cls_214(this, "Concealed Debug Box").id_0305(false);
    private final Cls_214 id_3036 = new Cls_214(this, "Suppress Extended Indicator").id_0305(true);
    private final Cls_214 id_3037 = new Cls_214(this, "Preset Expansion").id_0305(true);
    private final Cls_366 id_2007 = new Cls_366(this, "Preset Amount", this::id_3038)
        .id_0154(0.0F)
        .id_0155(0.9F)
        .id_0156(0.05F)
        .id_0157(0.4F);
    private final Cls_366 id_3039 = new Cls_366(this, "Adjustable Amount", this.id_3037::id_0179)
        .id_0154(0.0F)
        .id_0155(4.7F)
        .id_0156(0.05F)
        .id_0157(0.4F);
    private final Cls_366 id_2545 = new Cls_366(this, "Adjustment Floor", this.id_3037::id_0179)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_3040 = new Cls_366(this, "Adjustment Ceiling", this.id_3037::id_0179)
        .id_0154(0.5F)
        .id_0155(4.7F)
        .id_0156(0.1F)
        .id_0157(1.7F);
    private final Cls_366 id_3041 = new Cls_366(this, "Adjustment Increment", this.id_3037::id_0179)
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.05F)
        .id_0157(0.1F);
    private final Cls_214 id_3042 = new Cls_214(this, "Debug Box Transition").id_0305(true);
    private final Cls_366 id_0223 = new Cls_366(this, "Transition Responsiveness", this::id_0135)
        .id_0154(1.0F)
        .id_0155(15.0F)
        .id_0156(0.5F)
        .id_0157(6.0F);
    private final Cls_095 id_3043 = new Cls_095(this, "Grow Key");
    private final Cls_095 id_3044 = new Cls_095(this, "Shrink Key");
    private final Cls_095 id_3045 = new Cls_095(this, "Restore Key");
    private final Cls_214 id_3046 = new Cls_214(this, "Reset While Using").id_0305(true);
    private final Cls_214 id_3047 = new Cls_214(this, "Server Box Correction").id_0305(true);
    private final Cls_575 id_3048 = new Cls_575(this, "Correction Profile", this::id_3049);
    private final Cls_743 id_3050 = new Cls_743(this.id_3048, "Smooth Pull").id_1416();
    private final Cls_743 id_3051 = new Cls_743(this.id_3048, "Humanized Pull");
    private final Cls_366 id_3052 = new Cls_366(this, "Correction Scan Range", this::id_3053)
        .id_0154(3.0F)
        .id_0155(10.0F)
        .id_0156(0.5F)
        .id_0157(5.0F);
    private final Cls_366 id_3054 = new Cls_366(this, "Correction Pull", this::id_3055)
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_366 id_3056 = new Cls_366(this, "Correction Tracking", this::id_3057)
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_214 id_3058 = new Cls_214(this, "Server Reach Guard").id_0305(true);
    private final Cls_366 id_3059 = new Cls_366(this, "Accepted Server Reach", this::id_3060)
        .id_0154(1.0F)
        .id_0155(3.0F)
        .id_0156(0.01F)
        .id_0157(2.85F);
    private final Cls_214 id_3061 = new Cls_214(this, "Animate Rejected Hit", this::Cls_702).id_0305(true);
    private class_1309 id_3062;
    private long id_3063;
    private boolean id_3064;
    private float id_1156;
    private long id_3065;
    private boolean id_3066;
    private class_1309 id_3067;
    private long id_3068;
    private float id_3069;
    private float Cls_018;
    private boolean id_3070;
    private boolean Cls_161;
    private boolean id_3071;
    private boolean id_3072;
    private final Cls_255<Cls_024> id_3073 = this::id_3074;
    private final Cls_255<Cls_055> id_3075 = this::NoWebModule;
    private static final int id_3076 = 1174262794;
    private static final int id_3077 = -1455799186;

    public HitboxModule() {
        id_3025 = this;
    }

    @Override
    public void nt() {
        this.id_3079();
        this.id_3080();
        this.id_3081();
        id_3082(this);
        Cls_021(this);
    }

    @Override
    public void nc() {
        if (id_3083()) {
            throw null;
        }

        id_3084(this);
        id_3085(this);
        this.id_3081();
        this.id_3086();
        this.id_3064 = false;
    }

    private boolean id_3087(class_1309 var1) {
        if (this.id_3088(var1) && (!this.id_2874.id_0179() || this.id_3089())) {
            return this.id_3032.id_0179() && var1 != this.id_3062 ? false : !(var1 instanceof class_1657 var2 && this.id_3030.id_0179() && !this.id_3090(var2));
        } else {
            return false;
        }
    }

    private void id_3091() {
        boolean var1 = false;
        boolean var2 = false;
        boolean var3 = false;
        float var4 = 0.0F;
        float var5 = 0.0F;

        var1 = this.id_3092(this.id_3043);
        var2 = this.id_3092(this.id_3044);
        var3 = this.id_3092(this.id_3045);
        if (!this.id_3037.id_0179()) {
            var4 = Math.min(this.id_2545.id_0175(), this.id_3040.id_0175());
            var5 = Math.max(this.id_2545.id_0175(), this.id_3040.id_0175());
            if (var1) {
                if (!this.Cls_161) {
                    this.id_3039.id_2628(Math.min(var5, this.id_3039.id_0175() + this.id_3041.id_0175()));
                }
            }

            if (var2) {
                if (!this.id_3071) {
                    this.id_3039.id_2628(Math.max(var4, this.id_3039.id_0175() - this.id_3041.id_0175()));
                }
            }

            if (var3) {
                if (!this.id_3072) {
                    this.id_3039.id_2628(0.4F);
                }
            }
        }

        this.Cls_161 = var1;
        this.id_3071 = var2;
        this.id_3072 = var3;
    }

    private boolean id_3031() {
        return this.id_3028.id_0328();
    }

    private boolean id_3038() {
        return !this.id_3037.id_0179();
    }

    private boolean id_3034() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_3032.id_0179();
        }
    }

    private static boolean id_3095(HitboxModule var0, class_1309 var1) {
        return var0.id_3087(var1);
    }

    public float id_3096(class_1297 var1) {
        return id_3098(this) && !this.id_3064 && var1 instanceof class_1309 var2 && this.id_3087(var2) ? this.id_3099() : 0.0F;
    }

    public static HitboxModule id_3100() {
        return id_3025;
    }

    private static boolean id_3101(HitboxModule var0, class_1309 var1) {
        return var0.id_3102(var1);
    }

    private static void id_3082(HitboxModule var0) {
        var0.id_3086();
    }

    private boolean id_0135() {
        return !this.id_3042.id_0179();
    }

    private boolean id_3060() {
        return !this.id_3058.id_0179();
    }

    private boolean id_3057() {
        return !this.id_3047.id_0179();
    }

    private boolean id_3053() {
        return !this.id_3047.id_0179();
    }

    private boolean id_3049() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_3047.id_0179();
    }

    private boolean id_3055() {
        return !this.id_3047.id_0179();
    }

    private void NoWebModule(Cls_055 var1) {
        this.id_3103();
    }

    public void id_3104(class_1297 var1) {
        if (id_3105()) {
            throw null;
        }

        if (Cls_680(this) && this.id_3032.id_0179() && var1 instanceof class_1309 var2 && this.id_3088(var2)) {
            this.id_3062 = var2;
            this.id_3063 = System.currentTimeMillis() + Math.round(id_3106(this.id_3033) * 1000.0F);
        }
    }

    private boolean Cls_702() {
        return !this.id_3058.id_0179() && !this.id_3047.id_0179();
    }

    public class_238 id_3107(class_1297 var1, class_238 var2, float var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var2 != null && this.id_0007() && !this.id_3035.id_0179() && var1 instanceof class_1309 var4 && id_3108(this, var4)) {
            if (!this.id_3066) {
                this.id_3066 = true;
                this.id_1156 = 0.0F;
                this.id_3065 = System.nanoTime();
            }

            float var5 = this.id_3064 ? 0.0F : id_3109(this);
            this.id_3110(var5);
            return this.id_1156 <= 1.0E-4F ? var2 : id_3111(var2, this.id_1156);
        } else {
            return var2;
        }
    }

    private void id_3074(Cls_024 var1) {
        if (mc.field_1724 != null) {
            if (mc.field_1687 != null) {
                this.id_3112();
                this.id_3113();
                this.id_1760();
                this.id_3091();
                return;
            }
        }

        this.id_3079();
        this.id_3080();
        this.id_3081();
        this.id_3086();
        this.id_3064 = false;
    }

    public boolean id_3114(class_1297 var1) {
        if (!this.id_0007() || !(mc.field_1724 != null && var1 instanceof class_1309 var2) || this.id_3096(var2) <= 0.0F) {
            return false;
        } else if (this.id_3058.id_0179() && id_3115(id_3116(mc.field_1724), id_3117(var2)) > id_3118(this.id_3059.id_0175())) {
            return true;
        } else {
            return this.id_3047.id_0179() && id_3101(this, var2)
                ? this.id_3067 != var2 || !this.id_3070 || !this.id_3119(var2.method_5829(), mc.field_1724.method_33571(), id_3120(this.id_3069, this.Cls_018), this.id_3052.id_0175())
                : false;
        }
    }

    private void id_1760() {
        boolean var1 = mc.method_1561().method_3958();
        if (var1 && !this.id_3066) {
            this.id_1156 = 0.0F;
            this.id_3065 = System.nanoTime();
        } else if (!var1) {
            this.id_1156 = 0.0F;
            this.id_3065 = 0L;
        }

        this.id_3066 = var1;
    }

    private void id_3110(float var1) {
        if (!this.id_3042.id_0179()) {
            this.id_1156 = var1;
            this.id_3065 = System.nanoTime();
        } else {
            long var2 = System.nanoTime();
            if (this.id_3065 == 0L) {
                this.id_3065 = var2;
                this.id_1156 = 0.0F;
            } else {
                double var4 = Math.min(0.1, (var2 - this.id_3065) / 1.0E9);
                if (!(var4 < 0.001)) {
                    this.id_3065 = var2;
                    float var6 = 1.0F - (float)Math.exp(-this.id_0223.id_0175() * var4);
                    this.id_1156 = this.id_1156 + (var1 - this.id_1156) * var6;
                    if (Math.abs(var1 - this.id_1156) < 1.0E-4F) {
                        this.id_1156 = var1;
                    }
                }
            }
        }
    }

    public void id_3121() {
        if (this.id_3061.id_0179()) {
            if (mc.field_1724 != null) {
                id_3122(mc.field_1724, class_1268.field_5808);
                Cls_514(mc.field_1724);
            }
        }
    }

    private void id_3103() {
        if (!this.id_3047.id_0179() || this.id_3064 || mc.field_1724 == null || mc.field_1687 == null) {
            this.id_3080();
        } else if (Cls_187.id_3123 != null) {
            this.id_3080();
        } else {
            class_1309 var1 = this.id_3124();
            if (var1 == null) {
                this.id_3080();
            } else {
                long var2 = System.currentTimeMillis();
                if (var1 != this.id_3067) {
                    this.id_3067 = var1;
                    this.id_3068 = var2;
                    this.id_3069 = mc.field_1724.method_36454();
                    this.Cls_018 = mc.field_1724.method_36455();
                    this.id_3070 = true;
                }

                class_243 var4 = this.id_3125(var1);
                float[] var5 = this.id_3126(var4);
                float var6 = class_3532.method_15393(var5[0] - this.id_3069);
                float var7 = var5[1] - this.Cls_018;
                double var8 = Math.hypot(var6, var7);
                float var10 = var8 > 2.0 ? this.id_3054.id_0175() : this.id_3056.id_0175();
                double var11 = class_3532.method_15363(var10, 0.05F, 1.0F);
                if (this.id_3051.id_0328()) {
                    double var13 = class_3532.method_15350((var2 - this.id_3068) / 200.0, 0.0, 1.0);
                    double var15 = var13 * var13 * (3.0 - 2.0 * var13);
                    double var17 = class_3532.method_15350(var8 / 15.0, 0.15, 1.0);
                    var11 = class_3532.method_15350(var10 * var15 * var17 * ThreadLocalRandom.current().nextDouble(0.9, 1.1), 0.01, 1.0);
                }

                float var19 = Math.max(Cls_009.id_0282(), 1.0E-4F);
                float var14 = WorldParticlesModule((float)(var6 * var11), var19);
                float var20 = WorldParticlesModule((float)(var7 * var11), var19);
                if (var14 == 0.0F && Math.abs(var6) > var19) {
                    var14 = Math.copySign(var19, var6);
                }

                if (var20 == 0.0F && Math.abs(var7) > var19) {
                    var20 = Math.copySign(var19, var7);
                }

                this.id_3069 = this.id_3069 + Math.copySign(Math.min(Math.abs(var14), Math.abs(var6)), var6);
                this.Cls_018 = class_3532.method_15363(this.Cls_018 + Math.copySign(Math.min(Math.abs(var20), Math.abs(var7)), var7), -90.0F, 90.0F);
                Cls_187.id_0613(this.id_3069, this.Cls_018);
            }
        }
    }

    private void id_3113() {
        if (mc.field_1724 != null && mc.field_1690 != null) {
            this.id_3064 = this.id_3046.id_0179() && (mc.field_1724.method_6115() || mc.field_1690.field_1904 != null && mc.field_1690.field_1904.method_1434());
            if (this.id_3064) {
                this.id_3080();
            }
        } else {
            this.id_3064 = false;
        }
    }

    private float[] id_3126(class_243 var1) {
        class_243 var2 = mc.field_1724.method_33571();
        double var3 = var1.field_1352 - var2.field_1352;
        double var5 = var1.field_1351 - var2.field_1351;
        double var7 = var1.field_1350 - var2.field_1350;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        return new float[]{(float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var5, var9)))};
    }

    private class_1309 id_3124() {
        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = mc.field_1724.method_5828(1.0F);
        double var3 = this.id_3052.id_0175();
        class_1309 var5 = null;
        double var6 = var3 * var3;

        for (class_1297 var9 : mc.field_1687.method_18112()) {
            if (var9 instanceof class_1309 var10 && id_3095(this, var10)) {
                float var11 = id_3127(this, var10);
                if (!(var11 <= 0.0F)) {
                    class_238 var12 = Cls_074(var10);
                    if (!id_3128(this, var12, var1, var2, var3) && this.id_3119(id_3129(var12, var11), var1, var2, var3)) {
                        double var13 = mc.field_1724.method_5858(var10);
                        if (var13 < var6) {
                            var6 = var13;
                            var5 = var10;
                        }
                    }
                }
            }
        }

        return var5;
    }

    private class_243 id_3125(class_1309 var1) {
        class_238 var2 = id_3130(var1);
        float var3 = this.id_3096(var1);
        class_243 var4 = id_3131(mc.field_1724);
        class_243 var5 = mc.field_1724.method_5828(1.0F);
        class_243 var6 = var4.method_1019(id_3132(var5, id_3133(this.id_3052)));
        class_243 var7 = id_1023(id_3134(var2, var3), var4, var6).orElse(var2.method_1005());
        double var8 = id_3135(
            0.2,
            Math.min(var2.method_17939(), var2.method_17941()) * 0.25
        );
        class_243 var10 = var7.method_1019(var1.method_18798().method_1021(0.1));
        return new class_243(
            class_3532.method_15350(var10.field_1352, var2.field_1323 + var8, var2.field_1320 - var8),
            class_3532.method_15350(
                var10.field_1351,
                var2.field_1322 + 0.05,
                var2.field_1325 - 0.05
            ),
            class_3532.method_15350(var10.field_1350, var2.field_1321 + var8, var2.field_1324 - var8)
        );
    }

    private boolean id_3102(class_1309 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            float var2 = this.id_3096(var1);
            if (!(var2 <= 0.0F) && mc.field_1724 != null) {
                class_243 var3 = mc.field_1724.method_33571();
                class_243 var4 = mc.field_1724.method_5828(1.0F);
                double var5 = this.id_3052.id_0175();
                class_238 var7 = var1.method_5829();
                return !this.id_3119(var7, var3, var4, var5) && this.id_3119(id_3111(var7, var2), var3, var4, var5);
            } else {
                return false;
            }
        }
    }

    private boolean id_3088(class_1309 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && var1 != mc.field_1724 && var1.method_5805() && !var1.method_31481()) {
            if (var1 instanceof class_1657 var2
                && (var2.method_7325() || AntiBotModule.id_3137(var2) || Moondlc.getInstance().getFriendManager().id_0177(var2.method_7334().getName()))) {
                return false;
            } else if (this.id_3029.id_0328()) {
                return true;
            } else {
                return this.id_3027.id_0328() ? var1 instanceof class_1657 : this.id_3028.id_0328() && var1 instanceof class_1308;
            }
        } else {
            return false;
        }
    }

    private boolean id_3090(class_1657 var1) {
        int var2 = 0;
        boolean var3 = false;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 >= var1.method_31548().field_7548.size()) {
                var3 = false;
            } else {
                if (((class_1799)var1.method_31548().field_7548.get(var2)).method_7960()) {
                    var2++;
                    continue loop1;
                }

                var3 = true;
            }

            return var3;
        }
    }

    private boolean id_3138(class_1799 var1) {
        return !var1.method_7960()
            && (
                var1.method_7909() instanceof class_1829
                    || var1.method_7909() instanceof class_1743
                    || var1.method_7909() instanceof class_1835
                    || var1.method_7909() instanceof class_9362
            );
    }

    private boolean id_3089() {
        return this.id_3138(mc.field_1724.method_6047()) || this.id_3138(mc.field_1724.method_6079());
    }

    private float id_3099() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return Math.max(0.0F, this.id_3037.id_0179() ? this.id_2007.id_0175() : this.id_3039.id_0175());
        }
    }

    private void id_3112() {
        if (!this.id_3032.id_0179()) {
            this.id_3079();
        } else {
            if (this.id_3062 != null && (!this.id_3062.method_5805() || this.id_3062.method_31481() || System.currentTimeMillis() >= this.id_3063)) {
                this.id_3079();
            }
        }
    }

    private boolean id_3119(class_238 var1, class_243 var2, class_243 var3, double var4) {
        return var1.method_1006(var2) || var1.method_992(var2, var2.method_1019(var3.method_1021(var4))).isPresent();
    }

    private static class_238 id_3111(class_238 var0, double var1) {
        return new class_238(var0.field_1323 - var1, var0.field_1322, var0.field_1321 - var1, var0.field_1320 + var1, var0.field_1325, var0.field_1324 + var1);
    }

    private static class_243 id_3139(float var0, float var1) {
        float var2 = var1 * 0.017453292F;
        float var3 = -var0 * 0.017453292F;
        float var4 = class_3532.method_15362(var2);
        return new class_243(class_3532.method_15374(var3) * var4, -class_3532.method_15374(var2), class_3532.method_15362(var3) * var4);
    }

    private void id_3086() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_161 = false;
        this.id_3071 = false;
        this.id_3072 = false;
    }

    private boolean id_3092(Cls_095 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.id_1934() != -1 && Cls_119.id_0080(var1.id_1934()) && mc.field_1755 == null;
        }
    }

    private void id_3080() {
        this.id_3067 = null;
        this.id_3068 = 0L;
        this.id_3069 = 0.0F;
        this.Cls_018 = 0.0F;
        this.id_3070 = false;
    }

    private static double id_3115(class_243 var0, class_238 var1) {
        double var2 = var0.field_1352 - class_3532.method_15350(var0.field_1352, var1.field_1323, var1.field_1320);
        double var4 = var0.field_1351 - class_3532.method_15350(var0.field_1351, var1.field_1322, var1.field_1325);
        double var6 = var0.field_1350 - class_3532.method_15350(var0.field_1350, var1.field_1321, var1.field_1324);
        return var2 * var2 + var4 * var4 + var6 * var6;
    }

    private static float WorldParticlesModule(float var0, float var1) {
        return Math.round(var0 / var1) * var1;
    }

    private void id_3079() {
        this.id_3062 = null;
        this.id_3063 = 0L;
    }

    private void id_3081() {
        this.id_1156 = 0.0F;
        this.id_3065 = 0L;
        this.id_3066 = false;
    }

    private static boolean id_3098(HitboxModule var0) {
        return var0.id_0007();
    }

    private static class_243 id_3116(class_746 var0) {
        return var0.method_33571();
    }

    private static void id_3084(HitboxModule var0) {
        var0.id_3079();
    }

    private static String id_3140(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1063210387) + id_3076 ^ Integer.reverse(var2 + var5 * -712361471), 5) - id_3077);
        }

        return new String(var4);
    }

    private static float id_3106(Cls_366 var0) {
        return var0.id_0175();
    }

    private static class_243 id_3120(float var0, float var1) {
        return id_3139(var0, var1);
    }

    private static void Cls_021(HitboxModule var0) {
        var0.id_3113();
    }

    private static void id_3085(HitboxModule var0) {
        var0.id_3080();
    }

    private static boolean id_3108(HitboxModule var0, class_1309 var1) {
        return var0.id_3087(var1);
    }

    private static boolean id_3105() {
        return Cls_834.id_0025();
    }

    private static float id_3118(float var0) {
        return class_3532.method_27285(var0);
    }

    private static float id_3109(HitboxModule var0) {
        return var0.id_3099();
    }

    private static class_238 id_3117(class_1309 var0) {
        return var0.method_5829();
    }

    private static void id_3122(class_746 var0, class_1268 var1) {
        var0.method_6104(var1);
    }

    private static boolean id_3083() {
        return Cls_834.id_0025();
    }

    private static boolean Cls_680(HitboxModule var0) {
        return var0.id_0007();
    }

    private static String[] id_3094(String var0) {
        return var0.split("\u0006\u0018", -1);
    }

    private static double id_3135(double var0, double var2) {
        return Math.min(var0, var2);
    }

    private static class_238 Cls_074(class_1309 var0) {
        return var0.method_5829();
    }

    private static class_238 id_3134(class_238 var0, double var1) {
        return id_3111(var0, var1);
    }

    private static class_243 id_3132(class_243 var0, double var1) {
        return var0.method_1021(var1);
    }

    private static float id_3133(Cls_366 var0) {
        return var0.id_0175();
    }

    private static class_243 id_3131(class_746 var0) {
        return var0.method_33571();
    }

    private static float id_3127(HitboxModule var0, class_1297 var1) {
        return var0.id_3096(var1);
    }

    private static class_238 id_3129(class_238 var0, double var1) {
        return id_3111(var0, var1);
    }

    private static void Cls_514(class_746 var0) {
        var0.method_7350();
    }

    private static Optional<class_243> id_1023(class_238 var0, class_243 var1, class_243 var2) {
        return var0.method_992(var1, var2);
    }

    private static class_238 id_3130(class_1309 var0) {
        return var0.method_5829();
    }

    private static boolean Cls_391(HitboxModule var0) {
        return var0.id_0007();
    }

    private static boolean id_3128(HitboxModule var0, class_238 var1, class_243 var2, class_243 var3, double var4) {
        return var0.id_3119(var1, var2, var3, var4);
    }

    public boolean id_2800() {
        return Cls_391(this) && this.id_3036.id_0179() && mc.field_1692 instanceof class_1309 var1 && this.id_3087(var1) && this.id_3102(var1);
    }
}
