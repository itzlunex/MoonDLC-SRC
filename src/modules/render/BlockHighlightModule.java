package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5944;
import net.minecraft.class_239.class_240;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "BlockHighlight", category = ModuleCategory.Cls_213, desc = "Highlights the block you are looking at with custom styles")
public class BlockHighlightModule extends ModuleBase {
    public static Cls_733 id_0293 = new Cls_733(us.movy.moondlc.Moondlc.id("block_smoke"), class_290.field_1576);
    private static class_10156 id_0294 = id_0293.id_10025;
    private final Cls_575 id_0295 = new Cls_575(this, "Style");
    private final Cls_743 id_0296 = new Cls_743(this.id_0295, "Classic");
    private final Cls_743 id_0297 = new Cls_743(this.id_0295, "Smoke");
    private final Cls_575 id_0298 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_0299 = new Cls_743(this.id_0298, "Theme");
    private final Cls_743 id_0300 = new Cls_743(this.id_0298, "Custom");
    private final Cls_208 id_0301 = new Cls_208(this, "Custom Color", this::id_0302)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_214 id_0304 = new Cls_214(this, "Filled").id_0305(true);
    private final Cls_214 id_0306 = new Cls_214(this, "Entity Hitbox").id_0305(false);
    private final Cls_366 id_0307 = new Cls_366(this, "Outline Alpha")
        .id_0154(20.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(180.0F);
    private final Cls_366 id_0308 = new Cls_366(this, "Fill Alpha", this::id_0309)
        .id_0154(0.0F)
        .id_0155(180.0F)
        .id_0156(5.0F)
        .id_0157(35.0F);
    private final Cls_366 id_0310 = new Cls_366(this, "Anim Speed")
        .id_0154(0.05F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.3F);
    private final Cls_366 id_0311 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.25F)
        .id_0157(1.5F);
    private final Cls_366 id_0312 = new Cls_366(this, "Smoke Alpha", this::id_0313)
        .id_0154(15.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(175.0F);
    private final Cls_366 id_0314 = new Cls_366(this, "Smoke Speed", this::Cls_197)
        .id_0154(0.05F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.45F);
    private final Cls_366 id_0315 = new Cls_366(this, "Smoke Scale", this::id_0316)
        .id_0154(0.2F)
        .id_0155(1.5F)
        .id_0156(0.05F)
        .id_0157(0.55F);
    private class_238 id_0317;
    private final Cls_255<Cls_657> id_0318 = this::Cls_712;
    private static final int id_0319 = -507316566;
    private static final int id_0320 = -858009334;

    @Override
    public void nt() {
        this.id_0317 = null;
    }

    @Override
    public void nc() {
        this.id_0317 = null;
    }

    private void id_0323(class_287 var1, Matrix4f var2, double var3, double var5, double var7, double var9, double var11, double var13, Cls_349 var15) {
        int var16 = (int)id_0324(var15);
        int var17 = (int)var15.id_0325();
        int var18 = (int)Cls_393(var15);
        int var19 = (int)var15.id_0326();
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_1336(var16, var17, var18, var19);
        id_0327(var1, var2, (float)var9, (float)var11, (float)var13).method_1336(var16, var17, var18, var19);
    }

    private boolean id_0302() {
        return !this.id_0300.id_0328();
    }

    private static float id_0329(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private void id_0330(class_4587 var1, class_238 var2, Cls_349 var3, float var4) {
        class_243 var5 = mc.field_1773.method_19418().method_19326();
        class_238 var6 = var2.method_989(-var5.field_1352, -var5.field_1351, -var5.field_1350);
        Matrix4f var7 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(var4);
        class_287 var8 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1321, var6.field_1320, var6.field_1322, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1321, var6.field_1320, var6.field_1322, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1324, var6.field_1323, var6.field_1322, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1324, var6.field_1323, var6.field_1322, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1325, var6.field_1321, var6.field_1320, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1325, var6.field_1321, var6.field_1320, var6.field_1325, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1325, var6.field_1324, var6.field_1323, var6.field_1325, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1325, var6.field_1324, var6.field_1323, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1321, var6.field_1323, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1321, var6.field_1320, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1324, var6.field_1323, var6.field_1325, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1324, var6.field_1320, var6.field_1325, var6.field_1324, var3);
        class_286.method_43433(var8.method_60800());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private boolean id_0309() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0304.id_0179();
        }
    }

    private boolean Cls_197() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_0297.id_0328();
        }
    }

    private boolean id_0313() {
        return !this.id_0297.id_0328();
    }

    private boolean id_0316() {
        return !this.id_0297.id_0328();
    }

    private static String[] xw0n8shcuinl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void Cls_712(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1687 == null) {
            this.id_0317 = null;
        } else {
            class_238 var2 = null;
            List var3 = null;
            class_265 var4 = null;
            class_2338 var5 = null;
            if (mc.field_1765 instanceof class_3965 var6 && var6.method_17783() == class_240.field_1332) {
                var5 = var6.method_17777();
                var4 = mc.field_1687.method_8320(var5).method_26218(mc.field_1687, var5);
                if (!var4.method_1110()) {
                    var2 = var4.method_1107().method_996(var5);
                    var3 = new ArrayList();

                    for (class_238 var22 : var4.method_1090()) {
                        var3.add(var22.method_996(var5));
                    }
                }
            } else if (this.id_0306.id_0179() && mc.field_1765 instanceof class_3966 var7 && var7.method_17783() == class_240.field_1331) {
                class_1297 var20 = var7.method_17782();
                if (var20 != null) {
                    double var9 = class_3532.method_16436(var1.id_0333(), var20.field_6014, var20.method_23317());
                    double var11 = class_3532.method_16436(var1.id_0333(), var20.field_6036, var20.method_23318());
                    double var13 = class_3532.method_16436(var1.id_0333(), var20.field_5969, var20.method_23321());
                    class_238 var15 = var20.method_5829().method_989(var9 - var20.method_23317(), var11 - var20.method_23318(), var13 - var20.method_23321());
                    var2 = var15;
                    var3 = Collections.singletonList(var15);
                }
            }

            if (var2 != null && var3 != null && !var3.isEmpty()) {
                Cls_349 var18 = this.id_0334();
                this.Cls_113(var1.id_0335(), var4, var5, var2, var3, var18);
            } else {
                this.id_0317 = null;
            }
        }
    }

    private void id_0336(
        class_2338 var1,
        class_238 var2,
        class_238 var3,
        double var4,
        double var6,
        double var8,
        class_287 var10,
        Matrix4f var11,
        class_243 var12,
        Cls_349 var13,
        double var14,
        double var16,
        double var18,
        double var20,
        double var22,
        double var24
    ) {
        double var26 = var14 + var1.method_10263();
        double var28 = var16 + var1.method_10264();
        double var30 = var18 + var1.method_10260();
        double var32 = var20 + var1.method_10263();
        double var34 = var22 + var1.method_10264();
        double var36 = var24 + var1.method_10260();
        double var38 = var2.field_1323 + (var26 - var3.field_1323) * var4;
        double var40 = var2.field_1322 + (var28 - var3.field_1322) * var6;
        double var42 = var2.field_1321 + (var30 - var3.field_1321) * var8;
        double var44 = var2.field_1323 + (var32 - var3.field_1323) * var4;
        double var46 = var2.field_1322 + (var34 - var3.field_1322) * var6;
        double var48 = var2.field_1321 + (var36 - var3.field_1321) * var8;
        this.id_0323(
            var10,
            var11,
            var38 - var12.field_1352,
            var40 - var12.field_1351,
            var42 - var12.field_1350,
            var44 - var12.field_1352,
            var46 - var12.field_1351,
            var48 - var12.field_1350,
            var13
        );
    }

    private Cls_349 id_0334() {
        return this.id_0299.id_0328() ? Cls_312.AutoToolModule() : this.id_0301.id_0337();
    }

    private class_238 id_0338(class_238 var1) {
        double var2 = 0.0;
        class_238 var4 = null;

        block1: {
            if (this.id_0317 != null) {
                if (!(id_0341(this.id_0317).method_1025(id_0342(var1)) > 25.0)) {
                    var2 = this.id_0310.id_0175();
                    this.id_0317 = new class_238(
                        id_0339(var2, this.id_0317.field_1323, var1.field_1323),
                        class_3532.method_16436(var2, this.id_0317.field_1322, var1.field_1322),
                        id_0340(var2, this.id_0317.field_1321, var1.field_1321),
                        class_3532.method_16436(var2, this.id_0317.field_1320, var1.field_1320),
                        class_3532.method_16436(var2, this.id_0317.field_1325, var1.field_1325),
                        class_3532.method_16436(var2, this.id_0317.field_1324, var1.field_1324)
                    );
                    break block1;
                }
            }

            this.id_0317 = var1;
        }

        var4 = this.id_0317;
        return var4;
    }

    private void Cls_113(class_4587 var1, class_265 var2, class_2338 var3, class_238 var4, List<class_238> var5, Cls_349 var6) {
        class_238 var7 = this.id_0338(var4);
        double var8 = var4.field_1320 - var4.field_1323;
        double var10 = var4.field_1325 - var4.field_1322;
        double var12 = var4.field_1324 - var4.field_1321;
        double var14 = var7.field_1320 - var7.field_1323;
        double var16 = var7.field_1325 - var7.field_1322;
        double var18 = var7.field_1324 - var7.field_1321;
        double var20 = var8 > 0.0 ? var14 / var8 : 1.0;
        double var22 = var10 > 0.0 ? var16 / var10 : 1.0;
        double var24 = var12 > 0.0 ? var18 / var12 : 1.0;

        for (class_238 var27 : var5) {
            double var28 = var7.field_1323 + (var27.field_1323 - var4.field_1323) * var20;
            double var30 = var7.field_1323 + (var27.field_1320 - var4.field_1323) * var20;
            double var32 = var7.field_1322 + (var27.field_1322 - var4.field_1322) * var22;
            double var34 = var7.field_1322 + (var27.field_1325 - var4.field_1322) * var22;
            double var36 = var7.field_1321 + (var27.field_1321 - var4.field_1321) * var24;
            double var38 = var7.field_1321 + (var27.field_1324 - var4.field_1321) * var24;
            class_238 var40 = new class_238(var28, var32, var36, var30, var34, var38);
            if (this.id_0295.id_0343() == this.id_0297) {
                Cls_349 var41 = this.id_0344(var6, 0.52F).id_0249(this.id_0308.id_0175());
                if (this.id_0304.id_0179()) {
                    this.id_0345(var1, var40, var41);
                }

                this.id_0346(var1, var40.method_1014(0.001), var6, this.id_0312.id_0175() / 255.0F, this.id_0315.id_0175(), 1.0F);
                this.id_0346(var1, var40.method_1014(0.0018), this.id_0347(var6, 1.25F, 255), this.id_0312.id_0175() / 255.0F * 0.55F, this.id_0315.id_0175() * 0.72F, 0.65F);
            } else if (this.id_0304.id_0179()) {
                this.id_0345(var1, var40, var6.id_0249(this.id_0308.id_0175()));
            }
        }

        Cls_349 var42 = var6.id_0249(this.id_0307.id_0175());
        float var43 = this.id_0311.id_0175();
        if (var43 > 0.0F) {
            if (var2 != null && var3 != null) {
                this.id_0348(var1, var2, var3, var4, var7.method_1014(0.002), var20, var22, var24, var42, var43);
            } else {
                this.id_0330(var1, var7.method_1014(0.002), var42, var43);
            }
        }
    }

    private Cls_349 id_0344(Cls_349 var1, float var2) {
        if (id_0354()) {
            throw null;
        }

        return new Cls_349(
            class_3532.method_15363(var1.id_0349() * var2, 0.0F, 255.0F),
            id_0350(var1.id_0325() * var2, 0.0F, 255.0F),
            id_0351(var1.id_0352() * var2, 0.0F, 255.0F),
            var1.id_0326()
        );
    }

    private void id_0345(class_4587 var1, class_238 var2, Cls_349 var3) {
        class_243 var4 = mc.field_1773.method_19418().method_19326();
        class_238 var5 = var2.method_989(-var4.field_1352, -var4.field_1351, -var4.field_1350);
        Matrix4f var6 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1325,
            var5.field_1321,
            var5.field_1323,
            var5.field_1325,
            var5.field_1321,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1324,
            var5.field_1320,
            var5.field_1322,
            var5.field_1324,
            var5.field_1320,
            var5.field_1325,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1324,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1321,
            var5.field_1323,
            var5.field_1322,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1321,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1320,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1324,
            var5.field_1320,
            var5.field_1325,
            var5.field_1324,
            var5.field_1320,
            var5.field_1325,
            var5.field_1321,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1324,
            var5.field_1323,
            var5.field_1322,
            var5.field_1324,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1325,
            var5.field_1321,
            var5.field_1320,
            var5.field_1325,
            var5.field_1321,
            var5.field_1320,
            var5.field_1325,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1324,
            var3
        );
        class_286.method_43433(var7.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0356(class_5944 var1, String var2, float var3, float var4, float var5) {
        if (var1.method_34582(var2) != null) {
            id_0357(id_0358(var1, var2), var3, var4, var5);
        }
    }

    private void id_0359(class_5944 var1, String var2, float var3) {
        if (var1.method_34582(var2) != null) {
            id_0360(var1.method_34582(var2), var3);
        }
    }

    private void id_0348(
        class_4587 var1, class_265 var2, class_2338 var3, class_238 var4, class_238 var5, double var6, double var8, double var10, Cls_349 var12, float var13
    ) {
        class_243 var14 = mc.field_1773.method_19418().method_19326();
        Matrix4f var15 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(var13);
        class_287 var16 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        var2.method_1104((varX1, varY1, varZ1, varX2, varY2, varZ2) -> this.id_0336(var3, var4, var5, var6, var8, var10, var16, var15, var14, var12, varX1, varY1, varZ1, varX2, varY2, varZ2));
        class_286.method_43433(var16.method_60800());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0355(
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
        int var29 = (int)id_0361(var27);
        int var30 = (int)var27.id_0352();
        int var31 = (int)var27.id_0326();
        id_0362(var1, var2, (float)var3, (float)var5, (float)var7).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var9, (float)var11, (float)var13).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var15, (float)var17, (float)var19).method_1336(var28, var29, var30, var31);
        id_0363(var1, var2, (float)var21, (float)var23, (float)var25).method_1336(var28, var29, var30, var31);
    }

    private void id_0364(class_5944 var1, String var2, float var3, float var4) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.method_34582(var2) != null) {
            id_0365(id_0366(var1, var2), var3, var4);
        }
    }

    private Cls_349 id_0347(Cls_349 var1, float var2, int var3) {
        return new Cls_349(
            class_3532.method_15363(var1.id_0349() * var2, 0.0F, 255.0F),
            class_3532.method_15363(var1.id_0325() * var2, 0.0F, 255.0F),
            id_0329(var1.id_0352() * var2, 0.0F, 255.0F),
            class_3532.method_15363(var3, 0.0F, 255.0F)
        );
    }

    private void id_0346(class_4587 var1, class_238 var2, Cls_349 var3, float var4, float var5, float var6) {
        class_243 var7 = mc.field_1773.method_19418().method_19326();
        class_238 var8 = var2.method_989(-var7.field_1352, -var7.field_1351, -var7.field_1350).method_1014(0.0015);
        Matrix4f var9 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        class_5944 var10 = RenderSystem.setShader(id_0294);
        if (var10 != null) {
            this.id_0359(var10, "Time", (float)(System.nanoTime() / 1.0E9) * this.id_0314.id_0175());
            this.id_0364(var10, "Resolution", mc.method_22683().method_4489(), mc.method_22683().method_4506());
            this.id_0356(var10, "SmokeColor", var3.id_0349() / 255.0F, var3.id_0325() / 255.0F, var3.id_0352() / 255.0F);
            this.id_0359(var10, "EffectAlpha", class_3532.method_15363(var4, 0.0F, 1.0F));
            this.id_0359(var10, "SmokeScale", Math.max(0.05F, var5));
            this.id_0359(var10, "SmokeIntensity", Math.max(0.0F, var6));
        }

        Cls_349 var11 = var3.id_0249(Math.round(var4 * 255.0F));
        class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1325,
            var8.field_1321,
            var8.field_1323,
            var8.field_1325,
            var8.field_1321,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1324,
            var8.field_1320,
            var8.field_1322,
            var8.field_1324,
            var8.field_1320,
            var8.field_1325,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1324,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1321,
            var8.field_1323,
            var8.field_1322,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1321,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1320,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1324,
            var8.field_1320,
            var8.field_1325,
            var8.field_1324,
            var8.field_1320,
            var8.field_1325,
            var8.field_1321,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1324,
            var8.field_1323,
            var8.field_1322,
            var8.field_1324,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1325,
            var8.field_1321,
            var8.field_1320,
            var8.field_1325,
            var8.field_1321,
            var8.field_1320,
            var8.field_1325,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1324,
            var11
        );
        class_286.method_43433(var12.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static float id_0361(Cls_349 var0) {
        return var0.id_0325();
    }

    private static class_4588 id_0362(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static class_4588 id_0363(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static void id_0360(class_284 var0, float var1) {
        var0.method_1251(var1);
    }

    private static class_284 id_0366(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static void id_0365(class_284 var0, float var1, float var2) {
        var0.method_1255(var1, var2);
    }

    private static String id_0367(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 55915143) + id_0319 ^ Integer.reverse(var2 + var5 * 1182894999), 6) - id_0320);
        }

        return new String(var4);
    }

    private static class_243 id_0341(class_238 var0) {
        return var0.method_1005();
    }

    private static class_243 id_0342(class_238 var0) {
        return var0.method_1005();
    }

    private static double id_0339(double var0, double var2, double var4) {
        return class_3532.method_16436(var0, var2, var4);
    }

    private static double id_0340(double var0, double var2, double var4) {
        return class_3532.method_16436(var0, var2, var4);
    }

    private static float id_0324(Cls_349 var0) {
        return var0.id_0349();
    }

    private static float Cls_393(Cls_349 var0) {
        return var0.id_0352();
    }

    private static class_4588 id_0327(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static class_284 id_0358(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static float id_0351(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static boolean id_0354() {
        return Cls_834.id_0025();
    }

    private static float id_0350(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static void id_0357(class_284 var0, float var1, float var2, float var3) {
        var0.method_1249(var1, var2, var3);
    }
}
