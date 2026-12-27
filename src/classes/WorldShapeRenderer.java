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

public class WorldShapeRenderer implements ClientHolder {
    private final List list = new ArrayList();
    private final List list2 = new ArrayList();
    private final List list3 = new ArrayList();

    public void drawFrustum(MatrixStack matrices) {
        Camera camera = MinecraftClient.getInstance().gameRenderer.getCamera();
        Vec3d pos = camera.getPos();
        Frustum frustum = new Frustum(matrices.peek().getPositionMatrix(), RenderSystem.getProjectionMatrix());
        frustum.setPosition(pos.x, pos.y, pos.z);
        this.addQuad(this.list2, frustum, matrices);
        this.drawFrustum(this.list3, frustum, matrices);
        this.id_10170(this.list, frustum, matrices);
        this.list2.clear();
        this.list3.clear();
        this.list.clear();
    }

    private void addQuad(Vec3d a, Vec3d b, MatrixStack matrices, BufferBuilder buffer, Color c) {
        Vec3d pos = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        float x = (float)(a.x - pos.x);
        float y = (float)(a.y - pos.y);
        float z = (float)(a.z - pos.z);
        float x2 = x + (float)b.x;
        float y2 = y + (float)b.y;
        float z2 = z + (float)b.z;
        this.addQuad(matrices, buffer, x, y, z, x2, y, z, x2, y2, z, x, y2, z, c);
        this.addQuad(matrices, buffer, x, y, z2, x2, y, z2, x2, y2, z2, x, y2, z2, c);
        this.addQuad(matrices, buffer, x, y, z, x, y, z2, x, y2, z2, x, y2, z, c);
        this.addQuad(matrices, buffer, x2, y, z, x2, y, z2, x2, y2, z2, x2, y2, z, c);
        this.addQuad(matrices, buffer, x, y, z, x2, y, z, x2, y, z2, x, y, z2, c);
        this.addQuad(matrices, buffer, x, y2, z, x2, y2, z, x2, y2, z2, x, y2, z2, c);
    }

    private void drawFrustum(List<WorldLine> list3, Frustum frustum, MatrixStack matrices) {
        if (!list3.isEmpty()) {
            for (WorldLine worldLine : list3) {
                Box box = new Box(worldLine.a, worldLine.a.add(worldLine.b));
                if (frustum.isVisible(box)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    Tessellator tessellator = Tessellator.getInstance();
                    BufferBuilder consumer = tessellator.begin(DrawMode.LINES, VertexFormats.LINES);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
                    RenderSystem.lineWidth(worldLine.c);
                    this.id_7944(worldLine.a, worldLine.b, matrices, consumer, worldLine.d, worldLine.e);
                    BufferRenderer.drawWithGlobalProgram(consumer.end());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private void id_7944(Vec3d a, Vec3d b, MatrixStack matrices, BufferBuilder consumer, Color color, float e) {
        Vec3d pos = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        float var8 = (float)(a.x - pos.x);
        float var9 = (float)(a.y - pos.y);
        float var10 = (float)(a.z - pos.z);
        float var11 = var8 + (float)b.x;
        float var12 = var9 + (float)b.y;
        float var13 = var10 + (float)b.z;
        this.id_10175(matrices, consumer, color, var8, var9, var10, var11, var9, var10, e, e);
        this.id_10175(matrices, consumer, color, var11, var9, var10, var11, var9, var13, e, e);
        this.id_10175(matrices, consumer, color, var11, var9, var13, var8, var9, var13, e, e);
        this.id_10175(matrices, consumer, color, var8, var9, var13, var8, var9, var10, e, e);
        this.id_10175(matrices, consumer, color, var8, var12, var10, var11, var12, var10, e, e);
        this.id_10175(matrices, consumer, color, var11, var12, var10, var11, var12, var13, e, e);
        this.id_10175(matrices, consumer, color, var11, var12, var13, var8, var12, var13, e, e);
        this.id_10175(matrices, consumer, color, var8, var12, var13, var8, var12, var10, e, e);
        this.id_10175(matrices, consumer, color, var8, var9, var10, var8, var12, var10, e, e);
        this.id_10175(matrices, consumer, color, var11, var9, var10, var11, var12, var10, e, e);
        this.id_10175(matrices, consumer, color, var8, var9, var13, var8, var12, var13, e, e);
        this.id_10175(matrices, consumer, color, var11, var9, var13, var11, var12, var13, e, e);
    }

    private void line(MatrixStack matrices, VertexConsumer consumer, float x1, float y1, float z1, float x2, float y2, float z2, Color color) {
        Entry matrix2 = matrices.peek();
        Matrix4f matrix = matrix2.getPositionMatrix();
        Vector3f vector3f = this.computeVector3f(x1, y1, z1, x2, y2, z2);
        consumer.vertex(matrix, x1, y1, z1)
            .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha())
            .normal(matrix2, vector3f.x, vector3f.y, vector3f.z);
        consumer.vertex(matrix, x2, y2, z2)
            .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha())
            .normal(matrix2, vector3f.x, vector3f.y, vector3f.z);
    }

    private void id_10177(Vec3d a, Vec3d b, MatrixStack matrices, BufferBuilder consumer, Color color) {
        Vec3d pos = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        float x = (float)(a.x - pos.x);
        float y = (float)(a.y - pos.y);
        float z = (float)(a.z - pos.z);
        float x2 = x + (float)b.x;
        float y2 = y + (float)b.y;
        float z2 = z + (float)b.z;
        this.line(matrices, consumer, x, y, z, x2, y, z, color);
        this.line(matrices, consumer, x2, y, z, x2, y, z2, color);
        this.line(matrices, consumer, x2, y, z2, x, y, z2, color);
        this.line(matrices, consumer, x, y, z2, x, y, z, color);
        this.line(matrices, consumer, x, y2, z, x2, y2, z, color);
        this.line(matrices, consumer, x2, y2, z, x2, y2, z2, color);
        this.line(matrices, consumer, x2, y2, z2, x, y2, z2, color);
        this.line(matrices, consumer, x, y2, z2, x, y2, z, color);
        this.line(matrices, consumer, x, y, z, x, y2, z, color);
        this.line(matrices, consumer, x2, y, z, x2, y2, z, color);
        this.line(matrices, consumer, x, y, z2, x, y2, z2, color);
        this.line(matrices, consumer, x2, y, z2, x2, y2, z2, color);
    }

    private void id_10175(
        MatrixStack matrices, BufferBuilder consumer, Color color, float var4, float var5, float var6, float var7, float var8, float var9, float e, float e2
    ) {
        float var12 = var7 - var4;
        float var13 = var8 - var5;
        float var14 = var9 - var6;
        float var15 = MathHelper.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
        if (!MathHelper.approximatelyEquals(var15, 0.0F)) {
            float var16 = 0.0F;

            while (var16 < 1.0F) {
                float var17 = var16;
                float var18 = Math.min(var16 + e / var15, 1.0F);
                if (var18 > var17) {
                    float x = var4 + var12 * var17;
                    float y = var5 + var13 * var17;
                    float z = var6 + var14 * var17;
                    float x2 = var4 + var12 * var18;
                    float y2 = var5 + var13 * var18;
                    float z2 = var6 + var14 * var18;
                    this.line(matrices, consumer, x, y, z, x2, y2, z2, color);
                }

                var16 = var18;
                var16 = Math.min(var16 + e2 / var15, 1.0F);
            }
        }
    }

    private Vector3f computeVector3f(float x1, float y1, float z1, float x2, float y2, float z2) {
        float var7 = x2 - x1;
        float var8 = y2 - y1;
        float var9 = z2 - z1;
        float var10 = MathHelper.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
        return new Vector3f(var7 / var10, var8 / var10, var9 / var10);
    }

    public void drawBox(float x, float y, float z, float maxX, float maxY, float maxZ, float c, Color d, WorldLineDepthMode worldLineDepthMode, float e) {
        Vec3d a = new Vec3d(x, y, z);
        Vec3d b = new Vec3d(maxX - x, maxY - y, maxZ - z);
        switch (worldLineDepthMode.ordinal()) {
            case 0:
                this.list2.add(new WorldQuad(a, b, d));
                break;
            case 1:
                this.list.add(new WorldBox(a, b, c, d));
                break;
            case 2:
                this.list3.add(new WorldLine(a, b, c, d, e));
        }
    }

    private void addQuad(
        MatrixStack matrices,
        BufferBuilder buffer,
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
        Color c
    ) {
        Entry matrix2 = matrices.peek();
        Matrix4f matrix = matrix2.getPositionMatrix();
        Vector3f vector3f = new Vector3f(0.0F, 0.0F, 1.0F);
        buffer.vertex(matrix, x, y, z)
            .color(c.getRed(), c.getGreen(), c.getBlue(), c.getAlpha())
            .normal(matrix2, vector3f.x, vector3f.y, vector3f.z);
        buffer.vertex(matrix, x2, y2, z2)
            .color(c.getRed(), c.getGreen(), c.getBlue(), c.getAlpha())
            .normal(matrix2, vector3f.x, vector3f.y, vector3f.z);
        buffer.vertex(matrix, x3, y3, z3)
            .color(c.getRed(), c.getGreen(), c.getBlue(), c.getAlpha())
            .normal(matrix2, vector3f.x, vector3f.y, vector3f.z);
        buffer.vertex(matrix, x4, y4, z4)
            .color(c.getRed(), c.getGreen(), c.getBlue(), c.getAlpha())
            .normal(matrix2, vector3f.x, vector3f.y, vector3f.z);
    }

    private void addQuad(List<WorldQuad> list2, Frustum frustum, MatrixStack matrices) {
        if (!list2.isEmpty()) {
            for (WorldQuad worldQuad : list2) {
                Box box = new Box(worldQuad.a, worldQuad.a.add(worldQuad.b));
                if (frustum.isVisible(box)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    Tessellator tessellator = Tessellator.getInstance();
                    BufferBuilder buffer = tessellator.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                    this.addQuad(worldQuad.a, worldQuad.b, matrices, buffer, worldQuad.c);
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private void id_10170(List<WorldBox> list, Frustum frustum, MatrixStack matrices) {
        if (!list.isEmpty()) {
            for (WorldBox worldBox : list) {
                Box box = new Box(worldBox.a, worldBox.a.add(worldBox.b));
                if (frustum.isVisible(box)) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                    Tessellator tessellator = Tessellator.getInstance();
                    BufferBuilder consumer = tessellator.begin(DrawMode.LINES, VertexFormats.LINES);
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
                    RenderSystem.lineWidth(worldBox.c);
                    this.id_10177(worldBox.a, worldBox.b, matrices, consumer, worldBox.d);
                    BufferRenderer.drawWithGlobalProgram(consumer.end());
                    RenderSystem.enableCull();
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }
}
