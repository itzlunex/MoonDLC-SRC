package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Random;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class TargetEspTexturedCircle extends TargetEspRenderer {
    private static final Identifier IDENTIFIER = null;
    private final long lastTime = System.currentTimeMillis();
    private long lastTime2 = System.nanoTime();
    private float id_4843;
    private LivingEntity entity;

    @Override
    public void updateTarget() {
        LivingEntity entity = this.getEntity3();
        if (entity != this.entity) {
            this.entity = entity;
            this.id_4843 = 0.0F;
            this.lastTime2 = System.nanoTime();
        }
    }

    @Override
    public void render(Render3DEvent event) {
        LivingEntity entity3 = this.getEntity3();
        float timedAnimation = this.getTimedAnimation();
        if (entity3 != null && !(timedAnimation <= 0.01F) && this.isVisible()) {
            TargetEspModule targetEspModule = TargetEspModule.getInstance();
            MatrixStack matrices = event.getMatrices();
            Camera camera = mc.gameRenderer.getCamera();
            double x = TargetEspRenderer.id_4036() - camera.getPos().x;
            double var9 = TargetEspRenderer.id_4040() - camera.getPos().y;
            double z = TargetEspRenderer.id_4037() - camera.getPos().z;
            float height = entity3.getHeight();
            double var14 = (float)System.currentTimeMillis() * targetEspModule.getCircleSpeed().getValue() % 1500.0F;
            boolean var16 = var14 > 750.0;
            float var17 = (float)(var14 / 750.0);
            if (var16) {
                var17--;
            } else {
                var17 = 1.0F - var17;
            }

            var17 = var17 < 0.5F ? 2.0F * var17 * var17 : (float)(1.0 - Math.pow(-2.0F * var17 + 2.0F, 2.0) / 2.0);
            double var18 = height / 2.0F * (var17 > 0.5F ? 1.0F - var17 : var17) * (var16 ? -1.0F : 1.0F);
            float var20 = entity3.hurtTime == 0 ? 0.0F : (entity3.hurtTime - event.getTickDelta()) / 10.0F;
            long now = System.nanoTime();
            float var23 = (float)(now - this.lastTime2) / 2000000.0F;
            this.lastTime2 = now;
            this.id_4843 += var20 * var23;
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, IDENTIFIER);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE, SrcFactor.ZERO, DstFactor.ONE);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            matrices.push();
            matrices.translate(x, var9 + height * var17 + var18, z);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            int circleLayers = (int)targetEspModule.getCircleLayers().getValue();
            int circleParticles = (int)targetEspModule.getCircleParticles().getValue();
            long var27 = (long)((float)(System.currentTimeMillis() - this.lastTime) / (2.5F / Math.max(targetEspModule.getCircleSpeed().getValue(), 0.1F)));
            int rgb = targetEspModule.getPrimaryColor().getRGB();
            int rgb2 = targetEspModule.getSecondaryColor().getRGB();

            for (int i = 0; i < circleLayers; i++) {
                for (int j = 0; j < circleParticles; j++) {
                    matrices.push();
                    float var33 = (float)j / Math.max(1, circleParticles - 1);
                    float angle = this.getAngle(event.getTickDelta());
                    float var35 = (0.5F * (1.0F - var33) + 0.5F * var33) * timedAnimation * targetEspModule.getCircleParticleSize().getValue();
                    float var36 = 0.2F * ((float)var27 + this.id_4843 - j * 3.5F) / 15.0F;
                    float var37 = var33 < 0.5F ? var33 * 2.0F : (1.0F - var33) * 2.0F;
                    double var38 = Math.sin(var37 * 3.141592653589793) * targetEspModule.getCircleSpread().getValue() * angle;
                    Random random = new Random(j * 12345L);
                    double var41 = (random.nextDouble() - 0.5) * var38;
                    double var43 = (random.nextDouble() - 0.5) * var38;
                    double var45 = (random.nextDouble() - 0.5) * var38;
                    double var47 = var41 * timedAnimation - var41;
                    double y = var43 * timedAnimation - var43;
                    double var51 = var45 * timedAnimation - var45;
                    double var53 = targetEspModule.getCircleRadius().getValue() * angle;
                    switch (i) {
                        case 0:
                            matrices.translate(Math.cos(var36) * var53 + var47, y, Math.sin(var36) * var53 + var51);
                            break;
                        case 1:
                            matrices.translate(-Math.sin(var36) * var53 + var47, y, Math.cos(var36) * var53 + var51);
                            break;
                        case 2:
                            matrices.translate(-Math.cos(var36) * var53 + var47, y, -Math.sin(var36) * var53 + var51);
                            break;
                        case 3:
                            matrices.translate(Math.sin(var36) * var53 + var47, y, -Math.cos(var36) * var53 + var51);
                    }

                    float x2 = var35 * 0.5F * angle;
                    int var56 = ColorUtil.interpolate(rgb, rgb2, (i + var33) / Math.max(1, circleLayers));
                    int argb = this.id_7579(var56, MathHelper.clamp(timedAnimation * 1.55F, 0.0F, 1.0F));
                    matrices.multiply(camera.getRotation());
                    Matrix4f matrix = matrices.peek().getPositionMatrix();
                    buffer.vertex(matrix, -x2, -x2, 0.0F).texture(1.0F, 1.0F).color(argb);
                    buffer.vertex(matrix, x2, -x2, 0.0F).texture(0.0F, 1.0F).color(argb);
                    buffer.vertex(matrix, x2, x2, 0.0F).texture(0.0F, 0.0F).color(argb);
                    buffer.vertex(matrix, -x2, x2, 0.0F).texture(1.0F, 0.0F).color(argb);
                    matrices.pop();
                }
            }

            BufferRenderer.drawWithGlobalProgram(buffer.end());
            matrices.pop();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableCull();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private int id_7579(int var1, float var2) {
        int var3 = MathHelper.clamp(Math.round(var2 * 255.0F), 0, 255);
        return var3 << 24 | var1 & 16777215;
    }
}
