package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class Cls_817 implements Cls_595 {
    private static Cls_603 id_11563;
    private static Cls_603 id_7851;
    public static List<Framebuffer> id_9759 = new java.util.concurrent.CopyOnWriteArrayList<>();
    private static boolean id_11564;
    private static int id_11565;

    private static void id_3464(Cls_737 var0) {
        id_11566();
    }

    public static void id_2913() {
        if (!id_11564) {
            id_11566();
            id_11564 = true;
        }

        Cls_737.id_10732().id_2266(new Cls_775<Cls_737>(Cls_817::id_3464));
    }

    public static void id_11567(MatrixStack var0) {
        if (HUDModule.id_4120() != 1.0F || HUDModule.id_1884()) {
            MinecraftClient var1 = MinecraftClient.getInstance();
            if (var1 != null && var1.getFramebuffer() != null) {
                if (!id_9759.isEmpty()) {
                    int var2 = HUDModule.Cls_777();
                    if (var2 != id_11565) {
                        id_11566();
                    }

                    int var3 = id_9759.size() - 1;
                    Matrix4f var4 = var0.peek().getPositionMatrix();
                    float var5 = HUDModule.id_4131();
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    RenderSystem.depthMask(false);
                    id_7290(var4, id_7851, var1.getFramebuffer(), (Framebuffer)id_9759.get(0), var5, 0, var3);

                    for (int var6 = 0; var6 < var3; var6++) {
                        id_7290(var4, id_7851, (Framebuffer)id_9759.get(var6), (Framebuffer)id_9759.get(var6 + 1), var5, var6 + 1, var3);
                    }

                    for (int var7 = var3; var7 > 0; var7--) {
                        id_7290(var4, id_11563, (Framebuffer)id_9759.get(var7), (Framebuffer)id_9759.get(var7 - 1), var5, var7, var3);
                    }

                    var1.getFramebuffer().beginWrite(true);
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthMask(true);
                }
            }
        }
    }

    private static String[] h1cxmcvqjdf98(String var0) {
        return var0.split("\u0003\u001b", -1);
    }

    private static void id_11568(Matrix4f var0) {
        BufferBuilder var1 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION);
        var1.vertex(-1.0F, -1.0F, 0.0F);
        var1.vertex(-1.0F, 1.0F, 0.0F);
        var1.vertex(1.0F, 1.0F, 0.0F);
        var1.vertex(1.0F, -1.0F, 0.0F);
        BufferRenderer.drawWithGlobalProgram(var1.end());
    }

    private static void id_11566() {
        id_9759.forEach(Framebuffer::delete);
        id_9759.clear();
        int var0 = HUDModule.Cls_777();

        for (int var1 = 0; var1 <= var0; var1++) {
            id_9759.add(id_11569(var1));
        }

        id_11565 = var0;
    }

    public static void id_11570() {
        id_11566();
    }

    private static void id_7290(Matrix4f var0, Cls_603 var1, Framebuffer var2, Framebuffer var3, float var4, int var5, int var6) {
        var3.beginWrite(true);
        RenderSystem.setShaderTexture(0, var2.getColorAttachment());
        ShaderProgram var7 = var1.id_2890();
        if (var7 != null) {
            float var8 = var2.textureWidth > 0 ? 0.5F / var2.textureWidth : 0.0F;
            float var9 = var2.textureHeight > 0 ? 0.5F / var2.textureHeight : 0.0F;
            GlUniform var10 = var1.id_2891("uHalfTexelSize");
            if (var10 != null) {
                var10.set(var8, var9);
            }

            float var11 = var6 > 0 ? var4 * var5 / var6 : 0.0F;
            GlUniform var12 = var1.id_2891("uOffset");
            if (var12 != null) {
                var12.set(var11);
            }

            id_11568(var0);
        }
    }

    private static SimpleFramebuffer id_11569(int var0) {
        MinecraftClient var1 = MinecraftClient.getInstance();
        int var2 = 854;
        int var3 = 480;
        if (var1 != null && var1.getWindow() != null) {
            var2 = var1.getWindow().getFramebufferWidth();
            var3 = var1.getWindow().getFramebufferHeight();
        }

        int var4 = 1 << var0 + 1;
        SimpleFramebuffer var5 = new SimpleFramebuffer(Math.max(var2 / var4, 1), Math.max(var3 / var4, 1), false);
        var5.setTexFilter(9729);
        return var5;
    }
}
