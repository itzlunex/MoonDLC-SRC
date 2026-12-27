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

public final class BasicFont {
    private static final ShaderHandle MSDF_FONT_SHADER = new ShaderHandle(net.minecraft.util.Identifier.of("moondlc", "core/msdf_font/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private String name;
    private AbstractTexture abstractTexture;
    private BasicAtlasInfo basicAtlasInfo;
    private BasicFontMetrics basicFontMetrics;
    private Map map;
    private Map map2;
    private Supplier supplier;
    private volatile boolean loaded;

    public static BasicFont fallback(String name) {
        return new BasicFont(name, null, new BasicAtlasInfo(), new BasicFontMetrics(), new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public BasicFont(String name, AbstractTexture texture, BasicAtlasInfo basicAtlasInfo, BasicFontMetrics basicFontMetrics, Map map, Map map2) {
        this.name = name;
        this.abstractTexture = texture;
        this.basicAtlasInfo = basicAtlasInfo;
        this.basicFontMetrics = basicFontMetrics;
        this.map = map;
        this.map2 = map2;
        this.loaded = true;
    }

    private BasicFont(String name, Supplier supplier) {
        this.name = name;
        this.supplier = supplier;
        this.loaded = false;
    }

    public BasicFontMetrics getBasicFontMetrics() {
        this.ensureLoaded();
        return this.basicFontMetrics;
    }

    public void drawText(MatrixStack matrices, Text text, float x, float y, float size, float letterSpacing) {
        Pair pair = this.computePair(x, y);
        this.drawList(matrices, text, (Float)pair.getFirst(), (Float)pair.getSecond(), size, letterSpacing, 0.5F, 0.0F, -1, letterSpacing);
    }

    public void draw(MatrixStack matrices, String text, float x, float y, float size, Color color) {
        this.draw(matrices, text, x, y, size, color, 0.0F);
    }

    public void id_2874(MatrixStack matrices, String text, float var3, float y, float size, Color themeColor, Color themeColor2, float var8, float letterSpacing) {
        this.render(matrices, text, var3 - this.getWidth(text, size, letterSpacing) / 2.0F, y, size, themeColor, themeColor2, var8, letterSpacing);
    }

    public void id_2820(MatrixStack matrices, String text, float var3, float y, float size, Color themeColor, Color themeColor2, float var8) {
        this.id_2874(matrices, text, var3, y, size, themeColor, themeColor2, var8, 0.0F);
    }

    public float getWidth(String text, float size) {
        return this.getWidth(text, size, 0.0F);
    }

    public void draw(MatrixStack matrices, String text, float x, float y, float size, Color color, float letterSpacing) {
        Pair pair = this.computePair(x, y);
        this.render(matrices, text, (Float)pair.getFirst(), (Float)pair.getSecond(), size, letterSpacing, color.getRGB(), -1, -1.0F, 0.5F, 0.0F, -1, letterSpacing);
    }

    public float getWidth(String text, float size, float letterSpacing) {
        if (this.abstractTexture == null) {
            return us.movy.moondlc.RenderFallback.textWidth(text, size);
        }
        this.ensureLoaded();
        int c2 = -1;
        float var5 = 0.0F;
        String text2 = RankPrefixFormatter.protectNames(text);

        for (int i = 0; i < text2.length(); i++) {
            char c = text2.charAt(i);
            BasicFontGlyph basicFontGlyph = this.computeBasicFontGlyph(c);
            if (basicFontGlyph != null) {
                Map<Integer, Float> map2 = (Map<Integer, Float>)this.map2.get(c2);
                if (map2 != null) {
                    var5 += map2.getOrDefault(Integer.valueOf(c), 0.0F) * size * (1.0F + letterSpacing);
                }

                var5 += basicFontGlyph.getAdvance(size) * (1.0F + letterSpacing);
                c2 = c;
            }
        }

        return var5;
    }

    public void drawList(Matrix4f matrix, VertexConsumer consumer, List list, float size, float var5, float var6, float x, float y, float z) {
        this.ensureLoaded();
        int c2 = -1;

        for (int i = 0; i < list.size(); i++) {
            StyledChar styledChar = (StyledChar)list.get(i);
            char c = styledChar.c();
            int color = styledChar.color();
            BasicFontGlyph basicFontGlyph = this.computeBasicFontGlyph(c);
            if (basicFontGlyph != null) {
                Map<Integer, Float> map2 = (Map<Integer, Float>)this.map2.get(c2);
                if (map2 != null) {
                    x += map2.getOrDefault(Integer.valueOf(c), 0.0F) * size;
                }

                x += basicFontGlyph.appendTo(matrix, consumer, size, x, y, z, color) + var5 + var6;
                c2 = c;
            }
        }
    }

    public void render(MatrixStack matrices, String text, float x2, float y, float size, Color color, float letterSpacing) {
        this.draw(matrices, text, x2 - this.getWidth(text, size, letterSpacing) / 2.0F, y, size, color, letterSpacing);
    }

    public float id_2880(String text, float size, float var3) {
        if (this.abstractTexture == null) {
            return us.movy.moondlc.RenderFallback.textWidth(text, size);
        }
        this.ensureLoaded();
        if (text != null && !text.isEmpty()) {
            int c2 = -1;
            float var5 = 0.0F;

            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                BasicFontGlyph basicFontGlyph = this.computeBasicFontGlyph(c);
                if (basicFontGlyph != null) {
                    Map<Integer, Float> map2 = (Map<Integer, Float>)this.map2.get(c2);
                    if (map2 != null) {
                        var5 += map2.getOrDefault(Integer.valueOf(c), 0.0F) * size * (1.0F + var3);
                    }

                    var5 += basicFontGlyph.getAdvance(size) * (1.0F + var3);
                    c2 = c;
                }
            }

            return var5;
        } else {
            return 0.0F;
        }
    }

    public float id_2731(float size) {
        return size;
    }

    public void appendText(
        Matrix4f matrix, VertexConsumer consumer, String text, float size, float var5, float var6, float x, float y, float z, int argb2, int rgb, float var12
    ) {
        this.ensureLoaded();
        int c2 = -1;
        float x2 = x;
        float width = this.getWidth(text, size);
        float var16 = (float)(System.currentTimeMillis() % 3000L) / 3000.0F;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            BasicFontGlyph basicFontGlyph = this.computeBasicFontGlyph(c);
            if (basicFontGlyph != null) {
                Map<Integer, Float> map2 = (Map<Integer, Float>)this.map2.get(c2);
                if (map2 != null) {
                    x += map2.getOrDefault(Integer.valueOf(c), 0.0F) * size;
                }

                int argb = argb2;
                if (var12 > 1.0F) {
                    argb = ColorUtil.id_2401(argb2, rgb, x - x2, width, var16, var12);
                }

                x += basicFontGlyph.appendTo(matrix, consumer, size, x, y, z, argb) + var5 + var6;
                c2 = c;
            }
        }
    }

    public void render(MatrixStack matrices, String text, float x2, float y, float size, Color color) {
        this.render(matrices, text, x2, y, size, color, 0.0F);
    }

    public void render(
        MatrixStack matrices,
        String text,
        float x,
        float y,
        float size,
        float letterSpacing,
        int color,
        int rgb,
        float var9,
        float var10,
        float var11,
        int var12,
        float letterSpacing2
    ) {
        if (this.abstractTexture == null || MSDF_FONT_SHADER == null) {
            us.movy.moondlc.RenderFallback.drawText(matrices.peek().getPositionMatrix(), text, x, y, size, color);
            return;
        }
        try {
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            this.setupRender(letterSpacing2, letterSpacing, var10, var12);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            this.appendText(
                positionMatrix,
                buffer,
                RankPrefixFormatter.protectNames(text),
                size,
                (letterSpacing + letterSpacing2 * 0.5F) * 0.5F * size,
                var11,
                x,
                y + this.getBasicFontMetrics().baselineHeight() * size,
                0.0F,
                color,
                rgb,
                var9
            );
            this.render(buffer);
        } catch (Exception exception) {
        }
    }

    public static char id_2884(char c) {
        return switch (c) {
            case 'À', 'Á', 'Â', 'Ã', 'Ä', 'Å', 'Ą' -> 'A';
            default -> c;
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

    public void drawText(MatrixStack matrices, Text text, float x, float y, float size) {
        this.drawText(matrices, text, x, y, size, 0.0F);
    }

    public void drawCentered(MatrixStack matrices, String text, float x, float y, float size, Color color3, float letterSpacing) {
        Pair pair = this.computePair(x, y);
        this.id_0920(matrices, text, (Float)pair.getFirst(), (Float)pair.getSecond(), size, letterSpacing, color3.getRGB(), -1, -1.0F, 0.5F, 0.0F, -1, letterSpacing);
    }

    public BasicFontGlyph computeBasicFontGlyph(int c) {
        BasicFontGlyph map = (BasicFontGlyph)this.map.get(c);
        if (map == null && c > 127) {
            char var3 = id_2884((char)c);
            if (var3 != c) {
                map = (BasicFontGlyph)this.map.get(Integer.valueOf(var3));
            }
        }

        return map;
    }

    public void drawCentered(MatrixStack matrices, String text, float x, float y, float size, Color color) {
        this.drawCentered(matrices, text, x, y, size, color, 0.0F);
    }

    public void drawDuration(MatrixStack matrices, String text, float x, float y, float w, float size, Color color, float var8, Duration duration, Duration duration2) {
        if (color.getAlpha() > 0) {
            float width = this.getWidth(text, size);
            if (width <= w) {
                this.draw(matrices, text, x, y, size, color);
            } else {
                MenuScissor.push(matrices, x, y - size / 4.0F, w, size * 1.5F);
                long millis = duration.toMillis();
                long millis2 = duration2.toMillis();
                long var16 = millis + millis2;
                long var18 = System.currentTimeMillis() % var16;
                float var20 = var18 < millis ? (float)var18 / (float)millis : 1.0F;
                float var21 = EasingFunction.SINE_IN_OUT.apply(var20) * (width + var8);
                this.draw(matrices, text, x - var21, y, size, color);
                this.draw(matrices, text, x - var21 + (width + var8), y, size, color);
                MenuScissor.pop(matrices);
            }
        }
    }

    public float Cls_428(Text text, float size) {
        return this.id_2887(text, size, 0.0F);
    }

    public static BasicFont createBasicFont(String name, Supplier supplier) {
        return new BasicFont(name, supplier);
    }

    public BasicAtlasInfo getBasicAtlasInfo() {
        this.ensureLoaded();
        return this.basicAtlasInfo;
    }

    public float id_2887(Text text, float size, float var3) {
        this.ensureLoaded();
        if (text == null) {
            return 0.0F;
        }

        List list = RichTextStub.computeStyledChars(text);
        int c2 = -1;
        float var6 = 0.0F;

        for (int i = 0; i < list.size(); i++) {
            char c = ((StyledChar)list.get(i)).c();
            BasicFontGlyph basicFontGlyph = this.computeBasicFontGlyph(c);
            if (basicFontGlyph != null) {
                Map<Integer, Float> map2 = (Map<Integer, Float>)this.map2.get(c2);
                if (map2 != null) {
                    var6 += map2.getOrDefault(Integer.valueOf(c), 0.0F) * size * (1.0F + var3);
                }

                var6 += basicFontGlyph.getAdvance(size);
                c2 = c;
            }
        }

        return var6;
    }

    private void render(BufferBuilder buffer) {
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
    }

    private void ensureLoaded() {
        if (!this.loaded) {
            synchronized (this) {
                if (!this.loaded) {
                    BasicFont supplier = (BasicFont)this.supplier.get();
                    this.name = supplier.name;
                    this.abstractTexture = supplier.abstractTexture;
                    this.basicAtlasInfo = supplier.basicAtlasInfo;
                    this.basicFontMetrics = supplier.basicFontMetrics;
                    this.map = supplier.map;
                    this.map2 = supplier.map2;
                    this.supplier = null;
                    this.loaded = true;
                }
            }
        }
    }

    private Pair computePair(float x, float y) {
        this.ensureLoaded();
        return new Pair(x, y);
    }

    public void drawList(MatrixStack matrices, Text text, float x, float y, float size, float letterSpacing2, float var7, float var8, int var9, float letterSpacing) {
        if (text != null) {
            if (this.abstractTexture == null || MSDF_FONT_SHADER == null) {
                us.movy.moondlc.RenderFallback.drawText(matrices.peek().getPositionMatrix(), text, x, y, size, -1);
                return;
            }
            try {
                Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
                this.setupRender(letterSpacing, letterSpacing2, var7, var9);
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                this.drawList(
                    positionMatrix,
                    buffer,
                    RichTextStub.computeStyledChars(RankPrefixFormatter.computeText(text)),
                    size,
                    (letterSpacing2 + letterSpacing * 0.5F) * 0.5F * size,
                    var8,
                    x,
                    y + this.getBasicFontMetrics().baselineHeight() * size,
                    0.0F
                );
                this.render(buffer);
            } catch (Exception exception) {
            }
        }
    }

    private void setupRender(float letterSpacing2, float letterSpacing, float var3, int var4) {
        this.ensureLoaded();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.setShaderTexture(0, this.abstractTexture.getGlId());
        boolean var5 = letterSpacing2 > 0.0F;
        ShaderProgram shaderProgram = MSDF_FONT_SHADER.getShaderProgram();
        if (shaderProgram != null) {
            net.minecraft.client.gl.GlUniform uRange = MSDF_FONT_SHADER.getUniform("Range");
            if (uRange != null) uRange.set(this.getBasicAtlasInfo().range());
            net.minecraft.client.gl.GlUniform uThickness = MSDF_FONT_SHADER.getUniform("Thickness");
            if (uThickness != null) uThickness.set(letterSpacing);
            net.minecraft.client.gl.GlUniform uSmoothness = MSDF_FONT_SHADER.getUniform("Smoothness");
            if (uSmoothness != null) uSmoothness.set(var3);
            net.minecraft.client.gl.GlUniform uOutline = MSDF_FONT_SHADER.getUniform("Outline");
            if (uOutline != null) uOutline.set(var5 ? 1 : 0);
            if (var5) {
                net.minecraft.client.gl.GlUniform uOutlineThickness = MSDF_FONT_SHADER.getUniform("OutlineThickness");
                if (uOutlineThickness != null) uOutlineThickness.set(letterSpacing2);
                float[] values = ColorUtil.id_2399(var4);
                net.minecraft.client.gl.GlUniform uOutlineColor = MSDF_FONT_SHADER.getUniform("OutlineColor");
                if (uOutlineColor != null) uOutlineColor.set(values[0], values[1], values[2], values[3]);
            }
        }
    }

    public float id_2892() {
        return 10.0F;
    }

    public float id_2741(String text, float size) {
        return this.id_2880(text, size, 0.0F);
    }

    public static BasicFontBuilder createBasicFontBuilder() {
        return new BasicFontBuilder();
    }

    public void render(MatrixStack matrices, String text, float x3, float y2, float size, Color themeColor, Color themeColor2, float var8, float letterSpacing) {
        Pair pair = this.computePair(x3, y2);
        this.render(matrices, text, (Float)pair.getFirst(), (Float)pair.getSecond(), size, letterSpacing, themeColor.getRGB(), themeColor2.getRGB(), var8, 0.5F, 0.0F, -1, letterSpacing);
    }

    public void render(MatrixStack matrices, String text, float x2, float y, float size, Color themeColor, Color themeColor2, float var8) {
        this.render(matrices, text, x2, y, size, themeColor, themeColor2, var8, 0.0F);
    }

    public void id_0920(
        MatrixStack matrices,
        String text,
        float x,
        float y,
        float size,
        float letterSpacing2,
        int color,
        int rgb,
        float var9,
        float var10,
        float var11,
        int var12,
        float letterSpacing
    ) {
        if (this.abstractTexture == null || MSDF_FONT_SHADER == null) {
            us.movy.moondlc.RenderFallback.drawText(matrices.peek().getPositionMatrix(), text, x, y, size, color);
            return;
        }
        try {
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            this.setupRender(letterSpacing, letterSpacing2, var10, var12);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            this.appendText(
                positionMatrix,
                buffer,
                text == null ? "" : text,
                size,
                (letterSpacing2 + letterSpacing * 0.5F) * 0.5F * size,
                var11,
                x,
                y + this.getBasicFontMetrics().baselineHeight() * size,
                0.0F,
                color,
                rgb,
                var9
            );
            this.render(buffer);
        } catch (Exception exception) {
        }
    }
}
