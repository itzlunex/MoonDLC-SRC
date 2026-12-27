package us.movy.moondlc;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.BuiltBuffer;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public final class RenderFallback {
    private static final int CORNER_SEGMENTS = 10;
    private static final float BASE_FONT_PX = 36.0F;
    private static final int ATLAS_SIZE = 1024;
    private static boolean atlasInitAttempted = false;
    private static Identifier atlasTextureId = null;
    private static int atlasGlId = 0;
    private static float atlasLineHeight = 36.0F;
    private static float capTopOffset = 7.0F;
    private static final Map<Character, Glyph> GLYPHS = new HashMap<>();

    private static final class Glyph {
        final float u0, v0, u1, v1;
        final float width, height, advance;

        Glyph(float u0, float v0, float u1, float v1, float width, float height, float advance) {
            this.u0 = u0;
            this.v0 = v0;
            this.u1 = u1;
            this.v1 = v1;
            this.width = width;
            this.height = height;
            this.advance = advance;
        }
    }

    private RenderFallback() {
    }

    private static void ensureFontAtlas() {
        if (atlasInitAttempted) {
            return;
        }
        atlasInitAttempted = true;
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc == null || mc.getTextureManager() == null) {
                return;
            }
            Font font = new Font("Segoe UI", Font.PLAIN, (int) BASE_FONT_PX);
            BufferedImage img = new BufferedImage(ATLAS_SIZE, ATLAS_SIZE, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            g.setFont(font);
            g.setColor(Color.WHITE);
            FontMetrics fm = g.getFontMetrics();
            int ascent = fm.getAscent();
            int descent = fm.getDescent();
            int cellH = ascent + descent + 8;
            atlasLineHeight = fm.getHeight();
            double hVisualY = font.createGlyphVector(g.getFontRenderContext(), "H").getVisualBounds().getY();
            capTopOffset = Math.max(0.0F, (float) (ascent + hVisualY));

            int x = 4;
            int y = 4;
            // ASCII 32..126 + Cyrillic 0x0400..0x045F
            for (int pass = 0; pass < 2; pass++) {
                int start = pass == 0 ? 32 : 0x0400;
                int end = pass == 0 ? 126 : 0x045F;
                for (int code = start; code <= end; code++) {
                    char c = (char) code;
                    String s = String.valueOf(c);
                    float adv = Math.max(1.0F, (float) fm.getStringBounds(s, g).getWidth());
                    int cw = (int) Math.ceil(adv) + 8;
                    if (x + cw >= ATLAS_SIZE - 4) {
                        x = 4;
                        y += cellH;
                    }
                    if (y + cellH >= ATLAS_SIZE - 4) {
                        break;
                    }
                    g.drawString(s, x + 2, y + ascent);
                    GLYPHS.put(c, new Glyph(
                        (x + 1.5F) / (float) ATLAS_SIZE,
                        (y + 0.5F) / (float) ATLAS_SIZE,
                        (x + cw - 3.5F) / (float) ATLAS_SIZE,
                        (y + ascent + descent + 1.5F) / (float) ATLAS_SIZE,
                        cw - 5,
                        ascent + descent + 1,
                        adv
                    ));
                    x += cw;
                }
            }
            g.dispose();

            NativeImage nativeImg = new NativeImage(NativeImage.Format.RGBA, ATLAS_SIZE, ATLAS_SIZE, false);
            for (int py = 0; py < ATLAS_SIZE; py++) {
                for (int px = 0; px < ATLAS_SIZE; px++) {
                    nativeImg.setColorArgb(px, py, img.getRGB(px, py));
                }
            }
            NativeImageBackedTexture tex = new NativeImageBackedTexture(nativeImg);
            Identifier id = Identifier.of("moondlc", "fallback_font_atlas");
            mc.getTextureManager().registerTexture(id, tex);
            atlasTextureId = id;
            atlasGlId = tex.getGlId();
            RenderSystem.bindTexture(atlasGlId);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
            RenderSystem.bindTexture(0);
        } catch (Throwable t) {
            atlasTextureId = null;
            atlasGlId = 0;
        }
    }

    private static String stripFormatting(String text) {
        if (text == null || text.indexOf('\u00a7') < 0) {
            return text;
        }
        StringBuilder sb = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\u00a7' && i + 1 < text.length()) {
                i++;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static float textWidth(String text, float size) {
        if (text == null || text.isEmpty()) {
            return 0.0F;
        }
        ensureFontAtlas();
        String clean = stripFormatting(text);
        if (atlasGlId != 0 && !GLYPHS.isEmpty()) {
            float scale = size / (BASE_FONT_PX * 0.72F);
            float w = 0.0F;
            for (int i = 0; i < clean.length(); i++) {
                Glyph g = GLYPHS.get(clean.charAt(i));
                w += (g != null ? g.advance : BASE_FONT_PX * 0.45F) * scale;
            }
            return w;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.textRenderer != null) {
            return mc.textRenderer.getWidth(text) * (size / 9.0F);
        }
        return clean.length() * size * 0.55F;
    }

    public static void drawText(Matrix4f matrix, String text, float x, float y, float size, int color) {
        if (text == null || text.isEmpty()) {
            return;
        }
        ensureFontAtlas();
        if (atlasGlId != 0 && !GLYPHS.isEmpty()) {
            String clean = stripFormatting(text);
            float scale = size / (BASE_FONT_PX * 0.72F);
            Matrix4f m = matrix != null ? matrix : new Matrix4f();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, atlasGlId);
            BufferBuilder buf = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            float cx = x;
            float cy = y - capTopOffset * scale;
            boolean any = false;
            for (int i = 0; i < clean.length(); i++) {
                char ch = clean.charAt(i);
                Glyph g = GLYPHS.get(ch);
                if (g == null) {
                    cx += BASE_FONT_PX * 0.45F * scale;
                    continue;
                }
                if (ch != ' ') {
                    float gw = g.width * scale;
                    float gh = g.height * scale;
                    buf.vertex(m, cx, cy, 0.0F).texture(g.u0, g.v0).color(color);
                    buf.vertex(m, cx, cy + gh, 0.0F).texture(g.u0, g.v1).color(color);
                    buf.vertex(m, cx + gw, cy + gh, 0.0F).texture(g.u1, g.v1).color(color);
                    buf.vertex(m, cx + gw, cy, 0.0F).texture(g.u1, g.v0).color(color);
                    any = true;
                }
                cx += g.advance * scale;
            }
            if (any) {
                BuiltBuffer built = buf.endNullable();
                if (built != null) {
                    BufferRenderer.drawWithGlobalProgram(built);
                }
            }
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.textRenderer == null || mc.getBufferBuilders() == null) {
            return;
        }
        float scale = Math.max(0.1F, size / 9.0F);
        Matrix4f m = matrix != null ? new Matrix4f(matrix) : new Matrix4f();
        m.translate(x, y, 0.0F);
        m.scale(scale, scale, 1.0F);
        VertexConsumerProvider.Immediate immediate = mc.getBufferBuilders().getEntityVertexConsumers();
        mc.textRenderer.draw(text, 0.0F, 0.0F, color, false, m, immediate, TextRenderer.TextLayerType.NORMAL, 0, 15728880);
        immediate.draw();
    }

    public static void drawText(Matrix4f matrix, Text text, float x, float y, float size, int color) {
        if (text == null) {
            return;
        }
        drawText(matrix, text.getString(), x, y, size, color);
    }

    private static int bilerpColor(float u, float v, int cTL, int cBL, int cBR, int cTR) {
        if (cTL == cBL && cBL == cBR && cBR == cTR) {
            return cTL;
        }
        float iu = 1.0F - u;
        float iv = 1.0F - v;
        float wTL = iu * iv;
        float wBL = iu * v;
        float wBR = u * v;
        float wTR = u * iv;
        int a = Math.round(((cTL >>> 24) & 0xFF) * wTL + ((cBL >>> 24) & 0xFF) * wBL + ((cBR >>> 24) & 0xFF) * wBR + ((cTR >>> 24) & 0xFF) * wTR);
        int r = Math.round(((cTL >>> 16) & 0xFF) * wTL + ((cBL >>> 16) & 0xFF) * wBL + ((cBR >>> 16) & 0xFF) * wBR + ((cTR >>> 16) & 0xFF) * wTR);
        int g = Math.round(((cTL >>> 8) & 0xFF) * wTL + ((cBL >>> 8) & 0xFF) * wBL + ((cBR >>> 8) & 0xFF) * wBR + ((cTR >>> 8) & 0xFF) * wTR);
        int b = Math.round((cTL & 0xFF) * wTL + (cBL & 0xFF) * wBL + (cBR & 0xFF) * wBR + (cTR & 0xFF) * wTR);
        return (Math.max(0, Math.min(255, a)) << 24)
            | (Math.max(0, Math.min(255, r)) << 16)
            | (Math.max(0, Math.min(255, g)) << 8)
            | Math.max(0, Math.min(255, b));
    }

    public static void fillRoundedRect(
        Matrix4f matrix,
        float x,
        float y,
        float w,
        float h,
        float rTL,
        float rBL,
        float rBR,
        float rTR,
        int cTL,
        int cBL,
        int cBR,
        int cTR
    ) {
        if (w <= 0.0F || h <= 0.0F) {
            return;
        }
        float maxR = Math.min(w, h) * 0.5F;
        rTL = Math.max(0.0F, Math.min(rTL, maxR));
        rBL = Math.max(0.0F, Math.min(rBL, maxR));
        rBR = Math.max(0.0F, Math.min(rBR, maxR));
        rTR = Math.max(0.0F, Math.min(rTR, maxR));
        if (rTL <= 0.25F && rBL <= 0.25F && rBR <= 0.25F && rTR <= 0.25F) {
            fillRect(matrix, x, y, w, h, cTL, cBL, cBR, cTR);
            return;
        }
        Matrix4f m = matrix != null ? matrix : new Matrix4f();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buf = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        float cx = x + w * 0.5F;
        float cy = y + h * 0.5F;
        buf.vertex(m, cx, cy, 0.0F).color(bilerpColor(0.5F, 0.5F, cTL, cBL, cBR, cTR));

        // Counter-clockwise perimeter: TL -> BL -> BR -> TR -> close at TL
        addCornerArc(buf, m, x, y, w, h, x + rTL, y + rTL, rTL, (float) Math.PI * 0.5F, (float) Math.PI, cTL, cBL, cBR, cTR);
        addCornerArc(buf, m, x, y, w, h, x + rBL, y + h - rBL, rBL, (float) Math.PI, (float) Math.PI * 1.5F, cTL, cBL, cBR, cTR);
        addCornerArc(buf, m, x, y, w, h, x + w - rBR, y + h - rBR, rBR, (float) Math.PI * 1.5F, (float) Math.PI * 2.0F, cTL, cBL, cBR, cTR);
        addCornerArc(buf, m, x, y, w, h, x + w - rTR, y + rTR, rTR, 0.0F, (float) Math.PI * 0.5F, cTL, cBL, cBR, cTR);
        // Close fan back to first perimeter vertex (x + rTL, y)
        float firstX = x + rTL;
        float firstY = y;
        buf.vertex(m, firstX, firstY, 0.0F).color(bilerpColor((firstX - x) / w, 0.0F, cTL, cBL, cBR, cTR));

        BuiltBuffer built = buf.endNullable();
        if (built != null) {
            BufferRenderer.drawWithGlobalProgram(built);
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static void addCornerArc(
        BufferBuilder buf, Matrix4f m,
        float x, float y, float w, float h,
        float acx, float acy, float r, float startAngle, float endAngle,
        int cTL, int cBL, int cBR, int cTR
    ) {
        if (r <= 0.25F) {
            buf.vertex(m, acx, acy, 0.0F).color(bilerpColor((acx - x) / w, (acy - y) / h, cTL, cBL, cBR, cTR));
            return;
        }
        for (int i = 0; i <= CORNER_SEGMENTS; i++) {
            float t = i / (float) CORNER_SEGMENTS;
            float a = startAngle + (endAngle - startAngle) * t;
            float px = acx + (float) Math.cos(a) * r;
            float py = acy - (float) Math.sin(a) * r;
            buf.vertex(m, px, py, 0.0F).color(bilerpColor((px - x) / w, (py - y) / h, cTL, cBL, cBR, cTR));
        }
    }

    public static void fillRoundedRect(Matrix4f matrix, float x, float y, float w, float h, float rTL, float rBL, float rBR, float rTR, int argb) {
        fillRoundedRect(matrix, x, y, w, h, rTL, rBL, rBR, rTR, argb, argb, argb, argb);
    }

    public static void drawRoundedBorder(Matrix4f matrix, float x, float y, float w, float h, float thickness, float rTL, float rBL, float rBR, float rTR, int argb) {
        if (w <= 0.0F || h <= 0.0F) {
            return;
        }
        float t = Math.max(0.75F, thickness);
        float maxR = Math.min(w, h) * 0.5F;
        rTL = Math.max(0.0F, Math.min(rTL, maxR));
        rBL = Math.max(0.0F, Math.min(rBL, maxR));
        rBR = Math.max(0.0F, Math.min(rBR, maxR));
        rTR = Math.max(0.0F, Math.min(rTR, maxR));
        if (rTL <= 0.25F && rBL <= 0.25F && rBR <= 0.25F && rTR <= 0.25F) {
            fillBorder(matrix, x, y, w, h, t, argb);
            return;
        }
        Matrix4f m = matrix != null ? matrix : new Matrix4f();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buf = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
        addBorderCorner(buf, m, x + rTL, y + rTL, rTL, t, (float) Math.PI * 0.5F, (float) Math.PI, argb);
        addBorderCorner(buf, m, x + rBL, y + h - rBL, rBL, t, (float) Math.PI, (float) Math.PI * 1.5F, argb);
        addBorderCorner(buf, m, x + w - rBR, y + h - rBR, rBR, t, (float) Math.PI * 1.5F, (float) Math.PI * 2.0F, argb);
        addBorderCorner(buf, m, x + w - rTR, y + rTR, rTR, t, 0.0F, (float) Math.PI * 0.5F, argb);
        // Close strip
        buf.vertex(m, x + rTL, y, 0.0F).color(argb);
        buf.vertex(m, x + rTL, y + t, 0.0F).color(argb);
        BuiltBuffer built = buf.endNullable();
        if (built != null) {
            BufferRenderer.drawWithGlobalProgram(built);
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static void addBorderCorner(BufferBuilder buf, Matrix4f m, float acx, float acy, float r, float t, float startAngle, float endAngle, int argb) {
        float ir = Math.max(0.0F, r - t);
        int steps = r <= 0.25F ? 0 : CORNER_SEGMENTS;
        for (int i = 0; i <= steps; i++) {
            float f = steps == 0 ? 0.0F : i / (float) steps;
            float a = startAngle + (endAngle - startAngle) * f;
            float cos = (float) Math.cos(a);
            float sin = (float) Math.sin(a);
            float ox = acx + cos * r;
            float oy = acy - sin * r;
            float ix = acx + cos * ir;
            float iy = acy - sin * ir;
            buf.vertex(m, ox, oy, 0.0F).color(argb);
            buf.vertex(m, ix, iy, 0.0F).color(argb);
        }
    }

    public static void fillRect(Matrix4f matrix, float x, float y, float w, float h, int tl, int bl, int br, int tr) {
        if (w <= 0.0F || h <= 0.0F) {
            return;
        }
        Matrix4f m = matrix != null ? matrix : new Matrix4f();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buf = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buf.vertex(m, x, y, 0.0F).color(tl);
        buf.vertex(m, x, y + h, 0.0F).color(bl);
        buf.vertex(m, x + w, y + h, 0.0F).color(br);
        buf.vertex(m, x + w, y, 0.0F).color(tr);
        BuiltBuffer built = buf.endNullable();
        if (built != null) {
            BufferRenderer.drawWithGlobalProgram(built);
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void fillRect(Matrix4f matrix, float x, float y, float w, float h, int argb) {
        fillRect(matrix, x, y, w, h, argb, argb, argb, argb);
    }

    public static void fillBorder(Matrix4f matrix, float x, float y, float w, float h, float t, int argb) {
        float thickness = Math.max(1.0F, t);
        fillRect(matrix, x, y, w, thickness, argb);
        fillRect(matrix, x, y + h - thickness, w, thickness, argb);
        fillRect(matrix, x, y + thickness, thickness, Math.max(0.0F, h - thickness * 2.0F), argb);
        fillRect(matrix, x + w - thickness, y + thickness, thickness, Math.max(0.0F, h - thickness * 2.0F), argb);
    }
}
