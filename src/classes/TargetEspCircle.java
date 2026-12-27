package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class TargetEspCircle extends TargetEspRenderer {
    private float Cls_789 = 0.0F;
    private float Cls_287 = 0.0F;

    private void Cls_626(BufferBuilder buffer, MatrixStack matrices, float x, float y, float z, float var6, int rgb, float var8, float var9, float var10) {
        matrices.push();
        matrices.translate(x, y, z);
        matrices.multiply(new Quaternionf().rotationY((float)Math.toRadians(var9)));
        matrices.multiply(new Quaternionf().rotationX((float)Math.toRadians(var10)));
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        int red = rgb >> 16 & 0xFF;
        int green = rgb >> 8 & 0xFF;
        int blue = rgb & 0xFF;
        int alpha = (int)((rgb >> 24 & 0xFF) * var8);
        float z2 = var6 / 2.0F;
        this.id_1492(buffer, positionMatrix, -z2, -z2, z2, z2, -z2, z2, z2, z2, z2, -z2, z2, z2, red, green, blue, alpha);
        this.id_1492(
            buffer,
            positionMatrix,
            -z2,
            -z2,
            -z2,
            -z2,
            z2,
            -z2,
            z2,
            z2,
            -z2,
            z2,
            -z2,
            -z2,
            (int)(red * 0.9),
            (int)(green * 0.9),
            (int)(blue * 0.9),
            alpha
        );
        this.id_1492(
            buffer,
            positionMatrix,
            -z2,
            -z2,
            -z2,
            -z2,
            -z2,
            z2,
            -z2,
            z2,
            z2,
            -z2,
            z2,
            -z2,
            (int)(red * 0.8),
            (int)(green * 0.8),
            (int)(blue * 0.8),
            alpha
        );
        this.id_1492(
            buffer,
            positionMatrix,
            z2,
            -z2,
            -z2,
            z2,
            z2,
            -z2,
            z2,
            z2,
            z2,
            z2,
            -z2,
            z2,
            (int)(red * 0.8),
            (int)(green * 0.8),
            (int)(blue * 0.8),
            alpha
        );
        this.id_1492(
            buffer,
            positionMatrix,
            -z2,
            z2,
            -z2,
            -z2,
            z2,
            z2,
            z2,
            z2,
            z2,
            z2,
            z2,
            -z2,
            (int)Math.min(255.0, red * 1.1),
            (int)Math.min(255.0, green * 1.1),
            (int)Math.min(255.0, blue * 1.1),
            alpha
        );
        this.id_1492(
            buffer,
            positionMatrix,
            -z2,
            -z2,
            -z2,
            z2,
            -z2,
            -z2,
            z2,
            -z2,
            z2,
            -z2,
            -z2,
            z2,
            (int)(red * 0.7),
            (int)(green * 0.7),
            (int)(blue * 0.7),
            alpha
        );
        matrices.pop();
    }

    @Override
    public void updateTarget() {
    }

    @Override
    public void render(Render3DEvent event) {
        if (this.getEntity3() != null && !(this.getTimedAnimation() <= 0.0F)) {
            LivingEntity target = this.getEntity3();
            TargetEspModule targetEspModule = TargetEspModule.getInstance();
            float cubeCount = targetEspModule.getCubeCount().getValue();
            float cubeSize = targetEspModule.getCubeSize().getValue();
            float cubeRotation = targetEspModule.getCubeRotation().getValue();
            float cubeOrbit = targetEspModule.getCubeOrbit().getValue();
            float cubeRadius = targetEspModule.getCubeRadius().getValue();
            this.Cls_789 += cubeRotation;
            this.Cls_287 += cubeRotation * 0.375F;
            MatrixStack matrices = event.getMatrices();
            float tickDelta = event.getTickDelta();
            Vec3d position = this.computePosition(target);
            Vec3d pos = mc.gameRenderer.getCamera().getPos();
            Vec3d position2 = position.subtract(pos);
            matrices.push();
            matrices.translate(position2.x, position2.y, position2.z);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE, SrcFactor.ONE, DstFactor.ZERO);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            int cubeCount2 = (int)cubeCount;
            float angle = this.getAngle(tickDelta);
            float var16 = cubeSize * angle;
            float var17 = (mc.player.age + tickDelta) * 0.15F;
            float height = target.getHeight();
            float width = target.getWidth();
            float var20 = width * 0.5F;
            int rgb = this.computeColor(target).getRGB();
            float timedAnimation = this.getTimedAnimation();
            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder buffer = tessellator.begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

            for (int i = 0; i < cubeCount2; i++) {
                float var26 = (float)Math.sin(i * 1.7F + 0.3F) * 0.5F + 0.5F;
                float var27 = (float)Math.cos(i * 2.3F + 0.7F) * 0.5F + 0.5F;
                float var28 = (float)Math.sin(i * 3.1F + 1.1F) * 0.5F + 0.5F;
                float var29 = i * (360.0F / cubeCount2) + var26 * 12.0F;
                float var30 = (var17 + mc.player.age) * cubeOrbit + var29;
                float var31 = (var20 + 0.25F + var28 * 0.15F) * cubeRadius * angle;
                float x = var31 * (float)Math.cos(Math.toRadians(var30));
                float z = var31 * (float)Math.sin(Math.toRadians(var30));
                float var34 = (float)Math.sin(var17 * 0.05F + i * 0.3F) * 0.1F;
                float y = var27 * height * 1.05F + var34;
                this.Cls_626(buffer, matrices, x, y, z, var16, rgb, timedAnimation * 0.5F, this.Cls_789, this.Cls_287);
            }

            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            matrices.pop();
        }
    }

    private void id_1492(
        BufferBuilder buffer,
        Matrix4f matrix,
        float x,
        float y,
        float z,
        float x2,
        float y2,
        float z2,
        float x3,
        float y3,
        float z3,
        float x4,
        float y4,
        float z4,
        int red,
        int green,
        int blue,
        int alpha
    ) {
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x3, y3, z3).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x3, y3, z3).color(red, green, blue, alpha);
        buffer.vertex(matrix, x4, y4, z4).color(red, green, blue, alpha);
    }

    private Color computeColor(LivingEntity target) {
        Color color2 = TargetEspModule.getInstance().getPrimaryColor();
        if (target.hurtTime > 0) {
            Color color = new Color(
                255, 50, 50, 255
            );
            float var4 = target.hurtTime / 10.0F;
            int var5 = (int)(color.getRed() * var4 + color2.getRed() * (1.0F - var4));
            int var6 = (int)(color.getGreen() * var4 + color2.getGreen() * (1.0F - var4));
            int var7 = (int)(color.getBlue() * var4 + color2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 255);
        } else {
            return color2;
        }
    }
}
