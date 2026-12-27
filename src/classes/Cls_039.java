package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_293.class_5596;
import us.movy.moondlc.Moondlc;

public class Cls_039 implements Cls_412, Cls_079 {
    public static final Supplier id_0974 = Suppliers.memoize(Cls_039::id_0982);
    public static final Supplier id_0975 = Suppliers.memoize(Cls_039::id_0983);
    private final Cls_447 id_0976 = new Cls_447();
    private static Cls_725 id_0977;
    private static Cls_725 id_0978;
    private float id_0979 = 1.0F;
    private float id_0980 = 0.5F;
    private final Cls_788[] id_0981 = new Cls_788[2];

    public void id_0984() {
        if (id_0977 != null && id_0978 != null) {
            if (this.id_0976.Cls_363(25L)) {
                class_276 var1 = mc.method_1522();
                if (var1 != null && var1.method_30277() > 0 && var1.field_1482 > 0 && var1.field_1481 > 0) {
                    this.id_0979 = Cls_645.id_0985();
                    float var2 = this.id_0979 - 0.5F;
                    float var3;
                    float var4;
                    byte var5;
                    if (var2 >= 0.0F) {
                        var3 = Math.max(0.005F, var2);
                        var4 = 0.5F;
                        if (var2 > 5.0F) {
                            var5 = 7;
                        } else if (var2 > 3.0F) {
                            var5 = 5;
                        } else {
                            var5 = 3;
                        }
                    } else {
                        float var6 = class_3532.method_15363(this.id_0979 / 0.5F, 0.0F, 1.0F);
                        var4 = 1.0F - 0.5F * var6;
                        var3 = 0.005F;
                        var5 = 3;
                    }

                    Cls_788 var16 = (Cls_788)id_0974.get();
                    Cls_788 var7 = (Cls_788)id_0975.get();
                    var16.setDownscale(var4).setLinear();
                    var7.setDownscale(var4).setLinear();
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    int var8 = Cls_182.method_4486();
                    int var9 = Cls_182.method_4502();
                    id_0977.id_0986();
                    id_0977.FakePlayerModule(var3, var1.field_1482, var1.field_1481);
                    var16.setup();
                    var1.method_35610();
                    RenderSystem.setShaderTexture(0, var1.method_30277());
                    this.id_0987(0.0F, 0.0F, var8, var9);
                    var16.stop();
                    Cls_788[] var10 = this.id_0981;
                    var10[0] = var16;
                    var10[1] = var7;

                    for (int var11 = 1; var11 < var5; var11++) {
                        int var12 = var11 & 1;
                        int var13 = var12 ^ 1;
                        Cls_788 var14 = var10[var13];
                        Cls_788 var15 = var10[var12];
                        var15.setup();
                        var14.method_35610();
                        RenderSystem.setShaderTexture(0, var14.method_30277());
                        id_0977.FakePlayerModule(var3, var14.field_1482, var14.field_1481);
                        this.id_0987(0.0F, 0.0F, var8, var9);
                        var14.method_1242();
                        var15.stop();
                    }

                    id_0978.id_0986();

                    for (int var17 = 0; var17 < var5; var17++) {
                        int var18 = var17 & 1;
                        int var19 = var18 ^ 1;
                        Cls_788 var20 = var10[var18];
                        Cls_788 var21 = var10[var19];
                        var21.setup();
                        var20.method_35610();
                        RenderSystem.setShaderTexture(0, var20.method_30277());
                        id_0978.FakePlayerModule(var3, var20.field_1482, var20.field_1481);
                        this.id_0987(0.0F, 0.0F, var8, var9);
                        var20.method_1242();
                        var20.stop();
                    }

                    var1.method_1242();
                    var1.method_1235(true);
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                }
            }
        }
    }

    private static Cls_788 id_0982() {
        return new Cls_788(false).setLinear();
    }

    public void Cls_054(float var1) {
        this.id_0980 = var1;
    }

    public static int id_0988() {
        return ((Cls_788)id_0975.get()).method_30277();
    }

    public void id_0989(float var1) {
        this.id_0979 = var1;
    }

    private void id_0987(float var1, float var2, float var3, float var4) {
        byte var5 = -1;
        class_287 var6 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var6.method_22912(var1, var2, 0.0F).method_22913(0.0F, 1.0F).method_39415(var5);
        var6.method_22912(var1, var2 + var4, 0.0F).method_22913(0.0F, 0.0F).method_39415(var5);
        var6.method_22912(var1 + var3, var2 + var4, 0.0F).method_22913(1.0F, 0.0F).method_39415(var5);
        var6.method_22912(var1 + var3, var2, 0.0F).method_22913(1.0F, 1.0F).method_39415(var5);
        class_286.method_43433(var6.method_60800());
    }

    private static Cls_788 id_0983() {
        return new Cls_788(false).setLinear();
    }

    public void id_0990() {
        id_0977 = new Cls_725(Moondlc.id("kawase_down/data"));
        id_0978 = new Cls_725(Moondlc.id("kawase_up/data"));
    }
}
