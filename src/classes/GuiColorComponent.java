package us.m0vy.moondlc.m0vyguard;

public final class GuiColorComponent extends GuiColorBase {
    private final ColorSetting colorSetting;

    public GuiColorComponent(ColorSetting colorSetting, VisibilityCondition visible) {
        super(colorSetting.getName(), computeColor(colorSetting));
        this.colorSetting = colorSetting;
        this.setSupplier(visible::visible);
    }

    @Override
    public void updateDefaultColor(int rgb) {
        if (this.colorSetting != null) {
            this.colorSetting.setColor(new ClientColor(
                    rgb >> 16 & 255,
                    rgb >> 8 & 255,
                    rgb & 255,
                    rgb >> 24 & 255
                ));
        }

        super.updateDefaultColor(rgb);
    }

    public void setDefaultColor() {
        super.setDefaultColor(computeColor(this.colorSetting));
    }

    @Override
    public void setDefaultColor(GuiColor defaultColor) {
        if (this.colorSetting != null) {
            if (defaultColor != null) {
                this.colorSetting.setColor(new ClientColor(defaultColor.getRed(), defaultColor.getGreen(), defaultColor.getBlue(), defaultColor.getAlpha()));
            }
        }

        super.setDefaultColor(defaultColor);
    }

    private static GuiColor computeColor(ColorSetting colorSetting) {
        ClientColor color = colorSetting.getColor();
        return new GuiColor(color == null ? -1 : color.toArgb());
    }
}
