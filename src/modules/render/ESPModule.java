package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1303;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1541;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5498;
import net.minecraft.class_293.class_5596;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "ESP", category = ModuleCategory.Cls_213, desc = "Renders players, items, and entities through walls.")
public class ESPModule extends ModuleBase {
    private final Cls_019 id_4555 = new Cls_019(this, "Entities");
    private final Cls_658 id_3399 = new Cls_658(this.id_4555, "Players").id_0577();
    private final Cls_658 id_4556 = new Cls_658(this.id_4555, "Items").id_0577();
    private final Cls_658 Cls_067 = new Cls_658(this.id_4555, "TNT");
    private final Cls_019 id_4557 = new Cls_019(this, "Player Visuals", this::id_4558);
    private final Cls_658 id_1218 = new Cls_658(this.id_4557, "Corner 2D");
    private final Cls_658 id_4559 = new Cls_658(this.id_4557, "Full 2D").id_0577();
    private final Cls_658 id_2471 = new Cls_658(this.id_4557, "3D Box").id_0577();
    private final Cls_658 Cls_374 = new Cls_658(this.id_4557, "Skeleton");
    private final Cls_658 id_4560 = new Cls_658(this.id_4557, "HP Bar").id_0577();
    private final Cls_658 id_4561 = new Cls_658(this.id_4557, "Eye Line").id_0577();
    private final Cls_019 id_4562 = new Cls_019(this, "Labels", this::id_4563);
    private final Cls_658 id_4564 = new Cls_658(this.id_4562, "Item Label").id_0577();
    private final Cls_658 id_4565 = new Cls_658(this.id_4562, "TNT Label").id_0577();
    private final Cls_575 id_4566 = new Cls_575(this, "Color Mode", this::id_2050);
    private final Cls_743 id_4567 = new Cls_743(this.id_4566, "Theme");
    private final Cls_743 Cls_558 = new Cls_743(this.id_4566, "Custom");
    private final Cls_743 id_4568 = new Cls_743(this.id_4566, "Animated");
    private final Cls_208 id_4569 = new Cls_208(this, "Player Color", this::id_4570)
        .id_0303(
            new Cls_349(
                255.0F,
                110.0F,
                80.0F,
                255.0F
            )
        );
    private final Cls_208 id_4571 = new Cls_208(this, "Secondary Color", this::id_4572)
        .id_0303(
            new Cls_349(
                125.0F,
                180.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_4573 = new Cls_208(this, "Friend Color", this::id_4574)
        .id_0303(
            new Cls_349(
                85.0F,
                220.0F,
                95.0F,
                255.0F
            )
        );
    private final Cls_208 id_4575 = new Cls_208(this, "Item Color", this::id_4576)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_4577 = new Cls_208(this, "TNT Color", this::id_4578)
        .id_0303(
            new Cls_349(
                255.0F,
                96.0F,
                96.0F,
                255.0F
            )
        );
    private final Cls_214 id_4579 = new Cls_214(this, "Backdrop", this::id_1941).id_0305(true);
    private final Cls_366 id_4580 = new Cls_366(this, "2D Fill Alpha", this::Cls_108)
        .id_0154(0.0F)
        .id_0155(180.0F)
        .id_0156(1.0F)
        .id_0157(45.0F);
    private final Cls_366 id_4581 = new Cls_366(this, "2D Line Width", this::id_4582)
        .id_0154(0.0F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    private final Cls_366 id_4583 = new Cls_366(this, "3D Fill Alpha", this::id_4584)
        .id_0154(0.0F)
        .id_0155(200.0F)
        .id_0156(1.0F)
        .id_0157(42.0F);
    private final Cls_366 id_4585 = new Cls_366(this, "3D Line Width", this::id_4586)
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.1F);
    private final Cls_366 id_3682 = new Cls_366(this, "Skeleton Width", this::id_4587)
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.8F);
    private final Cls_366 id_4588 = new Cls_366(this, "HP Bar Width", this::id_4589)
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.4F);
    private final Cls_366 id_4189 = new Cls_366(this, "Animation Speed", this::id_4590)
        .id_0154(2.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(12.0F);
    private final Cls_255<Cls_657> id_4394 = this::id_4591;
    private final Cls_255<Cls_021> id_1630 = this::id_4592;
    private static final int id_4593 = -1849859144;
    private static final int id_4594 = 999306144;

    private static double id_4597(class_1297 var0) {
        return var0.method_23321();
    }

    private void id_4600(class_4587 var1, class_1657 var2, float var3, Cls_349 var4) {
        class_243 var5 = new class_243(
            class_3532.method_16436(var3, var2.field_6014, var2.method_23317()),
            class_3532.method_16436(var3, var2.field_6036, var2.method_23318()),
            class_3532.method_16436(var3, var2.field_5969, var2.method_23321())
        );
        float var6 = this.id_3682.id_0175();
        if (!(var6 <= 0.0F)) {
            float var7 = var2.field_42108.method_48572(var3);
            float var8 = var2.field_42108.method_48570(var3);
            float var9 = class_3532.method_17821(var3, var2.field_6220, var2.field_6283);
            float var10 = (float)Math.toRadians(-var9 + 90.0F);
            boolean var11 = var2.method_5681() || var2.method_6128();
            float var12 = var2.method_5715() ? 0.2F : 0.0F;
            float var13 = var11 ? 0.6F : 0.0F;
            class_243 var14 = var5.method_1031(0.0, 1.62F - var12 - var13, 0.0);
            class_243 var15 = var5.method_1031(0.0, 1.4F - var12 - var13, 0.0);
            class_243 var16 = var5.method_1031(0.0, 0.9F - var12 - var13, 0.0);
            class_243 var17 = var5.method_1031(0.0, 0.6F - var12 - var13, 0.0);
            this.id_4156(var1, var14, var15, var4, var6);
            this.id_4156(var1, var15, var16, var4, var6);
            this.id_4156(var1, var16, var17, var4, var6);
            float var18 = class_3532.method_15362(var7 * 0.6662F) * var8 * 0.5F;
            float var19 = class_3532.method_15362(var7 * 0.6662F + 3.1415927F) * var8 * 0.5F;
            float var20 = class_3532.method_15362(var7 * 0.6662F + 3.1415927F) * var8 * 0.7F;
            float var21 = class_3532.method_15362(var7 * 0.6662F) * var8 * 0.7F;
            class_243 var22 = var15.method_1031(Math.sin(var10) * 0.3, -0.1, Math.cos(var10) * 0.3);
            class_243 var23 = var22.method_1031(
                Math.sin(var10) * 0.05 + Math.sin(var10 + 1.5707963267948966) * var18 * 0.15,
                -0.25 - Math.abs(var18) * 0.1,
                Math.cos(var10) * 0.05 + Math.cos(var10 + 1.5707963267948966) * var18 * 0.15
            );
            class_243 var24 = var23.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var18 * 0.1, -0.25 - Math.abs(var18) * 0.05, Math.cos(var10 + 1.5707963267948966) * var18 * 0.1
            );
            class_243 var25 = var15.method_1031(-Math.sin(var10) * 0.3, -0.1, -Math.cos(var10) * 0.3);
            class_243 var26 = var25.method_1031(
                -Math.sin(var10) * 0.05 + Math.sin(var10 + 1.5707963267948966) * var19 * 0.15,
                -0.25 - Math.abs(var19) * 0.1,
                -Math.cos(var10) * 0.05 + Math.cos(var10 + 1.5707963267948966) * var19 * 0.15
            );
            class_243 var27 = var26.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var19 * 0.1, -0.25 - Math.abs(var19) * 0.05, Math.cos(var10 + 1.5707963267948966) * var19 * 0.1
            );
            class_243 var28 = var17.method_1031(Math.sin(var10) * 0.15, 0.0, Math.cos(var10) * 0.15);
            class_243 var29 = var28.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var20 * 0.1, -0.35 + Math.max(0.0F, var20) * 0.05, Math.cos(var10 + 1.5707963267948966) * var20 * 0.1
            );
            class_243 var30 = var29.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var20 * 0.08, -0.35 - Math.max(0.0F, -var20) * 0.05, Math.cos(var10 + 1.5707963267948966) * var20 * 0.08
            );
            class_243 var31 = var17.method_1031(-Math.sin(var10) * 0.15, 0.0, -Math.cos(var10) * 0.15);
            class_243 var32 = var31.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var21 * 0.1, -0.35 + Math.max(0.0F, var21) * 0.05, Math.cos(var10 + 1.5707963267948966) * var21 * 0.1
            );
            class_243 var33 = var32.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var21 * 0.08, -0.35 - Math.max(0.0F, -var21) * 0.05, Math.cos(var10 + 1.5707963267948966) * var21 * 0.08
            );
            this.id_4156(var1, var22, var23, var4, var6);
            this.id_4156(var1, var23, var24, var4, var6);
            this.id_4156(var1, var25, var26, var4, var6);
            this.id_4156(var1, var26, var27, var4, var6);
            this.id_4156(var1, var28, var29, var4, var6);
            this.id_4156(var1, var29, var30, var4, var6);
            this.id_4156(var1, var31, var32, var4, var6);
            this.id_4156(var1, var32, var33, var4, var6);
            this.id_4156(var1, var22, var25, var4, var6);
            this.id_4156(var1, var28, var31, var4, var6);
        }
    }

    private boolean id_4572() {
        return !this.id_3399.id_0525() || !this.id_4568.id_0328();
    }

    private boolean id_1941() {
        return !this.id_1657();
    }

    private String id_4456(class_1542 var1) {
        String var2 = id_4601(var1).method_7964().getString();
        if (id_4602(var1.method_6983()) > 1) {
            var2 = var2 + " x" + id_4603(var1).method_7947();
        }

        return var2;
    }

    private boolean id_4558() {
        return !this.id_3399.id_0525();
    }

    private boolean id_4576() {
        int var4 = !this.id_4556.id_0525() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 40463;
        }

        return var4 != 0;
    }

    private boolean id_4563() {
        return !this.id_4556.id_0525() && !this.Cls_067.id_0525();
    }

    private boolean id_2050() {
        return !this.id_3399.id_0525();
    }

    private boolean id_4570() {
        return !this.id_3399.id_0525() || this.id_4567.id_0328();
    }

    private boolean id_4574() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_3399.id_0525();
        }
    }

    private boolean id_4584() {
        return !this.id_2688();
    }

    private boolean id_4582() {
        int var4 = !this.id_1657() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 56331;
        }

        return var4 != 0;
    }

    private boolean id_4578() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.Cls_067.id_0525();
    }

    private boolean Cls_108() {
        return !this.id_1657();
    }

    private boolean id_4586() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_2688();
        }
    }

    private boolean id_4587() {
        return !this.id_4605();
    }

    private boolean id_4606(class_1297 var1) {
        if (var1 != null && var1.method_5805() && !(var1 instanceof class_1531) && !(var1 instanceof class_1303)) {
            if (var1 == mc.field_1724 && mc.field_1690.method_31044() == class_5498.field_26664) {
                return false;
            }

            if (var1 instanceof class_1657 var2) {
                if (!this.id_3399.id_0525()) {
                    return false;
                }

                AntiBotModule var3 = (AntiBotModule)Moondlc.getInstance().getModuleManager().id_0006(AntiBotModule.class);
                return var3 == null || !var3.id_0007() || !AntiBotModule.id_3137(var2);
            } else if (var1 instanceof class_1542) {
                return this.id_4556.id_0525();
            } else {
                return var1 instanceof class_1541 ? this.Cls_067.id_0525() : false;
            }
        } else {
            return false;
        }
    }

    private void id_4607(Cls_721 var1, class_1657 var2, Cls_600 var3) {
        Cls_552 var4 = this.id_4608(var2);
        if (this.id_1218.id_0525()) {
            this.id_4609(var1, var3, var4);
        }

        if (this.id_4559.id_0525()) {
            this.id_4610(var1, var3, var4);
        }

        if (this.id_4560.id_0525()) {
            this.id_4611(var1, var2, var3);
        }
    }

    private boolean id_4590() {
        return !this.id_3399.id_0525() || !this.id_4568.id_0328();
    }

    private void id_4609(Cls_721 var1, Cls_600 var2, Cls_552 var3) {
        float var4 = var2.id_4612;
        float var5 = var2.id_4613;
        float var6 = var2.id_2136;
        float var7 = var2.id_4614;
        float var8 = var6 - var4;
        float var9 = var7 - var5;
        if (!(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            this.id_4615(var1, var4, var5, var6, var7, var3);
            float var10 = Math.max(0.5F, this.id_4581.id_0175());
            float var11 = Math.min(var8, var9) * 0.25F;
            Cls_349 var12 = new Cls_349(0.0F, 0.0F, 0.0F, 255.0F);
            if (this.id_4579.id_0179()) {
                for (int var13 = 0; var13 < 4; var13++) {
                    float var14 = (var13 & 1) == 0 ? var4 : var6;
                    float var15 = (var13 & 2) == 0 ? var5 : var7;
                    float var16 = (var13 & 1) == 0 ? 1.0F : -1.0F;
                    float var17 = (var13 & 2) == 0 ? 1.0F : -1.0F;
                    this.id_4616(var1, var14, var15, var16 * var11, 0.0F, var10, true, var12);
                    this.id_4616(var1, var14, var15, 0.0F, var17 * var11, var10, true, var12);
                }
            }

            for (int var19 = 0; var19 < 4; var19++) {
                float var20 = (var19 & 1) == 0 ? var4 : var6;
                float var21 = (var19 & 2) == 0 ? var5 : var7;
                float var22 = (var19 & 1) == 0 ? 1.0F : -1.0F;
                float var23 = (var19 & 2) == 0 ? 1.0F : -1.0F;
                Cls_349 var18 = (var19 & 1) == 0 ? var3.id_4617 : var3.id_4618;
                this.id_4616(var1, var20, var21, var22 * var11, 0.0F, var10, false, var18);
                this.id_4616(var1, var20, var21, 0.0F, var23 * var11, var10, false, var18);
            }
        }
    }

    private void id_4592(Cls_021 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && !mc.field_1690.field_1842) {
            Cls_047.id_0648();

            try {
                for (class_1297 var3 : mc.field_1687.method_18112()) {
                    if (this.id_4606(var3)) {
                        Cls_600 var4 = this.id_4619(var3, var1.Cls_077());
                        if (var4 != null) {
                            if (var3 instanceof class_1657 var5) {
                                this.id_4607(var1.id_0821(), var5, var4);
                            } else if (var3 instanceof class_1542 var6 && this.id_4556.id_0525() && this.id_4564.id_0525()) {
                                this.id_4620(var1.id_0821(), this.id_4456(var6), var4, this.id_4621(this.id_4575.id_0337(), var6));
                            } else if (var3 instanceof class_1541 && this.Cls_067.id_0525() && this.id_4565.id_0525()) {
                                this.id_4620(var1.id_0821(), "TNT", var4, this.id_4621(this.id_4577.id_0337(), var3));
                            }
                        }
                    }
                }
            } finally {
                Cls_047.id_0657();
            }
        }
    }

    private void id_4591(Cls_657 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && this.id_3399.id_0525()) {
            for (class_1297 var3 : mc.field_1687.method_18112()) {
                if (var3 instanceof class_1657 var4 && this.id_4606(var3)) {
                    Cls_552 var5 = this.id_4608(var4);
                    if (this.id_2471.id_0525()) {
                        this.id_4622(var4, var5, var1.id_0333(), var1.id_0335());
                    }

                    if (this.Cls_374.id_0525()) {
                        this.id_4600(var1.id_0335(), var4, var1.id_0333(), var5.id_4617);
                    }

                    if (this.id_4561.id_0525()) {
                        this.id_4623(var1.id_0335(), var4, var1.id_0333(), var5.id_4618);
                    }
                }
            }
        }
    }

    private boolean id_4589() {
        return !this.id_3399.id_0525() || !this.id_4560.id_0525();
    }

    private void id_4622(class_1657 var1, Cls_552 var2, float var3, class_4587 var4) {
        double var5 = class_3532.method_16436(var3, var1.field_6014, var1.method_23317());
        double var7 = class_3532.method_16436(var3, var1.field_6036, var1.method_23318());
        double var9 = class_3532.method_16436(var3, var1.field_5969, var1.method_23321());
        class_238 var11 = var1.method_5829().method_989(var5 - var1.method_23317(), var7 - var1.method_23318(), var9 - var1.method_23321());
        float var12 = this.id_4585.id_0175();
        Cls_349 var13 = var2.id_4617;
        Cls_349 var14 = var2.id_4618.id_0249(Math.min(255.0F, var13.id_0326()));
        Cls_349 var15 = var2.id_4617.id_0248(var2.id_4618, 0.5F).id_0249(this.id_4583.id_0175());
        Cls_653.id_2174(false);
        RenderSystem.setShader(class_10142.field_53876);
        if (var12 > 0.0F) {
            RenderSystem.lineWidth(var12);
        }

        var4.method_22903();
        Cls_653.Cls_510(var4);
        class_289 var16 = class_289.method_1348();
        if (var15.id_0326() > 0.0F) {
            class_287 var17 = var16.method_60827(class_5596.field_27382, class_290.field_1576);
            id_1594.id_2175(var4, var17, var11, var15);
            Cls_653.id_2176(var17);
        }

        if (var12 > 0.0F) {
            class_287 var19 = var16.method_60827(class_5596.field_29344, class_290.field_1576);
            id_1594.id_2177(var4, var19, var11, var13);
            Cls_653.id_2176(var19);
            RenderSystem.lineWidth(Math.max(0.5F, var12 - 0.35F));
            class_287 var18 = var16.method_60827(class_5596.field_29344, class_290.field_1576);
            id_1594.id_2177(var4, var18, var11.method_1014(0.005), var14.id_0249(145.0F));
            Cls_653.id_2176(var18);
        }

        var4.method_22909();
        Cls_653.id_2178();
        RenderSystem.lineWidth(1.0F);
    }

    private void id_4156(class_4587 var1, class_243 var2, class_243 var3, Cls_349 var4, float var5) {
        class_243 var6 = mc.field_1773.method_19418().method_19326();
        class_243 var7 = var2.method_1020(var6);
        class_243 var8 = var3.method_1020(var6);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53864);
        RenderSystem.lineWidth(var5);
        class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
        id_1594.id_4624(var1, var9, var7, var8, var4);
        class_286.method_43433(var9.method_60800());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_4623(class_4587 var1, class_1657 var2, float var3, Cls_349 var4) {
        class_243 var5 = new class_243(
            class_3532.method_16436(var3, var2.field_6014, var2.method_23317()),
            class_3532.method_16436(var3, var2.field_6036, var2.method_23318()) + var2.method_18381(var2.method_18376()),
            class_3532.method_16436(var3, var2.field_5969, var2.method_23321())
        );
        class_243 var6 = var2.method_5828(var3).method_1021(0.85);
        this.id_4156(var1, var5, var5.method_1019(var6), var4, Math.max(1.0F, this.id_3682.id_0175() - 0.8F));
    }

    private void id_4611(Cls_721 var1, class_1657 var2, Cls_600 var3) {
        float var4 = Math.max(0.5F, this.id_4588.id_0175() * 0.5F);
        float var5 = var3.id_4614 - var3.id_4613;
        if (!(var5 <= 0.0F)) {
            float var6 = var3.id_4612 - 2.0F - var4;
            float var7 = class_3532.method_15363(var2.method_6032() / Math.max(1.0F, var2.method_6063()), 0.0F, 1.0F);
            Cls_349 var8 = new Cls_349(0.0F, 0.0F, 0.0F, 255.0F);
            Cls_349 var9 = new Cls_349(255.0F, 0.0F, 0.0F, 255.0F);
            Cls_349 var10 = new Cls_349(0.0F, 255.0F, 0.0F, 255.0F);
            Cls_349 var11 = var9.id_0248(var10, var7);
            this.id_4625(var1, var6 - var4, var3.id_4613 - var4, 1.5F + (var4 - 0.5F), var5 + 1.5F, var8);
            this.id_4625(var1, var6, var3.id_4613 + var5 * (1.0F - var7), var4, var5 * var7 + var4, var11);
            if (var2.method_6067() > 0.0F) {
                float var12 = class_3532.method_15363(var2.method_6067() / Math.max(1.0F, var2.method_6063()), 0.0F, 0.4F);
                float var13 = var5 * var12;
                this.id_4625(
                    var1, var6, Math.max(var3.id_4613, var3.id_4613 + var5 * (1.0F - var7) - var13), var4, Math.min(var13, var5), new Cls_349(255.0F, 215.0F, 0.0F, 255.0F)
                );
            }
        }
    }

    private void id_4615(Cls_721 var1, float var2, float var3, float var4, float var5, Cls_552 var6) {
        float var7 = this.id_4580.id_0175();
        if (!(var7 <= 0.0F)) {
            float var8 = this.id_4581.id_0175();
            float var9 = Math.max(0.0F, var4 - var2 - var8);
            float var10 = Math.max(0.0F, var5 - var3 - var8);
            if (!(var9 <= 0.0F) && !(var10 <= 0.0F)) {
                this.id_4626(
                    var1, var2 + var8 * 0.5F, var3 + var8 * 0.5F, var9, var10, var6.id_4617.id_0249(var7), var6.id_4618.id_0249(var7), var6.id_4618.id_0249(var7), var6.id_4617.id_0249(var7)
                );
            }
        }
    }

    private Cls_600 id_4619(class_1297 var1, float var2) {
        double var3 = id_4627(var2, var1.field_6014, var1.method_23317());
        double var5 = class_3532.method_16436(var2, var1.field_6036, var1.method_23318());
        double var7 = class_3532.method_16436(var2, var1.field_5969, var1.method_23321());
        class_238 var9 = id_4628(var1).method_989(var3 - var1.method_23317(), var5 - id_4629(var1), var7 - id_4597(var1));
        float var10 = 3.4028235E38F;
        float var11 = 3.4028235E38F;
        float var12 = Float.intBitsToFloat(id_4630(-1598043779) ^ 1105986298);
        float var13 = -3.4028235E38F;
        boolean var14 = false;

        for (int var15 = 0; var15 < 8; var15++) {
            double var16 = (var15 & 1) == 0 ? var9.field_1323 : var9.field_1320;
            double var18 = (var15 & 2) == 0 ? var9.field_1322 : var9.field_1325;
            double var20 = (var15 & 4) == 0 ? var9.field_1321 : var9.field_1324;
            Vector2f var22 = id_4631(var16, var18, var20);
            if (var22.x != 3.4028235E38F && var22.y != 3.4028235E38F) {
                var14 = true;
                var10 = Math.min(var10, var22.x);
                var11 = Math.min(var11, var22.y);
                var12 = Math.max(var12, var22.x);
                var13 = Math.max(var13, var22.y);
            }
        }

        return var14 ? new Cls_600(var10, var11, var12, var13) : null;
    }

    private void id_4620(Cls_721 var1, String var2, Cls_600 var3, Cls_349 var4) {
        float var5 = 5.8F;
        float var6 = Cls_295.id_2372.id_4633(var2, var5);
        float var7 = var3.centerX() - var6 * 0.5F;
        float var8 = var3.id_4613 - 9.5F;
        this.id_4625(var1, var7 - 3.0F, var8 - 2.0F, var6 + 6.0F, 8.5F, new Cls_349(15.0F, 15.0F, 15.0F, 145.0F));
        Cls_372.id_0860(Cls_295.id_2372, var2, var5, var4.Cls_623(), var1.method_51448().method_23760().method_23761(), var7, var8, 0.0F);
    }

    private void id_4626(Cls_721 var1, float var2, float var3, float var4, float var5, Cls_349 var6, Cls_349 var7, Cls_349 var8, Cls_349 var9) {
        Cls_097.id_1974(var1.method_51448(), var2, var3, var4, var5, Cls_691.KillEffectsModule, Cls_080.id_1609(var6, var7, var8, var9));
    }

    private Cls_552 id_4608(class_1297 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else if (var1 instanceof class_1657 var2 && id_4634(Moondlc.getInstance()).id_0177(id_4426(var2).getString())) {
            Cls_349 var10 = this.id_4621(id_4635(this.id_4573), var1);
            return new Cls_552(var10, var10.id_0248(Cls_349.Cls_121, 0.12F));
        } else if (this.id_4567.id_0328()) {
            Cls_349 var9 = Cls_312.AutoToolModule();
            return new Cls_552(var9, var9.id_0248(Cls_349.id_2368, 0.15F));
        } else if (this.id_4568.id_0328()) {
            Cls_349 var8 = this.id_4621(this.id_4636(var1, 0.0F), var1);
            Cls_349 var3 = this.id_4621(id_4637(this, var1, 0.28F), var1);
            return new Cls_552(var8, var3);
        } else {
            Cls_349 var7 = this.id_4621(this.id_4569.id_0337(), var1);
            return new Cls_552(var7, id_4638(var7, Cls_349.Cls_121, 0.05F));
        }
    }

    private Cls_349 id_4621(Cls_349 var1, class_1297 var2) {
        if (var2 instanceof class_1309 var3 && var3.field_6235 > 0) {
            float var4 = id_4639(var3.field_6235 / 8.0F, 0.0F, 1.0F);
            return Cls_349.id_2386(id_4640("啿⤺ⴺⅩ╬㥩㵬", -1268023891, 1934546228, id_2865(-1094897058) ^ -154343971)).id_0249(var1.id_0326()).id_0248(var1, var4);
        } else {
            return var1;
        }
    }

    private Cls_349 id_4636(class_1297 var1, float var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;
        Cls_349 var9 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var3 = this.id_4189.id_0175() * 0.12;
        var5 = id_4641() / 1000.0 * var3
            + var1.method_5628() * 0.17
            + var2;
        var7 = (float)(
            (
                    Math.sin(
                            var5
                                * 3.141592653589793
                                * 2.0
                        )
                        + 1.0
                )
                * 0.5
        );
        var8 = var7 * var7 * (3.0F - 2.0F * var7);
        var9 = this.id_4569.id_0337().id_0248(this.id_4571.id_0337(), var8);
        return var9;
    }

    private static int id_4630(int var0) {
        return Integer.reverse(var0);
    }

    private static Cls_349 id_4637(ESPModule var0, class_1297 var1, float var2) {
        return var0.id_4636(var1, var2);
    }

    private static Cls_769 id_4634(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static float id_4639(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_2865(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_4640(String var0, int var1, int var2, int var3) {
        return id_2878(var0, var1, var2, var3);
    }

    private static Cls_349 id_4638(Cls_349 var0, Cls_349 var1, float var2) {
        return var0.id_0248(var1, var2);
    }

    private boolean id_2688() {
        return id_4644(this.id_3399) && id_0442(this.id_2471);
    }

    private boolean id_1657() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_3665(this.id_3399) && (id_4645(this.id_1218) || id_4646(this.id_4559));
        }
    }

    private static String id_2878(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -881674846) + var5 ^ id_4593, 22) ^ var2 + id_4594);
        }

        return new String(var4);
    }

    private boolean id_4605() {
        int var6 = this.id_3399.id_0525() && this.Cls_374.id_0525() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 23575;
        }

        return var6 != 0;
    }

    private static class_1799 id_4601(class_1542 var0) {
        return var0.method_6983();
    }

    private static int id_4602(class_1799 var0) {
        return var0.method_7947();
    }

    private static class_1799 id_4603(class_1542 var0) {
        return var0.method_6983();
    }

    private static double id_4627(double var0, double var2, double var4) {
        return class_3532.method_16436(var0, var2, var4);
    }

    private static Vector2f id_4631(double var0, double var2, double var4) {
        return Cls_047.id_0701(var0, var2, var4);
    }

    private static class_2561 id_4426(class_1657 var0) {
        return var0.method_5477();
    }

    private static Cls_349 id_4635(Cls_208 var0) {
        return var0.id_0337();
    }

    private static class_238 id_4628(class_1297 var0) {
        return var0.method_5829();
    }

    private static double id_4629(class_1297 var0) {
        return var0.method_23318();
    }

    private static boolean id_4646(Cls_658 var0) {
        return var0.id_0525();
    }

    private static boolean id_3665(Cls_658 var0) {
        return var0.id_0525();
    }

    private static boolean id_4644(Cls_658 var0) {
        return var0.id_0525();
    }

    private static long id_4641() {
        return System.currentTimeMillis();
    }

    private static String[] du18pmuh(String var0) {
        return var0.split("\u0002\u0019", -1);
    }

    private static boolean id_4645(Cls_658 var0) {
        return var0.id_0525();
    }

    private void id_4616(Cls_721 var1, float var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8) {
        float var9 = Math.min(var2, var2 + var4) - (var4 == 0.0F ? 0.25F : 0.0F);
        float var10 = Math.min(var3, var3 + var5) - (var5 == 0.0F ? 0.25F : 0.0F);
        float var11 = var4 == 0.0F ? var6 : Math.abs(var4);
        float var12 = var5 == 0.0F ? var6 : Math.abs(var5);
        if (var7) {
            this.id_4625(var1, var9 - var6, var10 - var6, var11 + 1.0F, var12 + 1.0F, var8);
        } else {
            this.id_4625(var1, var9, var10, var11, var12, var8);
        }
    }

    private static String[] Cls_088(String var0) {
        return var0.split("\u0001\u0011", -1);
    }

    private void id_4625(Cls_721 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        var1.drawRect(var2, var3, var4, var5, var6);
    }

    private static boolean id_0442(Cls_658 var0) {
        return var0.id_0525();
    }

    private void id_4610(Cls_721 var1, Cls_600 var2, Cls_552 var3) {
        float var4 = var2.id_4612;
        float var5 = var2.id_4613;
        float var6 = var2.id_2136;
        float var7 = var2.id_4614;
        float var8 = var6 - var4;
        float var9 = var7 - var5;
        if (!(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            this.id_4615(var1, var4, var5, var6, var7, var3);
            float var10 = Math.max(0.5F, this.id_4581.id_0175());
            float var11 = Math.min(var8, var9) * 0.5F;
            Cls_349 var12 = new Cls_349(0.0F, 0.0F, 0.0F, 255.0F);
            if (this.id_4579.id_0179()) {
                for (int var13 = 0; var13 < 4; var13++) {
                    float var14 = (var13 & 1) == 0 ? var4 : var6;
                    float var15 = (var13 & 2) == 0 ? var5 : var7;
                    float var16 = (var13 & 1) == 0 ? 1.0F : -1.0F;
                    float var17 = (var13 & 2) == 0 ? 1.0F : -1.0F;
                    this.id_4616(var1, var14, var15, var16 * var11, 0.0F, var10, true, var12);
                    this.id_4616(var1, var14, var15, 0.0F, var17 * var11, var10, true, var12);
                }
            }

            for (int var19 = 0; var19 < 4; var19++) {
                float var20 = (var19 & 1) == 0 ? var4 : var6;
                float var21 = (var19 & 2) == 0 ? var5 : var7;
                float var22 = (var19 & 1) == 0 ? 1.0F : -1.0F;
                float var23 = (var19 & 2) == 0 ? 1.0F : -1.0F;
                Cls_349 var18 = (var19 & 1) == 0 ? var3.id_4617 : var3.id_4618;
                this.id_4616(var1, var20, var21, var22 * var11, 0.0F, var10, false, var18);
                this.id_4616(var1, var20, var21, 0.0F, var23 * var11, var10, false, var18);
            }
        }
    }
}
