package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Set;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class Cls_358 implements Cls_172 {
    public static final float id_6274 = 0.8F;
    public static Cls_461 id_6275;
    private static Cls_461 id_3934;
    private static Cls_461 id_1987;
    private static Cls_461 Cls_061;
    private static Cls_461 id_6276;
    private static Cls_461 id_6277;
    private static Cls_461 id_6278;
    private static Cls_461 id_6279;
    private static Cls_461 id_1757;
    private static Cls_461 Cls_330;
    private static Cls_264 id_6280;
    private static Supplier id_6281;
    private static Framebuffer id_3467;
    private static Set id_0532 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static volatile int jv$e0qbw5hhh;

    private Cls_358() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static boolean isShaderReady(Cls_461 s) {
        return s != null && s.id_6284("Size") != null;
    }

    public static void id_6283(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6, Cls_259 var7, Cls_259 var8, Cls_259 var9) {
        if (!isShaderReady(id_6279)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.peek().getPositionMatrix(), var1, var2, var3, var4, var5.topLeftRadius(), var5.bottomLeftRadius(), var5.bottomRightRadius(), var5.topRightRadius(), var6.id_2231(), var7.id_2231(), var8.id_2231(), var9.id_2231());
            return;
        }
        var0.push();
        Matrix4f var10 = var0.peek().getPositionMatrix();
        float var11 = 0.8F;
        id_6279.id_3867();
        id_6279.id_6284("Size").set(var3, var4);
        id_6279.id_6284("Radius").set(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
        id_6279.id_6284("Smoothness").set(var11);
        id_6279.id_6284("TopLeftColor").set(var6.id_4873() / 255.0F, var6.id_4102() / 255.0F, var6.id_5117() / 255.0F, var6.id_5121() / 255.0F);
        id_6279.id_6284("BottomLeftColor").set(var7.id_4873() / 255.0F, var7.id_4102() / 255.0F, var7.id_5117() / 255.0F, var7.id_5121() / 255.0F);
        id_6279.id_6284("BottomRightColor").set(var8.id_4873() / 255.0F, var8.id_4102() / 255.0F, var8.id_5117() / 255.0F, var8.id_5121() / 255.0F);
        id_6279.id_6284("TopRightColor").set(var9.id_4873() / 255.0F, var9.id_4102() / 255.0F, var9.id_5117() / 255.0F, var9.id_5121() / 255.0F);
        id_6285();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float var14 = var1 - var12 / 2.0F;
        float var15 = var2 - var13 / 2.0F;
        float var16 = var3 + var12;
        float var17 = var4 + var13;
        BufferBuilder var18 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var18.vertex(var10, var14, var15, 0.0F).color(var6.id_2231());
        var18.vertex(var10, var14, var15 + var17, 0.0F).color(var7.id_2231());
        var18.vertex(var10, var14 + var16, var15 + var17, 0.0F).color(var8.id_2231());
        var18.vertex(var10, var14 + var16, var15, 0.0F).color(var9.id_2231());
        BufferRenderer.drawWithGlobalProgram(var18.end());
        id_4176();
        var0.pop();
    }

    public static void id_2238(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_259 var5) {
        var0.push();
        Matrix4f var6 = var0.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        id_6285();
        BufferBuilder var7 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var7.vertex(var6, var1, var2 + var4, 0.0F).color(var5.id_2231());
        var7.vertex(var6, var1 + var3, var2 + var4, 0.0F).color(var5.id_2231());
        var7.vertex(var6, var1 + var3, var2, 0.0F).color(var5.id_2231());
        var7.vertex(var6, var1, var2, 0.0F).color(var5.id_2231());
        BufferRenderer.drawWithGlobalProgram(var7.end());
        id_4176();
        var0.pop();
    }

    public static void id_2240(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (!isShaderReady(id_6276)) {
            us.movy.moondlc.RenderFallback.drawRoundedBorder(var0.peek().getPositionMatrix(), var1, var2, var3, var4, var5, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.id_2231());
            return;
        }
        var0.push();
        Matrix4f var8 = var0.peek().getPositionMatrix();
        float var9 = 0.8F;
        float var10 = 1.0F;
        id_6276.id_3867();
        id_6276.id_6284("Size").set(var3, var4);
        id_6276.id_6284("Radius").set(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_6276.id_6284("Smoothness").set(var9, var10);
        id_6276.id_6284("Thickness").set(var5);
        id_6285();
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float var13 = var1 - var11 / 2.0F;
        float var14 = var2 - var12 / 2.0F;
        float var15 = var3 + var11;
        float var16 = var4 + var12;
        BufferBuilder var17 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var17.vertex(var8, var13, var14, 0.0F).color(var7.id_2231());
        var17.vertex(var8, var13, var14 + var16, 0.0F).color(var7.id_2231());
        var17.vertex(var8, var13 + var15, var14 + var16, 0.0F).color(var7.id_2231());
        var17.vertex(var8, var13 + var15, var14, 0.0F).color(var7.id_2231());
        BufferRenderer.drawWithGlobalProgram(var17.end());
        id_4176();
        var0.pop();
    }

    public static void id_6286(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (!isShaderReady(id_1757)) {
            us.movy.moondlc.RenderFallback.fillRoundedRect(var0.peek().getPositionMatrix(), var1, var2, var3, var4, var6.topLeftRadius(), var6.bottomLeftRadius(), var6.bottomRightRadius(), var6.topRightRadius(), var7.id_2231());
            return;
        }
        Framebuffer var8 = MinecraftClient.getInstance().getFramebuffer();
        SimpleFramebuffer var9 = (SimpleFramebuffer)id_6281.get();
        if (var9.textureWidth != var8.textureWidth || var9.textureHeight != var8.textureHeight) {
            var9.resize(var8.textureWidth, var8.textureHeight);
        }

        var0.push();
        Matrix4f var10 = var0.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        var9.beginWrite(false);
        boolean var11 = GL11.glIsEnabled(3089);
        boolean var12 = GL11.glIsEnabled(2960);
        if (var11) {
            GL11.glDisable(3089);
        }

        if (var12) {
            GL11.glDisable(2960);
        }

        var8.draw(var9.textureWidth, var9.textureHeight);
        if (var11) {
            GL11.glEnable(3089);
        }

        if (var12) {
            GL11.glEnable(2960);
        }

        var8.beginWrite(true);
        RenderSystem.setShaderTexture(0, var9.getColorAttachment());
        id_1757.id_3867();
        id_1757.id_6284("Size").set(var3, var4);
        id_1757.id_6284("Radius").set(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1757.id_6284("Smoothness").set(1.0F);
        id_1757.id_6284("BlurRadius").set(var5);
        int var13 = mc.getWindow().getScaledWidth();
        int var14 = mc.getWindow().getScaledHeight();
        float var15 = var1 / var13;
        float var16 = (var14 - var2 - var4) / var14;
        float var17 = var3 / var13;
        float var18 = var4 / var14;
        BufferBuilder var19 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var19.vertex(var10, var1, var2, 0.0F).texture(var15, var16 + var18).color(var7.id_2231());
        var19.vertex(var10, var1, var2 + var4, 0.0F).texture(var15, var16).color(var7.id_2231());
        var19.vertex(var10, var1 + var3, var2 + var4, 0.0F).texture(var15 + var17, var16).color(var7.id_2231());
        var19.vertex(var10, var1 + var3, var2, 0.0F).texture(var15 + var17, var16 + var18).color(var7.id_2231());
        BufferRenderer.drawWithGlobalProgram(var19.end());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        var0.pop();
    }

    public static void id_2659() {
        id_6275 = new Cls_461(Cls_126.id("rectangle/data"), VertexFormats.POSITION_COLOR);
        id_3934 = new Cls_461(Cls_126.id("squircle/data"), VertexFormats.POSITION_COLOR);
        Cls_061 = new Cls_461(Cls_126.id("squircle_texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
        id_1987 = new Cls_461(Cls_126.id("texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
        id_6276 = new Cls_461(Cls_126.id("border/data"), VertexFormats.POSITION_COLOR);
        id_6277 = new Cls_461(Cls_126.id("corner/data"), VertexFormats.POSITION_COLOR);
        id_6278 = new Cls_461(Cls_126.id("loading/data"), VertexFormats.POSITION_COLOR);
        id_6279 = new Cls_461(Cls_126.id("gradient_rectangle/data"), VertexFormats.POSITION_COLOR);
        id_1757 = new Cls_461(Cls_126.id("blur/data"), VertexFormats.POSITION_COLOR);
        Cls_330 = new Cls_461(Cls_126.id("metanoise/data"), VertexFormats.POSITION_COLOR);
    }

    public static void id_6287(MatrixStack var0, Identifier var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        id_6288(var0, var1, var2, var3, var4, var4, var5, var6, 0.125F, 0.125F, 0.25F, 0.25F);
    }

    public static void id_6274(Identifier var0) {
        if (var0 != null) {
            try {
                AbstractTexture var1 = MinecraftClient.getInstance().getTextureManager().getTexture(var0);
                if (var1 != null) {
                    var1.setFilter(true, true);
                    int var2 = var1.getGlId();
                    if (var2 > 0 && id_0532.add(var0)) {
                        GL11.glBindTexture(3553, var2);
                        GL11.glTexParameteri(3553, 33085, 8);
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, 9987);
                        GL11.glTexParameteri(3553, 10240, 9729);
                        GL11.glTexParameteri(3553, 10242, 33071);
                        GL11.glTexParameteri(3553, 10243, 33071);
                    }
                }
            } catch (Exception var3) {
            }
        }
    }

    public static void id_6289(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
        id_5181.id_5776(
            var0,
            var1,
            var2,
            var3,
            var4,
            var5,
            Cls_168.id_3278(
                Cls_126.getInstance().getThemeManager().Cls_138().Cls_140(),
                Cls_126.getInstance().getThemeManager().Cls_138().Cls_140(),
                Cls_126.getInstance().getThemeManager().Cls_138().id_1648(),
                Cls_126.getInstance().getThemeManager().Cls_138().id_1648()
            )
        );
    }

    public static void id_2239(MatrixStack var0, Cls_565 var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        id_0603(var0, var1.id_6290(), var2, var3, var4, var5, 0.0F, 1.0F, 0.0F, 1.0F, var6);
    }

    public static void id_6291() {
        id_6280.setClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        id_6280.setup();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        mc.getFramebuffer().beginRead();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, mc.getFramebuffer().getColorAttachment());
        id_6292(0.0F, 0.0F, id_3124.getScaledWidth(), id_3124.getScaledHeight(), true);
        mc.getFramebuffer().endRead();
        RenderSystem.disableBlend();
        mc.getFramebuffer().beginWrite(true);
        id_6280.stop();
    }

    public static void id_6293(MatrixStack var0, Vec2f var1, Vec2f var2, Cls_259 var3) {
        var0.push();

        try {
            Matrix4f var4 = var0.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.lineWidth(1.0F);
            id_6285();
            BufferBuilder var5 = RenderSystem.renderThreadTesselator().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
            var5.vertex(var4, var1.x, var1.y, 0.0F).color(var3.id_2231());
            var5.vertex(var4, var2.x, var2.y, 0.0F).color(var3.id_2231());
            BufferRenderer.drawWithGlobalProgram(var5.end());
            id_4176();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            var0.pop();
        }
    }

    private static float id_6294(float var0, float var1, float var2, float var3, float var4) {
        float var5 = 1.0F - var0;
        float var6 = var0 * var0;
        float var7 = var5 * var5;
        return var7 * var5 * var1 + 3.0F * var7 * var0 * var2 + 3.0F * var5 * var6 * var3 + var6 * var0 * var4;
    }

    private static void id_6292(float var0, float var1, float var2, float var3, boolean var4) {
        BufferBuilder var5 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        float var7 = var4 ? 0.0F : 1.0F;
        float var8 = var4 ? 1.0F : 0.0F;
        var5.vertex(var0, var1, 0.0F).texture(0.0F, var8).color(-1);
        var5.vertex(var0, var1 + var3, 0.0F).texture(0.0F, var7).color(-1);
        var5.vertex(var0 + var2, var1 + var3, 0.0F).texture(1.0F, var7).color(-1);
        var5.vertex(var0 + var2, var1, 0.0F).texture(1.0F, var8).color(-1);
        BufferRenderer.drawWithGlobalProgram(var5.end());
    }

    public static void id_2235(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (id_3934 != null && id_3934.id_6295 != null) {
            var0.push();
            Matrix4f var8 = var0.peek().getPositionMatrix();
            float var9 = 0.8F;
            id_3934.id_3867();
            id_3934.id_6284("Size").set(var3, var4);
            id_3934.id_6284("Radius")
                .set(
                    var6.topLeftRadius() * var5 / 2.0F,
                    var6.bottomLeftRadius() * var5 / 2.0F,
                    var6.topRightRadius() * var5 / 2.0F,
                    var6.bottomRightRadius() * var5 / 2.0F
                );
            id_3934.id_6284("Smoothness").set(var9);
            id_3934.id_6284("CornerSmoothness").set(var5);
            id_6285();
            float var10 = -var9 / 2.0F + var9 * 2.0F;
            float var11 = var9 / 2.0F + var9;
            float var12 = var1 - var10 / 2.0F;
            float var13 = var2 - var11 / 2.0F;
            float var14 = var3 + var10;
            float var15 = var4 + var11;
            BufferBuilder var16 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var16.vertex(var8, var12, var13, 0.0F).color(var7.id_2231());
            var16.vertex(var8, var12, var13 + var15, 0.0F).color(var7.id_2231());
            var16.vertex(var8, var12 + var14, var13 + var15, 0.0F).color(var7.id_2231());
            var16.vertex(var8, var12 + var14, var13, 0.0F).color(var7.id_2231());
            BufferRenderer.drawWithGlobalProgram(var16.end());
            id_4176();
            var0.pop();
        } else {
            id_2236(var0, var1, var2, var3, var4, var6, var7);
        }
    }

    public static void id_6296(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7, float var8) {
        var0.push();
        Matrix4f var9 = var0.peek().getPositionMatrix();
        float var10 = 0.8F;
        float var11 = 1.0F;
        id_6277.id_3867();
        id_6277.id_6284("Size").set(var3, var4);
        id_6277.id_6284("Radius").set(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_6277.id_6284("Smoothness").set(var10, var11);
        id_6277.id_6284("Thickness").set(var5);
        id_6277.id_6284("CornerIndex").set(var8);
        id_6285();
        float var12 = -var11 / 2.0F + var11 * 2.0F;
        float var13 = var11 / 2.0F + var11;
        float var14 = var1 - var12 / 2.0F;
        float var15 = var2 - var13 / 2.0F;
        float var16 = var3 + var12;
        float var17 = var4 + var13;
        BufferBuilder var18 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var18.vertex(var9, var14, var15, 0.0F).color(var7.id_2231());
        var18.vertex(var9, var14, var15 + var17, 0.0F).color(var7.id_2231());
        var18.vertex(var9, var14 + var16, var15 + var17, 0.0F).color(var7.id_2231());
        var18.vertex(var9, var14 + var16, var15, 0.0F).color(var7.id_2231());
        BufferRenderer.drawWithGlobalProgram(var18.end());
        id_4176();
        var0.pop();
    }

    public static void id_6297(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_168 var6) {
        var0.push();
        Matrix4f var7 = var0.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        id_6285();
        BufferBuilder var8 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var8.vertex(var7, var2, var3, 0.0F).texture(0.0F, 0.0F).color(var6.id_3281().id_2231());
        var8.vertex(var7, var2, var3 + var5, 0.0F).texture(0.0F, 1.0F).color(var6.id_3279().id_2231());
        var8.vertex(var7, var2 + var4, var3 + var5, 0.0F).texture(1.0F, 1.0F).color(var6.id_3277().id_2231());
        var8.vertex(var7, var2 + var4, var3, 0.0F).texture(1.0F, 0.0F).color(var6.id_3276().id_2231());
        BufferRenderer.drawWithGlobalProgram(var8.end());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.pop();
    }

    public static void id_5822(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
    }

    public static void id_6298(MatrixStack var0, BufferBuilder var1, double var2, double var4, double var6, double var8, double var10, Cls_259 var12) {
        Matrix4f var13 = var0.peek().getPositionMatrix();
        var1.vertex(var13, (float)var2, (float)(var4 + var10), (float)var6).texture(0.0F, 1.0F).color(var12.id_2231());
        var1.vertex(var13, (float)(var2 + var8), (float)(var4 + var10), (float)var6).texture(1.0F, 1.0F).color(var12.id_2231());
        var1.vertex(var13, (float)(var2 + var8), (float)var4, (float)var6).texture(1.0F, 0.0F).color(var12.id_2231());
        var1.vertex(var13, (float)var2, (float)var4, (float)var6).texture(0.0F, 0.0F).color(var12.id_2231());
    }

    public static void id_6288(
        MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7, float var8, float var9, float var10, float var11
    ) {
        var0.push();
        Matrix4f var12 = var0.peek().getPositionMatrix();
        float var13 = 0.8F;
        id_1987.id_3867();
        RenderSystem.setShaderTexture(0, var1);
        id_1987.id_6284("Size").set(var4, var5);
        id_1987.id_6284("Radius").set(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1987.id_6284("Smoothness").set(var13);
        id_6285();
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float var16 = var2 - var14 / 2.0F;
        float var17 = var3 - var15 / 2.0F;
        float var18 = var4 + var14;
        float var19 = var5 + var15;
        BufferBuilder var20 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var20.vertex(var12, var16, var17, 0.0F).texture(var8, var9).color(var7.id_2231());
        var20.vertex(var12, var16, var17 + var19, 0.0F).texture(var8, var11).color(var7.id_2231());
        var20.vertex(var12, var16 + var18, var17 + var19, 0.0F).texture(var10, var11).color(var7.id_2231());
        var20.vertex(var12, var16 + var18, var17, 0.0F).texture(var10, var9).color(var7.id_2231());
        BufferRenderer.drawWithGlobalProgram(var20.end());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.pop();
    }

    private static SimpleFramebuffer id_6282() {
        return new SimpleFramebuffer(1920, 1024, false);
    }

    public static void id_2237(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_549 var5, Cls_168 var6) {
        id_6283(var0, var1, var2, var3, var4, var5, var6.id_3281(), var6.id_3279(), var6.id_3277(), var6.id_3276());
    }

    public static void id_6299(MatrixStack var0, Vec2f var1, Vec2f var2, Vec2f var3, Vec2f var4, Cls_259 var5, int var6) {
        var0.push();

        try {
            Matrix4f var7 = var0.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.lineWidth(1.0F);
            id_6285();
            BufferBuilder var8 = RenderSystem.renderThreadTesselator().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

            for (int var9 = 0; var9 <= var6; var9++) {
                float var10 = (float)var9 / var6;
                float var11 = (float)us.m0vy.moondlc.m0vyguard.id_1757.id_6300(var10, var1.x, var2.x, var3.x, var4.x);
                float var12 = (float)us.m0vy.moondlc.m0vyguard.id_1757.id_6300(var10, var1.y, var2.y, var3.y, var4.y);
                var8.vertex(var7, var11, var12, 0.0F).color(var5.id_2231());
            }

            BufferRenderer.drawWithGlobalProgram(var8.end());
            id_4176();
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.lineWidth(1.0F);
            var0.pop();
        }
    }

    public static void id_6301(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_259 var7, Cls_549 var8) {
        var1 -= 0.3F;
        var2 -= 0.3F;
        var3 += 0.6F;
        var4 += 0.6F;
        id_6296(var0, var1, var2, var6, var6, var5, var8, var7, 0.0F);
        id_6296(var0, var1 + var3 - var6, var2, var6, var6, var5, var8, var7, 1.0F);
        id_6296(var0, var1, var2 + var4 - var6, var6, var6, var5, var8, var7, 2.0F);
        id_6296(var0, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, var8, var7, 3.0F);
    }

    public static void id_6302(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_549 var6) {
        id_6303(var0, var1, var2, var3, var4, var5, var6, Cls_259.id_4219);
    }

    public static void id_6285() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
    }

    public static void id_6304(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        var0.push();
        Matrix4f var8 = var0.peek().getPositionMatrix();
        id_6275.id_3867();
        id_6275.id_6284("Size").set(var3, var4);
        id_6275.id_6284("Radius")
            .set(var6.topLeftRadius() * 3.0F, var6.bottomLeftRadius() * 3.0F, var6.topRightRadius() * 3.0F, var6.bottomRightRadius() * 3.0F);
        id_6275.id_6284("Smoothness").set(var5);
        id_6285();
        float var9 = -var5 / 2.0F + var5 * 2.0F;
        float var10 = var5 / 2.0F + var5;
        float var11 = var1 - var9 / 2.0F;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 + var9;
        float var14 = var4 + var10;
        BufferBuilder var15 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var15.vertex(var8, var11, var12, 0.0F).color(var7.id_2231());
        var15.vertex(var8, var11, var12 + var14, 0.0F).color(var7.id_2231());
        var15.vertex(var8, var11 + var13, var12 + var14, 0.0F).color(var7.id_2231());
        var15.vertex(var8, var11 + var13, var12, 0.0F).color(var7.id_2231());
        BufferRenderer.drawWithGlobalProgram(var15.end());
        id_4176();
        var0.pop();
    }

    public static void id_2236(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        if (id_6275 != null && id_6275.id_6295 != null) {
            var0.push();
            Matrix4f var7 = var0.peek().getPositionMatrix();
            float var8 = 0.8F;
            id_6275.id_3867();
            id_6275.id_6284("Size").set(var3, var4);
            id_6275.id_6284("Radius").set(var5.topLeftRadius(), var5.bottomLeftRadius(), var5.topRightRadius(), var5.bottomRightRadius());
            id_6275.id_6284("Smoothness").set(var8);
            id_6285();
            float var9 = -var8 / 2.0F + var8 * 2.0F;
            float var10 = var8 / 2.0F + var8;
            float var11 = var1 - var9 / 2.0F;
            float var12 = var2 - var10 / 2.0F;
            float var13 = var3 + var9;
            float var14 = var4 + var10;
            BufferBuilder var15 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var15.vertex(var7, var11, var12, 0.0F).color(var6.id_2231());
            var15.vertex(var7, var11, var12 + var14, 0.0F).color(var6.id_2231());
            var15.vertex(var7, var11 + var13, var12 + var14, 0.0F).color(var6.id_2231());
            var15.vertex(var7, var11 + var13, var12, 0.0F).color(var6.id_2231());
            BufferRenderer.drawWithGlobalProgram(var15.end());
            id_4176();
            var0.pop();
        } else {
            id_2238(var0, var1, var2, var3, var4, var6);
        }
    }

    private static int jv$q6znfx0tv549tm(Object[] var0, int var1) {
        int var2 = var1 ^ -659851631;

        for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var4 != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(var4), 5) + var3 * 1315423911;
            }
        }

        return var2;
    }

    private static Object jv$c9oyhym94(String var0, Object[] var1, int var2) throws Throwable {
        String var3 = jv$ct629dbse(var0, var2);
        if ((jv$q6znfx0tv549tm(var1, var2) ^ var3.length()) == 972789295) {
            jv$dfu8kg1wv(var3, var1, var2);
        }

        String[] var4 = var3.split("\u001d", -1);
        int var9 = Integer.parseInt(var4[0]);
        Class var5 = Class.forName(var4[1].replace('/', '.'));
        MethodType var6 = MethodType.fromMethodDescriptorString(var4[3], var5.getClassLoader());
        Lookup var7 = MethodHandles.lookup();
        MethodHandle var8;
        if (var9 == 0) {
            var8 = var7.findStatic(var5, var4[2], var6);
        } else {
            var8 = var7.findVirtual(var5, var4[2], var6);
        }

        return var8.invokeWithArguments(var1);
    }

    private static String jv$ct629dbse(String var0, int var1) {
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = (char)(var2[var3] ^ (var1 * 131 ^ var3 * 17 ^ 581850699) & 65535);
        }

        return new String(var2);
    }

    private static Object jv$dfu8kg1wv(String var0, Object[] var1, int var2) {
        jv$e0qbw5hhh = jv$q6znfx0tv549tm(var1, var2) ^ var0.length();
        return (jv$e0qbw5hhh & 3) == 4 ? var0.substring(0, 0) : null;
    }

    public static void id_6305(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7, boolean var8, boolean var9) {
    }

    public static void id_4276(MatrixStack var0, Identifier var1, double var2, double var4, double var6, double var8, double var10, Cls_259 var12) {
        RenderSystem.setShaderTexture(0, var1);
        BufferBuilder var13 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        Matrix4f var14 = var0.peek().getPositionMatrix();
        var13.vertex(var14, (float)var2, (float)(var4 + var10), (float)var6).texture(0.0F, 1.0F).color(var12.id_2231());
        var13.vertex(var14, (float)(var2 + var8), (float)(var4 + var10), (float)var6).texture(1.0F, 1.0F).color(var12.id_2231());
        var13.vertex(var14, (float)(var2 + var8), (float)var4, (float)var6).texture(1.0F, 0.0F).color(var12.id_2231());
        var13.vertex(var14, (float)var2, (float)var4, (float)var6).texture(0.0F, 0.0F).color(var12.id_2231());
        BufferRenderer.drawWithGlobalProgram(var13.end());
    }

    public static void id_0603(
        MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_259 var10
    ) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        var0.push();
        int var11 = var10.id_2231();
        Matrix4f var12 = var0.peek().getPositionMatrix();
        float var13 = var2 + var4;
        float var14 = var3 + var5;
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        BufferBuilder var15 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var15.vertex(var12, var2, var3, 0.0F).texture(var6, var8).color(var11);
        var15.vertex(var12, var2, var14, 0.0F).texture(var6, var9).color(var11);
        var15.vertex(var12, var13, var14, 0.0F).texture(var7, var9).color(var11);
        var15.vertex(var12, var13, var3, 0.0F).texture(var7, var8).color(var11);
        BufferRenderer.drawWithGlobalProgram(var15.end());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.pop();
        RenderSystem.disableBlend();
    }

    private static void id_6306(MatrixStack var0, Identifier var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        id_6288(var0, var1, var2, var3, var4, var4, var5, var6, 0.625F, 0.125F, 0.75F, 0.25F);
        RenderSystem.disableBlend();
    }

    public static void id_6307(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_259 var7, Cls_259 var8) {
        if (Cls_330 != null && Cls_330.id_6295 != null) {
            var0.push();
            Matrix4f var9 = var0.peek().getPositionMatrix();
            Cls_330.id_3867();
            Cls_330.id_6284("Size").set(var3, var4);
            Cls_330.id_6284("Time").set(var5);
            Cls_330.id_6284("BgColor").set(var7.id_4873() / 255.0F, var7.id_4102() / 255.0F, var7.id_5117() / 255.0F, var7.id_5121() / 255.0F);
            Cls_330.id_6284("OutlineColor").set(var8.id_4873() / 255.0F, var8.id_4102() / 255.0F, var8.id_5117() / 255.0F, var8.id_5121() / 255.0F);
            Cls_330.id_6284("Radius").set(var6, var6, var6, var6);
            Cls_330.id_6284("Smoothness").set(0.8F);
            id_6285();
            BufferBuilder var10 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var10.vertex(var9, var1, var2, 0.0F).color(255, 255, 255, 255);
            var10.vertex(var9, var1, var2 + var4, 0.0F).color(255, 255, 255, 255);
            var10.vertex(var9, var1 + var3, var2 + var4, 0.0F).color(255, 255, 255, 255);
            var10.vertex(var9, var1 + var3, var2, 0.0F).color(255, 255, 255, 255);
            BufferRenderer.drawWithGlobalProgram(var10.end());
            id_4176();
            var0.pop();
        } else {
            id_2236(var0, var1, var2, var3, var4, Cls_549.all(var6), var7);
        }
    }

    public static void id_4176() {
        Object[] var0 = new Object[0];
        jv$q6znfx0tv549tm(var0, -854239708);
        try {
            jv$c9oyhym94(
                "\ueae4\uead8\uea95\uea88\ueafd\ueaae\ueadf\ueacc\uea36\uea2c\uea10\uea08\uea37\uea6b\uea56\uea4a\uebbe\ueb90\uebd5\uebf3\uebaf\uebc2\uebdb\ueb20\ueb38\ueb18\ueb03\ueb6c\ueb27\ueb6b\ueb4f\ue8b5\ue890\ue880\ue8e4\ue8d4\ue8c9\ue8d2\ue826\ue826\ue811\ue870\ue87a\ue866\ue84b\ue848\ue9b8\ue9a7\ue981\ue9d7\ue9ea\ue9d2\ue9ce\ue935\ue95f\ue95b\ue945\ue94b\ue913\ue95a\ue91d\ueee9\ueea8\ueec2\ueef7\ueee3\uee84",
                var0,
                364781749
            );
        } catch (Throwable ignored) {
        }
    }

    public static void Cls_517(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        if (id_6278 != null && id_6278.id_6295 != null) {
            var0.push();
            Matrix4f var8 = var0.peek().getPositionMatrix();
            float var9 = 0.8F;
            id_6278.id_3867();
            id_6278.id_6284("Size").set(var3, var4);
            id_6278.id_6284("Radius").set(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
            id_6278.id_6284("Smoothness").set(var9);
            id_6278.id_6284("Progress").set(var5);
            id_6278.id_6284("StripeWidth").set(0.0F);
            id_6278.id_6284("Fade").set(0.5F);
            id_6285();
            float var10 = -var9 / 2.0F + var9 * 2.0F;
            float var11 = var9 / 2.0F + var9;
            float var12 = var1 - var10 / 2.0F;
            float var13 = var2 - var11 / 2.0F;
            float var14 = var3 + var10;
            float var15 = var4 + var11;
            BufferBuilder var16 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var16.vertex(var8, var12, var13, 0.0F).color(var7.id_2231());
            var16.vertex(var8, var12, var13 + var15, 0.0F).color(var7.id_2231());
            var16.vertex(var8, var12 + var14, var13 + var15, 0.0F).color(var7.id_2231());
            var16.vertex(var8, var12 + var14, var13, 0.0F).color(var7.id_2231());
            BufferRenderer.drawWithGlobalProgram(var16.end());
            id_4176();
            var0.pop();
        } else {
            id_2236(var0, var1, var2, var3, var4, var6, var7);
        }
    }

    public static void id_2241(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        var0.push();
        Matrix4f var7 = var0.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        id_6285();
        BufferBuilder var8 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var8.vertex(var7, var2, var3, 0.0F).texture(0.0F, 0.0F).color(var6.id_2231());
        var8.vertex(var7, var2, var3 + var5, 0.0F).texture(0.0F, 1.0F).color(var6.id_2231());
        var8.vertex(var7, var2 + var4, var3 + var5, 0.0F).texture(1.0F, 1.0F).color(var6.id_2231());
        var8.vertex(var7, var2 + var4, var3, 0.0F).texture(1.0F, 0.0F).color(var6.id_2231());
        BufferRenderer.drawWithGlobalProgram(var8.end());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.pop();
    }

    public static void id_6303(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        var0.push();
        Matrix4f var8 = var0.peek().getPositionMatrix();
        float var9 = 0.8F;
        id_1987.id_3867();
        RenderSystem.setShaderTexture(0, var1);
        id_6274(var1);
        id_1987.id_6284("Size").set(var4, var5);
        id_1987.id_6284("Radius").set(var6.topLeftRadius(), var6.bottomLeftRadius(), var6.topRightRadius(), var6.bottomRightRadius());
        id_1987.id_6284("Smoothness").set(var9);
        id_6285();
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 - var11 / 2.0F;
        float var14 = var4 + var10;
        float var15 = var5 + var11;
        BufferBuilder var16 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var16.vertex(var8, var12, var13, 0.0F).texture(0.0F, 0.0F).color(var7.id_2231());
        var16.vertex(var8, var12, var13 + var15, 0.0F).texture(0.0F, 1.0F).color(var7.id_2231());
        var16.vertex(var8, var12 + var14, var13 + var15, 0.0F).texture(1.0F, 1.0F).color(var7.id_2231());
        var16.vertex(var8, var12 + var14, var13, 0.0F).texture(1.0F, 0.0F).color(var7.id_2231());
        BufferRenderer.drawWithGlobalProgram(var16.end());
        id_4176();
        RenderSystem.setShaderTexture(0, 0);
        var0.pop();
    }
}
