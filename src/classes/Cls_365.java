package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_742;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Cls_365 implements Cls_595 {
    private static final Cls_603 id_6394 = new Cls_603(class_2960.method_60655("moondlc", "core/texture/data"), class_290.field_1575);



    public void id_3068(
        class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7, float var8, float var9, float var10, float var11, int var12
    ) {
        this.id_6395(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var8, var9, var10, var11, var12);
    }

    public void id_6395(
        class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, float var8, float var9, float var10, float var11, int var12
    ) {
        Matrix4f var13 = var1.method_23760().method_23761();
        float var14 = 0.0F;
        float var15 = 0.8F;
        float var16 = -var15 / 2.0F + var15 * 2.0F;
        float var17 = var15 / 2.0F + var15;
        float var18 = var2 - var16 / 2.0F;
        float var19 = var3 - var17 / 2.0F;
        float var20 = var4 + var16;
        float var21 = var5 + var17;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var12);
        class_5944 var22 = id_6394 != null ? id_6394.id_2890() : null;
        if (var22 == null || id_6394.id_2891("Size") == null) {
            RenderSystem.setShader(class_10142.field_53880);
            class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var23.method_22918(var13, var2, var3, var14).method_22913(var8, var9).method_39415(var7.getRGB());
            var23.method_22918(var13, var2, var3 + var5, var14).method_22913(var8, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var2 + var4, var3 + var5, var14).method_22913(var8 + var10, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var2 + var4, var3, var14).method_22913(var8 + var10, var9).method_39415(var7.getRGB());
            class_286.method_43433(var23.method_60800());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_6394.id_2891("Size").method_1255(var4, var5);
            id_6394.id_2891("Radius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_6394.id_2891("Smoothness").method_1251(var15);
            class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var23.method_22918(var13, var18, var19, var14).method_22913(var8, var9).method_39415(var7.getRGB());
            var23.method_22918(var13, var18, var19 + var21, var14).method_22913(var8, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var18 + var20, var19 + var21, var14).method_22913(var8 + var10, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var18 + var20, var19, var14).method_22913(var8 + var10, var9).method_39415(var7.getRGB());
            class_286.method_43433(var23.method_60800());
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void id_6396(
        class_4587 var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        Color var7,
        float var8,
        float var9,
        float var10,
        float var11,
        class_2960 var12
    ) {
        this.id_6397(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var8, var9, var10, var11, var12);
    }

    public void id_6397(
        class_4587 var1,
        float var2,
        float var3,
        float var4,
        float var5,
        Vector4f var6,
        Color var7,
        float var8,
        float var9,
        float var10,
        float var11,
        class_2960 var12
    ) {
        Matrix4f var13 = var1.method_23760().method_23761();
        float var14 = 0.0F;
        float var15 = 0.8F;
        float var16 = -var15 / 2.0F + var15 * 2.0F;
        float var17 = var15 / 2.0F + var15;
        float var18 = var2 - var16 / 2.0F;
        float var19 = var3 - var17 / 2.0F;
        float var20 = var4 + var16;
        float var21 = var5 + var17;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var12);
        class_5944 var22 = id_6394 != null ? id_6394.id_2890() : null;
        if (var22 == null || id_6394.id_2891("Size") == null) {
            RenderSystem.setShader(class_10142.field_53880);
            class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var23.method_22918(var13, var2, var3, var14).method_22913(var8, var9).method_39415(var7.getRGB());
            var23.method_22918(var13, var2, var3 + var5, var14).method_22913(var8, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var2 + var4, var3 + var5, var14).method_22913(var8 + var10, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var2 + var4, var3, var14).method_22913(var8 + var10, var9).method_39415(var7.getRGB());
            class_286.method_43433(var23.method_60800());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_6394.id_2891("Size").method_1255(var4, var5);
            id_6394.id_2891("Radius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_6394.id_2891("Smoothness").method_1251(var15);
            class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var23.method_22918(var13, var18, var19, var14).method_22913(var8, var9).method_39415(var7.getRGB());
            var23.method_22918(var13, var18, var19 + var21, var14).method_22913(var8, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var18 + var20, var19 + var21, var14).method_22913(var8 + var10, var9 + var11).method_39415(var7.getRGB());
            var23.method_22918(var13, var18 + var20, var19, var14).method_22913(var8 + var10, var9).method_39415(var7.getRGB());
            class_286.method_43433(var23.method_60800());
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void id_5646(class_4587 var1, class_1657 var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9) {
        class_2960 var10 = ((class_742)var2).method_52814().comp_1626();
        float var11 = 0.125F;
        float var12 = 0.625F;
        float var13 = var7 * 2.0F;
        Cls_058.id_1196.id_6396(var1, var3 + var7, var4 + var7, var5 - var13, var6 - var13, var8, var9, var11, var11, var11, var11, var10);
        Cls_058.id_1196.id_6396(var1, var3, var4, var5, var6, var8, var9, var12, var11, var11, var11, var10);
    }
}
