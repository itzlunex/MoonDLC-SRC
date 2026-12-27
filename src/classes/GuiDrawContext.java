package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class GuiDrawContext extends DrawContext implements GuiClientAccess {
    private final DrawContext context;

    public GuiDrawContext(Immediate vertexConsumers) {
        super(mc, vertexConsumers);
        this.context = this;
    }

    public GuiDrawContext(DrawContext context) {
        super(mc, ((DrawContextAccessor)context).getVertexConsumers());
        this.context = context;
    }

    public static GuiDrawContext of(DrawContext context) {
        return new GuiDrawContext(context);
    }

    public void enableScissor(int x, int y, int x2, int y2) {
        if (this.context != this && this.context != null) {
            this.context.enableScissor(x, y, x2, y2);
        } else {
            super.enableScissor(x, y, x2, y2);
        }
    }

    public void disableScissor() {
        if (this.context != this && this.context != null) {
            this.context.disableScissor();
        } else {
            super.disableScissor();
        }
    }

    public void drawText(GuiFontMetrics guiFontMetrics, String text, float x, float y, GuiColor color) {
        GuiTextDrawer.id_2228(guiFontMetrics.id_2229(), text, guiFontMetrics.id_2230(), color.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void drawText(GuiFontMetrics guiFontMetrics, String text, float x, float y, GuiGradientColors color) {
        GuiTextDrawer.id_2232(guiFontMetrics.id_2229(), text, guiFontMetrics.id_2230(), color, this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void drawText(GuiFontMetrics guiFontMetrics, Text text, float x, float y) {
        GuiTextDrawer.id_2233(guiFontMetrics.id_2229(), text, guiFontMetrics.id_2230(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void drawText(GuiFontMetrics guiFontMetrics, Text text, float x, float y, float alpha) {
        GuiTextDrawer.id_2234(guiFontMetrics.id_2229(), text, guiFontMetrics.id_2230(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F, (int)alpha);
    }

    public void drawSquircle(float x, float y, float width, float height, float var5, GuiBorderRadius borderRadius, GuiColor color) {
        GuiRenderUtil.drawRoundedRect(this.getMatrices(), x, y, width, height, var5, borderRadius, color);
    }

    public void drawRoundedRect(float x, float y, float width, float height, GuiBorderRadius borderRadius, GuiColor color) {
        GuiRenderUtil.drawRoundedRect(this.getMatrices(), x, y, width, height, borderRadius, color);
    }

    public void drawRoundedRect(float x, float y, float w, float h, GuiBorderRadius borderRadius, GuiGradientColors guiGradientColors) {
        GuiRenderUtil.addQuad(this.getMatrices(), x, y, w, h, borderRadius, guiGradientColors);
    }

    public void drawRect(float x, float y, float width, float height, GuiColor color) {
        GuiRenderUtil.addQuad(this.getMatrices(), x, y, width, height, color);
    }

    public int drawTextWithBackground(TextRenderer textRenderer, Text text, int x, int y, int var5, GuiBorderRadius borderRadius, GuiColor color2, GuiColor color) {
        int x2 = x - 3;
        int y2 = y - 2;
        int width = var5 + 6;
        Objects.requireNonNull(textRenderer);
        this.drawRoundedRect(x2, y2, width, 13.0F, borderRadius, color);
        return this.drawText(textRenderer, text, x, y, color2.toArgb(), true);
    }

    public void drawSprite(GuiIcon guiIcon, float x, float y, float var4, float var5, GuiColor color) {
        GuiRenderUtil.drawGuiIcon(this.getMatrices(), guiIcon, x, y, var4, var5, color);
    }

    public void drawRoundedCorner(float x, float y, float w, float h, float thickness, float var6, GuiColor color, GuiBorderRadius borderRadius) {
        w = Math.round(w);
        h = Math.round(h);
        this.enableScissor((int)Math.ceil(x - 10.0F), (int)(y - 10.0F), (int)(x + var6), (int)(y + var6));
        this.drawRoundedBorder(x, y, w, h, thickness, borderRadius, color);
        this.disableScissor();
        this.enableScissor((int)(x + w - var6), (int)(y - 10.0F), (int)(x + w + 10.0F), (int)(y + var6));
        this.drawRoundedBorder(x, y, w, h, thickness, borderRadius, color);
        this.disableScissor();
        this.enableScissor((int)(x - 10.0F), (int)(y + h - var6), (int)(x + var6), (int)(y + h + 10.0F));
        this.drawRoundedBorder(x, y, w, h, thickness, borderRadius, color);
        this.disableScissor();
        this.enableScissor((int)(x + w - var6), (int)(y + h - var6), (int)(x + w + 10.0F), (int)(y + h + 10.0F));
        this.drawRoundedBorder(x, y, w, h, thickness, borderRadius, color);
        this.disableScissor();
    }

    public void drawRoundedBorder(float x, float y, float w, float h, float thickness, GuiBorderRadius borderRadius, GuiColor color) {
        GuiRenderUtil.drawRoundedBorder(this.getMatrices(), x, y, w, h, thickness, borderRadius, color);
    }

    public void drawTexture(Identifier id, float x, float y, float width4, float width42, GuiColor color) {
        GuiRenderUtil.addQuad(this.getMatrices(), id, x, y, width4, width42, color);
    }

    public void pushMatrix() {
        this.getMatrices().push();
    }

    public void popMatrix() {
        this.getMatrices().pop();
    }
}
