package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Cls_205 {
    private static final Cls_603 id_4073 = null;



    public void id_4074(class_4587 var1, float var2, float var3, float var4, float var5, Color var6, float var7) {
        Matrix4f var8 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        float var9 = (float)Math.atan2(var5 - var3, var4 - var2);
        float var10 = var7 / 2.0F;
        float var11 = (float)Math.sin(var9) * var10;
        float var12 = (float)Math.cos(var9) * var10;
        int var13 = var6.getRGB();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var14.method_22918(var8, var2 - var11, var3 + var12, 0.0F).method_39415(var13);
        var14.method_22918(var8, var2 + var11, var3 - var12, 0.0F).method_39415(var13);
        var14.method_22918(var8, var4 + var11, var5 - var12, 0.0F).method_39415(var13);
        var14.method_22918(var8, var4 - var11, var5 + var12, 0.0F).method_39415(var13);
        class_286.method_43433(var14.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void id_1790(class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
        this.Cls_207(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7);
    }

    public void Cls_207(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7) {
        Matrix4f var8 = var1.method_23760().method_23761();
        float var9 = 0.8F;
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 - var11 / 2.0F;
        float var14 = var4 + var10;
        float var15 = var5 + var11;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        class_5944 var16 = id_4073 != null ? id_4073.id_2890() : null;
        if (var16 == null || id_4073.id_2891("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.fillRoundedRect(var8, var2, var3, var4, var5, var6.x, var6.y, var6.w, var6.z, var7.getRGB());
        } else {
            id_4073.id_2891("uSize").method_1255(var4, var5);
            id_4073.id_2891("uRadius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_4073.id_2891("uSmoothness").method_1251(var9);
            float var17 = 0.0F;
            int var18 = var7.getRGB();
            class_287 var19 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
            var19.method_22918(var8, var12, var13, var17).method_39415(var18);
            var19.method_22918(var8, var12, var13 + var15, var17).method_39415(var18);
            var19.method_22918(var8, var12 + var14, var13 + var15, var17).method_39415(var18);
            var19.method_22918(var8, var12 + var14, var13, var17).method_39415(var18);
            class_286.method_43433(var19.method_60800());
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
