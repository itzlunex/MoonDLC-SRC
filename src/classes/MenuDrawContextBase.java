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
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class MenuDrawContextBase extends DrawContext implements ClientHolder {
    private final DrawContext context;

    protected MenuDrawContextBase(DrawContext context) {
        super(MinecraftClient.getInstance(), ((DrawContextAccessor)context).getVertexConsumers());
        this.context = context;
    }

    public static MenuDrawContextBase of(DrawContext context) {
        return new MenuDrawContextBase(context);
    }

    public void drawRoundedRect(float x, float y, float width, float height, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawRoundedRect(this.getMatrices(), x, y, width, height, borderRadius, color);
    }

    public void drawRoundedRect(float x, float y, float width, float height, MenuBorderRadius borderRadius, MenuGradientColors menuVerticalGradient) {
        MenuRenderUtil.drawGradientRoundedRect(this.getMatrices(), x, y, width, height, borderRadius, menuVerticalGradient);
    }

    public void drawTexture(Identifier texture, MenuBounds menuBounds) {
        this.drawTexture(texture, menuBounds, MenuColor.color);
    }

    public void drawTexture(Identifier texture, float x, float y, float width, float height) {
        MenuRenderUtil.drawTexture(this.getMatrices(), texture, x, y, width, height, MenuColor.color);
    }

    public void drawTexture(Identifier texture, float x, float y, float width, float height, float u, float u2, float v, float v2, MenuColor color) {
        MenuRenderUtil.drawTexture(this.getMatrices(), texture, x, y, width, height, u, u2, v, v2, color);
    }

    public void drawTexture(Identifier texture, float x, float y, float width, float height, MenuColor color) {
        MenuRenderUtil.drawTexture(this.getMatrices(), texture, x, y, width, height, color);
    }

    public void drawTexture(Identifier texture, MenuBounds menuBounds, MenuColor color) {
        MenuRenderUtil.drawTexture(this.getMatrices(), texture, menuBounds.getX(), menuBounds.getY(), menuBounds.getWidth(), menuBounds.getHeight(), color);
    }

    public void drawText(MenuSizedFont menuSizedFont, String text, float x, float y, MenuColor color) {
        MenuTextDrawer.id_2303(menuSizedFont.getMenuFont(), text, menuSizedFont.getSize(), color.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void drawText(MenuSizedFont menuSizedFont, Text text, float x, float y) {
        MenuTextDrawer.id_2305(menuSizedFont.getMenuFont(), text, menuSizedFont.getSize(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    public void popMatrix() {
        this.getMatrices().pop();
    }

    public void pushMatrix() {
        this.getMatrices().push();
    }

    public void drawSprite(MenuButtonSprite menuButtonSprite, float x, float y, float width, float height, MenuColor color) {
        MenuRenderUtil.drawSprite(this.getMatrices(), menuButtonSprite, x, y, width, height, color);
    }

    public void drawShadow(float x, float y, float w, float h, float var5, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.render(this.getMatrices(), x, y, w, h, var5, borderRadius, color);
    }

    public void drawRect(float x, float y, float width, float height, MenuColor color) {
        MenuRenderUtil.drawRect(this.getMatrices(), x, y, width, height, color);
    }

    public void drawHead(LivingEntity entity, float x, float y, float size, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawEntityHead(this.getMatrices(), entity, x, y, size, borderRadius, color);
    }

    public void drawHead(AbstractClientPlayerEntity player, float x, float y, float size, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawPlayerHead(this.getMatrices(), player, x, y, size, borderRadius, color);
    }

    public void drawLine(Vec2f start, Vec2f end, MenuColor color) {
        MenuRenderUtil.drawLine(this.getMatrices(), start, end, color);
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

    public void drawItem(Item item, float x, float y, float x2) {
        this.drawItem(item.getDefaultStack(), x, y, x2);
    }

    public void drawBezier(Vec2f start, Vec2f control, Vec2f control2, Vec2f end, MenuColor color, int segments) {
        MenuRenderUtil.drawBezierCurve(this.getMatrices(), start, control, control2, end, color, segments);
    }

    public void drawClientRect(float x, float y, float c, float d, float var5, float var6, float spread) {
        this.drawSquircle(x, y, c, d, spread, MenuBorderRadius.all(6.0F), MenuColorsStub.createMenuColorsStub().computeColor(178.5F));
    }

    public void drawBlurredRect(float x, float y, float width, float height, float blurRadius, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawBlurredRect(this.getMatrices(), x, y, width, height, blurRadius, borderRadius, color);
    }

    public void drawBlurredRect(float x, float y, float width, float height, float softness, float spread, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawShadow(this.getMatrices(), x, y, width, height, softness, spread, borderRadius, color);
    }

    public void drawLiquidGlass(float var1, float var2, float var3, float var4, float spread, float var6, MenuBorderRadius borderRadius, MenuColor color) {
        borderRadius = new MenuBorderRadius(
            borderRadius.topLeftRadius() * spread / 2.0F,
            borderRadius.topRightRadius() * spread / 2.0F,
            borderRadius.bottomLeftRadius() * spread / 2.0F,
            borderRadius.bottomRightRadius() * spread / 2.0F
        );
        MenuRenderUtil.id_0903(
            this.getMatrices(),
            var1 - 5.0F,
            var2 - 5.0F,
            var3 + 10.0F,
            var4 + 10.0F,
            borderRadius,
            color,
            color.getValue4() / 255.0F,
            var4 == 240.0F ? 100 : 50,
            color.createColor(255.0F),
            1.0F,
            true,
            0.0F,
            var6,
            spread,
            false
        );
    }

    public void drawLiquidGlass(float x, float y, float width, float height, float spread, MenuBorderRadius borderRadius, MenuColor color, boolean var8) {
        borderRadius = new MenuBorderRadius(
            borderRadius.topLeftRadius() * spread / 2.0F,
            borderRadius.topRightRadius() * spread / 2.0F,
            borderRadius.bottomLeftRadius() * spread / 2.0F,
            borderRadius.bottomRightRadius() * spread / 2.0F
        );
        MenuRenderUtil.drawLiquidGlass(
            this.getMatrices(),
            x,
            y,
            width,
            height,
            borderRadius,
            color,
            color.getValue4() / 255.0F,
            height == 240.0F ? 100.0F : 50.0F,
            color.createColor(255.0F),
            1.0F,
            true,
            0.0F,
            0.08F,
            spread,
            var8
        );
    }

    public void drawRoundedTexture(Identifier texture, float x, float y, float width, float height, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawRoundedTexture(this.getMatrices(), texture, x, y, width, height, borderRadius, color);
    }

    public void drawRoundedTexture(Identifier texture, float x, float y, float width, float height, MenuBorderRadius borderRadius) {
        MenuRenderUtil.drawRoundedTexture(this.getMatrices(), texture, x, y, width, height, borderRadius);
    }

    public void drawRoundedBorder(float x, float y, float width, float height, float thickness, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawRoundedBorder(this.getMatrices(), x, y, width, height, thickness, borderRadius, color);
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

    public void drawBatchItem(ItemStack stack, int var2, int var3) {
        this.drawBatchItem(mc.player, mc.world, stack, var2, var3, 0);
    }

    private void drawBatchItem(LivingEntity entity, World world, ItemStack stack, int var4, int var5, int seed) {
        this.drawBatchItem(entity, world, stack, var4, var5, seed, 0);
    }

    public void drawFadeoutText(MenuSizedFont menuSizedFont, String text, float x, float y, MenuColor color, float var6, float var7, float var8) {
        MenuTextDrawer.id_2322(menuSizedFont.getMenuFont(), text, menuSizedFont.getSize(), color.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F, true, var6, var7, var8);
    }

    public void drawFadeoutText(MenuSizedFont menuSizedFont, String text, float x, float y, MenuColor color, float var6, float var7) {
        MenuTextDrawer.id_2323(menuSizedFont.getMenuFont(), text, menuSizedFont.getSize(), color.toArgb(), this.getMatrices().peek().getPositionMatrix(), x, y, 0.0F, true, var6, var7);
    }

    public void drawLoadingRect(float x, float y, float var3, float h, float var5, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.addQuad(this.getMatrices(), x, y, var3, h, var5, borderRadius, color);
    }

    public void drawSquircle(float x, float y, float c, float d, float spread, MenuBorderRadius borderRadius, MenuColor color) {
        MenuRenderUtil.drawSoftRoundedRect(this.getMatrices(), x, y, c, d, spread, borderRadius, color);
    }

    public void drawRightText(MenuSizedFont menuSizedFont, String text, float var3, float y, MenuColor color) {
        this.drawText(menuSizedFont, text, var3 - menuSizedFont.getMenuFont().getWidth(text, menuSizedFont.getSize()), y, color);
    }

    public void drawCenteredText(MenuSizedFont menuSizedFont, String text, float var3, float y, MenuColor color) {
        this.drawText(menuSizedFont, text, var3 - menuSizedFont.getMenuFont().getWidth(text, menuSizedFont.getSize()) / 2.0F, y, color);
    }
}
