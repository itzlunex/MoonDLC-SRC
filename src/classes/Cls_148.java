package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public final class Cls_148 {
    private static final Cls_603 id_2386 = new Cls_603(net.minecraft.util.Identifier.of("moondlc", "core/msdf_font/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private String id_2862;
    private AbstractTexture id_1070;
    private Cls_485 id_2863;
    private Cls_753 Cls_534;
    private Map id_2864;
    private Map id_2865;
    private Supplier id_2866;
    private volatile boolean id_2867;

    public static Cls_148 fallback(String name) {
        return new Cls_148(name, null, new Cls_485(), new Cls_753(), new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public Cls_148(String var1, AbstractTexture var2, Cls_485 var3, Cls_753 var4, Map var5, Map var6) {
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

    public void id_0119(MatrixStack var1, Text var2, float var3, float var4, float var5, float var6) {
        Cls_789 var7 = this.id_0980(var3, var4);
        this.id_2871(var1, var2, (Float)var7.id_2872(), (Float)var7.id_0180(), var5, var6, 0.5F, 0.0F, -1, var6);
    }

    public void id_2873(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6) {
        this.id_1789(var1, var2, var3, var4, var5, var6, 0.0F);
    }

    private static String[] y6vhdqzp(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    public void id_2874(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8, float var9) {
        this.id_1893(var1, var2, var3 - this.id_1566(var2, var5, var9) / 2.0F, var4, var5, var6, var7, var8, var9);
    }

    public void id_2820(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8) {
        this.id_2874(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F);
    }

    public float id_1795(String var1, float var2) {
        return this.id_1566(var1, var2, 0.0F);
    }

    public void id_1789(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, float var7) {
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

    public void Cls_135(Matrix4f var1, VertexConsumer var2, List var3, float var4, float var5, float var6, float var7, float var8, float var9) {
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

    public void id_1792(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, float var7) {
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
        Matrix4f var1, VertexConsumer var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11, float var12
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

    public void id_2495(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6) {
        this.id_1792(var1, var2, var3, var4, var5, var6, 0.0F);
    }

    public void id_2875(
        MatrixStack var1,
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
            us.movy.moondlc.RenderFallback.drawText(var1.peek().getPositionMatrix(), var2, var3, var4, var5, var7);
            return;
        }
        try {
            Matrix4f var14 = var1.peek().getPositionMatrix();
            this.id_2882(var13, var6, var10, var12);
            BufferBuilder var15 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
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

    public void id_2885(MatrixStack var1, Text var2, float var3, float var4, float var5) {
        this.id_0119(var1, var2, var3, var4, var5, 0.0F);
    }

    public void id_2739(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, float var7) {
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

    public void Cls_733(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6) {
        this.id_2739(var1, var2, var3, var4, var5, var6, 0.0F);
    }

    public void Cls_708(MatrixStack var1, String var2, float var3, float var4, float var5, float var6, Color var7, float var8, Duration var9, Duration var10) {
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

    public float Cls_428(Text var1, float var2) {
        return this.id_2887(var1, var2, 0.0F);
    }

    public static Cls_148 id_2600(String var0, Supplier var1) {
        return new Cls_148(var0, var1);
    }

    public Cls_485 id_2888() {
        this.id_2870();
        return this.id_2863;
    }

    public float id_2887(Text var1, float var2, float var3) {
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

    private void id_2883(BufferBuilder var1) {
        BufferRenderer.drawWithGlobalProgram(var1.end());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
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

    public void id_2871(MatrixStack var1, Text var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
        if (var2 != null) {
            if (this.id_1070 == null || id_2386 == null) {
                us.movy.moondlc.RenderFallback.drawText(var1.peek().getPositionMatrix(), var2, var3, var4, var5, -1);
                return;
            }
            try {
                Matrix4f var11 = var1.peek().getPositionMatrix();
                this.id_2882(var10, var6, var7, var9);
                BufferBuilder var12 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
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
        RenderSystem.setShaderTexture(0, this.id_1070.getGlId());
        boolean var5 = var1 > 0.0F;
        ShaderProgram var6 = id_2386.id_2890();
        if (var6 != null) {
            net.minecraft.client.gl.GlUniform uRange = id_2386.id_2891("Range");
            if (uRange != null) uRange.set(this.id_2888().range());
            net.minecraft.client.gl.GlUniform uThickness = id_2386.id_2891("Thickness");
            if (uThickness != null) uThickness.set(var2);
            net.minecraft.client.gl.GlUniform uSmoothness = id_2386.id_2891("Smoothness");
            if (uSmoothness != null) uSmoothness.set(var3);
            net.minecraft.client.gl.GlUniform uOutline = id_2386.id_2891("Outline");
            if (uOutline != null) uOutline.set(var5 ? 1 : 0);
            if (var5) {
                net.minecraft.client.gl.GlUniform uOutlineThickness = id_2386.id_2891("OutlineThickness");
                if (uOutlineThickness != null) uOutlineThickness.set(var1);
                float[] var7 = Cls_117.id_2399(var4);
                net.minecraft.client.gl.GlUniform uOutlineColor = id_2386.id_2891("OutlineColor");
                if (uOutlineColor != null) uOutlineColor.set(var7[0], var7[1], var7[2], var7[3]);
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

    public void id_1893(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8, float var9) {
        Cls_789 var10 = this.id_0980(var3, var4);
        this.id_2875(var1, var2, (Float)var10.id_2872(), (Float)var10.id_0180(), var5, var9, var6.getRGB(), var7.getRGB(), var8, 0.5F, 0.0F, -1, var9);
    }

    public void id_0861(MatrixStack var1, String var2, float var3, float var4, float var5, Color var6, Color var7, float var8) {
        this.id_1893(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F);
    }

    public void id_0920(
        MatrixStack var1,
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
            us.movy.moondlc.RenderFallback.drawText(var1.peek().getPositionMatrix(), var2, var3, var4, var5, var7);
            return;
        }
        try {
            Matrix4f var14 = var1.peek().getPositionMatrix();
            this.id_2882(var13, var6, var10, var12);
            BufferBuilder var15 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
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
