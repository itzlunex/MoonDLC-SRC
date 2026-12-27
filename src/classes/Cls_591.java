package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public final class Cls_591 {
    public static ShaderProgramKey id_8697 = new ShaderProgramKey(net.minecraft.util.Identifier.of("moondlc", "core/msdf_font/data"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY);

    private Cls_591() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static String[] rfirduhnjk0y(String var0) {
        return var0.split("\u0007\u0017", -1);
    }

    public static void id_2323(Cls_701 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7, boolean var8, float var9, float var10) {
        float var11 = var0.id_2008(var1, var2) * 2.0F;
        id_2322(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
    }

    public static void id_2305(Cls_701 var0, Text var1, float var2, Matrix4f var3, float var4, float var5, float var6) {
        id_7508(var0, var1, var2, var3, var4, var5, var6, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_7508(
        Cls_701 var0, Text var1, float var2, Matrix4f var3, float var4, float var5, float var6, boolean var7, float var8, float var9, float var10
    ) {
        float var11 = 0.05F;
        float var12 = 0.5F;
        float var13 = 0.0F;
        if (var0 == null || var0.id_6618() == 0 || id_8697 == null) {
            us.movy.moondlc.RenderFallback.drawText(var3, var1, var4, var5, var2, -1);
            return;
        }
        List<id_8215> var14 = id_8634.id_9340(var1, id_2313.id_9341.id_2304());
        float var15 = var4;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var0.id_6618());
        ShaderProgram var16 = RenderSystem.setShader(id_8697);
        var16.getUniform("Range").set(var0.id_9342().range());
        var16.getUniform("Thickness").set(var11);
        var16.getUniform("Smoothness").set(var12);
        var16.getUniform("EnableFadeout").set(var7 ? 1 : 0);
        var16.getUniform("FadeoutStart").set(var8);
        var16.getUniform("FadeoutEnd").set(var9);
        var16.getUniform("MaxWidth").set(var10);
        var16.getUniform("TextPosX").set(var4);
        BufferBuilder var17 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (id_8215 var19 : var14) {
            var0.id_7583(var3, var17, var19.id_8691, var2, var11 * 0.5F * var2, var13 - 0.3F, var15 - 0.75F, var5 + var2 * 0.7F, var6, var19.id_9343);
            var15 += var0.id_2008(var19.id_8691, var2);
        }

        BuiltBuffer var20 = var17.endNullable();
        if (var20 != null) {
            BufferRenderer.drawWithGlobalProgram(var20);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void id_2322(
        Cls_701 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7, boolean var8, float var9, float var10, float var11
    ) {
        var1 = var1.replace("і", "i").replace("І", "I");
        if (var0 == null || var0.id_6618() == 0 || id_8697 == null) {
            us.movy.moondlc.RenderFallback.drawText(var4, var1, var5, var6, var2, var3);
            return;
        }
        float var12 = 0.05F;
        float var13 = 0.5F;
        float var14 = 0.0F;
        if (Cls_289.id_5498() != null) {
            var0.id_7583(var4, Cls_289.id_5498().Cls_392(), var1, var2, var12 * 0.5F * var2, var14, var5 - 0.75F, var6 + var2 * 0.7F, var7, var3);
        } else {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, var0.id_6618());
            ShaderProgram var15 = RenderSystem.setShader(id_8697);
            var15.getUniform("Range").set(var0.id_9342().range());
            var15.getUniform("Thickness").set(var12);
            var15.getUniform("Smoothness").set(var13);
            var15.getUniform("EnableFadeout").set(var8 ? 1 : 0);
            var15.getUniform("FadeoutStart").set(var9);
            var15.getUniform("FadeoutEnd").set(var10);
            var15.getUniform("MaxWidth").set(var11);
            var15.getUniform("TextPosX").set(var5);
            BufferBuilder var16 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var0.id_7583(var4, var16, var1, var2, var12 * 0.5F * var2, var14, var5 - 0.75F, var6 + var2 * 0.7F, var7, var3);
            BuiltBuffer var17 = var16.endNullable();
            if (var17 != null) {
                BufferRenderer.drawWithGlobalProgram(var17);
            }

            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void id_2303(Cls_701 var0, String var1, float var2, int var3, Matrix4f var4, float var5, float var6, float var7) {
        id_2322(var0, var1, var2, var3, var4, var5, var6, var7, false, 0.0F, 1.0F, 0.0F);
    }

    public static void id_9344(Cls_701 var0, Text var1, float var2, Matrix4f var3, float var4, float var5, float var6, boolean var7, float var8, float var9) {
        float var10 = var0.id_2009(var1, var2) * 2.0F;
        id_7508(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }
}
