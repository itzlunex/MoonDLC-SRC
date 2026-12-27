package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Smooth Camera", category = ModuleCategory.RENDER, desc = "Makes your camera movement smoother")
public class SmoothCameraModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption defaultValue = new ModeOption(this.mode, "Default");
    private final ModeOption smooth = new ModeOption(this.mode, "Smooth");
    private final BooleanSetting enableFirstPov = new BooleanSetting(this, "Enable First POV").defaultValue(false);
    private final BooleanSetting resetOnPerspective = new BooleanSetting(this, "Reset On Perspective").defaultValue(true);
    private final SliderSetting horizontalFactor = new SliderSetting(this, "Horizontal Factor", this::id_2344)
        .min(0.0F)
        .max(1.0F)
        .step(0.01F)
        .defaultValue(0.9F);
    private final SliderSetting verticalFactor = new SliderSetting(this, "Vertical Factor", this::id_4305)
        .min(0.0F)
        .max(1.0F)
        .step(0.01F)
        .defaultValue(0.93F);
    private final SliderSetting smoothHorizontalSpeed = new SliderSetting(this, "Smooth Horizontal Speed", this::id_4298)
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.2F);
    private final SliderSetting smoothVerticalSpeed = new SliderSetting(this, "Smooth Vertical Speed", this::id_5261)
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(1.4F);
    private double x;
    private double y;
    private double z;
    private double id_1624;
    private boolean id_5265 = false;
    private long lastTime = 0L;
    private boolean id_5266;
    private boolean thirdPerson;
    private static SmoothCameraModule instance;
    private static final int id_5269 = 1815392170;
    private static final int id_2542 = 618599858;

    public SmoothCameraModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.reset();
        this.id_5266 = false;
    }

    public static SmoothCameraModule getInstance() {
        return instance;
    }

    private boolean id_2344() {
        return !this.defaultValue.isSelected();
    }

    public void updateThirdPerson(double x, double y, double z, boolean thirdPerson) {
        if (!this.isEnabled()) {
            this.snapTo(x, y, z);
            this.thirdPerson = thirdPerson;
            this.id_5266 = true;
        } else if (this.resetOnPerspective.isEnabled() && this.id_5266 && this.thirdPerson != thirdPerson) {
            this.snapTo(x, y, z);
            this.thirdPerson = thirdPerson;
        } else {
            this.thirdPerson = thirdPerson;
            this.id_5266 = true;
            if (!this.enableFirstPov.isEnabled() && !thirdPerson) {
                this.snapTo(x, y, z);
            } else if (!this.id_5265) {
                this.snapTo(x, y, z);
            } else {
                if (this.smooth.isSelected()) {
                    this.id_1491(x, y, z);
                } else {
                    this.id_0211(x, y, z);
                }
            }
        }
    }

    private boolean id_5261() {
        return !this.smooth.isSelected();
    }

    public double getY() {
        return this.y;
    }

    public double getX() {
        return this.x;
    }

    public double getZ() {
        return this.z;
    }

    private void snapTo(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.id_1624 = 0.0;
        this.id_5265 = true;
        this.lastTime = System.nanoTime();
    }

    private void id_0211(double x, double y, double z) {
        float horizontalFactor = this.horizontalFactor.getValue();
        float verticalFactor = this.verticalFactor.getValue();
        this.x = this.x * horizontalFactor + x * (1.0 - horizontalFactor);
        this.y = this.y * verticalFactor + y * (1.0 - verticalFactor);
        this.z = this.z * horizontalFactor + z * (1.0 - horizontalFactor);
    }

    private void id_1491(double x, double y, double z) {
        double var7 = this.id_5281();
        double var9 = Math.max(0.0, this.smoothHorizontalSpeed.getValue()) * var7;
        double var11 = Math.max(0.0, this.smoothVerticalSpeed.getValue()) * var7;
        double var13 = x - this.x;
        double var15 = z - this.z;
        double var17 = Math.sqrt(var13 * var13 + var15 * var15);
        if (!(var17 <= var9) && !(var17 < 1.0E-5)) {
            double var19 = var9 / var17;
            this.x += var13 * var19;
            this.z += var15 * var19;
        } else {
            this.x = x;
            this.z = z;
        }

        this.id_5282(y, var11, var7);
    }

    private void id_5282(double y, double var3, double var5) {
        if (!(var5 <= 0.0)) {
            double var7 = y - this.y;
            if (Math.abs(var7) > 6.0) {
                this.y = this.id_5283(this.y, y, var3 * 4.0);
                this.id_1624 = 0.0;
            } else {
                double smoothVerticalSpeed = Math.max(0.1, this.smoothVerticalSpeed.getValue());
                double var11 = Math.max(0.06, 0.42 / smoothVerticalSpeed);
                double var13 = 2.0 / var11;
                double var15 = var13 * var5;
                double var17 = 1.0 / (1.0 + var15 + 0.48 * var15 * var15 + 0.235 * var15 * var15 * var15);
                double var19 = this.y - y;
                double var21 = (this.id_1624 + var13 * var19) * var5;
                this.id_1624 = (this.id_1624 - var13 * var21) * var17;
                double y2 = y + (var19 + var21) * var17;
                if (y - this.y > 0.0 == y2 > y) {
                    y2 = y;
                    this.id_1624 = 0.0;
                }

                this.y = y2;
            }
        }
    }

    private double id_5283(double y, double y2, double var5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            double var7 = y2 - y;
            return Math.abs(var7) <= var5 ? y2 : y + Math.signum(var7) * var5;
        }
    }

    private double id_5281() {
        long now = System.nanoTime();
        if (this.lastTime == 0L) {
            this.lastTime = now;
            return 0.0;
        } else {
            double var3 = (now - this.lastTime) / 1.0E9;
            this.lastTime = now;
            return var3 <= 0.0 ? 0.0 : Math.min(var3, 0.05);
        }
    }

    private void reset() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.id_1624 = 0.0;
        this.id_5265 = false;
        this.lastTime = 0L;
    }

    private boolean id_4298() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.smooth.isSelected();
        }
    }

    private boolean id_4305() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.defaultValue.isSelected();
    }
}
