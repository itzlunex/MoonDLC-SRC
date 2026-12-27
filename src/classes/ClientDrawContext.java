package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec2f;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class ClientDrawContext extends DrawContext implements ClientAccess {
    private final DrawContext context;

    protected ClientDrawContext(DrawContext context) {
        super(MinecraftClient.getInstance(), ((DrawContextAccessor)context).getVertexConsumers());
        this.context = context;
    }

    public static ClientDrawContext of(DrawContext drawContext) {
        return new ClientDrawContext(drawContext);
    }

    public MatrixStack getContext() {
        return this.getMatrices();
    }

    public void drawRoundedRect(float x, float y, float width, float height, BorderRadius borderRadius, GradientColors colors) {
        RenderUtil.drawGradientRoundedRect(this.getMatrices(), x, y, width, height, borderRadius, colors);
    }

    public void drawRoundedRect(float x, float y, float width, float height, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawRoundedRect(this.getMatrices(), x, y, width, height, borderRadius, color);
    }

    public void drawTexture(Identifier texture, Bounds bounds) {
        this.drawTexture(texture, bounds, ClientColor.BLACK);
    }

    public void drawTexture(Identifier texture, float x, float y, float width, float height, float u, float u2, float v, float v2, ClientColor color) {
        RenderUtil.drawTexture(this.getMatrices(), texture, x, y, width, height, u, u2, v, v2, color);
    }

    public void drawTexture(Identifier texture, Bounds bounds, ClientColor color) {
        RenderUtil.drawTexture(this.getMatrices(), texture, bounds.getX(), bounds.getY(), bounds.getWidth(), bounds.getHeight(), color);
    }

    public void drawTexture(Identifier texture, float x, float y, float width, float height) {
        RenderUtil.drawTexture(this.getMatrices(), texture, x, y, width, height, ClientColor.BLACK);
    }

    public void drawTexture(Identifier texture, float x, float y, float width, float height, ClientColor color) {
        RenderUtil.drawTexture(this.getMatrices(), texture, x, y, width, height, color);
    }

    public void drawText(SizedFont sizedFont, Text text, float x, float y) {
        MsdfTextDrawer.drawText(sizedFont.getFont(), text, sizedFont.getSize(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void drawText(SizedFont font, String text, float x, float y, ClientColor black) {
        MsdfTextDrawer.drawText(font.getFont(), text, font.getSize(), black.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void popMatrix() {
        this.getMatrices().pop();
    }

    public void pushMatrix() {
        this.getMatrices().push();
    }

    public void drawSquircleTexture(Identifier texture, float x, float y, float width, float height, float softness, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawBlurredTexture(this.getMatrices(), texture, x, y, width, height, softness, borderRadius, color);
    }

    public VertexConsumerProvider getVertexConsumerProvider() {
        return ((DrawContextAccessor)this).getVertexConsumers();
    }

    public void drawSprite(MenuSprite sprite, float x, float y, float width, float height, ClientColor color) {
        RenderUtil.drawSprite(this.getMatrices(), sprite, x, y, width, height, color);
    }

    public void drawShadow(float x, float y, float w, float h, float var5, BorderRadius borderRadius, ClientColor backgroundColor) {
        RenderUtil.render(this.getMatrices(), x, y, w, h, var5, borderRadius, backgroundColor);
    }

    public void drawRect(float x, float y, float width, float height, ClientColor color) {
        RenderUtil.drawRect(this.getMatrices(), x, y, width, height, color);
    }

    public void drawHead(LivingEntity entity, float x, float y, float size, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawEntityHead(this.getMatrices(), entity, x, y, size, borderRadius, color);
    }

    public void drawHead(AbstractClientPlayerEntity player, float x, float y, float size, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawPlayerHead(this.getMatrices(), player, x, y, size, borderRadius, color);
    }

    public void drawLine(Vec2f start, Vec2f end, ClientColor color) {
        RenderUtil.drawLine(this.getMatrices(), start, end, color);
    }

    public void drawItem(Item item, float x, float y, float x2) {
        this.drawItem(item.getDefaultStack(), x, y, x2);
    }

    public void drawItem(ItemStack item, float x, float y, float x2) {
        this.getMatrices().push();
        this.getMatrices().translate(x, y, 0.0F);
        this.getMatrices().scale(x2, x2, x2);
        DiffuseLighting.disableGuiDepthLighting();
        this.drawItem(item, 0, 0);
        DiffuseLighting.disableGuiDepthLighting();
        this.getMatrices().pop();
    }

    public void drawBezier(Vec2f start, Vec2f control, Vec2f control2, Vec2f end, ClientColor color, int segments) {
        RenderUtil.drawBezierCurve(this.getMatrices(), start, control, control2, end, color, segments);
    }

    public DrawContext getOriginalContext() {
        return this.context;
    }

    public void drawClientRect(float x, float y, float width, float height, float var5, float var6, float spread) {
        float topLeftRadius = GlassSettings.id_9769();
        if (GlassSettings.isGlassDisabled()) {
            this.drawBlurredRect(x, y, width, height, 45.0F, spread, BorderRadius.all(topLeftRadius), ClientColor.BLACK.withAlpha(255.0F * var5 * GlassSettings.getFlatFactor()));
        }

        if (GlassSettings.isGlassEnabled()) {
            this.drawLiquidGlass(
                x, y, width, height, spread, Math.max(0.0F, GlassSettings.id_9767() - GlassSettings.id_9767() * 0.85F * var6), BorderRadius.all(topLeftRadius), ClientColor.BLACK.withAlpha(255.0F * var5 * GlassSettings.getGlassFactor())
            );
        }

        boolean var9 = Moondlc.getInstance().getThemeManager().getTheme() == ClientTheme.id_0523;
        float var10 = GlassSettings.id_9768() / 100.0F;
        float var11 = var9 ? 0.8F - (0.8F - var10) * GlassSettings.getGlassFactor() : 0.7F;
        this.drawSquircle(x, y, width, height, spread, BorderRadius.all(topLeftRadius), ThemeColorSetting.getBackgroundColor().withAlpha(255.0F * var11 * var5));
    }

    public void drawBlurredRect(float x, float y, float width, float height, float softness, float spread, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawShadow(this.getMatrices(), x, y, width, height, softness, spread, borderRadius, color);
    }

    public void drawBlurredRect(float x, float y, float width, float height, float blurRadius, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawBlurredRect(this.getMatrices(), x, y, width, height, blurRadius, borderRadius, color);
    }

    public void drawLiquidGlass(float x, float y, float width, float height, float spread, float var6, BorderRadius borderRadius, ClientColor black) {
        borderRadius = new BorderRadius(
            borderRadius.topLeftRadius() * spread / 2.0F,
            borderRadius.topRightRadius() * spread / 2.0F,
            borderRadius.bottomLeftRadius() * spread / 2.0F,
            borderRadius.bottomRightRadius() * spread / 2.0F
        );
        float var9 = Math.abs(var6 - 0.08F) < 1.0E-4F ? GlassSettings.id_9767() : var6;
        RenderUtil.drawLiquidGlass(
            this.getMatrices(),
            x - 5.0F * GlassSettings.getFlatFactor(),
            y - 5.0F * GlassSettings.getFlatFactor(),
            width + 10.0F * GlassSettings.getFlatFactor(),
            height + 10.0F * GlassSettings.getFlatFactor(),
            borderRadius,
            black,
            black.getAlpha() / 255.0F * GlassSettings.getGlassFactor(),
            (GlassSettings.id_9765() + (height == 240.0F ? 2.0F : 1.0F)) * GlassSettings.getGlassFactor(),
            black.withAlpha(255.0F),
            1.0F,
            true,
            0.0F,
            var9 * GlassSettings.getGlassFactor(),
            spread,
            false
        );
    }

    public void drawLiquidGlass(float x, float y, float width3, float height, float spread, BorderRadius borderRadius, ClientColor color, boolean var8) {
        borderRadius = new BorderRadius(
            borderRadius.topLeftRadius() * spread / 2.0F,
            borderRadius.topRightRadius() * spread / 2.0F,
            borderRadius.bottomLeftRadius() * spread / 2.0F,
            borderRadius.bottomRightRadius() * spread / 2.0F
        );
        RenderUtil.drawLiquidGlass(
            this.getMatrices(),
            x,
            y,
            width3,
            height,
            borderRadius,
            color,
            color.getAlpha() / 255.0F,
            GlassSettings.id_9765() + (height == 240.0F ? 2.0F : 1.0F),
            color.withAlpha(255.0F),
            1.0F,
            true,
            0.0F,
            GlassSettings.id_9767(),
            spread,
            var8
        );
    }

    public void drawRoundedTexture(Identifier texture, float x, float y, float width, float height, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawRoundedTexture(this.getMatrices(), texture, x, y, width, height, borderRadius, color);
    }

    public void drawRoundedTexture(Identifier texture, float x, float y, float width, float height, BorderRadius borderRadius) {
        RenderUtil.drawRoundedTexture(this.getMatrices(), texture, x, y, width, height, borderRadius);
    }

    public void drawRoundedBorder(float x, float y, float width, float height, float thickness, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawRoundedBorder(this.getMatrices(), x, y, width, height, thickness, borderRadius, color);
    }

    private void drawBatchItem(LivingEntity entity, World world, ItemStack stack, int var4, int var5, int seed) {
        this.drawBatchItem(entity, world, stack, var4, var5, seed, 0);
    }

    public void drawBatchItem(ItemStack stack, int var2, int var3) {
        this.drawBatchItem(mc.player, mc.world, stack, var2, var3, 0);
    }

    private void drawBatchItem(LivingEntity entity, World world, ItemStack stack, int var4, int var5, int seed, int var7) {
        MatrixStack matrices = this.getMatrices();
        ItemRenderState itemRenderState = ((DrawContextAccessor)this.context).getItemRenderState();
        Immediate vertexConsumers = ((DrawContextAccessor)this.context).getVertexConsumers();
        if (!stack.isEmpty()) {
            mc.getItemModelManager().update(itemRenderState, stack, ModelTransformationMode.GUI, false, world, entity, seed);
            matrices.push();
            matrices.translate(var4 + 8, var5 + 8, 150 + (itemRenderState.hasDepth() ? var7 : 0));

            try {
                matrices.scale(16.0F, -16.0F, 16.0F);
                boolean var11 = !itemRenderState.isSideLit();
                if (var11) {
                    DiffuseLighting.disableGuiDepthLighting();
                }

                itemRenderState.render(matrices, vertexConsumers, 15728880, OverlayTexture.DEFAULT_UV);
                if (var11) {
                    DiffuseLighting.enableGuiDepthLighting();
                }
            } catch (Throwable cause) {
                CrashReport renderingItemReport = CrashReport.create(cause, "Rendering item");
                CrashReportSection itemBeingRenderedSection = renderingItemReport.addElement("Item being rendered");
                itemBeingRenderedSection.add("Item Type", () -> String.valueOf(stack.getItem()));
                itemBeingRenderedSection.add("Item Components", () -> String.valueOf(stack.getComponents()));
                itemBeingRenderedSection.add("Item Foil", () -> String.valueOf(stack.hasGlint()));
                throw new CrashException(renderingItemReport);
            }

            matrices.pop();
        }
    }

    public void drawFadeoutText(SizedFont sizedFont, String text, float x, float y, ClientColor color, float var6, float var7) {
        MsdfTextDrawer.id_6167(sizedFont.getFont(), text, sizedFont.getSize(), color.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F, true, var6, var7);
    }

    public void drawFadeoutText(SizedFont sizedFont, String text, float x, float y, ClientColor color, float var6, float var7, float var8) {
        MsdfTextDrawer.drawText(sizedFont.getFont(), text, sizedFont.getSize(), color.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F, true, var6, var7, var8);
    }

    public void drawLoadingRect(float x, float y, float var3, float h, float var5, BorderRadius borderRadius, ClientColor clientColor) {
        RenderUtil.addQuad(this.getMatrices(), x, y, var3, h, var5, borderRadius, clientColor);
    }

    public void drawSquircle(float x, float y, float c, float d, float spread, BorderRadius borderRadius, ClientColor color) {
        RenderUtil.drawSoftRoundedRect(this.getMatrices(), x, y, c, d, spread, borderRadius, color);
    }

    public void drawRightText(SizedFont font, String text, float var3, float y, ClientColor color4) {
        this.drawText(font, text, var3 - font.getFont().getWidth(text, font.getSize()), y, color4);
    }

    public void drawCenteredText(SizedFont font, String text, float var3, float y, ClientColor color) {
        this.drawText(font, text, var3 - font.getFont().getWidth(text, font.getSize()) / 2.0F, y, color);
    }
}
