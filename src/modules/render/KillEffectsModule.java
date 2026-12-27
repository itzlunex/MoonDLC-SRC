package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@ModuleInfo(name = "Kill Effects", category = ModuleCategory.Cls_213, desc = "Displays lightning, particle bursts, or a 3D voxel Soul assembling from particles when targets die")
public class KillEffectsModule extends ModuleBase {
    private static Random id_7073 = new Random();
    private static class_2960 id_7074 = us.movy.moondlc.Moondlc.id("images/bloom.png");
    private static class_2960 id_7075 = us.movy.moondlc.Moondlc.id("images/star.png");
    private static class_2960 id_3281 = us.movy.moondlc.Moondlc.id("textures/images/particles/lightning.png");
    public final Cls_575 id_7076 = new Cls_575(this, "Mode");
    public final Cls_743 id_7077 = new Cls_743(this.id_7076, "Particles");
    public final Cls_743 id_7078 = new Cls_743(this.id_7076, "Lightning");
    public final Cls_743 id_7079 = new Cls_743(this.id_7076, "Soul").id_1416();
    public final Cls_214 id_7080 = new Cls_214(this, "Trigger on Hit").id_0305(false);
    public final Cls_208 id_3191 = new Cls_208(this, "Color 1")
        .id_0303(
            new Cls_349(
                120.0F,
                180.0F,
                255.0F,
                255.0F
            )
        );
    public final Cls_208 id_7081 = new Cls_208(this, "Color 2", this::id_7082)
        .id_0303(
            new Cls_349(
                220.0F,
                130.0F,
                255.0F,
                255.0F
            )
        );
    public final Cls_366 id_7083 = new Cls_366(this, "Particle Size", this::id_7084)
        .id_0154(0.01F)
        .id_0155(0.25F)
        .id_0156(0.005F)
        .id_0157(0.06F);
    public final Cls_366 Cls_717 = new Cls_366(this, "Count", this::id_6014)
        .id_0154(40.0F)
        .id_0155(800.0F)
        .id_0156(20.0F)
        .id_0157(280.0F);
    public final Cls_366 Cls_610 = new Cls_366(this, "Lifetime", this::id_7085)
        .id_0154(800.0F)
        .id_0155(6000.0F)
        .id_0156(100.0F)
        .id_0157(2600.0F);
    public final Cls_366 id_7086 = new Cls_366(this, "Flight Duration", this::id_7087)
        .id_0154(0.15F)
        .id_0155(0.65F)
        .id_0156(0.05F)
        .id_0157(0.3F);
    public final Cls_366 id_7088 = new Cls_366(this, "Spread / Burst", this::id_7089)
        .id_0154(0.02F)
        .id_0155(0.25F)
        .id_0156(0.01F)
        .id_0157(0.08F);
    public final Cls_366 id_7090 = new Cls_366(this, "Soul Float Speed", this::id_2058)
        .id_0154(0.0F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(0.45F);
    public final Cls_366 id_4931 = new Cls_366(this, "Glow Intensity", this::id_6999)
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(0.6F);
    public final Cls_214 id_2395 = new Cls_214(this, "Gravity", this::id_7091).id_0305(true);
    private final List<id_6582> id_6207 = new CopyOnWriteArrayList<>();
    private final List<id_3908> id_7092 = new CopyOnWriteArrayList<>();
    private final List<id_7114> id_0253 = new CopyOnWriteArrayList<>();
    private final Cls_813 Cls_481;
    private final Cls_813 id_7093;
    private final Cls_813 id_7094;
    private final Int2LongOpenHashMap id_7095;
    private final Cls_255<Cls_048> id_6268;
    private final Cls_255<Cls_235> id_6354;
    private final Cls_255<Cls_261> id_7096;
    private final Cls_255<Cls_024> id_7097;
    private final Cls_255<Cls_657> Cls_253;
    private static final int Cls_190 = 345006385;
    private static final int id_7098 = 1378776290;

    public KillEffectsModule() {
        this.Cls_481 = new Cls_813(id_7074);
        this.id_7093 = new Cls_813(id_7075);
        this.id_7094 = new Cls_813(id_3281);
        this.id_7095 = new Int2LongOpenHashMap();
        this.id_6268 = this::id_7100;
        this.id_6354 = this::id_7101;
        this.id_7096 = this::Cls_780;
        this.id_7097 = this::id_2720;
        this.Cls_253 = this::id_7102;
    }

    @Override
    public void nc() {
        this.id_6207.clear();
        this.id_7092.clear();
        this.id_0253.clear();
        this.id_7095.clear();
    }

    private static String id_7105(String var0, int var1, int var2, int var3) {
        return id_7106(var0, var1, var2, var3);
    }

    private void id_7107(class_243 var1, float var2, int var3, Cls_349 var4, long var5, boolean var7, boolean var8) {
        for (int var9 = 0; var9 < var3; var9++) {
            double var10 = id_7073.nextDouble()
                * 3.141592653589793
                * 2.0;
            double var12 = Math.acos(2.0 * id_7073.nextDouble() - 1.0);
            double var14 = var2 * Math.cbrt(id_7073.nextDouble());
            double var16 = var14 * Math.sin(var12) * Math.cos(var10);
            double var18 = var14 * Math.cos(var12);
            double var20 = var14 * Math.sin(var12) * Math.sin(var10);
            double var22 = var8
                ? 0.032
                : (
                    var7
                        ? 0.046
                        : 0.024
                );
            double var24 = (id_7073.nextDouble() - 0.5) * var22;
            double var26 = var8
                ? 0.012
                    + id_7073.nextDouble() * 0.018
                : (
                    var7
                        ? 0.026
                            + id_7073.nextDouble() * 0.04
                        : (id_7073.nextDouble() - 0.5)
                            * 0.02
                );
            double var28 = (id_7073.nextDouble() - 0.5) * var22;
            this.id_7108(var1, var16, var18, var20, var24, var26, var28, var4, var5, var7, var8);
        }
    }

    private void Cls_780(Cls_261 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (var1.id_1704() instanceof class_2663 var2
                && var2.method_11470() == 3
                && var2.method_11469(mc.field_1687) instanceof class_1309 var4
                && var4 != mc.field_1724) {
                this.id_6619(var4);
            }
        }
    }

    private static float Cls_099(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static int Cls_749(int var0) {
        return Integer.reverse(var0);
    }

    private boolean id_7084() {
        return this.id_7076.id_0172(this.id_7078);
    }

    private void id_7100(Cls_048 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_7080.id_0179()) {
            if (var1.id_0453() instanceof class_1309 var2 && var2 != mc.field_1724) {
                this.id_6619(var2);
            }
        }
    }

    private static String[] rht9vu8jn2dxmj(String var0) {
        return var0.split("\u0001\u0017", -1);
    }

    private void id_1728(class_1309 var1, Cls_349 var2) {
        class_243 var3 = var1.method_19538();
        float var4 = var1 instanceof class_1657 ? 0.6F : var1.method_17681();
        float var5 = var1 instanceof class_1657 ? 1.8F : var1.method_17682();
        int var6 = Math.max(12, Math.round(this.Cls_717.id_0175()));
        long var7 = Math.max(200L, Math.round(this.Cls_610.id_0175()));
        boolean var9 = this.id_2395.id_0179();
        this.id_7107(
            var3.method_1031(0.0, var5 - 0.18F, 0.0),
            var4 * 0.36F,
            var6 / (7),
            var2,
            var7,
            var9,
            false
        );
        this.id_7109(
            var3,
            var4 * 0.48F,
            var5 * 0.9F,
            var6 / 2,
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(var4 * 0.44F, var5 * 0.75F, 0.0),
            var4 * 0.18F,
            var5 * 0.32F,
            var6 / 8,
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(
                -var4 * 0.44F,
                var5 * 0.75F,
                0.0
            ),
            var4 * 0.18F,
            var5 * 0.32F,
            var6 / (8),
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(
                var4 * 0.16F,
                var5 * 0.42F,
                0.0
            ),
            var4 * 0.16F,
            var5 * 0.42F,
            var6 / (7),
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(-var4 * 0.16F, var5 * 0.42F, 0.0),
            var4 * 0.16F,
            var5 * 0.42F,
            var6 / 7,
            var2,
            var7,
            var9
        );
        this.id_7107(
            var3.method_1031(0.0, var5 * 0.58F, 0.0),
            var4 * 0.42F,
            var6 / (6),
            var2,
            Math.round((float)var7 * 0.8F),
            false,
            true
        );
    }

    private void id_6996(class_1309 var1, Cls_349 var2, Cls_349 var3) {
        class_243 var4 = var1.method_19538();
        float var5 = var1 instanceof class_1657 ? 0.6F : var1.method_17681();
        float var6 = var1 instanceof class_1657 ? 1.8F : var1.method_17682();
        float var7 = var1.field_6283 != 0.0F ? var1.field_6283 : var1.method_36454();
        int var8 = Math.max(30, Math.round(this.Cls_717.id_0175()));
        long var9 = Math.max(800L, Math.round(this.Cls_610.id_0175()));
        float var11 = this.id_7083.id_0175();
        float var12 = this.id_7088.id_0175();
        boolean var13 = this.id_2395.id_0179();
        List<id_1523> var14 = id_7111(var1);
        float var15 = 0.0F;

        for (id_1523 var17 : var14) {
            var15 += var17.id_7112;
        }

        float var47 = (float)Math.toRadians(var7);
        float var48 = class_3532.method_15374(var47);
        float var18 = class_3532.method_15362(var47);

        for (int var19 = 0; var19 < var8; var19++) {
            float var20 = (float)var19 / var8;
            float var21 = id_7073.nextFloat() * var15;
            id_1523 var22 = (id_1523)var14.get(0);
            float var23 = 0.0F;

            for (id_1523 var25 : var14) {
                var23 += var25.id_7112;
                if (var21 <= var23) {
                    var22 = var25;
                    break;
                }
            }

            class_243 var49 = var22.id_7113();
            float var50 = (float)(var49.field_1352 * var18 - var49.field_1350 * var48);
            float var26 = (float)var49.field_1351;
            float var27 = (float)(var49.field_1352 * var48 + var49.field_1350 * var18);
            double var28 = var12
                * (
                    0.6000000238418579
                        + id_7073.nextDouble() * 0.800000011920929
                );
            double var30 = (id_7073.nextDouble() - 0.5)
                * var28
                * 2.0;
            double var32 = var13
                ? 0.035
                    + id_7073.nextDouble() * 0.055
                : (id_7073.nextDouble() - 0.5)
                    * var28
                    * 1.5;
            double var34 = (id_7073.nextDouble() - 0.5)
                * var28
                * 2.0;
            double var36 = var4.field_1352
                + (id_7073.nextDouble() - 0.5)
                    * var5
                    * 0.7;
            double var38 = var4.field_1351 + id_7073.nextDouble() * var6;
            double var40 = var4.field_1350
                + (id_7073.nextDouble() - 0.5)
                    * var5
                    * 0.7;
            class_2960 var42 = var19 % 3 == 0 ? id_7074 : id_7075;
            long var43 = var9 + id_7073.nextInt(300);
            this.id_0253.add(new id_7114(this, var4, var36, var38, var40, var50, var26, var27, var30, var32, var34, var2, var3, var20, var13, var43, var11, var42));
        }
    }

    private void id_7109(class_243 var1, float var2, float var3, int var4, Cls_349 var5, long var6, boolean var8) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        for (int var9 = 0; var9 < var4; var9++) {
            double var10 = (id_7073.nextDouble() - 0.5)
                * var2
                * 2.0;
            double var12 = id_7073.nextDouble() * var3;
            double var14 = (id_7073.nextDouble() - 0.5)
                * var2
                * 1.4;
            double var16 = (id_7073.nextDouble() - 0.5)
                * (
                    var8
                        ? 0.04
                        : 0.022
                );
            double var18 = var8
                ? 0.024
                    + id_7073.nextDouble() * 0.036
                : (id_7073.nextDouble() - 0.5)
                    * 0.02;
            double var20 = (id_7073.nextDouble() - 0.5)
                * (
                    var8
                        ? 0.04
                        : 0.022
                );
            this.id_7108(var1, var10, var12, var14, var16, var18, var20, var5, var6, var8, false);
        }
    }

    private void id_7110(class_243 var1, class_243 var2, float var3, float var4, int var5, Cls_349 var6, long var7, boolean var9) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        class_243 var10 = var1.method_1019(var2);

        for (int var11 = 0; var11 < var5; var11++) {
            double var12 = (id_7073.nextDouble() - 0.5)
                * var3
                * 2.0;
            double var14 = -id_7073.nextDouble() * var4;
            double var16 = (id_7073.nextDouble() - 0.5)
                * var3
                * 2.0;
            double var18 = (id_7073.nextDouble() - 0.5)
                * (
                    var9
                        ? 0.032
                        : 0.018
                );
            double var20 = var9
                ? 0.018
                    + id_7073.nextDouble() * 0.028
                : (id_7073.nextDouble() - 0.5)
                    * 0.016;
            double var22 = (id_7073.nextDouble() - 0.5)
                * (
                    var9
                        ? 0.032
                        : 0.018
                );
            this.id_7108(var10, var12, var14, var16, var18, var20, var22, var6, var7, var9, false);
        }
    }

    private static double id_7115(double var0, double var2, double var4) {
        return var0 + (var2 - var0) * var4;
    }

    private static int id_7116(int var0, int var1, float var2) {
        var2 = class_3532.method_15363(var2, 0.0F, 1.0F);
        int var3 = var0 >> (24) & 255;
        int var4 = var0 >> (16) & 255;
        int var5 = var0 >> (8) & (255);
        int var6 = var0 & (255);
        int var7 = var1 >> (24) & 255;
        int var8 = var1 >> 16 & 255;
        int var9 = var1 >> 8 & (255);
        int var10 = var1 & (255);
        int var11 = (int)(var3 + (var7 - var3) * var2);
        int var12 = (int)(var4 + (var8 - var4) * var2);
        int var13 = (int)(var5 + (var9 - var5) * var2);
        int var14 = (int)(var6 + (var10 - var6) * var2);
        return var11 << 24 | var12 << (16) | var13 << 8 | var14;
    }

    private static int id_7117(int var0, float var1) {
        int var2 = class_3532.method_15340(
            Math.round((var0 >> 24 & 255) * class_3532.method_15363(var1, 0.0F, 1.0F)),
            0,
            255
        );
        return var2 << (24) | var0 & (16777215);
    }

    private static float id_7118(float var0) {
        var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
        return var0 < 0.5F
            ? 4.0F * var0 * var0 * var0
            : 1.0F
                - (float)Math.pow(
                        -2.0F * var0 + 2.0F, 3.0
                    )
                    / 2.0F;
    }

    private void id_7108(
        class_243 var1, double var2, double var4, double var6, double var8, double var10, double var12, Cls_349 var14, long var15, boolean var17, boolean var18
    ) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        class_2960 var19 = !var18 && !id_7073.nextBoolean() ? id_7075 : id_7074;
        float var20 = this.id_7083.id_0175();
        float var21 = (var18 ? 1.15F : 0.95F)
            * var20
            * (0.85F + id_7073.nextFloat() * 0.3F);
        this.id_6207
            .add(
                new id_6582(
                    this,
                    var1.method_1031(var2, var4, var6),
                    var8,
                    var10,
                    var12,
                    var14.id_0249(var18 ? 180.0F : 255.0F),
                    var17,
                    var15 + id_7073.nextInt(350),
                    var21,
                    var19
                )
            );
    }

    private static float id_7119(float var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
            return 1.0F - (float)Math.pow(1.0 - var0, 3.0);
        }
    }

    private static Cls_349 id_0823(Cls_208 var0) {
        return var0.id_0337();
    }

    private static void id_0736(KillEffectsModule var0, class_1309 var1, Cls_349 var2) {
        var0.Cls_253(var1, var2);
    }

    private static int id_7121(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_0979(KillEffectsModule var0, class_1309 var1, Cls_349 var2) {
        var0.id_1728(var1, var2);
    }

    private static String id_7125(String var0, int var1, int var2, int var3) {
        return id_7106(var0, var1, var2, var3);
    }

    private static boolean id_7127(Cls_575 var0, Cls_743 var1) {
        return var0.id_0172(var1);
    }

    private static int id_7128(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_7131(Cls_575 var0, Cls_743 var1) {
        return var0.id_0172(var1);
    }

    private static String id_7135(String var0, int var1, int var2, int var3) {
        return id_7106(var0, var1, var2, var3);
    }

    private static String id_7136(class_1299 var0) {
        return var0.toString();
    }

    private static float id_7137(class_1309 var0) {
        return var0.method_17682();
    }

    private static int id_7138(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_7106(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -347340828 ^ var2 - var5) + id_7098, 13) ^ Cls_190 + var5 * 1238375803);
        }

        return new String(var4);
    }

    private static int id_7139(class_1309 var0) {
        return var0.method_5628();
    }

    private static class_1299 id_7140(class_1309 var0) {
        return var0.method_5864();
    }

    private boolean id_7082() {
        return this.id_7076.id_0172(this.id_7078);
    }

    private void Cls_253(class_1309 var1, Cls_349 var2) {
        class_243 var3 = var1.method_19538().method_1031(0.0, 0.1, 0.0);
        float var4 = var1 instanceof class_1657 ? 1.8F : var1.method_17682();
        float var5 = var1 instanceof class_1657 ? 0.6F : var1.method_17681();
        this.id_7092.add(new id_3908(this, var3, var4, var2));
        int var6 = Math.max(18, Math.round(this.Cls_717.id_0175() * 0.3F));
        this.id_7107(
            var3.method_1031(0.0, var4 * 0.7F, 0.0),
            var5 * 0.5F,
            var6,
            var2,
            Math.round(this.Cls_610.id_0175() * 0.55F),
            false,
            true
        );
    }

    private boolean id_6014() {
        return this.id_7076.id_0172(this.id_7078);
    }

    private boolean id_7085() {
        return this.id_7076.id_0172(this.id_7078);
    }

    private boolean id_7087() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_7076.id_0172(this.id_7079);
        }
    }

    private boolean id_7089() {
        return !this.id_7076.id_0172(this.id_7079);
    }

    private boolean id_2058() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_7076.id_0172(this.id_7079);
        }
    }

    private void id_7102(Cls_657 var1) {
        if (!this.id_6207.isEmpty() || !this.id_7092.isEmpty() || !this.id_0253.isEmpty()) {
            class_4587 var2 = var1.id_0335();
            class_4184 var3 = mc.field_1773.method_19418();
            float var4 = var1.id_0333();
            float var5 = this.id_7090.id_0175();
            float var6 = this.id_7086.id_0175();
            float var7 = this.id_4931.id_0175();
            this.Cls_481.Cls_834();
            this.id_7093.Cls_834();
            this.id_7094.Cls_834();

            for (id_3908 var9 : this.id_7092) {
                var9.id_2801(var3, var4, this.Cls_481, this.id_7093, this.id_7094);
            }

            this.id_7092.removeIf(id_3908::id_7143);

            for (id_6582 var17 : this.id_6207) {
                var17.id_7144();
                var17.id_7145(var3, var4, this.Cls_481, this.id_7093);
            }

            this.id_6207.removeIf(id_6582::id_7146);

            for (id_7114 var18 : this.id_0253) {
                var18.id_7147(var5, var6);
                var18.id_5712(var3, var4, var5, var6, var7, this.Cls_481, this.id_7093);
            }

            this.id_0253.removeIf(id_7114::id_7148);
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            Quaternionf var16 = var3.method_23767();
            Vector3f var19 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var16);
            Vector3f var10 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var16);
            Matrix4f var11 = var2.method_23760().method_23761();
            this.Cls_481.id_7149(var11, var19, var10);
            this.id_7093.id_7149(var11, var19, var10);
            this.id_7094.id_7149(var11, var19, var10);
            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    private static List<id_1523> id_7111(class_1309 var0) {
        ArrayList var1 = new ArrayList();
        String var2 = id_7136(id_7140(var0)).toLowerCase();
        float var3 = id_7137(var0);
        float var4 = var0.method_17681();
        if (!(var0 instanceof class_1657) && !var2.contains("player")) {
            float var18 = Math.max(0.35F, var3 / 1.95F);
            if (var2.contains("zombie") || var2.contains("drowned") || var2.contains("husk")) {
                float var25 = 0.5F * var18;
                float var31 = 0.5F * var18;
                float var37 = 0.75F * var18;
                float var42 = Float.intBitsToFloat(id_7128(-402653181, 28)) * var18;
                float var47 = 0.22F * var18;
                float var52 = 0.55F * var18;
                float var57 = 0.75F * var18;
                float var61 = var57;
                float var63 = var61 + var37;
                float var15 = var63 + var25;
                var1.add(
                    new id_1523(
                        -var25 / 2.0F, var63, -var25 / 2.0F, var25 / 2.0F, var15, var25 / 2.0F, 25.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -var31 / 2.0F,
                        var61,
                        -var42 / 2.0F,
                        var31 / 2.0F,
                        var63,
                        var42 / 2.0F,
                        30.0F
                    )
                );
                var1.add(
                    new id_1523(var31 / 2.0F, var63 - var47, -var42 / 2.0F, var31 / 2.0F + var47, var63, var52, 18.0F)
                );
                var1.add(
                    new id_1523(-var31 / 2.0F - var47, var63 - var47, -var42 / 2.0F, -var31 / 2.0F, var63, var52, 18.0F)
                );
                var1.add(
                    new id_1523(
                        0.005F,
                        0.0F,
                        -var42 / 2.0F,
                        var31 / 2.0F,
                        var61,
                        var42 / 2.0F,
                        14.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -var31 / 2.0F, 0.0F, -var42 / 2.0F, -0.005F, var61, var42 / 2.0F, 14.0F
                    )
                );
            } else if (var2.contains("enderman")) {
                float var19 = 0.5F;
                float var26 = 1.45F;
                float var32 = 0.95F;
                var1.add(
                    new id_1523(
                        -var19 / 2.0F,
                        var3 - var19,
                        -var19 / 2.0F,
                        var19 / 2.0F,
                        var3,
                        var19 / 2.0F,
                        20.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.25F,
                        var26,
                        -0.125F,
                        0.25F,
                        var26 + var32,
                        0.125F,
                        25.0F
                    )
                );
                var1.add(
                    new id_1523(
                        0.25F,
                        0.35F,
                        -0.1F,
                        0.38F,
                        var26 + var32,
                        0.1F,
                        Float.intBitsToFloat(Cls_749(-1046483091) ^ -144180861)
                    )
                );
                var1.add(
                    new id_1523(
                        -0.38F,
                        0.35F,
                        Float.intBitsToFloat(id_7138(-1716012647, 11)),
                        -0.25F,
                        var26 + var32,
                        0.1F,
                        18.0F
                    )
                );
                var1.add(
                    new id_1523(
                        0.04F,
                        0.0F,
                        -0.1F,
                        0.2F,
                        var26,
                        0.1F,
                        15.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.2F,
                        0.0F,
                        -0.1F,
                        -0.04F,
                        var26,
                        Cls_099(id_7121(-1899887616) ^ 1038913468),
                        15.0F
                    )
                );
            } else if (var2.contains("creeper")) {
                float var20 = 0.5F * var18;
                float var27 = 0.5F * var18;
                float var33 = 0.75F * var18;
                float var38 = 0.25F * var18;
                float var43 = 0.38F * var18;
                float var48 = 0.25F * var18;
                float var53 = var43 + var33;
                float var58 = var53 + var20;
                var1.add(new id_1523(-var20 / 2.0F, var53, -var20 / 2.0F, var20 / 2.0F, var58, var20 / 2.0F, 30.0F));
                var1.add(new id_1523(-var27 / 2.0F, var43, -var38 / 2.0F, var27 / 2.0F, var53, var38 / 2.0F, 35.0F));
                var1.add(
                    new id_1523(
                        0.05F * var18,
                        0.0F,
                        0.125F * var18,
                        0.05F * var18 + var48,
                        var43,
                        0.125F * var18 + var48,
                        10.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.05F * var18 - var48,
                        0.0F,
                        0.125F * var18,
                        -0.05F * var18,
                        var43,
                        0.125F * var18 + var48,
                        10.0F
                    )
                );
                var1.add(
                    new id_1523(
                        0.05F * var18,
                        0.0F,
                        -0.125F * var18 - var48,
                        0.05F * var18 + var48,
                        var43,
                        -0.125F * var18,
                        10.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.05F * var18 - var48,
                        0.0F,
                        -0.125F * var18 - var48,
                        -0.05F * var18,
                        var43,
                        -0.125F * var18,
                        10.0F
                    )
                );
            } else if (var2.contains("spider") || var2.contains("silverfish") || var2.contains("endermite")) {
                float var24 = Math.max(0.4F, var4 / 1.4F);
                float var30 = 0.38F * var24;
                float var36 = 0.5F * var24;
                float var41 = 0.38F * var24;
                float var46 = 0.75F * var24;
                float var51 = 0.5F * var24;
                float var56 = 0.75F * var24;
                var1.add(
                    new id_1523(
                        -var36 / 2.0F,
                        var30,
                        0.18F * var24,
                        var36 / 2.0F,
                        var30 + var36,
                        0.18F * var24 + var36,
                        20.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -var41 / 2.0F,
                        var30,
                        -0.18F * var24,
                        var41 / 2.0F,
                        var30 + var41,
                        0.18F * var24,
                        15.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -var46 / 2.0F,
                        var30,
                        -0.18F * var24 - var56,
                        var46 / 2.0F,
                        var30 + var51,
                        -0.18F * var24,
                        35.0F
                    )
                );

                for (int var60 = 0; var60 < 4; var60++) {
                    float var62 = (0.2F - var60 * 0.15F) * var24;
                    var1.add(
                        new id_1523(
                            var41 / 2.0F,
                            0.0F,
                            var62 - 0.05F,
                            var41 / 2.0F + 0.55F * var24,
                            var30 + 0.15F * var24,
                            var62 + 0.05F,
                            8.0F
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var41 / 2.0F - 0.55F * var24,
                            0.0F,
                            var62 - 0.05F,
                            -var41 / 2.0F,
                            var30 + 0.15F * var24,
                            var62 + 0.05F,
                            8.0F
                        )
                    );
                }
            } else if (var2.contains("iron_golem") || var2.contains("warden") || var2.contains("ravager")) {
                var1.add(
                    new id_1523(
                        -0.25F,
                        2.1F,
                        -0.25F,
                        0.25F,
                        2.65F,
                        0.25F,
                        20.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.5625F,
                        1.35F,
                        -0.3125F,
                        0.5625F,
                        2.1F,
                        0.3125F,
                        40.0F
                    )
                );
                var1.add(
                    new id_1523(
                        0.5625F,
                        0.2F,
                        -0.2F,
                        0.85F,
                        2.1F,
                        0.2F,
                        22.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.85F,
                        0.2F,
                        -0.2F,
                        -0.5625F,
                        2.1F,
                        0.2F,
                        22.0F
                    )
                );
                var1.add(
                    new id_1523(
                        0.06F,
                        0.0F,
                        -0.2F,
                        0.38F,
                        1.35F,
                        0.2F,
                        15.0F
                    )
                );
                var1.add(
                    new id_1523(
                        -0.38F,
                        0.0F,
                        -0.2F,
                        -0.06F,
                        1.35F,
                        0.2F,
                        15.0F
                    )
                );
            } else if (!var2.contains("slime") && !var2.contains("magma_cube")) {
                if (!var2.contains("cow")
                    && !var2.contains("pig")
                    && !var2.contains("sheep")
                    && !var2.contains("horse")
                    && !var2.contains("wolf")
                    && !var2.contains("cat")
                    && !var2.contains("fox")
                    && !var2.contains("llama")
                    && !var2.contains("hoglin")
                    && !var2.contains("camel")
                    && !var2.contains("sniffer")
                    && !var2.contains("panda")
                    && !var2.contains("polar_bear")
                    && !var2.contains("goat")
                    && !var2.contains("rabbit")
                    && !var2.contains("donkey")
                    && !var2.contains("mule")
                    && !var2.contains("strider")
                    && (!(var3 < var4 * 1.3F) || var2.contains("player"))) {
                    if (!var2.contains("bat")
                        && !var2.contains("phantom")
                        && !var2.contains("ghast")
                        && !var2.contains("blaze")
                        && !var2.contains("bee")
                        && !var2.contains("dragon")
                        && !var2.contains("allay")
                        && !var2.contains("vex")
                        && !var2.contains("parrot")) {
                        float var23 = 0.5F * var18;
                        float var29 = 0.5F * var18;
                        float var35 = 0.75F * var18;
                        float var40 = 0.25F * var18;
                        float var45 = 0.25F * var18;
                        float var50 = 0.75F * var18;
                        float var55 = var50;
                        float var59 = var55 + var35;
                        float var14 = var59 + var23;
                        var1.add(
                            new id_1523(
                                -var23 / 2.0F,
                                var59,
                                -var23 / 2.0F,
                                var23 / 2.0F,
                                var14,
                                var23 / 2.0F,
                                25.0F
                            )
                        );
                        var1.add(new id_1523(-var29 / 2.0F, var55, -var40 / 2.0F, var29 / 2.0F, var59, var40 / 2.0F, 30.0F));
                        var1.add(
                            new id_1523(
                                var29 / 2.0F,
                                var55,
                                -var40 / 2.0F,
                                var29 / 2.0F + var45,
                                var59,
                                var40 / 2.0F,
                                16.0F
                            )
                        );
                        var1.add(
                            new id_1523(
                                -var29 / 2.0F - var45, var55, -var40 / 2.0F, -var29 / 2.0F, var59, var40 / 2.0F, 16.0F
                            )
                        );
                        var1.add(
                            new id_1523(
                                0.005F,
                                0.0F,
                                -var40 / 2.0F,
                                var29 / 2.0F,
                                var55,
                                var40 / 2.0F,
                                14.0F
                            )
                        );
                        var1.add(
                            new id_1523(
                                -var29 / 2.0F,
                                0.0F,
                                -var40 / 2.0F,
                                -0.005F,
                                var55,
                                var40 / 2.0F,
                                14.0F
                            )
                        );
                    } else {
                        var1.add(
                            new id_1523(
                                -var4 * 0.25F,
                                var3 * 0.25F,
                                -var4 * 0.25F,
                                var4 * 0.25F,
                                var3 * 0.75F,
                                var4 * 0.25F,
                                35.0F
                            )
                        );
                        var1.add(
                            new id_1523(
                                var4 * 0.25F,
                                var3 * 0.4F,
                                -var4 * 0.2F,
                                var4 * 0.75F,
                                var3 * 0.65F,
                                var4 * 0.2F,
                                30.0F
                            )
                        );
                        var1.add(
                            new id_1523(
                                -var4 * 0.75F,
                                var3 * 0.4F,
                                -var4 * 0.2F,
                                -var4 * 0.25F,
                                var3 * 0.65F,
                                var4 * 0.2F,
                                30.0F
                            )
                        );
                    }
                } else {
                    float var22 = Math.max(0.4F, var3 / 1.4F);
                    float var28 = 0.625F * var22;
                    float var34 = 0.625F * var22;
                    float var39 = 1.0F * var22;
                    float var44 = 0.625F * var22;
                    float var49 = 0.5F * var22;
                    float var54 = 0.25F * var22;
                    var1.add(
                        new id_1523(
                            -var28 / 2.0F,
                            var44,
                            -var39 / 2.0F,
                            var28 / 2.0F,
                            var44 + var34,
                            var39 / 2.0F,
                            40.0F
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var49 / 2.0F,
                            var44 + var34 * 0.5F,
                            var39 / 2.0F - 0.1F * var22,
                            var49 / 2.0F,
                            var44 + var34 * 0.5F + var49,
                            var39 / 2.0F - 0.1F * var22 + var49,
                            25.0F
                        )
                    );
                    var1.add(
                        new id_1523(
                            var28 / 2.0F - var54,
                            0.0F,
                            var39 / 2.0F - var54,
                            var28 / 2.0F,
                            var44,
                            var39 / 2.0F,
                            12.0F
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var28 / 2.0F,
                            0.0F,
                            var39 / 2.0F - var54,
                            -var28 / 2.0F + var54,
                            var44,
                            var39 / 2.0F,
                            12.0F
                        )
                    );
                    var1.add(
                        new id_1523(
                            var28 / 2.0F - var54,
                            0.0F,
                            -var39 / 2.0F,
                            var28 / 2.0F,
                            var44,
                            -var39 / 2.0F + var54,
                            12.0F
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var28 / 2.0F,
                            0.0F,
                            -var39 / 2.0F,
                            -var28 / 2.0F + var54,
                            var44,
                            -var39 / 2.0F + var54,
                            12.0F
                        )
                    );
                }
            } else {
                float var21 = var4 * 0.5F;
                var1.add(new id_1523(-var21, 0.0F, -var21, var21, var3, var21, 70.0F));
                var1.add(
                    new id_1523(
                        -var21 * 0.5F,
                        var3 * 0.25F,
                        -var21 * 0.5F,
                        var21 * 0.5F,
                        var3 * 0.75F,
                        var21 * 0.5F,
                        30.0F
                    )
                );
            }

            return var1;
        } else {
            float var5 = 0.5F;
            float var6 = 0.5F;
            float var7 = 0.75F;
            float var8 = 0.25F;
            float var9 = 0.25F;
            float var10 = 0.75F;
            float var11 = var10;
            float var12 = var11 + var7;
            float var13 = var12 + var5;
            var1.add(
                new id_1523(
                    -var5 / 2.0F, var12, -var5 / 2.0F, var5 / 2.0F, var13, var5 / 2.0F, 25.0F
                )
            );
            var1.add(
                new id_1523(-var6 / 2.0F, var11, -var8 / 2.0F, var6 / 2.0F, var12, var8 / 2.0F, 30.0F)
            );
            var1.add(new id_1523(var6 / 2.0F, var11, -var8 / 2.0F, var6 / 2.0F + var9, var12, var8 / 2.0F, 16.0F));
            var1.add(new id_1523(-var6 / 2.0F - var9, var11, -var8 / 2.0F, -var6 / 2.0F, var12, var8 / 2.0F, 16.0F));
            var1.add(
                new id_1523(
                    0.005F,
                    0.0F,
                    -var8 / 2.0F,
                    var6 / 2.0F,
                    var11,
                    var8 / 2.0F,
                    14.0F
                )
            );
            var1.add(
                new id_1523(
                    -var6 / 2.0F,
                    0.0F,
                    -var8 / 2.0F,
                    -0.005F,
                    var11,
                    var8 / 2.0F,
                    14.0F
                )
            );
            return var1;
        }
    }

    private void id_2720(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            for (class_1297 var3 : mc.field_1687.method_18112()) {
                if (var3 instanceof class_1309 var4 && var4 != mc.field_1724 && (var4.method_6032() <= 0.0F || var4.field_6213 > 0)) {
                    this.id_6619(var4);
                }
            }
        }
    }

    private void id_6619(class_1309 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1 != null && var1 != mc.field_1724) {
            long var2 = System.currentTimeMillis();
            int var4 = id_7139(var1);
            if (var2 - this.id_7095.getOrDefault(var4, 0L) >= (2000L)) {
                this.id_7095.put(var4, var2);
                Cls_349 var5 = id_0823(this.id_3191);
                Cls_349 var6 = this.id_7081.id_0337();
                if (this.id_7076.id_0172(this.id_7079)) {
                    this.id_6996(var1, var5, var6);
                } else if (id_7131(this.id_7076, this.id_7077)) {
                    id_0979(this, var1, var5);
                } else if (id_7127(this.id_7076, this.id_7078)) {
                    id_0736(this, var1, var5);
                }
            }
        }
    }

    private boolean id_6999() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_7076.id_0172(this.id_7079);
        }
    }

    private boolean id_7091() {
        return this.id_7076.id_0172(this.id_7078);
    }

    private void id_7101(Cls_235 var1) {
        class_1309 var2 = var1.id_4797();
        if (var2 != null && var2 != mc.field_1724) {
            this.id_6619(var2);
        }
    }
}
