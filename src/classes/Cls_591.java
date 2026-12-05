package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_10149;
import net.minecraft.class_10156;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_5944;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class Cls_591 {
    public static class_10156 id_8697 = new class_10156(net.minecraft.class_2960.method_60655("moondlc", "core/msdf_font/data"), class_290.field_1575, class_10149.field_53930);
    private static final int b4sjlczstkfj = -563902990;
    private static final int rtnwq8x6 = -975946272;

    private Cls_591() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static CallSite l9sxqtgygsk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ b4sjlczstkfj ^ var1.hashCode() ^ var5 + rtnwq8x6 + var8 * 882038825) + b4sjlczstkfj) ^ rtnwq8x6
                );
            }

            String[] var9 = rfirduhnjk0y(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] rfirduhnjk0y(String var0) {
        return var0.split("\u0007\u0017", -1);
    }

    public static void id_2323(Cls_701 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7, boolean var8, float var9, float var10) {
        float var11 = var0.id_2008(var1, var2) * 2.0F;
        id_2322(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
    }

    public static void id_2305(Cls_701 var0, class_2561 var1, float var2, Matrix4f var3, float var4, float var5, float var6) {
        id_7508(var0, var1, var2, var3, var4, var5, var6, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_7508(
        Cls_701 var0, class_2561 var1, float var2, Matrix4f var3, float var4, float var5, float var6, boolean var7, float var8, float var9, float var10
    ) {
        float var11 = 0.05F;
        float var12 = 0.5F;
        float var13 = 0.0F;
        if (var0 == null || var0.id_6618() == 0 || id_8697 == null) {
            us.movy.moondlc.RenderFallback.drawText(var3, var1, var4, var5, var2, -1);
            return;
        }
        List<id_8215> var14 = id_8634.id_9340(var1, id_2313.id_9341.id_2304());
        float var15 = var4;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var0.id_6618());
        class_5944 var16 = RenderSystem.setShader(id_8697);
        var16.method_34582("Range").method_1251(var0.id_9342().range());
        var16.method_34582("Thickness").method_1251(var11);
        var16.method_34582("Smoothness").method_1251(var12);
        var16.method_34582("EnableFadeout").method_35649(var7 ? 1 : 0);
        var16.method_34582("FadeoutStart").method_1251(var8);
        var16.method_34582("FadeoutEnd").method_1251(var9);
        var16.method_34582("MaxWidth").method_1251(var10);
        var16.method_34582("TextPosX").method_1251(var4);
        class_287 var17 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

        for (id_8215 var19 : var14) {
            var0.id_7583(var3, var17, var19.id_8691, var2, var11 * 0.5F * var2, var13 - 0.3F, var15 - 0.75F, var5 + var2 * 0.7F, var6, var19.id_9343);
            var15 += var0.id_2008(var19.id_8691, var2);
        }

        class_9801 var20 = var17.method_60794();
        if (var20 != null) {
            class_286.method_43433(var20);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void id_2322(
        Cls_701 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7, boolean var8, float var9, float var10, float var11
    ) {
        var1 = var1.replace("і", "i").replace("І", "I");
        if (var0 == null || var0.id_6618() == 0 || id_8697 == null) {
            us.movy.moondlc.RenderFallback.drawText(var4, var1, var5, var6, var2, var3);
            return;
        }
        float var12 = 0.05F;
        float var13 = 0.5F;
        float var14 = 0.0F;
        if (Cls_289.id_5498() != null) {
            var0.id_7583(var4, Cls_289.id_5498().Cls_392(), var1, var2, var12 * 0.5F * var2, var14, var5 - 0.75F, var6 + var2 * 0.7F, var7, var3);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, var0.id_6618());
            class_5944 var15 = RenderSystem.setShader(id_8697);
            var15.method_34582("Range").method_1251(var0.id_9342().range());
            var15.method_34582("Thickness").method_1251(var12);
            var15.method_34582("Smoothness").method_1251(var13);
            var15.method_34582("EnableFadeout").method_35649(var8 ? 1 : 0);
            var15.method_34582("FadeoutStart").method_1251(var9);
            var15.method_34582("FadeoutEnd").method_1251(var10);
            var15.method_34582("MaxWidth").method_1251(var11);
            var15.method_34582("TextPosX").method_1251(var5);
            class_287 var16 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var0.id_7583(var4, var16, var1, var2, var12 * 0.5F * var2, var14, var5 - 0.75F, var6 + var2 * 0.7F, var7, var3);
            class_9801 var17 = var16.method_60794();
            if (var17 != null) {
                class_286.method_43433(var17);
            }

            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void id_2303(Cls_701 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7) {
        id_2322(var0, var1, var2, var3, var4, var5, var6, var7, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_9344(Cls_701 var0, class_2561 var1, float var2, Matrix4f var3, float var4, float var5, float var6, boolean var7, float var8, float var9) {
        float var10 = var0.id_2009(var1, var2) * 2.0F;
        id_7508(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }
}
