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

public final class TotemChamsRenderer {
    private static final ShaderProgramKey SHADER_PROGRAM_KEY = null;
    private static final ShaderProgramKey SHADER_PROGRAM_KEY2 = null;
    private static final ShaderProgramKey SHADER_PROGRAM_KEY3 = null;
    private static final ShaderProgramKey SHADER_PROGRAM_KEY4 = null;
    private static final Map MAP = new java.util.HashMap();
    private static final Map MAP2 = new java.util.HashMap();
    private static final Field FIELD = null;
    private static final Field FIELD2 = null;
    private SimpleFramebuffer simpleFramebuffer;
    private long id_0731 = -9223372036854775808L;
    private static final int id_0365 = 967540057;
    private static final int Cls_437 = 653626740;

    public TotemChamsRenderer() {
    }

    private TotemChamsVertexKey computeTotemChamsVertexKey(Entry entry, float x, float y, float z, Vec3d pos) {
        Vector3f vector3f = entry.getPositionMatrix().transformPosition(x, y, z, new Vector3f());
        double x2 = vector3f.x + pos.x;
        double y2 = vector3f.y + pos.y;
        double z2 = vector3f.z + pos.z;
        Vector2f vector2f = WorldToScreen.computeVector2f(x2, y2, z2);
        return !this.id_0739(vector2f)
            ? new TotemChamsVertexKey(x, y, z, this.id_0740(x, z), this.id_0741(y), true)
            : new TotemChamsVertexKey(x, y, z, this.id_0742(vector2f), this.id_0743(vector2f), true);
    }

    private void updateSimpleFramebuffer(int width, int height) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        block1: {
            if (this.simpleFramebuffer != null) {
                if (this.simpleFramebuffer.textureWidth == width) {
                    if (this.simpleFramebuffer.textureHeight == height) {
                        break block1;
                    }
                }

                this.simpleFramebuffer.resize(width, height);
            } else {
                this.simpleFramebuffer = new SimpleFramebuffer(width, height, false);
            }
        }
    }

    private ShaderProgramKey computeShaderProgramKey(TotemChamsStyle totemChamsStyle) {
        ShaderProgramKey shaderProgramKey3 = null;

        if (!totemChamsStyle.isLiquid()) {
            if (totemChamsStyle.isGlass()) {
                shaderProgramKey3 = SHADER_PROGRAM_KEY3;
            } else if (totemChamsStyle.isSmoke()) {
                shaderProgramKey3 = SHADER_PROGRAM_KEY4;
            } else {
                shaderProgramKey3 = SHADER_PROGRAM_KEY;
            }
        } else {
            shaderProgramKey3 = SHADER_PROGRAM_KEY2;
        }

        return shaderProgramKey3;
    }

    public void drawPlayerEntityModel(MatrixStack matrices, PlayerEntityModel playerEntityModel, TotemChamsStyle threadLocal) {
        if (threadLocal.isSolid()) {
            this.id_0753(matrices, playerEntityModel, threadLocal);
        } else if (threadLocal.isDetailed()) {
            this.drawModelPart(matrices, playerEntityModel, threadLocal);
        } else {
            if (threadLocal.isMirror() || threadLocal.isLiquid() || threadLocal.isGlass() || threadLocal.isSmoke()) {
                this.id_0757(matrices, playerEntityModel, threadLocal);
            }
        }
    }

    private void id_0757(MatrixStack matrices, PlayerEntityModel playerEntityModel, TotemChamsStyle threadLocal) {
        if (!this.id_0759()) {
            this.drawModelPart(matrices, playerEntityModel, threadLocal);
        } else {
            boolean var4 = !threadLocal.isThroughWalls();
            int layers = threadLocal.getLayers();
            ClientColor color = threadLocal.computeColor();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int i = 0; i < layers; i++) {
                float var8 = i * 0.011F;
                int value = Math.max(18, Math.round(threadLocal.getAlpha() / (1.0F + i * 0.95F)));
                this.drawModelPart(matrices, playerEntityModel.head, var4, var8, value, color, threadLocal);
                this.drawModelPart(matrices, playerEntityModel.body, var4, var8, value, color, threadLocal);
                this.drawModelPart(matrices, playerEntityModel.rightArm, var4, var8, value, color, threadLocal);
                this.drawModelPart(matrices, playerEntityModel.leftArm, var4, var8, value, color, threadLocal);
                this.drawModelPart(matrices, playerEntityModel.rightLeg, var4, var8, value, color, threadLocal);
                this.drawModelPart(matrices, playerEntityModel.leftLeg, var4, var8, value, color, threadLocal);
            }

            GL11.glDisable(2960);
        }
    }

    private float id_0742(Vector2f vector2f) {
        float scaledWidth = Math.max(1.0F, MinecraftClient.getInstance().getWindow().getScaledWidth());
        return MathHelper.clamp(vector2f.x / scaledWidth, 0.0F, 1.0F);
    }

    private void drawModelPart(MatrixStack matrices, ModelPart head, boolean var3, float var4, int value, ClientColor color, TotemChamsStyle threadLocal) {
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
                this.id_0766(entry, x, y, z, x2, y2, z2, var3, value, color, threadLocal);
            }

            for (ModelPart head2 : this.computeModelParts(head)) {
                this.drawModelPart(matrices, head2, var3, var4, value, color, threadLocal);
            }

            matrices.pop();
        }
    }

    private boolean id_0739(Vector2f vector2f) {
        return vector2f.x != 3.4028235E38F
            && vector2f.y != 3.4028235E38F
            && !Float.isNaN(vector2f.x)
            && !Float.isNaN(vector2f.y);
    }

    private void drawModelPart(MatrixStack matrices, ModelPart head, int color, int color2, boolean var5, float width, float var7) {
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
                this.id_0772(entry, x, y, z, x2, y2, z2, color, color2, var5, width);
            }

            for (ModelPart head2 : this.computeModelParts(head)) {
                this.drawModelPart(matrices, head2, color, color2, var5, width, var7);
            }

            matrices.pop();
        }
    }

    private List<Cuboid> computeCuboids(ModelPart head) {
        List map = (List)MAP.get(head);
        if (map != null) {
            return map;
        }

        if (FIELD == null) {
            return List.of();
        }

        try {
            List field = (List)FIELD.get(head);
            map = field != null && !field.isEmpty() ? List.copyOf(field) : List.of();
            MAP.put(head, map);
            return map;
        } catch (Exception exception) {
            return List.of();
        }
    }

    private void id_0779(Entry entry, float x, float y, float z, float x2, float y2, float z2, int color, boolean var9) {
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

    private float id_0743(Vector2f vector2f) {
        float scaledHeight = 0.0F;
        float var3 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        scaledHeight = Math.max(1.0F, MinecraftClient.getInstance().getWindow().getScaledHeight());
        var3 = MathHelper.clamp(1.0F - vector2f.y / scaledHeight, 0.0F, 1.0F);
        return var3;
    }

    public void updateSimpleFramebuffer() {
        if (this.simpleFramebuffer != null) {
            this.simpleFramebuffer.delete();
            this.simpleFramebuffer = null;
        }

        this.id_0731 = -9223372036854775808L;
    }

    private long id_0782(MinecraftClient client) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            long var2 = client.world != null ? client.world.getTime() : 0L;
            int var4 = Math.round(client.getRenderTickCounter().getTickDelta(false) * 10000.0F);
            return var2 << 16 ^ var4 & 65535L;
        }
    }

    private void id_0766(Entry entry, float x, float y, float z, float x2, float y2, float z2, boolean var8, int value, ClientColor color, TotemChamsStyle totemChamsStyle) {
        if (this.simpleFramebuffer != null && value > 0) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.getEntityRenderDispatcher().camera != null) {
                Vec3d pos = client.getEntityRenderDispatcher().camera.getPos();
                TotemChamsVertexKey totemChamsVertexKey = this.computeTotemChamsVertexKey(entry, x, y, z, pos);
                TotemChamsVertexKey totemChamsVertexKey2 = this.computeTotemChamsVertexKey(entry, x, y, z2, pos);
                TotemChamsVertexKey totemChamsVertexKey3 = this.computeTotemChamsVertexKey(entry, x, y2, z, pos);
                TotemChamsVertexKey totemChamsVertexKey4 = this.computeTotemChamsVertexKey(entry, x, y2, z2, pos);
                TotemChamsVertexKey totemChamsVertexKey5 = this.computeTotemChamsVertexKey(entry, x2, y, z, pos);
                TotemChamsVertexKey totemChamsVertexKey6 = this.computeTotemChamsVertexKey(entry, x2, y, z2, pos);
                TotemChamsVertexKey totemChamsVertexKey7 = this.computeTotemChamsVertexKey(entry, x2, y2, z, pos);
                TotemChamsVertexKey totemChamsVertexKey8 = this.computeTotemChamsVertexKey(entry, x2, y2, z2, pos);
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
                ShaderProgram shaderProgram = RenderSystem.setShader(this.computeShaderProgramKey(totemChamsStyle));
                this.id_0783(shaderProgram, color, totemChamsStyle);
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                Matrix4f positionMatrix = entry.getPositionMatrix();
                boolean var25 = false;
                var25 |= this.id_0784(buffer, positionMatrix, totemChamsVertexKey, totemChamsVertexKey5, totemChamsVertexKey6, totemChamsVertexKey2, value);
                var25 |= this.id_0784(buffer, positionMatrix, totemChamsVertexKey3, totemChamsVertexKey4, totemChamsVertexKey8, totemChamsVertexKey7, value);
                var25 |= this.id_0784(buffer, positionMatrix, totemChamsVertexKey, totemChamsVertexKey3, totemChamsVertexKey7, totemChamsVertexKey5, value);
                var25 |= this.id_0784(buffer, positionMatrix, totemChamsVertexKey2, totemChamsVertexKey6, totemChamsVertexKey8, totemChamsVertexKey4, value);
                var25 |= this.id_0784(buffer, positionMatrix, totemChamsVertexKey, totemChamsVertexKey2, totemChamsVertexKey4, totemChamsVertexKey3, value);
                var25 |= this.id_0784(buffer, positionMatrix, totemChamsVertexKey5, totemChamsVertexKey7, totemChamsVertexKey8, totemChamsVertexKey6, value);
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

    private boolean id_0759() {
        MinecraftClient client = MinecraftClient.getInstance();
        Framebuffer framebuffer = client.getFramebuffer();
        if (framebuffer == null) {
            return false;
        }

        long var3 = this.id_0782(client);
        if (this.simpleFramebuffer != null && this.id_0731 == var3) {
            return true;
        }

        this.updateSimpleFramebuffer(framebuffer.textureWidth, framebuffer.textureHeight);
        this.simpleFramebuffer.beginWrite(false);
        GL30.glBindFramebuffer(36008, framebuffer.fbo);
        GL30.glBlitFramebuffer(
            0,
            0,
            framebuffer.textureWidth,
            framebuffer.textureHeight,
            0,
            0,
            this.simpleFramebuffer.textureWidth,
            this.simpleFramebuffer.textureHeight,
            16384,
            9729
        );
        framebuffer.beginWrite(false);
        this.id_0731 = var3;
        return true;
    }

    private void drawModelPart(MatrixStack matrices, PlayerEntityModel playerEntityModel, TotemChamsStyle threadLocal) {
        boolean var4 = !threadLocal.isThroughWalls();
        ClientColor color3 = threadLocal.computeColor();
        int layers = threadLocal.getLayers();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int i = 0; i < layers; i++) {
            float var8 = i * 0.012F;
            int alpha = Math.max(8, Math.round(threadLocal.getAlpha() / (1.0F + i * 1.5F)));
            int alpha2 = Math.max(4, Math.round(threadLocal.id_0787() / (1.0F + i * 1.5F)));
            int color = new ClientColor(color3.getRed(), color3.getGreen(), color3.getBlue(), alpha).toArgb();
            int color2 = new ClientColor(color3.getRed(), color3.getGreen(), color3.getBlue(), alpha2).toArgb();
            this.drawModelPart(matrices, playerEntityModel.head, color, color2, var4, threadLocal.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.body, color, color2, var4, threadLocal.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.rightArm, color, color2, var4, threadLocal.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.leftArm, color, color2, var4, threadLocal.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.rightLeg, color, color2, var4, threadLocal.getLineWidth(), var8);
            this.drawModelPart(matrices, playerEntityModel.leftLeg, color, color2, var4, threadLocal.getLineWidth(), var8);
        }

        GL11.glDisable(2960);
    }

    private void drawModelPart(MatrixStack matrices, ModelPart head, int color, boolean var4, float var5) {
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
                this.id_0779(entry, x, y, z, x2, y2, z2, color, var4);
            }

            for (ModelPart head2 : this.computeModelParts(head)) {
                this.drawModelPart(matrices, head2, color, var4, var5);
            }

            matrices.pop();
        }
    }

    private List<ModelPart> computeModelParts(ModelPart head) {
        List map2 = (List)MAP2.get(head);
        if (map2 != null) {
            return map2;
        }

        if (FIELD2 == null) {
            return List.of();
        }

        try {
            Map map = (Map)id_0789(FIELD2, head);
            if (map != null && !map.isEmpty()) {
                ArrayList list = new ArrayList(map.size());

                for (Object object : map.values()) {
                    if (object instanceof ModelPart modelPart) {
                        list.add(modelPart);
                    }
                }

                map2 = list.isEmpty() ? List.of() : List.copyOf(list);
            } else {
                map2 = List.of();
            }

            MAP2.put(head, map2);
            return map2;
        } catch (Exception exception) {
            return List.of();
        }
    }

    private void id_0772(Entry entry, float x, float y, float z, float x2, float y2, float z2, int color, int color2, boolean var10, float width) {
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

    private void id_0753(MatrixStack matrices, PlayerEntityModel playerEntityModel, TotemChamsStyle threadLocal) {
        boolean var4 = !threadLocal.isThroughWalls();
        int layers = threadLocal.getLayers();
        ClientColor color2 = threadLocal.getColor();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int i = 0; i < layers; i++) {
            float var8 = i * 0.008F;
            int alpha = Math.max(4, Math.round(threadLocal.getAlpha() / (1.0F + i * 0.85F)));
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

    private void id_0783(ShaderProgram shaderProgram, ClientColor color, TotemChamsStyle totemChamsStyle) {
        if (shaderProgram != null) {
            if (shaderProgram.getUniform("TintColor") != null) {
                shaderProgram.getUniform("TintColor")
                    .set(
                        color.getRed() / 255.0F,
                        color.getGreen() / 255.0F,
                        color.getBlue() / 255.0F
                    );
            }

            if (shaderProgram.getUniform("TintStrength")
                != null) {
                shaderProgram.getUniform("TintStrength").set(totemChamsStyle.getTintStrength());
            }

            if (shaderProgram.getUniform("TintOpacity") != null) {
                shaderProgram.getUniform("TintOpacity").set(totemChamsStyle.getColorOpacity());
            }

            if (totemChamsStyle.isLiquid()) {
                if (shaderProgram.getUniform("Time") != null) {
                    shaderProgram.getUniform("Time")
                        .set((float)(System.nanoTime() / 1.0E9) * totemChamsStyle.getLiquidSpeed());
                }

                if (shaderProgram.getUniform("Distortion") != null) {
                    shaderProgram.getUniform("Distortion").set(totemChamsStyle.getLiquidDistortion());
                }
            }

            if (totemChamsStyle.isGlass()) {
                if (shaderProgram.getUniform("Time")
                    != null) {
                    shaderProgram.getUniform("Time").set((float)(System.nanoTime() / 1.0E9));
                }

                if (shaderProgram.getUniform(
                        "BlurSize"
                    )
                    != null) {
                    shaderProgram.getUniform("BlurSize").set(totemChamsStyle.getGlassBlur());
                }

                if (shaderProgram.getUniform("Refraction") != null) {
                    shaderProgram.getUniform("Refraction").set(totemChamsStyle.getGlassRefraction());
                }

                if (shaderProgram.getUniform("Brightness") != null) {
                    shaderProgram.getUniform("Brightness").set(totemChamsStyle.getGlassBrightness());
                }

                if (shaderProgram.getUniform("EnableChromatic") != null) {
                    shaderProgram.getUniform("EnableChromatic").set(totemChamsStyle.isGlassChromatic() ? 1 : 0);
                }
            }

            if (totemChamsStyle.isSmoke()) {
                ClientColor color2 = totemChamsStyle.id_0818();
                if (shaderProgram.getUniform("SmokeColor") != null) {
                    shaderProgram.getUniform("SmokeColor")
                        .set(
                            color2.getRed() / 255.0F,
                            color2.getGreen() / 255.0F,
                            color2.getBlue() / 255.0F
                        );
                }

                if (shaderProgram.getUniform("SmokeIntensity") != null) {
                    shaderProgram.getUniform("SmokeIntensity").set(totemChamsStyle.getSmokeIntensity());
                }

                if (shaderProgram.getUniform("Time") != null) {
                    shaderProgram.getUniform("Time")
                        .set((float)(System.nanoTime() / 1.0E9) * totemChamsStyle.getSmokeSpeed());
                }
            }
        }
    }

    private float id_0740(float x, float z) {
        float var3 = 0.0F;

        if (LauncherSession.isVerified()) {
            var3 = MathHelper.clamp(
                0.5F
                    + x * 0.36F
                    + z * 0.18F,
                0.0F,
                1.0F
            );
            return var3;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private boolean id_0784(BufferBuilder buffer, Matrix4f matrix, TotemChamsVertexKey totemChamsVertexKey, TotemChamsVertexKey totemChamsVertexKey2, TotemChamsVertexKey totemChamsVertexKey3, TotemChamsVertexKey totemChamsVertexKey4, int value) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (totemChamsVertexKey.valid() && totemChamsVertexKey2.valid() && totemChamsVertexKey3.valid() && totemChamsVertexKey4.valid()) {
            int argb = MathHelper.clamp(value, 0, 255) << 24 | 16777215;
            buffer.vertex(matrix, totemChamsVertexKey.x(), totemChamsVertexKey.y(), totemChamsVertexKey.z()).texture(totemChamsVertexKey3.u(), totemChamsVertexKey3.v()).color(argb);
            buffer.vertex(matrix, totemChamsVertexKey2.x(), totemChamsVertexKey2.y(), totemChamsVertexKey2.z()).texture(totemChamsVertexKey4.u(), totemChamsVertexKey4.v()).color(argb);
            buffer.vertex(matrix, totemChamsVertexKey3.x(), totemChamsVertexKey3.y(), totemChamsVertexKey3.z()).texture(totemChamsVertexKey.u(), totemChamsVertexKey.v()).color(argb);
            buffer.vertex(matrix, totemChamsVertexKey4.x(), totemChamsVertexKey4.y(), totemChamsVertexKey4.z()).texture(totemChamsVertexKey2.u(), totemChamsVertexKey2.v()).color(argb);
            return true;
        } else {
            return false;
        }
    }

    private float id_0741(float y) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return MathHelper.clamp(
            0.55F - y * 0.22F, 0.0F, 1.0F
        );
    }

    private void addLine(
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

    private static Object id_0789(Field field2, Object head) {
        try {
            return field2.get(head);
        } catch (IllegalAccessException varEx) {
            throw new RuntimeException(varEx);
        }
    }
}
