package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Set;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class GuiRenderUtil implements GuiWindowAccess {
    public static final float enableSmoothFiltering = 0.8F;
    public static GuiShader rectangleShader;
    private static GuiShader squircleShader;
    private static GuiShader textureShader;
    private static GuiShader squircleTextureShader;
    private static GuiShader borderShader;
    private static GuiShader cornerShader;
    private static GuiShader loadingShader;
    private static GuiShader gradientRectangleShader;
    private static GuiShader blurShader;
    private static GuiShader metanoiseShader;
    private static GuiFramebuffer guiFramebuffer;
    private static Supplier supplier;
    private static Framebuffer framebuffer;
    private static Set newKeySet = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static volatile int jv$e0qbw5hhh;

    private GuiRenderUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static boolean isShaderReady(GuiShader s) {
        return s != null && s.getUniform("Size") != null;
    }

    public static void addQuad(MatrixStack matrices, float x, float y, float w, float h, GuiBorderRadius borderRadius, GuiColor color, GuiColor color2, GuiColor color22, GuiColor color3) {
        if (!isShaderReady(gradientRectangleShader)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrices.peek().getPositionMatrix(), x, y, w, h, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), color.toArgb(), color2.toArgb(), color22.toArgb(), color3.toArgb());
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var11 = 0.8F;
        gradientRectangleShader.getShaderProgram();
        gradientRectangleShader.getUniform("Size").set(w, h);
        gradientRectangleShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        gradientRectangleShader.getUniform("Smoothness").set(var11);
        gradientRectangleShader.getUniform("TopLeftColor").set(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
        gradientRectangleShader.getUniform("BottomLeftColor").set(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, color2.getAlpha() / 255.0F);
        gradientRectangleShader.getUniform("BottomRightColor").set(color22.getRed() / 255.0F, color22.getGreen() / 255.0F, color22.getBlue() / 255.0F, color22.getAlpha() / 255.0F);
        gradientRectangleShader.getUniform("TopRightColor").set(color3.getRed() / 255.0F, color3.getGreen() / 255.0F, color3.getBlue() / 255.0F, color3.getAlpha() / 255.0F);
        enableBlend();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float x2 = x - var12 / 2.0F;
        float y2 = y - var13 / 2.0F;
        float var16 = w + var12;
        float var17 = h + var13;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2, y2 + var17, 0.0F).color(color2.toArgb());
        buffer.vertex(matrix, x2 + var16, y2 + var17, 0.0F).color(color22.toArgb());
        buffer.vertex(matrix, x2 + var16, y2, 0.0F).color(color3.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void addQuad(MatrixStack matrices, float x, float y, float width, float height, GuiColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        enableBlend();
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x, y + height, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x + width, y + height, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x + width, y, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void drawRoundedBorder(MatrixStack matrices, float x, float y, float w, float h, float thickness, GuiBorderRadius borderRadius, GuiColor color) {
        if (!isShaderReady(borderShader)) {
            us.movy.moondlc.RenderFallback.drawRoundedBorder(matrices.peek().getPositionMatrix(), x, y, w, h, thickness, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), color.toArgb());
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.8F;
        float var10 = 1.0F;
        borderShader.getShaderProgram();
        borderShader.getUniform("Size").set(w, h);
        borderShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        borderShader.getUniform("Smoothness").set(var9, var10);
        borderShader.getUniform("Thickness").set(thickness);
        enableBlend();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float x2 = x - var11 / 2.0F;
        float y2 = y - var12 / 2.0F;
        float var15 = w + var11;
        float var16 = h + var12;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2, y2 + var16, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var15, y2 + var16, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var15, y2, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void addQuad(MatrixStack matrices, float x, float y, float w, float h, float var5, GuiBorderRadius borderRadius, GuiColor color) {
        if (!isShaderReady(blurShader)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrices.peek().getPositionMatrix(), x, y, w, h, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), color.toArgb());
            return;
        }
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        SimpleFramebuffer supplier2 = (SimpleFramebuffer)supplier.get();
        if (supplier2.textureWidth != framebuffer.textureWidth || supplier2.textureHeight != framebuffer.textureHeight) {
            supplier2.resize(framebuffer.textureWidth, framebuffer.textureHeight);
        }

        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        supplier2.beginWrite(false);
        boolean var11 = GL11.glIsEnabled(3089);
        boolean var12 = GL11.glIsEnabled(2960);
        if (var11) {
            GL11.glDisable(3089);
        }

        if (var12) {
            GL11.glDisable(2960);
        }

        framebuffer.draw(supplier2.textureWidth, supplier2.textureHeight);
        if (var11) {
            GL11.glEnable(3089);
        }

        if (var12) {
            GL11.glEnable(2960);
        }

        framebuffer.beginWrite(true);
        RenderSystem.setShaderTexture(0, supplier2.getColorAttachment());
        blurShader.getShaderProgram();
        blurShader.getUniform("Size").set(w, h);
        blurShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        blurShader.getUniform("Smoothness").set(1.0F);
        blurShader.getUniform("BlurRadius").set(var5);
        int scaledWidth = mc.getWindow().getScaledWidth();
        int scaledHeight = mc.getWindow().getScaledHeight();
        float u = x / scaledWidth;
        float v = (scaledHeight - y - h) / scaledHeight;
        float var17 = w / scaledWidth;
        float var18 = h / scaledHeight;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(u, v + var18).color(color.toArgb());
        buffer.vertex(matrix, x, y + h, 0.0F).texture(u, v).color(color.toArgb());
        buffer.vertex(matrix, x + w, y + h, 0.0F).texture(u + var17, v).color(color.toArgb());
        buffer.vertex(matrix, x + w, y, 0.0F).texture(u + var17, v + var18).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        matrices.pop();
    }

    public static void id_2659() {
        rectangleShader = new GuiShader(GuiClient.id("rectangle/data"), VertexFormats.POSITION_COLOR);
        squircleShader = new GuiShader(GuiClient.id("squircle/data"), VertexFormats.POSITION_COLOR);
        squircleTextureShader = new GuiShader(GuiClient.id("squircle_texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
        textureShader = new GuiShader(GuiClient.id("texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
        borderShader = new GuiShader(GuiClient.id("border/data"), VertexFormats.POSITION_COLOR);
        cornerShader = new GuiShader(GuiClient.id("corner/data"), VertexFormats.POSITION_COLOR);
        loadingShader = new GuiShader(GuiClient.id("loading/data"), VertexFormats.POSITION_COLOR);
        gradientRectangleShader = new GuiShader(GuiClient.id("gradient_rectangle/data"), VertexFormats.POSITION_COLOR);
        blurShader = new GuiShader(GuiClient.id("blur/data"), VertexFormats.POSITION_COLOR);
        metanoiseShader = new GuiShader(GuiClient.id("metanoise/data"), VertexFormats.POSITION_COLOR);
    }

    public static void addQuad(MatrixStack matrices, Identifier id, float var2, float var3, float var4, GuiBorderRadius borderRadius, GuiColor color) {
        addQuad(matrices, id, var2, var3, var4, var4, borderRadius, color, 0.125F, 0.125F, 0.25F, 0.25F);
    }

    public static void enableSmoothFiltering(Identifier id) {
        if (id != null) {
            try {
                AbstractTexture texture = MinecraftClient.getInstance().getTextureManager().getTexture(id);
                if (texture != null) {
                    texture.setFilter(true, true);
                    int glId = texture.getGlId();
                    if (glId > 0 && newKeySet.add(id)) {
                        GL11.glBindTexture(3553, glId);
                        GL11.glTexParameteri(3553, 33085, 8);
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, 9987);
                        GL11.glTexParameteri(3553, 10240, 9729);
                        GL11.glTexParameteri(3553, 10242, 33071);
                        GL11.glTexParameteri(3553, 10243, 33071);
                    }
                }
            } catch (Exception exception) {
            }
        }
    }

    public static void id_6289(MatrixStack ms, float x, float y, float w, float h, int radius) {
        GuiBlurRenderer.id_5776(
            ms,
            x,
            y,
            w,
            h,
            radius,
            GuiGradientColors.createGuiGradientColors(
                GuiClient.getInstance().getThemeManager().getGuiTheme().Cls_140(),
                GuiClient.getInstance().getThemeManager().getGuiTheme().Cls_140(),
                GuiClient.getInstance().getThemeManager().getGuiTheme().id_1648(),
                GuiClient.getInstance().getThemeManager().getGuiTheme().id_1648()
            )
        );
    }

    public static void drawGuiIcon(MatrixStack matrices, GuiIcon guiIcon, float x, float y, float var4, float var5, GuiColor color) {
        addQuad(matrices, guiIcon.getIconsCategoryTexture(), x, y, var4, var5, 0.0F, 1.0F, 0.0F, 1.0F, color);
    }

    public static void id_6291() {
        guiFramebuffer.setClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        guiFramebuffer.setup();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        mc.getFramebuffer().beginRead();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, mc.getFramebuffer().getColorAttachment());
        id_6292(0.0F, 0.0F, WINDOW.getScaledWidth(), WINDOW.getScaledHeight(), true);
        mc.getFramebuffer().endRead();
        RenderSystem.disableBlend();
        mc.getFramebuffer().beginWrite(true);
        guiFramebuffer.stop();
    }

    public static void drawVec2f(MatrixStack matrices, Vec2f vec2f, Vec2f vec2f2, GuiColor color) {
        matrices.push();

        try {
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.lineWidth(1.0F);
            enableBlend();
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, vec2f.x, vec2f.y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, vec2f2.x, vec2f2.y, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            matrices.pop();
        }
    }

    private static void id_6292(float var0, float var1, float scaledWidth, float scaledHeight, boolean var4) {
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        float v2 = var4 ? 0.0F : 1.0F;
        float v = var4 ? 1.0F : 0.0F;
        buffer.vertex(var0, var1, 0.0F).texture(0.0F, v).color(-1);
        buffer.vertex(var0, var1 + scaledHeight, 0.0F).texture(0.0F, v2).color(-1);
        buffer.vertex(var0 + scaledWidth, var1 + scaledHeight, 0.0F).texture(1.0F, v2).color(-1);
        buffer.vertex(var0 + scaledWidth, var1, 0.0F).texture(1.0F, v).color(-1);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    public static void drawRoundedRect(MatrixStack matrices, float x2, float y2, float width, float height, float var5, GuiBorderRadius borderRadius, GuiColor color) {
        if (squircleShader != null && squircleShader.programToLoad != null) {
            matrices.push();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float var9 = 0.8F;
            squircleShader.getShaderProgram();
            squircleShader.getUniform("Size").set(width, height);
            squircleShader.getUniform("Radius")
                .set(
                    borderRadius.topLeftRadius() * var5 / 2.0F,
                    borderRadius.bottomLeftRadius() * var5 / 2.0F,
                    borderRadius.topRightRadius() * var5 / 2.0F,
                    borderRadius.bottomRightRadius() * var5 / 2.0F
                );
            squircleShader.getUniform("Smoothness").set(var9);
            squircleShader.getUniform("CornerSmoothness").set(var5);
            enableBlend();
            float var10 = -var9 / 2.0F + var9 * 2.0F;
            float var11 = var9 / 2.0F + var9;
            float x = x2 - var10 / 2.0F;
            float y = y2 - var11 / 2.0F;
            float var14 = width + var10;
            float var15 = height + var11;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x, y + var15, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x + var14, y + var15, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x + var14, y, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        } else {
            drawRoundedRect(matrices, x2, y2, width, height, borderRadius, color);
        }
    }

    public static void addQuad(MatrixStack matrices, float var1, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius, GuiColor color, float var8) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var10 = 0.8F;
        float var11 = 1.0F;
        cornerShader.getShaderProgram();
        cornerShader.getUniform("Size").set(var3, var4);
        cornerShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        cornerShader.getUniform("Smoothness").set(var10, var11);
        cornerShader.getUniform("Thickness").set(var5);
        cornerShader.getUniform("CornerIndex").set(var8);
        enableBlend();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float x = var1 - var12 / 2.0F;
        float y = var2 - var13 / 2.0F;
        float var16 = var3 + var12;
        float var17 = var4 + var13;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x, y + var17, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x + var16, y + var17, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x + var16, y, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void drawGuiGradientColors(MatrixStack matrices, Identifier id, float x, float y, float var4, float var5, GuiGradientColors guiGradientColors) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, id);
        enableSmoothFiltering(id);
        enableBlend();
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(guiGradientColors.getColor().toArgb());
        buffer.vertex(matrix, x, y + var5, 0.0F).texture(0.0F, 1.0F).color(guiGradientColors.getColor2().toArgb());
        buffer.vertex(matrix, x + var4, y + var5, 0.0F).texture(1.0F, 1.0F).color(guiGradientColors.getColor4().toArgb());
        buffer.vertex(matrix, x + var4, y, 0.0F).texture(1.0F, 0.0F).color(guiGradientColors.getColor3().toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }

    public static void id_5822(MatrixStack matrices, float var1, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius, GuiColor color) {
    }

    public static void addQuad(MatrixStack matrices, BufferBuilder buffer, double x, double y, double z, double var8, double var10, GuiColor color) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, (float)x, (float)(y + var10), (float)z).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + var8), (float)(y + var10), (float)z).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + var8), (float)y, (float)z).texture(1.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)x, (float)y, (float)z).texture(0.0F, 0.0F).color(color.toArgb());
    }

    public static void addQuad(
        MatrixStack matrices, Identifier id, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius, GuiColor color, float u, float v, float u2, float v2
    ) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var13 = 0.8F;
        textureShader.getShaderProgram();
        RenderSystem.setShaderTexture(0, id);
        textureShader.getUniform("Size").set(var4, var5);
        textureShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        textureShader.getUniform("Smoothness").set(var13);
        enableBlend();
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float x = var2 - var14 / 2.0F;
        float y = var3 - var15 / 2.0F;
        float var18 = var4 + var14;
        float var19 = var5 + var15;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(u, v).color(color.toArgb());
        buffer.vertex(matrix, x, y + var19, 0.0F).texture(u, v2).color(color.toArgb());
        buffer.vertex(matrix, x + var18, y + var19, 0.0F).texture(u2, v2).color(color.toArgb());
        buffer.vertex(matrix, x + var18, y, 0.0F).texture(u2, v).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }

    public static void addQuad(MatrixStack matrices, float x, float y, float w, float h, GuiBorderRadius borderRadius, GuiGradientColors guiGradientColors) {
        addQuad(matrices, x, y, w, h, borderRadius, guiGradientColors.getColor(), guiGradientColors.getColor2(), guiGradientColors.getColor4(), guiGradientColors.getColor3());
    }

    public static void drawVec2f(MatrixStack matrices, Vec2f vec2f, Vec2f vec2f2, Vec2f vec2f3, Vec2f vec2f4, GuiColor color, int var6) {
        matrices.push();

        try {
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.lineWidth(1.0F);
            enableBlend();
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

            for (int i = 0; i <= var6; i++) {
                float t = (float)i / var6;
                float x = (float)us.m0vy.moondlc.m0vyguard.GuiMathUtil.cubicBezier(t, vec2f.x, vec2f2.x, vec2f3.x, vec2f4.x);
                float y = (float)us.m0vy.moondlc.m0vyguard.GuiMathUtil.cubicBezier(t, vec2f.y, vec2f2.y, vec2f3.y, vec2f4.y);
                buffer.vertex(positionMatrix, x, y, 0.0F).color(color.toArgb());
            }

            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            matrices.pop();
        }
    }

    public static void addQuad(MatrixStack matrices, float var1, float var2, float var3, float var4, float var5, float var6, GuiColor color, GuiBorderRadius borderRadius) {
        var1 -= 0.3F;
        var2 -= 0.3F;
        var3 += 0.6F;
        var4 += 0.6F;
        addQuad(matrices, var1, var2, var6, var6, var5, borderRadius, color, 0.0F);
        addQuad(matrices, var1 + var3 - var6, var2, var6, var6, var5, borderRadius, color, 1.0F);
        addQuad(matrices, var1, var2 + var4 - var6, var6, var6, var5, borderRadius, color, 2.0F);
        addQuad(matrices, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, borderRadius, color, 3.0F);
    }

    public static void addQuad(MatrixStack matrices, Identifier id, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius) {
        addQuad(matrices, id, var2, var3, var4, var5, borderRadius, GuiColor.COLOR);
    }

    public static void enableBlend() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
    }

    public static void id_6304(MatrixStack matrices, float var1, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius, GuiColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        rectangleShader.getShaderProgram();
        rectangleShader.getUniform("Size").set(var3, var4);
        rectangleShader.getUniform("Radius")
            .set(borderRadius.topLeftRadius() * 3.0F, borderRadius.bottomLeftRadius() * 3.0F, borderRadius.topRightRadius() * 3.0F, borderRadius.bottomRightRadius() * 3.0F);
        rectangleShader.getUniform("Smoothness").set(var5);
        enableBlend();
        float var9 = -var5 / 2.0F + var5 * 2.0F;
        float var10 = var5 / 2.0F + var5;
        float x = var1 - var9 / 2.0F;
        float y = var2 - var10 / 2.0F;
        float var13 = var3 + var9;
        float var14 = var4 + var10;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x, y + var14, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x + var13, y + var14, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x + var13, y, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, GuiBorderRadius borderRadius, GuiColor color) {
        if (rectangleShader != null && rectangleShader.programToLoad != null) {
            matrices.push();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float var8 = 0.8F;
            rectangleShader.getShaderProgram();
            rectangleShader.getUniform("Size").set(width, height);
            rectangleShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
            rectangleShader.getUniform("Smoothness").set(var8);
            enableBlend();
            float var9 = -var8 / 2.0F + var8 * 2.0F;
            float var10 = var8 / 2.0F + var8;
            float x2 = x - var9 / 2.0F;
            float y2 = y - var10 / 2.0F;
            float var13 = width + var9;
            float var14 = height + var10;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x2, y2, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2, y2 + var14, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2 + var13, y2 + var14, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2 + var13, y2, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        } else {
            addQuad(matrices, x, y, width, height, color);
        }
    }

    private static int jv$q6znfx0tv549tm(Object[] objects, int var1) {
        int var2 = var1 ^ -659851631;

        for (int i = 0; i < objects.length; i++) {
            Object object = objects[i];
            if (object != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(object), 5) + i * 1315423911;
            }
        }

        return var2;
    }

    private static Object jv$c9oyhym94(String text, Object[] objects, int var2) throws Throwable {
        String text2 = jv$ct629dbse(text, var2);
        if ((jv$q6znfx0tv549tm(objects, var2) ^ text2.length()) == 972789295) {
            jv$dfu8kg1wv(text2, objects, var2);
        }

        String[] parts = text2.split("\u001d", -1);
        int var9 = Integer.parseInt(parts[0]);
        Class type = Class.forName(parts[1].replace('/', '.'));
        MethodType methodType = MethodType.fromMethodDescriptorString(parts[3], type.getClassLoader());
        Lookup lookup = MethodHandles.lookup();
        MethodHandle virtual;
        if (var9 == 0) {
            virtual = lookup.findStatic(type, parts[2], methodType);
        } else {
            virtual = lookup.findVirtual(type, parts[2], methodType);
        }

        return virtual.invokeWithArguments(objects);
    }

    private static String jv$ct629dbse(String text, int var1) {
        char[] charArray = text.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char)(charArray[i] ^ (var1 * 131 ^ i * 17 ^ 581850699) & 65535);
        }

        return new String(charArray);
    }

    private static Object jv$dfu8kg1wv(String text, Object[] objects, int var2) {
        jv$e0qbw5hhh = jv$q6znfx0tv549tm(objects, var2) ^ text.length();
        return (jv$e0qbw5hhh & 3) == 4 ? text.substring(0, 0) : null;
    }

    public static void id_6305(MatrixStack matrices, float var1, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius, GuiColor color, boolean var8, boolean var9) {
    }

    public static void addQuad(MatrixStack matrices, Identifier id, double x, double y, double z, double var8, double var10, GuiColor color) {
        RenderSystem.setShaderTexture(0, id);
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, (float)x, (float)(y + var10), (float)z).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + var8), (float)(y + var10), (float)z).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + var8), (float)y, (float)z).texture(1.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)x, (float)y, (float)z).texture(0.0F, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    public static void addQuad(
        MatrixStack matrices, Identifier id, float x, float y, float var4, float var5, float u, float u2, float v, float v2, GuiColor color
    ) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        matrices.push();
        int argb = color.toArgb();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float x2 = x + var4;
        float y2 = y + var5;
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, id);
        enableSmoothFiltering(id);
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(u, v).color(argb);
        buffer.vertex(matrix, x, y2, 0.0F).texture(u, v2).color(argb);
        buffer.vertex(matrix, x2, y2, 0.0F).texture(u2, v2).color(argb);
        buffer.vertex(matrix, x2, y, 0.0F).texture(u2, v).color(argb);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
        RenderSystem.disableBlend();
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, float var5, float topLeftRadius, GuiColor color, GuiColor color2) {
        if (metanoiseShader != null && metanoiseShader.programToLoad != null) {
            matrices.push();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            metanoiseShader.getShaderProgram();
            metanoiseShader.getUniform("Size").set(width, height);
            metanoiseShader.getUniform("Time").set(var5);
            metanoiseShader.getUniform("BgColor").set(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
            metanoiseShader.getUniform("OutlineColor").set(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, color2.getAlpha() / 255.0F);
            metanoiseShader.getUniform("Radius").set(topLeftRadius, topLeftRadius, topLeftRadius, topLeftRadius);
            metanoiseShader.getUniform("Smoothness").set(0.8F);
            enableBlend();
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).color(255, 255, 255, 255);
            buffer.vertex(matrix, x, y + height, 0.0F).color(255, 255, 255, 255);
            buffer.vertex(matrix, x + width, y + height, 0.0F).color(255, 255, 255, 255);
            buffer.vertex(matrix, x + width, y, 0.0F).color(255, 255, 255, 255);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        } else {
            drawRoundedRect(matrices, x, y, width, height, GuiBorderRadius.all(topLeftRadius), color);
        }
    }

    public static void disableBlend() {
        Object[] objects = new Object[0];
        jv$q6znfx0tv549tm(objects, -854239708);
        try {
            jv$c9oyhym94(
                "\ueae4\uead8\uea95\uea88\ueafd\ueaae\ueadf\ueacc\uea36\uea2c\uea10\uea08\uea37\uea6b\uea56\uea4a\uebbe\ueb90\uebd5\uebf3\uebaf\uebc2\uebdb\ueb20\ueb38\ueb18\ueb03\ueb6c\ueb27\ueb6b\ueb4f\ue8b5\ue890\ue880\ue8e4\ue8d4\ue8c9\ue8d2\ue826\ue826\ue811\ue870\ue87a\ue866\ue84b\ue848\ue9b8\ue9a7\ue981\ue9d7\ue9ea\ue9d2\ue9ce\ue935\ue95f\ue95b\ue945\ue94b\ue913\ue95a\ue91d\ueee9\ueea8\ueec2\ueef7\ueee3\uee84",
                objects,
                364781749
            );
        } catch (Throwable ignored) {
        }
    }

    public static void Cls_517(MatrixStack matrices, float x2, float y2, float width, float height, float var5, GuiBorderRadius borderRadius, GuiColor color) {
        if (loadingShader != null && loadingShader.programToLoad != null) {
            matrices.push();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float var9 = 0.8F;
            loadingShader.getShaderProgram();
            loadingShader.getUniform("Size").set(width, height);
            loadingShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
            loadingShader.getUniform("Smoothness").set(var9);
            loadingShader.getUniform("Progress").set(var5);
            loadingShader.getUniform("StripeWidth").set(0.0F);
            loadingShader.getUniform("Fade").set(0.5F);
            enableBlend();
            float var10 = -var9 / 2.0F + var9 * 2.0F;
            float var11 = var9 / 2.0F + var9;
            float x = x2 - var10 / 2.0F;
            float y = y2 - var11 / 2.0F;
            float var14 = width + var10;
            float var15 = height + var11;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x, y + var15, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x + var14, y + var15, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x + var14, y, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        } else {
            drawRoundedRect(matrices, x2, y2, width, height, borderRadius, color);
        }
    }

    public static void addQuad(MatrixStack matrices, Identifier id, float x, float y, float width4, float width42, GuiColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, id);
        enableSmoothFiltering(id);
        enableBlend();
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x, y + width42, 0.0F).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x + width4, y + width42, 0.0F).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x + width4, y, 0.0F).texture(1.0F, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }

    public static void addQuad(MatrixStack matrices, Identifier id, float var2, float var3, float var4, float var5, GuiBorderRadius borderRadius, GuiColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.8F;
        textureShader.getShaderProgram();
        RenderSystem.setShaderTexture(0, id);
        enableSmoothFiltering(id);
        textureShader.getUniform("Size").set(var4, var5);
        textureShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        textureShader.getUniform("Smoothness").set(var9);
        enableBlend();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float x = var2 - var10 / 2.0F;
        float y = var3 - var11 / 2.0F;
        float var14 = var4 + var10;
        float var15 = var5 + var11;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x, y + var15, 0.0F).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x + var14, y + var15, 0.0F).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x + var14, y, 0.0F).texture(1.0F, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }
}
