package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "CustomFog", category = ModuleCategory.RENDER, desc = "Customizes game fog distances and colors")
public class CustomFogModule extends ModuleBase {
    private final RangeSetting distance = new RangeSetting(this, "Distance")
        .computeRangeSetting(-10.0F)
        .max(500.0F)
        .step(1.0F)
        .defaultLower(10.0F)
        .defaultUpper(50.0F);
    private final BooleanSetting customColor = new BooleanSetting(this, "Custom Color").defaultValue(false);
    private final ColorSetting color = new ColorSetting(this, "Color", this::id_4309)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final SliderSetting blurStrength = new SliderSetting(this, "Blur Strength")
        .min(0.0F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting blurOffset = new SliderSetting(this, "Blur Offset")
        .min(-100.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(0.0F);
    private final BooleanSetting noSkyBlur = new BooleanSetting(this, "No Sky Blur").defaultValue(false);
    private static CustomFogModule instance;
    private static final int id_7438 = -1321751108;
    private static final int id_7439 = -308587178;

    public CustomFogModule() {
        instance = this;
        this.id_1612(false);
    }

    public static CustomFogModule getInstance() {
        return instance;
    }

    public boolean id_2784(Object object) {
        return this.isEnabled();
    }

    private boolean id_4309() {
        return !this.customColor.isEnabled();
    }

    public ClientColor getColor() {
        return this.color.getColor();
    }

    public SliderSetting getBlurOffset() {
        return this.blurOffset;
    }

    public boolean id_6101(Object object) {
        return this.isEnabled();
    }

    public BooleanSetting getNoSkyBlur() {
        return this.noSkyBlur;
    }

    public BooleanSetting getCustomColor() {
        return this.customColor;
    }

    public SliderSetting getBlurStrength() {
        return this.blurStrength;
    }

    public RangeSetting getDistance() {
        return this.distance;
    }
}
