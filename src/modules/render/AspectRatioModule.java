package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Aspect Ratio", category = ModuleCategory.RENDER, desc = "Allows changing screen aspect ratio")
public class AspectRatioModule extends ModuleBase {
    private static AspectRatioModule instance;
    public final ModeSetting mode = new ModeSetting(this, "Mode");
    public final ModeSetting mode2 = this.mode;
    private final ModeOption modeOption = new ModeOption(this.mode, "16:9");
    private final ModeOption modeOption2 = new ModeOption(this.mode, "4:3");
    private final ModeOption modeOption3 = new ModeOption(this.mode, "1:1");
    private final ModeOption modeOption4 = new ModeOption(this.mode, "16:10");
    private final ModeOption custom = new ModeOption(this.mode, "Custom");
    public final SliderSetting aspectRatio = new SliderSetting(this, "AspectRatio", this::id_2971)
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.8F);
    private static final int id_2972 = 2074016275;
    private static final int id_2973 = -803750217;

    public AspectRatioModule() {
        instance = this;
    }

    public static AspectRatioModule getInstance() {
        return instance;
    }

    private boolean id_2971() {
        return !this.custom.isSelected();
    }

    public float getAspectRatio() {
        float aspectRatio = 0.0F;

        if (!this.isEnabled()) {
            aspectRatio = (float)mc.getWindow().getFramebufferWidth() / mc.getWindow().getFramebufferHeight();
        } else if (!this.custom.isSelected()) {
            if (this.modeOption2.isSelected()) {
                aspectRatio = 1.3333334F;
            } else if (this.modeOption3.isSelected()) {
                aspectRatio = 1.0F;
            } else if (this.modeOption4.isSelected()) {
                aspectRatio = 1.6F;
            } else {
                aspectRatio = 1.7777778F;
            }
        } else {
            aspectRatio = this.aspectRatio.getValue();
        }

        return aspectRatio;
    }
}
