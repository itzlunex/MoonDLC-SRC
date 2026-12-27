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

public final class Cls_805 {
    private static ShaderProgramKey id_11399 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/mirror"), VertexFormats.POSITION_TEXTURE_COLOR).id_10025;
    private static ShaderProgramKey id_9765 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/liquid"), VertexFormats.POSITION_TEXTURE_COLOR).id_10025;
    private static ShaderProgramKey id_11400 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/glass"), VertexFormats.POSITION_TEXTURE_COLOR).id_10025;
    private static ShaderProgramKey id_6457 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/smoke"), VertexFormats.POSITION_TEXTURE_COLOR).id_10025;
    private static Map id_8473 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Map id_11401 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Field id_11361;
    private static Field id_0519;
    public SimpleFramebuffer id_11402;
    public long id_8873 = -9223372036854775808L;
    private static final int id_11403 = -1028137353;
    private static final int id_0951 = 260209363;

    public Cls_805() {
    }

    private static int id_10354(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static GlUniform id_2821(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static GlUniform id_7324(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    public void id_8792(Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, int var9, Cls_349 var10, Cls_833 var11) {
        if (this.id_11402 != null && var9 > 0) {
            MinecraftClient var12 = MinecraftClient.getInstance();
            if (var12.getEntityRenderDispatcher().camera != null) {
                Vec3d var13 = var12.getEntityRenderDispatcher().camera.getPos();
                Cls_243 var14 = this.Cls_081(var1, var2, var3, var4, var13);
                Cls_243 var15 = this.Cls_081(var1, var2, var3, var7, var13);
                Cls_243 var16 = this.Cls_081(var1, var2, var6, var4, var13);
                Cls_243 var17 = this.Cls_081(var1, var2, var6, var7, var13);
                Cls_243 var18 = this.Cls_081(var1, var5, var3, var4, var13);
                Cls_243 var19 = this.Cls_081(var1, var5, var3, var7, var13);
                Cls_243 var20 = this.Cls_081(var1, var5, var6, var4, var13);
                Cls_243 var21 = this.Cls_081(var1, var5, var6, var7, var13);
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
                RenderSystem.setShaderTexture(0, this.id_11402.getColorAttachment());
                ShaderProgram var22 = RenderSystem.setShader(this.id_10305(var11));
                this.id_11404(var22, var10, var11);
                BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                Matrix4f var24 = var1.getPositionMatrix();
                boolean var25 = false;
                var25 |= this.id_0466(var23, var24, var14, var18, var19, var15, var9);
                var25 |= this.id_0466(var23, var24, var16, var17, var21, var20, var9);
                var25 |= this.id_0466(var23, var24, var14, var16, var20, var18, var9);
                var25 |= this.id_0466(var23, var24, var15, var19, var21, var17, var9);
                var25 |= this.id_0466(var23, var24, var14, var15, var17, var16, var9);
                var25 |= this.id_0466(var23, var24, var18, var20, var21, var19, var9);
                if (var25) {
                    BufferRenderer.drawWithGlobalProgram(var23.end());
                } else {
                    BuiltBuffer var26 = var23.endNullable();
                    if (var26 != null) {
                        var26.close();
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

    private static String Cls_078(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_0864(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_4808(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    public Cls_243 Cls_081(Entry var1, float var2, float var3, float var4, Vec3d var5) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Vector3f var6 = var1.getPositionMatrix().transformPosition(var2, var3, var4, new Vector3f());
        double var7 = var6.x + var5.x;
        double var9 = var6.y + var5.y;
        double var11 = var6.z + var5.z;
        Vector2f var13 = Cls_047.id_0701(var7, var9, var11);
        return !this.id_8003(var13)
            ? new Cls_243(var2, var3, var4, this.id_11405(var2, var4), this.id_11406(var3), true)
            : new Cls_243(var2, var3, var4, this.id_3765(var13), this.Cls_793(var13), true);
    }

    public void id_8118(MatrixStack var1, ModelPart var2, int var3, int var4, boolean var5, float var6, float var7) {
        if (var2 != null && !var2.hidden && var2.visible) {
            var1.push();
            var2.rotate(var1);
            Entry var8 = var1.peek();

            for (Cuboid var10 : this.id_11407(var2)) {
                float var11 = var10.minX / 16.0F - var7;
                float var12 = var10.minY / 16.0F - var7;
                float var13 = var10.minZ / 16.0F - var7;
                float var14 = var10.maxX / 16.0F + var7;
                float var15 = var10.maxY / 16.0F + var7;
                float var16 = var10.maxZ / 16.0F + var7;
                this.id_8648(var8, var11, var12, var13, var14, var15, var16, var3, var4, var5, var6);
            }

            for (ModelPart var18 : this.Cls_556(var2)) {
                this.id_8118(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.pop();
        }
    }

    public ShaderProgramKey id_10305(Cls_833 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.id_11408()) {
            return id_9765;
        } else if (var1.id_11409()) {
            return id_11400;
        } else {
            return var1.id_10273() ? id_6457 : id_11399;
        }
    }

    private static float id_7436(Cls_349 var0) {
        return var0.id_0352();
    }

    private static String id_0548(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static GlUniform id_0536(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static int id_7992(int var0) {
        return Integer.reverse(var0);
    }

    public boolean id_8003(Vector2f var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.x != 3.4028235E38F
                && var1.y != 3.4028235E38F
                && !Float.isNaN(var1.x)
                && !Float.isNaN(var1.y);
        }
    }

    private static void id_10069(GlUniform var0, int var1) {
        var0.set(var1);
    }

    public void id_8741(MatrixStack var1, PlayerEntityModel var2, Cls_833 var3) {
        if (var3.id_7934()) {
            this.id_11410(var1, var2, var3);
        } else if (var3.id_11411()) {
            this.id_11412(var1, var2, var3);
        } else {
            if (var3.id_11413() || var3.id_11408() || var3.id_11409() || var3.id_10273()) {
                this.id_11414(var1, var2, var3);
            }
        }
    }

    public void id_10106() {
        if (this.id_11402 != null) {
            this.id_11402.delete();
            this.id_11402 = null;
        }

        this.id_8873 = -9223372036854775808L;
    }

    public boolean id_11272() {
        MinecraftClient var1 = MinecraftClient.getInstance();
        Framebuffer var2 = var1.getFramebuffer();
        if (var2 == null) {
            return false;
        }

        long var3 = this.id_11415(var1);
        if (this.id_11402 != null && this.id_8873 == var3) {
            return true;
        }

        this.Cls_043(var2.textureWidth, var2.textureHeight);
        this.id_11402.beginWrite(false);
        GL30.glBindFramebuffer(36008, var2.fbo);
        GL30.glBlitFramebuffer(
            0, 0, var2.textureWidth, var2.textureHeight, 0, 0, this.id_11402.textureWidth, this.id_11402.textureHeight, 16384, 9729
        );
        var2.beginWrite(false);
        this.id_8873 = var3;
        return true;
    }

    public float id_3765(Vector2f var1) {
        float var2 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var2 = Math.max(1.0F, MinecraftClient.getInstance().getWindow().getScaledWidth());
        return MathHelper.clamp(var1.x / var2, 0.0F, 1.0F);
    }

    public boolean id_0466(BufferBuilder var1, Matrix4f var2, Cls_243 var3, Cls_243 var4, Cls_243 var5, Cls_243 var6, int var7) {
        int var8 = 0;
        boolean var9 = false;

        block1: {
            if (var3.valid()) {
                if (var4.valid()) {
                    if (var5.valid()) {
                        if (var6.valid()) {
                            var8 = MathHelper.clamp(var7, 0, 255) << (24)
                                | 16777215;
                            var1.vertex(var2, var3.x(), var3.y(), var3.z()).texture(var5.u(), var5.v()).color(var8);
                            var1.vertex(var2, var4.x(), var4.y(), var4.z()).texture(var6.u(), var6.v()).color(var8);
                            var1.vertex(var2, var5.x(), var5.y(), var5.z()).texture(var3.u(), var3.v()).color(var8);
                            var1.vertex(var2, var6.x(), var6.y(), var6.z()).texture(var4.u(), var4.v()).color(var8);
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

    public void id_2208(
        BufferBuilder var1, Entry var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12
    ) {
        float var13 = var6 - var3;
        float var14 = var7 - var4;
        float var15 = var8 - var5;
        float var16 = (float)Math.sqrt(var13 * var13 + var14 * var14 + var15 * var15);
        if (var16 != 0.0F) {
            Vector3f var17 = var2.transformNormal(var13 / var16, var14 / var16, var15 / var16, new Vector3f());
            Matrix4f var18 = var2.getPositionMatrix();
            var1.vertex(var18, var3, var4, var5).color(var9, var10, var11, var12).normal(var17.x, var17.y, var17.z);
            var1.vertex(var18, var6, var7, var8).color(var9, var10, var11, var12).normal(var17.x, var17.y, var17.z);
        }
    }

    public float Cls_793(Vector2f var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = Math.max(1.0F, MinecraftClient.getInstance().getWindow().getScaledHeight());
        var3 = MathHelper.clamp(1.0F - var1.y / var2, 0.0F, 1.0F);
        return var3;
    }

    private static String[] id_9292(String var0) {
        return var0.split("\u0002\u0016", -1);
    }

    private static int id_5489(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public void id_11416(MatrixStack var1, ModelPart var2, int var3, boolean var4, float var5) {
        if (var2 != null && !var2.hidden && var2.visible) {
            var1.push();
            var2.rotate(var1);
            Entry var6 = var1.peek();

            for (Cuboid var8 : this.id_11407(var2)) {
                float var9 = var8.minX / 16.0F - var5;
                float var10 = var8.minY / 16.0F - var5;
                float var11 = var8.minZ / 16.0F - var5;
                float var12 = var8.maxX / 16.0F + var5;
                float var13 = var8.maxY / 16.0F + var5;
                float var14 = var8.maxZ / 16.0F + var5;
                this.id_11417(var6, var9, var10, var11, var12, var13, var14, var3, var4);
            }

            for (ModelPart var16 : this.Cls_556(var2)) {
                this.id_11416(var1, var16, var3, var4, var5);
            }

            var1.pop();
        }
    }

    public void id_11419(MatrixStack var1, ModelPart var2, boolean var3, float var4, int var5, Cls_349 var6, Cls_833 var7) {
        if (var2 != null && !var2.hidden && var2.visible) {
            var1.push();
            var2.rotate(var1);
            Entry var8 = var1.peek();

            for (Cuboid var10 : this.id_11407(var2)) {
                float var11 = var10.minX / 16.0F - var4;
                float var12 = var10.minY / 16.0F - var4;
                float var13 = var10.minZ / 16.0F - var4;
                float var14 = var10.maxX / 16.0F + var4;
                float var15 = var10.maxY / 16.0F + var4;
                float var16 = var10.maxZ / 16.0F + var4;
                this.id_8792(var8, var11, var12, var13, var14, var15, var16, var3, var5, var6, var7);
            }

            for (ModelPart var18 : this.Cls_556(var2)) {
                this.id_11419(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.pop();
        }
    }

    public void id_8648(Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, boolean var10, float var11) {
        int var12 = var8 >> 24 & 0xFF;
        int var13 = var8 >> 16 & 0xFF;
        int var14 = var8 >> 8 & 0xFF;
        int var15 = var8 & 0xFF;
        int var16 = var9 >> 24 & 0xFF;
        int var17 = var9 >> 16 & 0xFF;
        int var18 = var9 >> 8 & 0xFF;
        int var19 = var9 & 0xFF;
        Matrix4f var20 = var1.getPositionMatrix();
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
        BufferBuilder var21 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var21.vertex(var20, var2, var3, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var3, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var3, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var3, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var6, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var6, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var6, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var6, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var3, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var6, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var6, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var3, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var3, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var3, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var6, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var6, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var3, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var3, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var6, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var2, var6, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var3, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var6, var4).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var6, var7).color(var17, var18, var19, var16);
        var21.vertex(var20, var5, var3, var7).color(var17, var18, var19, var16);
        BufferRenderer.drawWithGlobalProgram(var21.end());
        RenderSystem.depthMask(true);
        if (var11 > 0.0F) {
            GL11.glPolygonOffset(-2.0F, -2.0F);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
            RenderSystem.lineWidth(var11);
            BufferBuilder var22 = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
            this.id_2208(var22, var1, var2, var3, var4, var5, var3, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var4, var5, var3, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var7, var2, var3, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var7, var2, var3, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var6, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var6, var4, var5, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var6, var7, var2, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var6, var7, var2, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var4, var2, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var7, var5, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var7, var2, var6, var7, var13, var14, var15, var12);
            BufferRenderer.drawWithGlobalProgram(var22.end());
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

    public void id_11414(MatrixStack var1, PlayerEntityModel var2, Cls_833 var3) {
        if (!this.id_11272()) {
            this.id_11412(var1, var2, var3);
        } else {
            boolean var4 = !var3.id_11420();
            int var5 = var3.id_0368();
            Cls_349 var6 = var3.id_11421();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int var7 = 0; var7 < var5; var7++) {
                float var8 = var7 * 0.011F;
                int var9 = Math.max(18, Math.round(var3.id_11422() / (1.0F + var7 * 0.95F)));
                this.id_11419(var1, var2.head, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.body, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.rightArm, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.leftArm, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.rightLeg, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.leftLeg, var4, var8, var9, var6, var3);
            }

            GL11.glDisable(2960);
        }
    }

    public List<Cuboid> id_11407(ModelPart var1) {
        List var2 = (List)id_8473.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_11361 == null) {
            return List.of();
        }

        try {
            List var3 = (List)id_11361.get(var1);
            var2 = var3 != null && !var3.isEmpty() ? List.copyOf(var3) : List.of();
            id_8473.put(var1, var2);
            return var2;
        } catch (Exception var6) {
            return List.of();
        }
    }

    public void id_11417(Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, boolean var9) {
        int var10 = var8 >> 24 & 0xFF;
        int var11 = var8 >> 16 & 0xFF;
        int var12 = var8 >> 8 & 0xFF;
        int var13 = var8 & 0xFF;
        Matrix4f var14 = var1.getPositionMatrix();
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
        BufferBuilder var15 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var15.vertex(var14, var2, var3, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var3, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var3, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var3, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var6, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var6, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var6, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var6, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var3, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var6, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var6, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var3, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var3, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var3, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var6, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var6, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var3, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var3, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var6, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var2, var6, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var3, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var6, var4).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var6, var7).color(var11, var12, var13, var10);
        var15.vertex(var14, var5, var3, var7).color(var11, var12, var13, var10);
        BufferRenderer.drawWithGlobalProgram(var15.end());
        RenderSystem.depthMask(true);
        if (!var9) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public List<ModelPart> Cls_556(ModelPart var1) {
        List var2 = (List)id_11401.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0519 == null) {
            return List.of();
        }

        try {
            Map var3 = (Map)id_11424(id_0519, var1);
            if (var3 != null && !var3.isEmpty()) {
                ArrayList var4 = new ArrayList(var3.size());

                for (Object var6 : var3.values()) {
                    if (var6 instanceof ModelPart var7) {
                        var4.add(var7);
                    }
                }

                var2 = var4.isEmpty() ? List.of() : id_11425(var4);
            } else {
                var2 = List.of();
            }

            id_11401.put(var1, var2);
            return var2;
        } catch (Exception var10) {
            return List.of();
        }
    }

    public void id_11410(MatrixStack var1, PlayerEntityModel var2, Cls_833 var3) {
        boolean var4 = !var3.id_11420();
        int var5 = var3.id_0368();
        Cls_349 var6 = var3.Cls_251();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var5; var7++) {
            float var8 = var7 * 0.008F;
            int var9 = Math.max(4, Math.round(var3.id_11422() / (1.0F + var7 * 0.85F)));
            int var10 = new Cls_349(var6.id_0349(), var6.id_0325(), var6.id_0352(), var9).Cls_623();
            this.id_11416(var1, var2.head, var10, var4, var8);
            this.id_11416(var1, var2.body, var10, var4, var8);
            this.id_11416(var1, var2.rightArm, var10, var4, var8);
            this.id_11416(var1, var2.leftArm, var10, var4, var8);
            this.id_11416(var1, var2.rightLeg, var10, var4, var8);
            this.id_11416(var1, var2.leftLeg, var10, var4, var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11412(MatrixStack var1, PlayerEntityModel var2, Cls_833 var3) {
        boolean var4 = !var3.id_11420();
        Cls_349 var5 = var3.id_11421();
        int var6 = var3.id_0368();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var6; var7++) {
            float var8 = var7 * 0.012F;
            int var9 = Math.max(8, Math.round(var3.id_11422() / (1.0F + var7 * 1.5F)));
            int var10 = Math.max(4, Math.round(var3.id_11426() / (1.0F + var7 * 1.5F)));
            int var11 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var9).Cls_623();
            int var12 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var10).Cls_623();
            this.id_8118(var1, var2.head, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.body, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.rightArm, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.leftArm, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.rightLeg, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.leftLeg, var11, var12, var4, var3.id_11427(), var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11404(ShaderProgram var1, Cls_349 var2, Cls_833 var3) {
        if (!Cls_834.id_0021()) {
            id_2997();
            throw null;
        }

        if (var1 != null) {
            if (var1.getUniform("TintColor") != null) {
                id_7324(var1, "TintColor")
                    .set(
                        Cls_301(var2) / 255.0F,
                        var2.id_0325() / 255.0F,
                        var2.id_0352() / 255.0F
                    );
            }

            if (var1.getUniform("TintStrength") != null) {
                id_0536(var1, id_0864("ኛໍ椗䖪ꇠ鱼", -1780644637, id_10354(-1923106407, 23), -1820322307).concat("rength"))
                    .set(var3.id_11428());
            }

            if (id_11429(
                    var1,
                    Cls_078(
                        "\ue983\uf5d5鈏뺲嫤杠Δ‹챖\ue890\uf530",
                        id_0185(1018211768, 22),
                        -2048188643,
                        -1820322307
                    )
                )
                != null) {
                var1.getUniform("TintOpacity").set(var3.id_11430());
            }

            if (var3.id_11408()) {
                if (var1.getUniform(
                        Cls_268("岆䃐✉\u0ba6", id_11431(1913382855, 4), 334446625, -1820322307)
                    )
                    != null) {
                    id_11432(var1, Cls_268("釿趩\uea70웟", -942493269, 1229899319, id_11396(1879228338, 27)))
                        .set((float)(System.nanoTime() / 1.0E9) * var3.id_11433());
                }

                if (Cls_040(var1, "Distortion") != null) {
                    id_11434(var1.getUniform("Distortion"), var3.id_9088());
                }
            }

            if (var3.id_11409()) {
                if (var1.getUniform("Time") != null) {
                    id_8653(
                        var1.getUniform(
                            Cls_268("헳즥깼苓", id_11435(-1298117436) ^ 195549672, 1884135413, -1820322307)
                        ),
                        (float)(System.nanoTime() / 1.0E9)
                    );
                }

                if (var1.getUniform("BlurSize") != null) {
                    var1.getUniform("BlurSize").set(id_11436(var3));
                }

                if (var1.getUniform(
                        id_4808(
                            "\u1af3id_11437慱䷂ꦼ鐅\uf0f7퍅㼦᯼",
                            -34716651,
                            id_5489(-1613719452, 28),
                            -1820322307
                        )
                    )
                    != null) {
                    var1.getUniform("Refraction").set(var3.Cls_211());
                }

                if (var1.getUniform("Brightness") != null) {
                    var1.getUniform(
                            Cls_268("id_11438᪭絫凂떠蠇\uecf8콜⌮ߴ", 1583925007, -1234200074, id_11439(-1550106924) ^ -1191392200)
                        )
                        .set(var3.id_11440());
                }

                if (var1.getUniform("EnableChromatic") != null) {
                    id_10069(id_2821(var1, "EnableChromatic"), id_11441(var3) ? 1 : 0);
                }
            }

            if (var3.id_10273()) {
                Cls_349 var4 = var3.id_9600();
                if (var1.getUniform("SmokeColor") != null) {
                    var1.getUniform("SmokeColor")
                        .set(
                            var4.id_0349() / 255.0F,
                            var4.id_0325() / 255.0F,
                            id_7436(var4) / 255.0F
                        );
                }

                if (var1.getUniform(
                        Cls_268("㹧∲䗭楎购낺푸", id_7992(631545353) ^ -1686477449, -284189040, -1820322307).concat("tensity")
                    )
                    != null) {
                    var1.getUniform("SmokeIntensity").set(var3.id_11442());
                }

                if (var1.getUniform("Time") != null) {
                    var1.getUniform("Time")
                        .set((float)(System.nanoTime() / 1.0E9) * var3.id_11443());
                }
            }
        }
    }

    public float id_11405(float var1, float var2) {
        return MathHelper.clamp(
            0.5F
                + var1 * 0.36F
                + var2 * 0.18F,
            0.0F,
            1.0F
        );
    }

    public void Cls_043(int var1, int var2) {
        block1: {
            if (this.id_11402 == null) {
                this.id_11402 = new SimpleFramebuffer(var1, var2, false);
            } else {
                if (this.id_11402.textureWidth == var1) {
                    if (this.id_11402.textureHeight == var2) {
                        break block1;
                    }
                }

                this.id_11402.resize(var1, var2);
            }
        }
    }

    public float id_11406(float var1) {
        return MathHelper.clamp(
            0.55F
                - var1 * 0.22F,
            0.0F,
            1.0F
        );
    }

    public long id_11415(MinecraftClient var1) {
        long var2 = var1.world != null ? var1.world.getTime() : 0L;
        int var4 = Math.round(var1.getRenderTickCounter().getTickDelta(false) * 10000.0F);
        return var2 << (16) ^ var4 & (65535L);
    }

    private static int id_11396(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static List id_11425(Collection var0) {
        return List.copyOf(var0);
    }

    private static GlUniform Cls_040(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static int id_0185(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11444(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static int id_11435(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_11445(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_11446(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static float Cls_301(Cls_349 var0) {
        return var0.id_0349();
    }

    private static int id_11431(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static GlUniform id_11432(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static String Cls_268(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1076821200 ^ var2 - var5) + id_0951, 8) ^ id_11403 + var5 * -457776219);
        }

        return new String(var4);
    }

    private static Object id_11424(Field var0, Object var1) {
        try {
            return var0.get(var1);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private static void id_2997() {
        Cls_834.id_0022();
    }

    private static void id_11434(GlUniform var0, float var1) {
        var0.set(var1);
    }

    private static void id_8653(GlUniform var0, float var1) {
        var0.set(var1);
    }

    private static float id_11436(Cls_833 var0) {
        return var0.id_11447();
    }

    private static GlUniform id_11429(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static String[] ywsq8y3v(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_11448(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static boolean id_11441(Cls_833 var0) {
        return var0.id_11449();
    }

    private static int id_11439(int var0) {
        return Integer.reverse(var0);
    }
}
