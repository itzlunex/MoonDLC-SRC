package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Particles", category = ModuleCategory.Cls_213, desc = "Creates particles when you hit or get hit")
public class HitParticlesModule extends ModuleBase {
    private final Cls_575 id_2905 = new Cls_575(this, "Mode");
    private final Cls_743 id_2145 = new Cls_743(this.id_2905, "Orbiz");
    private final Cls_743 id_1729 = new Cls_743(this.id_2905, "Stars");
    private final Cls_743 id_2906 = new Cls_743(this.id_2905, "Hearts");
    private final Cls_743 id_2907 = new Cls_743(this.id_2905, "Bloom");
    public final Cls_208 id_2908 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                255.0F,
                100.0F,
                100.0F,
                255.0F
            )
        );
    private final Cls_366 id_2909 = new Cls_366(this, "Count")
        .id_0154(3.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(15.0F);
    private final Cls_366 id_2910 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.25F);
    public final Cls_366 id_2911 = new Cls_366(this, "Lifetime")
        .id_0154(0.5F)
        .id_0155(3.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    private final Cls_366 id_2912 = new Cls_366(this, "Spread")
        .id_0154(0.02F)
        .id_0155(0.15F)
        .id_0156(0.01F)
        .id_0157(0.08F);
    public final Cls_366 id_2913 = new Cls_366(this, "Gravity")
        .id_0154(0.005F)
        .id_0155(0.03F)
        .id_0156(0.001F)
        .id_0157(0.015F);
    public final Cls_366 id_2914 = new Cls_366(this, "Fade Speed")
        .id_0154(0.3F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    public final Cls_214 id_2915 = new Cls_214(this, "Color Animation").id_0305(false);
    private final CopyOnWriteArrayList<Cls_632> id_0750 = new CopyOnWriteArrayList<>();
    private int id_2694 = -1;
    private final Cls_255<Cls_048> id_2916 = this::id_2917;
    private final Cls_255<Cls_832> id_2918 = this::id_2919;
    private final Cls_255<Cls_657> id_1512 = this::id_2920;
    private static final int id_1035 = -1663413067;
    private static final int id_2921 = 577110463;

    @Override
    public void nc() {
        this.id_0750.clear();
        this.id_2694 = -1;
    }

    private void id_2924() {
        for (Cls_632 var2 : this.id_0750) {
            if (var2.id_2925()) {
                this.id_0750.remove(var2);
            }
        }
    }

    private void id_2927(class_4587 var1, Cls_632 var2, float var3) {
        double var4 = this.id_2928(var2.id_2929, var2.id_2930, var3) - mc.field_1773.method_19418().method_19326().field_1352;
        double var6 = this.id_2928(var2.id_2931, var2.id_0517, var3) - mc.field_1773.method_19418().method_19326().field_1351 + 0.1;
        double var8 = this.id_2928(var2.id_2932, var2.id_0852, var3) - mc.field_1773.method_19418().method_19326().field_1350;
        float var10 = var2.Cls_789();
        if (!(var10 <= 0.001F)) {
            Color var11 = var2.id_2933(var10 * 0.4F);
            var1.method_22903();
            var1.method_22904(var4, var6, var8);
            var1.method_22905(this.id_2910.id_0175(), this.id_2910.id_0175(), this.id_2910.id_0175());
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53876);
            Matrix4f var12 = var1.method_23760().method_23761();

            for (double var16 : new double[]{0.3, 0.5, 0.7}) {
                class_287 var18 = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);

                for (int var19 = 0; var19 <= 20; var19++) {
                    float var20 = (float)(Math.sin(var19 * 56.548656F / 180.0F) * var16);
                    float var21 = (float)(Math.cos(var19 * 56.548656F / 180.0F) * var16);
                    var18.method_22918(var12, var20, var21, 0.0F)
                        .method_22915(var11.getRed() / 255.0F, var11.getGreen() / 255.0F, var11.getBlue() / 255.0F, var11.getAlpha() / 255.0F);
                }

                class_286.method_43433(var18.method_60800());
            }

            RenderSystem.disableBlend();
            var1.method_22909();
        }
    }

    private void id_2934(class_4587 var1, Cls_632 var2, float var3) {
        double var4 = this.id_2928(var2.id_2929, var2.id_2930, var3) - mc.field_1773.method_19418().method_19326().field_1352;
        double var6 = this.id_2928(var2.id_2931, var2.id_0517, var3) - mc.field_1773.method_19418().method_19326().field_1351 + 0.1;
        double var8 = this.id_2928(var2.id_2932, var2.id_0852, var3) - mc.field_1773.method_19418().method_19326().field_1350;
        float var10 = var2.Cls_789();
        if (!(var10 <= 0.001F)) {
            Color var11 = var2.id_2933(var10);
            float var12 = this.id_2910.id_0175() / 2.0F;
            var1.method_22903();
            var1.method_22904(var4, var6, var8);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var2.id_2935));
            Matrix4f var13 = var1.method_23760().method_23761();
            class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var14.method_22918(var13, -var12, var12, 0.0F)
                .method_22913(0.0F, 1.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.method_22918(var13, var12, var12, 0.0F)
                .method_22913(1.0F, 1.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.method_22918(var13, var12, -var12, 0.0F)
                .method_22913(1.0F, 0.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.method_22918(var13, -var12, -var12, 0.0F)
                .method_22913(0.0F, 0.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            class_286.method_43433(var14.method_60800());
            var1.method_22909();
        }
    }

    private void id_2917(Cls_048 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_0453() instanceof class_1309 var2 && var2.method_5805()) {
            this.id_2936(var2.method_19538().method_1031(0.0, var2.method_17682() / 2.0, 0.0));
        }
    }

    private void id_2936(class_243 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        int var3 = Math.round(this.id_2909.id_0175());
        float var4 = this.id_2912.id_0175();

        for (int var5 = 0; var5 < var3; var5++) {
            this.id_0750
                .add(
                    new Cls_632(
                        this,
                        var1.field_1352,
                        var1.field_1351,
                        var1.field_1350,
                        var2.nextDouble(-var4, var4),
                        var2.nextDouble(-var4, var4),
                        var2.nextDouble(-var4, var4),
                        var2.nextFloat(0.0F, 360.0F),
                        id_2937(var2, 20.0F, 80.0F),
                        this.id_0750.size()
                    )
                );
        }
    }

    private void id_2920(Cls_657 var1) {
        this.id_2939(var1);
    }

    private void id_2939(Cls_657 var1) {
        if (!this.id_0750.isEmpty() && mc.field_1773 != null && mc.field_1773.method_19418() != null) {
            if (this.id_2145.id_0328()) {
                for (Cls_632 var6 : this.id_0750) {
                    this.id_2927(var1.id_0335(), var6, var1.id_0333());
                }
            } else {
                class_2960 var2;
                if (this.id_2906.id_0328()) {
                    var2 = Moondlc.id("images/particles/heart.png");
                } else if (this.id_2907.id_0328()) {
                    var2 = Moondlc.id("images/particles/bloom.png");
                } else {
                    var2 = Moondlc.id("images/particles/star.png");
                }

                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(class_10142.field_53880);
                RenderSystem.setShaderTexture(0, var2);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                for (Cls_632 var4 : this.id_0750) {
                    this.id_2934(var1.id_0335(), var4, var1.id_0333());
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }

    private double id_2928(double var1, double var3, float var5) {
        return var1 + (var3 - var1) * var5;
    }

    private void id_2919(Cls_832 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_2924();
        if (mc.field_1724 != null && mc.field_1724.field_6235 == 10 && mc.field_1724.field_6012 != this.id_2694) {
            this.id_2694 = mc.field_1724.field_6012;
            this.id_2936(
                mc.field_1724
                    .method_19538()
                    .method_1031(0.0, mc.field_1724.method_17682() / 2.0, 0.0)
            );
        }
    }

    private static float id_2937(ThreadLocalRandom var0, float var1, float var2) {
        return var0.nextFloat(var1, var2);
    }

    private static String id_2941(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1049216966) + id_1035 ^ Integer.reverse(var2 + var5 * -1775601981), 4) - id_2921);
        }

        return new String(var4);
    }

    private static String[] y6vhdqzp(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private static String[] id_2926(String var0) {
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
