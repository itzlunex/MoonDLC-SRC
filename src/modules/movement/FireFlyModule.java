package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "FireFly", category = ModuleCategory.id_2773, desc = "Animated fireflies with glowing trails")
public class FireFlyModule extends ModuleBase {
    private final Cls_366 id_3517 = new Cls_366(this, "Count")
        .id_0154(10.0F)
        .id_0155(300.0F)
        .id_0156(10.0F)
        .id_0157(100.0F);
    private final Cls_366 id_8934 = new Cls_366(this, "Speed")
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.05F)
        .id_0157(0.15F);
    private final Cls_366 id_9687 = new Cls_366(this, "Spawn Radius")
        .id_0154(10.0F)
        .id_0155(50.0F)
        .id_0156(5.0F)
        .id_0157(25.0F);
    private final Cls_366 id_9688 = new Cls_366(this, "Trail Length")
        .id_0154(5.0F)
        .id_0155(40.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_575 id_9689 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_4371 = new Cls_743(this.id_9689, "Random");
    private final Cls_743 id_4790 = new Cls_743(this.id_9689, "Theme");
    private final Cls_743 id_7401 = new Cls_743(this.id_9689, "Custom");
    private final Cls_208 id_2252 = new Cls_208(this, "Custom Color", this::id_8878)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final List<Cls_285> id_9690 = new ArrayList<>(300);
    private final class_2960 id_8988 = class_2960.method_60655("moondlc", "images/particles/firefly.png");
    private final Cls_255<Cls_024> id_9691 = this::id_9118;
    private final Cls_255<Cls_657> id_9692 = this::id_9693;
    private static final int id_9694 = -20082759;
    private static final int id_9695 = 1774576820;

    @Override
    public void nt() {
        this.id_9690.clear();
    }

    @Override
    public void nc() {
        this.id_9690.clear();
    }

    private static boolean id_6632() {
        return Cls_834.id_0021();
    }

    private static void id_9700(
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
        float var19
    ) {
        float var20 = 0.0F;
        float var21 = 0.0F;
        float var22 = 0.0F;
        float var23 = 0.0F;

        if (!id_6632()) {
            id_9701();
        }

        var20 = var9 * var13;
        var21 = var9 * var12;
        var22 = var8 * var11 + var21 * var10;
        var23 = -var8 * var10 + var21 * var11;
        var0.method_22918(var1, (float)var2 + var22, (float)var4 + var20, (float)var6 + var23)
            .method_22913(var14, var15)
            .method_22915(var16, var17, var18, var19);
    }

    private void id_9693(Cls_657 var1) {
        this.id_9702(var1.id_0335(), var1.id_0333());
    }

    private void id_9703() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            int var1 = (int)this.id_3517.id_0175();

            while (this.id_9690.size() > var1) {
                this.id_9690.removeFirst();
            }

            class_243 var2 = mc.field_1724.method_19538();
            float var3 = this.id_8934.id_0175();
            int var4 = (int)this.id_9688.id_0175();
            Iterator var5 = this.id_9690.iterator();

            while (var5.hasNext()) {
                Cls_285 var6 = (Cls_285)var5.next();
                if (var6.id_3865(var3, var4, var2)) {
                    var5.remove();
                }
            }

            while (this.id_9690.size() < var1) {
                this.id_9704();
            }
        } else {
            this.id_9690.clear();
        }
    }

    private boolean id_8878() {
        return !this.id_7401.id_0328();
    }

    private void id_9118(Cls_024 var1) {
        this.id_9703();
    }

    private void id_9705(
        class_287 var1, Matrix4f var2, Cls_285 var3, class_243 var4, float var5, float var6, float var7, float var8, int var9, float var10, float var11
    ) {
        double var12 = var3.id_5485.field_1352 + (var3.id_5486.field_1352 - var3.id_5485.field_1352) * var11 - var4.field_1352;
        double var14 = var3.id_5485.field_1351 + (var3.id_5486.field_1351 - var3.id_5485.field_1351) * var11 - var4.field_1351;
        double var16 = var3.id_5485.field_1350 + (var3.id_5486.field_1350 - var3.id_5485.field_1350) * var11 - var4.field_1350;
        id_6259(var1, var2, var12, var14, var16, var5, var6, var7, var8, 0.34F, this.id_9706(var9, var10 * 0.45F));
        id_6259(var1, var2, var12, var14, var16, var5, var6, var7, var8, 0.2F, this.id_9706(var9, var10));
        id_6259(var1, var2, var12, var14, var16, var5, var6, var7, var8, 0.09F, this.id_9706(16777215, var10));
    }

    private static void id_6259(
        class_287 var0, Matrix4f var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11, float var12, int var13
    ) {
        float var14 = (var13 >> 16 & 255) / Float.intBitsToFloat(id_9707(-1387998202) ^ 592716469);
        float var15 = (var13 >> 8 & 255)
            / 255.0F;
        float var16 = (var13 & (id_7908(-1966101167) ^ -1967787090)) / 255.0F;
        float var17 = (var13 >> 24 & 255) / 255.0F;
        id_9700(var0, var1, var2, var4, var6, -var12, var12, var8, var9, var10, var11, 0.0F, 1.0F, var14, var15, var16, var17);
        Cls_150(var0, var1, var2, var4, var6, var12, var12, var8, var9, var10, var11, 1.0F, 1.0F, var14, var15, var16, var17);
        id_9700(var0, var1, var2, var4, var6, var12, -var12, var8, var9, var10, var11, 1.0F, 0.0F, var14, var15, var16, var17);
        id_9700(var0, var1, var2, var4, var6, -var12, -var12, var8, var9, var10, var11, 0.0F, 0.0F, var14, var15, var16, var17);
    }

    private void id_7209(class_287 var1, Matrix4f var2, Cls_285 var3, class_243 var4, float var5, float var6, float var7, float var8, int var9, float var10) {
        if (var3.id_1826.size() >= 2) {
            int var11 = var3.id_1826.size();
            int var12 = Math.max(1, (var11 + 20 - 1) / 20);
            int var13 = 0;

            for (class_243 var15 : var3.id_1826) {
                if (var13 % var12 != 0 && var13 != var11 - 1) {
                    var13++;
                } else {
                    float var16 = (float)(var13 + 1) / var11;
                    float var17 = var10 * var16 * 0.55F;
                    if (var17 > 0.01F) {
                        float var18 = 0.03F + 0.12F * var16;
                        id_6259(
                            var1,
                            var2,
                            var15.field_1352 - var4.field_1352,
                            var15.field_1351 - var4.field_1351,
                            var15.field_1350 - var4.field_1350,
                            var5,
                            var6,
                            var7,
                            var8,
                            var18,
                            this.id_9706(var9, var17)
                        );
                        if (var13 % 4 == 0 && var16 > 0.3F) {
                            for (int var19 = 0; var19 < 2; var19++) {
                                double var20 = var3.id_5482 * 31.0 + var13 * 17.0 + var19 * 91.0;
                                id_6259(
                                    var1,
                                    var2,
                                    var15.field_1352 - var4.field_1352 + Math.sin(var20) * 0.11,
                                    var15.field_1351 - var4.field_1351 + Math.cos(var20 * 1.37) * 0.08,
                                    var15.field_1350 - var4.field_1350 + Math.sin(var20 * 0.77) * 0.11,
                                    var5,
                                    var6,
                                    var7,
                                    var8,
                                    var18 * 0.45F,
                                    this.id_9706(var9, var17 * 0.55F)
                                );
                            }
                        }
                    }

                    var13++;
                }
            }
        }
    }

    private int id_3693(Cls_285 var1) {
        if (this.id_4790.id_0328()) {
            return id_9709().Cls_623();
        } else {
            return this.id_7401.id_0328() ? id_9710(id_5993(this.id_2252)) : var1.id_4814;
        }
    }

    private void id_9704() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null) {
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            double var2 = var1.nextDouble(5.0, this.id_9687.id_0175());
            double var4 = Math.toRadians(var1.nextDouble(0.0, 360.0));
            double var6 = -id_9711(var4) * var2;
            double var8 = Math.cos(var4) * var2;
            double var10 = var1.nextDouble(
                -5.0, 10.0
            );
            double var12 = id_9712(this.id_8934);
            double var14 = Cls_525(var1.nextDouble(0.0, 360.0));
            double var16 = Math.toRadians(
                var1.nextDouble(
                    -30.0,
                    30.0
                )
            );
            class_243 var18 = new class_243(
                -Math.sin(var14) * Math.cos(var16) * var12,
                id_3844(var16) * var12 * 0.5,
                Math.cos(var14) * Math.cos(var16) * var12
            );
            class_243 var19 = mc.field_1724.method_19538().method_1031(var6, var10, var8);
            this.id_9690.add(new Cls_285(var19, var18, this.id_9690.size(), this.id_9713().getRGB()));
        }
    }

    private void id_9702(class_4587 var1, float var2) {
        if (!this.id_9690.isEmpty() && mc.field_1773 != null) {
            class_4184 var3 = mc.field_1773.method_19418();
            class_243 var4 = var3.method_19326();
            float var5 = (float)Math.toRadians(-var3.method_19330());
            float var6 = (float)Math.toRadians(var3.method_19329());
            float var7 = class_3532.method_15374(var5);
            float var8 = class_3532.method_15362(var5);
            float var9 = class_3532.method_15374(var6);
            float var10 = class_3532.method_15362(var6);
            Matrix4f var11 = var1.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, this.id_8988);
            class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

            for (Cls_285 var14 : this.id_9690) {
                float var15 = var14.id_5491();
                if (!(var15 <= 0.01F)) {
                    int var16 = this.id_3693(var14);
                    this.id_7209(var12, var11, var14, var4, var7, var8, var9, var10, var16, var15);
                    this.id_9705(var12, var11, var14, var4, var7, var8, var9, var10, var16, var15, var2);
                }
            }

            class_9801 var17 = var12.method_60794();
            if (var17 != null) {
                class_286.method_43433(var17);
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private Color id_9713() {
        Color var2 = null;

        if (!Cls_834.id_0025()) {
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            var2 = Color.getHSBColor(
                var1.nextFloat(),
                (float)var1.nextDouble(
                    0.55, 0.95
                ),
                1.0F
            );
            return var2;
        }

        throw null;
    }

    private int id_9706(int var1, float var2) {
        int var3 = class_3532.method_15340(Math.round(var2 * 255.0F), 0, 255);
        return var3 << (24) | var1 & 16777215;
    }

    private static float id_9712(Cls_366 var0) {
        return var0.id_0175();
    }

    private static int id_7908(int var0) {
        return Integer.reverse(var0);
    }

    private static double Cls_525(double var0) {
        return Math.toRadians(var0);
    }

    private static int id_9707(int var0) {
        return Integer.reverse(var0);
    }

    private static void Cls_150(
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
        float var19
    ) {
        id_9700(var0, var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19);
    }

    private static void id_9701() {
        Cls_834.id_0022();
    }

    private static double id_9711(double var0) {
        return Math.sin(var0);
    }

    private static Cls_349 id_5993(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_9710(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static String id_9714(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 511314557 ^ var2 - var5) + id_9695, 26) ^ id_9694 + var5 * -2083241413);
        }

        return new String(var4);
    }

    private static double id_3844(double var0) {
        return Math.sin(var0);
    }

    private static Cls_349 id_9709() {
        return Cls_312.AutoToolModule();
    }

    private static String[] id_9698(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] r14xjupai(String var0) {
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
