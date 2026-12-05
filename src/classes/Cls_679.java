package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4604;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Cls_679 implements Cls_595 {
    private final List id_5426 = new ArrayList();
    private final List id_2188 = new ArrayList();
    private final List id_10168 = new ArrayList();
    private static final int u7lyond0 = -1606734874;
    private static final int ufra2eh = 2139863114;



    public void id_9994(class_4587 var1) {
        class_4184 var2 = class_310.method_1551().field_1773.method_19418();
        class_243 var3 = var2.method_19326();
        class_4604 var4 = new class_4604(var1.method_23760().method_23761(), RenderSystem.getProjectionMatrix());
        var4.method_23088(var3.field_1352, var3.field_1351, var3.field_1350);
        this.id_10169(this.id_2188, var4, var1);
        this.id_7201(this.id_10168, var4, var1);
        this.id_10170(this.id_5426, var4, var1);
        this.id_2188.clear();
        this.id_10168.clear();
        this.id_5426.clear();
    }

    private void id_10171(class_243 var1, class_243 var2, class_4587 var3, class_287 var4, Color var5) {
        class_243 var6 = class_310.method_1551().field_1773.method_19418().method_19326();
        float var7 = (float)(var1.field_1352 - var6.field_1352);
        float var8 = (float)(var1.field_1351 - var6.field_1351);
        float var9 = (float)(var1.field_1350 - var6.field_1350);
        float var10 = var7 + (float)var2.field_1352;
        float var11 = var8 + (float)var2.field_1351;
        float var12 = var9 + (float)var2.field_1350;
        this.id_10172(var3, var4, var7, var8, var9, var10, var8, var9, var10, var11, var9, var7, var11, var9, var5);
        this.id_10172(var3, var4, var7, var8, var12, var10, var8, var12, var10, var11, var12, var7, var11, var12, var5);
        this.id_10172(var3, var4, var7, var8, var9, var7, var8, var12, var7, var11, var12, var7, var11, var9, var5);
        this.id_10172(var3, var4, var10, var8, var9, var10, var8, var12, var10, var11, var12, var10, var11, var9, var5);
        this.id_10172(var3, var4, var7, var8, var9, var10, var8, var9, var10, var8, var12, var7, var8, var12, var5);
        this.id_10172(var3, var4, var7, var11, var9, var10, var11, var9, var10, var11, var12, var7, var11, var12, var5);
    }

    private void id_7201(List<id_0351> var1, class_4604 var2, class_4587 var3) {
        if (!var1.isEmpty()) {
            for (id_0351 var5 : var1) {
                class_238 var6 = new class_238(var5.id_10173, var5.id_10173.method_1019(var5.id_9211));
                if (var2.method_23093(var6)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    class_289 var7 = class_289.method_1348();
                    class_287 var8 = var7.method_60827(class_5596.field_27377, class_290.field_29337);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(class_10142.field_53864);
                    RenderSystem.lineWidth(var5.id_10174);
                    this.id_7944(var5.id_10173, var5.id_9211, var3, var8, var5.id_8173, var5.id_4764);
                    class_286.method_43433(var8.method_60800());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private void id_7944(class_243 var1, class_243 var2, class_4587 var3, class_287 var4, Color var5, float var6) {
        class_243 var7 = class_310.method_1551().field_1773.method_19418().method_19326();
        float var8 = (float)(var1.field_1352 - var7.field_1352);
        float var9 = (float)(var1.field_1351 - var7.field_1351);
        float var10 = (float)(var1.field_1350 - var7.field_1350);
        float var11 = var8 + (float)var2.field_1352;
        float var12 = var9 + (float)var2.field_1351;
        float var13 = var10 + (float)var2.field_1350;
        this.id_10175(var3, var4, var5, var8, var9, var10, var11, var9, var10, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var10, var11, var9, var13, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var13, var8, var9, var13, var6, var6);
        this.id_10175(var3, var4, var5, var8, var9, var13, var8, var9, var10, var6, var6);
        this.id_10175(var3, var4, var5, var8, var12, var10, var11, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var11, var12, var10, var11, var12, var13, var6, var6);
        this.id_10175(var3, var4, var5, var11, var12, var13, var8, var12, var13, var6, var6);
        this.id_10175(var3, var4, var5, var8, var12, var13, var8, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var8, var9, var10, var8, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var10, var11, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var8, var9, var13, var8, var12, var13, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var13, var11, var12, var13, var6, var6);
    }

    private void id_6131(class_4587 var1, class_4588 var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9) {
        class_4665 var10 = var1.method_23760();
        Matrix4f var11 = var10.method_23761();
        Vector3f var12 = this.id_10176(var3, var4, var5, var6, var7, var8);
        var2.method_22918(var11, var3, var4, var5)
            .method_1336(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
            .method_60831(var10, var12.x, var12.y, var12.z);
        var2.method_22918(var11, var6, var7, var8)
            .method_1336(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
            .method_60831(var10, var12.x, var12.y, var12.z);
    }

    private static CallSite qiod4sudu2cq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ u7lyond0 ^ var1.hashCode() ^ var5 + ufra2eh + var8 * -2012411073) + u7lyond0) ^ ufra2eh
                );
            }

            String[] var9 = s7by1vmtjn(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private void id_10177(class_243 var1, class_243 var2, class_4587 var3, class_287 var4, Color var5) {
        class_243 var6 = class_310.method_1551().field_1773.method_19418().method_19326();
        float var7 = (float)(var1.field_1352 - var6.field_1352);
        float var8 = (float)(var1.field_1351 - var6.field_1351);
        float var9 = (float)(var1.field_1350 - var6.field_1350);
        float var10 = var7 + (float)var2.field_1352;
        float var11 = var8 + (float)var2.field_1351;
        float var12 = var9 + (float)var2.field_1350;
        this.id_6131(var3, var4, var7, var8, var9, var10, var8, var9, var5);
        this.id_6131(var3, var4, var10, var8, var9, var10, var8, var12, var5);
        this.id_6131(var3, var4, var10, var8, var12, var7, var8, var12, var5);
        this.id_6131(var3, var4, var7, var8, var12, var7, var8, var9, var5);
        this.id_6131(var3, var4, var7, var11, var9, var10, var11, var9, var5);
        this.id_6131(var3, var4, var10, var11, var9, var10, var11, var12, var5);
        this.id_6131(var3, var4, var10, var11, var12, var7, var11, var12, var5);
        this.id_6131(var3, var4, var7, var11, var12, var7, var11, var9, var5);
        this.id_6131(var3, var4, var7, var8, var9, var7, var11, var9, var5);
        this.id_6131(var3, var4, var10, var8, var9, var10, var11, var9, var5);
        this.id_6131(var3, var4, var7, var8, var12, var7, var11, var12, var5);
        this.id_6131(var3, var4, var10, var8, var12, var10, var11, var12, var5);
    }

    private void id_10175(
        class_4587 var1, class_287 var2, Color var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
    ) {
        float var12 = var7 - var4;
        float var13 = var8 - var5;
        float var14 = var9 - var6;
        float var15 = class_3532.method_15355(var12 * var12 + var13 * var13 + var14 * var14);
        if (!class_3532.method_15347(var15, 0.0F)) {
            float var16 = 0.0F;

            while (var16 < 1.0F) {
                float var17 = var16;
                float var18 = Math.min(var16 + var10 / var15, 1.0F);
                if (var18 > var17) {
                    float var19 = var4 + var12 * var17;
                    float var20 = var5 + var13 * var17;
                    float var21 = var6 + var14 * var17;
                    float var22 = var4 + var12 * var18;
                    float var23 = var5 + var13 * var18;
                    float var24 = var6 + var14 * var18;
                    this.id_6131(var1, var2, var19, var20, var21, var22, var23, var24, var3);
                }

                var16 = var18;
                var16 = Math.min(var16 + var11 / var15, 1.0F);
            }
        }
    }

    private Vector3f id_10176(float var1, float var2, float var3, float var4, float var5, float var6) {
        float var7 = var4 - var1;
        float var8 = var5 - var2;
        float var9 = var6 - var3;
        float var10 = class_3532.method_15355(var7 * var7 + var8 * var8 + var9 * var9);
        return new Vector3f(var7 / var10, var8 / var10, var9 / var10);
    }

    public void id_10178(float var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8, Cls_274 var9, float var10) {
        class_243 var11 = new class_243(var1, var2, var3);
        class_243 var12 = new class_243(var4 - var1, var5 - var2, var6 - var3);
        switch (var9.ordinal()) {
            case 0:
                this.id_2188.add(new id_4273(var11, var12, var8));
                break;
            case 1:
                this.id_5426.add(new id_10179(var11, var12, var7, var8));
                break;
            case 2:
                this.id_10168.add(new id_0351(var11, var12, var7, var8, var10));
        }
    }

    private void id_10172(
        class_4587 var1,
        class_287 var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        Color var15
    ) {
        class_4665 var16 = var1.method_23760();
        Matrix4f var17 = var16.method_23761();
        Vector3f var18 = new Vector3f(0.0F, 0.0F, 1.0F);
        var2.method_22918(var17, var3, var4, var5)
            .method_1336(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .method_60831(var16, var18.x, var18.y, var18.z);
        var2.method_22918(var17, var6, var7, var8)
            .method_1336(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .method_60831(var16, var18.x, var18.y, var18.z);
        var2.method_22918(var17, var9, var10, var11)
            .method_1336(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .method_60831(var16, var18.x, var18.y, var18.z);
        var2.method_22918(var17, var12, var13, var14)
            .method_1336(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .method_60831(var16, var18.x, var18.y, var18.z);
    }

    private static String[] s7by1vmtjn(String var0) {
        return var0.split("\b\u001e", -1);
    }

    private void id_10169(List<id_4273> var1, class_4604 var2, class_4587 var3) {
        if (!var1.isEmpty()) {
            for (id_4273 var5 : var1) {
                class_238 var6 = new class_238(var5.id_6864, var5.id_6864.method_1019(var5.HitBubblesModule));
                if (var2.method_23093(var6)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    class_289 var7 = class_289.method_1348();
                    class_287 var8 = var7.method_60827(class_5596.field_27382, class_290.field_1576);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(class_10142.field_53876);
                    this.id_10171(var5.id_6864, var5.HitBubblesModule, var3, var8, var5.id_10180);
                    class_286.method_43433(var8.method_60800());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private void id_10170(List<id_10179> var1, class_4604 var2, class_4587 var3) {
        if (!var1.isEmpty()) {
            for (id_10179 var5 : var1) {
                class_238 var6 = new class_238(var5.id_6754, var5.id_6754.method_1019(var5.id_10181));
                if (var2.method_23093(var6)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    class_289 var7 = class_289.method_1348();
                    class_287 var8 = var7.method_60827(class_5596.field_27377, class_290.field_29337);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(class_10142.field_53864);
                    RenderSystem.lineWidth(var5.id_8926);
                    this.id_10177(var5.id_6754, var5.id_10181, var3, var8, var5.id_10182);
                    class_286.method_43433(var8.method_60800());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }
}
