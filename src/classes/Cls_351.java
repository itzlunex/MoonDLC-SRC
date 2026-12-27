package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class Cls_351 extends Cls_248 {
    private final float[] id_6223 = new float[40];
    private int id_2226;
    private long id_6224;
    private float id_6225 = 1.0F;
    private final Cls_619 id_6226 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_6001 = new Cls_619("Speed Unit", List.of("BPS", "KM/H"), "BPS");
    private final Cls_454 Cls_328 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Speed Graph";
    }

    public Cls_351() {
        super(80.0F, 120.0F);
        this.Cls_328.id_1769(v -> this.Cls_429((Float)v));
        this.id_1771(this.id_6226);
        this.id_1771(this.id_6001);
        this.id_1771(this.Cls_328);
    }

    private void Cls_429(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void Cls_083(float var1) {
        long var2 = System.currentTimeMillis();
        if (var2 - this.id_6224 >= 80L) {
            this.id_6223[this.id_2226] = var1;
            this.id_2226 = (this.id_2226 + 1) % 40;
            this.id_6224 = var2;
        }
    }

    @Override
    public void id_1772(MatrixStack var1) {
        if (mc.player != null) {
            float var2 = (float)Cls_798.id_6227(mc.player);
            this.Cls_083(var2);
            float var3 = this.id_1773();
            float var4 = this.id_1775(true, var3);
            if (this.id_0232()) {
                float var5 = this.id_1778(this.id_1768().getX());
                float var6 = this.id_1778(this.id_1768().getY());
                var1.push();
                float var7 = 0.92F + 0.08F * var4;
                var1.translate(var5 + 43.0F, var6 + 18.0F, 0.0F);
                var1.scale(var7, var7, 1.0F);
                var1.translate(-(var5 + 43.0F), -(var6 + 18.0F), 0.0F);
                Cls_373.id_4282(var1, var5, var6, 86.0F, 36.0F, var4, 6.0F);
                Cls_373.id_0044(var1, var5, var6, 86.0F, 16.0F, Cls_373.id_1780, 0.35F, var4);
                Cls_373.id_1781(var1, var5 + 1.0F, var6 + 16.0F, 84.0F, var4);
                this.id_6225 = this.id_1776(this.id_6225, this.id_6226.id_1782("Right") ? 1.0F : 0.0F, var3, 12.0F);
                Cls_373.id_1783(var1, var5, var6, 86.0F, "Speed", "y", Cls_121.Cls_517, var4, this.id_6225);
                boolean var8 = this.id_6001.id_1782("KM/H");
                float var9 = var8 ? var2 * 3.6F : var2;
                String var10 = var8 ? String.format("%.1f km/h", var9) : String.format("%.2f bps", var9);
                this.id_1786().id_1789(var1, var10, var5 + 6.0F, var6 + 19.0F, 6.4F, Cls_373.id_1788(var4), 0.0F);
                float var11 = var5 + 5.0F;
                float var12 = var6 + 31.0F;
                float var13 = 76.0F;
                this.id_5507(var1, var11, var6 + 18.0F, var13, 14.0F, var4);
                this.id_6228(var1, var11, var12, var13, 12.0F, var4);
                var1.pop();
                this.id_1768().setWidth(86.0F);
                this.id_1768().setHeight(36.0F);
            }
        }
    }

    private void id_5507(MatrixStack var1, float var2, float var3, float var4, float var5, float var6) {
        Color var7 = Cls_217.id_1905();
        Color var8 = new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.round(38.0F * var6));
        Cls_058.id_1192.id_1790(var1, var2, var3 + var5 / 2.0F, var4, 0.5F, 0.0F, var8);
        Cls_058.id_1192.id_1790(var1, var2 + var4 / 2.0F, var3, 0.5F, var5, 0.0F, var8);
    }

    private float id_6229(float var1, float var2, float var3, float var4, float var5) {
        float var6 = var5 * var5;
        float var7 = var6 * var5;
        return 0.5F
            * (
                2.0F * var2
                    + (-var1 + var3) * var5
                    + (2.0F * var1 - 5.0F * var2 + 4.0F * var3 - var4) * var6
                    + (-var1 + 3.0F * var2 - 3.0F * var3 + var4) * var7
            );
    }

    private void id_6228(MatrixStack var1, float var2, float var3, float var4, float var5, float var6) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        Matrix4f var7 = var1.peek().getPositionMatrix();
        BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        Color var9 = Cls_217.id_1787(Math.round(235.0F * var6));
        byte var10 = 3;

        for (int var11 = 0; var11 < 39; var11++) {
            int var12 = (this.id_2226 + Math.max(0, var11 - 1)) % 40;
            int var13 = (this.id_2226 + var11) % 40;
            int var14 = (this.id_2226 + var11 + 1) % 40;
            int var15 = (this.id_2226 + Math.min(39, var11 + 2)) % 40;
            float var16 = var3 - Math.min(this.id_6223[var12], 10.0F) / 10.0F * var5;
            float var17 = var3 - Math.min(this.id_6223[var13], 10.0F) / 10.0F * var5;
            float var18 = var3 - Math.min(this.id_6223[var14], 10.0F) / 10.0F * var5;
            float var19 = var3 - Math.min(this.id_6223[var15], 10.0F) / 10.0F * var5;
            float var20 = var2 + var11 / 39.0F * var4;
            float var21 = var2 + (var11 + 1) / 39.0F * var4;
            float var22 = var20;
            float var23 = var17;

            for (int var24 = 1; var24 <= var10; var24++) {
                float var25 = (float)var24 / var10;
                float var26 = var20 + (var21 - var20) * var25;
                float var27 = this.id_6229(var16, var17, var18, var19, var25);
                var8.vertex(var7, var22, var23, 0.0F).color(var9.getRGB());
                var8.vertex(var7, var26, var27, 0.0F).color(var9.getRGB());
                var22 = var26;
                var23 = var27;
            }
        }

        BufferRenderer.drawWithGlobalProgram(var8.end());
        RenderSystem.disableBlend();
    }
}
