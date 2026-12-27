package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class TargetEspSphere extends TargetEspRenderer {
    @Override
    public void updateTarget() {
    }

    @Override
    public void render(Render3DEvent event) {
        if (this.isVisible() && entity3 != null) {
            TargetEspModule targetEspModule = TargetEspModule.getInstance();
            Camera camera = mc.gameRenderer.getCamera();
            double var4 = TargetEspRenderer.id_4036() - camera.getPos().x;
            double var6 = TargetEspRenderer.id_4037() - camera.getPos().z;
            float celestialSpeed = targetEspModule.getCelestialSpeed().getValue();
            float celestialHeight = targetEspModule.getCelestialHeight().getValue();
            float var10 = entity3.getHeight() * celestialHeight;
            double var11 = Math.sin(System.currentTimeMillis() / (400.0 / Math.max(celestialSpeed, 0.1F)));
            double y = TargetEspRenderer.id_4040() - camera.getPos().y + Math.min(var11 + 0.95, var10);
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            MatrixStack matrices = event.getMatrices();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
            int rgb = targetEspModule.computeColor(255).getRGB();
            float red = (rgb >> 16 & 0xFF) / 255.0F;
            float green = (rgb >> 8 & 0xFF) / 255.0F;
            float blue = (rgb & 0xFF) / 255.0F;
            float alpha = (float)TIMED_ANIMATION.getValue() * targetEspModule.getCelestialAlpha().getValue();
            float angle = this.getAngle(event.getTickDelta());
            float var24 = entity3.getWidth() * targetEspModule.getCelestialRadius().getValue() * angle;
            float var25 = targetEspModule.getCelestialThickness().getValue() * angle;

            for (float var26 = 0.0F; var26 <= 6.440264939859076; var26 = (float)(var26 + 0.15707963267948966)) {
                double x = var4 + var24 * Math.cos(var26);
                double z = var6 + var24 * Math.sin(var26);
                buffer.vertex(matrix, (float)x, (float)(y - Math.cos(System.currentTimeMillis() / 400.0) / (2.0 / var25)), (float)z)
                    .color(red, green, blue, 0.01F * alpha);
                buffer.vertex(matrix, (float)x, (float)y, (float)z).color(red, green, blue, alpha);
            }

            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }
}
