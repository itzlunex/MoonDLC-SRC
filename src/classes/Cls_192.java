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
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public class Cls_192 {


    public void id_3723(class_4587 var1, float var2, float var3, float var4, float var5, int var6) {
        Matrix4f var7 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(var5);
        class_287 var8 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);
        int var9 = Math.max(16, (int)(var4 * 2.0F));

        for (int var10 = 0; var10 <= var9; var10++) {
            float var11 = (float)(var10 * 3.141592653589793 * 2.0 / var9);
            float var12 = var2 + (float)Math.cos(var11) * var4;
            float var13 = var3 + (float)Math.sin(var11) * var4;
            var8.method_22918(var7, var12, var13, 0.0F).method_39415(var6);
        }

        class_286.method_43433(var8.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void id_3304(class_4587 var1) {
        var1.method_22909();
    }

    public void id_3724(class_4587 var1, float var2, float var3, double var4) {
        var1.method_22903();
        var1.method_46416(var2, var3, 0.0F);
        var1.method_22905((float)var4, (float)var4, 1.0F);
        var1.method_46416(-var2, -var3, 0.0F);
    }

    public void id_3725(class_4587 var1, float var2, float var3, float var4, int var5) {
        Cls_058.id_1192.id_1790(var1, var2 - var4, var3 - var4, var4 * 2.0F, var4 * 2.0F, var4, new Color(var5, true));
    }

    public void id_3726(class_4587 var1, float var2, float var3, double var4) {
        var1.method_22903();
        var1.method_46416(var2, var3, 0.0F);
        var1.method_22905(1.0F, (float)var4, 1.0F);
        var1.method_46416(-var2, -var3, 0.0F);
    }
}
