package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public class Cls_202 extends Cls_493 {
    @Override
    public void id_0448() {
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_4034() && id_4035 != null) {
            TargetEspModule var2 = TargetEspModule.Cls_479();
            class_4184 var3 = mc.field_1773.method_19418();
            double var4 = Cls_493.id_4036() - var3.method_19326().field_1352;
            double var6 = Cls_493.id_4037() - var3.method_19326().field_1350;
            float var8 = var2.id_4038().id_0175();
            float var9 = var2.id_4039().id_0175();
            float var10 = id_4035.method_17682() * var9;
            double var11 = Math.sin(System.currentTimeMillis() / (400.0 / Math.max(var8, 0.1F)));
            double var13 = Cls_493.id_4040() - var3.method_19326().field_1351 + Math.min(var11 + 0.95, var10);
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.setShader(class_10142.field_53876);
            class_4587 var15 = var1.id_0335();
            Matrix4f var16 = var15.method_23760().method_23761();
            class_287 var17 = class_289.method_1348().method_60827(class_5596.field_27380, class_290.field_1576);
            int var18 = var2.id_4041(255).getRGB();
            float var19 = (var18 >> 16 & 0xFF) / 255.0F;
            float var20 = (var18 >> 8 & 0xFF) / 255.0F;
            float var21 = (var18 & 0xFF) / 255.0F;
            float var22 = (float)id_4042.id_1127() * var2.id_4043().id_0175();
            float var23 = this.id_1501(var1.id_0333());
            float var24 = id_4035.method_17681() * var2.id_4044().id_0175() * var23;
            float var25 = var2.Cls_399().id_0175() * var23;

            for (float var26 = 0.0F; var26 <= 6.440264939859076; var26 = (float)(var26 + 0.15707963267948966)) {
                double var27 = var4 + var24 * Math.cos(var26);
                double var29 = var6 + var24 * Math.sin(var26);
                var17.method_22918(var16, (float)var27, (float)(var13 - Math.cos(System.currentTimeMillis() / 400.0) / (2.0 / var25)), (float)var29)
                    .method_22915(var19, var20, var21, 0.01F * var22);
                var17.method_22918(var16, (float)var27, (float)var13, (float)var29).method_22915(var19, var20, var21, var22);
            }

            class_286.method_43433(var17.method_60800());
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private static String[] oa0lz20z(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
