package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack.Entry;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Cls_679 implements Cls_595 {
    private final List id_5426 = new ArrayList();
    private final List id_2188 = new ArrayList();
    private final List id_10168 = new ArrayList();

    public void id_9994(MatrixStack var1) {
        Camera var2 = MinecraftClient.getInstance().gameRenderer.getCamera();
        Vec3d var3 = var2.getPos();
        Frustum var4 = new Frustum(var1.peek().getPositionMatrix(), RenderSystem.getProjectionMatrix());
        var4.setPosition(var3.x, var3.y, var3.z);
        this.id_10169(this.id_2188, var4, var1);
        this.id_7201(this.id_10168, var4, var1);
        this.id_10170(this.id_5426, var4, var1);
        this.id_2188.clear();
        this.id_10168.clear();
        this.id_5426.clear();
    }

    private void id_10171(Vec3d var1, Vec3d var2, MatrixStack var3, BufferBuilder var4, Color var5) {
        Vec3d var6 = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        float var7 = (float)(var1.x - var6.x);
        float var8 = (float)(var1.y - var6.y);
        float var9 = (float)(var1.z - var6.z);
        float var10 = var7 + (float)var2.x;
        float var11 = var8 + (float)var2.y;
        float var12 = var9 + (float)var2.z;
        this.id_10172(var3, var4, var7, var8, var9, var10, var8, var9, var10, var11, var9, var7, var11, var9, var5);
        this.id_10172(var3, var4, var7, var8, var12, var10, var8, var12, var10, var11, var12, var7, var11, var12, var5);
        this.id_10172(var3, var4, var7, var8, var9, var7, var8, var12, var7, var11, var12, var7, var11, var9, var5);
        this.id_10172(var3, var4, var10, var8, var9, var10, var8, var12, var10, var11, var12, var10, var11, var9, var5);
        this.id_10172(var3, var4, var7, var8, var9, var10, var8, var9, var10, var8, var12, var7, var8, var12, var5);
        this.id_10172(var3, var4, var7, var11, var9, var10, var11, var9, var10, var11, var12, var7, var11, var12, var5);
    }

    private void id_7201(List<id_0351> var1, Frustum var2, MatrixStack var3) {
        if (!var1.isEmpty()) {
            for (id_0351 var5 : var1) {
                Box var6 = new Box(var5.id_10173, var5.id_10173.add(var5.id_9211));
                if (var2.isVisible(var6)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    Tessellator var7 = Tessellator.getInstance();
                    BufferBuilder var8 = var7.begin(DrawMode.LINES, VertexFormats.LINES);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
                    RenderSystem.lineWidth(var5.id_10174);
                    this.id_7944(var5.id_10173, var5.id_9211, var3, var8, var5.id_8173, var5.id_4764);
                    BufferRenderer.drawWithGlobalProgram(var8.end());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private void id_7944(Vec3d var1, Vec3d var2, MatrixStack var3, BufferBuilder var4, Color var5, float var6) {
        Vec3d var7 = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        float var8 = (float)(var1.x - var7.x);
        float var9 = (float)(var1.y - var7.y);
        float var10 = (float)(var1.z - var7.z);
        float var11 = var8 + (float)var2.x;
        float var12 = var9 + (float)var2.y;
        float var13 = var10 + (float)var2.z;
        this.id_10175(var3, var4, var5, var8, var9, var10, var11, var9, var10, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var10, var11, var9, var13, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var13, var8, var9, var13, var6, var6);
        this.id_10175(var3, var4, var5, var8, var9, var13, var8, var9, var10, var6, var6);
        this.id_10175(var3, var4, var5, var8, var12, var10, var11, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var11, var12, var10, var11, var12, var13, var6, var6);
        this.id_10175(var3, var4, var5, var11, var12, var13, var8, var12, var13, var6, var6);
        this.id_10175(var3, var4, var5, var8, var12, var13, var8, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var8, var9, var10, var8, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var10, var11, var12, var10, var6, var6);
        this.id_10175(var3, var4, var5, var8, var9, var13, var8, var12, var13, var6, var6);
        this.id_10175(var3, var4, var5, var11, var9, var13, var11, var12, var13, var6, var6);
    }

    private void id_6131(MatrixStack var1, VertexConsumer var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9) {
        Entry var10 = var1.peek();
        Matrix4f var11 = var10.getPositionMatrix();
        Vector3f var12 = this.id_10176(var3, var4, var5, var6, var7, var8);
        var2.vertex(var11, var3, var4, var5)
            .color(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
            .normal(var10, var12.x, var12.y, var12.z);
        var2.vertex(var11, var6, var7, var8)
            .color(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
            .normal(var10, var12.x, var12.y, var12.z);
    }

    private void id_10177(Vec3d var1, Vec3d var2, MatrixStack var3, BufferBuilder var4, Color var5) {
        Vec3d var6 = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        float var7 = (float)(var1.x - var6.x);
        float var8 = (float)(var1.y - var6.y);
        float var9 = (float)(var1.z - var6.z);
        float var10 = var7 + (float)var2.x;
        float var11 = var8 + (float)var2.y;
        float var12 = var9 + (float)var2.z;
        this.id_6131(var3, var4, var7, var8, var9, var10, var8, var9, var5);
        this.id_6131(var3, var4, var10, var8, var9, var10, var8, var12, var5);
        this.id_6131(var3, var4, var10, var8, var12, var7, var8, var12, var5);
        this.id_6131(var3, var4, var7, var8, var12, var7, var8, var9, var5);
        this.id_6131(var3, var4, var7, var11, var9, var10, var11, var9, var5);
        this.id_6131(var3, var4, var10, var11, var9, var10, var11, var12, var5);
        this.id_6131(var3, var4, var10, var11, var12, var7, var11, var12, var5);
        this.id_6131(var3, var4, var7, var11, var12, var7, var11, var9, var5);
        this.id_6131(var3, var4, var7, var8, var9, var7, var11, var9, var5);
        this.id_6131(var3, var4, var10, var8, var9, var10, var11, var9, var5);
        this.id_6131(var3, var4, var7, var8, var12, var7, var11, var12, var5);
        this.id_6131(var3, var4, var10, var8, var12, var10, var11, var12, var5);
    }

    private void id_10175(
        MatrixStack var1, BufferBuilder var2, Color var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
    ) {
        float var12 = var7 - var4;
        float var13 = var8 - var5;
        float var14 = var9 - var6;
        float var15 = MathHelper.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
        if (!MathHelper.approximatelyEquals(var15, 0.0F)) {
            float var16 = 0.0F;

            while (var16 < 1.0F) {
                float var17 = var16;
                float var18 = Math.min(var16 + var10 / var15, 1.0F);
                if (var18 > var17) {
                    float var19 = var4 + var12 * var17;
                    float var20 = var5 + var13 * var17;
                    float var21 = var6 + var14 * var17;
                    float var22 = var4 + var12 * var18;
                    float var23 = var5 + var13 * var18;
                    float var24 = var6 + var14 * var18;
                    this.id_6131(var1, var2, var19, var20, var21, var22, var23, var24, var3);
                }

                var16 = var18;
                var16 = Math.min(var16 + var11 / var15, 1.0F);
            }
        }
    }

    private Vector3f id_10176(float var1, float var2, float var3, float var4, float var5, float var6) {
        float var7 = var4 - var1;
        float var8 = var5 - var2;
        float var9 = var6 - var3;
        float var10 = MathHelper.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
        return new Vector3f(var7 / var10, var8 / var10, var9 / var10);
    }

    public void id_10178(float var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8, Cls_274 var9, float var10) {
        Vec3d var11 = new Vec3d(var1, var2, var3);
        Vec3d var12 = new Vec3d(var4 - var1, var5 - var2, var6 - var3);
        switch (var9.ordinal()) {
            case 0:
                this.id_2188.add(new id_4273(var11, var12, var8));
                break;
            case 1:
                this.id_5426.add(new id_10179(var11, var12, var7, var8));
                break;
            case 2:
                this.id_10168.add(new id_0351(var11, var12, var7, var8, var10));
        }
    }

    private void id_10172(
        MatrixStack var1,
        BufferBuilder var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        Color var15
    ) {
        Entry var16 = var1.peek();
        Matrix4f var17 = var16.getPositionMatrix();
        Vector3f var18 = new Vector3f(0.0F, 0.0F, 1.0F);
        var2.vertex(var17, var3, var4, var5)
            .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .normal(var16, var18.x, var18.y, var18.z);
        var2.vertex(var17, var6, var7, var8)
            .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .normal(var16, var18.x, var18.y, var18.z);
        var2.vertex(var17, var9, var10, var11)
            .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .normal(var16, var18.x, var18.y, var18.z);
        var2.vertex(var17, var12, var13, var14)
            .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha())
            .normal(var16, var18.x, var18.y, var18.z);
    }

    private static String[] s7by1vmtjn(String var0) {
        return var0.split("\b\u001e", -1);
    }

    private void id_10169(List<id_4273> var1, Frustum var2, MatrixStack var3) {
        if (!var1.isEmpty()) {
            for (id_4273 var5 : var1) {
                Box var6 = new Box(var5.id_6864, var5.id_6864.add(var5.HitBubblesModule));
                if (var2.isVisible(var6)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    Tessellator var7 = Tessellator.getInstance();
                    BufferBuilder var8 = var7.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                    this.id_10171(var5.id_6864, var5.HitBubblesModule, var3, var8, var5.id_10180);
                    BufferRenderer.drawWithGlobalProgram(var8.end());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private void id_10170(List<id_10179> var1, Frustum var2, MatrixStack var3) {
        if (!var1.isEmpty()) {
            for (id_10179 var5 : var1) {
                Box var6 = new Box(var5.id_6754, var5.id_6754.add(var5.id_10181));
                if (var2.isVisible(var6)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    Tessellator var7 = Tessellator.getInstance();
                    BufferBuilder var8 = var7.begin(DrawMode.LINES, VertexFormats.LINES);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
                    RenderSystem.lineWidth(var5.id_8926);
                    this.id_10177(var5.id_6754, var5.id_10181, var3, var8, var5.id_10182);
                    BufferRenderer.drawWithGlobalProgram(var8.end());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }
}
