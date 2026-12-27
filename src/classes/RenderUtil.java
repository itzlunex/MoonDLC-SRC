package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Set;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import us.movy.moondlc.Moondlc;

public final class RenderUtil implements ClientAccess, WindowAccess {
    public static final float id_0059 = 0.5F;
    public static FrameLimiter frameLimiter;
    public static ShaderProgramHandle rectangleShader;
    private static ShaderProgramHandle squircleShader;
    private static ShaderProgramHandle textureShader;
    private static ShaderProgramHandle squircleTextureShader;
    private static ShaderProgramHandle borderShader;
    private static ShaderProgramHandle loadingShader;
    private static ShaderProgramHandle liquidglassShader;
    private static ShaderProgramHandle gradientRectangleShader;
    public static LoadingShader flameShader;
    public static AmbientSkyShader skyNebulaShader;
    public static AmbientSkyShader skyCausticShader;
    public static KawaseBlurRenderer kawaseBlurRenderer;
    public static FogBlurRenderer fogBlurRenderer;
    private static ScaledFramebuffer scaledFramebuffer;
    private static Set smoothedTextures = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static volatile int jv$az4l22a6vy2k;

    private RenderUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static boolean isShaderReady(ShaderProgramHandle s) {
        return s != null && s.getUniform("Size") != null;
    }

    public static void drawShadow(MatrixStack matrices, float x, float y, float width, float height, float softness, float spread, BorderRadius borderRadius, ClientColor color) {
        if (!isShaderReady(squircleTextureShader)) {
            int shadowAlpha = Math.max(12, Math.min(48, (int)(color.getAlpha() * 0.25F)));
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrices.peek().getPositionMatrix(), x, y, width, height, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), shadowAlpha << 24);
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var10 = 0.03F;
        softness /= 22.5F;
        if (!(softness <= 0.0F)) {
            kawaseBlurRenderer.id_0989(2.0F);
            squircleTextureShader.use();
            RenderSystem.setShaderTexture(0, KawaseBlurRenderer.getColorAttachment());
            squircleTextureShader.getUniform("Size").set(width, height);
            squircleTextureShader.getUniform("Radius")
                .set(
                    borderRadius.topLeftRadius() * spread / 2.0F,
                    borderRadius.bottomLeftRadius() * spread / 2.0F,
                    borderRadius.topRightRadius() * spread / 2.0F,
                    borderRadius.bottomRightRadius() * spread / 2.0F
                );
            squircleTextureShader.getUniform("Smoothness").set(0.1F);
            squircleTextureShader.getUniform("CornerSmoothness").set(spread);
            enableBlend();
            float var11 = -var10 / 2.0F + var10 * 2.0F;
            float var12 = var10 / 2.0F + var10;
            float x2 = x - var11 / 2.0F;
            float y2 = y - var12 / 2.0F;
            float var15 = width + var11;
            float var16 = height + var12;
            int scaledWidth = mc.getWindow().getScaledWidth();
            int scaledHeight = mc.getWindow().getScaledHeight();
            float u = x2 / scaledWidth;
            float v = (scaledHeight - y2 - var16) / scaledHeight;
            float var21 = var15 / scaledWidth;
            float var22 = var16 / scaledHeight;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x2, y2, 0.0F).texture(u, v + var22).color(color.toArgb());
            buffer.vertex(matrix, x2, y2 + var16, 0.0F).texture(u, v).color(color.toArgb());
            buffer.vertex(matrix, x2 + var15, y2 + var16, 0.0F).texture(u + var21, v).color(color.toArgb());
            buffer.vertex(matrix, x2 + var15, y2, 0.0F).texture(u + var21, v + var22).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            RenderSystem.setShaderTexture(0, 0);
            matrices.pop();
        }
    }

    public static void drawTexture(
        MatrixStack matrices, Identifier texture, float x, float y, float width, float height, float u1, float u2, float v1, float v2, ClientColor color
    ) {
        if (VertexBuffer.getInstance() instanceof GradientBufferStub gradientBufferStub) {
            BufferBuilder buffer = gradientBufferStub.getBuffer();
            Matrix4f matrix = gradientBufferStub.createMatrices().peek().getPositionMatrix();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, texture);
            enableSmoothFiltering(texture);
            int argb = color.toArgb();
            float x2 = x + width;
            float y2 = y + height;
            buffer.vertex(matrix, x, y, 0.0F).texture(u1, v1).color(argb);
            buffer.vertex(matrix, x, y2, 0.0F).texture(u1, v2).color(argb);
            buffer.vertex(matrix, x2, y2, 0.0F).texture(u2, v2).color(argb);
            buffer.vertex(matrix, x2, y, 0.0F).texture(u2, v1).color(argb);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            matrices.push();
            int argb = color.toArgb();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float x2 = x + width;
            float y2 = y + height;
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, texture);
            enableSmoothFiltering(texture);
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).texture(u1, v1).color(argb);
            buffer.vertex(matrix, x, y2, 0.0F).texture(u1, v2).color(argb);
            buffer.vertex(matrix, x2, y2, 0.0F).texture(u2, v2).color(argb);
            buffer.vertex(matrix, x2, y, 0.0F).texture(u2, v1).color(argb);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            RenderSystem.setShaderTexture(0, 0);
            matrices.pop();
            RenderSystem.disableBlend();
        }
    }

    public static void drawRect(MatrixStack matrices, float x, float y, float width, float height, ClientColor color) {
        if (VertexBuffer.getInstance() instanceof ShapeBuffer shapeBuffer) {
            BufferBuilder buffer = shapeBuffer.getBuffer();
            Matrix4f matrix = shapeBuffer.getMatrices().peek().getPositionMatrix();
            buffer.vertex(matrix, x, y + height, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x + width, y + height, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x + width, y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
        } else {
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
    }

    public static void drawEntityHead(MatrixStack matrices, LivingEntity entity, float x, float y, float size, BorderRadius borderRadius, ClientColor color) {
        EntityRenderer renderer = mc.getEntityRenderDispatcher().getRenderer(entity);
        if (renderer instanceof LivingEntityRenderer livingEntityRenderer) {
            LivingEntityRenderer renderer2 = (LivingEntityRenderer)renderer;
            LivingEntityRenderState renderState = (LivingEntityRenderState)renderer2.createRenderState();
            Identifier texture = renderer2.getTexture(renderState);
            drawSkinFace(matrices, texture, x, y, size, borderRadius, color);
            drawSkinHat(matrices, texture, x, y, size, borderRadius, color);
        }
    }

    public static void id_1967() {
        if (scaledFramebuffer == null) {
            return;
        }
        scaledFramebuffer.setClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        scaledFramebuffer.setup();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        mc.getFramebuffer().beginRead();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, mc.getFramebuffer().getColorAttachment());
        id_1968(0.0F, 0.0F, WINDOW.getScaledWidth(), WINDOW.getScaledHeight(), true);
        mc.getFramebuffer().endRead();
        RenderSystem.disableBlend();
        mc.getFramebuffer().beginWrite(true);
        scaledFramebuffer.stop();
    }

    public static void drawRoundedTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, BorderRadius borderRadius, ClientColor color) {
        if (!isShaderReady(textureShader)) {
            drawTexture(matrices, texture, x, y, width, height, color);
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.5F;
        textureShader.use();
        RenderSystem.setShaderTexture(0, texture);
        enableSmoothFiltering(texture);
        textureShader.getUniform("Size").set(width, height);
        textureShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        textureShader.getUniform("Smoothness").set(var9);
        enableBlend();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float x2 = x - var10 / 2.0F;
        float y2 = y - var11 / 2.0F;
        float var14 = width + var10;
        float var15 = height + var11;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).texture(0.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2, y2 + var15, 0.0F).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var14, y2 + var15, 0.0F).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var14, y2, 0.0F).texture(1.0F, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }

    public static void drawBlurredTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, float softness, BorderRadius borderRadius, ClientColor color) {
        if (!isShaderReady(squircleTextureShader)) {
            drawTexture(matrices, texture, x, y, width, height, color);
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var10 = 0.5F;
        squircleTextureShader.use();
        RenderSystem.setShaderTexture(0, texture);
        enableSmoothFiltering(texture);
        squircleTextureShader.getUniform("Size").set(width, height);
        squircleTextureShader.getUniform("Radius")
            .set(
                borderRadius.topLeftRadius() * softness / 2.0F,
                borderRadius.bottomLeftRadius() * softness / 2.0F,
                borderRadius.topRightRadius() * softness / 2.0F,
                borderRadius.bottomRightRadius() * softness / 2.0F
            );
        squircleTextureShader.getUniform("Smoothness").set(var10);
        squircleTextureShader.getUniform("CornerSmoothness").set(softness);
        enableBlend();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float x2 = x - var11 / 2.0F;
        float y2 = y - var12 / 2.0F;
        float var15 = width + var11;
        float var16 = height + var12;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).texture(0.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2, y2 + var16, 0.0F).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var15, y2 + var16, 0.0F).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var15, y2, 0.0F).texture(1.0F, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, BorderRadius borderRadius, ClientColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var8 = 0.5F;
        if (VertexBuffer.getInstance() instanceof RoundedRectBuffer roundedRectBuffer) {
            roundedRectBuffer.id_1972(matrix, x, y, width, height, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius(), color.toArgb());
            matrices.pop();
        } else {
            if (!isShaderReady(rectangleShader)) {
                us.movy.moondlc.RenderFallback.fillRoundedRect(matrix, x, y, width, height, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), color.toArgb());
                matrices.pop();
                return;
            }
            rectangleShader.use();
            rectangleShader.getUniform("Size").set(width, height);
            rectangleShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
            rectangleShader.getUniform("Smoothness").set(var8);
            enableBlend();
            float var17 = -var8 / 2.0F + var8 * 2.0F;
            float var11 = var8 / 2.0F + var8;
            float x2 = x - var17 / 2.0F;
            float y2 = y - var11 / 2.0F;
            float var14 = width + var17;
            float var15 = height + var11;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x2, y2, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2, y2 + var15, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2 + var14, y2 + var15, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2 + var14, y2, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        }
    }

    public static void drawRoundedBorder(MatrixStack matrices, float x, float y, float width, float height, float thickness, BorderRadius borderRadius, ClientColor color) {
        if (!isShaderReady(borderShader)) {
            us.movy.moondlc.RenderFallback.drawRoundedBorder(matrices.peek().getPositionMatrix(), x, y, width, height, thickness, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), color.toArgb());
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.5F;
        float var10 = 1.0F;
        borderShader.use();
        borderShader.getUniform("Size").set(width, height);
        borderShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        borderShader.getUniform("Smoothness").set(var9, var10);
        borderShader.getUniform("Thickness").set(thickness);
        enableBlend();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float x2 = x - var11 / 2.0F;
        float y2 = y - var12 / 2.0F;
        float var15 = width + var11;
        float var16 = height + var12;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2, y2 + var16, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var15, y2 + var16, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, x2 + var15, y2, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void drawGradientRoundedRect(MatrixStack matrices, float x, float y, float width, float height, BorderRadius borderRadius, GradientColors colors) {
        drawGradientRoundedRect(matrices, x, y, width, height, borderRadius, colors.getColor(), colors.getColor2(), colors.getColor4(), colors.getColor3());
    }

    public static void drawLine(MatrixStack matrices, Vec2f start, Vec2f end, ClientColor color) {
        matrices.push();

        try {
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.lineWidth(1.0F);
            enableBlend();
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, start.x, start.y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, end.x, end.y, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            matrices.pop();
        }
    }

    public static void drawGradientRoundedRect(MatrixStack matrices, float x, float y, float width, float height, BorderRadius borderRadius, ClientColor topLeftColor, ClientColor bottomLeftColor, ClientColor topRightColor, ClientColor bottomRightColor) {
        if (!isShaderReady(gradientRectangleShader)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrices.peek().getPositionMatrix(), x, y, width, height, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), topLeftColor.toArgb(), bottomLeftColor.toArgb(), topRightColor.toArgb(), bottomRightColor.toArgb());
            return;
        }
        ensureShadersLoaded();
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var11 = 0.5F;
        gradientRectangleShader.use();
        gradientRectangleShader.getUniform("Size").set(width, height);
        gradientRectangleShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        gradientRectangleShader.getUniform("Smoothness").set(var11);
        gradientRectangleShader.getUniform("TopLeftColor").set(topLeftColor.getRed() / 255.0F, topLeftColor.getGreen() / 255.0F, topLeftColor.getBlue() / 255.0F, topLeftColor.getAlpha() / 255.0F);
        gradientRectangleShader.getUniform("BottomLeftColor").set(bottomLeftColor.getRed() / 255.0F, bottomLeftColor.getGreen() / 255.0F, bottomLeftColor.getBlue() / 255.0F, bottomLeftColor.getAlpha() / 255.0F);
        gradientRectangleShader.getUniform("BottomRightColor").set(topRightColor.getRed() / 255.0F, topRightColor.getGreen() / 255.0F, topRightColor.getBlue() / 255.0F, topRightColor.getAlpha() / 255.0F);
        gradientRectangleShader.getUniform("TopRightColor").set(bottomRightColor.getRed() / 255.0F, bottomRightColor.getGreen() / 255.0F, bottomRightColor.getBlue() / 255.0F, bottomRightColor.getAlpha() / 255.0F);
        enableBlend();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float x2 = x - var12 / 2.0F;
        float y2 = y - var13 / 2.0F;
        float var16 = width + var12;
        float var17 = height + var13;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).color(topLeftColor.toArgb());
        buffer.vertex(matrix, x2, y2 + var17, 0.0F).color(bottomLeftColor.toArgb());
        buffer.vertex(matrix, x2 + var16, y2 + var17, 0.0F).color(topRightColor.toArgb());
        buffer.vertex(matrix, x2 + var16, y2, 0.0F).color(bottomRightColor.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void drawTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, ClientColor color) {
        if (texture == null) {
            return;
        }
        if (color == null) {
            color = ClientColor.fromArgb(-1);
        }
        if ("moondlc".equals(texture.getNamespace()) && (texture.getPath().startsWith("image/") || texture.getPath().startsWith("textures/")) && mc.getResourceManager().getResource(texture).isEmpty()) {
            return;
        }
        if (VertexBuffer.getInstance() instanceof GradientBufferStub gradientBufferStub) {
            BufferBuilder buffer = gradientBufferStub.getBuffer();
            Matrix4f matrix = gradientBufferStub.createMatrices().peek().getPositionMatrix();
            RenderSystem.setShaderTexture(0, texture);
            enableSmoothFiltering(texture);
            buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x, y + height, 0.0F).texture(0.0F, 1.0F).color(color.toArgb());
            buffer.vertex(matrix, x + width, y + height, 0.0F).texture(1.0F, 1.0F).color(color.toArgb());
            buffer.vertex(matrix, x + width, y, 0.0F).texture(1.0F, 0.0F).color(color.toArgb());
        } else {
            matrices.push();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, texture);
            enableSmoothFiltering(texture);
            enableBlend();
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x, y + height, 0.0F).texture(0.0F, 1.0F).color(color.toArgb());
            buffer.vertex(matrix, x + width, y + height, 0.0F).texture(1.0F, 1.0F).color(color.toArgb());
            buffer.vertex(matrix, x + width, y, 0.0F).texture(1.0F, 0.0F).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            RenderSystem.setShaderTexture(0, 0);
            matrices.pop();
        }
    }

    public static void render(MatrixStack matrices, float x2, float y2, float w, float h, float var5, BorderRadius borderRadius, ClientColor clientColor) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        if (VertexBuffer.getInstance() instanceof GradientBufferStub gradientBufferStub) {
            BufferBuilder buffer = gradientBufferStub.getBuffer();
            float var11 = -var5 / 2.0F + var5 * 2.0F;
            float var12 = var5 / 2.0F + var5;
            float x = x2 - var11 / 2.0F;
            float y = y2 - var12 / 2.0F;
            float var15 = w + var11;
            float var16 = h + var12;
            buffer.vertex(matrix, x, y, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x, y + var16, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x + var15, y + var16, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x + var15, y, 0.0F).color(clientColor.toArgb());
        } else {
            if (!isShaderReady(rectangleShader)) {
                us.movy.moondlc.RenderFallback.fillRoundedRect(matrix, x2, y2, w, h, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), clientColor.toArgb());
                matrices.pop();
                return;
            }
            rectangleShader.use();
            rectangleShader.getUniform("Size").set(w, h);
            rectangleShader.getUniform("Radius")
                .set(borderRadius.topLeftRadius() * 3.0F, borderRadius.bottomLeftRadius() * 3.0F, borderRadius.topRightRadius() * 3.0F, borderRadius.bottomRightRadius() * 3.0F);
            rectangleShader.getUniform("Smoothness").set(var5);
            enableBlend();
            float var18 = -var5 / 2.0F + var5 * 2.0F;
            float var19 = var5 / 2.0F + var5;
            float x = x2 - var18 / 2.0F;
            float y = y2 - var19 / 2.0F;
            float var22 = w + var18;
            float var23 = h + var19;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x, y + var23, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x + var22, y + var23, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x + var22, y, 0.0F).color(clientColor.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        }
    }

    public static void addQuad(MatrixStack matrices, float x, float y, float var3, float h, float var5, BorderRadius borderRadius, ClientColor clientColor) {
        if (!isShaderReady(loadingShader)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrices.peek().getPositionMatrix(), x, y, var3 * Math.max(0.0F, Math.min(1.0F, var5)), h, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), clientColor.toArgb());
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.5F;
        loadingShader.use();
        loadingShader.getUniform("Size").set(var3, h);
        loadingShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        loadingShader.getUniform("Smoothness").set(var9);
        loadingShader.getUniform("Progress").set(var5);
        loadingShader.getUniform("StripeWidth").set(0.0F);
        loadingShader.getUniform("Fade").set(0.5F);
        enableBlend();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float x2 = x - var10 / 2.0F;
        float y2 = y - var11 / 2.0F;
        float var14 = var3 + var10;
        float var15 = h + var11;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).color(clientColor.toArgb());
        buffer.vertex(matrix, x2, y2 + var15, 0.0F).color(clientColor.toArgb());
        buffer.vertex(matrix, x2 + var14, y2 + var15, 0.0F).color(clientColor.toArgb());
        buffer.vertex(matrix, x2 + var14, y2, 0.0F).color(clientColor.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        matrices.pop();
    }

    public static void drawBezierCurve(MatrixStack matrices, Vec2f start, Vec2f control1, Vec2f control2, Vec2f end, ClientColor color, int segments) {
        matrices.push();

        try {
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.lineWidth(1.0F);
            enableBlend();
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

            for (int i = 0; i <= segments; i++) {
                float t = (float)i / segments;
                float x = (float)MathUtil.cubicBezier(t, start.x, control1.x, control2.x, end.x);
                float y = (float)MathUtil.cubicBezier(t, start.y, control1.y, control2.y, end.y);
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

    public static void drawBlurredRect(MatrixStack matrices, float x, float y, float width, float height, float blurRadius, BorderRadius borderRadius, ClientColor color) {
        if (!isShaderReady(textureShader)) {
            int glassAlpha = Math.max(24, Math.min(90, (int)color.getAlpha()));
            int glassColor = (glassAlpha << 24) | 0x161822;
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrices.peek().getPositionMatrix(), x, y, width, height, borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(), glassColor);
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        blurRadius /= 22.5F;
        if (!(blurRadius <= 0.0F)) {
            kawaseBlurRenderer.id_0989(2.0F);
            textureShader.use();
            RenderSystem.setShaderTexture(0, KawaseBlurRenderer.getColorAttachment());
            textureShader.getUniform("Size").set(width, height);
            textureShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
            textureShader.getUniform("Smoothness").set(0.01F);
            enableBlend();
            int scaledWidth = mc.getWindow().getScaledWidth();
            int scaledHeight = mc.getWindow().getScaledHeight();
            float u = x / scaledWidth;
            float v = (scaledHeight - y - height) / scaledHeight;
            float var13 = width / scaledWidth;
            float var14 = height / scaledHeight;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).texture(u, v + var14).color(color.toArgb());
            buffer.vertex(matrix, x, y + height, 0.0F).texture(u, v).color(color.toArgb());
            buffer.vertex(matrix, x + width, y + height, 0.0F).texture(u + var13, v).color(color.toArgb());
            buffer.vertex(matrix, x + width, y, 0.0F).texture(u + var13, v + var14).color(color.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            RenderSystem.setShaderTexture(0, 0);
            matrices.pop();
        }
    }

    public static void drawLiquidGlass(
        MatrixStack matrices,
        float x,
        float y,
        float width,
        float height,
        BorderRadius borderRadius,
        ClientColor clientColor,
        float scale,
        float var8,
        ClientColor clientColor2,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float spread,
        boolean var15
    ) {
        ensureShadersLoaded();
        if (liquidglassShader != null) {
            ShaderProgram use = liquidglassShader.use();
            if (use != null) {
                int colorAttachment = var15 ? (mc.getFramebuffer() != null ? mc.getFramebuffer().getColorAttachment() : 0) : KawaseBlurRenderer.getColorAttachment();
                if (colorAttachment <= 0 && mc.getFramebuffer() != null) {
                    colorAttachment = mc.getFramebuffer().getColorAttachment();
                }

                if (colorAttachment > 0) {
                    Matrix4f matrix = matrices.peek().getPositionMatrix();
                    enableBlend();
                    RenderSystem.disableCull();
                    RenderSystem.setShaderTexture(0, colorAttachment);
                    GlUniform globalAlphaUniform = liquidglassShader.getUniform("GlobalAlpha");
                    if (globalAlphaUniform != null) {
                        globalAlphaUniform.set(scale);
                    }

                    GlUniform sizeUniform = liquidglassShader.getUniform("Size");
                    if (sizeUniform != null) {
                        sizeUniform.set(width, height);
                    }

                    GlUniform radiusUniform = liquidglassShader.getUniform("Radius");
                    if (radiusUniform != null) {
                        radiusUniform.set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
                    }

                    GlUniform smoothnessUniform = liquidglassShader.getUniform("Smoothness");
                    if (smoothnessUniform != null) {
                        smoothnessUniform.set(0.5F);
                    }

                    GlUniform fresnelPowerUniform = liquidglassShader.getUniform("FresnelPower");
                    if (fresnelPowerUniform != null) {
                        fresnelPowerUniform.set(var8);
                    }

                    GlUniform fresnelColorUniform = liquidglassShader.getUniform("FresnelColor");
                    if (fresnelColorUniform != null) {
                        fresnelColorUniform.set(PackedColorUtil.id_1983(clientColor2.toArgb()));
                    }

                    GlUniform fresnelAlphaUniform = liquidglassShader.getUniform("FresnelAlpha");
                    if (fresnelAlphaUniform != null) {
                        fresnelAlphaUniform.set(PackedColorUtil.id_1984(clientColor2.toArgb()));
                    }

                    GlUniform baseAlphaUniform = liquidglassShader.getUniform("BaseAlpha");
                    if (baseAlphaUniform != null) {
                        baseAlphaUniform.set(var10);
                    }

                    GlUniform fresnelInvertUniform = liquidglassShader.getUniform("FresnelInvert");
                    if (fresnelInvertUniform != null) {
                        fresnelInvertUniform.set(var11 ? 1 : 0);
                    }

                    GlUniform fresnelMixUniform = liquidglassShader.getUniform("FresnelMix");
                    if (fresnelMixUniform != null) {
                        fresnelMixUniform.set(var12);
                    }

                    GlUniform distortStrengthUniform = liquidglassShader.getUniform("DistortStrength");
                    if (distortStrengthUniform != null) {
                        distortStrengthUniform.set(var13);
                    }

                    GlUniform cornerSmoothnessUniform = liquidglassShader.getUniform("CornerSmoothness");
                    if (cornerSmoothnessUniform != null) {
                        cornerSmoothnessUniform.set(spread);
                    }

                    int scaledWidth = Math.max(1, WINDOW.getScaledWidth());
                    int scaledHeight = Math.max(1, WINDOW.getScaledHeight());
                    float u = x / scaledWidth;
                    float v = (scaledHeight - y - height) / scaledHeight;
                    float var35 = width / scaledWidth;
                    float var36 = height / scaledHeight;
                    float var37 = Math.min(u, u + var35);
                    float var38 = Math.max(u, u + var35);
                    float var39 = Math.min(v, v + var36);
                    float var40 = Math.max(v, v + var36);
                    GlUniform textureBoundsUniform = liquidglassShader.getUniform("TextureBounds");
                    if (textureBoundsUniform != null) {
                        textureBoundsUniform.set(var37, var38, var39, var40);
                    }

                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                    buffer.vertex(matrix, x, y, 0.0F).texture(u, v + var36).color(clientColor.toArgb());
                    buffer.vertex(matrix, x, y + height, 0.0F).texture(u, v).color(clientColor.toArgb());
                    buffer.vertex(matrix, x + width, y + height, 0.0F).texture(u + var35, v).color(clientColor.toArgb());
                    buffer.vertex(matrix, x + width, y, 0.0F).texture(u + var35, v + var36).color(clientColor.toArgb());
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableCull();
                    disableBlend();
                }
            }
        }
    }

    public static void drawSprite(MatrixStack matrices, MenuSprite sprite, float x, float y, float width, float height, ClientColor color) {
        drawTexture(
            matrices,
            Moondlc.id(sprite.getTexture().getTexture()),
            x,
            y,
            width,
            height,
            sprite.id_1160 / sprite.getTexture().getWidth(),
            (sprite.id_1160 + sprite.getTexture().getStep()) / sprite.getTexture().getWidth(),
            0.0F,
            1.0F,
            color
        );
    }

    public static void drawPlayerHead(MatrixStack matrices, AbstractClientPlayerEntity player, float x, float y, float size, BorderRadius borderRadius, ClientColor color) {
        Identifier texture = player.getSkinTextures().texture();
        drawSkinFace(matrices, texture, x, y, size, borderRadius, color);
        drawSkinHat(matrices, texture, x, y, size, borderRadius, color);
    }

    public static void drawRoundedTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, BorderRadius borderRadius) {
        drawRoundedTexture(matrices, texture, x, y, width, height, borderRadius, ThemeColorSetting.textColor);
    }

    public static void drawSoftRoundedRect(MatrixStack matrices, float x, float y, float c, float d, float spread, BorderRadius borderRadius, ClientColor clientColor) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.5F;
        if (VertexBuffer.getInstance() instanceof GradientRectBuffer gradientRectBuffer) {
            gradientRectBuffer.id_1991(
                matrix,
                x,
                y,
                c,
                d,
                borderRadius.topLeftRadius() * spread / 2.0F,
                borderRadius.bottomLeftRadius() * spread / 2.0F,
                borderRadius.topRightRadius() * spread / 2.0F,
                borderRadius.bottomRightRadius() * spread / 2.0F,
                clientColor.toArgb()
            );
            matrices.pop();
        } else if (!isShaderReady(squircleShader)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(
                matrix, x, y, c, d,
                borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.bottomRightRadius(), borderRadius.topRightRadius(),
                clientColor.toArgb()
            );
            matrices.pop();
        } else {
            squircleShader.use();
            squircleShader.getUniform("Size").set(c, d);
            squircleShader.getUniform("Radius")
                .set(
                    borderRadius.topLeftRadius() * spread / 2.0F,
                    borderRadius.bottomLeftRadius() * spread / 2.0F,
                    borderRadius.topRightRadius() * spread / 2.0F,
                    borderRadius.bottomRightRadius() * spread / 2.0F
                );
            squircleShader.getUniform("Smoothness").set(var9);
            squircleShader.getUniform("CornerSmoothness").set(spread);
            enableBlend();
            float var18 = -var9 / 2.0F + var9 * 2.0F;
            float var12 = var9 / 2.0F + var9;
            float x2 = x - var18 / 2.0F;
            float y2 = y - var12 / 2.0F;
            float var15 = c + var18;
            float var16 = d + var12;
            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x2, y2, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x2, y2 + var16, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x2 + var15, y2 + var16, 0.0F).color(clientColor.toArgb());
            buffer.vertex(matrix, x2 + var15, y2, 0.0F).color(clientColor.toArgb());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            disableBlend();
            matrices.pop();
        }
    }

    public static synchronized void loadShaders() {
        if (rectangleShader == null || gradientRectangleShader == null) {
            rectangleShader = new ShaderProgramHandle(Moondlc.id("rectangle/data"), VertexFormats.POSITION_COLOR);
            squircleShader = new ShaderProgramHandle(Moondlc.id("squircle/data"), VertexFormats.POSITION_COLOR);
            squircleTextureShader = new ShaderProgramHandle(Moondlc.id("squircle_texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            textureShader = new ShaderProgramHandle(Moondlc.id("texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            borderShader = new ShaderProgramHandle(Moondlc.id("border/data"), VertexFormats.POSITION_COLOR);
            loadingShader = new ShaderProgramHandle(Moondlc.id("loading/data"), VertexFormats.POSITION_COLOR);
            liquidglassShader = new ShaderProgramHandle(Moondlc.id("liquidglass/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            gradientRectangleShader = new ShaderProgramHandle(Moondlc.id("gradient_rectangle/data"), VertexFormats.POSITION_COLOR);

            try {
                flameShader = new LoadingShader(Moondlc.id("flame/data"));
            } catch (Exception exception) {
            }

            skyNebulaShader = new AmbientSkyShader(Moondlc.id("sky_nebula/data"));
            skyCausticShader = new AmbientSkyShader(Moondlc.id("sky_caustic/data"));
            kawaseBlurRenderer = new KawaseBlurRenderer();
            kawaseBlurRenderer.id_0990();
            fogBlurRenderer = new FogBlurRenderer();
            fogBlurRenderer.id_1994();
        }
    }

    public static void ensureShadersLoaded() {
        if (rectangleShader == null || gradientRectangleShader == null) {
            loadShaders();
        }
    }

    public static ShaderProgramHandle getSquircleShader() {
        return squircleShader;
    }

    private static void id_1968(float var0, float var1, float scaledWidth, float scaledHeight, boolean var4) {
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        float v2 = var4 ? 0.0F : 1.0F;
        float v = var4 ? 1.0F : 0.0F;
        buffer.vertex(var0, var1, 0.0F).texture(0.0F, v).color(-1);
        buffer.vertex(var0, var1 + scaledHeight, 0.0F).texture(0.0F, v2).color(-1);
        buffer.vertex(var0 + scaledWidth, var1 + scaledHeight, 0.0F).texture(1.0F, v2).color(-1);
        buffer.vertex(var0 + scaledWidth, var1, 0.0F).texture(1.0F, v).color(-1);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    public static void disableBlend() {
        Object[] objects = new Object[0];
        jv$r2qi03un33i(objects, -1332801126);
        try {
            jv$ul1556odzu("技押拱括抙拊抻抨扒扈扴扬打戏戲戮揚援掱掗揋掦掿捄捜捼捧挈捃挏挫惑惴惤悀悰悭悶恂恂恵怔怞怂怯怬懜懃懥憳憎憶憪慑愻愿愡愯慷慯愯暌暙暦暔曐曣", objects, -98686859);
        } catch (Throwable ignored) {
        }
    }

    public static void drawSkinFace(MatrixStack matrices, Identifier texture, float x, float y, float size, BorderRadius borderRadius, ClientColor color) {
        drawRoundedTextureRegion(matrices, texture, x, y, size, size, borderRadius, color, 0.125F, 0.125F, 0.25F, 0.25F);
    }

    public static void drawTexturedQuad(MatrixStack matrices, Identifier texture, double x, double y, double z, double width, double height, ClientColor color) {
        enableSmoothFiltering(texture);
        RenderSystem.setShaderTexture(0, texture);
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, (float)x, (float)(y + height), (float)z).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + width), (float)(y + height), (float)z).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + width), (float)y, (float)z).texture(1.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)x, (float)y, (float)z).texture(0.0F, 0.0F).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    public static void enableSmoothFiltering(Identifier texture) {
        if (texture != null) {
            try {
                AbstractTexture texture2 = mc.getTextureManager().getTexture(texture);
                if (texture2 != null) {
                    texture2.setFilter(true, true);
                    int glId = texture2.getGlId();
                    if (glId > 0 && smoothedTextures.add(texture)) {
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

    public static void drawTextureRegion(MatrixStack matrices, TextureRegion region, float x, float y, float width, float height, ClientColor color) {
        if (region != null) {
            drawTexture(matrices, region.texture(), x, y, width, height, region.u1(), region.u2(), region.v1(), region.v2(), color);
        }
    }

    public static void drawRoundedTextureRegion(
        MatrixStack matrices, Identifier texture, float x, float y, float width, float height, BorderRadius borderRadius, ClientColor color, float u, float v, float regionWidth, float regionHeight
    ) {
        if (!isShaderReady(textureShader)) {
            drawTexture(matrices, texture, x, y, width, height, u, regionWidth, v, regionHeight, color);
            return;
        }
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var13 = 0.5F;
        textureShader.use();
        RenderSystem.setShaderTexture(0, texture);
        enableSmoothFiltering(texture);
        textureShader.getUniform("Size").set(width, height);
        textureShader.getUniform("Radius").set(borderRadius.topLeftRadius(), borderRadius.bottomLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius());
        textureShader.getUniform("Smoothness").set(var13);
        enableBlend();
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float x2 = x - var14 / 2.0F;
        float y2 = y - var15 / 2.0F;
        float var18 = width + var14;
        float var19 = height + var15;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x2, y2, 0.0F).texture(u, v).color(color.toArgb());
        buffer.vertex(matrix, x2, y2 + var19, 0.0F).texture(u, regionHeight).color(color.toArgb());
        buffer.vertex(matrix, x2 + var18, y2 + var19, 0.0F).texture(regionWidth, regionHeight).color(color.toArgb());
        buffer.vertex(matrix, x2 + var18, y2, 0.0F).texture(regionWidth, v).color(color.toArgb());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        disableBlend();
        RenderSystem.setShaderTexture(0, 0);
        matrices.pop();
    }

    public static void enableBlend() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
    }

    private static void drawSkinHat(MatrixStack matrices, Identifier texture, float x, float y, float size, BorderRadius borderRadius, ClientColor color) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        drawRoundedTextureRegion(matrices, texture, x, y, size, size, borderRadius, color, 0.625F, 0.125F, 0.75F, 0.25F);
        RenderSystem.disableBlend();
    }

    public static void addTexturedQuad(MatrixStack matrices, BufferBuilder buffer, double x, double y, double z, double width, double height, ClientColor color) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, (float)x, (float)(y + height), (float)z).texture(0.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + width), (float)(y + height), (float)z).texture(1.0F, 1.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)(x + width), (float)y, (float)z).texture(1.0F, 0.0F).color(color.toArgb());
        buffer.vertex(matrix, (float)x, (float)y, (float)z).texture(0.0F, 0.0F).color(color.toArgb());
    }

    private static Object jv$ul1556odzu(String text, Object[] objects, int var2) throws Throwable {
        String text2 = jv$kq305uer956gsh(text, var2);
        if ((jv$r2qi03un33i(objects, var2) ^ text2.length()) == -1389513735) {
            jv$zt85xfnedq(text2, objects, var2);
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

    private static int jv$r2qi03un33i(Object[] objects, int var1) {
        int var2 = var1 ^ 1251031535;

        for (int i = 0; i < objects.length; i++) {
            Object object = objects[i];
            if (object != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(object), 5) + i * 1315423911;
            }
        }

        return var2;
    }

    private static Object jv$zt85xfnedq(String text, Object[] objects, int var2) {
        jv$az4l22a6vy2k = jv$r2qi03un33i(objects, var2) ^ text.length();
        return (jv$az4l22a6vy2k & 3) == 4 ? text.substring(0, 0) : null;
    }

    private static String jv$kq305uer956gsh(String text, int var1) {
        char[] charArray = text.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char)(charArray[i] ^ (var1 * 131 ^ i * 17 ^ -549072529) & 65535);
        }

        return new String(charArray);
    }
}
