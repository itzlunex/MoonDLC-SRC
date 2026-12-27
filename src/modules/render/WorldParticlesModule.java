package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "World Particles", category = ModuleCategory.Cls_213, desc = "Animated ambient particles with block collisions")
public final class WorldParticlesModule extends ModuleBase {
    private static Cls_137[] id_7200 = new Cls_137[0];
    private final Cls_575 id_7201 = new Cls_575(this, "Particle Type");
    private final Cls_743 id_6461 = new Cls_743(this.id_7201, "Star");
    private final Cls_743 ViewModelModule = new Cls_743(this.id_7201, "Heart");
    private final Cls_743 id_7202 = new Cls_743(this.id_7201, "Bloom");
    private final Cls_743 id_6258 = new Cls_743(this.id_7201, "Snowflake");
    private final Cls_743 id_1062 = new Cls_743(this.id_7201, "Spark");
    private final Cls_743 id_7203 = new Cls_743(this.id_7201, "Rhombus");
    private final Cls_743 id_7204 = new Cls_743(this.id_7201, "Random");
    private final Cls_366 id_7205 = new Cls_366(this, "Amount")
        .id_0154(10.0F)
        .id_0155(300.0F)
        .id_0156(1.0F)
        .id_0157(90.0F);
    private final Cls_366 id_7206 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.75F)
        .id_0156(0.01F)
        .id_0157(0.22F);
    private final Cls_366 id_1087 = new Cls_366(this, "Speed")
        .id_0154(0.005F)
        .id_0155(0.12F)
        .id_0156(0.005F)
        .id_0157(0.03F);
    private final Cls_366 id_1974 = new Cls_366(this, "Gravity")
        .id_0154(0.0F)
        .id_0155(0.02F)
        .id_0156(0.001F)
        .id_0157(0.0F);
    private final Cls_366 id_7207 = new Cls_366(this, "Lifetime")
        .id_0154(3.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(14.0F)
        .id_4266("s");
    private final Cls_366 id_5897 = new Cls_366(this, "Spawn Distance")
        .id_0154(4.0F)
        .id_0155(32.0F)
        .id_0156(1.0F)
        .id_0157(13.0F);
    private final Cls_366 id_4009 = new Cls_366(this, "Maximum Distance")
        .id_0154(12.0F)
        .id_0155(96.0F)
        .id_0156(1.0F)
        .id_0157(38.0F);
    private final Cls_366 id_7044 = new Cls_366(this, "Vertical Range")
        .id_0154(2.0F)
        .id_0155(24.0F)
        .id_0156(1.0F)
        .id_0157(8.0F);
    private final Cls_366 id_7208 = new Cls_366(this, "Air Resistance")
        .id_0154(0.9F)
        .id_0155(1.0F)
        .id_0156(0.005F)
        .id_0157(0.985F);
    private final Cls_366 Cls_831 = new Cls_366(this, "Rotation Speed")
        .id_0154(0.0F)
        .id_0155(12.0F)
        .id_0156(0.5F)
        .id_0157(3.5F);
    private final Cls_214 id_7209 = new Cls_214(this, "Block Collision").id_0305(true);
    private final Cls_366 id_7210 = new Cls_366(this, "Bounciness", this::id_7211)
        .id_0154(0.1F)
        .id_0155(0.95F)
        .id_0156(0.05F)
        .id_0157(0.62F);
    private final Cls_366 id_7212 = new Cls_366(this, "Surface Friction", this::id_6142)
        .id_0154(0.4F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.82F);
    private final Cls_214 id_7213 = new Cls_214(this, "Glow").id_0305(true);
    private final Cls_366 id_7214 = new Cls_366(this, "Glow Strength", this::id_7215)
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.45F);
    private final Cls_575 Cls_108 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_7216 = new Cls_743(this.Cls_108, "Theme");
    private final Cls_743 id_0666 = new Cls_743(this.Cls_108, "Custom");
    private final Cls_743 id_7217 = new Cls_743(this.Cls_108, "Rainbow");
    private final Cls_208 id_7218 = new Cls_208(this, "Color", this::id_7219)
        .id_0303(
            new Cls_349(
                202.0F,
                167.0F,
                255.0F,
                255.0F
            )
        );
    private final ArrayList<Cls_629> id_7220 = new ArrayList<>(300);
    private final Cls_255<Cls_024> id_7221 = this::id_7222;
    private final Cls_255<Cls_657> id_7223 = this::id_6626;
    private static final int id_7224 = 326353009;
    private static final int id_7225 = -1685967009;

    @Override
    public void nt() {
        this.id_7220.clear();
    }

    @Override
    public void nc() {
        id_7227(this.id_7220);
    }

    private static int id_5254(float var0) {
        return Math.round(var0);
    }

    private int Cls_231() {
        int var1 = 0;

        if (this.id_7216.id_0328()) {
            var1 = Cls_312.AutoToolModule().Cls_623();
        } else {
            var1 = id_7229(this.id_7218).Cls_623();
        }

        return var1;
    }

    private static void id_7027() {
        Cls_834.id_0022();
    }

    private void id_6626(Cls_657 var1) {
        if (!this.id_7220.isEmpty()) {
            class_4184 var2 = var1.id_2095();
            if (var2 != null) {
                class_243 var3 = var2.method_19326();
                float var4 = (float)Math.toRadians(-var2.method_19330());
                float var5 = (float)Math.toRadians(var2.method_19329());
                Matrix4f var6 = var1.id_0335().method_23760().method_23761();
                float var7 = class_3532.method_15374(var4);
                float var8 = class_3532.method_15362(var4);
                float var9 = class_3532.method_15374(var5);
                float var10 = class_3532.method_15362(var5);
                int var11 = this.Cls_231();
                long var12 = System.currentTimeMillis();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.disableCull();

                try {
                    for (Cls_137 var17 : id_7200) {
                        this.id_7230(var17.id_2757, var1.id_0333(), var3, var6, var7, var8, var9, var10, var11, var12, var17, 1.0F);
                    }

                    if (this.id_7213.id_0179()) {
                        this.id_7230(Cls_137.id_0737.id_2757, var1.id_0333(), var3, var6, var7, var8, var9, var10, var11, var12, null, this.id_7214.id_0175());
                    }
                } catch (RuntimeException var21) {
                    Moondlc.id_0872.error("Unable to render World Particles.", var21);
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private static void id_7231(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        int var14
    ) {
        float var15 = (var14 >>> 16 & 255) / 255.0F;
        float var16 = (var14 >>> 8 & 255) / 255.0F;
        float var17 = (var14 & 255) / 255.0F;
        float var18 = (var14 >>> (24) & 255)
            / 255.0F;
        float var19 = class_3532.method_15374(var13);
        float var20 = id_7233(var13);
        id_7234(var0, var1, var2, var4, var6, -var12, var12, var8, var9, var10, var11, var19, var20, 0.0F, 1.0F, var15, var16, var17, var18);
        id_7235(var0, var1, var2, var4, var6, var12, var12, var8, var9, var10, var11, var19, var20, 1.0F, 1.0F, var15, var16, var17, var18);
        id_7234(var0, var1, var2, var4, var6, var12, -var12, var8, var9, var10, var11, var19, var20, 1.0F, 0.0F, var15, var16, var17, var18);
        id_7236(var0, var1, var2, var4, var6, -var12, -var12, var8, var9, var10, var11, var19, var20, 0.0F, 0.0F, var15, var16, var17, var18);
    }

    private boolean id_7211() {
        return !this.id_7209.id_0179();
    }

    private void id_7222(Cls_024 var1) {
        this.id_7237();
    }

    private void id_3171(int var1) {
        int var2 = 0;

        var2 = this.id_7220.size() - 1;
        while (var2 >= var1) {
            this.id_7220.remove(var2);
            var2--;
        }
    }

    private boolean id_6142() {
        return !this.id_7209.id_0179();
    }

    private boolean id_7215() {
        return !this.id_7213.id_0179();
    }

    private void id_7237() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            try {
                int var1 = Math.round(this.id_7205.id_0175());
                this.id_3171(var1);
                double var2 = Math.max(this.id_4009.id_0175(), this.id_5897.id_0175() + 2.0);
                double var4 = var2 * var2;
                double var6 = this.id_1087.id_0175();
                double var8 = Math.max(0.035, var6 * 2.6);
                double var10 = this.id_1974.id_0175();
                double var12 = this.id_7208.id_0175();
                double var14 = this.Cls_831.id_0175();
                int var16 = Math.max(20, Math.round(this.id_7207.id_0175() * 20.0F));
                class_243 var17 = mc.field_1724.method_19538();
                Iterator var18 = this.id_7220.iterator();

                while (var18.hasNext()) {
                    Cls_629 var19 = (Cls_629)var18.next();
                    if (var19.id_7240(
                        mc.field_1687,
                        mc.field_1724,
                        var17.field_1352,
                        var17.field_1351,
                        var17.field_1350,
                        var4,
                        var6,
                        var8,
                        var10,
                        var12,
                        var14,
                        this.id_7209.id_0179(),
                        this.id_7210.id_0175(),
                        this.id_7212.id_0175()
                    )) {
                        var18.remove();
                    }
                }

                int var22 = var1 - this.id_7220.size();

                for (int var20 = 0; var20 < Math.min(var22, 12); var20++) {
                    this.id_7241(var17, var16);
                }
            } catch (RuntimeException var21) {
                this.id_7220.clear();
                Moondlc.id_0872.error("Unable to update World Particles; the particle cache was cleared.", var21);
            }
        } else {
            this.id_7220.clear();
        }
    }

    private boolean id_7219() {
        return !this.id_0666.id_0328();
    }

    private void id_7241(class_243 var1, int var2) {
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        double var24 = 0.0;

        if (Cls_834.id_0021()) {
            ThreadLocalRandom var3 = id_7242();
            var4 = this.id_5897.id_0175();
            var6 = var3.nextDouble(var4 * 0.45, var4);
            var8 = var3.nextDouble(0.0, 6.283185307179586);
            var10 = this.id_1087.id_0175();
            var12 = var3.nextDouble(0.0, 6.283185307179586);
            var14 = var1.field_1352 + Math.cos(var8) * var6;
            var16 = var1.field_1351
                + var3.nextDouble(
                    2.0,
                    this.id_7044.id_0175() + 2.0
                );
            var18 = var1.field_1350 + Math.sin(var8) * var6;
            var20 = Math.cos(var12) * var10;
            var22 = var3.nextDouble(
                -var10 * 0.25,
                var10 * 0.55
            );
            var24 = id_7244(var12) * var10;
            this.id_7220
                .add(
                    new Cls_629(
                        id_7245(this, var3),
                        var14,
                        var16,
                        var18,
                        var20,
                        var22,
                        var24,
                        id_7246(
                            var3,
                            0.75F,
                            1.25F
                        ),
                        var3.nextFloat(0.0F, 360.0F),
                        id_7247(var3, -1.0F, 1.0F),
                        var3.nextFloat(0.0F, 6.2831855F),
                        var2
                    )
                );
            return;
        }

        id_7027();
        throw null;
    }

    private Cls_137 id_7248(ThreadLocalRandom var1) {
        Cls_137 var2 = null;

        if (this.id_7204.id_0328()) {
            var2 = id_7200[var1.nextInt(id_7200.length)];
        } else if (this.ViewModelModule.id_0328()) {
            var2 = Cls_137.Cls_739;
        } else if (!this.id_7202.id_0328()) {
            if (!this.id_6258.id_0328()) {
                if (!this.id_1062.id_0328()) {
                    if (this.id_7203.id_0328()) {
                        var2 = Cls_137.id_2756;
                    } else {
                        var2 = Cls_137.id_2752;
                    }
                } else {
                    var2 = Cls_137.id_2755;
                }
            } else {
                var2 = Cls_137.id_2754;
            }
        } else {
            var2 = Cls_137.id_2753;
        }

        return var2;
    }

    private void id_7230(
        class_2960 var1,
        float var2,
        class_243 var3,
        Matrix4f var4,
        float var5,
        float var6,
        float var7,
        float var8,
        int var9,
        long var10,
        Cls_137 var12,
        float var13
    ) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, var1);
        class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

        for (Cls_629 var16 : this.id_7220) {
            if (var12 == null || var16.id_7249 == var12) {
                float var17 = var16.id_7250() * var13;
                if (!(var17 <= 0.01F)) {
                    double var18 = id_7251(var16.id_4410, var16.id_5695, var2) - var3.field_1352;
                    double var20 = id_7251(var16.id_1885, var16.id_4241, var2) - var3.field_1351;
                    double var22 = id_7251(var16.Cls_277, var16.Cls_750, var2) - var3.field_1350;
                    float var24 = 0.92F + 0.08F * class_3532.method_15374(var16.id_7252 * 0.22F + var16.Cls_358);
                    float var25 = this.id_7206.id_0175() * var16.id_7253 * var24 * 0.5F;
                    int var26 = this.id_0478(var9, var16, var10, var17);
                    id_7231(var14, var4, var18, var20, var22, var5, var6, var7, var8, var25, var16.id_7254, var26);
                }
            }
        }

        class_9801 var27 = var14.method_60794();
        if (var27 != null) {
            class_286.method_43433(var27);
        }
    }

    private int id_0478(int var1, Cls_629 var2, long var3, float var5) {
        int var6 = var1;
        if (this.id_7217.id_0328()) {
            float var7 = (var2.Cls_819 + (float)var3 * 8.0E-5F) % 1.0F;
            var6 = Color.HSBtoRGB(var7, 0.72F, 1.0F);
        }

        int var11 = var6 >>> 24 & (255);
        int var8 = class_3532.method_15340(id_5254(var11 * var5), 0, 255);
        int var15 = var8 << 24 | var6 & (16777215);
        if (Cls_834.id_0661() == 0) {
            var15 ^= 65244;
        }

        return var15;
    }

    private static void id_7227(ArrayList var0) {
        var0.clear();
    }

    private static float id_7233(float var0) {
        return class_3532.method_15362(var0);
    }

    private static Cls_137 id_7245(WorldParticlesModule var0, ThreadLocalRandom var1) {
        return var0.id_7248(var1);
    }

    private static String[] id_7239(String var0) {
        return var0.split("\u0005\u000f", -1);
    }

    private static String id_7255(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1200044261 ^ var2 - var5) + id_7225, 16) ^ id_7224 + var5 * -1631244775);
        }

        return new String(var4);
    }

    private static float id_7247(ThreadLocalRandom var0, float var1, float var2) {
        return var0.nextFloat(var1, var2);
    }

    private static double id_7251(double var0, double var2, float var4) {
        return var0 + (var2 - var0) * var4;
    }

    private static void id_7234(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19,
        float var20,
        float var21
    ) {
        float var22 = var8 * var15 - var9 * var14;
        float var23 = var8 * var14 + var9 * var15;
        float var24 = var23 * var13;
        float var25 = var23 * var12;
        float var26 = var22 * var11 + var25 * var10;
        float var27 = -var22 * var10 + var25 * var11;
        var0.method_22918(var1, (float)var2 + var26, (float)var4 + var24, (float)var6 + var27)
            .method_22913(var16, var17)
            .method_22915(var18, var19, var20, var21);
    }

    private static float id_7246(ThreadLocalRandom var0, float var1, float var2) {
        return var0.nextFloat(var1, var2);
    }

    private static double id_7244(double var0) {
        return Math.sin(var0);
    }

    private static Cls_349 id_7229(Cls_208 var0) {
        return var0.id_0337();
    }

    private static void id_7235(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19,
        float var20,
        float var21
    ) {
        id_7234(var0, var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21);
    }

    private static ThreadLocalRandom id_7242() {
        return ThreadLocalRandom.current();
    }

    private static void id_7236(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19,
        float var20,
        float var21
    ) {
        id_7234(var0, var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21);
    }
}
