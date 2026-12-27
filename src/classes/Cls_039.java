package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.VertexFormat.DrawMode;
import us.movy.moondlc.Moondlc;

public class Cls_039 implements Cls_412, Cls_079 {
    public static final Supplier id_0974 = Suppliers.memoize(Cls_039::id_0982);
    public static final Supplier id_0975 = Suppliers.memoize(Cls_039::id_0983);
    private final Cls_447 id_0976 = new Cls_447();
    private static Cls_725 id_0977;
    private static Cls_725 id_0978;
    private float id_0979 = 1.0F;
    private float id_0980 = 0.5F;
    private final Cls_788[] id_0981 = new Cls_788[2];

    public void id_0984() {
        if (id_0977 != null && id_0978 != null) {
            if (this.id_0976.Cls_363(25L)) {
                Framebuffer var1 = mc.getFramebuffer();
                if (var1 != null && var1.getColorAttachment() > 0 && var1.textureWidth > 0 && var1.textureHeight > 0) {
                    this.id_0979 = Cls_645.id_0985();
                    float var2 = this.id_0979 - 0.5F;
                    float var3;
                    float var4;
                    byte var5;
                    if (var2 >= 0.0F) {
                        var3 = Math.max(0.005F, var2);
                        var4 = 0.5F;
                        if (var2 > 5.0F) {
                            var5 = 7;
                        } else if (var2 > 3.0F) {
                            var5 = 5;
                        } else {
                            var5 = 3;
                        }
                    } else {
                        float var6 = MathHelper.clamp(this.id_0979 / 0.5F, 0.0F, 1.0F);
                        var4 = 1.0F - 0.5F * var6;
                        var3 = 0.005F;
                        var5 = 3;
                    }

                    Cls_788 var16 = (Cls_788)id_0974.get();
                    Cls_788 var7 = (Cls_788)id_0975.get();
                    var16.setDownscale(var4).setLinear();
                    var7.setDownscale(var4).setLinear();
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    int var8 = Cls_182.getScaledWidth();
                    int var9 = Cls_182.getScaledHeight();
                    id_0977.id_0986();
                    id_0977.FakePlayerModule(var3, var1.textureWidth, var1.textureHeight);
                    var16.setup();
                    var1.beginRead();
                    RenderSystem.setShaderTexture(0, var1.getColorAttachment());
                    this.id_0987(0.0F, 0.0F, var8, var9);
                    var16.stop();
                    Cls_788[] var10 = this.id_0981;
                    var10[0] = var16;
                    var10[1] = var7;

                    for (int var11 = 1; var11 < var5; var11++) {
                        int var12 = var11 & 1;
                        int var13 = var12 ^ 1;
                        Cls_788 var14 = var10[var13];
                        Cls_788 var15 = var10[var12];
                        var15.setup();
                        var14.beginRead();
                        RenderSystem.setShaderTexture(0, var14.getColorAttachment());
                        id_0977.FakePlayerModule(var3, var14.textureWidth, var14.textureHeight);
                        this.id_0987(0.0F, 0.0F, var8, var9);
                        var14.endRead();
                        var15.stop();
                    }

                    id_0978.id_0986();

                    for (int var17 = 0; var17 < var5; var17++) {
                        int var18 = var17 & 1;
                        int var19 = var18 ^ 1;
                        Cls_788 var20 = var10[var18];
                        Cls_788 var21 = var10[var19];
                        var21.setup();
                        var20.beginRead();
                        RenderSystem.setShaderTexture(0, var20.getColorAttachment());
                        id_0978.FakePlayerModule(var3, var20.textureWidth, var20.textureHeight);
                        this.id_0987(0.0F, 0.0F, var8, var9);
                        var20.endRead();
                        var20.stop();
                    }

                    var1.endRead();
                    var1.beginWrite(true);
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                }
            }
        }
    }

    private static Cls_788 id_0982() {
        return new Cls_788(false).setLinear();
    }

    public void Cls_054(float var1) {
        this.id_0980 = var1;
    }

    public static int id_0988() {
        return ((Cls_788)id_0975.get()).getColorAttachment();
    }

    public void id_0989(float var1) {
        this.id_0979 = var1;
    }

    private void id_0987(float var1, float var2, float var3, float var4) {
        byte var5 = -1;
        BufferBuilder var6 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var6.vertex(var1, var2, 0.0F).texture(0.0F, 1.0F).color(var5);
        var6.vertex(var1, var2 + var4, 0.0F).texture(0.0F, 0.0F).color(var5);
        var6.vertex(var1 + var3, var2 + var4, 0.0F).texture(1.0F, 0.0F).color(var5);
        var6.vertex(var1 + var3, var2, 0.0F).texture(1.0F, 1.0F).color(var5);
        BufferRenderer.drawWithGlobalProgram(var6.end());
    }

    private static Cls_788 id_0983() {
        return new Cls_788(false).setLinear();
    }

    public void id_0990() {
        id_0977 = new Cls_725(Moondlc.id("kawase_down/data"));
        id_0978 = new Cls_725(Moondlc.id("kawase_up/data"));
    }
}
