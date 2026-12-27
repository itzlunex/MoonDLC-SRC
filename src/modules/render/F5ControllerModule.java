package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "F5 Controller", category = ModuleCategory.RENDER, desc = "Smooth third-person camera")
public class F5ControllerModule extends ModuleBase {
    private static F5ControllerModule instance;
    private final ModeSetting animationType = new ModeSetting(this, "Animation Type");
    private final ModeOption smooth = new ModeOption(this.animationType, "Smooth").select();
    private final ModeOption bounce = new ModeOption(this.animationType, "Bounce");
    private final ModeOption elastic = new ModeOption(this.animationType, "Elastic");
    private final ModeOption easeOut = new ModeOption(this.animationType, "EaseOut");
    private final ModeOption easeInOut = new ModeOption(this.animationType, "EaseInOut");
    private final SliderSetting distanceSpeed = new SliderSetting(this, "Distance Speed")
        .min(0.01F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.1F);
    private final SliderSetting rotationSmoothness = new SliderSetting(this, "Rotation Smoothness")
        .min(0.01F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.15F);
    private final SliderSetting cameraDistance = new SliderSetting(this, "Camera Distance")
        .min(1.0F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(6.0F);
    private final BooleanSetting smoothRotation = new BooleanSetting(this, "Smooth Rotation").defaultValue(true);
    private final BooleanSetting smoothDistance = new BooleanSetting(this, "Smooth Distance").defaultValue(true);
    private final BooleanSetting crouchAnimation = new BooleanSetting(this, "Crouch Animation").defaultValue(true);
    private final SliderSetting crouchHeight = new SliderSetting(this, "Crouch Height", this::id_1426)
        .min(0.1F)
        .max(2.0F)
        .step(0.1F)
        .defaultValue(0.5F);
    private final BooleanSetting jumpAnimation = new BooleanSetting(this, "Jump Animation").defaultValue(true);
    private final SliderSetting jumpStrength = new SliderSetting(this, "Jump Strength", this::Cls_308)
        .min(0.5F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    private final SliderSetting animationSpeed = new SliderSetting(this, "Animation Speed")
        .min(0.01F)
        .max(0.3F)
        .step(0.01F)
        .defaultValue(0.1F);
    private float cameraDistance2;
    private float cameraDistance3;
    private float yaw;
    private float yaw2;
    private float pitch;
    private float pitch2;
    private float id_1435;
    private float id_1436;
    private boolean Cls_549;
    private boolean FireFlyModule = true;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_1439 = -332590225;
    private static final int id_1440 = 659829590;

    public F5ControllerModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.FireFlyModule = true;
        this.Cls_549 = false;
        if (mc.player != null) {
            if (mc.options != null) {
                if (!mc.options.getPerspective().isFirstPerson()) {
                    this.resetCamera();
                    this.Cls_549 = true;
                }
            }
        }
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.FireFlyModule = true;
        this.id_1435 = 0.0F;
        this.id_1436 = 0.0F;
    }

    public float id_1419(float tickDelta) {
        if (mc.player == null) {
            return 0.0F;
        } else {
            return this.smoothRotation.isEnabled()
                ? MathHelper.clamp(this.pitch2 + (this.pitch - this.pitch2) * tickDelta, -90.0F, 90.0F)
                : mc.player.getPitch(tickDelta);
        }
    }

    public static F5ControllerModule getInstance() {
        return instance;
    }

    private boolean Cls_308() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.jumpAnimation.isEnabled();
        }
    }

    public float id_1451(float moondlc$lastTickDelta) {
        return this.smoothDistance.isEnabled() ? this.cameraDistance3 + (this.cameraDistance2 - this.cameraDistance3) * moondlc$lastTickDelta : this.cameraDistance.getValue();
    }

    public boolean shouldControl(boolean thirdPerson) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.isEnabled() && thirdPerson && mc.player != null && mc.world != null;
    }

    public float id_1024(float tickDelta) {
        if (mc.player == null) {
            return 0.0F;
        } else {
            return this.smoothRotation.isEnabled() ? this.yaw2 + (this.yaw - this.yaw2) * tickDelta : mc.player.getYaw(tickDelta);
        }
    }

    public float id_1453(float var1) {
        if (!LauncherSession.isTampered()) {
            return this.id_1436 + (this.id_1435 - this.id_1436) * var1;
        }

        throw null;
    }

    private void id_1454() {
        if (mc.player != null) {
            if (this.FireFlyModule) {
                this.resetCamera();
            } else {
                this.yaw2 = this.yaw;
                this.pitch2 = this.pitch;
                this.cameraDistance3 = this.cameraDistance2;
                this.id_1436 = this.id_1435;
                float var1 = this.id_1455(this.rotationSmoothness.getValue());
                if (this.smoothRotation.isEnabled()) {
                    this.yaw = this.yaw + MathHelper.wrapDegrees(mc.player.getYaw() - this.yaw) * var1;
                    this.pitch = MathHelper.clamp(this.pitch + (mc.player.getPitch() - this.pitch) * var1, -90.0F, 90.0F);
                } else {
                    this.yaw = mc.player.getYaw();
                    this.pitch = mc.player.getPitch();
                }

                this.cameraDistance2 = this.smoothDistance.isEnabled() ? this.cameraDistance2 + (this.cameraDistance.getValue() - this.cameraDistance2) * this.id_1455(this.distanceSpeed.getValue()) : this.cameraDistance.getValue();
                float var2 = 0.0F;
                if (this.crouchAnimation.isEnabled() && mc.player.isSneaking()) {
                    var2 = -this.crouchHeight.getValue();
                }

                if (this.jumpAnimation.isEnabled() && !mc.player.isOnGround()) {
                    var2 += (float)(-mc.player.getVelocity().y * this.jumpStrength.getValue());
                }

                this.id_1435 = this.id_1435 + (var2 - this.id_1435) * this.animationSpeed.getValue();
            }
        }
    }

    private void resetCamera() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null) {
            this.yaw = this.yaw2 = mc.player.getYaw();
            this.pitch = this.pitch2 = mc.player.getPitch();
            this.cameraDistance2 = this.cameraDistance3 = this.cameraDistance.getValue();
            this.id_1435 = 0.0F;
            this.id_1436 = 0.0F;
            this.FireFlyModule = false;
            return;
        }
    }

    private float id_1455(float rotationSmoothness) {
        float rotationSmoothness2 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.animationType.getSelected() == this.bounce) {
            rotationSmoothness2 = Math.min(rotationSmoothness * 1.5F, 1.0F);
        } else if (this.animationType.getSelected() != this.elastic) {
            if (this.animationType.getSelected() != this.easeOut) {
                if (this.animationType.getSelected() != this.easeInOut) {
                    rotationSmoothness2 = rotationSmoothness;
                } else if (rotationSmoothness < 0.5F) {
                    rotationSmoothness2 = 2.0F * rotationSmoothness * rotationSmoothness;
                } else {
                    rotationSmoothness2 = 1.0F
                        - (float)Math.pow(-2.0F * rotationSmoothness + 2.0F, 2.0)
                            / 2.0F;
                }
            } else {
                rotationSmoothness2 = (float)(1.0 - Math.pow((double)(1.0F - rotationSmoothness), 2.0));
            }
        } else {
            rotationSmoothness2 = rotationSmoothness
                * (
                    1.0F
                        + (float)Math.sin(rotationSmoothness * 3.141592653589793)
                            * 0.1F
                );
        }

        return rotationSmoothness2;
    }

    private boolean id_1426() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.crouchAnimation.isEnabled();
        }
    }

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null && mc.world != null && mc.options != null) {
            boolean var2 = !mc.options.getPerspective().isFirstPerson();
            if (var2 && !this.Cls_549) {
                this.resetCamera();
            }

            if (!var2 && this.Cls_549) {
                this.FireFlyModule = true;
            }

            this.Cls_549 = var2;
            if (var2) {
                this.id_1454();
            }
        }
    }
}
