package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public final class MsdfTextDrawer {
    public static ShaderProgramKey msdfFontShader = new ShaderProgramKey(Moondlc.id("core/msdf_font/data"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY);
    private static final int id_6413 = -1747392404;
    private static final int id_6414 = 992449866;

    private MsdfTextDrawer() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void drawText(
        MsdfFont font, String text, float size, int color, Matrix4f matrix, float x, float y, float z, boolean var8, float var9, float var10, float var11
    ) {
        text = text.replace("і", "i").replace("І", "I");
        float var12 = 0.05F;
        float var13 = 0.5F;
        float var14 = 0.0F;
        NameProtectModule module = (NameProtectModule)Moondlc.getInstance().getModuleManager().getModule(NameProtectModule.class);
        if (module.isEnabled()) {
            text = module.id_5145(text);
        }

        if (font == null || font.getGlId() == 0 || msdfFontShader == null) {
            us.movy.moondlc.RenderFallback.drawText(matrix, text, x, y, size, color);
            return;
        }

        if (VertexBuffer.getInstance() != null) {
            font.appendText(matrix, VertexBuffer.getInstance().getBuffer(), text, size, var12 * 0.5F * size, var14, x, y + size * 0.7F, z, color);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, font.getGlId());
            ShaderProgram shaderProgram = RenderSystem.setShader(msdfFontShader);
            shaderProgram.getUniform("Range").set(font.getMsdfAtlasInfo().range());
            shaderProgram.getUniform("Thickness").set(var12);
            shaderProgram.getUniform("Smoothness").set(var13);
            shaderProgram.getUniform("EnableFadeout").set(var8 ? 1 : 0);
            shaderProgram.getUniform("FadeoutStart").set(var9);
            shaderProgram.getUniform("FadeoutEnd").set(var10);
            shaderProgram.getUniform("MaxWidth").set(var11);
            shaderProgram.getUniform("TextPosX").set(x);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            font.appendText(matrix, buffer, text, size, var12 * 0.5F * size, var14, x, y + size * 0.7F, z, color);
            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }

            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void Cls_380(MsdfFont font, Text text, float size, Matrix4f matrix, float x, float y, float z, boolean var7, float var8, float var9) {
        float var10 = font.getWidth(text, size) * 2.0F;
        drawText(font, text, size, matrix, x, y, z, var7, var8, var9, var10);
    }

    public static void drawText(
        MsdfFont font, Text text, float size, Matrix4f matrix, float x, float y, float z, boolean var7, float var8, float var9, float var10
    ) {
        float var11 = 0.05F;
        float var12 = 0.5F;
        float var13 = 0.0F;
        if (font == null || font.getGlId() == 0 || msdfFontShader == null) {
            us.movy.moondlc.RenderFallback.drawText(matrix, text, x, y, size, -1);
            return;
        }
        List<MsdfTextSegment> msdfTextSegments = MsdfTextParser.computeMsdfTextSegments(text, ThemeColorSetting.textColor.toArgb());
        float x2 = x;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, font.getGlId());
        ShaderProgram shaderProgram = RenderSystem.setShader(msdfFontShader);
        shaderProgram.getUniform("Range").set(font.getMsdfAtlasInfo().range());
        shaderProgram.getUniform("Thickness").set(var11);
        shaderProgram.getUniform("Smoothness").set(var12);
        shaderProgram.getUniform("EnableFadeout").set(var7 ? 1 : 0);
        shaderProgram.getUniform("FadeoutStart").set(var8);
        shaderProgram.getUniform("FadeoutEnd").set(var9);
        shaderProgram.getUniform("MaxWidth").set(var10);
        shaderProgram.getUniform("TextPosX").set(x);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (MsdfTextSegment msdfTextSegment : msdfTextSegments) {
            font.appendText(matrix, buffer, msdfTextSegment.text, size, var11 * 0.5F * size, var13 - 0.3F, x2 - 0.75F, y + size * 0.7F, z, msdfTextSegment.color);
            x2 += font.getWidth(msdfTextSegment.text, size);
        }

        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void id_6167(
        MsdfFont font, String text, float size, int color, Matrix4f matrix, float x, float y, float z, boolean var8, float var9, float var10
    ) {
        float var11 = font.getWidth(text, size) * 2.0F;
        drawText(font, text, size, color, matrix, x, y, z, var8, var9, var10, var11);
    }

    public static void drawText(MsdfFont font, Text text, float size, Matrix4f matrix, float x, float y, float z) {
        drawText(font, text, size, matrix, x, y, z, false, 0.0F, 1.0F, 0.0F);
    }

    public static void drawText(MsdfFont font, String text, float size, int color, Matrix4f matrix, float x, float y, float z) {
        drawText(font, text, size, color, matrix, x, y, z, false, 0.0F, 1.0F, 0.0F);
    }
}
