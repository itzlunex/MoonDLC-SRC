package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class GuiGradientColors {
    protected final GuiColor color;
    protected final GuiColor color2;
    protected final GuiColor color3;
    protected final GuiColor color4;

    protected GuiGradientColors(GuiColor color, GuiColor color2, GuiColor color3, GuiColor color4) {
        this.color = color;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
    }

    public GuiGradientColors getGuiGradientColors() {
        return this;
    }

    public GuiGradientColors createGuiGradientColors(float var1) {
        return new GuiGradientColors(this.color.multiplyAlpha(var1), this.color2.multiplyAlpha(var1), this.color3.multiplyAlpha(var1), this.color4.multiplyAlpha(var1));
    }

    public GuiColor getColor3() {
        return this.color3;
    }

    public GuiColor getColor4() {
        return this.color4;
    }

    public static GuiGradientColors createGuiGradientColors(GuiColor color, GuiColor color2, GuiColor color3, GuiColor color4) {
        return new GuiGradientColors(color, color2, color3, color4);
    }

    public GuiColor getColor2() {
        return this.color2;
    }

    public static GuiGradientColors createGuiGradientColors(List list) {
        return new GuiGradientColors((GuiColor)list.get(0), (GuiColor)list.get(1), (GuiColor)list.get(2), (GuiColor)list.get(3));
    }

    public GuiColor getColor() {
        return this.color;
    }
}
