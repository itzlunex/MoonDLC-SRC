package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class MenuRenderUtil implements ClientHolder, MenuWindowAccess {
    public static final float id_5674 = 0.5F;
    public static ShaderHandle rectangleShader;
    private static ShaderHandle squircleShader;
    private static ShaderHandle textureShader;
    private static ShaderHandle squircleTextureShader;
    private static ShaderHandle borderShader;
    private static ShaderHandle loadingShader;
    private static ShaderHandle liquidglassShader;
    private static ShaderHandle gradientRectangleShader;
    public static MenuBlurRenderer menuBlurRenderer;
    private static ScaledFramebuffer scaledFramebuffer;

    public static synchronized void id_7509() {
        if (rectangleShader == null || gradientRectangleShader == null) {
            rectangleShader = new ShaderHandle(Identifier.of("moondlc", "rectangle/data"), VertexFormats.POSITION_COLOR);
            squircleShader = new ShaderHandle(Identifier.of("moondlc", "squircle/data"), VertexFormats.POSITION_COLOR);
            squircleTextureShader = new ShaderHandle(Identifier.of("moondlc", "squircle_texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            textureShader = new ShaderHandle(Identifier.of("moondlc", "texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            borderShader = new ShaderHandle(Identifier.of("moondlc", "border/data"), VertexFormats.POSITION_COLOR);
            loadingShader = new ShaderHandle(Identifier.of("moondlc", "loading/data"), VertexFormats.POSITION_COLOR);
            liquidglassShader = new ShaderHandle(Identifier.of("moondlc", "rect/liquidglass"), VertexFormats.POSITION_TEXTURE_COLOR);
            gradientRectangleShader = new ShaderHandle(Identifier.of("moondlc", "gradient_rectangle/data"), VertexFormats.POSITION_COLOR);
            menuBlurRenderer = new MenuBlurRenderer();
            menuBlurRenderer.id_5511();
        }
    }

    public static void drawEntityHead(MatrixStack matrices, LivingEntity entity, float x, float y, float size, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawEntityHead(matrices, entity, x, y, size, toBorderRadius(borderRadius), toClientColor(color));
    }

    public static ShaderHandle getSquircleShader() {
        return squircleShader;
    }

    public static void drawPlayerHead(MatrixStack matrices, AbstractClientPlayerEntity player, float x, float y, float size, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawPlayerHead(matrices, player, x, y, size, toBorderRadius(borderRadius), toClientColor(color));
    }

    public static void drawRoundedBorder(MatrixStack matrices, float x, float y, float width, float height, float thickness, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawRoundedBorder(matrices, x, y, width, height, thickness, toBorderRadius(borderRadius), toClientColor(color));
    }

    private static GradientColors computeGradientColors(MenuGradientColors menuVerticalGradient) {
        return menuVerticalGradient == null ? null : GradientColors.createGradientColors(toClientColor(menuVerticalGradient.getColor()), toClientColor(menuVerticalGradient.getColor2()), toClientColor(menuVerticalGradient.getColor3()), toClientColor(menuVerticalGradient.getColor4()));
    }

    public static void drawLiquidGlass(
        MatrixStack matrices,
        float x,
        float y,
        float width,
        float height,
        MenuBorderRadius borderRadius,
        MenuColor color,
        float scale,
        float var8,
        MenuColor color2,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float spread,
        boolean var15
    ) {
        RenderUtil.drawLiquidGlass(matrices, x, y, width, height, toBorderRadius(borderRadius), toClientColor(color), scale, var8, toClientColor(color2), var10, var11, var12, var13, spread, var15);
    }

    private static BorderRadius toBorderRadius(MenuBorderRadius borderRadius) {
        return borderRadius == null ? null : new BorderRadius(borderRadius.topLeftRadius(), borderRadius.topRightRadius(), borderRadius.bottomRightRadius(), borderRadius.bottomLeftRadius());
    }

    public static void drawTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, MenuColor color) {
        RenderUtil.drawTexture(matrices, texture, x, y, width, height, toClientColor(color));
    }

    public static void drawSprite(MatrixStack matrices, MenuButtonSprite menuButtonSprite, float x, float y, float width, float height, MenuColor color) {
        RenderUtil.drawSprite(matrices, computeMenuSprite(menuButtonSprite), x, y, width, height, toClientColor(color));
    }

    public static void disableBlend() {
        GuiRenderUtil.disableBlend();
    }

    public static void drawShadow(MatrixStack matrices, float x, float y, float width, float height, float softness, float spread, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawShadow(matrices, x, y, width, height, softness, spread, toBorderRadius(borderRadius), toClientColor(color));
    }

    public static void id_0903(
        MatrixStack matrices,
        float x,
        float y,
        float width,
        float height,
        MenuBorderRadius borderRadius,
        MenuColor color,
        float scale,
        int var8,
        MenuColor color2,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float spread,
        boolean var15
    ) {
        RenderUtil.drawLiquidGlass(matrices, x, y, width, height, toBorderRadius(borderRadius), toClientColor(color), scale, var8, toClientColor(color2), var10, var11, var12, var13, spread, var15);
    }

    public static void drawBlurredRect(MatrixStack matrices, float x, float y, float width, float height, float blurRadius, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawBlurredRect(matrices, x, y, width, height, blurRadius, toBorderRadius(borderRadius), toClientColor(color));
    }

    private static ClientColor toClientColor(MenuColor color) {
        return color == null ? null : ClientColor.fromArgb(color.toArgb());
    }

    public static void enableBlend() {
        GuiRenderUtil.enableBlend();
    }

    public static void drawRoundedTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawRoundedTexture(matrices, texture, x, y, width, height, toBorderRadius(borderRadius), toClientColor(color));
    }

    public static void drawRoundedTexture(MatrixStack matrices, Identifier texture, float x, float y, float width, float height, MenuBorderRadius borderRadius) {
        RenderUtil.drawRoundedTexture(matrices, texture, x, y, width, height, toBorderRadius(borderRadius));
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawRoundedRect(matrices, x, y, width, height, toBorderRadius(borderRadius), toClientColor(color));
    }

    private static MenuSprite computeMenuSprite(MenuButtonSprite menuButtonSprite) {
        return menuButtonSprite == null ? null : MenuSprite.valueOf(menuButtonSprite.name());
    }

    public static void drawGradientRoundedRect(MatrixStack matrices, float x, float y, float width, float height, MenuBorderRadius borderRadius, MenuGradientColors menuVerticalGradient) {
        RenderUtil.drawGradientRoundedRect(matrices, x, y, width, height, toBorderRadius(borderRadius), computeGradientColors(menuVerticalGradient));
    }

    public static void drawTexture(
        MatrixStack matrices, Identifier texture, float x, float y, float width, float height, float u, float u2, float v, float v2, MenuColor color
    ) {
        RenderUtil.drawTexture(matrices, texture, x, y, width, height, u, u2, v, v2, toClientColor(color));
    }

    public static void drawRect(MatrixStack matrices, float x, float y, float width, float height, MenuColor color) {
        RenderUtil.drawRect(matrices, x, y, width, height, toClientColor(color));
    }

    public static void drawBezierCurve(MatrixStack matrices, Vec2f start, Vec2f control, Vec2f control2, Vec2f end, MenuColor color, int segments) {
        RenderUtil.drawBezierCurve(matrices, start, control, control2, end, toClientColor(color), segments);
    }

    public static void drawSoftRoundedRect(MatrixStack matrices, float x, float y, float c, float d, float spread, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.drawSoftRoundedRect(matrices, x, y, c, d, spread, toBorderRadius(borderRadius), toClientColor(color));
    }

    public static void render(MatrixStack matrices, float x, float y, float w, float h, float var5, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.render(matrices, x, y, w, h, var5, toBorderRadius(borderRadius), toClientColor(color));
    }

    public static void drawLine(MatrixStack matrices, Vec2f start, Vec2f end, MenuColor color) {
        RenderUtil.drawLine(matrices, start, end, toClientColor(color));
    }

    public static void addQuad(MatrixStack matrices, float x, float y, float var3, float h, float var5, MenuBorderRadius borderRadius, MenuColor color) {
        RenderUtil.addQuad(matrices, x, y, var3, h, var5, toBorderRadius(borderRadius), toClientColor(color));
    }
}
