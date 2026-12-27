package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "ElytraBooster", category = ModuleCategory.MOVEMENT, desc = "Adjusts firework acceleration while gliding")
public final class ElytraBoosterModule extends ModuleBase {
    private static String[] SLIDER_NAMES = new String[0];
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption custom = new ModeOption(this.mode, "Custom").select();
    private final ModeOption lonyGrief = new ModeOption(this.mode, "LonyGrief");
    private final ModeOption bravoHVH = new ModeOption(this.mode, "BravoHVH");
    private final ModeOption reallyWorld = new ModeOption(this.mode, "ReallyWorld");
    private final ModeOption slimeWorld = new ModeOption(this.mode, "SlimeWorld");
    private final SliderSetting[] sliders;
    private final SliderSetting[] sliders2;
    private static final int id_6180 = -2039649667;
    private static final int id_1962 = 654416570;

    public ElytraBoosterModule() {
        this.sliders = new SliderSetting[SLIDER_NAMES.length];
        this.sliders2 = new SliderSetting[SLIDER_NAMES.length];

        for (int i = 0; i < SLIDER_NAMES.length; i++) {
            String text = SLIDER_NAMES[i];
            this.sliders[i] = this.computeSlider("Yaw " + text);
            this.sliders2[i] = this.computeSlider("Pitch " + text);
        }
    }

    private Vec2f computeVec2f(float degrees, float degrees2) {
        int sliderIndex = 0;
        int sliderIndex2 = 0;
        float x = 0.0F;
        float y = 0.0F;
        Vec2f vec2f = null;

        sliderIndex = getSliderIndex(degrees);
        sliderIndex2 = getSliderIndex(degrees2);
        x = this.sliders[sliderIndex].getValue();
        y = this.sliders2[sliderIndex2].getValue();
        if (y > x) {
            x = y;
        }

        vec2f = new Vec2f(x, y);
        return vec2f;
    }

    private SliderSetting computeSlider(String text) {
        return new SliderSetting(this, text, this::id_6189)
            .min(1.5F)
            .max(2.5F)
            .step(0.01F)
            .defaultValue(1.5F);
    }

    private boolean id_6189() {
        return !this.custom.isSelected();
    }

    private static float id_2848(float degrees, float value) {
        float angleFromAxis = 0.0F;
        float value2 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        angleFromAxis = getAngleFromAxis(degrees);
        value2 = Math.abs(
            MathHelper.clamp(
                value, -90.0F, 90.0F
            )
        );
        if (!(value2 >= 70.0F)) {
            var4 = 1.61F
                + 0.74F * (float)Math.sin(Math.toRadians(angleFromAxis * 2.0F));
            var5 = 1.61F
                + 0.63F
                    * (float)Math.sin(Math.toRadians(Math.min(value2, 90.0F) * 2.0F));
            var6 = Math.max(1.61F, Math.max(var4, var5));
        } else {
            var6 = 1.615F;
        }

        return var6;
    }

    private static Vec2f computeVec2f(float degrees, float value, float var2) {
        float var3 = id_6202(degrees);
        float var4 = 1.0F - var3 / 45.0F;
        float var5 = id_6205(value);
        float var6 = Math.min(var2 * 0.7F, 1.67F);
        float x = var6 + (var2 - var6) * var4 * var5;
        return new Vec2f(x, x);
    }

    private static int getSliderIndex(float degrees) {
        float angleFromAxis = getAngleFromAxis(degrees);
        return Math.min((int)(angleFromAxis / 5.0F), SLIDER_NAMES.length - 1);
    }

    private static float getAngleFromAxis(float degrees) {
        float value = 0.0F;
        float value2 = 0.0F;

        value = Math.abs(MathHelper.wrapDegrees(degrees));
        if (value > 90.0F) {
            value = 180.0F - value;
        }

        if (value > 45.0F) {
            value = 90.0F - value;
        }

        value2 = MathHelper.clamp(value, 0.0F, 45.0F);
        return value2;
    }

    private static float id_6202(float degrees) {
        float degrees2 = Math.abs(MathHelper.wrapDegrees(degrees));
        float var2 = Math.abs(degrees2 - 45.0F);
        var2 = Math.min(var2, Math.abs(degrees2 - 135.0F));
        return Math.min(45.0F, var2);
    }

    private static float id_6205(float value) {
        float value2 = 0.0F;
        float var2 = 0.0F;

        value2 = Math.abs(MathHelper.clamp(value, -90.0F, 90.0F));
        if (value2 <= 5.0F) {
            var2 = 1.0F;
        } else if (value2 <= 15.0F) {
            var2 = 0.95F;
        } else if (!(value2 <= 25.0F)) {
            if (value2 <= 35.0F) {
                var2 = 0.75F;
            } else if (value2 <= 45.0F) {
                var2 = 0.65F;
            } else if (!(value2 <= 55.0F)) {
                if (!(value2 <= 65.0F)) {
                    if (value2 <= 75.0F) {
                        var2 = 0.35F;
                    } else {
                        var2 = 0.25F;
                    }
                } else {
                    var2 = 0.45F;
                }
            } else {
                var2 = 0.55F;
            }
        } else {
            var2 = 0.85F;
        }

        return var2;
    }

    public Vec2f computeVec2f(LivingEntity entity) {
        float x = 0.0F;
        Vec2f vec2f = null;

        if (entity != null) {
            if (!this.mode.isSelected(this.custom)) {
                if (this.mode.isSelected(this.lonyGrief)) {
                    x = id_2848(entity.getYaw(), entity.getPitch());
                    vec2f = new Vec2f(x, x);
                } else if (!this.mode.isSelected(this.bravoHVH)) {
                    if (!this.mode.isSelected(this.reallyWorld)) {
                        if (this.mode.isSelected(this.slimeWorld)) {
                            vec2f = computeVec2f(entity.getYaw(), entity.getPitch(), 2.1F);
                        } else {
                            vec2f = new Vec2f(
                                1.5F, 1.5F
                            );
                        }
                    } else {
                        vec2f = computeVec2f(entity.getYaw(), entity.getPitch(), 1.66F);
                    }
                } else {
                    vec2f = computeVec2f(entity.getYaw(), entity.getPitch(), 1.95F);
                }
            } else {
                vec2f = this.computeVec2f(entity.getYaw(), entity.getPitch());
            }
        } else {
            vec2f = new Vec2f(1.5F, 1.5F);
        }

        return vec2f;
    }
}
