package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Visual Range", category = ModuleCategory.Cls_213, desc = "Renders range circles around selected players")
public class VisualRangeModule extends ModuleBase {
    private final Cls_214 DamageMarkersModule = new Cls_214(this, "Show Self").id_0305(false);
    private final Cls_214 id_9021 = new Cls_214(this, "Show Players").id_0305(true);
    private final Cls_214 id_4339 = new Cls_214(this, "Show Friends").id_0305(false);
    private final Cls_366 id_8995 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(8.0F)
        .id_0156(0.1F)
        .id_0157(3.0F);
    private final Cls_366 id_9022 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(6.0F)
        .id_0156(0.25F)
        .id_0157(2.0F);
    private final Cls_366 id_9023 = new Cls_366(this, "Fill Alpha")
        .id_0154(0.0F)
        .id_0155(160.0F)
        .id_0156(5.0F)
        .id_0157(45.0F);
    private final Cls_366 HUDModule = new Cls_366(this, "YOffset")
        .id_0154(0.0F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.05F);
    private final Cls_366 id_9024 = new Cls_366(this, "Quality")
        .id_0154(16.0F)
        .id_0155(120.0F)
        .id_0156(4.0F)
        .id_0157(56.0F);
    private final Cls_208 id_2945 = new Cls_208(this, "Outside Color")
        .id_0303(
            new Cls_349(
                255.0F,
                70.0F,
                70.0F,
                210.0F
            )
        );
    private final Cls_208 Cls_048 = new Cls_208(this, "Inside Color")
        .id_0303(
            new Cls_349(
                70.0F,
                255.0F,
                145.0F,
                220.0F
            )
        );
    private final Cls_214 id_8414 = new Cls_214(this, "Pulse").id_0305(true);
    private final Cls_255<Cls_657> id_5545 = this::id_2759;
    private static final int id_9025 = 918085149;
    private static final int id_9026 = -266629092;

    private void id_2759(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (!(this.id_9022.id_0175() <= 0.0F)) {
                class_4184 var2 = mc.field_1773.method_19418();
                class_243 var3 = var2.method_19326();
                float var4 = var1.id_0333();
                int var5 = Math.round(this.id_9024.id_0175());
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(class_10142.field_53876);
                RenderSystem.lineWidth(this.id_9022.id_0175());
                class_4587 var6 = var1.id_0335();
                Matrix4f var7 = var6.method_23760().method_23761();

                for (class_1657 var9 : mc.field_1687.method_18456()) {
                    if (this.id_9031(var9)) {
                        double var10 = class_3532.method_16436(var4, var9.field_6014, var9.method_23317()) - var3.field_1352;
                        double var12 = class_3532.method_16436(var4, var9.field_6036, var9.method_23318()) - var3.field_1351 + this.HUDModule.id_0175();
                        double var14 = class_3532.method_16436(var4, var9.field_5969, var9.method_23321()) - var3.field_1350;
                        boolean var16 = this.id_9032(var9);
                        Color var17 = new Color((var16 ? this.Cls_048.id_0337() : this.id_2945.id_0337()).Cls_623(), true);
                        float var18 = this.id_8995.id_0175() + var9.method_17681() * 0.5F;
                        if (this.id_8414.id_0179()) {
                            var18 += (float)Math.sin(
                                    (System.currentTimeMillis() + var9.method_5628() * (85L))
                                        / 175.0
                                )
                                * 0.035F;
                        }

                        this.id_9033(var7, var10, var12, var14, var18, var17, var5);
                        this.id_9034(var7, var10, var12, var14, var18, var17, var5);
                    }
                }

                RenderSystem.lineWidth(1.0F);
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private boolean id_9031(class_1657 var1) {
        if (var1 == null || !var1.method_5805() || var1.method_7325()) {
            return false;
        } else if (var1 == mc.field_1724) {
            return this.DamageMarkersModule.id_0179();
        } else {
            return Moondlc.getInstance().getFriendManager().id_0177(var1.method_5477().getString()) ? this.id_4339.id_0179() : this.id_9021.id_0179();
        }
    }

    private boolean Cls_687(class_1657 var1, class_1657 var2, float var3) {
        if (id_9037()) {
            throw null;
        }

        double var4 = var1.method_23317() - var2.method_23317();
        double var6 = var1.method_23321() - var2.method_23321();
        return var4 * var4 + var6 * var6 <= var3 * var3;
    }

    private boolean id_9032(class_1657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = id_9038(this.id_8995) + id_9039(var1) * 0.5F;
        if (var1 != mc.field_1724) {
            return this.Cls_687(var1, mc.field_1724, var2);
        }

        for (class_1657 var4 : id_9040(mc.field_1687)) {
            if (var4 != mc.field_1724
                && var4.method_5805()
                && !var4.method_7325()
                && (id_2418(id_9041(id_9042()), var4.method_5477().getString()) ? id_9043(this.id_4339) : id_9044(this.id_9021))
                && this.Cls_687(var1, var4, var2)) {
                return true;
            }
        }

        return false;
    }

    private void id_9034(Matrix4f var1, double var2, double var4, double var6, float var8, Color var9, int var10) {
        class_287 var11 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);

        for (int var12 = 0; var12 <= var10; var12++) {
            double var13 = 6.283185307179586 * var12 / var10;
            float var15 = (float)(var2 + Math.cos(var13) * var8);
            float var16 = (float)(var6 + Math.sin(var13) * var8);
            var11.method_22918(var1, var15, (float)var4, var16).method_39415(var9.getRGB());
        }

        class_286.method_43433(var11.method_60800());
    }

    private static String id_6256(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -667330051) + var5 ^ id_9025, 20) ^ var2 + id_9026);
        }

        return new String(var4);
    }

    private void id_9033(Matrix4f var1, double var2, double var4, double var6, float var8, Color var9, int var10) {
        int var11 = Math.max(0, Math.min(255, Math.round(this.id_9023.id_0175())));
        Color var12 = new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var11);
        class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);
        var13.method_22918(var1, (float)var2, (float)var4, (float)var6).method_39415(var12.getRGB());

        for (int var14 = 0; var14 <= var10; var14++) {
            double var15 = 6.283185307179586 * var14 / var10;
            float var17 = (float)(var2 + Math.cos(var15) * var8);
            float var18 = (float)(var6 + Math.sin(var15) * var8);
            var13.method_22918(var1, var17, (float)var4, var18).method_39415(var12.getRGB());
        }

        class_286.method_43433(var13.method_60800());
    }

    private static float id_9038(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Moondlc id_9042() {
        return Moondlc.getInstance();
    }

    private static Cls_769 id_9041(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static boolean id_9044(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_9043(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_9037() {
        return Cls_834.id_0025();
    }

    private static String[] id_9030(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static List<net.minecraft.class_742> id_9040(class_638 var0) {
        return var0.method_18456();
    }

    private static float id_9039(class_1657 var0) {
        return var0.method_17681();
    }

    private static boolean id_2418(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }
}
