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
import us.movy.moondlc.Moondlc;

public final class Cls_372 {
    public static class_10156 id_1188 = new class_10156(Moondlc.id("core/msdf_font/data"), class_290.field_1575, class_10149.field_53930);
    private static final int id_6413 = -1747392404;
    private static final int id_6414 = 992449866;
    private static final int id_2243 = -1933678869;
    private static final int id_3816 = -392589987;
    private static final int pr9ofvyqkh7ea = 344586284;
    private static final int zd9d1ad26 = -1771023146;

    private Cls_372() {
        throw new UnsupportedOperationException("This is a util".concat("ity class a").concat("nd cannot b").concat("e instantiated"));
    }



    public static void Cls_713(
        Cls_258 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7, boolean var8, float var9, float var10, float var11
    ) {
        var1 = var1.replace("і", "i").replace("І", "I");
        float var12 = 0.05F;
        float var13 = 0.5F;
        float var14 = 0.0F;
        NameProtectModule var15 = (NameProtectModule)Moondlc.getInstance().getModuleManager().id_0006(NameProtectModule.class);
        if (var15.id_0007()) {
            var1 = var15.id_5145(var1);
        }

        if (var0 == null || var0.id_1187() == 0 || id_1188 == null) {
            us.movy.moondlc.RenderFallback.drawText(var4, var1, var5, var6, var2, var3);
            return;
        }

        if (Cls_419.id_0538() != null) {
            var0.id_2748(var4, Cls_419.id_0538().id_1961(), var1, var2, var12 * 0.5F * var2, var14, var5, var6 + var2 * 0.7F, var7, var3);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, var0.id_1187());
            class_5944 var16 = RenderSystem.setShader(id_1188);
            var16.method_34582("Range").method_1251(var0.id_1189().range());
            var16.method_34582("Thickness").method_1251(var12);
            var16.method_34582("Smoothness").method_1251(var13);
            var16.method_34582("EnableFadeout").method_35649(var8 ? 1 : 0);
            var16.method_34582("FadeoutStart").method_1251(var9);
            var16.method_34582("FadeoutEnd").method_1251(var10);
            var16.method_34582("MaxWidth").method_1251(var11);
            var16.method_34582("TextPosX").method_1251(var5);
            class_287 var17 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var0.id_2748(var4, var17, var1, var2, var12 * 0.5F * var2, var14, var5, var6 + var2 * 0.7F, var7, var3);
            class_9801 var18 = var17.method_60794();
            if (var18 != null) {
                class_286.method_43433(var18);
            }

            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void Cls_380(Cls_258 var0, class_2561 var1, float var2, Matrix4f var3, float var4, float var5, float var6, boolean var7, float var8, float var9) {
        float var10 = var0.id_5150(var1, var2) * 2.0F;
        id_1532(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    private static CallSite rxj2fk2a62mndf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ pr9ofvyqkh7ea ^ var1.hashCode() ^ var5 + zd9d1ad26 ^ var8 * 328027169 ^ pr9ofvyqkh7ea, 21)
                        ^ zd9d1ad26
                );
            }

            String[] var9 = yjjtu23t(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] id_4716(String var0) {
        int var1 = -809702820;
        var1 = Integer.rotateLeft(var1 * 1851612229, 25) ^ 2093749784;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ -1428881789;
        if ((var2 ^ var1) != -1428881789) {
            int var10000 = (1701319903 ^ var1) + 1973552151;
        }

        return var0.split("\b\u0013", -1);
    }

    public static void id_1532(
        Cls_258 var0, class_2561 var1, float var2, Matrix4f var3, float var4, float var5, float var6, boolean var7, float var8, float var9, float var10
    ) {
        float var11 = 0.05F;
        float var12 = 0.5F;
        float var13 = 0.0F;
        if (var0 == null || var0.id_1187() == 0 || id_1188 == null) {
            us.movy.moondlc.RenderFallback.drawText(var3, var1, var4, var5, var2, -1);
            return;
        }
        List<id_6418> var14 = id_6416.id_6417(var1, Cls_312.id_1988.Cls_623());
        float var15 = var4;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var0.id_1187());
        class_5944 var16 = RenderSystem.setShader(id_1188);
        var16.method_34582("Range").method_1251(var0.id_1189().range());
        var16.method_34582("Thickness").method_1251(var11);
        var16.method_34582("Smoothness").method_1251(var12);
        var16.method_34582("EnableFadeout").method_35649(var7 ? 1 : 0);
        var16.method_34582("FadeoutStart").method_1251(var8);
        var16.method_34582("FadeoutEnd").method_1251(var9);
        var16.method_34582("MaxWidth").method_1251(var10);
        var16.method_34582("TextPosX").method_1251(var4);
        class_287 var17 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

        for (id_6418 var19 : var14) {
            var0.id_2748(var3, var17, var19.AnimationModule, var2, var11 * 0.5F * var2, var13 - 0.3F, var15 - 0.75F, var5 + var2 * 0.7F, var6, var19.Cls_125);
            var15 += var0.id_4633(var19.AnimationModule, var2);
        }

        class_9801 var20 = var17.method_60794();
        if (var20 != null) {
            class_286.method_43433(var20);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void id_6167(
        Cls_258 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7, boolean var8, float var9, float var10
    ) {
        float var11 = var0.id_4633(var1, var2) * 2.0F;
        Cls_713(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
    }

    private static String id_6419(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -609421215;
            var6 = Integer.rotateLeft(var6 * 496124039, 16) ^ -1660197880;
            var6 = var2 ^ var6;
            int var7 = var6 ^ -661813773;
            if ((var7 ^ var6) != -661813773) {
                int var10000 = (52526482 ^ var6) + 680761008;
            }

            if ((764 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1288644780 ^ var2 ^ var5 * -668699197 ^ id_6413, 14) ^ id_6414);
        }

        return new String(var4);
    }

    public static void id_2480(Cls_258 var0, class_2561 var1, float var2, Matrix4f var3, float var4, float var5, float var6) {
        id_1532(var0, var1, var2, var3, var4, var5, var6, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_0860(Cls_258 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7) {
        Cls_713(var0, var1, var2, var3, var4, var5, var6, var7, false, 0.0F, 1.0F, 0.0F);
    }

    private static CallSite id_6420(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -721303993;
            var15 = Integer.rotateLeft(var15 * 1198956015, 3) ^ 150664870;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 22);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 24);
            int var16 = var15 ^ -80119285;
            if ((var16 ^ var15) != -80119285) {
                int var10000 = (775470156 ^ var15) - 1610298281;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2243 ^ var1.hashCode()) + var5 + id_3816 + var8 ^ id_2243, 5) + id_3816);
            }

            String[] var9 = id_4716(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] yjjtu23t(String var0) {
        return var0.split("\u0004\u0012", -1);
    }
}
