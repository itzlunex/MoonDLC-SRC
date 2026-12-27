package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

@ModuleInfo(name = "3D Cube", category = ModuleCategory.id_2775, desc = "Floating 3D cubes around you")
public class M3DCubeModule extends ModuleBase {
    private static M3DCubeModule id_7809;
    private static class_238 id_7810 = new class_238(-0.5, -0.5, -0.5, 0.5, 0.5, 0.5);
    private final Cls_366 Cls_752 = new Cls_366(this, "Max Particles")
        .id_0154(10.0F)
        .id_0155(200.0F)
        .id_0156(10.0F)
        .id_0157(100.0F);
    private final Cls_366 id_7811 = new Cls_366(this, "Range")
        .id_0154(5.0F)
        .id_0155(40.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_366 Cls_541 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.05F)
        .id_0157(0.2F);
    private final Cls_214 id_7812 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_7813 = new Cls_208(this, "Color 1", this::id_7814)
        .id_0303(
            new Cls_349(
                255.0F,
                50.0F,
                150.0F,
                255.0F
            )
        );
    private final Cls_208 id_1288 = new Cls_208(this, "Color 2", this::id_2376)
        .id_0303(
            new Cls_349(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private final List<Cls_065> id_7815 = new ArrayList<>(200);
    private final Quaternionf id_6152 = new Quaternionf();
    private static class_2960 id_3005 = class_2960.method_60655("moondlc", "textures/images/bloom.png");
    private final Cls_255<Cls_024> id_7816 = this::id_7817;
    private final Cls_255<Cls_657> id_7818 = this::id_7819;
    private static final int id_7820 = -1860835872;
    private static final int PacketLoggerModule = -1901393332;

    public M3DCubeModule() {
        id_7809 = this;
    }

    @Override
    public void nc() {
        this.id_7815.clear();
    }

    private void id_7819(Cls_657 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_4587 var2 = var1.id_0335();
            class_4184 var3 = mc.field_1773.method_19418();
            class_243 var4 = var3.method_19326();
            float var5 = var1.id_0333();
            int var6 = this.id_7812.id_0179()
                ? Cls_217.id_1860(0).getRGB()
                : this.id_7813.id_0337().id_0248(this.id_1288.id_0337(), 0.5F).Cls_623();
            var2.method_22903();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShaderTexture(0, id_3005);
            RenderSystem.setShader(class_10142.field_53880);
            class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

            for (Cls_065 var9 : this.id_7815) {
                float var10 = 4.0F * var9.id_1327;
                double var11 = var9.id_1318.field_1352 + (var9.id_1320.field_1352 - var9.id_1318.field_1352) * var5 - var4.field_1352;
                double var13 = var9.id_1318.field_1351 + (var9.id_1320.field_1351 - var9.id_1318.field_1351) * var5 - var4.field_1351;
                double var15 = var9.id_1318.field_1350 + (var9.id_1320.field_1350 - var9.id_1318.field_1350) * var5 - var4.field_1350;
                var2.method_22903();
                var2.method_22904(var11, var13, var15);
                var2.method_22907(var3.method_23767());
                int var17 = id_7823(var6, var9.id_1328 * 0.4F);
                this.id_7824(var2, var7, -var10 / 2.0F, -var10 / 2.0F, var10, var10, var17);
                var2.method_22909();
            }

            class_9801 var26 = var7.method_60794();
            if (var26 != null) {
                class_286.method_43433(var26);
            }

            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.enableCull();
            RenderSystem.disableDepthTest();
            var2.method_22909();
            RenderSystem.enableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53876);
            class_287 var27 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

            for (Cls_065 var30 : this.id_7815) {
                var30.id_1332();
                double var12 = var30.id_1318.field_1352 + (var30.id_1320.field_1352 - var30.id_1318.field_1352) * var5 - var4.field_1352;
                double var14 = var30.id_1318.field_1351 + (var30.id_1320.field_1351 - var30.id_1318.field_1351) * var5 - var4.field_1351;
                double var16 = var30.id_1318.field_1350 + (var30.id_1320.field_1350 - var30.id_1318.field_1350) * var5 - var4.field_1350;
                float var18 = (float)(var30.id_1319.field_1352 + (var30.id_1321.field_1352 - var30.id_1319.field_1352) * var5);
                float var19 = (float)(var30.id_1319.field_1351 + (var30.id_1321.field_1351 - var30.id_1319.field_1351) * var5);
                float var20 = (float)(var30.id_1319.field_1350 + (var30.id_1321.field_1350 - var30.id_1319.field_1350) * var5);
                var2.method_22903();
                var2.method_22904(var12, var14, var16);
                var2.method_22907(this.id_6152.rotationXYZ(var18, var19, var20));
                var2.method_22905(var30.id_1327, var30.id_1327, var30.id_1327);
                int var21 = id_7823(var6, var30.id_1328 * 0.4F);
                int var22 = id_7823(var6, var30.id_1328 * 0.8F);
                this.id_7825(var2, var27, id_7810, var21);
                this.id_7826(var2, var27, id_7810, var22);
                var2.method_22909();
            }

            class_9801 var29 = var27.method_60794();
            if (var29 != null) {
                class_286.method_43433(var29);
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private static boolean id_7827(Cls_065 var0) {
        return var0.id_1328 <= 0.0F && var0.id_1333() >= var0.id_1324;
    }

    private void id_7824(class_4587 var1, class_287 var2, float var3, float var4, float var5, float var6, int var7) {
        float var8 = (var7 >> 16 & 0xFF) / 255.0F;
        float var9 = (var7 >> 8 & 0xFF) / 255.0F;
        float var10 = (var7 & 0xFF) / 255.0F;
        float var11 = (var7 >> 24 & 0xFF) / 255.0F;
        Matrix4f var12 = var1.method_23760().method_23761();
        var2.method_22918(var12, var3, var4 + var6, 0.0F).method_22913(0.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var2.method_22918(var12, var3 + var5, var4 + var6, 0.0F).method_22913(1.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var2.method_22918(var12, var3 + var5, var4, 0.0F).method_22913(1.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var2.method_22918(var12, var3, var4, 0.0F).method_22913(0.0F, 0.0F).method_22915(var8, var9, var10, var11);
    }

    private boolean id_2376() {
        return this.id_7812.id_0179();
    }

    private static String id_7830(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 2019421510) + var2 ^ var5 * 1766869021) ^ id_7820) + PacketLoggerModule);
        }

        return new String(var4);
    }

    public static M3DCubeModule id_7831() {
        return id_7809;
    }

    private static int id_7823(int var0, float var1) {
        int var2 = Math.clamp((int)(var1 * 255.0F), 0, id_4974(-1113307580) ^ 576857410);
        return var2 << (24) | var0 & 16777215;
    }

    private void id_7817(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_7815.removeIf(M3DCubeModule::id_7827);

            for (Cls_065 var3 : this.id_7815) {
                var3.id_1334();
            }

            int var6 = (int)this.Cls_752.id_1840();
            float var7 = this.id_7811.id_1840();

            while (this.id_7815.size() < var6) {
                this.id_7815
                    .add(
                        new Cls_065(
                            mc.field_1724
                                .method_19538()
                                .method_1031(id_7832(-var7, var7), id_7832(0.0, 5.0), id_7832(-var7, var7)),
                            class_243.field_1353,
                            new class_243(
                                id_7832(-1.0, 1.0),
                                id_7832(0.0, 2.0),
                                id_7832(-1.0, 1.0)
                            ),
                            new class_243(
                                id_7832(-1.0, 1.0),
                                id_7832(-1.0, 1.0),
                                id_7832(-1.0, 1.0)
                            ),
                            (long)id_7832(
                                1500.0,
                                4500.0
                            ),
                            this.Cls_541.id_1840()
                                + (float)id_7832(
                                    -0.05,
                                    0.1
                                )
                        )
                    );
            }
        }
    }

    private boolean id_7814() {
        return this.id_7812.id_0179();
    }

    private void id_7826(class_4587 var1, class_287 var2, class_238 var3, int var4) {
        float var5 = (var4 >> 16 & 0xFF) / 255.0F;
        float var6 = (var4 >> 8 & 0xFF) / 255.0F;
        float var7 = (var4 & 0xFF) / 255.0F;
        float var8 = (var4 >> 24 & 0xFF) / 255.0F;
        Matrix4f var9 = var1.method_23760().method_23761();
        float var10 = (float)var3.field_1323;
        float var11 = (float)var3.field_1322;
        float var12 = (float)var3.field_1321;
        float var13 = (float)var3.field_1320;
        float var14 = (float)var3.field_1325;
        float var15 = (float)var3.field_1324;
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
    }

    private static int id_4974(int var0) {
        return Integer.reverse(var0);
    }

    private void id_7825(class_4587 var1, class_287 var2, class_238 var3, int var4) {
        float var5 = (var4 >> 16 & 0xFF) / 255.0F;
        float var6 = (var4 >> 8 & 0xFF) / 255.0F;
        float var7 = (var4 & 0xFF) / 255.0F;
        float var8 = (var4 >> 24 & 0xFF) / 255.0F;
        Matrix4f var9 = var1.method_23760().method_23761();
        float var10 = (float)var3.field_1323;
        float var11 = (float)var3.field_1322;
        float var12 = (float)var3.field_1321;
        float var13 = (float)var3.field_1320;
        float var14 = (float)var3.field_1325;
        float var15 = (float)var3.field_1324;
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
    }

    private static double id_7832(double var0, double var2) {
        return ThreadLocalRandom.current().nextDouble(var0, var2);
    }
}
