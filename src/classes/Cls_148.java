package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.class_10142;
import net.minecraft.class_1044;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5944;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class Cls_148 {
    private static final Cls_603 id_2386 = new Cls_603(net.minecraft.class_2960.method_60655("moondlc", "core/msdf_font/data"), class_290.field_1575);
    private String id_2862;
    private class_1044 id_1070;
    private Cls_485 id_2863;
    private Cls_753 Cls_534;
    private Map id_2864;
    private Map id_2865;
    private Supplier id_2866;
    private volatile boolean id_2867;
    private static final int kokhmjbj73ai = 159298266;
    private static final int rvtbgro0tg96m = 1116394278;

    public static Cls_148 fallback(String name) {
        return new Cls_148(name, null, new Cls_485(), new Cls_753(), new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public Cls_148(String var1, class_1044 var2, Cls_485 var3, Cls_753 var4, Map var5, Map var6) {
        this.id_2862 = var1;
        this.id_1070 = var2;
        this.id_2863 = var3;
        this.Cls_534 = var4;
        this.id_2864 = var5;
        this.id_2865 = var6;
        this.id_2867 = true;
    }

    private Cls_148(String var1, Supplier var2) {
        this.id_2862 = var1;
        this.id_2866 = var2;
        this.id_2867 = false;
    }



    public Cls_753 id_2869() {
        this.id_2870();
        return this.Cls_534;
    }

    public void id_0119(class_4587 var1, class_2561 var2, float var3, float var4, float var5, float var6) {
        Cls_789 var7 = this.id_0980(var3, var4);
        this.id_2871(var1, var2, (Float)var7.id_2872(), (Float)var7.id_0180(), var5, var6, 0.5F, 0.0F, -1, var6);
    }

    public void id_2873(class_4587 var1, String var2, float var3, float var4, float var5, Color var6) {
        this.id_1789(var1, var2, var3, var4, var5, var6, 0.0F);
    }

    private static String[] y6vhdqzp(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    public void id_2874(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8, float var9) {
        this.id_1893(var1, var2, var3 - this.id_1566(var2, var5, var9) / 2.0F, var4, var5, var6, var7, var8, var9);
    }

    private static CallSite bdajxyv4ltxj3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ kokhmjbj73ai ^ var1.hashCode() ^ var5 + rvtbgro0tg96m ^ var8 * -333855777 ^ kokhmjbj73ai, 13)
                        ^ rvtbgro0tg96m
                );
            }

            String[] var9 = y6vhdqzp(new String(var7));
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

    public void id_2820(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8) {
        this.id_2874(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F);
    }

    public float id_1795(String var1, float var2) {
        return this.id_1566(var1, var2, 0.0F);
    }

    public void id_1789(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, float var7) {
        Cls_789 var8 = this.id_0980(var3, var4);
        this.id_2875(var1, var2, (Float)var8.id_2872(), (Float)var8.id_0180(), var5, var7, var6.getRGB(), -1, -1.0F, 0.5F, 0.0F, -1, var7);
    }

    public float id_1566(String var1, float var2, float var3) {
        if (this.id_1070 == null) {
            return us.movy.moondlc.RenderFallback.textWidth(var1, var2);
        }
        this.id_2870();
        int var4 = -1;
        float var5 = 0.0F;
        String var6 = Cls_203.id_0623(var1);

        for (int var7 = 0; var7 < var6.length(); var7++) {
            char var8 = var6.charAt(var7);
            Cls_688 var9 = this.id_2876(var8);
            if (var9 != null) {
                Map<Integer, Float> var10 = (Map<Integer, Float>)this.id_2865.get(var4);
                if (var10 != null) {
                    var5 += var10.getOrDefault(Integer.valueOf(var8), 0.0F) * var2 * (1.0F + var3);
                }

                var5 += var9.id_2877(var2) * (1.0F + var3);
                var4 = var8;
            }
        }

        return var5;
    }

    public void Cls_135(Matrix4f var1, class_4588 var2, List var3, float var4, float var5, float var6, float var7, float var8, float var9) {
        this.id_2870();
        int var10 = -1;

        for (int var11 = 0; var11 < var3.size(); var11++) {
            id_2878 var12 = (id_2878)var3.get(var11);
            char var13 = var12.c();
            int var14 = var12.color();
            Cls_688 var15 = this.id_2876(var13);
            if (var15 != null) {
                Map<Integer, Float> var16 = (Map<Integer, Float>)this.id_2865.get(var10);
                if (var16 != null) {
                    var7 += var16.getOrDefault(Integer.valueOf(var13), 0.0F) * var4;
                }

                var7 += var15.id_2879(var1, var2, var4, var7, var8, var9, var14) + var5 + var6;
                var10 = var13;
            }
        }
    }

    public void id_1792(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, float var7) {
        this.id_1789(var1, var2, var3 - this.id_1566(var2, var5, var7) / 2.0F, var4, var5, var6, var7);
    }

    public float id_2880(String var1, float var2, float var3) {
        if (this.id_1070 == null) {
            return us.movy.moondlc.RenderFallback.textWidth(var1, var2);
        }
        this.id_2870();
        if (var1 != null && !var1.isEmpty()) {
            int var4 = -1;
            float var5 = 0.0F;

            for (int var6 = 0; var6 < var1.length(); var6++) {
                char var7 = var1.charAt(var6);
                Cls_688 var8 = this.id_2876(var7);
                if (var8 != null) {
                    Map<Integer, Float> var9 = (Map<Integer, Float>)this.id_2865.get(var4);
                    if (var9 != null) {
                        var5 += var9.getOrDefault(Integer.valueOf(var7), 0.0F) * var2 * (1.0F + var3);
                    }

                    var5 += var8.id_2877(var2) * (1.0F + var3);
                    var4 = var7;
                }
            }

            return var5;
        } else {
            return 0.0F;
        }
    }

    public float id_2731(float var1) {
        return var1;
    }

    public void id_2881(
        Matrix4f var1, class_4588 var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11, float var12
    ) {
        this.id_2870();
        int var13 = -1;
        float var14 = var7;
        float var15 = this.id_1795(var3, var4);
        float var16 = (float)(System.currentTimeMillis() % 3000L) / 3000.0F;

        for (int var17 = 0; var17 < var3.length(); var17++) {
            char var18 = var3.charAt(var17);
            Cls_688 var19 = this.id_2876(var18);
            if (var19 != null) {
                Map<Integer, Float> var20 = (Map<Integer, Float>)this.id_2865.get(var13);
                if (var20 != null) {
                    var7 += var20.getOrDefault(Integer.valueOf(var18), 0.0F) * var4;
                }

                int var21 = var10;
                if (var12 > 1.0F) {
                    var21 = Cls_117.id_2401(var10, var11, var7 - var14, var15, var16, var12);
                }

                var7 += var19.id_2879(var1, var2, var4, var7, var8, var9, var21) + var5 + var6;
                var13 = var18;
            }
        }
    }

    public void id_2495(class_4587 var1, String var2, float var3, float var4, float var5, Color var6) {
        this.id_1792(var1, var2, var3, var4, var5, var6, 0.0F);
    }

    public void id_2875(
        class_4587 var1,
        String var2,
        float var3,
        float var4,
        float var5,
        float var6,
        int var7,
        int var8,
        float var9,
        float var10,
        float var11,
        int var12,
        float var13
    ) {
        if (this.id_1070 == null || id_2386 == null) {
            us.movy.moondlc.RenderFallback.drawText(var1.method_23760().method_23761(), var2, var3, var4, var5, var7);
            return;
        }
        try {
            Matrix4f var14 = var1.method_23760().method_23761();
            this.id_2882(var13, var6, var10, var12);
            class_287 var15 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            this.id_2881(
                var14,
                var15,
                Cls_203.id_0623(var2),
                var5,
                (var6 + var13 * 0.5F) * 0.5F * var5,
                var11,
                var3,
                var4 + this.id_2869().baselineHeight() * var5,
                0.0F,
                var7,
                var8,
                var9
            );
            this.id_2883(var15);
        } catch (Exception var16) {
        }
    }

    public static char id_2884(char var0) {
        return switch (var0) {
            case 'À', 'Á', 'Â', 'Ã', 'Ä', 'Å', 'Ą' -> 'A';
            default -> var0;
            case 'Ç', 'Ć', 'Č' -> 'C';
            case 'È', 'É', 'Ê', 'Ë', 'Ę' -> 'E';
            case 'Ñ', 'Ń' -> 'N';
            case 'Ò', 'Ó', 'Ô', 'Õ', 'Ö', 'Ø' -> 'O';
            case 'Ù', 'Ú', 'Û', 'Ü' -> 'U';
            case 'Ý' -> 'Y';
            case 'à', 'á', 'â', 'ã', 'ä', 'å', 'ą' -> 'a';
            case 'ç', 'ć', 'č' -> 'c';
            case 'è', 'é', 'ê', 'ë', 'ę' -> 'e';
            case 'ñ', 'ń' -> 'n';
            case 'ò', 'ó', 'ô', 'õ', 'ö', 'ø' -> 'o';
            case 'ù', 'ú', 'û', 'ü' -> 'u';
            case 'ý', 'ÿ' -> 'y';
            case 'Ł' -> 'L';
            case 'ł' -> 'l';
            case 'Ś', 'Š' -> 'S';
            case 'ś', 'š' -> 's';
            case 'Ź', 'Ż', 'Ž' -> 'Z';
            case 'ź', 'ż', 'ž' -> 'z';
        };
    }

    public void id_2885(class_4587 var1, class_2561 var2, float var3, float var4, float var5) {
        this.id_0119(var1, var2, var3, var4, var5, 0.0F);
    }

    public void id_2739(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, float var7) {
        Cls_789 var8 = this.id_0980(var3, var4);
        this.id_0920(var1, var2, (Float)var8.id_2872(), (Float)var8.id_0180(), var5, var7, var6.getRGB(), -1, -1.0F, 0.5F, 0.0F, -1, var7);
    }

    public Cls_688 id_2876(int var1) {
        Cls_688 var2 = (Cls_688)this.id_2864.get(var1);
        if (var2 == null && var1 > 127) {
            char var3 = id_2884((char)var1);
            if (var3 != var1) {
                var2 = (Cls_688)this.id_2864.get(Integer.valueOf(var3));
            }
        }

        return var2;
    }

    public void Cls_733(class_4587 var1, String var2, float var3, float var4, float var5, Color var6) {
        this.id_2739(var1, var2, var3, var4, var5, var6, 0.0F);
    }

    public void Cls_708(class_4587 var1, String var2, float var3, float var4, float var5, float var6, Color var7, float var8, Duration var9, Duration var10) {
        if (var7.getAlpha() > 0) {
            float var11 = this.id_1795(var2, var6);
            if (var11 <= var5) {
                this.id_2873(var1, var2, var3, var4, var6, var7);
            } else {
                Cls_506.id_2733(var1, var3, var4 - var6 / 4.0F, var5, var6 * 1.5F);
                long var12 = var9.toMillis();
                long var14 = var10.toMillis();
                long var16 = var12 + var14;
                long var18 = System.currentTimeMillis() % var16;
                float var20 = var18 < var12 ? (float)var18 / (float)var12 : 1.0F;
                float var21 = Cls_381.id_2886.apply(var20) * (var11 + var8);
                this.id_2873(var1, var2, var3 - var21, var4, var6, var7);
                this.id_2873(var1, var2, var3 - var21 + (var11 + var8), var4, var6, var7);
                Cls_506.id_2735(var1);
            }
        }
    }

    public float Cls_428(class_2561 var1, float var2) {
        return this.id_2887(var1, var2, 0.0F);
    }

    public static Cls_148 id_2600(String var0, Supplier var1) {
        return new Cls_148(var0, var1);
    }

    public Cls_485 id_2888() {
        this.id_2870();
        return this.id_2863;
    }

    public float id_2887(class_2561 var1, float var2, float var3) {
        this.id_2870();
        if (var1 == null) {
            return 0.0F;
        }

        List var4 = id_0142.id_1650(var1);
        int var5 = -1;
        float var6 = 0.0F;

        for (int var7 = 0; var7 < var4.size(); var7++) {
            char var8 = ((id_2878)var4.get(var7)).c();
            Cls_688 var9 = this.id_2876(var8);
            if (var9 != null) {
                Map<Integer, Float> var10 = (Map<Integer, Float>)this.id_2865.get(var5);
                if (var10 != null) {
                    var6 += var10.getOrDefault(Integer.valueOf(var8), 0.0F) * var2 * (1.0F + var3);
                }

                var6 += var9.id_2877(var2);
                var5 = var8;
            }
        }

        return var6;
    }

    private void id_2883(class_287 var1) {
        class_286.method_43433(var1.method_60800());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
    }

    private void id_2870() {
        if (!this.id_2867) {
            synchronized (this) {
                if (!this.id_2867) {
                    Cls_148 var2 = (Cls_148)this.id_2866.get();
                    this.id_2862 = var2.id_2862;
                    this.id_1070 = var2.id_1070;
                    this.id_2863 = var2.id_2863;
                    this.Cls_534 = var2.Cls_534;
                    this.id_2864 = var2.id_2864;
                    this.id_2865 = var2.id_2865;
                    this.id_2866 = null;
                    this.id_2867 = true;
                }
            }
        }
    }

    private Cls_789 id_0980(float var1, float var2) {
        this.id_2870();
        return new Cls_789(var1, var2);
    }

    public void id_2871(class_4587 var1, class_2561 var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
        if (var2 != null) {
            if (this.id_1070 == null || id_2386 == null) {
                us.movy.moondlc.RenderFallback.drawText(var1.method_23760().method_23761(), var2, var3, var4, var5, -1);
                return;
            }
            try {
                Matrix4f var11 = var1.method_23760().method_23761();
                this.id_2882(var10, var6, var7, var9);
                class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                this.Cls_135(
                    var11,
                    var12,
                    id_0142.id_1650(Cls_203.id_2889(var2)),
                    var5,
                    (var6 + var10 * 0.5F) * 0.5F * var5,
                    var8,
                    var3,
                    var4 + this.id_2869().baselineHeight() * var5,
                    0.0F
                );
                this.id_2883(var12);
            } catch (Exception var13) {
            }
        }
    }

    private void id_2882(float var1, float var2, float var3, int var4) {
        this.id_2870();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.setShaderTexture(0, this.id_1070.method_4624());
        boolean var5 = var1 > 0.0F;
        class_5944 var6 = id_2386.id_2890();
        if (var6 != null) {
            net.minecraft.class_284 uRange = id_2386.id_2891("Range");
            if (uRange != null) uRange.method_1251(this.id_2888().range());
            net.minecraft.class_284 uThickness = id_2386.id_2891("Thickness");
            if (uThickness != null) uThickness.method_1251(var2);
            net.minecraft.class_284 uSmoothness = id_2386.id_2891("Smoothness");
            if (uSmoothness != null) uSmoothness.method_1251(var3);
            net.minecraft.class_284 uOutline = id_2386.id_2891("Outline");
            if (uOutline != null) uOutline.method_35649(var5 ? 1 : 0);
            if (var5) {
                net.minecraft.class_284 uOutlineThickness = id_2386.id_2891("OutlineThickness");
                if (uOutlineThickness != null) uOutlineThickness.method_1251(var1);
                float[] var7 = Cls_117.id_2399(var4);
                net.minecraft.class_284 uOutlineColor = id_2386.id_2891("OutlineColor");
                if (uOutlineColor != null) uOutlineColor.method_35657(var7[0], var7[1], var7[2], var7[3]);
            }
        }
    }

    public float id_2892() {
        return 10.0F;
    }

    public float id_2741(String var1, float var2) {
        return this.id_2880(var1, var2, 0.0F);
    }

    public static Cls_490 id_2602() {
        return new Cls_490();
    }

    public void id_1893(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8, float var9) {
        Cls_789 var10 = this.id_0980(var3, var4);
        this.id_2875(var1, var2, (Float)var10.id_2872(), (Float)var10.id_0180(), var5, var9, var6.getRGB(), var7.getRGB(), var8, 0.5F, 0.0F, -1, var9);
    }

    public void id_0861(class_4587 var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8) {
        this.id_1893(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F);
    }

    public void id_0920(
        class_4587 var1,
        String var2,
        float var3,
        float var4,
        float var5,
        float var6,
        int var7,
        int var8,
        float var9,
        float var10,
        float var11,
        int var12,
        float var13
    ) {
        if (this.id_1070 == null || id_2386 == null) {
            us.movy.moondlc.RenderFallback.drawText(var1.method_23760().method_23761(), var2, var3, var4, var5, var7);
            return;
        }
        try {
            Matrix4f var14 = var1.method_23760().method_23761();
            this.id_2882(var13, var6, var10, var12);
            class_287 var15 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            this.id_2881(
                var14,
                var15,
                var2 == null ? "" : var2,
                var5,
                (var6 + var13 * 0.5F) * 0.5F * var5,
                var11,
                var3,
                var4 + this.id_2869().baselineHeight() * var5,
                0.0F,
                var7,
                var8,
                var9
            );
            this.id_2883(var15);
        } catch (Exception var16) {
        }
    }
}
