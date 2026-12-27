package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.lwjgl.opengl.GL30;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Trails", category = ModuleCategory.Cls_213, desc = "Draws particle and ribbon trails")
public class TrailsModule extends ModuleBase {
    private static final List<String> id_0544 = List.of();
    private static List id_0551 = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static Cls_733 id_0552 = new Cls_733(us.movy.moondlc.Moondlc.id("ribbon/blur"), class_290.field_1575);
    private static class_10156 id_0553 = id_0552.id_10025;
    public static Cls_733 id_0554 = new Cls_733(us.movy.moondlc.Moondlc.id("ribbon/chroma"), class_290.field_1575);
    private static class_10156 id_0555 = id_0554.id_10025;
    public static Cls_733 id_0556 = new Cls_733(us.movy.moondlc.Moondlc.id("ribbon/mirror"), class_290.field_1575);
    private static class_10156 id_0557 = id_0556.id_10025;
    private static TrailsModule ToggleSoundsModule;
    private final Cls_214 id_0558 = new Cls_214(this, "Particles").id_0305(true);
    private final Cls_214 id_0559 = new Cls_214(this, "Ribbon").id_0305(false);
    private final Cls_214 id_0560 = new Cls_214(this, "Target Self", this::Cls_084).id_0305(true);
    private final Cls_214 id_0561 = new Cls_214(this, "Target Friends", this::id_0562).id_0305(true);
    private final Cls_214 id_0563 = new Cls_214(this, "Target Players", this::id_0564).id_0305(false);
    private final Cls_214 id_0565 = new Cls_214(this, "Only Self", this::id_0566).id_0305(false);
    private final Cls_214 id_0567 = new Cls_214(this, "In First Person", this::id_0568).id_0305(true);
    private final Cls_575 id_0569 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_0570 = new Cls_743(this.id_0569, "Client");
    private final Cls_743 id_0571 = new Cls_743(this.id_0569, "Rainbow");
    private final Cls_743 id_0572 = new Cls_743(this.id_0569, "Custom");
    private final Cls_208 id_0573 = new Cls_208(this, "Custom Color", this::id_0574)
        .id_0303(
            new Cls_349(
                151.0F,
                71.0F,
                255.0F
            )
        );
    private final Cls_019 BacktrackModule = new Cls_019(this, "Particle Types", this::id_0575).id_0528(true);
    private final Cls_658 id_0576 = new Cls_658(this.BacktrackModule, "Glow").id_0577();
    private final Cls_658 id_0578 = new Cls_658(this.BacktrackModule, "Star");
    private final Cls_658 id_0579 = new Cls_658(this.BacktrackModule, "Spark");
    private final Cls_658 id_0580 = new Cls_658(this.BacktrackModule, "Bloom");
    private final Cls_658 id_0581 = new Cls_658(this.BacktrackModule, "Snowflake");
    private final Cls_658 id_0582 = new Cls_658(this.BacktrackModule, "Heart");
    private final Cls_658 id_0583 = new Cls_658(this.BacktrackModule, "Rhombus");
    private final Cls_214 id_0584 = new Cls_214(this, "Physics", this::id_0585).id_0305(true);
    private final Cls_366 id_0586 = new Cls_366(this, "Length", this::id_0587)
        .id_0154(500.0F)
        .id_0155(3000.0F)
        .id_0156(100.0F)
        .id_0157(1500.0F);
    private final Cls_366 id_0588 = new Cls_366(this, "Size", this::id_0589)
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.2F);
    private final Cls_366 id_0590 = new Cls_366(this, "Fade Time", this::id_0591)
        .id_0154(100.0F)
        .id_0155(1000.0F)
        .id_0156(50.0F)
        .id_0157(250.0F);
    private final Cls_366 id_0592 = new Cls_366(this, "Amount", this::id_0593)
        .id_0154(1.0F)
        .id_0155(5.0F)
        .id_0156(1.0F)
        .id_0157(1.0F);
    private final Cls_575 id_0331 = new Cls_575(this, "Ribbon Style", this::id_0594);
    private final Cls_743 id_0595 = new Cls_743(this.id_0331, "Classic");
    private final Cls_743 id_0596 = new Cls_743(this.id_0331, "Blur");
    private final Cls_743 id_0597 = new Cls_743(this.id_0331, "Chroma");
    private final Cls_743 id_0598 = new Cls_743(this.id_0331, "Pulse");
    private final Cls_743 id_0599 = new Cls_743(this.id_0331, "Mirror");
    private final Cls_366 id_0600 = new Cls_366(this, "Ribbon Length", this::id_0601)
        .id_0154(0.5F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.5F);
    private final Cls_366 id_0602 = new Cls_366(this, "Ribbon Fade In", this::Cls_400)
        .id_0154(0.0F)
        .id_0155(500.0F)
        .id_0156(10.0F)
        .id_0157(180.0F);
    private final Cls_366 id_0603 = new Cls_366(this, "Ribbon Softness", this::id_0604)
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.65F);
    private final Cls_575 id_0605 = new Cls_575(this, "Color Style", this::id_0606);
    private final Cls_743 id_0607 = new Cls_743(this.id_0605, "Classic");
    private final Cls_743 id_0608 = new Cls_743(this.id_0605, "Down");
    private final Cls_366 id_0609 = new Cls_366(this, "Color Opacity", this::id_0610)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.5F);
    private final class_2960 id_0611 = class_2960.method_60655("moondlc", "images/particles/glow.png");
    private final class_2960 id_0612 = class_2960.method_60655("moondlc", "images/particles/star.png");
    private final class_2960 id_0613 = class_2960.method_60655("moondlc", "images/particles/spark.png");
    private final class_2960 id_0038 = class_2960.method_60655("moondlc", "images/particles/bloom.png");
    private final class_2960 id_0614 = class_2960.method_60655("moondlc", "images/particles/snowflake.png");
    private final class_2960 id_0615 = class_2960.method_60655("moondlc", "images/particles/heart.png");
    private final class_2960 id_0616 = class_2960.method_60655("moondlc", "images/particles/rhombus.png");
    private final List<Cls_577> id_0617 = new ArrayList<>(360);
    private final Map<Integer, List<Cls_438>> id_0618 = new HashMap<>();
    private final Map Cls_794 = new HashMap();
    private final List id_0619;
    private final Matrix4f id_0261;
    private final Quaternionf id_0620;
    private final Quaternionf Cls_155;
    private final Random Cls_818;
    private class_276 id_0621;
    private int id_0622;
    private final Cls_255<Cls_024> id_0623;
    private final Cls_255<Cls_657> MouseTweaksModule;
    private static final int id_0624 = -549360843;
    private static final int id_0625 = 1104185596;

    public TrailsModule() {
        this.id_0619 = new ArrayList(id_0544.size());
        this.id_0261 = new Matrix4f();
        this.id_0620 = new Quaternionf();
        this.Cls_155 = new Quaternionf();
        this.Cls_818 = new Random();
        this.id_0622 = 0;
        this.id_0623 = this::id_0628;
        this.MouseTweaksModule = this::id_0629;
        ToggleSoundsModule = this;
    }

    @Override
    public void nt() {
        this.id_0617.clear();
        this.id_0618.clear();
        this.Cls_794.clear();
        this.id_0622 = 0;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_0617.clear();
        this.id_0618.clear();
        this.Cls_794.clear();
        if (this.id_0621 != null) {
            this.id_0621.method_1238();
            this.id_0621 = null;
        }
    }

    private static boolean id_0630(long var0, long var2, Cls_438 var4) {
        return var0 - var4.id_0631 > var2;
    }

    private double id_0632(Cls_438 var1, int var2, long var3, float var5) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return Math.abs(var5) <= 1.0E-4F
                ? 0.0
                : Math.sin(
                        (var3 + var1.id_0631 * (2L) + var2 * (97L))
                            / 145.0
                    )
                    * var5;
        }
    }

    private static void id_0633() {
        Cls_834.id_0022();
    }

    private boolean id_0634(class_1297 var1) {
        if (id_0635()) {
            throw null;
        } else if (!(var1 instanceof class_1657 var2 && id_0636(var1) && !var1.method_5767())) {
            return false;
        } else {
            if (var1 == mc.field_1724) {
                return id_0637(this.id_0560);
            }

            boolean var3 = Moondlc.getInstance().getFriendManager().id_0177(var2.method_5477().getString());
            return var3 ? this.id_0561.id_0179() : id_0638(this.id_0563);
        }
    }

    private static String id_0639(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private boolean id_0610() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0559.id_0179() || this.id_0331.id_0343() != this.id_0596 && this.id_0331.id_0343() != this.id_0599;
        }
    }

    private static int id_0642(int var0) {
        return Integer.reverse(var0);
    }

    private void id_0643() {
        int var1 = 0;
        int var2 = 0;

        block1: {
            var1 = id_0645(mc).method_4489();
            var2 = id_0646(mc).method_4506();
            if (this.id_0621 == null) {
                this.id_0621 = new class_6367(var1, var2, false);
            } else {
                if (this.id_0621.field_1482 == var1) {
                    if (this.id_0621.field_1481 == var2) {
                        break block1;
                    }
                }

                id_0644(this.id_0621, var1, var2);
            }
        }
    }

    private boolean Cls_400() {
        return !this.id_0559.id_0179();
    }

    private void id_0647(class_4587 var1, float var2) {
        if (!this.id_0618.isEmpty()) {
            Cls_047.id_0648();

            try {
                this.id_0649(var2);
                class_243 var3 = mc.method_1561().field_4686.method_19326();
                Matrix4f var4 = var1.method_23760().method_23761();
                long var5 = System.currentTimeMillis();
                long var7 = Math.round(this.id_0600.id_0175() * 1000.0F);
                float var9 = this.id_0603.id_0175();
                RenderSystem.enableBlend();
                RenderSystem.disableCull();
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.defaultBlendFunc();
                RenderSystem.setShader(class_10142.field_53876);
                if (this.id_0331.id_0343() == this.id_0596) {
                    RenderSystem.disableDepthTest();
                    this.Cls_545();
                    this.id_0650(var4, var3, var5, var7, 0.0F, 1.0F, 0.0F, -0.06F * var9, 0.0F, 0.6F, Cls_240.id_0651);
                    this.id_0650(var4, var3, var5, var7, 0.0F, 1.0F, 0.0F, 0.06F * var9, 0.0F, 0.6F, Cls_240.id_0651);
                    this.id_0650(var4, var3, var5, var7, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.95F, Cls_240.id_0651);
                    RenderSystem.enableDepthTest();
                } else if (this.id_0331.id_0343() == this.id_0597) {
                    this.Cls_545();
                    this.id_0650(var4, var3, var5, var7, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.88F, Cls_240.id_0652);
                } else if (this.id_0331.id_0343() == this.id_0599) {
                    this.Cls_545();
                    this.id_0650(var4, var3, var5, var7, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.92F, Cls_240.id_0653);
                } else if (this.id_0331.id_0343() == this.id_0598) {
                    this.id_0654(var4, var3, var5, var7, -0.1F, 1.2F, 0.0F, 0.18F * var9, 0.14F * var9, false, false, true, 0.0F, 0.115F * var9, Cls_663.id_0655);
                    this.id_0654(var4, var3, var5, var7, 0.02F, 0.96F, 0.0F, 0.62F, 0.48F, false, false, true, -0.065F * var9, 0.085F * var9, Cls_663.id_0655);
                    this.id_0654(var4, var3, var5, var7, 0.02F, 0.96F, 0.0F, 0.62F, 0.48F, false, false, true, 0.065F * var9, -0.085F * var9, Cls_663.id_0655);
                } else {
                    this.id_0654(var4, var3, var5, var7, 0.0F, 1.0F, 0.0F, 0.76F, 0.62F, false, false, false, 0.0F, 0.0F, Cls_663.id_0656);
                }

                RenderSystem.depthMask(true);
                RenderSystem.disableBlend();
                RenderSystem.enableCull();
            } finally {
                Cls_047.id_0657();
            }
        }
    }

    private class_243 id_0658(Cls_438 var1, Cls_438 var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        class_243 var9 = null;

        var3 = var2.id_0659 - var1.id_0659;
        var5 = var2.id_0660 - var1.id_0660;
        var7 = Math.sqrt(var3 * var3 + var5 * var5);
        if (var7 <= 1.0E-4) {
            var9 = new class_243(0.0, 0.0, 0.0);
        } else {
            var9 = new class_243(-var5 / var7, 0.0, var3 / var7);
        }

        return var9;
    }

    private boolean id_0566() {
        int var4 = !this.id_0558.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 15864;
        }

        return var4 != 0;
    }

    private boolean id_0564() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_0559.id_0179();
    }

    private boolean id_0587() {
        int var4 = !this.id_0558.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 65455;
        }

        return var4 != 0;
    }

    private boolean id_0589() {
        return !this.id_0558.id_0179();
    }

    private boolean id_0574() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_0569.id_0343() != this.id_0572;
        }
    }

    private boolean id_0585() {
        return !this.id_0558.id_0179();
    }

    private boolean id_0568() {
        return !this.id_0558.id_0179() && !this.id_0559.id_0179();
    }

    private boolean id_0575() {
        return !this.id_0558.id_0179();
    }

    private boolean id_0591() {
        return !this.id_0558.id_0179();
    }

    private boolean id_0593() {
        int var6 = !this.id_0558.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 45529;
        }

        return var6 != 0;
    }

    private boolean id_0601() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_0559.id_0179();
    }

    private boolean id_0594() {
        return !this.id_0559.id_0179();
    }

    private boolean id_0604() {
        int var6 = this.id_0559.id_0179() && this.id_0331.id_0343() != this.id_0595 ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 56273;
        }

        return var6 != 0;
    }

    private boolean id_0606() {
        return !this.id_0559.id_0179();
    }

    private void id_0628(Cls_024 var1) {
        if (mc.field_1687 != null) {
            this.id_0622++;
            if (!this.id_0558.id_0179()) {
                this.id_0617.clear();
            } else {
                this.id_0665();
            }

            if (this.id_0559.id_0179()) {
                this.id_0664();
            } else {
                this.id_0618.clear();
                this.Cls_794.clear();
            }

            return;
        }

        this.id_0617.clear();
        this.id_0618.clear();
        this.Cls_794.clear();
    }

    private void id_0629(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_0558.id_0179()) {
            this.id_0666(var1.id_0335());
        }

        if (this.id_0559.id_0179()) {
            this.id_0647(var1.id_0335(), var1.id_0333());
        }
    }

    private void id_0665() {
        if (mc.field_1724 == null) {
            this.id_0617.clear();
        } else {
            this.id_0617.removeIf(this::Cls_052);
            List var1 = this.id_0667();

            for (class_1657 var3 : mc.field_1687.method_18456()) {
                if (var3 == mc.field_1724 || !this.id_0565.id_0179()) {
                    double var4 = var3.method_23317() - var3.field_6014;
                    double var6 = var3.method_23321() - var3.field_5969;
                    boolean var8 = var3.method_18798().method_37268() > 1.0E-5 || var4 * var4 + var6 * var6 > 1.0E-5;
                    if (var8 && id_0668(var3)) {
                        this.id_0669(var3, var1);
                    }
                }
            }
        }
    }

    private void id_0669(class_1657 var1, List var2) {
        int var3 = 0;
        float var4 = 0.0F;
        float var5 = 0.0F;
        int var6 = 0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;

        var3 = (int)this.id_0592.id_0175();
        var4 = this.id_0588.id_0175();
        var5 = var4 + 0.02F;
        var6 = 0;
        while (!(var6 >= var3)) {
            var7 = var1.method_23317()
                + this.id_0670(-0.4F, 0.4F);
            var9 = var1.method_23321() + this.id_0670(-0.4F, 0.4F);
            var11 = id_0671(var7, var1.method_5829().field_1322 + 0.2, var9, 5);
            if (Double.isNaN(var11)) {
                var11 = var1.method_5829().field_1322;
            }

            var13 = var11 - id_0672(var1) + var5;
            var15 = id_0673(var1) + var13 + this.id_0670(0.0F, 0.05F);
            String var17 = (String)var2.get(this.Cls_818.nextInt(var2.size()));
            this.id_0617.add(new Cls_577(var7, var15, var9, this.id_0617.size(), var17));
            var6++;
        }
    }

    private boolean Cls_052(Cls_577 var1) {
        return var1.id_0674((int)this.id_0586.id_0175());
    }

    private void id_0666(class_4587 var1) {
        if (!this.id_0617.isEmpty()) {
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.setShader(class_10142.field_53880);
            class_4184 var2 = mc.field_1773.method_19418();
            class_243 var3 = var2.method_19326();
            float var4 = this.id_0588.id_0175();
            Matrix4f var5 = var1.method_23760().method_23761();
            this.id_0620.rotationY((float)Math.toRadians(180.0F - var2.method_19330()));
            this.Cls_155.rotationX((float)Math.toRadians(-var2.method_19329()));

            for (Cls_577 var7 : this.id_0617) {
                var7.id_0675(this.id_0584.id_0179(), var4);
                var7.id_0676((int)this.id_0590.id_0175(), (int)this.id_0586.id_0175());
            }

            int var14 = 0;

            for (String var8 : id_0544) {
                class_287 var9 = null;

                for (Cls_577 var11 : this.id_0617) {
                    if (var8.equals(var11.id_0677())) {
                        if (var14 >= 360) {
                            break;
                        }

                        float var12 = var11.id_0678();
                        if (!(var12 <= 0.0F)) {
                            if (var9 == null) {
                                RenderSystem.setShaderTexture(0, this.id_0679(var8));
                                var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                            }

                            this.id_0261
                                .set(var5)
                                .translate(
                                    (float)(var11.id_0680() - var3.field_1352), (float)(var11.id_0681() - var3.field_1351), (float)(var11.id_0682() - var3.field_1350)
                                )
                                .rotate(this.id_0620)
                                .rotate(this.Cls_155);
                            int var13 = id_0683(this.id_0684(var11.id_0685()).Cls_623(), var12);
                            var9.method_22918(this.id_0261, -var4, -var4, 0.0F).method_22913(0.0F, 0.0F).method_39415(var13);
                            var9.method_22918(this.id_0261, -var4, var4, 0.0F).method_22913(0.0F, 1.0F).method_39415(var13);
                            var9.method_22918(this.id_0261, var4, var4, 0.0F).method_22913(1.0F, 1.0F).method_39415(var13);
                            var9.method_22918(this.id_0261, var4, -var4, 0.0F).method_22913(1.0F, 0.0F).method_39415(var13);
                            var14++;
                        }
                    }
                }

                if (var9 != null) {
                    class_286.method_43433(var9.method_60800());
                }

                if (var14 >= 360) {
                    break;
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    private Cls_349 id_0684(int var1) {
        float var2 = 0.0F;
        Cls_349 var3 = null;

        if (!Cls_834.id_0021()) {
            id_0633();
        }

        if (id_0687(this.id_0569) != this.id_0571) {
            if (this.id_0569.id_0343() == this.id_0572) {
                var3 = this.id_0573.id_0337();
            } else {
                Cls_349 var12 = id_0688();
                var3 = var12;
            }
        } else {
            var2 = ((float)System.currentTimeMillis() / 18.0F + var1)
                % 360.0F
                / 360.0F;
            var3 = Cls_349.id_0686(var2, 0.8F, 1.0F);
        }

        return var3;
    }

    private void id_0649(float var1) {
        this.Cls_794.clear();
        long var2 = System.currentTimeMillis();

        for (Entry var5 : this.id_0618.entrySet()) {
            if ((mc.field_1687 != null ? mc.field_1687.method_8469((Integer)var5.getKey()) : null) instanceof class_1309 var7 && this.id_0634(var7)) {
                List var8 = (List)var5.getValue();
                if (!var8.isEmpty()) {
                    ArrayList var9 = new ArrayList(var8.size() + 2);
                    var9.addAll(var8);
                    double var10 = class_3532.method_16436(var1, var7.field_6014, var7.method_23317());
                    double var12 = class_3532.method_16436(var1, var7.field_6036, var7.method_23318()) + 0.06 - (var7.method_6128() ? 0.15 : 0.0);
                    double var14 = class_3532.method_16436(var1, var7.field_5969, var7.method_23321());
                    float var16 = var7.method_17682() * (var7.method_18276() ? 0.8F : 1.0F);
                    Cls_438 var17 = (Cls_438)var9.get(var9.size() - 1);
                    double var18 = var17.id_0689(var10, var12, var14);
                    if (var18 > 0.005 && var18 < 4.0) {
                        var9.add(new Cls_438(var10, var12, var14, var16, var2));
                    }

                    this.Cls_794.put((Integer)var5.getKey(), this.id_0690(var9));
                }
            }
        }
    }

    private static int id_0683(int var0, float var1) {
        int var2 = Math.round(class_3532.method_15363(var1, 0.0F, 255.0F));
        return var0 & (16777215) | var2 << 24;
    }

    private static List<Cls_438> id_0691(Integer var0) {
        return new ArrayList();
    }

    private class_2960 id_0679(String var1) {
        if ("Star".equals(var1)) return this.id_0612;
        if ("Spark".equals(var1)) return this.id_0613;
        if ("Bloom".equals(var1)) return this.id_0038;
        if (id_0692("㳱릍K阒῀\ude8b兙줒䋟", 1499063495, id_0693(1324038316, 4), -809919811).equals(var1)) return this.id_0614;
        if ("Heart".equals(var1)) return this.id_0615;
        if ("Rhombus".equals(var1)) return this.id_0616;
        return this.id_0611;
    }

    private void id_0664() {
        long var1 = System.currentTimeMillis();
        long var3 = Math.round(this.id_0600.id_0175() * 1000.0F);
        ArrayList<class_1297> var5 = new ArrayList<>(mc.field_1687.method_18456());
        if (!var5.contains(mc.field_1724)) {
            var5.add(mc.field_1724);
        }

        for (class_1297 var7 : var5) {
            if (this.id_0634(var7) && (var7 != mc.field_1724 || !mc.field_1690.method_31044().method_31034() || this.id_0567.id_0179()) && var7 instanceof class_1309 var8) {
                List<Cls_438> var9 = this.id_0618.computeIfAbsent(var8.method_5628(), TrailsModule::id_0691);
                double var10 = var8.method_23317();
                double var12 = var8.method_23318() + 0.06 - (var8.method_6128() ? 0.15 : 0.0);
                double var14 = var8.method_23321();
                float var16 = var8.method_17682() * (var8.method_18276() ? 0.8F : 1.0F);
                if (var9.isEmpty()) {
                    var9.add(new Cls_438(var10, var12, var14, var16, var1));
                } else {
                    Cls_438 var17 = (Cls_438)var9.get(var9.size() - 1);
                    double var18 = var17.id_0689(var10, var12, var14);
                    if (var18 > 4.0) {
                        var9.clear();
                        var9.add(new Cls_438(var10, var12, var14, var16, var1));
                    } else if (var18 > 0.02) {
                        var9.add(new Cls_438(var10, var12, var14, var16, var1));
                    }
                }

                var9.removeIf(var -> id_0630(var1, var3, var));
            }
        }

        this.id_0618.entrySet().removeIf(this::id_0694);
    }

    private void Cls_545() {
        id_0695(this);
        this.id_0696();
    }

    private boolean id_0654(
        Matrix4f var1,
        class_243 var2,
        long var3,
        long var5,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        boolean var12,
        boolean var13,
        boolean var14,
        float var15,
        float var16,
        Cls_663 var17
    ) {
        class_287 var18 = null;
        boolean var19 = false;

        for (Entry var21 : this.id_0618.entrySet()) {
            class_1297 var22 = mc.field_1687.method_8469((Integer)var21.getKey());
            if (var22 instanceof class_1309 var23
                && this.id_0634(var23)
                && (var22 != mc.field_1724 || !mc.field_1690.method_31044().method_31034() || this.id_0567.id_0179())) {
                List var24 = (List)this.Cls_794.get(var21.getKey());
                if (var24 != null) {
                    for (int var25 = 1; var25 < var24.size(); var25++) {
                        Cls_438 var26 = (Cls_438)var24.get(var25 - 1);
                        Cls_438 var27 = (Cls_438)var24.get(var25);
                        if (var3 - var26.id_0631 <= var5 || var3 - var27.id_0631 <= var5) {
                            float var28 = this.id_0697(var26, var3, var5);
                            float var29 = this.id_0697(var27, var3, var5);
                            if (!(var28 <= 0.001F) || !(var29 <= 0.001F)) {
                                if (var18 == null) {
                                    var18 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
                                }

                                int var30 = this.id_0698(var23, var26, var3, var28, var10, var13, var14, var17);
                                int var31 = this.id_0698(var23, var26, var3, var28, var11, var13, var14, var17);
                                int var32 = this.id_0698(var23, var27, var3, var29, var10, var13, var14, var17);
                                int var33 = this.id_0698(var23, var27, var3, var29, var11, var13, var14, var17);
                                double var34 = this.id_0699(var26, var7, var8, var9, var12, var3);
                                double var36 = this.Cls_282(var26, var7, var8, var9, var12, var3);
                                double var38 = this.id_0699(var27, var7, var8, var9, var12, var3);
                                double var40 = this.Cls_282(var27, var7, var8, var9, var12, var3);
                                class_243 var42 = this.id_0658(var26, var27);
                                double var43 = var15 + this.id_0632(var26, var23.method_5628(), var3, var16);
                                double var45 = var15 + this.id_0632(var27, var23.method_5628(), var3, var16);
                                double var47 = var26.id_0659 + var42.field_1352 * var43;
                                double var49 = var26.id_0660 + var42.field_1350 * var43;
                                double var51 = var27.id_0659 + var42.field_1352 * var45;
                                double var53 = var27.id_0660 + var42.field_1350 * var45;
                                if (this.id_0605.id_0343() == this.id_0608) {
                                    double var55 = (var34 + var36) * 0.5;
                                    double var57 = (var38 + var40) * 0.5;
                                    int var59 = this.id_0698(var23, var26, var3, var28, 0.0F, var13, var14, var17);
                                    int var60 = this.id_0698(var23, var27, var3, var29, 0.0F, var13, var14, var17);
                                    var18.method_22918(
                                            var1, (float)(var47 - var2.field_1352), (float)(var34 - var2.field_1351), (float)(var49 - var2.field_1350)
                                        )
                                        .method_39415(var30);
                                    var18.method_22918(
                                            var1, (float)(var47 - var2.field_1352), (float)(var55 - var2.field_1351), (float)(var49 - var2.field_1350)
                                        )
                                        .method_39415(var59);
                                    var18.method_22918(
                                            var1, (float)(var51 - var2.field_1352), (float)(var57 - var2.field_1351), (float)(var53 - var2.field_1350)
                                        )
                                        .method_39415(var60);
                                    var18.method_22918(
                                            var1, (float)(var51 - var2.field_1352), (float)(var38 - var2.field_1351), (float)(var53 - var2.field_1350)
                                        )
                                        .method_39415(var32);
                                    var18.method_22918(
                                            var1, (float)(var47 - var2.field_1352), (float)(var55 - var2.field_1351), (float)(var49 - var2.field_1350)
                                        )
                                        .method_39415(var59);
                                    var18.method_22918(
                                            var1, (float)(var47 - var2.field_1352), (float)(var36 - var2.field_1351), (float)(var49 - var2.field_1350)
                                        )
                                        .method_39415(var31);
                                    var18.method_22918(
                                            var1, (float)(var51 - var2.field_1352), (float)(var40 - var2.field_1351), (float)(var53 - var2.field_1350)
                                        )
                                        .method_39415(var33);
                                    var18.method_22918(
                                            var1, (float)(var51 - var2.field_1352), (float)(var57 - var2.field_1351), (float)(var53 - var2.field_1350)
                                        )
                                        .method_39415(var60);
                                } else {
                                    var18.method_22918(
                                            var1, (float)(var47 - var2.field_1352), (float)(var34 - var2.field_1351), (float)(var49 - var2.field_1350)
                                        )
                                        .method_39415(var30);
                                    var18.method_22918(
                                            var1, (float)(var47 - var2.field_1352), (float)(var36 - var2.field_1351), (float)(var49 - var2.field_1350)
                                        )
                                        .method_39415(var31);
                                    var18.method_22918(
                                            var1, (float)(var51 - var2.field_1352), (float)(var40 - var2.field_1351), (float)(var53 - var2.field_1350)
                                        )
                                        .method_39415(var33);
                                    var18.method_22918(
                                            var1, (float)(var51 - var2.field_1352), (float)(var38 - var2.field_1351), (float)(var53 - var2.field_1350)
                                        )
                                        .method_39415(var32);
                                }

                                var19 = true;
                            }
                        }
                    }
                }
            }
        }

        if (var19 && var18 != null) {
            class_286.method_43433(var18.method_60800());
        }

        return var19;
    }

    private boolean id_0650(
        Matrix4f var1, class_243 var2, long var3, long var5, float var7, float var8, float var9, float var10, float var11, float var12, Cls_240 var13
    ) {
        if (this.id_0621 == null) {
            return false;
        }

        RenderSystem.setShaderTexture(0, this.id_0621.method_30277());
        this.id_0700(var13);
        class_287 var14 = null;
        boolean var15 = false;

        for (Entry var17 : this.id_0618.entrySet()) {
            class_1297 var18 = mc.field_1687.method_8469((Integer)var17.getKey());
            if (var18 instanceof class_1309 var19
                && this.id_0634(var19)
                && (var18 != mc.field_1724 || !mc.field_1690.method_31044().method_31034() || this.id_0567.id_0179())) {
                List var20 = (List)this.Cls_794.get(var17.getKey());
                if (var20 != null) {
                    for (int var21 = 1; var21 < var20.size(); var21++) {
                        Cls_438 var22 = (Cls_438)var20.get(var21 - 1);
                        Cls_438 var23 = (Cls_438)var20.get(var21);
                        if (var3 - var22.id_0631 <= var5 || var3 - var23.id_0631 <= var5) {
                            float var24 = this.id_0697(var22, var3, var5);
                            float var25 = this.id_0697(var23, var3, var5);
                            if (!(var24 <= 0.001F) || !(var25 <= 0.001F)) {
                                Cls_349 var26 = this.id_0684(var19.method_5628() + (int)Math.max(0L, var3 - var22.id_0631));
                                Cls_349 var27 = this.id_0684(var19.method_5628() + (int)Math.max(0L, var3 - var23.id_0631));
                                int var28 = var26.id_0249(var24 * var12 * 255.0F).Cls_623();
                                int var29 = var27.id_0249(var25 * var12 * 255.0F).Cls_623();
                                int var30 = var28;
                                int var31 = var29;
                                double var32 = this.id_0699(var22, var7, var8, var9, false, var3);
                                double var34 = this.Cls_282(var22, var7, var8, var9, false, var3);
                                double var36 = this.id_0699(var23, var7, var8, var9, false, var3);
                                double var38 = this.Cls_282(var23, var7, var8, var9, false, var3);
                                class_243 var40 = this.id_0658(var22, var23);
                                double var41 = var10 + this.id_0632(var22, var19.method_5628(), var3, var11);
                                double var43 = var10 + this.id_0632(var23, var19.method_5628(), var3, var11);
                                double var45 = var22.id_0659 + var40.field_1352 * var41;
                                double var47 = var22.id_0660 + var40.field_1350 * var41;
                                double var49 = var23.id_0659 + var40.field_1352 * var43;
                                double var51 = var23.id_0660 + var40.field_1350 * var43;
                                boolean var53 = this.id_0605.id_0343() == this.id_0608;
                                double var54 = (var32 + var34) * 0.5;
                                double var56 = (var36 + var38) * 0.5;
                                Vector2f var58 = Cls_047.id_0701(var45, var32, var47);
                                Vector2f var59 = Cls_047.id_0701(var45, var34, var47);
                                Vector2f var60 = Cls_047.id_0701(var49, var38, var51);
                                Vector2f var61 = Cls_047.id_0701(var49, var36, var51);
                                Vector2f var62 = var53 ? Cls_047.id_0701(var45, var54, var47) : null;
                                Vector2f var63 = var53 ? Cls_047.id_0701(var49, var56, var51) : null;
                                if (this.id_0702(var58) && this.id_0702(var59) && this.id_0702(var60) && this.id_0702(var61) && (!var53 || this.id_0702(var62) && this.id_0702(var63))) {
                                    if (var14 == null) {
                                        var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                                    }

                                    if (var53) {
                                        int var64 = var26.id_0249(0.0F).Cls_623();
                                        int var65 = var27.id_0249(0.0F).Cls_623();
                                        var14.method_22918(
                                                var1, (float)(var45 - var2.field_1352), (float)(var32 - var2.field_1351), (float)(var47 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var58), this.id_0704(var58))
                                            .method_39415(var28);
                                        var14.method_22918(
                                                var1, (float)(var45 - var2.field_1352), (float)(var54 - var2.field_1351), (float)(var47 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var62), this.id_0704(var62))
                                            .method_39415(var64);
                                        var14.method_22918(
                                                var1, (float)(var49 - var2.field_1352), (float)(var56 - var2.field_1351), (float)(var51 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var63), this.id_0704(var63))
                                            .method_39415(var65);
                                        var14.method_22918(
                                                var1, (float)(var49 - var2.field_1352), (float)(var36 - var2.field_1351), (float)(var51 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var61), this.id_0704(var61))
                                            .method_39415(var29);
                                        var14.method_22918(
                                                var1, (float)(var45 - var2.field_1352), (float)(var54 - var2.field_1351), (float)(var47 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var62), this.id_0704(var62))
                                            .method_39415(var64);
                                        var14.method_22918(
                                                var1, (float)(var45 - var2.field_1352), (float)(var34 - var2.field_1351), (float)(var47 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var59), this.id_0704(var59))
                                            .method_39415(var30);
                                        var14.method_22918(
                                                var1, (float)(var49 - var2.field_1352), (float)(var38 - var2.field_1351), (float)(var51 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var60), this.id_0704(var60))
                                            .method_39415(var31);
                                        var14.method_22918(
                                                var1, (float)(var49 - var2.field_1352), (float)(var56 - var2.field_1351), (float)(var51 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var63), this.id_0704(var63))
                                            .method_39415(var65);
                                    } else {
                                        var14.method_22918(
                                                var1, (float)(var45 - var2.field_1352), (float)(var32 - var2.field_1351), (float)(var47 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var58), this.id_0704(var58))
                                            .method_39415(var28);
                                        var14.method_22918(
                                                var1, (float)(var45 - var2.field_1352), (float)(var34 - var2.field_1351), (float)(var47 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var59), this.id_0704(var59))
                                            .method_39415(var30);
                                        var14.method_22918(
                                                var1, (float)(var49 - var2.field_1352), (float)(var38 - var2.field_1351), (float)(var51 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var60), this.id_0704(var60))
                                            .method_39415(var31);
                                        var14.method_22918(
                                                var1, (float)(var49 - var2.field_1352), (float)(var36 - var2.field_1351), (float)(var51 - var2.field_1350)
                                            )
                                            .method_22913(this.id_0703(var61), this.id_0704(var61))
                                            .method_39415(var29);
                                    }

                                    var15 = true;
                                }
                            }
                        }
                    }
                }
            }
        }

        if (var15 && var14 != null) {
            class_286.method_43433(var14.method_60800());
        }

        return var15;
    }

    private boolean id_0694(Entry var1) {
        return !(!((List)var1.getValue()).isEmpty() && mc.field_1687.method_8469((Integer)var1.getKey()) instanceof class_1309 var3) || !this.id_0634(var3);
    }

    private void id_0696() {
        class_276 var1 = mc.method_1522();
        this.id_0621.method_1235(false);
        id_0705(36008, var1.field_1476);
        GL30.glBlitFramebuffer(
            0, 0, var1.field_1482, var1.field_1481, 0, 0, this.id_0621.field_1482, this.id_0621.field_1481, 16384, 9729
        );
        var1.method_1235(false);
    }

    private List id_0667() {
        this.id_0619.clear();
        if (this.id_0576.id_0525()) {
            this.id_0619.add("Glow");
        }

        if (this.id_0578.id_0525()) {
            this.id_0619.add("Star");
        }

        if (this.id_0579.id_0525()) {
            this.id_0619.add("Spark");
        }

        if (this.id_0580.id_0525()) {
            this.id_0619.add("Bloom");
        }

        if (id_0706(this.id_0581)) {
            this.id_0619.add("Snowflake");
        }

        if (this.id_0582.id_0525()) {
            this.id_0619.add("Heart");
        }

        if (this.id_0583.id_0525()) {
            this.id_0619.add("Rhombus");
        }

        return this.id_0619.isEmpty() ? id_0551 : this.id_0619;
    }

    private void id_0700(Cls_240 var1) {
        switch (var1.ordinal()) {
            case 0:
                RenderSystem.setShader(id_0553);
                break;
            case 1:
                RenderSystem.setShader(id_0555);
                break;
            case 2:
                RenderSystem.setShader(id_0557);
        }

        if (var1 == Cls_240.id_0651 || var1 == Cls_240.id_0653) {
            class_5944 var2 = id_0707();
            if (var2 != null
                && var2.method_34582(id_0708("ዙ颴⁰뜲\u31ec쮐䕰\udc20員\ue2aa穰\uf13c", 1750423427, -1262095273, id_0709(2039591732) ^ 2016970928))
                    != null) {
                id_0710(
                    var2.method_34582(id_0641("䲠웍簉\ueb4b掕駩ᄉ衙", 554946017, -1964278639, id_0642(-1208229888) ^ 1425202883).concat("city")),
                    this.id_0609.id_0175()
                );
            }
        }
    }

    private Cls_438 id_0711(Cls_438 var1, Cls_438 var2, Cls_438 var3, Cls_438 var4, float var5) {
        double var6 = var5 * var5;
        double var8 = var6 * var5;
        long var10 = var2.id_0631 + Math.round((float)(var3.id_0631 - var2.id_0631) * var5);
        float var12 = id_0712(var5, var2.id_0713, var3.id_0713);
        return new Cls_438(
            id_0714(this, var1.id_0659, var2.id_0659, var3.id_0659, var4.id_0659, var5, var6, var8),
            this.id_0715(var1.id_0587, var2.id_0587, var3.id_0587, var4.id_0587, var5, var6, var8),
            this.id_0715(var1.id_0660, var2.id_0660, var3.id_0660, var4.id_0660, var5, var6, var8),
            var12,
            var10
        );
    }

    private List id_0690(List var1) {
        if (var1.size() < 3) {
            return var1;
        }

        ArrayList var2 = new ArrayList(var1.size() * 3);
        var2.add((Cls_438)var1.get(0));

        for (int var3 = 0; var3 < var1.size() - 1; var3++) {
            Cls_438 var4 = (Cls_438)var1.get(Math.max(0, var3 - 1));
            Cls_438 var5 = (Cls_438)var1.get(var3);
            Cls_438 var6 = (Cls_438)var1.get(var3 + 1);
            Cls_438 var7 = (Cls_438)var1.get(Math.min(var1.size() - 1, var3 + 2));
            int var8 = class_3532.method_15340((int)Math.ceil(var5.id_0689(var6.id_0659, var6.id_0587, var6.id_0660) / 0.075), 2, 5);

            for (int var9 = 1; var9 <= var8; var9++) {
                var2.add(this.id_0711(var4, var5, var6, var7, (float)var9 / var8));
            }
        }

        return var2;
    }

    private double id_0715(double var1, double var3, double var5, double var7, float var9, double var10, double var12) {
        return 0.5
            * (
                2.0 * var3
                    + (-var1 + var5) * var9
                    + (
                            2.0 * var1
                                - 5.0 * var3
                                + 4.0 * var5
                                - var7
                        )
                        * var10
                    + (
                            -var1
                                + 3.0 * var3
                                - 3.0 * var5
                                + var7
                        )
                        * var12
            );
    }

    private int id_0698(class_1309 var1, Cls_438 var2, long var3, float var5, float var6, boolean var7, boolean var8, Cls_663 var9) {
        long var10 = Math.max(0L, var3 - var2.id_0631);
        Cls_349 var12 = this.id_0684(var1.method_5628() + (int)var10);
        var12 = this.id_0717(var12, var9, var1.method_5628(), var2, var3);
        if (var7) {
            var12 = var12.id_0248(Cls_349.Cls_121, 0.58F);
        }

        float var13 = var5 * var6;
        if (var8) {
            var13 *= 0.74F
                + 0.26F
                    * (float)Math.sin(
                        (var3 + var1.method_5628() * (73L) + var2.id_0631)
                            / 130.0
                    );
        }

        return var12.id_0249(
                class_3532.method_15363(
                    var13 * 255.0F, 0.0F, 255.0F
                )
            )
            .Cls_623();
    }

    private float id_0697(Cls_438 var1, long var2, long var4) {
        long var6 = 0L;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        float var11 = 0.0F;
        float var12 = 0.0F;

        if (var4 <= 0L) {
            var12 = 0.0F;
        } else {
            var6 = Math.max(0L, var2 - var1.id_0631);
            var8 = 1.0F - class_3532.method_15363((float)var6 / (float)var4, 0.0F, 1.0F);
            var8 *= var8;
            var9 = Math.max(120.0F, this.id_0602.id_0175());
            var10 = class_3532.method_15363((float)var6 / var9, 0.0F, 1.0F);
            var11 = var10 * var10 * (3.0F - 2.0F * var10);
            var12 = var8 * var11;
        }

        return var12;
    }

    private double id_0699(Cls_438 var1, float var2, float var3, float var4, boolean var5, long var6) {
        double var8 = 0.0;

        if (var5) {
            var8 = var1.id_0587 + var1.id_0713 * (1.08F - var2 - var3) + var4;
        } else {
            var8 = var1.id_0587 + var1.id_0713 * var2 + var4;
        }

        return var8;
    }

    private double Cls_282(Cls_438 var1, float var2, float var3, float var4, boolean var5, long var6) {
        double var8 = 0.0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var5) {
            var8 = var1.id_0587 + var1.id_0713 * (1.08F - var2) + var4;
        } else {
            var8 = var1.id_0587 + var1.id_0713 * (var2 + var3) + var4;
        }

        return var8;
    }

    private boolean id_0562() {
        return !this.id_0559.id_0179();
    }

    private float id_0703(Vector2f var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            float var2 = Math.max(1.0F, mc.method_22683().method_4486());
            return class_3532.method_15363(var1.x / var2, 0.0F, 1.0F);
        }
    }

    private boolean Cls_084() {
        return !this.id_0559.id_0179();
    }

    private static String[] ra64srz2r83mi6(String var0) {
        return var0.split("\u0005\u001c", -1);
    }

    private Cls_349 id_0717(Cls_349 var1, Cls_663 var2, int var3, Cls_438 var4, long var5) {
        return switch (var2.ordinal()) {
            case 1 -> {
                float var7 = 0.5F
                    + 0.5F
                        * (float)Math.sin(
                            (var5 + var4.id_0631 + var3 * (31L))
                                / 95.0
                        );
                yield var1.id_0248(
                    Cls_349.Cls_121, 0.18F + var7 * 0.32F
                );
            }
            case 2 -> Cls_349.Cls_121.id_0249(var1.id_0326());
            default -> var1;
        };
    }

    private float id_0704(Vector2f var1) {
        float var2 = Math.max(1.0F, mc.method_22683().method_4502());
        return class_3532.method_15363(1.0F - var1.y / var2, 0.0F, 1.0F);
    }

    private boolean id_0702(Vector2f var1) {
        return var1.x != 3.4028235E38F
            && var1.y != 3.4028235E38F
            && !Float.isNaN(var1.x)
            && !Float.isNaN(var1.y);
    }

    private static String id_0718(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static double id_0714(TrailsModule var0, double var1, double var3, double var5, double var7, float var9, double var10, double var12) {
        return var0.id_0715(var1, var3, var5, var7, var9, var10, var12);
    }

    private static boolean id_0637(Cls_214 var0) {
        return var0.id_0179();
    }

    private static class_1041 id_0646(class_310 var0) {
        return var0.method_22683();
    }

    private static void id_0710(class_284 var0, float var1) {
        var0.method_1251(var1);
    }

    private static String id_0719(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static double id_0673(class_1657 var0) {
        return var0.method_23318();
    }

    private static Cls_743 id_0687(Cls_575 var0) {
        return var0.id_0343();
    }

    private static int id_0709(int var0) {
        return Integer.reverse(var0);
    }

    private static boolean id_0638(Cls_214 var0) {
        return var0.id_0179();
    }

    private static String id_0720(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static float id_0712(float var0, float var1, float var2) {
        return class_3532.method_16439(var0, var1, var2);
    }

    private static String[] id_0663(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_0706(Cls_658 var0) {
        return var0.id_0525();
    }

    public static TrailsModule id_0721() {
        return ToggleSoundsModule;
    }

    private static class_1041 id_0645(class_310 var0) {
        return var0.method_22683();
    }

    private static class_5944 id_0707() {
        return RenderSystem.getShader();
    }

    private static String id_0708(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private float id_0670(float var1, float var2) {
        return var1 + this.Cls_818.nextFloat() * (var2 - var1);
    }

    public static double id_0671(double var0, double var2, double var4, int var6) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1687 == null) {
            return Double.longBitsToDouble(9221120237041090560L);
        }

        int var7 = class_3532.method_15357(var2);
        int var8 = var7 - Math.max(0, var6);

        for (int var9 = var7; var9 >= var8; var9--) {
            class_2338 var10 = class_2338.method_49637(var0, var9, var4);
            class_2680 var11 = mc.field_1687.method_8320(var10);
            class_265 var12 = var11.method_26220(mc.field_1687, var10);
            if (!var12.method_1110()) {
                return var10.method_10264() + var12.method_1105(class_2351.field_11052);
            }
        }

        return Double.longBitsToDouble(9221120237041090560L);
    }

    private static boolean id_0668(class_1657 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0.method_24828()) {
            return true;
        }

        double var1 = id_0671(
            var0.method_23317(), var0.method_5829().field_1322 + 0.25, var0.method_23321(), 2
        );
        return !Double.isNaN(var1) && Math.abs(var0.method_5829().field_1322 - var1) <= 0.35;
    }

    private static String id_0722(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static String id_0515(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static double id_0672(class_1657 var0) {
        return var0.method_23318();
    }

    private static void id_0705(int var0, int var1) {
        GL30.glBindFramebuffer(var0, var1);
    }

    private static Cls_349 id_0688() {
        return Cls_312.AutoToolModule();
    }

    private static String id_0692(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static String Cls_230(String var0, int var1, int var2, int var3) {
        return id_0641(var0, var1, var2, var3);
    }

    private static int id_0693(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_0641(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1791644915 ^ var2 - var5) + id_0625, 25) ^ id_0624 + var5 * 877295295);
        }

        return new String(var4);
    }

    private static boolean id_0635() {
        return Cls_834.id_0025();
    }

    private static boolean id_0636(class_1297 var0) {
        return var0.method_5805();
    }

    private static void id_0644(class_276 var0, int var1, int var2) {
        var0.method_1234(var1, var2);
    }

    private static void id_0695(TrailsModule var0) {
        var0.id_0643();
    }
}
