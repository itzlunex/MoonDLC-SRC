package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;

public final class WorldRenderUtil implements ClientAccess, WindowAccess {
    private WorldRenderUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void pushRotated(MatrixStack matrices, float x, float y, float degrees) {
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(degrees));
        matrices.translate(-x, -y, 0.0F);
    }

    public static void beginWorldRendering(boolean var0) {
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.depthMask(false);
        if (var0) {
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        } else {
            RenderSystem.defaultBlendFunc();
        }
    }

    public static void drawBuffer(BufferBuilder buffer) {
        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    public static void translateToWorldOrigin(MatrixStack matrices) {
        Camera camera = mc.gameRenderer.getCamera();
        Vec3d pos = camera.getPos();
        Vec3d position = Vec3d.ZERO.subtract(pos);
        matrices.translate(position.getX(), position.getY(), position.getZ());
    }

    public static void endWorldRendering() {
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
    }

    public static void pushScaled(MatrixStack matrices, float x, float y, float scale) {
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.scale(scale, scale, 1.0F);
        matrices.translate(-x, -y, 0.0F);
    }

    public static void translateToWorldPos(MatrixStack matrices, Vec3d pos) {
        Camera camera = mc.gameRenderer.getCamera();
        Vec3d pos2 = camera.getPos();
        Vec3d position = pos.subtract(pos2);
        matrices.translate(position.getX(), position.getY(), position.getZ());
    }

    public static void pop(MatrixStack matrices) {
        matrices.pop();
    }
}
