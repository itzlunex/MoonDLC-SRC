package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1268;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2848;
import net.minecraft.class_286;
import net.minecraft.class_2868;
import net.minecraft.class_287;
import net.minecraft.class_2885;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_636;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import net.minecraft.class_7827;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2848.class_2849;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public abstract class Cls_178 extends ModuleBase {
    public final Cls_575 id_3390 = new Cls_575(this, "Timing");
    public final Cls_743 id_3391 = new Cls_743(this.id_3390, "Vanilla");
    public final Cls_743 id_3392 = new Cls_743(this.id_3390, "Instant");
    public final Cls_366 id_3393 = new Cls_366(this, "Blocks Per Action")
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(4.0F);
    public final Cls_366 id_0914 = new Cls_366(this, "Delay Per Action", this::Cls_646).id_0154(0.0F).id_0155(20.0F).id_0156(1.0F).id_0157(0.0F);
    public final Cls_214 id_3394 = new Cls_214(this, "Client Look").id_0305(true);
    public final Cls_575 id_0036 = new Cls_575(this, "Rotation Mode");
    public final Cls_743 id_3395 = new Cls_743(this.id_0036, "Grim Silent");
    public final Cls_743 id_3396 = new Cls_743(this.id_0036, "Packet");
    public final Cls_743 id_1501 = new Cls_743(this.id_0036, "Custom");
    public final Cls_743 id_3397 = new Cls_743(this.id_0036, "None");
    public final Cls_575 id_3398 = new Cls_575(this, "Custom Rotation Style", this::id_3399);
    public final Cls_743 id_1125 = new Cls_743(this.id_3398, "Silent");
    public final Cls_743 Cls_518 = new Cls_743(this.id_3398, "Packet");
    public final Cls_575 Cls_163 = new Cls_575(this, "Custom Move Correction", this::id_3400);
    public final Cls_743 Cls_815 = new Cls_743(this.Cls_163, "Silent");
    public final Cls_743 id_3401 = new Cls_743(this.Cls_163, "Direct");
    public final Cls_743 id_3402 = new Cls_743(this.Cls_163, "None");
    public final Cls_366 Cls_528 = new Cls_366(this, "Custom Yaw Speed", this::id_3403)
        .id_0154(1.0F)
        .id_0155(180.0F)
        .id_0156(1.0F)
        .id_0157(180.0F);
    public final Cls_366 id_3404 = new Cls_366(this, "Custom Pitch Speed", this::id_3405)
        .id_0154(1.0F)
        .id_0155(180.0F)
        .id_0156(1.0F)
        .id_0157(180.0F);
    public final Cls_366 id_3406 = new Cls_366(this, "Custom Yaw Random", this::id_3407)
        .id_0154(0.0F)
        .id_0155(20.0F)
        .id_0156(0.1F)
        .id_0157(0.0F);
    public final Cls_366 id_0497 = new Cls_366(this, "Custom Pitch Random", this::id_3408)
        .id_0154(0.0F)
        .id_0155(20.0F)
        .id_0156(0.1F)
        .id_0157(0.0F);
    public final Cls_575 id_3409 = new Cls_575(this, "Custom Jitter Mode", this::id_3410);
    public final Cls_743 id_0431 = new Cls_743(this.id_3409, "None");
    public final Cls_743 id_3411 = new Cls_743(this.id_3409, "Random");
    public final Cls_743 id_3412 = new Cls_743(this.id_3409, "Sine Wave");
    public final Cls_743 id_3413 = new Cls_743(this.id_3409, "Noise");
    public final Cls_366 id_2538 = new Cls_366(this, "Custom Jitter Freq", this::Cls_631)
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    public final Cls_366 Cls_635 = new Cls_366(this, "Custom Smoothness", this::id_3414)
        .id_0154(0.05F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_3415 = new Cls_366(this, "Custom Acceleration", this::id_0447)
        .id_0154(0.05F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_1905 = new Cls_366(this, "Custom Return Speed", this::id_3416)
        .id_0154(1.0F)
        .id_0155(180.0F)
        .id_0156(1.0F)
        .id_0157(180.0F);
    public final Cls_366 ElytraMotionModule = new Cls_366(this, "Custom Min Pitch", this::id_3417)
        .id_0154(-90.0F)
        .id_0155(90.0F)
        .id_0156(1.0F)
        .id_0157(-90.0F);
    public final Cls_366 id_3418 = new Cls_366(this, "Custom Max Pitch", this::id_3419)
        .id_0154(-90.0F)
        .id_0155(90.0F)
        .id_0156(1.0F)
        .id_0157(90.0F);
    public final Cls_575 id_3420 = new Cls_575(this, "Place Mode");
    public final Cls_743 id_3421 = new Cls_743(this.id_3420, "Packet");
    public final Cls_743 id_3422 = new Cls_743(this.id_3420, "Normal");
    public final Cls_575 id_0302 = new Cls_575(this, "Interact Mode");
    public final Cls_743 id_3423 = new Cls_743(this.id_0302, "Grim");
    public final Cls_743 id_3424 = new Cls_743(this.id_0302, "Strict");
    public final Cls_743 id_3425 = new Cls_743(this.id_0302, "Vanilla");
    public final Cls_743 id_3426 = new Cls_743(this.id_0302, "Airplace");
    public final Cls_575 id_3427 = new Cls_575(this, "Switch Mode");
    public final Cls_743 id_3428 = new Cls_743(this.id_3427, "Silent");
    public final Cls_743 id_3429 = new Cls_743(this.id_3427, "Normal");
    public final Cls_743 id_2321 = new Cls_743(this.id_3427, "Alternative");
    public final Cls_743 id_3430 = new Cls_743(this.id_3427, "None");
    public final Cls_366 id_3431 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(4.1F);
    public final Cls_366 id_3432 = new Cls_366(this, "Wall Range")
        .id_0154(1.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(4.2F);
    public final Cls_214 id_3433 = new Cls_214(this, "Through Walls").id_0305(true);
    public final Cls_214 id_3434 = new Cls_214(this, "Alternative Block").id_0305(false);
    public final Cls_350 id_3435 = new Cls_350(this, "Alternative Blocks", this::Cls_788).id_3436(class_2246.field_10161);
    public final Cls_019 id_3437 = new Cls_019(this, "Pause");
    public final Cls_658 id_3438 = new Cls_658(this.id_3437, "Mining").id_0577();
    public final Cls_658 id_1842 = new Cls_658(this.id_3437, "Eating").id_0577();
    public final Cls_658 id_3439 = new Cls_658(this.id_3437, "Inventory").id_0577();
    public final Cls_658 id_3440 = new Cls_658(this.id_3437, "On Flag").id_0577();
    public final Cls_575 id_3441 = new Cls_575(this, "Render Mode");
    public final Cls_743 id_2234 = new Cls_743(this.id_3441, "Both");
    public final Cls_743 id_3442 = new Cls_743(this.id_3441, "Outline");
    public final Cls_743 id_3443 = new Cls_743(this.id_3441, "Fill");
    public final Cls_743 id_3444 = new Cls_743(this.id_3441, "None");
    public final Cls_575 id_3445 = new Cls_575(this, "Render Animation");
    public final Cls_743 id_3446 = new Cls_743(this.id_3445, "Fade");
    public final Cls_743 id_3447 = new Cls_743(this.id_3445, "Slide");
    public final Cls_743 id_3448 = new Cls_743(this.id_3445, "None");
    public final Cls_214 id_3449 = new Cls_214(this, "Sync Colors").id_0305(false);
    public final Cls_208 id_3450 = new Cls_208(this, "Fill Color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    public final Cls_208 id_3451 = new Cls_208(this, "Outline Color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    protected long id_3452 = 0L;
    protected final List<Cls_354> id_3453 = new CopyOnWriteArrayList<>();
    protected float id_3454 = 0.0F;
    protected float id_0449 = 0.0F;
    public static int id_3455;
    private final Cls_255<Cls_257> id_3456 = Cls_178::id_3457;
    protected int id_3458 = 0;
    protected long id_3459 = 0L;
    protected boolean id_0511 = false;
    private final Cls_255<Cls_261> id_1684 = this::id_3460;
    private final Cls_255<Cls_657> id_3461 = this::id_3462;
    private static final int id_3463 = -1229128525;
    private static final int id_3464 = 233879412;

    @Override
    public void nt() {
        this.id_3458 = 0;
        this.id_0511 = false;
        this.id_3452 = 0L;
        this.id_3454 = 0.0F;
        this.id_0449 = 0.0F;
        super.nt();
    }

    @Override
    public void nc() {
        id_3192();
        this.id_3458 = 0;
        this.id_0511 = false;
        this.id_3454 = 0.0F;
        this.id_0449 = 0.0F;
        super.nc();
    }

    private void id_2772(
        class_287 var1,
        Matrix4f var2,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        double var15,
        double var17,
        double var19,
        double var21,
        double var23,
        double var25,
        Cls_349 var27
    ) {
        int var28 = (int)var27.id_0349();
        int var29 = (int)var27.id_0325();
        int var30 = (int)var27.id_0352();
        int var31 = (int)id_3468(var27);
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var9, (float)var11, (float)var13).method_1336(var28, var29, var30, var31);
        id_2348(var1, var2, (float)var15, (float)var17, (float)var19).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var21, (float)var23, (float)var25).method_1336(var28, var29, var30, var31);
    }

    private boolean id_3399() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom");
        }
    }

    public static void id_3192() {
        class_310 var0 = id_3471();
        if (var0.field_1724 != null && var0.field_1761 != null) {
            if (id_3455 != -1) {
                int var1 = id_3455;
                id_3455 = -1;
                id_3472(var1);
            }
        }
    }

    private boolean id_3400() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3403() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3408() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean Cls_631() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom") || this.id_3409.id_1907("None") || this.id_3409.id_1907("Random");
        }
    }

    private boolean id_3410() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom");
        }
    }

    private boolean id_3405() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3407() {
        int var6 = !this.id_0036.id_1907("Custom") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 46028;
        }

        return var6 != 0;
    }

    private boolean id_3416() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3417() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom");
        }
    }

    private boolean id_3414() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_0447() {
        int var5 = !this.id_0036.id_1907("Custom") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 30515;
        }

        return var5 != 0;
    }

    private boolean id_3419() {
        return !this.id_0036.id_1907("Custom");
    }

    private boolean Cls_788() {
        return !this.id_3434.id_0179();
    }

    private static boolean Cls_362(class_1309 var0) {
        int var5 = !var0.method_7325() && var0.method_5805() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 49515;
        }

        return var5 != 0;
    }

    private class_1511 id_3473(class_2338 var1) {
        class_310 var2 = class_310.method_1551();
        if (var2.field_1687 == null) {
            return null;
        }

        class_238 var3 = new class_238(var1);
        List var4 = var2.field_1687.method_8390(class_1511.class, var3, Cls_178::id_3474);
        return var4.isEmpty() ? null : (class_1511)var4.get(0);
    }

    protected boolean id_3475(class_2338 var1) {
        class_310 var2 = class_310.method_1551();
        if (var2.field_1687 == null) {
            int var10 = 0;
            if (Cls_834.id_0661() == 0) {
                var10 = 0 ^ 28979;
            }

            return var10 != 0;
        } else {
            class_238 var3 = new class_238(var1);
            List var4 = var2.field_1687.method_8390(class_1309.class, var3, Cls_178::Cls_362);
            return !var4.isEmpty();
        }
    }

    private static boolean id_3474(class_1511 var0) {
        return true;
    }

    private void id_3460(Cls_261 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 != null) {
            String var3 = null;
            if (var1.id_1704() instanceof class_7439 var4) {
                var3 = var4.comp_763().getString();
            } else if (var1.id_1704() instanceof class_7827 var5) {
                var3 = var5.comp_1097().getString();
            }

            if (var3 != null) {
                String var10 = var3.toLowerCase(Locale.ROOT);
                String var11 = var2.field_1724.method_5477().getString().toLowerCase(Locale.ROOT);
                if (var10.contains(var11) && (var10.contains("failed") || var10.contains("flagged")) && this.id_3440.id_0525()) {
                    long var13 = System.currentTimeMillis();
                    if (var13 - this.id_3459 > (10000L)) {
                        this.id_3458 = 0;
                    }

                    this.id_3458++;
                    this.id_3459 = var13;
                    Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_3476, "Flag detected! (" + this.id_3458 + "/3)");
                    if (this.id_3458 >= 3) {
                        this.id_0511 = true;
                        Moondlc.getInstance()
                            .getNotificationManager()
                            .id_1397(Cls_754.id_0120, "Pausing placement for 5 seconds due to repeated flags!");
                    }
                }
            }
        }
    }

    private void id_3462(Cls_657 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1687 != null && !this.id_3441.id_1907("None")) {
            long var3 = System.currentTimeMillis();
            long var5 = 500L;
            this.id_3453.removeIf(x -> Cls_178.id_3477(var3, var5, x));
            class_4587 var7 = var1.id_0335();
            class_243 var8 = var2.field_1773.method_19418().method_19326();
            Matrix4f var9 = var7.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.setShader(class_10142.field_53876);

            for (Cls_354 var11 : this.id_3453) {
                double var12 = var3 - var11.id_1982;
                double var14 = var12 / var5;
                float var16 = var11.id_3478 && this.id_3446.id_0328() ? (float)(1.0 - var14) : 1.0F;
                class_238 var17 = new class_238(var11.id_3479);
                if (var11.id_3478 && this.id_3447.id_0328()) {
                    double var18 = 0.5 * var14;
                    var17 = var17.method_1002(var18, var18, var18);
                }

                class_238 var24 = var17.method_989(-var8.field_1352, -var8.field_1351, -var8.field_1350);
                Cls_349 var19 = var11.id_3480;
                Cls_349 var20 = var11.id_3481;
                if (var16 < 1.0F) {
                    var19 = var19.id_0249(var19.id_0326() * var16);
                    var20 = var20.id_0249(var20.id_0326() * var16);
                }

                if (var19.id_0326() > 0.0F) {
                    class_287 var21 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1321,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1321,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1324,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1321,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1321,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1324,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1324,
                        var19
                    );
                    class_286.method_43433(var21.method_60800());
                }

                if (var20.id_0326() > 0.0F) {
                    RenderSystem.lineWidth(1.5F);
                    class_287 var25 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1322, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1322, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1324, var24.field_1323, var24.field_1322, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1324, var24.field_1323, var24.field_1322, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1325, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1325, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1325, var24.field_1324, var24.field_1323, var24.field_1325, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1325, var24.field_1324, var24.field_1323, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1321, var24.field_1323, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1324, var24.field_1323, var24.field_1325, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1324, var24.field_1320, var24.field_1325, var24.field_1324, var20);
                    class_286.method_43433(var25.method_60800());
                    RenderSystem.lineWidth(1.0F);
                }
            }

            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            this.id_3453.clear();
        }
    }

    private static void id_3457(Cls_257 var0) {
        id_3192();
    }

    protected boolean id_3483() {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null && var1.field_1687 != null) {
            if (this.id_3440.id_0525() && this.id_0511) {
                if (System.currentTimeMillis() - this.id_3459 <= 5000L) {
                    return true;
                }

                this.id_0511 = false;
                this.id_3458 = 0;
                Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, "Resuming placement after flag cooldown.");
            }

            if (this.id_3439.id_0525() && var1.field_1755 != null) {
                return true;
            } else {
                return this.id_1842.id_0525() && Cls_766.id_2260() ? true : this.id_3438.id_0525() && var1.field_1761 != null && var1.field_1761.method_2923();
            }
        } else {
            return true;
        }
    }

    private void id_3484() {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null) {
            var1.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        var1.field_1724.method_23317(),
                        var1.field_1724.method_23318(),
                        id_3485(var1.field_1724),
                        id_3486(var1.field_1724),
                        var1.field_1724.method_36455(),
                        var1.field_1724.method_24828(),
                        var1.field_1724.field_5976
                    )
                );
        }
    }

    protected boolean id_3487(List var1, List var2, boolean var3) {
        class_310 var4 = class_310.method_1551();
        if (var4.field_1724 == null || var4.field_1687 == null) {
            return false;
        }

        if (!var1.isEmpty() && !var2.isEmpty() && !this.id_3483()) {
            long var5 = var4.field_1687.method_8510();
            if (var5 < this.id_3452) {
                this.id_3452 = 0L;
            }

            if (this.id_3390.id_1907("Vanilla") && (float)(var5 - this.id_3452) < this.id_0914.id_0175()) {
                return false;
            }

            int var7 = var4.field_1724.method_31548().field_7545;
            int var8 = var7;
            int var9 = 0;
            boolean var10 = false;
            ArrayList<class_2338> var11 = new ArrayList<class_2338>(var1);
            ArrayList var12 = new ArrayList();

            boolean var13;
            do {
                var13 = false;
                ArrayList var14 = new ArrayList();

                for (class_2338 var16 : var11) {
                    if (var9 >= this.id_3393.id_0175() || var3 && this.id_0036.id_1907("Grim Silent") && !this.id_3390.id_1907("Instant") && var9 >= 1) {
                        break;
                    }

                    if (!var4.field_1687.method_8320(var16).method_45474()) {
                        var14.add(var16);
                    } else {
                        class_1511 var17 = this.id_3473(var16);
                        if (var17 != null) {
                            class_2824 var40 = class_2824.method_34206(var17, var4.field_1724.method_5715());
                            var4.field_1724.field_3944.method_52787(var40);
                            var4.field_1724.method_6104(class_1268.field_5808);
                        } else {
                            List var18 = var2;
                            if (this.id_3434.id_0179() && !id_0306.id_3418(var16)) {
                                var18 = this.id_3435.id_3488();
                            }

                            int var19 = this.id_3489(var18);
                            if (var19 != -1) {
                                if (var8 != var19 && !this.id_3427.id_1907("None")) {
                                    if (this.id_3427.id_1907("Silent")) {
                                        id_3455 = var7;
                                        var10 = true;
                                    } else if (this.id_3427.id_1907("Normal")) {
                                    } else {
                                        this.id_3492(var19, var18);
                                        var10 = true;
                                    }

                                    var8 = var19;
                                }

                                Cls_130 var20 = this.id_2102();
                                id_3493 var21 = id_3493.id_2568;
                                id_2777 var22 = id_0306.id_3494(var16, var19, var20, var21, this.id_3431.id_0175(), this.id_3431.id_0175(), var12, this.id_3433.id_0179());
                                if (var22 != null) {
                                    if (var3) {
                                        if (this.id_0036.id_1907("Grim Silent")) {
                                            Cls_187.id_0613(var22.yaw(), var22.pitch());
                                            if (this.id_3394.id_0179()) {
                                                Cls_772 var23 = new Cls_772(var22.yaw(), var22.pitch());
                                                Moondlc.getInstance().getRotationHandler().id_3495(var23, Cls_299.id_3496, 180.0F, 180.0F, 180.0F, Cls_294.id_3497);
                                            }
                                        } else if (this.id_0036.id_1907("Packet")) {
                                            if (this.id_3394.id_0179()) {
                                                Cls_772 var41 = new Cls_772(var22.yaw(), var22.pitch());
                                                Moondlc.getInstance().getRotationHandler().id_3495(var41, Cls_299.id_3496, 180.0F, 180.0F, 180.0F, Cls_294.id_3497);
                                            }

                                            this.id_3498(var22.yaw(), var22.pitch());
                                        } else if (this.id_0036.id_1907("Custom")) {
                                            float var42 = var22.yaw();
                                            float var24 = var22.pitch();
                                            if (var4.field_1724 != null) {
                                                float var25 = var4.field_1724.method_36454();
                                                float var26 = var4.field_1724.method_36455();
                                                float var27 = id_0406.id_1475(var25, var42);
                                                float var28 = var24 - var26;
                                                float var29 = this.Cls_528.id_0175();
                                                float var30 = this.id_3404.id_0175();
                                                float var31 = this.id_3415.id_0175();
                                                this.id_3454 = Math.min(var29, this.id_3454 + var29 * var31);
                                                this.id_0449 = Math.min(var30, this.id_0449 + var30 * var31);
                                                if (Math.abs(var27) < 1.0F) {
                                                    this.id_3454 = 0.0F;
                                                }

                                                if (Math.abs(var28) < 1.0F) {
                                                    this.id_0449 = 0.0F;
                                                }

                                                float var32 = Math.max(-this.id_3454, Math.min(this.id_3454, var27));
                                                float var33 = Math.max(-this.id_0449, Math.min(this.id_0449, var28));
                                                float var34 = this.Cls_635.id_0175();
                                                var32 *= var34;
                                                var33 *= var34;
                                                float var35 = 0.0F;
                                                float var36 = 0.0F;
                                                float var37 = this.id_3406.id_0175();
                                                float var38 = this.id_0497.id_0175();
                                                if (this.id_3409.id_1907("Random")) {
                                                    if (var37 > 0.0F) {
                                                        var35 = (float)ThreadLocalRandom.current().nextDouble(-var37, var37);
                                                    }

                                                    if (var38 > 0.0F) {
                                                        var36 = (float)ThreadLocalRandom.current().nextDouble(-var38, var38);
                                                    }
                                                } else if (this.id_3409.id_1907("Sine Wave")) {
                                                    float var39 = (float)(System.currentTimeMillis() % 100000L) * 0.001F * this.id_2538.id_0175();
                                                    var35 = (float)Math.sin(var39) * var37;
                                                    var36 = (float)Math.cos(var39 * 1.2F) * var38;
                                                } else if (this.id_3409.id_1907("Noise")) {
                                                    float var54 = (float)(System.currentTimeMillis() % 100000L) * 0.001F * this.id_2538.id_0175();
                                                    var35 = (float)(Math.sin(var54) * Math.sin(var54 * 1.567F) + Math.cos(var54 * 0.345F)) * 0.5F * var37;
                                                    var36 = (float)(Math.cos(var54 * 0.987F) * Math.sin(var54 * 1.234F) + Math.sin(var54 * 0.456F))
                                                        * 0.5F
                                                        * var38;
                                                }

                                                var32 += var35;
                                                var33 += var36;
                                                var42 = var25 + var32;
                                                var24 = Math.max(this.ElytraMotionModule.id_0175(), Math.min(this.id_3418.id_0175(), var26 + var33));
                                            }

                                            Cls_299 var45 = Cls_299.id_3496;
                                            if (this.Cls_163.id_1907("Direct")) {
                                                var45 = Cls_299.id_3499;
                                            } else if (this.Cls_163.id_1907("None")) {
                                                var45 = Cls_299.id_2450;
                                            }

                                            if (this.id_3398.id_1907("Silent")) {
                                                Cls_187.id_0613(var42, var24);
                                                if (this.id_3394.id_0179()) {
                                                    Cls_772 var47 = new Cls_772(var42, var24);
                                                    Moondlc.getInstance()
                                                        .getRotationHandler()
                                                        .id_3495(var47, var45, this.Cls_528.id_0175(), this.id_3404.id_0175(), this.id_1905.id_0175(), Cls_294.id_3497);
                                                }
                                            } else if (this.id_3398.id_1907("Packet")) {
                                                if (this.id_3394.id_0179()) {
                                                    Cls_772 var48 = new Cls_772(var42, var24);
                                                    Moondlc.getInstance()
                                                        .getRotationHandler()
                                                        .id_3495(var48, var45, this.Cls_528.id_0175(), this.id_3404.id_0175(), this.id_1905.id_0175(), Cls_294.id_3497);
                                                }

                                                this.id_3498(var42, var24);
                                            }
                                        }
                                    }

                                    this.id_3500(var22.hitResult());
                                    var9++;
                                    var13 = true;
                                    var12.add(var16);
                                    var14.add(var16);
                                    if (var3 && (this.id_0036.id_1907("Packet") || this.id_0036.id_1907("Custom") && this.id_3398.id_1907("Packet"))) {
                                        this.id_3498(var4.field_1724.method_36454(), var4.field_1724.method_36455());
                                    }

                                    if (!this.id_3441.id_1907("None")) {
                                        boolean var43 = this.id_3441.id_1907("Both") || this.id_3441.id_1907("Fill");
                                        boolean var44 = this.id_3441.id_1907("Both") || this.id_3441.id_1907("Outline");
                                        Cls_349 var46 = var43 ? this.id_3450.id_0337() : new Cls_349(0.0F, 0.0F, 0.0F, 0.0F);
                                        Cls_349 var49 = var44 ? this.id_3451.id_0337() : new Cls_349(0.0F, 0.0F, 0.0F, 0.0F);
                                        this.id_3453.add(new Cls_354(var16, var46, var49, !this.id_3445.id_1907("None")));
                                    }
                                }
                            }
                        }
                    }
                }

                var11.removeAll(var14);
            } while (!(var9 >= this.id_3393.id_0175()) && (!var3 || !this.id_0036.id_1907("Grim Silent") || this.id_3390.id_1907("Instant") || var9 < 1) && var13 && !var11.isEmpty());

            if (var10 && var8 != var7 && !this.id_3427.id_1907("Silent")) {
                this.Cls_807(var7);
            }

            if (var9 > 0) {
                this.id_3452 = var5;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    protected boolean id_3501(List var1, List var2) {
        return this.id_3487(var1, var2, true);
    }

    private int id_3502(List var1) {
        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 == null) {
            int var10 = -1;
            if (Cls_834.id_0661() == 0) {
                var10 = ~'꧙';
            }

            return var10;
        } else {
            for (int var3 = 9; var3 <= 44; var3++) {
                class_1799 var4 = id_3503(var2.field_1724.field_7512.method_7611(var3));
                if (!var4.method_7960() && var4.method_7909() instanceof class_1747 var5 && var1.contains(var5.method_7711())) {
                    return var3;
                }
            }

            return -1;
        }
    }

    private void id_3492(int var1, List var2) {
        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null && var3.field_1761 != null) {
            if (this.id_3427.id_1907("Alternative")) {
                int var4 = this.id_3502(var2);
                if (var4 != -1) {
                    id_3504(var3.field_1761, var3.field_1724.field_7512.field_7763, var4, 0, class_1713.field_7791, var3.field_1724);
                    id_3505(var3.field_1724).field_7545 = 0;
                }
            } else {
                var3.field_1724.method_31548().field_7545 = var1;
                var3.field_1724.field_3944.method_52787(new class_2868(var1));
            }
        }
    }

    private static class_2596 id_3506(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    private void Cls_807(int var1) {
        if (!id_2099()) {
            Cls_834.id_0022();
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 != null && var2.field_1761 != null) {
            if (id_3507(this.id_3427, "Alternative")) {
                var2.field_1761.method_2906(var2.field_1724.field_7512.field_7763, var1, 0, class_1713.field_7791, var2.field_1724);
            } else {
                id_3508(var2.field_1724).field_7545 = var1;
                var2.field_1724.field_3944.method_52787(new class_2868(var1));
            }
        }
    }

    private void id_3500(class_3965 var1) {
        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 != null && var2.field_1761 != null) {
            class_2248 var3 = var2.field_1687.method_8320(var1.method_17777()).method_26204();
            boolean var4 = Cls_187.id_3509(var3) && !var2.field_1724.method_5715();
            if (var4) {
                var2.field_1724.field_3944.method_52787(new class_2848(var2.field_1724, class_2849.field_12979));
            }

            if (!this.id_3420.id_1907("Packet") && !this.id_3427.id_1907("Silent")) {
                var2.field_1761.method_2896(var2.field_1724, class_1268.field_5808, var1);
            } else {
                Cls_430.id_3510(varSeq -> id_3506(var1, varSeq));
            }

            var2.field_1724.method_6104(class_1268.field_5808);
            if (var4) {
                var2.field_1724.field_3944.method_52787(new class_2848(var2.field_1724, class_2849.field_12984));
            }
        }
    }

    protected int id_3489(List var1) {
        if (id_3511()) {
            throw null;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 == null) {
            return -1;
        }

        for (int var3 = 0; var3 <= (8); var3++) {
            class_1799 var4 = id_3512(var2.field_1724.method_31548(), var3);
            if (!var4.method_7960() && id_3513(var4) instanceof class_1747 var5 && var1.contains(id_3514(var5))) {
                return var3;
            }
        }

        return -1;
    }

    private void id_3498(float var1, float var2) {
        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null) {
            var3.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        var3.field_1724.method_23317(),
                        var3.field_1724.method_23318(),
                        var3.field_1724.method_23321(),
                        var1,
                        var2,
                        id_3515(var3.field_1724),
                        var3.field_1724.field_5976
                    )
                );
        }
    }

    private void id_3482(class_287 var1, Matrix4f var2, double var3, double var5, double var7, double var9, double var11, double var13, Cls_349 var15) {
        int var16 = (int)var15.id_0349();
        int var17 = (int)var15.id_0325();
        int var18 = (int)var15.id_0352();
        int var19 = (int)var15.id_0326();
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_1336(var16, var17, var18, var19);
        var1.method_22918(var2, (float)var9, (float)var11, (float)var13).method_1336(var16, var17, var18, var19);
    }

    private static String id_3516(String var0, int var1, int var2, int var3) {
        return id_3517(var0, var1, var2, var3);
    }

    private static boolean id_3507(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    private static int id_3518(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String Cls_153(String var0, int var1, int var2, int var3) {
        return id_3517(var0, var1, var2, var3);
    }

    private static class_1799 id_3512(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static float id_3468(Cls_349 var0) {
        return var0.id_0326();
    }

    private static void id_3504(class_636 var0, int var1, int var2, int var3, class_1713 var4, class_1657 var5) {
        var0.method_2906(var1, var2, var3, var4, var5);
    }

    private static class_1661 id_3505(class_746 var0) {
        return var0.method_31548();
    }

    private static class_1661 id_3508(class_746 var0) {
        return var0.method_31548();
    }

    private static String id_3517(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 626294671) + var5 ^ id_3463, 26) ^ var2 + id_3464);
        }

        return new String(var4);
    }

    private static class_1792 id_3513(class_1799 var0) {
        return var0.method_7909();
    }

    private static float id_3486(class_746 var0) {
        return var0.method_36454();
    }

    private static class_310 id_3471() {
        return class_310.method_1551();
    }

    private static boolean id_3511() {
        return Cls_834.id_0025();
    }

    private static class_2248 id_3514(class_1747 var0) {
        return var0.method_7711();
    }

    private static class_1799 id_3503(class_1735 var0) {
        return var0.method_7677();
    }

    private static void id_3472(int var0) {
    }

    private static boolean id_3515(class_746 var0) {
        return var0.method_24828();
    }

    private static double id_3485(class_746 var0) {
        return var0.method_23321();
    }

    private static boolean id_3519(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    private static boolean id_3520(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    private static boolean id_3477(long var0, long var2, Cls_354 var4) {
        return var0 - var4.id_1982 > var2;
    }

    private static class_4588 id_2348(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static boolean id_2099() {
        return Cls_834.id_0021();
    }

    private boolean Cls_646() {
        return !this.id_3390.id_1907("Vanilla");
    }

    private static String id_3521(String var0, int var1, int var2, int var3) {
        return id_3517(var0, var1, var2, var3);
    }

    protected Cls_130 id_2102() {
        Cls_130 var1 = null;

        if (id_3520(this.id_0302, "Grim")) {
            var1 = Cls_130.id_2671;
        } else if (this.id_0302.id_1907(id_3517("떞둹됿들뒮띹", 1606137897, id_3518(1429514538, 1), -634249755))) {
            var1 = Cls_130.id_0244;
        } else if (!id_3519(this.id_0302, "Vanilla")) {
            var1 = Cls_130.id_2673;
        } else {
            var1 = Cls_130.id_2672;
        }

        return var1;
    }
}
