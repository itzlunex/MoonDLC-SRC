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

public class Cls_644 implements Cls_595 {
    private static final Cls_603 id_9755 = null;



    public void id_1885(class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
        this.id_6863(var1, var2, var3, var4, var5, var6, var7, HUDModule.id_1884() ? 0.0F : HUDModule.id_4120());
    }

    public void id_6863(class_4587 var1, float var2, float var3, float var4, float var5, float var6, Color var7, float var8) {
        this.id_9756(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var7, var7, var7, var8);
    }

    public void id_9757(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7) {
        this.id_9756(var1, var2, var3, var4, var5, var6, var7, var7, var7, var7, HUDModule.id_1884() ? 0.0F : HUDModule.id_4120());
    }

    public void id_9758(class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10) {
        this.id_9756(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, HUDModule.id_1884() ? 0.0F : HUDModule.id_4120());
    }

    public void id_9756(
        class_4587 var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10, float var11
    ) {
        float var12 = 0.0F;
        float[] var13 = Cls_117.id_2409(var7);
        float[] var14 = Cls_117.id_2409(var9);
        float[] var15 = Cls_117.id_2409(var10);
        float[] var16 = Cls_117.id_2409(var8);
        float var17 = (var13[3] + var14[3] + var15[3] + var16[3]) / 4.0F;
        Matrix4f var18 = var1.method_23760().method_23761();
        class_276 var19 = class_310.method_1551().method_1522();
        if ((var11 != 1.0F || HUDModule.id_1884()) && !Cls_817.id_9759.isEmpty()) {
            var19 = (class_276)Cls_817.id_9759.getFirst();
        }

        float var20 = 0.8F;
        float var21 = -var20 / 2.0F + var20 * 2.0F;
        float var22 = var20 / 2.0F + var20;
        float var23 = var2 - var21 / 2.0F;
        float var24 = var3 - var22 / 2.0F;
        float var25 = var4 + var21;
        float var26 = var5 + var22;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var19.method_30277());
        class_5944 var27 = id_9755 != null ? id_9755.id_2890() : null;
        if (var27 == null || id_9755.id_2891("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_9755.id_2891("uSize").method_1255(var4, var5);
            id_9755.id_2891("uRadius").method_35657(var6.x, var6.z, var6.w, var6.y);
            id_9755.id_2891("uMix").method_1251(var11);
            id_9755.id_2891("uSmoothness").method_1251(var20);
            id_9755.id_2891("uAlpha").method_1251(var17);
            id_9755.id_2891("uTopLeftColor").method_35657(var13[0], var13[1], var13[2], var13[3]);
            id_9755.id_2891("uBottomLeftColor").method_35657(var14[0], var14[1], var14[2], var14[3]);
            id_9755.id_2891("uBottomRightColor").method_35657(var15[0], var15[1], var15[2], var15[3]);
            id_9755.id_2891("uTopRightColor").method_35657(var16[0], var16[1], var16[2], var16[3]);
            float var28;
            float var29;
            float var30;
            float var31;
            if (var11 != 1.0F) {
                Vector4f var32 = new Vector4f(var2, var3, 0.0F, 1.0F);
                var32.mul(var18);
                Vector4f var33 = new Vector4f(var2 + var4, var3 + var5, 0.0F, 1.0F);
                var33.mul(var18);
                int var34 = class_310.method_1551().method_22683().method_4486();
                int var35 = class_310.method_1551().method_22683().method_4502();
                var28 = var32.x() / var34;
                var29 = var33.x() / var34;
                var30 = 1.0F - var32.y() / var35;
                var31 = 1.0F - var33.y() / var35;
            } else {
                var31 = 0.0F;
                var30 = 0.0F;
                var29 = 0.0F;
                var28 = 0.0F;
            }

            class_287 var36 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var36.method_22918(var18, var23, var24, var12).method_22913(var28, var30).method_39415(var7.getRGB());
            var36.method_22918(var18, var23, var24 + var26, var12).method_22913(var28, var31).method_39415(var9.getRGB());
            var36.method_22918(var18, var23 + var25, var24 + var26, var12).method_22913(var29, var31).method_39415(var10.getRGB());
            var36.method_22918(var18, var23 + var25, var24, var12).method_22913(var29, var30).method_39415(var8.getRGB());
            class_286.method_43433(var36.method_60800());
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
