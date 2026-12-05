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

public class Cls_483 {
    private static final Cls_603 id_8292 = null;



    public void id_1888(class_4587 var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8) {
        this.id_8293(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var8);
    }

    public void id_8293(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, float var7, Color var8) {
        Matrix4f var9 = var1.method_23760().method_23761();
        float var10 = 0.8F;
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float var13 = var2 - var11 / 2.0F;
        float var14 = var3 - var12 / 2.0F;
        float var15 = var4 + var11;
        float var16 = var5 + var12;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        class_5944 var17 = id_8292 != null ? id_8292.id_2890() : null;
        if (var17 == null || id_8292.id_2891("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.drawRoundedBorder(var9, var2, var3, var4, var5, var7, var6.x, var6.y, var6.w, var6.z, var8.getRGB());
        } else {
            id_8292.id_2891("uSize").method_1255(var4, var5);
            id_8292.id_2891("uRadius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_8292.id_2891("uSmoothness").method_1251(var10);
            id_8292.id_2891("uThickness").method_1251(var7);
            int var18 = var8.getRGB();
            class_287 var19 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
            var19.method_22918(var9, var13, var14, 0.0F).method_39415(var18);
            var19.method_22918(var9, var13, var14 + var16, 0.0F).method_39415(var18);
            var19.method_22918(var9, var13 + var15, var14 + var16, 0.0F).method_39415(var18);
            var19.method_22918(var9, var13 + var15, var14, 0.0F).method_39415(var18);
            class_286.method_43433(var19.method_60800());
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
