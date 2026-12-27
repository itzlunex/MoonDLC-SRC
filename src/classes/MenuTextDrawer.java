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

public final class MenuTextDrawer {
    public static ShaderProgramKey msdfFontShader = new ShaderProgramKey(net.minecraft.util.Identifier.of("moondlc", "core/msdf_font/data"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY);

    private MenuTextDrawer() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void id_2323(MenuFont menuFont, String text, float size, int color, Matrix4f matrix, float x, float y, float z, boolean var8, float var9, float var10) {
        float var11 = menuFont.getWidth(text, size) * 2.0F;
        id_2322(menuFont, text, size, color, matrix, x, y, z, var8, var9, var10, var11);
    }

    public static void id_2305(MenuFont menuFont, Text text, float size, Matrix4f matrix, float x, float y, float z) {
        id_7508(menuFont, text, size, matrix, x, y, z, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_7508(
        MenuFont menuFont, Text text, float size, Matrix4f matrix, float x, float y, float z, boolean var7, float var8, float var9, float var10
    ) {
        float var11 = 0.05F;
        float var12 = 0.5F;
        float var13 = 0.0F;
        if (menuFont == null || menuFont.getGlId() == 0 || msdfFontShader == null) {
            us.movy.moondlc.RenderFallback.drawText(matrix, text, x, y, size, -1);
            return;
        }
        List<MenuTextSegment> menuTextSegments = MenuTextParser.computeMenuTextSegments(text, MenuColorsStub.MENU_COLORS_STUB.id_2304());
        float x2 = x;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, menuFont.getGlId());
        ShaderProgram shaderProgram = RenderSystem.setShader(msdfFontShader);
        shaderProgram.getUniform("Range").set(menuFont.getMenuAtlasInfo().range());
        shaderProgram.getUniform("Thickness").set(var11);
        shaderProgram.getUniform("Smoothness").set(var12);
        shaderProgram.getUniform("EnableFadeout").set(var7 ? 1 : 0);
        shaderProgram.getUniform("FadeoutStart").set(var8);
        shaderProgram.getUniform("FadeoutEnd").set(var9);
        shaderProgram.getUniform("MaxWidth").set(var10);
        shaderProgram.getUniform("TextPosX").set(x);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (MenuTextSegment menuTextSegment : menuTextSegments) {
            menuFont.appendText(matrix, buffer, menuTextSegment.text, size, var11 * 0.5F * size, var13 - 0.3F, x2 - 0.75F, y + size * 0.7F, z, menuTextSegment.color);
            x2 += menuFont.getWidth(menuTextSegment.text, size);
        }

        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void id_2322(
        MenuFont menuFont, String text, float size, int color, Matrix4f matrix, float x, float y, float z, boolean var8, float var9, float var10, float var11
    ) {
        text = text.replace("і", "i").replace("І", "I");
        if (menuFont == null || menuFont.getGlId() == 0 || msdfFontShader == null) {
            us.movy.moondlc.RenderFallback.drawText(matrix, text, x, y, size, color);
            return;
        }
        float var12 = 0.05F;
        float var13 = 0.5F;
        float var14 = 0.0F;
        if (MenuVertexBuffer.getInstance() != null) {
            menuFont.appendText(matrix, MenuVertexBuffer.getInstance().getBuffer(), text, size, var12 * 0.5F * size, var14, x - 0.75F, y + size * 0.7F, z, color);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, menuFont.getGlId());
            ShaderProgram shaderProgram = RenderSystem.setShader(msdfFontShader);
            shaderProgram.getUniform("Range").set(menuFont.getMenuAtlasInfo().range());
            shaderProgram.getUniform("Thickness").set(var12);
            shaderProgram.getUniform("Smoothness").set(var13);
            shaderProgram.getUniform("EnableFadeout").set(var8 ? 1 : 0);
            shaderProgram.getUniform("FadeoutStart").set(var9);
            shaderProgram.getUniform("FadeoutEnd").set(var10);
            shaderProgram.getUniform("MaxWidth").set(var11);
            shaderProgram.getUniform("TextPosX").set(x);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            menuFont.appendText(matrix, buffer, text, size, var12 * 0.5F * size, var14, x - 0.75F, y + size * 0.7F, z, color);
            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }

            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void id_2303(MenuFont menuFont, String text, float size, int color, Matrix4f matrix, float x, float y, float z) {
        id_2322(menuFont, text, size, color, matrix, x, y, z, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_9344(MenuFont menuFont, Text text, float size, Matrix4f matrix, float x, float y, float z, boolean var7, float var8, float var9) {
        float var10 = menuFont.getWidth(text, size) * 2.0F;
        id_7508(menuFont, text, size, matrix, x, y, z, var7, var8, var9, var10);
    }
}
