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
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class TargetEspRoundedMarker extends TargetEspRenderer {
    public final String text;
    private float id_11174 = 1.0F;
    private float prevX = 0.0F;
    private float Cls_149 = 1.0F;
    private boolean id_11175 = false;
    private static final int id_6020 = -147277341;
    private static final int id_11176 = -187667546;

    public TargetEspRoundedMarker() {
        this("target/rounded_target_esp");
    }

    public TargetEspRoundedMarker(String text) {
        this.text = text;
    }

    @Override
    public void updateTarget() {
        if (entity3 != null && this.isVisible()) {
            float markerSpin = TargetEspModule.getInstance().getMarkerSpin().getValue();
            this.prevX = this.id_11174;
            if (TIMED_ANIMATION.getValue() > 0.8) {
                this.id_11174 = this.id_11174 + this.Cls_149 * markerSpin;
                if (this.Cls_149 > 25.0F * Math.max(markerSpin, 0.1F)) {
                    this.id_11175 = true;
                }

                if (this.Cls_149 < -25.0F * Math.max(markerSpin, 0.1F)) {
                    this.id_11175 = false;
                }
            }

            this.Cls_149 = (float)((this.id_11175 ? this.Cls_149 - 0.5F * markerSpin : this.Cls_149 + 0.5F * markerSpin) * TIMED_ANIMATION.getValue());
        }
    }

    @Override
    public void render(Render3DEvent event) {
        if (entity3 != null && this.isVisible()) {
            Camera camera = mc.gameRenderer.getCamera();
            double x = TargetEspRenderer.id_4036() - camera.getPos().x;
            double var5 = TargetEspRenderer.id_4040() - camera.getPos().y;
            double z = TargetEspRenderer.id_4037() - camera.getPos().z;
            double y = RandomMath.lerpToFrame(this.timedAnimation2, TIMED_ANIMATION2.getValue()) * TargetEspModule.getInstance().getTextureSize().getValue() * this.getAngle(event.getTickDelta());
            MatrixStack matrices = new MatrixStack();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0F));
            matrices.translate(x, var5 + entity3.getHeight() / 2.0F, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(RandomMath.lerpToFrame(this.prevX, this.id_11174)));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShaderTexture(0, BasicJsonResources.computeIdentifier(this.text));
            matrices.translate(-y / 2.0, -y / 2.0, -0.01);
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            int alpha = (int)(TIMED_ANIMATION.getValue() * TargetEspModule.getInstance().getMarkerAlpha().getValue() * 255.0);
            int argb = TargetEspModule.getInstance().computeColor(alpha).getRGB();
            int argb2 = TargetEspModule.getInstance().getSecondaryColor(alpha).getRGB();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, 0.0F, (float)y, 0.0F).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, (float)y, (float)y, 0.0F).texture(1.0F, 1.0F).color(argb2);
            buffer.vertex(matrix, (float)y, 0.0F, 0.0F).texture(1.0F, 0.0F).color(argb);
            buffer.vertex(matrix, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F).color(argb2);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public boolean id_5399() {
        return true;
    }
}
