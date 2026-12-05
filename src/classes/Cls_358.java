package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_10142;
import net.minecraft.class_1044;
import net.minecraft.class_241;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_6367;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class Cls_358 implements Cls_172 {
    public static final float id_6274 = 0.8F;
    public static Cls_461 id_6275;
    private static Cls_461 id_3934;
    private static Cls_461 id_1987;
    private static Cls_461 Cls_061;
    private static Cls_461 id_6276;
    private static Cls_461 id_6277;
    private static Cls_461 id_6278;
    private static Cls_461 id_6279;
    private static Cls_461 id_1757;
    private static Cls_461 Cls_330;
    private static Cls_264 id_6280;
    private static Supplier id_6281;
    private static class_276 id_3467;
    private static Set id_0532 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static final int bfy5ee8gg1he = 309695489;
    private static final int e42a8t6gctwxz = -634031979;
    private static volatile int jv$e0qbw5hhh;

    private Cls_358() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static boolean isShaderReady(Cls_461 s) {
        return s != null && s.id_6284("Size") != null;
    }



    public static void id_6283(class_4587 var0, float var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6, Cls_259 var7, Cls_259 var8, Cls_259 var9) {
        if (!isShaderReady(id_6279)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.method_23760().method_23761(), var1, var2, var3, var4, var5.topLeftRadius(), var5.bottomLeftRadius(), var5.bottomRightRadius(), var5.topRightRadius(), var6.id_2231(), var7.id_2231(), var8.id_2231(), var9.id_2231());
            return;
        }
        var0.method_22903();
        Matrix4f var10 = var0.method_23760().method_23761();
        float var11 = 0.8F;
        id_6279.id_3867();
        id_6279.id_6284("Size").method_1255(var3, var4);
        id_6279.id_6284("Radius").method_35657(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
        id_6279.id_6284("Smoothness").method_1251(var11);
        id_6279.id_6284("TopLeftColor").method_35657(var6.id_4873() / 255.0F, var6.id_4102() / 255.0F, var6.id_5117() / 255.0F, var6.id_5121() / 255.0F);
        id_6279.id_6284("BottomLeftColor").method_35657(var7.id_4873() / 255.0F, var7.id_4102() / 255.0F, var7.id_5117() / 255.0F, var7.id_5121() / 255.0F);
        id_6279.id_6284("BottomRightColor").method_35657(var8.id_4873() / 255.0F, var8.id_4102() / 255.0F, var8.id_5117() / 255.0F, var8.id_5121() / 255.0F);
        id_6279.id_6284("TopRightColor").method_35657(var9.id_4873() / 255.0F, var9.id_4102() / 255.0F, var9.id_5117() / 255.0F, var9.id_5121() / 255.0F);
        id_6285();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float var14 = var1 - var12 / 2.0F;
        float var15 = var2 - var13 / 2.0F;
        float var16 = var3 + var12;
        float var17 = var4 + var13;
        class_287 var18 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var18.method_22918(var10, var14, var15, 0.0F).method_39415(var6.id_2231());
        var18.method_22918(var10, var14, var15 + var17, 0.0F).method_39415(var7.id_2231());
        var18.method_22918(var10, var14 + var16, var15 + var17, 0.0F).method_39415(var8.id_2231());
        var18.method_22918(var10, var14 + var16, var15, 0.0F).method_39415(var9.id_2231());
        class_286.method_43433(var18.method_60800());
        id_4176();
        var0.method_22909();
    }

    public static void id_2238(class_4587 var0, float var1, float var2, float var3, float var4, Cls_259 var5) {
        var0.method_22903();
        Matrix4f var6 = var0.method_23760().method_23761();
        RenderSystem.setShader(class_10142.field_53876);
        id_6285();
        class_287 var7 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var7.method_22918(var6, var1, var2 + var4, 0.0F).method_39415(var5.id_2231());
        var7.method_22918(var6, var1 + var3, var2 + var4, 0.0F).method_39415(var5.id_2231());
        var7.method_22918(var6, var1 + var3, var2, 0.0F).method_39415(var5.id_2231());
        var7.method_22918(var6, var1, var2, 0.0F).method_39415(var5.id_2231());
        class_286.method_43433(var7.method_60800());
        id_4176();
        var0.method_22909();
    }

    public static void id_2240(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (!isShaderReady(id_6276)) {
            us.movy.moondlc.RenderFallback.drawRoundedBorder(var0.method_23760().method_23761(), var1, var2, var3, var4, var5, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.id_2231());
            return;
        }
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        float var9 = 0.8F;
        float var10 = 1.0F;
        id_6276.id_3867();
        id_6276.id_6284("Size").method_1255(var3, var4);
        id_6276.id_6284("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_6276.id_6284("Smoothness").method_1255(var9, var10);
        id_6276.id_6284("Thickness").method_1251(var5);
        id_6285();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float var13 = var1 - var11 / 2.0F;
        float var14 = var2 - var12 / 2.0F;
        float var15 = var3 + var11;
        float var16 = var4 + var12;
        class_287 var17 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var17.method_22918(var8, var13, var14, 0.0F).method_39415(var7.id_2231());
        var17.method_22918(var8, var13, var14 + var16, 0.0F).method_39415(var7.id_2231());
        var17.method_22918(var8, var13 + var15, var14 + var16, 0.0F).method_39415(var7.id_2231());
        var17.method_22918(var8, var13 + var15, var14, 0.0F).method_39415(var7.id_2231());
        class_286.method_43433(var17.method_60800());
        id_4176();
        var0.method_22909();
    }

    public static void id_6286(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (!isShaderReady(id_1757)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.method_23760().method_23761(), var1, var2, var3, var4, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.id_2231());
            return;
        }
        class_276 var8 = class_310.method_1551().method_1522();
        class_6367 var9 = (class_6367)id_6281.get();
        if (var9.field_1482 != var8.field_1482 || var9.field_1481 != var8.field_1481) {
            var9.method_1234(var8.field_1482, var8.field_1481);
        }

        var0.method_22903();
        Matrix4f var10 = var0.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        var9.method_1235(false);
        boolean var11 = GL11.glIsEnabled(3089);
        boolean var12 = GL11.glIsEnabled(2960);
        if (var11) {
            GL11.glDisable(3089);
        }

        if (var12) {
            GL11.glDisable(2960);
        }

        var8.method_1237(var9.field_1482, var9.field_1481);
        if (var11) {
            GL11.glEnable(3089);
        }

        if (var12) {
            GL11.glEnable(2960);
        }

        var8.method_1235(true);
        RenderSystem.setShaderTexture(0, var9.method_30277());
        id_1757.id_3867();
        id_1757.id_6284("Size").method_1255(var3, var4);
        id_1757.id_6284("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1757.id_6284("Smoothness").method_1251(1.0F);
        id_1757.id_6284("BlurRadius").method_1251(var5);
        int var13 = mc.method_22683().method_4486();
        int var14 = mc.method_22683().method_4502();
        float var15 = var1 / var13;
        float var16 = (var14 - var2 - var4) / var14;
        float var17 = var3 / var13;
        float var18 = var4 / var14;
        class_287 var19 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var19.method_22918(var10, var1, var2, 0.0F).method_22913(var15, var16 + var18).method_39415(var7.id_2231());
        var19.method_22918(var10, var1, var2 + var4, 0.0F).method_22913(var15, var16).method_39415(var7.id_2231());
        var19.method_22918(var10, var1 + var3, var2 + var4, 0.0F).method_22913(var15 + var17, var16).method_39415(var7.id_2231());
        var19.method_22918(var10, var1 + var3, var2, 0.0F).method_22913(var15 + var17, var16 + var18).method_39415(var7.id_2231());
        class_286.method_43433(var19.method_60800());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        var0.method_22909();
    }

    public static void id_2659() {
        id_6275 = new Cls_461(Cls_126.id("rectangle/data"), class_290.field_1576);
        id_3934 = new Cls_461(Cls_126.id("squircle/data"), class_290.field_1576);
        Cls_061 = new Cls_461(Cls_126.id("squircle_texture/data"), class_290.field_1575);
        id_1987 = new Cls_461(Cls_126.id("texture/data"), class_290.field_1575);
        id_6276 = new Cls_461(Cls_126.id("border/data"), class_290.field_1576);
        id_6277 = new Cls_461(Cls_126.id("corner/data"), class_290.field_1576);
        id_6278 = new Cls_461(Cls_126.id("loading/data"), class_290.field_1576);
        id_6279 = new Cls_461(Cls_126.id("gradient_rectangle/data"), class_290.field_1576);
        id_1757 = new Cls_461(Cls_126.id("blur/data"), class_290.field_1576);
        Cls_330 = new Cls_461(Cls_126.id("metanoise/data"), class_290.field_1576);
    }

    public static void id_6287(class_4587 var0, class_2960 var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        id_6288(var0, var1, var2, var3, var4, var4, var5, var6, 0.125F, 0.125F, 0.25F, 0.25F);
    }

    public static void id_6274(class_2960 var0) {
        if (var0 != null) {
            try {
                class_1044 var1 = class_310.method_1551().method_1531().method_4619(var0);
                if (var1 != null) {
                    var1.method_4527(true, true);
                    int var2 = var1.method_4624();
                    if (var2 > 0 && id_0532.add(var0)) {
                        GL11.glBindTexture(3553, var2);
                        GL11.glTexParameteri(3553, 33085, 8);
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, 9987);
                        GL11.glTexParameteri(3553, 10240, 9729);
                        GL11.glTexParameteri(3553, 10242, 33071);
                        GL11.glTexParameteri(3553, 10243, 33071);
                    }
                }
            } catch (Exception var3) {
            }
        }
    }

    public static void id_6289(class_4587 var0, float var1, float var2, float var3, float var4, int var5) {
        id_5181.id_5776(
            var0,
            var1,
            var2,
            var3,
            var4,
            var5,
            Cls_168.id_3278(
                Cls_126.getInstance().getThemeManager().Cls_138().Cls_140(),
                Cls_126.getInstance().getThemeManager().Cls_138().Cls_140(),
                Cls_126.getInstance().getThemeManager().Cls_138().id_1648(),
                Cls_126.getInstance().getThemeManager().Cls_138().id_1648()
            )
        );
    }

    public static void id_2239(class_4587 var0, Cls_565 var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        id_0603(var0, var1.id_6290(), var2, var3, var4, var5, 0.0F, 1.0F, 0.0F, 1.0F, var6);
    }

    public static void id_6291() {
        id_6280.method_1236(0.0F, 0.0F, 0.0F, 1.0F);
        id_6280.setup();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        mc.method_1522().method_35610();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, mc.method_1522().method_30277());
        id_6292(0.0F, 0.0F, id_3124.method_4486(), id_3124.method_4502(), true);
        mc.method_1522().method_1242();
        RenderSystem.disableBlend();
        mc.method_1522().method_1235(true);
        id_6280.stop();
    }

    public static void id_6293(class_4587 var0, class_241 var1, class_241 var2, Cls_259 var3) {
        var0.method_22903();

        try {
            Matrix4f var4 = var0.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53876);
            RenderSystem.lineWidth(1.0F);
            id_6285();
            class_287 var5 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_29345, class_290.field_1576);
            var5.method_22918(var4, var1.field_1343, var1.field_1342, 0.0F).method_39415(var3.id_2231());
            var5.method_22918(var4, var2.field_1343, var2.field_1342, 0.0F).method_39415(var3.id_2231());
            class_286.method_43433(var5.method_60800());
            id_4176();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            var0.method_22909();
        }
    }

    private static float id_6294(float var0, float var1, float var2, float var3, float var4) {
        float var5 = 1.0F - var0;
        float var6 = var0 * var0;
        float var7 = var5 * var5;
        return var7 * var5 * var1 + 3.0F * var7 * var0 * var2 + 3.0F * var5 * var6 * var3 + var6 * var0 * var4;
    }

    private static void id_6292(float var0, float var1, float var2, float var3, boolean var4) {
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        int var6 = 16777215;
        float var7 = var4 ? 0.0F : 1.0F;
        float var8 = var4 ? 1.0F : 0.0F;
        var5.method_22912(var0, var1, 0.0F).method_22913(0.0F, var8).method_39415(-1);
        var5.method_22912(var0, var1 + var3, 0.0F).method_22913(0.0F, var7).method_39415(-1);
        var5.method_22912(var0 + var2, var1 + var3, 0.0F).method_22913(1.0F, var7).method_39415(-1);
        var5.method_22912(var0 + var2, var1, 0.0F).method_22913(1.0F, var8).method_39415(-1);
        class_286.method_43433(var5.method_60800());
    }

    public static void id_2235(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (id_3934 != null && id_3934.id_6295 != null) {
            var0.method_22903();
            Matrix4f var8 = var0.method_23760().method_23761();
            float var9 = 0.8F;
            id_3934.id_3867();
            id_3934.id_6284("Size").method_1255(var3, var4);
            id_3934.id_6284("Radius")
                .method_35657(
                    var6.topLeftRadius() * var5 / 2.0F,
                    var6.bottomLeftRadius() * var5 / 2.0F,
                    var6.topRightRadius() * var5 / 2.0F,
                    var6.bottomRightRadius() * var5 / 2.0F
                );
            id_3934.id_6284("Smoothness").method_1251(var9);
            id_3934.id_6284("CornerSmoothness").method_1251(var5);
            id_6285();
            float var10 = -var9 / 2.0F + var9 * 2.0F;
            float var11 = var9 / 2.0F + var9;
            float var12 = var1 - var10 / 2.0F;
            float var13 = var2 - var11 / 2.0F;
            float var14 = var3 + var10;
            float var15 = var4 + var11;
            class_287 var16 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var16.method_22918(var8, var12, var13, 0.0F).method_39415(var7.id_2231());
            var16.method_22918(var8, var12, var13 + var15, 0.0F).method_39415(var7.id_2231());
            var16.method_22918(var8, var12 + var14, var13 + var15, 0.0F).method_39415(var7.id_2231());
            var16.method_22918(var8, var12 + var14, var13, 0.0F).method_39415(var7.id_2231());
            class_286.method_43433(var16.method_60800());
            id_4176();
            var0.method_22909();
        } else {
            id_2236(var0, var1, var2, var3, var4, var6, var7);
        }
    }

    public static void id_6296(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7, float var8) {
        var0.method_22903();
        Matrix4f var9 = var0.method_23760().method_23761();
        float var10 = 0.8F;
        float var11 = 1.0F;
        id_6277.id_3867();
        id_6277.id_6284("Size").method_1255(var3, var4);
        id_6277.id_6284("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_6277.id_6284("Smoothness").method_1255(var10, var11);
        id_6277.id_6284("Thickness").method_1251(var5);
        id_6277.id_6284("CornerIndex").method_1251(var8);
        id_6285();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float var14 = var1 - var12 / 2.0F;
        float var15 = var2 - var13 / 2.0F;
        float var16 = var3 + var12;
        float var17 = var4 + var13;
        class_287 var18 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var18.method_22918(var9, var14, var15, 0.0F).method_39415(var7.id_2231());
        var18.method_22918(var9, var14, var15 + var17, 0.0F).method_39415(var7.id_2231());
        var18.method_22918(var9, var14 + var16, var15 + var17, 0.0F).method_39415(var7.id_2231());
        var18.method_22918(var9, var14 + var16, var15, 0.0F).method_39415(var7.id_2231());
        class_286.method_43433(var18.method_60800());
        id_4176();
        var0.method_22909();
    }

    public static void id_6297(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_168 var6) {
        var0.method_22903();
        Matrix4f var7 = var0.method_23760().method_23761();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        id_6285();
        class_287 var8 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var8.method_22918(var7, var2, var3, 0.0F).method_22913(0.0F, 0.0F).method_39415(var6.id_3281().id_2231());
        var8.method_22918(var7, var2, var3 + var5, 0.0F).method_22913(0.0F, 1.0F).method_39415(var6.id_3279().id_2231());
        var8.method_22918(var7, var2 + var4, var3 + var5, 0.0F).method_22913(1.0F, 1.0F).method_39415(var6.id_3277().id_2231());
        var8.method_22918(var7, var2 + var4, var3, 0.0F).method_22913(1.0F, 0.0F).method_39415(var6.id_3276().id_2231());
        class_286.method_43433(var8.method_60800());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }

    public static void id_5822(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
    }

    public static void id_6298(class_4587 var0, class_287 var1, double var2, double var4, double var6, double var8, double var10, Cls_259 var12) {
        Matrix4f var13 = var0.method_23760().method_23761();
        var1.method_22918(var13, (float)var2, (float)(var4 + var10), (float)var6).method_22913(0.0F, 1.0F).method_39415(var12.id_2231());
        var1.method_22918(var13, (float)(var2 + var8), (float)(var4 + var10), (float)var6).method_22913(1.0F, 1.0F).method_39415(var12.id_2231());
        var1.method_22918(var13, (float)(var2 + var8), (float)var4, (float)var6).method_22913(1.0F, 0.0F).method_39415(var12.id_2231());
        var1.method_22918(var13, (float)var2, (float)var4, (float)var6).method_22913(0.0F, 0.0F).method_39415(var12.id_2231());
    }

    public static void id_6288(
        class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7, float var8, float var9, float var10, float var11
    ) {
        var0.method_22903();
        Matrix4f var12 = var0.method_23760().method_23761();
        float var13 = 0.8F;
        id_1987.id_3867();
        RenderSystem.setShaderTexture(0, var1);
        id_1987.id_6284("Size").method_1255(var4, var5);
        id_1987.id_6284("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1987.id_6284("Smoothness").method_1251(var13);
        id_6285();
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float var16 = var2 - var14 / 2.0F;
        float var17 = var3 - var15 / 2.0F;
        float var18 = var4 + var14;
        float var19 = var5 + var15;
        class_287 var20 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var20.method_22918(var12, var16, var17, 0.0F).method_22913(var8, var9).method_39415(var7.id_2231());
        var20.method_22918(var12, var16, var17 + var19, 0.0F).method_22913(var8, var11).method_39415(var7.id_2231());
        var20.method_22918(var12, var16 + var18, var17 + var19, 0.0F).method_22913(var10, var11).method_39415(var7.id_2231());
        var20.method_22918(var12, var16 + var18, var17, 0.0F).method_22913(var10, var9).method_39415(var7.id_2231());
        class_286.method_43433(var20.method_60800());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }

    private static class_6367 id_6282() {
        return new class_6367(1920, 1024, false);
    }

    public static void id_2237(class_4587 var0, float var1, float var2, float var3, float var4, Cls_549 var5, Cls_168 var6) {
        id_6283(var0, var1, var2, var3, var4, var5, var6.id_3281(), var6.id_3279(), var6.id_3277(), var6.id_3276());
    }

    private static String[] q7w0wh3xb(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static void id_6299(class_4587 var0, class_241 var1, class_241 var2, class_241 var3, class_241 var4, Cls_259 var5, int var6) {
        var0.method_22903();

        try {
            Matrix4f var7 = var0.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53876);
            RenderSystem.lineWidth(1.0F);
            id_6285();
            class_287 var8 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_29345, class_290.field_1576);

            for (int var9 = 0; var9 <= var6; var9++) {
                float var10 = (float)var9 / var6;
                float var11 = (float)us.m0vy.moondlc.m0vyguard.id_1757.id_6300(var10, var1.field_1343, var2.field_1343, var3.field_1343, var4.field_1343);
                float var12 = (float)us.m0vy.moondlc.m0vyguard.id_1757.id_6300(var10, var1.field_1342, var2.field_1342, var3.field_1342, var4.field_1342);
                var8.method_22918(var7, var11, var12, 0.0F).method_39415(var5.id_2231());
            }

            class_286.method_43433(var8.method_60800());
            id_4176();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            var0.method_22909();
        }
    }

    public static void id_6301(class_4587 var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_259 var7, Cls_549 var8) {
        var1 -= 0.3F;
        var2 -= 0.3F;
        var3 += 0.6F;
        var4 += 0.6F;
        id_6296(var0, var1, var2, var6, var6, var5, var8, var7, 0.0F);
        id_6296(var0, var1 + var3 - var6, var2, var6, var6, var5, var8, var7, 1.0F);
        id_6296(var0, var1, var2 + var4 - var6, var6, var6, var5, var8, var7, 2.0F);
        id_6296(var0, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, var8, var7, 3.0F);
    }

    public static void id_6302(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_549 var6) {
        id_6303(var0, var1, var2, var3, var4, var5, var6, Cls_259.id_4219);
    }

    public static void id_6285() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
    }

    public static void id_6304(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        id_6275.id_3867();
        id_6275.id_6284("Size").method_1255(var3, var4);
        id_6275.id_6284("Radius")
            .method_35657(var6.topLeftRadius() * 3.0F, var6.bottomLeftRadius() * 3.0F, var6.topRightRadius() * 3.0F, var6.bottomRightRadius() * 3.0F);
        id_6275.id_6284("Smoothness").method_1251(var5);
        id_6285();
        float var9 = -var5 / 2.0F + var5 * 2.0F;
        float var10 = var5 / 2.0F + var5;
        float var11 = var1 - var9 / 2.0F;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 + var9;
        float var14 = var4 + var10;
        class_287 var15 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var15.method_22918(var8, var11, var12, 0.0F).method_39415(var7.id_2231());
        var15.method_22918(var8, var11, var12 + var14, 0.0F).method_39415(var7.id_2231());
        var15.method_22918(var8, var11 + var13, var12 + var14, 0.0F).method_39415(var7.id_2231());
        var15.method_22918(var8, var11 + var13, var12, 0.0F).method_39415(var7.id_2231());
        class_286.method_43433(var15.method_60800());
        id_4176();
        var0.method_22909();
    }

    public static void id_2236(class_4587 var0, float var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        if (id_6275 != null && id_6275.id_6295 != null) {
            var0.method_22903();
            Matrix4f var7 = var0.method_23760().method_23761();
            float var8 = 0.8F;
            id_6275.id_3867();
            id_6275.id_6284("Size").method_1255(var3, var4);
            id_6275.id_6284("Radius").method_35657(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
            id_6275.id_6284("Smoothness").method_1251(var8);
            id_6285();
            float var9 = -var8 / 2.0F + var8 * 2.0F;
            float var10 = var8 / 2.0F + var8;
            float var11 = var1 - var9 / 2.0F;
            float var12 = var2 - var10 / 2.0F;
            float var13 = var3 + var9;
            float var14 = var4 + var10;
            class_287 var15 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var15.method_22918(var7, var11, var12, 0.0F).method_39415(var6.id_2231());
            var15.method_22918(var7, var11, var12 + var14, 0.0F).method_39415(var6.id_2231());
            var15.method_22918(var7, var11 + var13, var12 + var14, 0.0F).method_39415(var6.id_2231());
            var15.method_22918(var7, var11 + var13, var12, 0.0F).method_39415(var6.id_2231());
            class_286.method_43433(var15.method_60800());
            id_4176();
            var0.method_22909();
        } else {
            id_2238(var0, var1, var2, var3, var4, var6);
        }
    }

    private static CallSite binn4c9ritt3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ bfy5ee8gg1he ^ var1.hashCode()) + var5 + e42a8t6gctwxz + var8 ^ bfy5ee8gg1he, 4) + e42a8t6gctwxz
                );
            }

            String[] var9 = q7w0wh3xb(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static int jv$q6znfx0tv549tm(Object[] var0, int var1) {
        int var2 = var1 ^ -659851631;

        for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var4 != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(var4), 5) + var3 * 1315423911;
            }
        }

        return var2;
    }

    private static Object jv$c9oyhym94(String var0, Object[] var1, int var2) throws Throwable {
        String var3 = jv$ct629dbse(var0, var2);
        if ((jv$q6znfx0tv549tm(var1, var2) ^ var3.length()) == 972789295) {
            jv$dfu8kg1wv(var3, var1, var2);
        }

        String[] var4 = var3.split("\u001d", -1);
        int var9 = Integer.parseInt(var4[0]);
        Class var5 = Class.forName(var4[1].replace('/', '.'));
        MethodType var6 = MethodType.fromMethodDescriptorString(var4[3], var5.getClassLoader());
        Lookup var7 = MethodHandles.lookup();
        MethodHandle var8;
        if (var9 == 0) {
            var8 = var7.findStatic(var5, var4[2], var6);
        } else {
            var8 = var7.findVirtual(var5, var4[2], var6);
        }

        return var8.invokeWithArguments(var1);
    }

    private static String jv$ct629dbse(String var0, int var1) {
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = (char)(var2[var3] ^ (var1 * 131 ^ var3 * 17 ^ 581850699) & 65535);
        }

        return new String(var2);
    }

    private static Object jv$dfu8kg1wv(String var0, Object[] var1, int var2) {
        jv$e0qbw5hhh = jv$q6znfx0tv549tm(var1, var2) ^ var0.length();
        return (jv$e0qbw5hhh & 3) == 4 ? var0.substring(0, 0) : null;
    }

    public static void id_6305(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7, boolean var8, boolean var9) {
    }

    public static void id_4276(class_4587 var0, class_2960 var1, double var2, double var4, double var6, double var8, double var10, Cls_259 var12) {
        RenderSystem.setShaderTexture(0, var1);
        class_287 var13 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        Matrix4f var14 = var0.method_23760().method_23761();
        var13.method_22918(var14, (float)var2, (float)(var4 + var10), (float)var6).method_22913(0.0F, 1.0F).method_39415(var12.id_2231());
        var13.method_22918(var14, (float)(var2 + var8), (float)(var4 + var10), (float)var6).method_22913(1.0F, 1.0F).method_39415(var12.id_2231());
        var13.method_22918(var14, (float)(var2 + var8), (float)var4, (float)var6).method_22913(1.0F, 0.0F).method_39415(var12.id_2231());
        var13.method_22918(var14, (float)var2, (float)var4, (float)var6).method_22913(0.0F, 0.0F).method_39415(var12.id_2231());
        class_286.method_43433(var13.method_60800());
    }

    public static void id_0603(
        class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_259 var10
    ) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        var0.method_22903();
        int var11 = var10.id_2231();
        Matrix4f var12 = var0.method_23760().method_23761();
        float var13 = var2 + var4;
        float var14 = var3 + var5;
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        class_287 var15 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var15.method_22918(var12, var2, var3, 0.0F).method_22913(var6, var8).method_39415(var11);
        var15.method_22918(var12, var2, var14, 0.0F).method_22913(var6, var9).method_39415(var11);
        var15.method_22918(var12, var13, var14, 0.0F).method_22913(var7, var9).method_39415(var11);
        var15.method_22918(var12, var13, var3, 0.0F).method_22913(var7, var8).method_39415(var11);
        class_286.method_43433(var15.method_60800());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
        RenderSystem.disableBlend();
    }

    private static void id_6306(class_4587 var0, class_2960 var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        id_6288(var0, var1, var2, var3, var4, var4, var5, var6, 0.625F, 0.125F, 0.75F, 0.25F);
        RenderSystem.disableBlend();
    }

    public static void id_6307(class_4587 var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_259 var7, Cls_259 var8) {
        if (Cls_330 != null && Cls_330.id_6295 != null) {
            var0.method_22903();
            Matrix4f var9 = var0.method_23760().method_23761();
            Cls_330.id_3867();
            Cls_330.id_6284("Size").method_1255(var3, var4);
            Cls_330.id_6284("Time").method_1251(var5);
            Cls_330.id_6284("BgColor").method_35657(var7.id_4873() / 255.0F, var7.id_4102() / 255.0F, var7.id_5117() / 255.0F, var7.id_5121() / 255.0F);
            Cls_330.id_6284("OutlineColor").method_35657(var8.id_4873() / 255.0F, var8.id_4102() / 255.0F, var8.id_5117() / 255.0F, var8.id_5121() / 255.0F);
            Cls_330.id_6284("Radius").method_35657(var6, var6, var6, var6);
            Cls_330.id_6284("Smoothness").method_1251(0.8F);
            id_6285();
            class_287 var10 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var10.method_22918(var9, var1, var2, 0.0F).method_1336(255, 255, 255, 255);
            var10.method_22918(var9, var1, var2 + var4, 0.0F).method_1336(255, 255, 255, 255);
            var10.method_22918(var9, var1 + var3, var2 + var4, 0.0F).method_1336(255, 255, 255, 255);
            var10.method_22918(var9, var1 + var3, var2, 0.0F).method_1336(255, 255, 255, 255);
            class_286.method_43433(var10.method_60800());
            id_4176();
            var0.method_22909();
        } else {
            id_2236(var0, var1, var2, var3, var4, Cls_549.all(var6), var7);
        }
    }

    public static void id_4176() {
        Object[] var0 = new Object[0];
        jv$q6znfx0tv549tm(var0, -854239708);
        try {
            jv$c9oyhym94(
                "\ueae4\uead8\uea95\uea88\ueafd\ueaae\ueadf\ueacc\uea36\uea2c\uea10\uea08\uea37\uea6b\uea56\uea4a\uebbe\ueb90\uebd5\uebf3\uebaf\uebc2\uebdb\ueb20\ueb38\ueb18\ueb03\ueb6c\ueb27\ueb6b\ueb4f\ue8b5\ue890\ue880\ue8e4\ue8d4\ue8c9\ue8d2\ue826\ue826\ue811\ue870\ue87a\ue866\ue84b\ue848\ue9b8\ue9a7\ue981\ue9d7\ue9ea\ue9d2\ue9ce\ue935\ue95f\ue95b\ue945\ue94b\ue913\ue95a\ue91d\ueee9\ueea8\ueec2\ueef7\ueee3\uee84",
                var0,
                364781749
            );
        } catch (Throwable ignored) {
        }
    }

    public static void Cls_517(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (id_6278 != null && id_6278.id_6295 != null) {
            var0.method_22903();
            Matrix4f var8 = var0.method_23760().method_23761();
            float var9 = 0.8F;
            id_6278.id_3867();
            id_6278.id_6284("Size").method_1255(var3, var4);
            id_6278.id_6284("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
            id_6278.id_6284("Smoothness").method_1251(var9);
            id_6278.id_6284("Progress").method_1251(var5);
            id_6278.id_6284("StripeWidth").method_1251(0.0F);
            id_6278.id_6284("Fade").method_1251(0.5F);
            id_6285();
            float var10 = -var9 / 2.0F + var9 * 2.0F;
            float var11 = var9 / 2.0F + var9;
            float var12 = var1 - var10 / 2.0F;
            float var13 = var2 - var11 / 2.0F;
            float var14 = var3 + var10;
            float var15 = var4 + var11;
            class_287 var16 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var16.method_22918(var8, var12, var13, 0.0F).method_39415(var7.id_2231());
            var16.method_22918(var8, var12, var13 + var15, 0.0F).method_39415(var7.id_2231());
            var16.method_22918(var8, var12 + var14, var13 + var15, 0.0F).method_39415(var7.id_2231());
            var16.method_22918(var8, var12 + var14, var13, 0.0F).method_39415(var7.id_2231());
            class_286.method_43433(var16.method_60800());
            id_4176();
            var0.method_22909();
        } else {
            id_2236(var0, var1, var2, var3, var4, var6, var7);
        }
    }

    public static void id_2241(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        var0.method_22903();
        Matrix4f var7 = var0.method_23760().method_23761();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        id_6285();
        class_287 var8 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var8.method_22918(var7, var2, var3, 0.0F).method_22913(0.0F, 0.0F).method_39415(var6.id_2231());
        var8.method_22918(var7, var2, var3 + var5, 0.0F).method_22913(0.0F, 1.0F).method_39415(var6.id_2231());
        var8.method_22918(var7, var2 + var4, var3 + var5, 0.0F).method_22913(1.0F, 1.0F).method_39415(var6.id_2231());
        var8.method_22918(var7, var2 + var4, var3, 0.0F).method_22913(1.0F, 0.0F).method_39415(var6.id_2231());
        class_286.method_43433(var8.method_60800());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }

    public static void id_6303(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        float var9 = 0.8F;
        id_1987.id_3867();
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        id_1987.id_6284("Size").method_1255(var4, var5);
        id_1987.id_6284("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1987.id_6284("Smoothness").method_1251(var9);
        id_6285();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 - var11 / 2.0F;
        float var14 = var4 + var10;
        float var15 = var5 + var11;
        class_287 var16 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var16.method_22918(var8, var12, var13, 0.0F).method_22913(0.0F, 0.0F).method_39415(var7.id_2231());
        var16.method_22918(var8, var12, var13 + var15, 0.0F).method_22913(0.0F, 1.0F).method_39415(var7.id_2231());
        var16.method_22918(var8, var12 + var14, var13 + var15, 0.0F).method_22913(1.0F, 1.0F).method_39415(var7.id_2231());
        var16.method_22918(var8, var12 + var14, var13, 0.0F).method_22913(1.0F, 0.0F).method_39415(var7.id_2231());
        class_286.method_43433(var16.method_60800());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }
}
