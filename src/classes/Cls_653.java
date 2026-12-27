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

public final class Cls_653 implements Cls_412, Cls_079 {
    private Cls_653() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void Cls_640(MatrixStack var0, float var1, float var2, float var3) {
        var0.push();
        var0.translate(var1, var2, 0.0F);
        var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var3));
        var0.translate(-var1, -var2, 0.0F);
    }

    public static void id_2174(boolean var0) {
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

    public static void id_2176(BufferBuilder var0) {
        BuiltBuffer var1 = var0.endNullable();
        if (var1 != null) {
            BufferRenderer.drawWithGlobalProgram(var1);
        }
    }

    public static void Cls_510(MatrixStack var0) {
        Camera var1 = mc.gameRenderer.getCamera();
        Vec3d var2 = var1.getPos();
        Vec3d var3 = Vec3d.ZERO.subtract(var2);
        var0.translate(var3.getX(), var3.getY(), var3.getZ());
    }

    public static void id_2178() {
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
    }

    public static void id_2367(MatrixStack var0, float var1, float var2, float var3) {
        var0.push();
        var0.translate(var1, var2, 0.0F);
        var0.scale(var3, var3, 1.0F);
        var0.translate(-var1, -var2, 0.0F);
    }

    public static void id_9930(MatrixStack var0, Vec3d var1) {
        Camera var2 = mc.gameRenderer.getCamera();
        Vec3d var3 = var2.getPos();
        Vec3d var4 = var1.subtract(var3);
        var0.translate(var4.getX(), var4.getY(), var4.getZ());
    }

    public static void id_0257(MatrixStack var0) {
        var0.pop();
    }
}
