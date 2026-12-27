package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Motion Blur", category = ModuleCategory.MISC, desc = "Smooth natural depth-reprojected motion blur")
public class MotionBlurModule extends ModuleBase {
    private static MotionBlurModule instance;
    private final SliderSetting strength = new SliderSetting(this, "Strength")
        .min(0.1F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final BooleanSetting renderInF5 = new BooleanSetting(this, "Render in F5").defaultValue(true);
    private final BooleanSetting refreshRateScaling = new BooleanSetting(this, "Refresh Rate Scaling").defaultValue(true);
    private final BooleanSetting depthBlur = new BooleanSetting(this, "Depth Blur").defaultValue(true);
    private final ModeSetting algorithm = new ModeSetting(this, "Algorithm");
    private final ModeOption centered = new ModeOption(this.algorithm, "Centered");
    private final ModeOption backwards = new ModeOption(this.algorithm, "Backwards");
    private final SliderSetting maxSamples = new SliderSetting(this, "Max Samples")
        .min(4.0F)
        .max(96.0F)
        .step(4.0F)
        .defaultValue(32.0F);
    private static final int id_5298 = 614538058;
    private static final int id_1633 = 2086065115;

    public MotionBlurModule() {
        instance = this;
        this.id_1612(false);
    }

    @Override
    public void onDisable() {
        MotionBlurRenderer.getInstance().unload();
    }

    public BooleanSetting getRenderInF5() {
        return this.renderInF5;
    }

    public SliderSetting getMaxSamples() {
        return this.maxSamples;
    }

    public static MotionBlurModule getInstance() {
        return instance;
    }

    public SliderSetting getStrength() {
        return this.strength;
    }

    public BooleanSetting getRefreshRateScaling() {
        return this.refreshRateScaling;
    }

    public BooleanSetting getDepthBlur() {
        return this.depthBlur;
    }

    public ModeSetting getAlgorithm() {
        return this.algorithm;
    }

    public boolean id_5310() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.centered.id_5311(this.algorithm.getSelected());
        }
    }

    public int id_5314() {
        return this.id_5310() ? 1 : 0;
    }
}
