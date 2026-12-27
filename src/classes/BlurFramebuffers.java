package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class BlurFramebuffers implements ClientHolder {
    private static ShaderHandle shaderHandle;
    private static ShaderHandle shaderHandle2;
    public static List<Framebuffer> framebuffers = new java.util.concurrent.CopyOnWriteArrayList<>();
    private static boolean id_11564;
    private static int passes2;

    private static void rebuild(FramebufferUpdateHandlers framebufferUpdateHandlers) {
        rebuild();
    }

    public static void id_2913() {
        if (!id_11564) {
            rebuild();
            id_11564 = true;
        }

        FramebufferUpdateHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<FramebufferUpdateHandlers>(BlurFramebuffers::rebuild));
    }

    public static void id_11567(MatrixStack matrices) {
        if (HUDModule.getGlassOpacity() != 1.0F || HUDModule.isLiquidGlassEnabled()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null && client.getFramebuffer() != null) {
                if (!framebuffers.isEmpty()) {
                    int passes = HUDModule.getPasses();
                    if (passes != passes2) {
                        rebuild();
                    }

                    int i2 = framebuffers.size() - 1;
                    Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
                    float offset = HUDModule.getOffset();
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.depthMask(false);
                    blurPass(positionMatrix, shaderHandle2, client.getFramebuffer(), (Framebuffer)framebuffers.get(0), offset, 0, i2);

                    for (int i = 0; i < i2; i++) {
                        blurPass(positionMatrix, shaderHandle2, (Framebuffer)framebuffers.get(i), (Framebuffer)framebuffers.get(i + 1), offset, i + 1, i2);
                    }

                    for (int i = i2; i > 0; i--) {
                        blurPass(positionMatrix, shaderHandle, (Framebuffer)framebuffers.get(i), (Framebuffer)framebuffers.get(i - 1), offset, i, i2);
                    }

                    client.getFramebuffer().beginWrite(true);
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthMask(true);
                }
            }
        }
    }

    private static void id_11568(Matrix4f positionMatrix) {
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION);
        buffer.vertex(-1.0F, -1.0F, 0.0F);
        buffer.vertex(-1.0F, 1.0F, 0.0F);
        buffer.vertex(1.0F, 1.0F, 0.0F);
        buffer.vertex(1.0F, -1.0F, 0.0F);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private static void rebuild() {
        framebuffers.forEach(Framebuffer::delete);
        framebuffers.clear();
        int passes = HUDModule.getPasses();

        for (int i = 0; i <= passes; i++) {
            framebuffers.add(computeSimpleFramebuffer(i));
        }

        passes2 = passes;
    }

    public static void id_11570() {
        rebuild();
    }

    private static void blurPass(Matrix4f positionMatrix, ShaderHandle shaderHandle2, Framebuffer framebuffers, Framebuffer framebuffers2, float offset, int i, int i2) {
        framebuffers2.beginWrite(true);
        RenderSystem.setShaderTexture(0, framebuffers.getColorAttachment());
        ShaderProgram shaderProgram = shaderHandle2.getShaderProgram();
        if (shaderProgram != null) {
            float var8 = framebuffers.textureWidth > 0 ? 0.5F / framebuffers.textureWidth : 0.0F;
            float var9 = framebuffers.textureHeight > 0 ? 0.5F / framebuffers.textureHeight : 0.0F;
            GlUniform uHalfTexelSizeUniform = shaderHandle2.getUniform("uHalfTexelSize");
            if (uHalfTexelSizeUniform != null) {
                uHalfTexelSizeUniform.set(var8, var9);
            }

            float var11 = i2 > 0 ? offset * i / i2 : 0.0F;
            GlUniform uOffsetUniform = shaderHandle2.getUniform("uOffset");
            if (uOffsetUniform != null) {
                uOffsetUniform.set(var11);
            }

            id_11568(positionMatrix);
        }
    }

    private static SimpleFramebuffer computeSimpleFramebuffer(int i) {
        MinecraftClient client = MinecraftClient.getInstance();
        int framebufferWidth = 854;
        int framebufferHeight = 480;
        if (client != null && client.getWindow() != null) {
            framebufferWidth = client.getWindow().getFramebufferWidth();
            framebufferHeight = client.getWindow().getFramebufferHeight();
        }

        int var4 = 1 << i + 1;
        SimpleFramebuffer simpleFramebuffer = new SimpleFramebuffer(Math.max(framebufferWidth / var4, 1), Math.max(framebufferHeight / var4, 1), false);
        simpleFramebuffer.setTexFilter(9729);
        return simpleFramebuffer;
    }
}
