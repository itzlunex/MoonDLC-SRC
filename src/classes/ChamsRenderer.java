package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.model.ModelPart.Cuboid;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class ChamsRenderer {
    private static ShaderProgramKey mirrorShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("chams/mirror"), VertexFormats.POSITION_TEXTURE_COLOR).programKey;
    private static ShaderProgramKey liquidShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("chams/liquid"), VertexFormats.POSITION_TEXTURE_COLOR).programKey;
    private static ShaderProgramKey glassShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("chams/glass"), VertexFormats.POSITION_TEXTURE_COLOR).programKey;
    private static ShaderProgramKey smokeShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("chams/smoke"), VertexFormats.POSITION_TEXTURE_COLOR).programKey;
    private static Map map = new java.util.concurrent.ConcurrentHashMap<>();
    private static Map map2 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Field field;
    private static Field field2;
    public SimpleFramebuffer simpleFramebuffer;
    public long id_8873 = -9223372036854775808L;
    private static final int id_11403 = -1028137353;
    private static final int id_0951 = 260209363;

    public ChamsRenderer() {
    }

    public void id_8792(Entry entry, float x, float y, float z, float x2, float y2, float z2, boolean var8, int value, ClientColor color, PositionChamsStyle positionChamsStyle) {
        if (this.simpleFramebuffer != null && value > 0) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.getEntityRenderDispatcher().camera != null) {
                Vec3d pos = client.getEntityRenderDispatcher().camera.getPos();
                TotemChamsVertex totemChamsVertex = this.computeTotemChamsVertex(entry, x, y, z, pos);
                TotemChamsVertex totemChamsVertex2 = this.computeTotemChamsVertex(entry, x, y, z2, pos);
                TotemChamsVertex totemChamsVertex3 = this.computeTotemChamsVertex(entry, x, y2, z, pos);
                TotemChamsVertex totemChamsVertex4 = this.computeTotemChamsVertex(entry, x, y2, z2, pos);
                TotemChamsVertex totemChamsVertex5 = this.computeTotemChamsVertex(entry, x2, y, z, pos);
                TotemChamsVertex totemChamsVertex6 = this.computeTotemChamsVertex(entry, x2, y, z2, pos);
                TotemChamsVertex totemChamsVertex7 = this.computeTotemChamsVertex(entry, x2, y2, z, pos);
                TotemChamsVertex totemChamsVertex8 = this.computeTotemChamsVertex(entry, x2, y2, z2, pos);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableCull();
                if (!var8) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthFunc(515);
                }

                GL11.glEnable(32823);
                GL11.glPolygonOffset(-1.2F, -1.2F);
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, this.simpleFramebuffer.getColorAttachment());
                ShaderProgram shaderProgram = RenderSystem.setShader(this.computeShaderProgramKey(positionChamsStyle));
                this.id_11404(shaderProgram, color, positionChamsStyle);
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                Matrix4f positionMatrix = entry.getPositionMatrix();
                boolean var25 = false;
                var25 |= this.id_0466(buffer, positionMatrix, totemChamsVertex, totemChamsVertex5, totemChamsVertex6, totemChamsVertex2, value);
                var25 |= this.id_0466(buffer, positionMatrix, totemChamsVertex3, totemChamsVertex4, totemChamsVertex8, totemChamsVertex7, value);
                var25 |= this.id_0466(buffer, positionMatrix, totemChamsVertex, totemChamsVertex3, totemChamsVertex7, totemChamsVertex5, value);
                var25 |= this.id_0466(buffer, positionMatrix, totemChamsVertex2, totemChamsVertex6, totemChamsVertex8, totemChamsVertex4, value);
                var25 |= this.id_0466(buffer, positionMatrix, totemChamsVertex, totemChamsVertex2, totemChamsVertex4, totemChamsVertex3, value);
                var25 |= this.id_0466(buffer, positionMatrix, totemChamsVertex5, totemChamsVertex7, totemChamsVertex8, totemChamsVertex6, value);
                if (var25) {
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                } else {
                    BuiltBuffer endNullable = buffer.endNullable();
                    if (endNullable != null) {
                        endNullable.close();
                    }
                }

                RenderSystem.depthMask(true);
                GL11.glDisable(32823);
                GL11.glPolygonOffset(0.0F, 0.0F);
                if (var8) {
                    RenderSystem.depthFunc(515);
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    public TotemChamsVertex computeTotemChamsVertex(Entry entry, float x, float y, float z, Vec3d pos) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        Vector3f vector3f = entry.getPositionMatrix().transformPosition(x, y, z, new Vector3f());
        double x2 = vector3f.x + pos.x;
        double y2 = vector3f.y + pos.y;
        double z2 = vector3f.z + pos.z;
        Vector2f vector2f = WorldToScreen.computeVector2f(x2, y2, z2);
        return !this.id_8003(vector2f)
            ? new TotemChamsVertex(x, y, z, this.id_11405(x, z), this.id_11406(y), true)
            : new TotemChamsVertex(x, y, z, this.id_3765(vector2f), this.Cls_793(vector2f), true);
    }

    public void drawModelPart(MatrixStack matrices, ModelPart head, int color, int color2, boolean var5, float width, float var7) {
        if (head != null && !head.hidden && head.visible) {
            matrices.push();
            head.rotate(matrices);
            Entry entry = matrices.peek();

            for (Cuboid cuboid : this.computeCuboids(head)) {
                float x = cuboid.minX / 16.0F - var7;
                float y = cuboid.minY / 16.0F - var7;
                float z = cuboid.minZ / 16.0F - var7;
                float x2 = cuboid.maxX / 16.0F + var7;
                float y2 = cuboid.maxY / 16.0F + var7;
                float z2 = cuboid.maxZ / 16.0F + var7;
                this.id_8648(entry, x, y, z, x2, y2, z2, color, color2, var5, width);
            }

            for (ModelPart head2 : this.computeModelParts(head)) {
                this.drawModelPart(matrices, head2, color, color2, var5, width, var7);
            }

            matrices.pop();
        }
    }

    public ShaderProgramKey computeShaderProgramKey(PositionChamsStyle positionChamsStyle) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (positionChamsStyle.isLiquid()) {
            return liquidShader;
        } else if (positionChamsStyle.isGlass()) {
            return glassShader;
        } else {
            return positionChamsStyle.isSmoke() ? smokeShader : mirrorShader;
        }
    }

    public boolean id_8003(Vector2f vector2f) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return vector2f.x != 3.4028235E38F
                && vector2f.y != 3.4028235E38F
                && !Float.isNaN(vector2f.x)
                && !Float.isNaN(vector2f.y);
        }
    }

    public void drawPlayerEntityModel(MatrixStack matrices, PlayerEntityModel playerEntityModel, PositionChamsStyle threadLocal2) {
        if (threadLocal2.isSolid()) {
            this.id_11410(matrices, playerEntityModel, threadLocal2);
        } else if (threadLocal2.isDetailed()) {
            this.id_11412(matrices, playerEntityModel, threadLocal2);
        } else {
            if (threadLocal2.isMirror() || threadLocal2.isLiquid() || threadLocal2.isGlass() || threadLocal2.isSmoke()) {
                this.drawModelPart(matrices, playerEntityModel, threadLocal2);
            }
        }
    }

    public void updateSimpleFramebuffer() {
        if (this.simpleFramebuffer != null) {
            this.simpleFramebuffer.delete();
            this.simpleFramebuffer = null;
        }

        this.id_8873 = -9223372036854775808L;
    }

    public boolean id_11272() {
        MinecraftClient client = MinecraftClient.getInstance();
        Framebuffer framebuffer = client.getFramebuffer();
        if (framebuffer == null) {
            return false;
        }

        long var3 = this.id_11415(client);
        if (this.simpleFramebuffer != null && this.id_8873 == var3) {
            return true;
        }

        this.updateSimpleFramebuffer(framebuffer.textureWidth, framebuffer.textureHeight);
        this.simpleFramebuffer.beginWrite(false);
        GL30.glBindFramebuffer(36008, framebuffer.fbo);
        GL30.glBlitFramebuffer(
            0, 0, framebuffer.textureWidth, framebuffer.textureHeight, 0, 0, this.simpleFramebuffer.textureWidth, this.simpleFramebuffer.textureHeight, 16384, 9729
        );
        framebuffer.beginWrite(false);
        this.id_8873 = var3;
        return true;
    }

    public float id_3765(Vector2f vector2f) {
        float scaledWidth = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        scaledWidth = Math.max(1.0F, MinecraftClient.getInstance().getWindow().getScaledWidth());
        return MathHelper.clamp(vector2f.x / scaledWidth, 0.0F, 1.0F);
    }

    public boolean id_0466(BufferBuilder buffer, Matrix4f matrix, TotemChamsVertex totemChamsVertex, TotemChamsVertex totemChamsVertex2, TotemChamsVertex totemChamsVertex3, TotemChamsVertex totemChamsVertex4, int value) {
        int argb = 0;
        boolean var9 = false;

        block1: {
            if (totemChamsVertex.valid()) {
                if (totemChamsVertex2.valid()) {
                    if (totemChamsVertex3.valid()) {
                        if (totemChamsVertex4.valid()) {
                            argb = MathHelper.clamp(value, 0, 255) << 24
                                | 16777215;
                            buffer.vertex(matrix, totemChamsVertex.x(), totemChamsVertex.y(), totemChamsVertex.z()).texture(totemChamsVertex3.u(), totemChamsVertex3.v()).color(argb);
                            buffer.vertex(matrix, totemChamsVertex2.x(), totemChamsVertex2.y(), totemChamsVertex2.z()).texture(totemChamsVertex4.u(), totemChamsVertex4.v()).color(argb);
                            buffer.vertex(matrix, totemChamsVertex3.x(), totemChamsVertex3.y(), totemChamsVertex3.z()).texture(totemChamsVertex.u(), totemChamsVertex.v()).color(argb);
                            buffer.vertex(matrix, totemChamsVertex4.x(), totemChamsVertex4.y(), totemChamsVertex4.z()).texture(totemChamsVertex2.u(), totemChamsVertex2.v()).color(argb);
                            var9 = true;
                            break block1;
                        }
                    }
                }
            }

            var9 = false;
        }

        return var9;
    }

    public void addLine(
        BufferBuilder buffer, Entry entry, float x, float y, float z, float x2, float y2, float z2, int red, int green, int blue, int alpha
    ) {
        float var13 = x2 - x;
        float var14 = y2 - y;
        float var15 = z2 - z;
        float var16 = (float)Math.sqrt(var13 * var13 + var14 * var14 + var15 * var15);
        if (var16 != 0.0F) {
            Vector3f vector3f = entry.transformNormal(var13 / var16, var14 / var16, var15 / var16, new Vector3f());
            Matrix4f matrix = entry.getPositionMatrix();
            buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha).normal(vector3f.x, vector3f.y, vector3f.z);
            buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha).normal(vector3f.x, vector3f.y, vector3f.z);
        }
    }

    public float Cls_793(Vector2f vector2f) {
        float scaledHeight = 0.0F;
        float var3 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        scaledHeight = Math.max(1.0F, MinecraftClient.getInstance().getWindow().getScaledHeight());
        var3 = MathHelper.clamp(1.0F - vector2f.y / scaledHeight, 0.0F, 1.0F);
        return var3;
    }

    public void drawModelPart(MatrixStack matrices, ModelPart head, int color, boolean var4, float var5) {
        if (head != null && !head.hidden && head.visible) {
            matrices.push();
            head.rotate(matrices);
            Entry entry = matrices.peek();

            for (Cuboid cuboid : this.computeCuboids(head)) {
                float x = cuboid.minX / 16.0F - var5;
                float y = cuboid.minY / 16.0F - var5;
                float z = cuboid.minZ / 16.0F - var5;
                float x2 = cuboid.maxX / 16.0F + var5;
                float y2 = cuboid.maxY / 16.0F + var5;
                float z2 = cuboid.maxZ / 16.0F + var5;
                this.id_11417(entry, x, y, z, x2, y2, z2, color, var4);
            }

            for (ModelPart head2 : this.computeModelParts(head)) {
                this.drawModelPart(matrices, head2, color, var4, var5);
            }

            matrices.pop();
        }
    }

    public void drawModelPart(MatrixStack matrices, ModelPart head, boolean var3, float var4, int value, ClientColor color, PositionChamsStyle threadLocal2) {
        if (head != null && !head.hidden && head.visible) {
            matrices.push();
            head.rotate(matrices);
            Entry entry = matrices.peek();

            for (Cuboid cuboid : this.computeCuboids(head)) {
                float x = cuboid.minX / 16.0F - var4;
                float y = cuboid.minY / 16.0F - var4;
                float z = cuboid.minZ / 16.0F - var4;
                float x2 = cuboid.maxX / 16.0F + var4;
                float y2 = cuboid.maxY / 16.0F + var4;
                float z2 = cuboid.maxZ / 16.0F + var4;
                this.id_8792(entry, x, y, z, x2, y2, z2, var3, value, color, threadLocal2);
            }

            for (ModelPart head2 : this.computeModelParts(head)) {
                this.drawModelPart(matrices, head2, var3, var4, value, color, threadLocal2);
            }

            matrices.pop();
        }
    }

    public void id_8648(Entry entry, float x, float y, float z, float x2, float y2, float z2, int color, int color2, boolean var10, float width) {
        int alpha2 = color >> 24 & 0xFF;
        int red2 = color >> 16 & 0xFF;
        int green2 = color >> 8 & 0xFF;
        int blue2 = color & 0xFF;
        int alpha = color2 >> 24 & 0xFF;
        int red = color2 >> 16 & 0xFF;
        int green = color2 >> 8 & 0xFF;
        int blue = color2 & 0xFF;
        Matrix4f matrix = entry.getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var10) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        GL11.glEnable(32823);
        GL11.glPolygonOffset(-1.0F, -1.0F);
        RenderSystem.depthMask(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.depthMask(true);
        if (width > 0.0F) {
            GL11.glPolygonOffset(-2.0F, -2.0F);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
            RenderSystem.lineWidth(width);
            BufferBuilder buffer2 = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
            this.addLine(buffer2, entry, x, y, z, x2, y, z, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x2, y, z, x2, y, z2, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x2, y, z2, x, y, z2, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x, y, z2, x, y, z, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x, y2, z, x2, y2, z, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x2, y2, z, x2, y2, z2, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x2, y2, z2, x, y2, z2, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x, y2, z2, x, y2, z, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x, y, z, x, y2, z, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x2, y, z, x2, y2, z, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x2, y, z2, x2, y2, z2, red2, green2, blue2, alpha2);
            this.addLine(buffer2, entry, x, y, z2, x, y2, z2, red2, green2, blue2, alpha2);
            BufferRenderer.drawWithGlobalProgram(buffer2.end());
            RenderSystem.lineWidth(1.0F);
            GL11.glDisable(2848);
            GL11.glDisable(32823);
            GL11.glPolygonOffset(0.0F, 0.0F);
        }

        if (var10) {
            RenderSystem.depthFunc(515);
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void drawModelPart(MatrixStack matrices, PlayerEntityModel playerEntityModel, PositionChamsStyle threadLocal2) {
        if (!this.id_11272()) {
            this.id_11412(matrices, playerEntityModel, threadLocal2);
        } else {
            boolean var4 = !threadLocal2.isThroughWalls();
            int layers = threadLocal2.getLayers();
            ClientColor color = threadLocal2.computeColor();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int i = 0; i < layers; i++) {
                float var8 = i * 0.011F;
                int value = Math.max(18, Math.round(threadLocal2.getAlpha() / (1.0F + i * 0.95F)));
                this.drawModelPart(matrices, playerEntityModel.head, var4, var8, value, color, threadLocal2);
                this.drawModelPart(matrices, playerEntityModel.body, var4, var8, value, color, threadLocal2);
                this.drawModelPart(matrices, playerEntityModel.rightArm, var4, var8, value, color, threadLocal2);
                this.drawModelPart(matrices, playerEntityModel.leftArm, var4, var8, value, color, threadLocal2);
                this.drawModelPart(matrices, playerEntityModel.rightLeg, var4, var8, value, color, threadLocal2);
                this.drawModelPart(matrices, playerEntityModel.leftLeg, var4, var8, value, color, threadLocal2);
            }

            GL11.glDisable(2960);
        }
    }

    public List<Cuboid> computeCuboids(ModelPart head) {
        List map2 = (List)map.get(head);
        if (map2 != null) {
            return map2;
        }

        if (field == null) {
            return List.of();
        }

        try {
            List field2 = (List)field.get(head);
            map2 = field2 != null && !field2.isEmpty() ? List.copyOf(field2) : List.of();
            map.put(head, map2);
            return map2;
        } catch (Exception exception) {
            return List.of();
        }
    }

    public void id_11417(Entry entry, float x, float y, float z, float x2, float y2, float z2, int color, boolean var9) {
        int alpha = color >> 24 & 0xFF;
        int red = color >> 16 & 0xFF;
        int green = color >> 8 & 0xFF;
        int blue = color & 0xFF;
        Matrix4f matrix = entry.getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var9) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        RenderSystem.depthMask(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.depthMask(true);
        if (!var9) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public List<ModelPart> computeModelParts(ModelPart head) {
        List map22 = (List)map2.get(head);
        if (map22 != null) {
            return map22;
        }

        if (field2 == null) {
            return List.of();
        }

        try {
            Map map = (Map)id_11424(field2, head);
            if (map != null && !map.isEmpty()) {
                ArrayList list = new ArrayList(map.size());

                for (Object object : map.values()) {
                    if (object instanceof ModelPart modelPart) {
                        list.add(modelPart);
                    }
                }

                map22 = list.isEmpty() ? List.of() : List.copyOf(list);
            } else {
                map22 = List.of();
            }

            map2.put(head, map22);
            return map22;
        } catch (Exception exception) {
            return List.of();
        }
    }

    public void id_11410(MatrixStack matrices, PlayerEntityModel playerEntityModel, PositionChamsStyle threadLocal2) {
        boolean var4 = !threadLocal2.isThroughWalls();
        int layers = threadLocal2.getLayers();
        ClientColor color2 = threadLocal2.getColor();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int i = 0; i < layers; i++) {
            float var8 = i * 0.008F;
            int alpha = Math.max(4, Math.round(threadLocal2.getAlpha() / (1.0F + i * 0.85F)));
            int color = new ClientColor(color2.getRed(), color2.getGreen(), color2.getBlue(), alpha).toArgb();
            this.drawModelPart(matrices, playerEntityModel.head, color, var4, var8);
            this.drawModelPart(matrices, playerEntityModel.body, color, var4, var8);
            this.drawModelPart(matrices, playerEntityModel.rightArm, color, var4, var8);
            this.drawModelPart(matrices, playerEntityModel.leftArm, color, var4, var8);
            this.drawModelPart(matrices, playerEntityModel.rightLeg, color, var4, var8);
            this.drawModelPart(matrices, playerEntityModel.leftLeg, color, var4, var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11412(MatrixStack matrices, PlayerEntityModel playerEntityModel, PositionChamsStyle threadLocal2) {
        boolean var4 = !threadLocal2.isThroughWalls();
        ClientColor color3 = threadLocal2.computeColor();
        int layers = threadLocal2.getLayers();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int i = 0; i < layers; i++) {
            float var8 = i * 0.012F;
            int alpha = Math.max(8, Math.round(threadLocal2.getAlpha() / (1.0F + i * 1.5F)));
            int alpha2 = Math.max(4, Math.round(threadLocal2.id_11426() / (1.0F + i * 1.5F)));
            int color = new ClientColor(color3.getRed(), color3.getGreen(), color3.getBlue(), alpha).toArgb();
            int color2 = new ClientColor(color3.getRed(), color3.getGreen(), color3.getBlue(), alpha2).toArgb();
            this.drawModelPart(matrices, playerEntityModel.head, color, color2, var4, threadLocal2.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.body, color, color2, var4, threadLocal2.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.rightArm, color, color2, var4, threadLocal2.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.leftArm, color, color2, var4, threadLocal2.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.rightLeg, color, color2, var4, threadLocal2.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.leftLeg, color, color2, var4, threadLocal2.getLineWidth(), var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11404(ShaderProgram shaderProgram, ClientColor color, PositionChamsStyle positionChamsStyle) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (shaderProgram != null) {
            if (shaderProgram.getUniform("TintColor") != null) {
                shaderProgram.getUniform("TintColor")
                    .set(
                        color.getRed() / 255.0F,
                        color.getGreen() / 255.0F,
                        color.getBlue() / 255.0F
                    );
            }

            if (shaderProgram.getUniform("TintStrength") != null) {
                shaderProgram.getUniform("TintStrength")
                    .set(positionChamsStyle.getTintStrength());
            }

            if (shaderProgram.getUniform("TintOpacity")
                != null) {
                shaderProgram.getUniform("TintOpacity").set(positionChamsStyle.getColorOpacity());
            }

            if (positionChamsStyle.isLiquid()) {
                if (shaderProgram.getUniform(
                        "Time"
                    )
                    != null) {
                    shaderProgram.getUniform("Time")
                        .set((float)(System.nanoTime() / 1.0E9) * positionChamsStyle.getLiquidSpeed());
                }

                if (shaderProgram.getUniform("Distortion") != null) {
                    shaderProgram.getUniform("Distortion").set(positionChamsStyle.getLiquidDistortion());
                }
            }

            if (positionChamsStyle.isGlass()) {
                if (shaderProgram.getUniform("Time") != null) {
                    shaderProgram.getUniform(
                            "Time"
                        ).set((float)(System.nanoTime() / 1.0E9));
                }

                if (shaderProgram.getUniform("BlurSize") != null) {
                    shaderProgram.getUniform("BlurSize").set(positionChamsStyle.getGlassBlur());
                }

                if (shaderProgram.getUniform(
                        "Refraction"
                    )
                    != null) {
                    shaderProgram.getUniform("Refraction").set(positionChamsStyle.getGlassRefraction());
                }

                if (shaderProgram.getUniform("Brightness") != null) {
                    shaderProgram.getUniform(
                            "Brightness"
                        )
                        .set(positionChamsStyle.getGlassBrightness());
                }

                if (shaderProgram.getUniform("EnableChromatic") != null) {
                    shaderProgram.getUniform("EnableChromatic").set(positionChamsStyle.isGlassChromatic() ? 1 : 0);
                }
            }

            if (positionChamsStyle.isSmoke()) {
                ClientColor color2 = positionChamsStyle.id_9600();
                if (shaderProgram.getUniform("SmokeColor") != null) {
                    shaderProgram.getUniform("SmokeColor")
                        .set(
                            color2.getRed() / 255.0F,
                            color2.getGreen() / 255.0F,
                            color2.getBlue() / 255.0F
                        );
                }

                if (shaderProgram.getUniform(
                        "SmokeIntensity"
                    )
                    != null) {
                    shaderProgram.getUniform("SmokeIntensity").set(positionChamsStyle.getSmokeIntensity());
                }

                if (shaderProgram.getUniform("Time") != null) {
                    shaderProgram.getUniform("Time")
                        .set((float)(System.nanoTime() / 1.0E9) * positionChamsStyle.getSmokeSpeed());
                }
            }
        }
    }

    public float id_11405(float x, float z) {
        return MathHelper.clamp(
            0.5F
                + x * 0.36F
                + z * 0.18F,
            0.0F,
            1.0F
        );
    }

    public void updateSimpleFramebuffer(int width, int height) {
        block1: {
            if (this.simpleFramebuffer == null) {
                this.simpleFramebuffer = new SimpleFramebuffer(width, height, false);
            } else {
                if (this.simpleFramebuffer.textureWidth == width) {
                    if (this.simpleFramebuffer.textureHeight == height) {
                        break block1;
                    }
                }

                this.simpleFramebuffer.resize(width, height);
            }
        }
    }

    public float id_11406(float y) {
        return MathHelper.clamp(
            0.55F
                - y * 0.22F,
            0.0F,
            1.0F
        );
    }

    public long id_11415(MinecraftClient client) {
        long var2 = client.world != null ? client.world.getTime() : 0L;
        int var4 = Math.round(client.getRenderTickCounter().getTickDelta(false) * 10000.0F);
        return var2 << 16 ^ var4 & 65535L;
    }

    private static Object id_11424(Field field2, Object head) {
        try {
            return field2.get(head);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
