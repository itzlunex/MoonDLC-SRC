package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_10042;
import net.minecraft.class_10142;
import net.minecraft.class_1044;
import net.minecraft.class_1309;
import net.minecraft.class_241;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_742;
import net.minecraft.class_897;
import net.minecraft.class_922;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import us.movy.moondlc.Moondlc;

public final class Cls_097 implements Cls_412, Cls_079 {
    public static final float id_0059 = 0.5F;
    public static Cls_429 id_1944;
    public static Cls_733 id_1945;
    private static Cls_733 id_1946;
    private static Cls_733 id_1947;
    private static Cls_733 id_1948;
    private static Cls_733 id_1949;
    private static Cls_733 id_1950;
    private static Cls_733 id_1951;
    private static Cls_733 id_1952;
    public static Cls_755 id_1953;
    public static Cls_683 Cls_292;
    public static Cls_683 id_1954;
    public static Cls_039 id_1475;
    public static Cls_201 id_1955;
    private static Cls_788 Cls_219;
    private static Set id_1956 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static final int nv71989wm4 = 1123015671;
    private static final int bhyq07xytbx4 = 892860339;
    private static volatile int jv$az4l22a6vy2k;

    private Cls_097() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static boolean isShaderReady(Cls_733 s) {
        return s != null && s.id_1958("Size") != null;
    }



    public static void id_1957(class_4587 var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_691 var7, Cls_349 var8) {
        if (!isShaderReady(id_1948)) {
            int shadowAlpha = Math.max(12, Math.min(48, (int)(var8.id_0326() * 0.25F)));
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.method_23760().method_23761(), var1, var2, var3, var4, var7.topLeftRadius(), var7.bottomLeftRadius(), var7.bottomRightRadius(), var7.topRightRadius(), (shadowAlpha << 24));
            return;
        }
        var0.method_22903();
        Matrix4f var9 = var0.method_23760().method_23761();
        float var10 = 0.03F;
        var5 /= 22.5F;
        if (!(var5 <= 0.0F)) {
            id_1475.id_0989(2.0F);
            id_1948.id_0986();
            RenderSystem.setShaderTexture(0, Cls_039.id_0988());
            id_1948.id_1958("Size").method_1255(var3, var4);
            id_1948.id_1958("Radius")
                .method_35657(
                    var7.topLeftRadius() * var6 / 2.0F,
                    var7.bottomLeftRadius() * var6 / 2.0F,
                    var7.topRightRadius() * var6 / 2.0F,
                    var7.bottomRightRadius() * var6 / 2.0F
                );
            id_1948.id_1958("Smoothness").method_1251(0.1F);
            id_1948.id_1958("CornerSmoothness").method_1251(var6);
            id_1959();
            float var11 = -var10 / 2.0F + var10 * 2.0F;
            float var12 = var10 / 2.0F + var10;
            float var13 = var1 - var11 / 2.0F;
            float var14 = var2 - var12 / 2.0F;
            float var15 = var3 + var11;
            float var16 = var4 + var12;
            int var17 = mc.method_22683().method_4486();
            int var18 = mc.method_22683().method_4502();
            float var19 = var13 / var17;
            float var20 = (var18 - var14 - var16) / var18;
            float var21 = var15 / var17;
            float var22 = var16 / var18;
            class_287 var23 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
            var23.method_22918(var9, var13, var14, 0.0F).method_22913(var19, var20 + var22).method_39415(var8.Cls_623());
            var23.method_22918(var9, var13, var14 + var16, 0.0F).method_22913(var19, var20).method_39415(var8.Cls_623());
            var23.method_22918(var9, var13 + var15, var14 + var16, 0.0F).method_22913(var19 + var21, var20).method_39415(var8.Cls_623());
            var23.method_22918(var9, var13 + var15, var14, 0.0F).method_22913(var19 + var21, var20 + var22).method_39415(var8.Cls_623());
            class_286.method_43433(var23.method_60800());
            id_1960();
            RenderSystem.setShaderTexture(0, 0);
            var0.method_22909();
        }
    }

    public static void Cls_161(
        class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_349 var10
    ) {
        if (Cls_419.id_0538() instanceof id_1234 var11) {
            class_287 var17 = var11.id_1961();
            Matrix4f var13 = var11.id_1962().method_23760().method_23761();
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, var1);
            Cls_657(var1);
            int var14 = var10.Cls_623();
            float var15 = var2 + var4;
            float var16 = var3 + var5;
            var17.method_22918(var13, var2, var3, 0.0F).method_22913(var6, var8).method_39415(var14);
            var17.method_22918(var13, var2, var16, 0.0F).method_22913(var6, var9).method_39415(var14);
            var17.method_22918(var13, var15, var16, 0.0F).method_22913(var7, var9).method_39415(var14);
            var17.method_22918(var13, var15, var3, 0.0F).method_22913(var7, var8).method_39415(var14);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            var0.method_22903();
            int var18 = var10.Cls_623();
            Matrix4f var19 = var0.method_23760().method_23761();
            float var20 = var2 + var4;
            float var21 = var3 + var5;
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, var1);
            Cls_657(var1);
            class_287 var22 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
            var22.method_22918(var19, var2, var3, 0.0F).method_22913(var6, var8).method_39415(var18);
            var22.method_22918(var19, var2, var21, 0.0F).method_22913(var6, var9).method_39415(var18);
            var22.method_22918(var19, var20, var21, 0.0F).method_22913(var7, var9).method_39415(var18);
            var22.method_22918(var19, var20, var3, 0.0F).method_22913(var7, var8).method_39415(var18);
            class_286.method_43433(var22.method_60800());
            id_1960();
            RenderSystem.setShaderTexture(0, 0);
            var0.method_22909();
            RenderSystem.disableBlend();
        }
    }

    public static void id_1268(class_4587 var0, float var1, float var2, float var3, float var4, Cls_349 var5) {
        if (Cls_419.id_0538() instanceof Cls_252 var6) {
            class_287 var9 = var6.id_1961();
            Matrix4f var8 = var6.id_1963().method_23760().method_23761();
            var9.method_22918(var8, var1, var2 + var4, 0.0F).method_39415(var5.Cls_623());
            var9.method_22918(var8, var1 + var3, var2 + var4, 0.0F).method_39415(var5.Cls_623());
            var9.method_22918(var8, var1 + var3, var2, 0.0F).method_39415(var5.Cls_623());
            var9.method_22918(var8, var1, var2, 0.0F).method_39415(var5.Cls_623());
        } else {
            var0.method_22903();
            Matrix4f var10 = var0.method_23760().method_23761();
            RenderSystem.setShader(class_10142.field_53876);
            id_1959();
            class_287 var11 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var11.method_22918(var10, var1, var2 + var4, 0.0F).method_39415(var5.Cls_623());
            var11.method_22918(var10, var1 + var3, var2 + var4, 0.0F).method_39415(var5.Cls_623());
            var11.method_22918(var10, var1 + var3, var2, 0.0F).method_39415(var5.Cls_623());
            var11.method_22918(var10, var1, var2, 0.0F).method_39415(var5.Cls_623());
            class_286.method_43433(var11.method_60800());
            id_1960();
            var0.method_22909();
        }
    }

    public static void id_1964(class_4587 var0, class_1309 var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        class_897 var7 = mc.method_1561().method_3953(var1);
        if (var7 instanceof class_922 var8) {
            class_922 var9 = (class_922)var7;
            class_10042 var10 = (class_10042)var9.method_55269();
            class_2960 var11 = var9.method_3885(var10);
            id_1965(var0, var11, var2, var3, var4, var5, var6);
            id_1966(var0, var11, var2, var3, var4, var5, var6);
        }
    }

    public static void id_1967() {
        if (Cls_219 == null) {
            return;
        }
        Cls_219.method_1236(0.0F, 0.0F, 0.0F, 1.0F);
        Cls_219.setup();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        mc.method_1522().method_35610();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, mc.method_1522().method_30277());
        id_1968(0.0F, 0.0F, Cls_182.method_4486(), Cls_182.method_4502(), true);
        mc.method_1522().method_1242();
        RenderSystem.disableBlend();
        mc.method_1522().method_1235(true);
        Cls_219.stop();
    }

    public static void id_1969(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        if (!isShaderReady(id_1947)) {
            id_1298(var0, var1, var2, var3, var4, var5, var7);
            return;
        }
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        float var9 = 0.5F;
        id_1947.id_0986();
        RenderSystem.setShaderTexture(0, var1);
        Cls_657(var1);
        id_1947.id_1958("Size").method_1255(var4, var5);
        id_1947.id_1958("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1947.id_1958("Smoothness").method_1251(var9);
        id_1959();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 - var11 / 2.0F;
        float var14 = var4 + var10;
        float var15 = var5 + var11;
        class_287 var16 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var16.method_22918(var8, var12, var13, 0.0F).method_22913(0.0F, 0.0F).method_39415(var7.Cls_623());
        var16.method_22918(var8, var12, var13 + var15, 0.0F).method_22913(0.0F, 1.0F).method_39415(var7.Cls_623());
        var16.method_22918(var8, var12 + var14, var13 + var15, 0.0F).method_22913(1.0F, 1.0F).method_39415(var7.Cls_623());
        var16.method_22918(var8, var12 + var14, var13, 0.0F).method_22913(1.0F, 0.0F).method_39415(var7.Cls_623());
        class_286.method_43433(var16.method_60800());
        id_1960();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }

    public static void Cls_755(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, float var6, Cls_691 var7, Cls_349 var8) {
        if (!isShaderReady(id_1948)) {
            id_1298(var0, var1, var2, var3, var4, var5, var8);
            return;
        }
        var0.method_22903();
        Matrix4f var9 = var0.method_23760().method_23761();
        float var10 = 0.5F;
        id_1948.id_0986();
        RenderSystem.setShaderTexture(0, var1);
        Cls_657(var1);
        id_1948.id_1958("Size").method_1255(var4, var5);
        id_1948.id_1958("Radius")
            .method_35657(
                var7.topLeftRadius() * var6 / 2.0F,
                var7.bottomLeftRadius() * var6 / 2.0F,
                var7.topRightRadius() * var6 / 2.0F,
                var7.bottomRightRadius() * var6 / 2.0F
            );
        id_1948.id_1958("Smoothness").method_1251(var10);
        id_1948.id_1958("CornerSmoothness").method_1251(var6);
        id_1959();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float var13 = var2 - var11 / 2.0F;
        float var14 = var3 - var12 / 2.0F;
        float var15 = var4 + var11;
        float var16 = var5 + var12;
        class_287 var17 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var17.method_22918(var9, var13, var14, 0.0F).method_22913(0.0F, 0.0F).method_39415(var8.Cls_623());
        var17.method_22918(var9, var13, var14 + var16, 0.0F).method_22913(0.0F, 1.0F).method_39415(var8.Cls_623());
        var17.method_22918(var9, var13 + var15, var14 + var16, 0.0F).method_22913(1.0F, 1.0F).method_39415(var8.Cls_623());
        var17.method_22918(var9, var13 + var15, var14, 0.0F).method_22913(1.0F, 0.0F).method_39415(var8.Cls_623());
        class_286.method_43433(var17.method_60800());
        id_1960();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }

    public static void id_1970(class_4587 var0, float var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        var0.method_22903();
        Matrix4f var7 = var0.method_23760().method_23761();
        float var8 = 0.5F;
        if (Cls_419.id_0538() instanceof id_1971 var9) {
            var9.id_1972(var7, var1, var2, var3, var4, var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius(), var6.Cls_623());
            var0.method_22909();
        } else {
            if (!isShaderReady(id_1945)) {
                us.movy.moondlc.RenderFallback.fillRoundedRect(var7, var1, var2, var3, var4, var5.topLeftRadius(), var5.bottomLeftRadius(), var5.bottomRightRadius(), var5.topRightRadius(), var6.Cls_623());
                var0.method_22909();
                return;
            }
            id_1945.id_0986();
            id_1945.id_1958("Size").method_1255(var3, var4);
            id_1945.id_1958("Radius").method_35657(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
            id_1945.id_1958("Smoothness").method_1251(var8);
            id_1959();
            float var17 = -var8 / 2.0F + var8 * 2.0F;
            float var11 = var8 / 2.0F + var8;
            float var12 = var1 - var17 / 2.0F;
            float var13 = var2 - var11 / 2.0F;
            float var14 = var3 + var17;
            float var15 = var4 + var11;
            class_287 var16 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var16.method_22918(var7, var12, var13, 0.0F).method_39415(var6.Cls_623());
            var16.method_22918(var7, var12, var13 + var15, 0.0F).method_39415(var6.Cls_623());
            var16.method_22918(var7, var12 + var14, var13 + var15, 0.0F).method_39415(var6.Cls_623());
            var16.method_22918(var7, var12 + var14, var13, 0.0F).method_39415(var6.Cls_623());
            class_286.method_43433(var16.method_60800());
            id_1960();
            var0.method_22909();
        }
    }

    public static void id_1973(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        if (!isShaderReady(id_1949)) {
            us.movy.moondlc.RenderFallback.drawRoundedBorder(var0.method_23760().method_23761(), var1, var2, var3, var4, var5, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.Cls_623());
            return;
        }
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        float var9 = 0.5F;
        float var10 = 1.0F;
        id_1949.id_0986();
        id_1949.id_1958("Size").method_1255(var3, var4);
        id_1949.id_1958("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1949.id_1958("Smoothness").method_1255(var9, var10);
        id_1949.id_1958("Thickness").method_1251(var5);
        id_1959();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float var13 = var1 - var11 / 2.0F;
        float var14 = var2 - var12 / 2.0F;
        float var15 = var3 + var11;
        float var16 = var4 + var12;
        class_287 var17 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var17.method_22918(var8, var13, var14, 0.0F).method_39415(var7.Cls_623());
        var17.method_22918(var8, var13, var14 + var16, 0.0F).method_39415(var7.Cls_623());
        var17.method_22918(var8, var13 + var15, var14 + var16, 0.0F).method_39415(var7.Cls_623());
        var17.method_22918(var8, var13 + var15, var14, 0.0F).method_39415(var7.Cls_623());
        class_286.method_43433(var17.method_60800());
        id_1960();
        var0.method_22909();
    }

    public static void id_1974(class_4587 var0, float var1, float var2, float var3, float var4, Cls_691 var5, Cls_080 var6) {
        id_1975(var0, var1, var2, var3, var4, var5, var6.id_1605(), var6.id_1611(), var6.id_1606(), var6.id_1610());
    }

    public static void id_1976(class_4587 var0, class_241 var1, class_241 var2, Cls_349 var3) {
        var0.method_22903();

        try {
            Matrix4f var4 = var0.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53876);
            RenderSystem.lineWidth(1.0F);
            id_1959();
            class_287 var5 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_29345, class_290.field_1576);
            var5.method_22918(var4, var1.field_1343, var1.field_1342, 0.0F).method_39415(var3.Cls_623());
            var5.method_22918(var4, var2.field_1343, var2.field_1342, 0.0F).method_39415(var3.Cls_623());
            class_286.method_43433(var5.method_60800());
            id_1960();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            var0.method_22909();
        }
    }

    public static void id_1975(class_4587 var0, float var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6, Cls_349 var7, Cls_349 var8, Cls_349 var9) {
        if (!isShaderReady(id_1952)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.method_23760().method_23761(), var1, var2, var3, var4, var5.topLeftRadius(), var5.bottomLeftRadius(), var5.bottomRightRadius(), var5.topRightRadius(), var6.Cls_623(), var7.Cls_623(), var8.Cls_623(), var9.Cls_623());
            return;
        }
        Cls_638();
        var0.method_22903();
        Matrix4f var10 = var0.method_23760().method_23761();
        float var11 = 0.5F;
        id_1952.id_0986();
        id_1952.id_1958("Size").method_1255(var3, var4);
        id_1952.id_1958("Radius").method_35657(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
        id_1952.id_1958("Smoothness").method_1251(var11);
        id_1952.id_1958("TopLeftColor").method_35657(var6.id_0349() / 255.0F, var6.id_0325() / 255.0F, var6.id_0352() / 255.0F, var6.id_0326() / 255.0F);
        id_1952.id_1958("BottomLeftColor").method_35657(var7.id_0349() / 255.0F, var7.id_0325() / 255.0F, var7.id_0352() / 255.0F, var7.id_0326() / 255.0F);
        id_1952.id_1958("BottomRightColor").method_35657(var8.id_0349() / 255.0F, var8.id_0325() / 255.0F, var8.id_0352() / 255.0F, var8.id_0326() / 255.0F);
        id_1952.id_1958("TopRightColor").method_35657(var9.id_0349() / 255.0F, var9.id_0325() / 255.0F, var9.id_0352() / 255.0F, var9.id_0326() / 255.0F);
        id_1959();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float var14 = var1 - var12 / 2.0F;
        float var15 = var2 - var13 / 2.0F;
        float var16 = var3 + var12;
        float var17 = var4 + var13;
        class_287 var18 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var18.method_22918(var10, var14, var15, 0.0F).method_39415(var6.Cls_623());
        var18.method_22918(var10, var14, var15 + var17, 0.0F).method_39415(var7.Cls_623());
        var18.method_22918(var10, var14 + var16, var15 + var17, 0.0F).method_39415(var8.Cls_623());
        var18.method_22918(var10, var14 + var16, var15, 0.0F).method_39415(var9.Cls_623());
        class_286.method_43433(var18.method_60800());
        id_1960();
        var0.method_22909();
    }

    public static void id_1298(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        if (var1 == null) {
            return;
        }
        if (var6 == null) {
            var6 = Cls_349.id_1261(-1);
        }
        if ("moondlc".equals(var1.method_12836()) && (var1.method_12832().startsWith("image/") || var1.method_12832().startsWith("textures/")) && mc.method_1478().method_14486(var1).isEmpty()) {
            return;
        }
        if (Cls_419.id_0538() instanceof id_1234 var7) {
            class_287 var10 = var7.id_1961();
            Matrix4f var9 = var7.id_1962().method_23760().method_23761();
            RenderSystem.setShaderTexture(0, var1);
            Cls_657(var1);
            var10.method_22918(var9, var2, var3, 0.0F).method_22913(0.0F, 0.0F).method_39415(var6.Cls_623());
            var10.method_22918(var9, var2, var3 + var5, 0.0F).method_22913(0.0F, 1.0F).method_39415(var6.Cls_623());
            var10.method_22918(var9, var2 + var4, var3 + var5, 0.0F).method_22913(1.0F, 1.0F).method_39415(var6.Cls_623());
            var10.method_22918(var9, var2 + var4, var3, 0.0F).method_22913(1.0F, 0.0F).method_39415(var6.Cls_623());
        } else {
            var0.method_22903();
            Matrix4f var11 = var0.method_23760().method_23761();
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, var1);
            Cls_657(var1);
            id_1959();
            class_287 var12 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
            var12.method_22918(var11, var2, var3, 0.0F).method_22913(0.0F, 0.0F).method_39415(var6.Cls_623());
            var12.method_22918(var11, var2, var3 + var5, 0.0F).method_22913(0.0F, 1.0F).method_39415(var6.Cls_623());
            var12.method_22918(var11, var2 + var4, var3 + var5, 0.0F).method_22913(1.0F, 1.0F).method_39415(var6.Cls_623());
            var12.method_22918(var11, var2 + var4, var3, 0.0F).method_22913(1.0F, 0.0F).method_39415(var6.Cls_623());
            class_286.method_43433(var12.method_60800());
            id_1960();
            RenderSystem.setShaderTexture(0, 0);
            var0.method_22909();
        }
    }

    public static void id_0477(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        if (Cls_419.id_0538() instanceof id_1234 var9) {
            class_287 var17 = var9.id_1961();
            float var11 = -var5 / 2.0F + var5 * 2.0F;
            float var12 = var5 / 2.0F + var5;
            float var13 = var1 - var11 / 2.0F;
            float var14 = var2 - var12 / 2.0F;
            float var15 = var3 + var11;
            float var16 = var4 + var12;
            var17.method_22918(var8, var13, var14, 0.0F).method_39415(var7.Cls_623());
            var17.method_22918(var8, var13, var14 + var16, 0.0F).method_39415(var7.Cls_623());
            var17.method_22918(var8, var13 + var15, var14 + var16, 0.0F).method_39415(var7.Cls_623());
            var17.method_22918(var8, var13 + var15, var14, 0.0F).method_39415(var7.Cls_623());
        } else {
            if (!isShaderReady(id_1945)) {
                us.movy.moondlc.RenderFallback.fillRoundedRect(var8, var1, var2, var3, var4, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.Cls_623());
                var0.method_22909();
                return;
            }
            id_1945.id_0986();
            id_1945.id_1958("Size").method_1255(var3, var4);
            id_1945.id_1958("Radius")
                .method_35657(var6.topLeftRadius() * 3.0F, var6.bottomLeftRadius() * 3.0F, var6.topRightRadius() * 3.0F, var6.bottomRightRadius() * 3.0F);
            id_1945.id_1958("Smoothness").method_1251(var5);
            id_1959();
            float var18 = -var5 / 2.0F + var5 * 2.0F;
            float var19 = var5 / 2.0F + var5;
            float var20 = var1 - var18 / 2.0F;
            float var21 = var2 - var19 / 2.0F;
            float var22 = var3 + var18;
            float var23 = var4 + var19;
            class_287 var24 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var24.method_22918(var8, var20, var21, 0.0F).method_39415(var7.Cls_623());
            var24.method_22918(var8, var20, var21 + var23, 0.0F).method_39415(var7.Cls_623());
            var24.method_22918(var8, var20 + var22, var21 + var23, 0.0F).method_39415(var7.Cls_623());
            var24.method_22918(var8, var20 + var22, var21, 0.0F).method_39415(var7.Cls_623());
            class_286.method_43433(var24.method_60800());
            id_1960();
            var0.method_22909();
        }
    }

    public static void id_1977(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        if (!isShaderReady(id_1950)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.method_23760().method_23761(), var1, var2, var3 * Math.max(0.0F, Math.min(1.0F, var5)), var4, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.Cls_623());
            return;
        }
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        float var9 = 0.5F;
        id_1950.id_0986();
        id_1950.id_1958("Size").method_1255(var3, var4);
        id_1950.id_1958("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1950.id_1958("Smoothness").method_1251(var9);
        id_1950.id_1958("Progress").method_1251(var5);
        id_1950.id_1958("StripeWidth").method_1251(0.0F);
        id_1950.id_1958("Fade").method_1251(0.5F);
        id_1959();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float var12 = var1 - var10 / 2.0F;
        float var13 = var2 - var11 / 2.0F;
        float var14 = var3 + var10;
        float var15 = var4 + var11;
        class_287 var16 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
        var16.method_22918(var8, var12, var13, 0.0F).method_39415(var7.Cls_623());
        var16.method_22918(var8, var12, var13 + var15, 0.0F).method_39415(var7.Cls_623());
        var16.method_22918(var8, var12 + var14, var13 + var15, 0.0F).method_39415(var7.Cls_623());
        var16.method_22918(var8, var12 + var14, var13, 0.0F).method_39415(var7.Cls_623());
        class_286.method_43433(var16.method_60800());
        id_1960();
        var0.method_22909();
    }

    public static void id_1978(class_4587 var0, class_241 var1, class_241 var2, class_241 var3, class_241 var4, Cls_349 var5, int var6) {
        var0.method_22903();

        try {
            Matrix4f var7 = var0.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53876);
            RenderSystem.lineWidth(1.0F);
            id_1959();
            class_287 var8 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_29345, class_290.field_1576);

            for (int var9 = 0; var9 <= var6; var9++) {
                float var10 = (float)var9 / var6;
                float var11 = (float)Cls_478.id_1979(var10, var1.field_1343, var2.field_1343, var3.field_1343, var4.field_1343);
                float var12 = (float)Cls_478.id_1979(var10, var1.field_1342, var2.field_1342, var3.field_1342, var4.field_1342);
                var8.method_22918(var7, var11, var12, 0.0F).method_39415(var5.Cls_623());
            }

            class_286.method_43433(var8.method_60800());
            id_1960();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            var0.method_22909();
        }
    }

    public static void id_1980(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        if (!isShaderReady(id_1947)) {
            int glassAlpha = Math.max(24, Math.min(90, (int)var7.id_0326()));
            int glassColor = (glassAlpha << 24) | 0x161822;
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.method_23760().method_23761(), var1, var2, var3, var4, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), glassColor);
            return;
        }
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        var5 /= 22.5F;
        if (!(var5 <= 0.0F)) {
            id_1475.id_0989(2.0F);
            id_1947.id_0986();
            RenderSystem.setShaderTexture(0, Cls_039.id_0988());
            id_1947.id_1958("Size").method_1255(var3, var4);
            id_1947.id_1958("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
            id_1947.id_1958("Smoothness").method_1251(0.01F);
            id_1959();
            int var9 = mc.method_22683().method_4486();
            int var10 = mc.method_22683().method_4502();
            float var11 = var1 / var9;
            float var12 = (var10 - var2 - var4) / var10;
            float var13 = var3 / var9;
            float var14 = var4 / var10;
            class_287 var15 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
            var15.method_22918(var8, var1, var2, 0.0F).method_22913(var11, var12 + var14).method_39415(var7.Cls_623());
            var15.method_22918(var8, var1, var2 + var4, 0.0F).method_22913(var11, var12).method_39415(var7.Cls_623());
            var15.method_22918(var8, var1 + var3, var2 + var4, 0.0F).method_22913(var11 + var13, var12).method_39415(var7.Cls_623());
            var15.method_22918(var8, var1 + var3, var2, 0.0F).method_22913(var11 + var13, var12 + var14).method_39415(var7.Cls_623());
            class_286.method_43433(var15.method_60800());
            id_1960();
            RenderSystem.setShaderTexture(0, 0);
            var0.method_22909();
        }
    }

    public static void id_1981(
        class_4587 var0,
        float var1,
        float var2,
        float var3,
        float var4,
        Cls_691 var5,
        Cls_349 var6,
        float var7,
        float var8,
        Cls_349 var9,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float var14,
        boolean var15
    ) {
        Cls_638();
        if (id_1951 != null) {
            class_5944 var16 = id_1951.id_0986();
            if (var16 != null) {
                int var17 = var15 ? (mc.method_1522() != null ? mc.method_1522().method_30277() : 0) : Cls_039.id_0988();
                if (var17 <= 0 && mc.method_1522() != null) {
                    var17 = mc.method_1522().method_30277();
                }

                if (var17 > 0) {
                    Matrix4f var18 = var0.method_23760().method_23761();
                    id_1959();
                    RenderSystem.disableCull();
                    RenderSystem.setShaderTexture(0, var17);
                    class_284 var19 = id_1951.id_1958("GlobalAlpha");
                    if (var19 != null) {
                        var19.method_1251(var7);
                    }

                    class_284 var20 = id_1951.id_1958("Size");
                    if (var20 != null) {
                        var20.method_1255(var3, var4);
                    }

                    class_284 var21 = id_1951.id_1958("Radius");
                    if (var21 != null) {
                        var21.method_35657(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
                    }

                    class_284 var22 = id_1951.id_1958("Smoothness");
                    if (var22 != null) {
                        var22.method_1251(0.5F);
                    }

                    class_284 var23 = id_1951.id_1958("FresnelPower");
                    if (var23 != null) {
                        var23.method_1251(var8);
                    }

                    class_284 var24 = id_1951.id_1958("FresnelColor");
                    if (var24 != null) {
                        var24.method_1253(id_1982.id_1983(var9.Cls_623()));
                    }

                    class_284 var25 = id_1951.id_1958("FresnelAlpha");
                    if (var25 != null) {
                        var25.method_1251(id_1982.id_1984(var9.Cls_623()));
                    }

                    class_284 var26 = id_1951.id_1958("BaseAlpha");
                    if (var26 != null) {
                        var26.method_1251(var10);
                    }

                    class_284 var27 = id_1951.id_1958("FresnelInvert");
                    if (var27 != null) {
                        var27.method_35649(var11 ? 1 : 0);
                    }

                    class_284 var28 = id_1951.id_1958("FresnelMix");
                    if (var28 != null) {
                        var28.method_1251(var12);
                    }

                    class_284 var29 = id_1951.id_1958("DistortStrength");
                    if (var29 != null) {
                        var29.method_1251(var13);
                    }

                    class_284 var30 = id_1951.id_1958("CornerSmoothness");
                    if (var30 != null) {
                        var30.method_1251(var14);
                    }

                    int var31 = Math.max(1, Cls_182.method_4486());
                    int var32 = Math.max(1, Cls_182.method_4502());
                    float var33 = var1 / var31;
                    float var34 = (var32 - var2 - var4) / var32;
                    float var35 = var3 / var31;
                    float var36 = var4 / var32;
                    float var37 = Math.min(var33, var33 + var35);
                    float var38 = Math.max(var33, var33 + var35);
                    float var39 = Math.min(var34, var34 + var36);
                    float var40 = Math.max(var34, var34 + var36);
                    class_284 var41 = id_1951.id_1958("TextureBounds");
                    if (var41 != null) {
                        var41.method_35657(var37, var38, var39, var40);
                    }

                    class_287 var42 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                    var42.method_22918(var18, var1, var2, 0.0F).method_22913(var33, var34 + var36).method_39415(var6.Cls_623());
                    var42.method_22918(var18, var1, var2 + var4, 0.0F).method_22913(var33, var34).method_39415(var6.Cls_623());
                    var42.method_22918(var18, var1 + var3, var2 + var4, 0.0F).method_22913(var33 + var35, var34).method_39415(var6.Cls_623());
                    var42.method_22918(var18, var1 + var3, var2, 0.0F).method_22913(var33 + var35, var34 + var36).method_39415(var6.Cls_623());
                    class_286.method_43433(var42.method_60800());
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableCull();
                    id_1960();
                }
            }
        }
    }

    public static void id_1985(class_4587 var0, Cls_225 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        Cls_161(
            var0,
            Moondlc.id(var1.getTexture().getTexture()),
            var2,
            var3,
            var4,
            var5,
            var1.id_1160 / var1.getTexture().getWidth(),
            (var1.id_1160 + var1.getTexture().getStep()) / var1.getTexture().getWidth(),
            0.0F,
            1.0F,
            var6
        );
    }

    public static void id_1986(class_4587 var0, class_742 var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        class_2960 var7 = var1.method_52814().comp_1626();
        id_1965(var0, var7, var2, var3, var4, var5, var6);
        id_1966(var0, var7, var2, var3, var4, var5, var6);
    }

    public static void id_1987(class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_691 var6) {
        id_1969(var0, var1, var2, var3, var4, var5, var6, Cls_312.id_1988);
    }

    public static void id_1989(class_4587 var0, float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        var0.method_22903();
        Matrix4f var8 = var0.method_23760().method_23761();
        float var9 = 0.5F;
        if (Cls_419.id_0538() instanceof id_1990 var10) {
            var10.id_1991(
                var8,
                var1,
                var2,
                var3,
                var4,
                var6.topLeftRadius() * var5 / 2.0F,
                var6.bottomLeftRadius() * var5 / 2.0F,
                var6.topRightRadius() * var5 / 2.0F,
                var6.bottomRightRadius() * var5 / 2.0F,
                var7.Cls_623()
            );
            var0.method_22909();
        } else if (!isShaderReady(id_1946)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(
                var8, var1, var2, var3, var4,
                var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(),
                var7.Cls_623()
            );
            var0.method_22909();
        } else {
            id_1946.id_0986();
            id_1946.id_1958("Size").method_1255(var3, var4);
            id_1946.id_1958("Radius")
                .method_35657(
                    var6.topLeftRadius() * var5 / 2.0F,
                    var6.bottomLeftRadius() * var5 / 2.0F,
                    var6.topRightRadius() * var5 / 2.0F,
                    var6.bottomRightRadius() * var5 / 2.0F
                );
            id_1946.id_1958("Smoothness").method_1251(var9);
            id_1946.id_1958("CornerSmoothness").method_1251(var5);
            id_1959();
            float var18 = -var9 / 2.0F + var9 * 2.0F;
            float var12 = var9 / 2.0F + var9;
            float var13 = var1 - var18 / 2.0F;
            float var14 = var2 - var12 / 2.0F;
            float var15 = var3 + var18;
            float var16 = var4 + var12;
            class_287 var17 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1576);
            var17.method_22918(var8, var13, var14, 0.0F).method_39415(var7.Cls_623());
            var17.method_22918(var8, var13, var14 + var16, 0.0F).method_39415(var7.Cls_623());
            var17.method_22918(var8, var13 + var15, var14 + var16, 0.0F).method_39415(var7.Cls_623());
            var17.method_22918(var8, var13 + var15, var14, 0.0F).method_39415(var7.Cls_623());
            class_286.method_43433(var17.method_60800());
            id_1960();
            var0.method_22909();
        }
    }

    private static float id_1992(float var0, float var1, float var2, float var3, float var4) {
        float var5 = 1.0F - var0;
        float var6 = var0 * var0;
        float var7 = var5 * var5;
        return var7 * var5 * var1 + 3.0F * var7 * var0 * var2 + 3.0F * var5 * var6 * var3 + var6 * var0 * var4;
    }

    public static synchronized void id_1993() {
        if (id_1945 == null || id_1952 == null) {
            id_1945 = new Cls_733(Moondlc.id("rectangle/data"), class_290.field_1576);
            id_1946 = new Cls_733(Moondlc.id("squircle/data"), class_290.field_1576);
            id_1948 = new Cls_733(Moondlc.id("squircle_texture/data"), class_290.field_1575);
            id_1947 = new Cls_733(Moondlc.id("texture/data"), class_290.field_1575);
            id_1949 = new Cls_733(Moondlc.id("border/data"), class_290.field_1576);
            id_1950 = new Cls_733(Moondlc.id("loading/data"), class_290.field_1576);
            id_1951 = new Cls_733(Moondlc.id("liquidglass/data"), class_290.field_1575);
            id_1952 = new Cls_733(Moondlc.id("gradient_rectangle/data"), class_290.field_1576);

            try {
                id_1953 = new Cls_755(Moondlc.id("flame/data"));
            } catch (Exception var1) {
            }

            Cls_292 = new Cls_683(Moondlc.id("sky_nebula/data"));
            id_1954 = new Cls_683(Moondlc.id("sky_caustic/data"));
            id_1475 = new Cls_039();
            id_1475.id_0990();
            id_1955 = new Cls_201();
            id_1955.id_1994();
        }
    }

    public static void Cls_638() {
        if (id_1945 == null || id_1952 == null) {
            id_1993();
        }
    }

    private static String[] h0ybfl5x31(String var0) {
        return var0.split("\u0005\u0012", -1);
    }

    public static Cls_733 id_1995() {
        return id_1946;
    }

    private static void id_1968(float var0, float var1, float var2, float var3, boolean var4) {
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        byte var6 = -1;
        float var7 = var4 ? 0.0F : 1.0F;
        float var8 = var4 ? 1.0F : 0.0F;
        var5.method_22912(var0, var1, 0.0F).method_22913(0.0F, var8).method_39415(-1);
        var5.method_22912(var0, var1 + var3, 0.0F).method_22913(0.0F, var7).method_39415(-1);
        var5.method_22912(var0 + var2, var1 + var3, 0.0F).method_22913(1.0F, var7).method_39415(-1);
        var5.method_22912(var0 + var2, var1, 0.0F).method_22913(1.0F, var8).method_39415(-1);
        class_286.method_43433(var5.method_60800());
    }

    public static void id_1960() {
        Object[] var0 = new Object[0];
        jv$r2qi03un33i(var0, -1332801126);
        try {
            jv$ul1556odzu("技押拱括抙拊抻抨扒扈扴扬打戏戲戮揚援掱掗揋掦掿捄捜捼捧挈捃挏挫惑惴惤悀悰悭悶恂恂恵怔怞怂怯怬懜懃懥憳憎憶憪慑愻愿愡愯慷慯愯暌暙暦暔曐曣", var0, -98686859);
        } catch (Throwable ignored) {
        }
    }

    public static void id_1965(class_4587 var0, class_2960 var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        id_1996(var0, var1, var2, var3, var4, var4, var5, var6, 0.125F, 0.125F, 0.25F, 0.25F);
    }

    public static void id_1997(class_4587 var0, class_2960 var1, double var2, double var4, double var6, double var8, double var10, Cls_349 var12) {
        Cls_657(var1);
        RenderSystem.setShaderTexture(0, var1);
        class_287 var13 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        Matrix4f var14 = var0.method_23760().method_23761();
        var13.method_22918(var14, (float)var2, (float)(var4 + var10), (float)var6).method_22913(0.0F, 1.0F).method_39415(var12.Cls_623());
        var13.method_22918(var14, (float)(var2 + var8), (float)(var4 + var10), (float)var6).method_22913(1.0F, 1.0F).method_39415(var12.Cls_623());
        var13.method_22918(var14, (float)(var2 + var8), (float)var4, (float)var6).method_22913(1.0F, 0.0F).method_39415(var12.Cls_623());
        var13.method_22918(var14, (float)var2, (float)var4, (float)var6).method_22913(0.0F, 0.0F).method_39415(var12.Cls_623());
        class_286.method_43433(var13.method_60800());
    }

    public static void Cls_657(class_2960 var0) {
        if (var0 != null) {
            try {
                class_1044 var1 = mc.method_1531().method_4619(var0);
                if (var1 != null) {
                    var1.method_4527(true, true);
                    int var2 = var1.method_4624();
                    if (var2 > 0 && id_1956.add(var0)) {
                        GL11.glBindTexture(3553, var2);
                        GL11.glTexParameteri(3553, 33085, 8);
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, 9987);
                        GL11.glTexParameteri(3553, 10240, 9729);
                        GL11.glTexParameteri(3553, 10242, 33071);
                        GL11.glTexParameteri(3553, 10243, 33071);
                    }
                }
            } catch (Exception var3) {
            }
        }
    }

    public static void id_1998(class_4587 var0, Cls_397 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        if (var1 != null) {
            Cls_161(var0, var1.texture(), var2, var3, var4, var5, var1.u1(), var1.u2(), var1.v1(), var1.v2(), var6);
        }
    }

    public static void id_1996(
        class_4587 var0, class_2960 var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7, float var8, float var9, float var10, float var11
    ) {
        if (!isShaderReady(id_1947)) {
            Cls_161(var0, var1, var2, var3, var4, var5, var8, var10, var9, var11, var7);
            return;
        }
        var0.method_22903();
        Matrix4f var12 = var0.method_23760().method_23761();
        float var13 = 0.5F;
        id_1947.id_0986();
        RenderSystem.setShaderTexture(0, var1);
        Cls_657(var1);
        id_1947.id_1958("Size").method_1255(var4, var5);
        id_1947.id_1958("Radius").method_35657(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1947.id_1958("Smoothness").method_1251(var13);
        id_1959();
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float var16 = var2 - var14 / 2.0F;
        float var17 = var3 - var15 / 2.0F;
        float var18 = var4 + var14;
        float var19 = var5 + var15;
        class_287 var20 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var20.method_22918(var12, var16, var17, 0.0F).method_22913(var8, var9).method_39415(var7.Cls_623());
        var20.method_22918(var12, var16, var17 + var19, 0.0F).method_22913(var8, var11).method_39415(var7.Cls_623());
        var20.method_22918(var12, var16 + var18, var17 + var19, 0.0F).method_22913(var10, var11).method_39415(var7.Cls_623());
        var20.method_22918(var12, var16 + var18, var17, 0.0F).method_22913(var10, var9).method_39415(var7.Cls_623());
        class_286.method_43433(var20.method_60800());
        id_1960();
        RenderSystem.setShaderTexture(0, 0);
        var0.method_22909();
    }

    public static void id_1959() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
    }

    private static void id_1966(class_4587 var0, class_2960 var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        id_1996(var0, var1, var2, var3, var4, var4, var5, var6, 0.625F, 0.125F, 0.75F, 0.25F);
        RenderSystem.disableBlend();
    }

    public static void id_1999(class_4587 var0, class_287 var1, double var2, double var4, double var6, double var8, double var10, Cls_349 var12) {
        Matrix4f var13 = var0.method_23760().method_23761();
        var1.method_22918(var13, (float)var2, (float)(var4 + var10), (float)var6).method_22913(0.0F, 1.0F).method_39415(var12.Cls_623());
        var1.method_22918(var13, (float)(var2 + var8), (float)(var4 + var10), (float)var6).method_22913(1.0F, 1.0F).method_39415(var12.Cls_623());
        var1.method_22918(var13, (float)(var2 + var8), (float)var4, (float)var6).method_22913(1.0F, 0.0F).method_39415(var12.Cls_623());
        var1.method_22918(var13, (float)var2, (float)var4, (float)var6).method_22913(0.0F, 0.0F).method_39415(var12.Cls_623());
    }

    private static CallSite jtlnspjdb2qfas(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ nv71989wm4 ^ var1.hashCode()) + var5 + bhyq07xytbx4 + var8 ^ nv71989wm4, 28) + bhyq07xytbx4
                );
            }

            String[] var9 = h0ybfl5x31(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    private static Object jv$ul1556odzu(String var0, Object[] var1, int var2) throws Throwable {
        String var3 = jv$kq305uer956gsh(var0, var2);
        if ((jv$r2qi03un33i(var1, var2) ^ var3.length()) == -1389513735) {
            jv$zt85xfnedq(var3, var1, var2);
        }

        String[] var4 = var3.split("\u001d", -1);
        int var9 = Integer.parseInt(var4[0]);
        Class var5 = Class.forName(var4[1].replace('/', '.'));
        MethodType var6 = MethodType.fromMethodDescriptorString(var4[3], var5.getClassLoader());
        Lookup var7 = MethodHandles.lookup();
        MethodHandle var8;
        if (var9 == 0) {
            var8 = var7.findStatic(var5, var4[2], var6);
        } else {
            var8 = var7.findVirtual(var5, var4[2], var6);
        }

        return var8.invokeWithArguments(var1);
    }

    private static int jv$r2qi03un33i(Object[] var0, int var1) {
        int var2 = var1 ^ 1251031535;

        for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var4 != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(var4), 5) + var3 * 1315423911;
            }
        }

        return var2;
    }

    private static Object jv$zt85xfnedq(String var0, Object[] var1, int var2) {
        jv$az4l22a6vy2k = jv$r2qi03un33i(var1, var2) ^ var0.length();
        return (jv$az4l22a6vy2k & 3) == 4 ? var0.substring(0, 0) : null;
    }

    private static String jv$kq305uer956gsh(String var0, int var1) {
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = (char)(var2[var3] ^ (var1 * 131 ^ var3 * 17 ^ -549072529) & 65535);
        }

        return new String(var2);
    }
}
