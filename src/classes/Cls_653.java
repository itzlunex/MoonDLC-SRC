package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_9801;

public final class Cls_653 implements Cls_412, Cls_079 {
    private Cls_653() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static void Cls_640(class_4587 var0, float var1, float var2, float var3) {
        var0.method_22903();
        var0.method_46416(var1, var2, 0.0F);
        var0.method_22907(class_7833.field_40718.rotationDegrees(var3));
        var0.method_46416(-var1, -var2, 0.0F);
    }

    public static void id_2174(boolean var0) {
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.depthMask(false);
        if (var0) {
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        } else {
            RenderSystem.defaultBlendFunc();
        }
    }

    public static void id_2176(class_287 var0) {
        class_9801 var1 = var0.method_60794();
        if (var1 != null) {
            class_286.method_43433(var1);
        }
    }

    public static void Cls_510(class_4587 var0) {
        class_4184 var1 = mc.field_1773.method_19418();
        class_243 var2 = var1.method_19326();
        class_243 var3 = class_243.field_1353.method_1020(var2);
        var0.method_22904(var3.method_10216(), var3.method_10214(), var3.method_10215());
    }

    public static void id_2178() {
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
    }

    public static void id_2367(class_4587 var0, float var1, float var2, float var3) {
        var0.method_22903();
        var0.method_46416(var1, var2, 0.0F);
        var0.method_22905(var3, var3, 1.0F);
        var0.method_46416(-var1, -var2, 0.0F);
    }

    public static void id_9930(class_4587 var0, class_243 var1) {
        class_4184 var2 = mc.field_1773.method_19418();
        class_243 var3 = var2.method_19326();
        class_243 var4 = var1.method_1020(var3);
        var0.method_22904(var4.method_10216(), var4.method_10214(), var4.method_10215());
    }

    public static void id_0257(class_4587 var0) {
        var0.method_22909();
    }
}
