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

public class Cls_292 implements Cls_595 {
    private static final Cls_603 id_3017 = null;



    public void id_5503(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10) {
        Matrix4f var11 = var1.method_23760().method_23761();
        float var12 = 0.0F;
        float var13 = 1.0F;
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float var16 = var2 - var14 / 2.0F;
        float var17 = var3 - var15 / 2.0F;
        float var18 = var4 + var14;
        float var19 = var5 + var15;
        float[] var20 = Cls_117.id_2409(var7);
        float[] var21 = Cls_117.id_2409(var9);
        float[] var22 = Cls_117.id_2409(var10);
        float[] var23 = Cls_117.id_2409(var8);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        class_5944 var24 = id_3017 != null ? id_3017.id_2890() : null;
        if (var24 == null || id_3017.id_2891("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.fillRoundedRect(var11, var2, var3, var4, var5, var6.x, var6.y, var6.w, var6.z, var7.getRGB(), var9.getRGB(), var10.getRGB(), var8.getRGB());
        } else {
            id_3017.id_2891("uSize").method_1255(var4, var5);
            id_3017.id_2891("uRadius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_3017.id_2891("uSmoothness").method_1251(var13);
            id_3017.id_2891("uTopLeftColor").method_35657(var20[0], var20[1], var20[2], var20[3]);
            id_3017.id_2891("uBottomLeftColor").method_35657(var21[0], var21[1], var21[2], var21[3]);
            id_3017.id_2891("uBottomRightColor").method_35657(var22[0], var22[1], var22[2], var22[3]);
            id_3017.id_2891("uTopRightColor").method_35657(var23[0], var23[1], var23[2], var23[3]);
            class_287 var25 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
            var25.method_22918(var11, var16, var17, var12).method_39415(var7.getRGB());
            var25.method_22918(var11, var16, var17 + var19, var12).method_39415(var9.getRGB());
            var25.method_22918(var11, var16 + var18, var17 + var19, var12).method_39415(var10.getRGB());
            var25.method_22918(var11, var16 + var18, var17, var12).method_39415(var8.getRGB());
            class_286.method_43433(var25.method_60800());
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void id_1877(class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7, Color var8, Color var9, Color var10) {
        this.id_5503(var1, var2, var3, var4, var5, new Vector4f(var6), var7, var8, var9, var10);
    }
}
