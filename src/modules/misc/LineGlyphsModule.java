package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "Line Glyphs", category = ModuleCategory.id_2775, desc = "Floating angular glyph lines in front of the player")
public class LineGlyphsModule extends ModuleBase {
    private static LineGlyphsModule id_2682;
    private final Cls_366 id_0234 = new Cls_366(this, "Count")
        .id_0154(10.0F)
        .id_0155(200.0F)
        .id_0156(5.0F)
        .id_0157(70.0F);
    public final Cls_214 id_7761 = new Cls_214(this, "Slow Speed").id_0305(false);
    private final Cls_575 id_2765 = new Cls_575(this, "Color");
    private final Cls_743 id_7762 = new Cls_743(this.id_2765, "Theme").id_1416();
    private final Cls_743 id_6546 = new Cls_743(this.id_2765, "Rainbow");
    private final Cls_743 id_0846 = new Cls_743(this.id_2765, "Single");
    private final List<Cls_522> id_7763 = new ArrayList<>();
    public final Random id_6598 = new Random(93882L);
    private final Cls_255<Cls_024> id_7764 = this::id_6838;
    private final Cls_255<Cls_657> id_2881 = this::id_7765;
    private static final int id_7766 = 519026664;
    private static final int id_0706 = 1212293091;

    public LineGlyphsModule() {
        id_2682 = this;
    }

    @Override
    public void nt() {
        this.id_7763.clear();
    }

    @Override
    public void nc() {
        this.id_7763.clear();
    }

    public int[] id_7771() {
        return new int[]{this.id_6598.nextInt(0, 4) * 90, this.id_6598.nextInt(-1, 2) * 90};
    }

    private int[] id_7772() {
        double var1 = 0.0;
        int var3 = 0;
        int var4 = 0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var13 = null;

        var1 = ((Number)mc.options.getFov().getValue()).doubleValue();
        var3 = Math.round((float)(mc.player.getYaw() - var1 * 0.75));
        var4 = Math.round((float)(mc.player.getYaw() + var1 * 0.75)) + 1;
        if (var4 <= var3) {
            var4 = var3 + 1;
        }

        var5 = Math.toRadians(this.id_6598.nextInt(var3, var4));
        var7 = this.id_6598.nextInt(6, 24);
        var9 = (int)(-(Math.sin(var5) * var7));
        var10 = this.id_6598.nextInt(0, 12);
        var11 = (int)(Math.cos(var5) * var7);
        Vec3d var12 = mc.player.getEyePos();
        var13 = new int[]{(int)var12.x + var9, (int)var12.y + var10, (int)var12.z + var11};
        return var13;
    }

    public int[] id_1664(int[] var1, int[] var2, int var3) {
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int[] var13 = null;

        var4 = Math.toRadians(var2[0]);
        var6 = Math.toRadians((double)var2[1]);
        var8 = var3;
        var10 = (int)(Math.sin(var6) * var8);
        if (var6 != 0.0) {
            var8 = 0.0;
        }

        var11 = (int)(-(Math.sin(var4) * var8));
        var12 = (int)(Math.cos(var4) * var8);
        var13 = new int[]{var1[0] + var11, var1[1] + var10, var1[2] + var12};
        return var13;
    }

    private void id_7779(MatrixStack var1, List var2, Cls_522 var3, Vec3d var4, int var5, float var6, float var7) {
        if (!(var6 <= 0.01F)) {
            RenderSystem.lineWidth(var6);
            BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
            Matrix4f var9 = var1.peek().getPositionMatrix();
            int var10 = var5;

            for (int var11 = 0; var11 < var2.size(); var11++) {
                Vec3d var12 = (Vec3d)var2.get(var11);
                float var13 = var3.id_7780() * (0.25F + (float)var11 / var2.size() / 1.75F) * var7;
                Color var14 = this.id_7781(var10, var13);
                var8.vertex(
                        var9,
                        (float)(var12.x - var4.x),
                        (float)(var12.y - var4.y),
                        (float)(var12.z - var4.z)
                    )
                    .color(var14.getRed(), var14.getGreen(), var14.getBlue(), var14.getAlpha());
                var10 += 180;
            }

            BuiltBuffer var15 = var8.endNullable();
            if (var15 != null) {
                BufferRenderer.drawWithGlobalProgram(var15);
            }
        }
    }

    private Color id_7781(int var1, float var2) {
        String var4 = this.id_2765.id_0343().getName();
        byte var5 = -1;
        switch (var4.hashCode()) {
            case -1818398616:
                if (var4.equals("Single")) {
                    var5 = 1;
                }
                break;
            case -1656737386:
                if (var4.equals("Rainbow")) {
                    var5 = 0;
                }
        }
        Color var3 = switch (var5) {
            case 0 -> {
                float var6 = ((float)System.currentTimeMillis() / 20.0F + var1 * 2.0F)
                    % 360.0F
                    / 360.0F;
                yield Color.getHSBColor(var6, 1.0F, 1.0F);
            }
            case 1 -> Cls_217.id_1905();
            default -> Cls_217.id_1860(var1);
        };
        int var9 = Math.max(0, Math.min(255, (int)(var2 * 255.0F)));
        return new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), var9);
    }

    private void id_7786() {
        if (mc.player != null && mc.world != null) {
            this.id_7763.removeIf(Cls_522::id_7787);
            int var1 = (int)this.id_0234.id_1840();

            while (this.id_7763.size() > var1) {
                this.id_7763.removeFirst();
            }

            int var2 = 8;

            while (var2-- > 0 && this.id_7763.size() < var1) {
                this.id_7763.add(new Cls_522(this, this.id_7772(), this.id_6598.nextInt(7, 13)));
            }

            this.id_7763.forEach(Cls_522::Cls_073);
        } else {
            this.id_7763.clear();
        }
    }

    private void id_6716(MatrixStack var1, float var2) {
        if (!this.id_7763.isEmpty() && mc.gameRenderer != null) {
            Vec3d var3 = mc.gameRenderer.getCamera().getPos();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            int var4 = 0;

            for (Cls_522 var6 : this.id_7763) {
                List var7 = var6.id_7788(var2);
                if (var7.size() < 2) {
                    var4++;
                } else {
                    float var8 = this.id_7789(var6, var3);
                    this.id_7779(var1, var7, var6, var3, var4, var8 * 3.0F, 0.35F);
                    this.id_7779(var1, var7, var6, var3, var4, var8, 1.0F);
                    var4++;
                }
            }

            RenderSystem.lineWidth(1.0F);
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
        }
    }

    private void id_7765(Cls_657 var1) {
        this.id_6716(var1.id_0335(), var1.id_0333());
    }

    private void id_6838(Cls_024 var1) {
        this.id_7786();
    }

    private float id_7789(Cls_522 var1, Vec3d var2) {
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;

        if (var1.id_7308.isEmpty()) {
            var8 = 1.0F;
        } else {
            int[] var3 = (int[])var1.id_7308.getFirst();
            Vec3d var4 = new Vec3d(var3[0], var3[1], var3[2]);
            var5 = var2.distanceTo(var4);
            var7 = (float)Math.max(0.0, Math.min(1.0, 1.0 - var5 / 20.0));
            var8 = 0.15F + 2.85F * var7;
        }

        return var8;
    }

    public int[] id_7791(int[] var1) {
        int var2 = var1[0];
        int var3 = var1[1];
        int var4 = var3;

        for (int var5 = 150; var5 > 0 && Math.abs(var4 - var3) != 90; var5--) {
            var4 = this.id_6598.nextInt(-2, 2) * 90;
        }

        int var7 = var2;

        for (int var6 = 5; var6 > 0 && Math.abs(var7 - var2) != 90; var6--) {
            var7 = this.id_6598.nextInt(0, 4) * 90;
        }

        return new int[]{var7, var4};
    }

    public static LineGlyphsModule id_7793() {
        return id_2682;
    }
}
