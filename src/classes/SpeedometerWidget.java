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

public class SpeedometerWidget extends AbstractWidget {
    private final float[] id_6223 = new float[40];
    private int id_2226;
    private long lastTime;
    private float current2 = 1.0F;
    private final ModeWidgetSetting emotka = new ModeWidgetSetting("Emotka", List.of("Right", "Left"), "Right");
    private final ModeWidgetSetting speedUnit = new ModeWidgetSetting("Speed Unit", List.of("BPS", "KM/H"), "BPS");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Speed Graph";
    }

    public SpeedometerWidget() {
        super(80.0F, 120.0F);
        this.widgetSize.onChange(v -> this.Cls_429((Float)v));
        this.addSetting(this.emotka);
        this.addSetting(this.speedUnit);
        this.addSetting(this.widgetSize);
    }

    private void Cls_429(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private void Cls_083(float var1) {
        long now = System.currentTimeMillis();
        if (now - this.lastTime >= 80L) {
            this.id_6223[this.id_2226] = var1;
            this.id_2226 = (this.id_2226 + 1) % 40;
            this.lastTime = now;
        }
    }

    @Override
    public void render(MatrixStack matrices) {
        if (mc.player != null) {
            float var2 = (float)RandomMath.id_6227(mc.player);
            this.Cls_083(var2);
            float deltaTime = this.getDeltaTime();
            float scale = this.computeCurrent(true, deltaTime);
            if (this.isShown()) {
                float x2 = this.roundToHalf(this.getDraggable().getX());
                float y = this.roundToHalf(this.getDraggable().getY());
                matrices.push();
                float x = 0.92F + 0.08F * scale;
                matrices.translate(x2 + 43.0F, y + 18.0F, 0.0F);
                matrices.scale(x, x, 1.0F);
                matrices.translate(-(x2 + 43.0F), -(y + 18.0F), 0.0F);
                MaskStack.drawGlass(matrices, x2, y, 86.0F, 36.0F, scale, 6.0F);
                MaskStack.drawRoundedRect(matrices, x2, y, 86.0F, 16.0F, MaskStack.vector4f, 0.35F, scale);
                MaskStack.drawRoundedRect(matrices, x2 + 1.0F, y + 16.0F, 84.0F, scale);
                this.current2 = this.smoothTo(this.current2, this.emotka.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
                MaskStack.render(matrices, x2, y, 86.0F, "Speed", "y", Fonts.ICOMOON, scale, this.current2);
                boolean kmH = this.speedUnit.isSelected("KM/H");
                float var9 = kmH ? var2 * 3.6F : var2;
                String text = kmH ? String.format("%.1f km/h", var9) : String.format("%.2f bps", var9);
                this.getSfSemiboldFont().draw(matrices, text, x2 + 6.0F, y + 19.0F, 6.4F, MaskStack.whiteWithAlpha(scale), 0.0F);
                float x3 = x2 + 5.0F;
                float var12 = y + 31.0F;
                float width = 76.0F;
                this.drawRoundedRect(matrices, x3, y + 18.0F, width, 14.0F, scale);
                this.addLine(matrices, x3, var12, width, 12.0F, scale);
                matrices.pop();
                this.getDraggable().setWidth(86.0F);
                this.getDraggable().setHeight(36.0F);
            }
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, float scale) {
        Color themeColor = ThemeColorUtil.getThemeColor();
        Color color = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(38.0F * scale));
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y + height / 2.0F, width, 0.5F, 0.0F, color);
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x + width / 2.0F, y, 0.5F, height, 0.0F, color);
    }

    private float id_6229(float var1, float y3, float var3, float var4, float var5) {
        float var6 = var5 * var5;
        float var7 = var6 * var5;
        return 0.5F
            * (
                2.0F * y3
                    + (-var1 + var3) * var5
                    + (2.0F * var1 - 5.0F * y3 + 4.0F * var3 - var4) * var6
                    + (-var1 + 3.0F * y3 - 3.0F * var3 + var4) * var7
            );
    }

    private void addLine(MatrixStack matrices, float x32, float var3, float width, float var5, float scale) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        Color themeColor = ThemeColorUtil.getThemeColor(Math.round(235.0F * scale));
        byte var10 = 3;

        for (int i = 0; i < 39; i++) {
            int var12 = (this.id_2226 + Math.max(0, i - 1)) % 40;
            int var13 = (this.id_2226 + i) % 40;
            int var14 = (this.id_2226 + i + 1) % 40;
            int var15 = (this.id_2226 + Math.min(39, i + 2)) % 40;
            float var16 = var3 - Math.min(this.id_6223[var12], 10.0F) / 10.0F * var5;
            float y3 = var3 - Math.min(this.id_6223[var13], 10.0F) / 10.0F * var5;
            float var18 = var3 - Math.min(this.id_6223[var14], 10.0F) / 10.0F * var5;
            float var19 = var3 - Math.min(this.id_6223[var15], 10.0F) / 10.0F * var5;
            float x3 = x32 + i / 39.0F * width;
            float var21 = x32 + (i + 1) / 39.0F * width;
            float x = x3;
            float y = y3;

            for (int j = 1; j <= var10; j++) {
                float var25 = (float)j / var10;
                float x2 = x3 + (var21 - x3) * var25;
                float y2 = this.id_6229(var16, y3, var18, var19, var25);
                buffer.vertex(matrix, x, y, 0.0F).color(themeColor.getRGB());
                buffer.vertex(matrix, x2, y2, 0.0F).color(themeColor.getRGB());
                x = x2;
                y = y2;
            }
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.disableBlend();
    }
}
