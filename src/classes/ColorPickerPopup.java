package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screen.Screen;
import us.movy.moondlc.Moondlc;

public class ColorPickerPopup extends UiBounds implements ScreenSizeAccess, WindowAccess {
    private final Animation animation = new Animation(300L, 0.0F, Easing.OVERSHOOT_SOFT);
    private final Animation animation2 = new Animation(300L, 0.0F, Easing.EASE_IN_OUT);
    protected final Animation animation3 = new Animation(300L, 0.0F, Easing.EASE_IN_OUT);
    private final Animation animation4 = new Animation(300L, 0.0F, Easing.OVERSHOOT_SOFT);
    private final AnimatedColor animatedColor = new AnimatedColor(300L);
    private final AnimatedColor animatedColor2 = new AnimatedColor(200L);
    private final String text;
    private boolean forward2;
    private float id_2335;
    private boolean forward3;
    private boolean forward;
    private float id_2338;
    private float id_2339;
    private boolean id_2340;
    private boolean id_2341;
    private boolean id_2342;
    private final boolean id_2343;
    private final Animation animation5 = new Animation(500L, Easing.OVERSHOOT_FAST);
    private final Animation animation6 = new Animation(500L, Easing.OVERSHOOT_FAST);
    private final Animation animation7 = new Animation(500L, Easing.OVERSHOOT_FAST);
    private final Animation animation8 = new Animation(500L, Easing.OVERSHOOT_FAST);
    private float progress;
    private float saturation;
    private float brightness;
    private float opacity;
    public static final List<ColorPresetSwatch> COLOR_PRESET_SWATCHES = new ArrayList<>();

    public ColorPickerPopup(float x, float y, float var3, boolean var4, ClientColor primaryAccentColor, String text) {
        super(x, y, 143.0F, var4 ? 160.0F : 136.0F);
        this.id_2335 = var3;
        this.id_2343 = var4;
        this.forward2 = true;
        this.animatedColor2.id_2352(primaryAccentColor);
        this.text = text;
        this.setColor(primaryAccentColor);
    }

    public void setColor(ClientColor c) {
        this.progress = c.getHue();
        this.saturation = c.getSaturation();
        this.brightness = c.getBrightness();
        this.opacity = c.getAlpha() / 255.0F;
        this.animatedColor2.animateTo(c);
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
        boolean var6 = COLOR_PRESET_SWATCHES.size() < 10;
        float var7 = 0.0F;
        float var8 = 0.0F;

        for (ColorPresetSwatch colorPresetSwatch : COLOR_PRESET_SWATCHES) {
            if (MouseHoverUtil.isHovered(this.x + 45.0F + var7, this.y + this.height - 36.0F + var8, 11.0, 11.0, mouseX, mouseY)) {
                if (button.getButtonIndex() != 0) {
                    colorPresetSwatch.forward = false;
                    Moondlc.getInstance().getFileManager().save("client");
                } else {
                    this.setColor(colorPresetSwatch.c);
                }

                return;
            }

            if (colorPresetSwatch.c.getHue() == this.progress && colorPresetSwatch.c.getBrightness() == this.brightness && colorPresetSwatch.c.getSaturation() == this.saturation) {
                var6 = false;
            }

            var7 += 20.0F;
            if (45.0F + var7 > this.width) {
                var7 = 0.0F;
                var8 += 18.0F;
            }
        }

        if (MouseHoverUtil.isHovered(this.x + 45.0F + var7, this.y + this.height - 36.0F + var8, 11.0, 11.0, mouseX, mouseY) && var6) {
            COLOR_PRESET_SWATCHES.add(new ColorPresetSwatch(this.getColor()));
            Moondlc.getInstance().getFileManager().save("client");
        } else if (button.getButtonIndex() != 0) {
            this.forward = false;
        } else {
            if (this.forward) {
                ClientColor c = ClientColor.create((float)(mouseX * SCREEN_SIZE.getScaleFactor()), (float)(mc.getWindow().getScaledHeight() - mouseY * SCREEN_SIZE.getScaleFactor()));
                this.setColor(c);
                this.forward = false;
            }

            if (MouseHoverUtil.isHovered(this.x + 7.0F, this.y + 6.0F, 8.0, 8.0, mouseX, mouseY)) {
                this.forward = true;
            } else if (MouseHoverUtil.isHovered(this.x + this.width - 15.0F, this.y + 5.0F, 10.0, 10.0, mouseX, mouseY)) {
                this.forward2 = false;
                this.id_2335 = 2.0F;
            } else if (MouseHoverUtil.isHovered(this.x + this.width - 18.0F, this.y + 20.0F, 12.0, 70.0, mouseX, mouseY)) {
                this.id_2340 = true;
            } else if (MouseHoverUtil.isHovered(this.x + 6.0F, this.y + 20.0F, 114.0, 70.0, mouseX, mouseY)) {
                this.id_2341 = true;
            } else if (MouseHoverUtil.isHovered(this.x + 6.0F, this.y + 102.0F, 100.0, 12.0, mouseX, mouseY)) {
                this.id_2342 = true;
            } else if (this.isHovered(mouseX, mouseY)) {
                this.forward3 = true;
                this.id_2338 = (float)(mouseX - this.x);
                this.id_2339 = (float)(mouseY - this.y);
            }
        }
    }

    @Override
    protected void draw(UiDrawContext context) {
        if (this.id_2340) {
            this.progress = MouseHoverUtil.getSliderValue(0.0F, 1.0F, this.y + 22.0F, 66.0F, context.getMouseY());
        }

        if (this.id_2341) {
            this.saturation = 1.0F - MouseHoverUtil.getSliderValue(0.0F, 1.0F, this.x + 6.0F, 114.0F, context.getMouseX());
            this.brightness = 1.0F - MouseHoverUtil.getSliderValue(0.0F, 1.0F, this.y + 20.0F, 70.0F, context.getMouseY());
        }

        if (this.id_2342) {
            this.opacity = MouseHoverUtil.getSliderValue(0.0F, 1.0F, this.x + 7.0F, 88.0F, context.getMouseX());
        }

        if (this.forward3) {
            this.x = context.getMouseX() - this.id_2338;
            this.y = context.getMouseY() - this.id_2339;
        }

        COLOR_PRESET_SWATCHES.removeIf(ColorPickerPopup::id_2362);
        this.animation4.setEasing(this.forward ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation4.animate(this.forward);
        this.animation.setEasing(this.forward2 ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation.animate(this.forward2);
        this.animation2.animate(this.animation.getValue() >= 0.6F);
        this.animation3.animate(this.forward3);
        this.animation5.animateTo(this.progress);
        this.animation6.animateTo(1.0F - this.saturation);
        this.animation7.animateTo(1.0F - this.brightness);
        this.animation8.animateTo(this.opacity);
        this.animatedColor.animateTo(ClientColor.create(this.progress, 1.0F, 1.0F));
        boolean var2 = Moondlc.getInstance().getThemeManager().getTheme() == ClientTheme.id_0523;
        ClientColor color3 = ThemeColorSetting.getBackgroundColor().withAlpha(255.0F * (var2 ? 0.9F - 0.6F * GlassSettings.getGlassFactor() : 0.7F));
        ClientColor color = ClientColor.create(this.progress, this.saturation, this.brightness);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.min(1.0F, this.animation.getValue()));
        WorldRenderUtil.pushScaled(context.getContext(), this.x + this.width / this.id_2335, this.y + this.height / this.id_2335, 0.5F + this.animation.getValue() * 0.5F);
        ScissorStack.push(context.getContext(), this.x + 1.0F, this.y + 1.0F, this.width - 2.0F, this.height - 2.0F);
        context.drawShadow(
            this.x - 5.0F, this.y - 5.0F, this.width + 10.0F, this.height + 10.0F, 15.0F, BorderRadius.all(6.0F), ClientColor.COLOR.withAlpha(255.0F * (0.1F + 0.15F * this.animation3.getValue()))
        );
        ScissorStack.pop();
        if (GlassSettings.isGlassDisabled()) {
            context.drawBlurredRect(this.x, this.y, this.width, this.height, 45.0F, 7.0F, BorderRadius.all(6.0F), ClientColor.BLACK.withAlpha(255.0F * this.animation.getValue() * GlassSettings.getFlatFactor()));
        }

        if (GlassSettings.isGlassEnabled()) {
            context.drawLiquidGlass(
                this.x, this.y, this.width, this.height, 7.0F, 0.05F - 0.03F * this.animation3.getValue(), BorderRadius.all(6.0F), ClientColor.BLACK.withAlpha(255.0F * this.animation.getValue() * GlassSettings.getGlassFactor())
            );
        }

        context.drawSquircle(this.x, this.y, this.width, this.height, 7.0F, BorderRadius.all(6.0F), color3);
        ScissorStack.push(context.getContext(), this.x, this.y, this.width, this.height);
        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(7.0F), this.text, this.x + this.width / 2.0F, this.y + 7.0F, ThemeColorSetting.computeColor());
        context.drawTexture(Moondlc.id("icons/colorpicker/pipette.png"), this.x + 7.0F, this.y + 6.0F, 8.0F, 8.0F);
        if (MouseHoverUtil.isMouseOver(this.x + 7.0F, this.y + 6.0F, 8.0, 8.0, context.getMouseX(), context.getMouseY())) {
            CursorManager.setCursor(CursorType.HAND);
        }

        context.drawRoundedRect(this.x + this.width - 15.0F, this.y + 5.0F, 10.0F, 10.0F, BorderRadius.all(5.0F), ThemeColorSetting.getAdditionalColor());
        context.drawTexture(Moondlc.id("icons/colorpicker/xmark.png"), this.x + this.width - 15.0F, this.y + 5.0F, 10.0F, 10.0F);
        if (MouseHoverUtil.isMouseOver(this.x + this.width - 15.0F, this.y + 5.0F, 10.0, 10.0, context.getMouseX(), context.getMouseY())) {
            CursorManager.setCursor(CursorType.HAND);
        }

        context.drawRoundedTexture(Moondlc.id("textures/hue.png"), this.x + this.width - 18.0F, this.y + 20.0F, 12.0F, 70.0F, BorderRadius.all(4.0F));
        context.drawRoundedRect(this.x + this.width - 16.0F, this.y + 22.0F + 64.0F * this.animation5.getValue(), 8.0F, 2.0F, BorderRadius.all(0.2F), ThemeColorSetting.textColor);
        if (MouseHoverUtil.isHovered(this.x + this.width - 18.0F, this.y + 20.0F, 12.0, 70.0, context) || this.id_2340) {
            CursorManager.setCursor(CursorType.RESIZE_VERTICAL);
        }

        context.drawRoundedRect(this.x + 6.0F, this.y + 20.0F, 114.0F, 70.0F, BorderRadius.all(4.0F), GradientColors.createGradientColors(this.animatedColor.createColor(), ThemeColorSetting.backgroundColor, ThemeColorSetting.textColor, ThemeColorSetting.backgroundColor));
        context.drawRoundedRect(
            this.x + 6.0F + 114.0F * this.animation6.getValue() - 3.5F, this.y + 20.0F + 70.0F * this.animation7.getValue() - 3.5F, 7.0F, 7.0F, BorderRadius.all(2.5F), ThemeColorSetting.textColor
        );
        context.drawRoundedRect(this.x + 7.0F + 114.0F * this.animation6.getValue() - 3.5F, this.y + 21.0F + 70.0F * this.animation7.getValue() - 3.5F, 5.0F, 5.0F, BorderRadius.all(1.5F), color);
        if (MouseHoverUtil.isHovered(this.x + 6.0F, this.y + 20.0F, 114.0, 70.0, context) || this.id_2341) {
            CursorManager.setCursor(CursorType.CROSSHAIR);
        }

        if (this.id_2343) {
            context.drawText(MsdfFonts.SEMIBOLD.withSize(5.0F), Localization.translate("colorpicker.opacity").toUpperCase(), this.x + 6.0F, this.y + 95.0F, ThemeColorSetting.computeColor().withAlpha(191.25F));
            context.drawRoundedTexture(Moondlc.id("textures/empty.png"), this.x + 6.0F, this.y + 102.0F, 100.0F, 12.0F, BorderRadius.all(5.0F));
            context.drawRoundedRect(this.x + 6.0F - 0.5F, this.y + 102.0F - 0.5F, 101.0F, 13.0F, BorderRadius.all(5.0F), new HorizontalGradientColors(color.withAlpha(0.0F), color));
            context.drawRoundedRect(this.x + this.width - 32.0F, this.y + 102.0F, 26.0F, 12.0F, BorderRadius.all(2.0F), ThemeColorSetting.getAdditionalColor().withAlpha(255.0F));
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.0F), (int)(this.opacity * 100.0F) + "%", this.x + this.width - 32.0F + 13.0F, this.y + 106.0F, ThemeColorSetting.computeColor());
            context.drawRoundedBorder(this.x + 7.0F + 88.0F * this.animation8.getValue(), this.y + 103.0F, 10.0F, 10.0F, 0.5F, BorderRadius.all(4.0F), ThemeColorSetting.textColor);
            context.drawRoundedRect(this.x + 8.0F + 88.0F * this.animation8.getValue(), this.y + 104.0F, 8.0F, 8.0F, BorderRadius.all(3.0F), this.getColor());
            if (MouseHoverUtil.isHovered(this.x + 6.0F, this.y + 102.0F, 100.0, 12.0, context) || this.id_2342) {
                CursorManager.setCursor(CursorType.RESIZE_HORIZONTAL);
            }
        }

        context.drawRoundedRect(this.x + 6.0F, this.y + this.height - 36.0F, 29.0F, 29.0F, BorderRadius.all(5.0F), this.getColor());
        float var5 = 0.0F;
        float var6 = 0.0F;

        for (ColorPresetSwatch colorPresetSwatch : COLOR_PRESET_SWATCHES) {
            colorPresetSwatch.animation.animate(colorPresetSwatch.forward);
            colorPresetSwatch.animation2.animate(colorPresetSwatch.c.getHue() == this.progress && colorPresetSwatch.c.getBrightness() == this.brightness && colorPresetSwatch.c.getSaturation() == this.saturation);
            if (colorPresetSwatch.animation2.getValue() > 0.0F) {
                float animation2 = colorPresetSwatch.animation2.getValue();
                context.drawRoundedRect(
                    this.x + 45.0F + var5, this.y + this.height - 36.0F + var6, 11.0F, 11.0F, BorderRadius.all(4.5F), colorPresetSwatch.c.withAlpha(255.0F * colorPresetSwatch.animation.getValue())
                );
                context.drawRoundedBorder(
                    this.x + 45.0F + var5 - 1.0F + 2.0F * animation2,
                    this.y + this.height - 36.0F + var6 - 1.0F + 2.0F * animation2,
                    13.0F - 4.0F * animation2,
                    13.0F - 4.0F * animation2,
                    0.5F,
                    BorderRadius.all(6.5F - 2.0F * animation2),
                    ThemeColorSetting.textColor.withAlpha(255.0F * colorPresetSwatch.animation.getValue() * colorPresetSwatch.animation2.getValue())
                );
            } else {
                context.drawRoundedRect(
                    this.x + 45.0F + var5, this.y + this.height - 36.0F + var6, 11.0F, 11.0F, BorderRadius.all(4.5F), colorPresetSwatch.c.withAlpha(255.0F * colorPresetSwatch.animation.getValue())
                );
            }

            if (MouseHoverUtil.isHovered(this.x + 45.0F + var5, this.y + this.height - 36.0F + var6, 11.0, 11.0, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }

            var5 += 20.0F * colorPresetSwatch.animation.getValue();
            if (45.0F + var5 > this.width) {
                var5 = 0.0F;
                var6 += 18.0F * colorPresetSwatch.animation.getValue();
            }
        }

        if (COLOR_PRESET_SWATCHES.size() < 10) {
            context.drawRoundedRect(this.x + 45.0F + var5, this.y + this.height - 36.0F + var6, 11.0F, 11.0F, BorderRadius.all(4.5F), ThemeColorSetting.getAdditionalColor());
            context.drawTexture(Moondlc.id("icons/colorpicker/plus.png"), this.x + 45.0F + var5, this.y + this.height - 36.0F + var6, 11.0F, 11.0F);
            if (MouseHoverUtil.isHovered(this.x + 45.0F + var5, this.y + this.height - 36.0F + var6, 11.0, 11.0, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }
        }

        ScissorStack.pop();
        WorldRenderUtil.pop(context.getContext());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        if (this.animation4.getValue() > 0.0F) {
            Bounds colorpickerClickToSampleBounds = new Bounds(context.getMouseX(), context.getMouseY() + 10, 45.0F + MsdfFonts.REGULAR.withSize(6.0F).getWidth(Localization.translate("colorpicker.click_to_sample")), 30.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.min(1.0F, this.animation4.getValue()));
            WorldRenderUtil.pushScaled(context.getContext(), colorpickerClickToSampleBounds.getX() + colorpickerClickToSampleBounds.getWidth() / 2.0F, colorpickerClickToSampleBounds.getY() + colorpickerClickToSampleBounds.getHeight() / 2.0F, 0.5F + this.animation4.getValue() * 0.5F);
            context.drawBlurredRect(colorpickerClickToSampleBounds.getX(), colorpickerClickToSampleBounds.getY(), colorpickerClickToSampleBounds.getWidth(), colorpickerClickToSampleBounds.getHeight(), 45.0F, 7.0F, BorderRadius.all(6.0F), ClientColor.BLACK.withAlpha(255.0F * this.animation4.getValue()));
            context.drawSquircle(colorpickerClickToSampleBounds.getX(), colorpickerClickToSampleBounds.getY(), colorpickerClickToSampleBounds.getWidth(), colorpickerClickToSampleBounds.getHeight(), 7.0F, BorderRadius.all(6.0F), ThemeColorSetting.getBackgroundColor().withAlpha(255.0F * (var2 ? 0.8F : 0.7F)));
            ClientColor color2 = ClientColor.create((float)(context.getMouseX() * SCREEN_SIZE.getScaleFactor()), (float)(mc.getWindow().getScaledHeight() - context.getMouseY() * SCREEN_SIZE.getScaleFactor()));
            context.drawRoundedRect(colorpickerClickToSampleBounds.getX() + 5.0F, colorpickerClickToSampleBounds.getY() + 5.0F, colorpickerClickToSampleBounds.getHeight() - 10.0F, colorpickerClickToSampleBounds.getHeight() - 10.0F, BorderRadius.all(5.0F), color2);
            context.drawTexture(Moondlc.id("icons/colorpicker/click.png"), colorpickerClickToSampleBounds.getX() + colorpickerClickToSampleBounds.getHeight(), colorpickerClickToSampleBounds.getY() + 16.0F, 6.0F, 6.0F);
            context.drawText(
                MsdfFonts.REGULAR.withSize(6.0F),
                String.format("RGB %s %s %s", (int)color2.getRed(), (int)color2.getGreen(), (int)color2.getBlue()),
                colorpickerClickToSampleBounds.getX() + colorpickerClickToSampleBounds.getHeight(),
                colorpickerClickToSampleBounds.getY() + 8.0F,
                ThemeColorSetting.computeColor()
            );
            context.drawText(MsdfFonts.REGULAR.withSize(6.0F), Localization.translate("colorpicker.click_to_sample"), colorpickerClickToSampleBounds.getX() + colorpickerClickToSampleBounds.getHeight() + 8.0F, colorpickerClickToSampleBounds.getY() + 17.0F, ThemeColorSetting.computeColor().withAlpha(200.0F));
            WorldRenderUtil.pop(context.getContext());
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public boolean isForward3() {
        return this.forward3;
    }

    public ClientColor getColor() {
        this.animatedColor2.animateTo(ClientColor.create(this.progress, this.saturation, this.brightness).withAlpha(this.id_2343 ? 255.0F * this.opacity : 255.0F));
        return this.animatedColor2.createColor();
    }

    public String getText() {
        return this.text;
    }

    public void setForward2(boolean forward) {
        this.forward2 = forward;
    }

    public boolean isForward() {
        return this.forward;
    }

    public boolean isForward2() {
        return this.forward2;
    }

    @Override
    public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
        if (Screen.isCopy(keyCode)) {
            mc.keyboard.setClipboard(this.getColor().toHex());
        } else if (Screen.isPaste(keyCode)) {
            String hex = mc.keyboard.getClipboard();

            try {
                this.setColor(ClientColor.fromHex(hex));
            } catch (Exception exception) {
            }
        }

        super.onKeyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
        this.forward3 = false;
        this.id_2341 = false;
        this.id_2340 = false;
        this.id_2342 = false;
    }

    public Animation getAnimation() {
        return this.animation;
    }

    private static boolean id_2362(ColorPresetSwatch colorPresetSwatch) {
        return colorPresetSwatch.animation.getValue() == 0.0F && !colorPresetSwatch.forward;
    }

    public static void id_2388(List list) {
        COLOR_PRESET_SWATCHES.clear();
        COLOR_PRESET_SWATCHES.addAll(list);
    }
}
