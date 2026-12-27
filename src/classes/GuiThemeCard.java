package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class GuiThemeCard extends AbstractGuiElement {
    private final ColorTheme colorTheme;
    private final TimedAnimation timedAnimation = new TimedAnimation();
    private final TimedAnimation timedAnimation2 = new TimedAnimation();

    public GuiThemeCard(ColorTheme moondlcTheme2) {
        this.colorTheme = moondlcTheme2;
    }

    @Override
    public void addQuad(DrawContext context, int mouseX, int mouseY, float var4) {
        MatrixStack matrices = context.getMatrices();
        boolean hovered = this.isHovered(mouseX, mouseY);
        this.timedAnimation2.update();
        this.timedAnimation2.computeTimedAnimation(ThemeColorUtil.getMoondlcTheme2().getName().equals(this.colorTheme.getName()) ? 1.0 : 0.7, 200L, EasingFunction.SINE_OUT);
        this.timedAnimation.update();
        this.timedAnimation.computeTimedAnimation(hovered ? 1.0 : 0.0, 500L, EasingFunction.EXPO_OUT);
        int value = (int)(this.id_6330() * this.timedAnimation2.getValue() * 255.0);
        Color color = ColorUtil.createColor(this.colorTheme.getPrimaryColor(), value);
        Color color2 = ColorUtil.createColor(this.colorTheme.getSecondaryColor(), value);
        float radius = this.Cls_264() * 0.2F;
        float size = (float)(this.Cls_264() * 0.4F + this.timedAnimation.getValue());
        RenderHelpers.gradientOutlineRenderer.addQuad(matrices, this.id_6334(), this.id_2805(), this.id_6335(), this.Cls_264(), radius, color, color2, color, color2);
        Fonts.PRODUCT_SANS_BOLD
            .render(matrices, this.colorTheme.getName(), this.id_6334() + this.id_6335() / 2.0F, this.id_2805() + this.Cls_264() / 2.0F - size / 2.0F, size, ColorUtil.createColor(this.colorTheme.getTextColor(), value));
    }

    @Override
    public void id_2777(double var1, double var3, int var5) {
    }

    private boolean isHovered(float mouseX, float mouseY) {
        return MouseSensitivityUtil.isHovered(mouseX, mouseY, this.id_6334(), this.id_2805(), this.id_6335(), this.Cls_264());
    }

    @Override
    public void id_2778(double var1, double var3, int var5) {
    }

    @Override
    public void id_2779(int var1, int var2, int var3) {
    }

    public TimedAnimation getTimedAnimation2() {
        return this.timedAnimation2;
    }

    public ColorTheme getColorTheme() {
        return this.colorTheme;
    }

    @Override
    public void id_0508(double var1, double var3, double var5, double var7) {
    }

    public TimedAnimation getTimedAnimation() {
        return this.timedAnimation;
    }
}
