package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import net.minecraft.class_10142;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Cls_765 implements Cls_595 {
    private static final Cls_603 id_11014 = null;



    public void id_11015(class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7, float var8) {
        this.id_9364(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var7, var7, var7, var8);
    }

    public void id_11016(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7) {
        this.id_9364(var1, var2, var3, var4, var5, var6, var7, var7, var7, var7, HUDModule.id_1884() ? 1.0F : HUDModule.id_4120());
    }

    public void id_11017(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10) {
        this.id_9364(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, HUDModule.id_1884() ? 1.0F : HUDModule.id_4120());
    }

    public void id_1886(class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
        this.id_11015(var1, var2, var3, var4, var5, var6, var7, HUDModule.id_1884() ? 1.0F : HUDModule.id_4120());
    }

    public void id_9364(
        class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10, float var11
    ) {
        float var12 = 0.0F;
        float[] var13 = Cls_117.id_2409(var7);
        float var14 = var13[3];
        Matrix4f var15 = var1.method_23760().method_23761();
        class_276 var16 = class_310.method_1551().method_1522();
        if ((var11 != 1.0F || HUDModule.id_1884()) && !Cls_817.id_9759.isEmpty()) {
            var16 = (class_276)Cls_817.id_9759.getFirst();
        }

        float var17 = 0.5F;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var16.method_30277());
        class_5944 var18 = id_11014 != null ? id_11014.id_2890() : null;
        if (var18 == null || id_11014.id_2891("Size") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_11014.id_2891("Size").method_1255(var4, var5);
            id_11014.id_2891("Radius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_11014.id_2891("Smoothness").method_1251(var17);
            id_11014.id_2891("CornerSmoothness").method_1251(2.0F);
            id_11014.id_2891("GlobalAlpha").method_1251(var14 * var11);
            id_11014.id_2891("FresnelPower").method_1251(50.0F * var11);
            id_11014.id_2891("FresnelColor").method_1249(var13[0], var13[1], var13[2]);
            id_11014.id_2891("FresnelAlpha").method_1251(1.0F);
            id_11014.id_2891("BaseAlpha").method_1251(var14);
            id_11014.id_2891("FresnelInvert").method_35649(1);
            id_11014.id_2891("FresnelMix").method_1251(0.0F);
            id_11014.id_2891("DistortStrength").method_1251(0.08F);
            Vector4f var19 = new Vector4f(var2, var3, 0.0F, 1.0F);
            var19.mul(var15);
            Vector4f var20 = new Vector4f(var2 + var4, var3 + var5, 0.0F, 1.0F);
            var20.mul(var15);
            int var21 = class_310.method_1551().method_22683().method_4486();
            int var22 = class_310.method_1551().method_22683().method_4502();
            float var23 = var19.x() / var21;
            float var24 = var20.x() / var21;
            float var25 = 1.0F - var19.y() / var22;
            float var26 = 1.0F - var20.y() / var22;
            id_11014.id_2891("TextureBounds").method_35657(Math.min(var23, var24), Math.max(var23, var24), Math.min(var26, var25), Math.max(var26, var25));
            class_287 var27 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var27.method_22918(var15, var2, var3, var12).method_22913(var23, var25).method_39415(var7.getRGB());
            var27.method_22918(var15, var2, var3 + var5, var12).method_22913(var23, var26).method_39415(var9.getRGB());
            var27.method_22918(var15, var2 + var4, var3 + var5, var12).method_22913(var24, var26).method_39415(var10.getRGB());
            var27.method_22918(var15, var2 + var4, var3, var12).method_22913(var24, var25).method_39415(var8.getRGB());
            class_286.method_43433(var27.method_60800());
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
