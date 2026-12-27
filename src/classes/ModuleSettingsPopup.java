package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.util.math.RotationAxis;

public class ModuleSettingsPopup extends UiBounds {
    private static ClientColor color = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color2 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color3 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color4 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color5 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color6 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color7 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color8 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color9 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color10 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color11 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private final ModuleCard moduleCard;
    private final Animation animation;
    private final Animation animation2;
    private final Animation animation3;
    private boolean id_3547 = true;
    private boolean id_3548 = false;
    private boolean id_3549 = false;
    private boolean id_3550 = false;
    private boolean id_3551;
    private float id_2365;
    private float id_3552;

    public ModuleSettingsPopup(ModuleCard moduleCard, float x, float y) {
        this.moduleCard = moduleCard;
        this.x = x;
        this.y = y;
        this.width = 168.0F;
        this.height = 94.0F;
        this.animation = new Animation(260L, 0.0F, Easing.QUART_OUT);
        this.animation2 = new Animation(280L, 0.0F, Easing.QUART_OUT);
        this.animation3 = new Animation(220L, moduleCard.getModule().isEnabled() ? 1.0F : 0.0F, Easing.QUART_OUT);
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
        float y = this.y + 9.0F;
        if (MouseHoverUtil.isHovered(this.x + 168.0F - 19.0, y, 7.0, 7.0, mouseX, mouseY)) {
            this.id_3548 = !this.id_3548;
        } else if (MouseHoverUtil.isHovered(this.x + 168.0F - 9.5, y, 7.0, 7.0, mouseX, mouseY)) {
            this.id_3547 = false;
        } else {
            float x = this.x + 168.0F - 44.0F;
            float y2 = this.y + 7.0F;
            if (MouseHoverUtil.isHovered(x, y2, 20.0, 11.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                this.moduleCard.getModule().toggle();
            } else {
                if (!this.id_3548) {
                    float var9 = this.y + 25.0F + 4.0F;
                    if (MouseHoverUtil.isHovered(this.x + 168.0F - 46.0, var9 + 1.0, 36.0, 13.0, mouseX, mouseY)) {
                        this.id_3549 = true;
                        return;
                    }

                    float var10 = var9 + 18.0F;
                    if (MouseHoverUtil.isHovered(this.x + 168.0F - 84.0, var10 + 3.0, 36.0, 13.0, mouseX, mouseY)) {
                        this.id_3550 = true;
                        return;
                    }

                    if (MouseHoverUtil.isHovered(this.x + 168.0F - 45.0, var10 + 3.0, 36.0, 13.0, mouseX, mouseY)) {
                        this.id_3550 = false;
                        return;
                    }
                }

                if (MouseHoverUtil.isHovered(this.x, this.y, 168.0, 25.0, mouseX, mouseY)) {
                    this.id_3551 = true;
                    this.id_2365 = (float)(mouseX - this.x);
                    this.id_3552 = (float)(mouseY - this.y);
                }

                super.onMouseClicked(mouseX, mouseY, button);
            }
        }
    }

    @Override
    protected void draw(UiDrawContext context) {
        boolean var2 = ClickGuiScreen.getCurrentScreen() != null;
        ThemeSettings themeSettings = ThemeSettings.getInstance();
        this.animation.setDuration((long)themeSettings.getAnimationSpeedMs());
        this.animation.animate(this.id_3547 && var2);
        this.animation2.animateTo(this.id_3548 ? 1.0F : 0.0F);
        this.animation3.animate(this.moduleCard.getModule().isEnabled());
        if (this.id_3551) {
            this.x = context.getMouseX() - this.id_2365;
            this.y = context.getMouseY() - this.id_3552;
        }

        float factor = Math.min(1.0F, this.animation.getValue());
        if (!(factor <= 0.01F)) {
            float height = MathUtil.lerp(94.0, 25.0, this.animation2.getValue());
            this.height = height;
            float x = this.x;
            float y = this.y;
            context.pushMatrix();
            float scale = 0.85F + 0.15F * factor;
            if (themeSettings.getMenuAnimationType() == MenuAnimationType.MultiTaskModule) {
                float deg = (1.0F - factor) * -18.0F;
                float deg2 = (1.0F - factor) * 10.0F;
                context.getMatrices().translate(x + 84.0F, y + height / 2.0F, 0.0F);
                context.getMatrices().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
                context.getMatrices().multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg2));
                context.getMatrices().scale(scale, scale, 1.0F);
                context.getMatrices().translate(-(x + 84.0F), -(y + height / 2.0F), 0.0F);
            } else {
                WorldRenderUtil.pushScaled(context.getMatrices(), x + 84.0F, y + height / 2.0F, scale);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color6 = darkMode ? new ClientColor(20.0F, 20.0F, 24.0F, 245.0F) : color;
            ClientColor color = darkMode ? ThemeColorSetting.textColor : color3;
            ClientColor color3 = darkMode ? new ClientColor(175.0F, 175.0F, 185.0F, 255.0F) : color4;
            ClientColor color4 = darkMode ? new ClientColor(38.0F, 38.0F, 44.0F, 255.0F) : color2;
            ClientColor color2 = darkMode ? new ClientColor(28.0F, 28.0F, 34.0F, 255.0F) : color11;
            ClientColor color11 = darkMode ? new ClientColor(32.0F, 32.0F, 32.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
            context.drawShadow(x, y, 168.0F, height, 16.0F, BorderRadius.all(6.0F), ThemeColorSetting.backgroundColor.multiplyAlpha((darkMode ? 0.35F : 0.16F) * factor));
            context.drawRoundedRect(x, y, 168.0F, height, BorderRadius.all(6.0F), color6.multiplyAlpha(factor));
            if (!darkMode) {
                context.drawRoundedBorder(x, y, 168.0F, height, 0.18F, BorderRadius.all(6.0F), color4.multiplyAlpha(factor));
            }

            context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), this.moduleCard.getModule().getName(), x + 10.0F, y + 8.5F + 1.0F, color.multiplyAlpha(factor));
            float progress = this.animation3.getValue();
            float x4 = x + 168.0F - 44.0F;
            float y3 = y + 7.0F;
            ClientColor other = ThemeSettings.getInstance().computeColor(x);
            ClientColor color12 = darkMode ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : color5;
            context.drawRoundedRect(x4, y3, 20.0F, 11.0F, BorderRadius.all(5.5F), color12.interpolate(other, progress).multiplyAlpha(factor));
            float x5 = x4 + 1.0F + 9.0F * progress;
            ClientColor color5 = darkMode ? (progress > 0.5F ? ThemeColorSetting.textColor : new ClientColor(12.0F, 12.0F, 12.0F, 255.0F)) : ThemeColorSetting.textColor;
            context.drawRoundedRect(x5, y3 + 1.0F, 9.0F, 9.0F, BorderRadius.all(4.5F), color5.multiplyAlpha(factor));
            float x2 = x + 168.0F - 19.0F;
            float x3 = x + 168.0F - 9.5F;
            float y2 = y + 9.0F;
            context.drawRoundedRect(x2, y2, 7.0F, 7.0F, BorderRadius.all(3.5F), color7.multiplyAlpha(factor));
            context.drawRoundedRect(x3, y2, 7.0F, 7.0F, BorderRadius.all(3.5F), color8.multiplyAlpha(factor));
            if (MouseHoverUtil.isHovered(x2, y2, 7.0, 7.0, context) || MouseHoverUtil.isHovered(x3, y2, 7.0, 7.0, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }

            if (height > 27.0F) {
                ScissorStack.push(context.getMatrices(), x, y + 25.0F, 168.0F, height - 25.0F);
                context.drawRect(x, y + 25.0F, 168.0F, 0.5F, color4.multiplyAlpha(factor));
                int key = this.moduleCard.getModule().getKey();
                String text = this.id_3549 ? "Press key..." : (key == -1 ? "n/a" : KeyUtil.computeKey(key));
                float var28 = y + 25.0F + 4.0F;
                context.drawText(MsdfFonts.REGULAR.withSize(7.0F), "Keybind", x + 10.0F, var28 + 3.0F, color3.multiplyAlpha(factor));
                context.drawRoundedRect(x + 168.0F - 46.0F, var28 + 1.0F, 36.0F, 13.0F, BorderRadius.all(4.0F), color9.multiplyAlpha(factor));
                context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), text, x + 168.0F - 28.0F, var28 + 3.5F, ThemeColorSetting.textColor.multiplyAlpha(factor));
                float y4 = var28 + 18.0F;
                context.drawRect(x, y4, 168.0F, 0.5F, color4.multiplyAlpha(factor));
                context.drawText(MsdfFonts.REGULAR.withSize(7.0F), "Mode", x + 10.0F, y4 + 6.0F, color3.multiplyAlpha(factor));
                boolean hovered = MouseHoverUtil.isHovered(x + 168.0F - 84.0, y4 + 3.0, 36.0, 13.0, context);
                context.drawRoundedRect(x + 168.0F - 84.0F, y4 + 3.0F, 36.0F, 13.0F, BorderRadius.all(4.0F), (this.id_3550 ? color10 : (hovered ? color11 : color2)).multiplyAlpha(factor));
                context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), "Hold", x + 168.0F - 66.0F, y4 + 5.5F, (this.id_3550 ? ThemeColorSetting.textColor : color).multiplyAlpha(factor));
                boolean hovered2 = MouseHoverUtil.isHovered(x + 168.0F - 45.0, y4 + 3.0, 36.0, 13.0, context);
                context.drawRoundedRect(x + 168.0F - 45.0F, y4 + 3.0F, 36.0F, 13.0F, BorderRadius.all(4.0F), (!this.id_3550 ? color10 : (hovered2 ? color11 : color2)).multiplyAlpha(factor));
                context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), "Toggle", x + 168.0F - 27.0F, y4 + 5.5F, (!this.id_3550 ? ThemeColorSetting.textColor : color).multiplyAlpha(factor));
                float y5 = y4 + 20.0F;
                context.drawRect(x, y5, 168.0F, 0.5F, color4.multiplyAlpha(factor));
                context.drawText(MsdfFonts.REGULAR.withSize(5.5F), "Middle-click → toggle floatie", x + 10.0F, y5 + 5.0F, color3.multiplyAlpha(factor));
                ScissorStack.pop();
            }

            context.popMatrix();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public Animation getAnimation() {
        return this.animation;
    }

    public boolean id_2205() {
        return this.id_3547;
    }

    public void id_3559(boolean var1) {
        this.id_3547 = var1;
    }

    @Override
    public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.id_3549) {
            this.moduleCard.getModule().setKey(keyCode != 256 && keyCode != 261 ? keyCode : -1);
            this.id_3549 = false;
        }

        super.onKeyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
        this.id_3551 = false;
        super.onMouseReleased(mouseX, mouseY, button);
    }

    public ModuleCard getModuleCard() {
        return this.moduleCard;
    }
}
