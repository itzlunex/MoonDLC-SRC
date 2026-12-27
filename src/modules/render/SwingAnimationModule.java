package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.item.ModelTransformationMode;

@ModuleInfo(name = "SwingAnimation", category = ModuleCategory.RENDER, desc = "Changes first-person item swing animations")
public class SwingAnimationModule extends ModuleBase {
    private static SwingAnimationModule instance;
    public final ModeSetting mode = new ModeSetting(this, "Mode");
    public final ModeOption mode1 = new ModeOption(this.mode, "Mode 1");
    public final ModeOption mode2 = new ModeOption(this.mode, "Mode 2");
    public final ModeOption mode3 = new ModeOption(this.mode, "Mode 3");
    public final ModeOption mode4 = new ModeOption(this.mode, "Mode 4");
    public final ModeOption mode5 = new ModeOption(this.mode, "Mode 5");
    public final ModeOption module1 = new ModeOption(this.mode, "Module 1");
    public final ModeOption module2 = new ModeOption(this.mode, "Module 2");
    public final ModeOption module3 = new ModeOption(this.mode, "Module 3");
    public final ModeOption module4 = new ModeOption(this.mode, "Module 4");
    public final ModeOption module5 = new ModeOption(this.mode, "Module 5");
    public final ModeOption module6 = new ModeOption(this.mode, "Module 6");
    public final ModeOption module7 = new ModeOption(this.mode, "Module 7");
    public final ModeOption module8 = new ModeOption(this.mode, "Module 8");
    public final ModeOption modeOption = new ModeOption(this.mode, "360");
    public final ModeOption slant = new ModeOption(this.mode, "Slant");
    public final ModeOption triangle = new ModeOption(this.mode, "Triangle");
    public final ModeOption shift = new ModeOption(this.mode, "Shift");
    public final ModeOption breakValue = new ModeOption(this.mode, "Break");
    public final ModeOption lunge = new ModeOption(this.mode, "Lunge");
    public final ModeOption spear = new ModeOption(this.mode, "Spear");
    public final ModeOption down = new ModeOption(this.mode, "Down");
    public final ModeOption jelly = new ModeOption(this.mode, "Jelly");
    public final ModeOption shake = new ModeOption(this.mode, "Shake");
    public final BooleanSetting onlyWithAura = new BooleanSetting(this, "Only with aura").defaultValue(false);
    public final SliderSetting legacyStrength = new SliderSetting(this, "Legacy Strength", this::id_10972)
        .min(20.0F)
        .max(75.0F)
        .step(0.1F)
        .defaultValue(20.0F);
    private final SliderSetting swingStrength = new SliderSetting(this, "Swing Strength")
        .min(1.0F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(8.0F);
    private final SliderSetting angle = new SliderSetting(this, "Angle", this::id_10975)
        .min(0.0F)
        .max(360.0F)
        .step(1.0F)
        .defaultValue(100.0F);
    private final SliderSetting turn = new SliderSetting(this, "Turn", this::id_10976)
        .min(-90.0F)
        .max(90.0F)
        .step(0.5F)
        .defaultValue(0.0F);
    private final SliderSetting downStrength = new SliderSetting(this, "Down Strength")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting distance = new SliderSetting(this, "Distance")
        .min(0.0F)
        .max(0.8F)
        .step(0.01F)
        .defaultValue(0.25F);
    private final BooleanSetting smoothMotion = new BooleanSetting(this, "Smooth Motion").defaultValue(true);
    private final SliderSetting smoothAmount = new SliderSetting(this, "Smooth Amount", this::id_10979)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.65F);
    private final SliderSetting motionCurve = new SliderSetting(this, "Motion Curve")
        .min(0.45F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final BooleanSetting customPosition = new BooleanSetting(this, "Custom Position").defaultValue(false);
    private final BooleanSetting offsetsOnlyWithAura = new BooleanSetting(this, "Offsets only with aura", this::id_10981).defaultValue(false);
    private final SliderSetting rightX = new SliderSetting(this, "Right X", this::id_9499)
        .min(-2.5F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting rightY = new SliderSetting(this, "Right Y", this::id_10982)
        .min(-2.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting rightZ = new SliderSetting(this, "Right Z", this::id_10983)
        .min(-2.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting leftX = new SliderSetting(this, "Left X", this::id_10984)
        .min(-2.5F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting leftY = new SliderSetting(this, "Left Y", this::id_4294)
        .min(-2.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting leftZ = new SliderSetting(this, "Left Z", this::id_8799)
        .min(-2.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final BooleanSetting item360 = new BooleanSetting(this, "Item 360").defaultValue(false);
    private final ModeSetting spinAxis = new ModeSetting(this, "Spin Axis", this::id_10986);
    private final ModeOption x = new ModeOption(this.spinAxis, "X");
    private final ModeOption y = new ModeOption(this.spinAxis, "Y");
    private final ModeOption z = new ModeOption(this.spinAxis, "Z");
    private final SliderSetting spinSpeed = new SliderSetting(this, "Spin Speed", this::id_7092)
        .min(0.2F)
        .max(12.0F)
        .step(0.1F)
        .defaultValue(3.6F);
    public final BooleanSetting slow = new BooleanSetting(this, "Slow").defaultValue(false);
    public final SliderSetting speed = new SliderSetting(this, "Speed", this::id_9750)
        .min(1.0F)
        .max(50.0F)
        .step(1.0F)
        .defaultValue(12.0F);
    private boolean id_8598 = true;
    private int id_0465 = 0;
    private int id_10989 = 0;
    private static final int id_9377 = 789934498;
    private static final int Cls_175 = 2095122996;

    public SwingAnimationModule() {
        instance = this;
    }

    private float id_6949(float value2) {
        return value2 < 0.5F
            ? 4.0F * value2 * value2 * value2
            : 1.0F
                - (float)Math.pow(
                        -2.0F * value2 + 2.0F, 3.0
                    )
                    / 2.0F;
    }

    private void applyArmOffset(MatrixStack matrices, Arm arm, float equipProgress) {
        int var4 = arm == Arm.RIGHT ? 1 : -1;
        matrices.translate(var4 * 0.56F, -0.52F + equipProgress * -0.6F, -0.72F);
    }

    private void drawArm(MatrixStack matrices, float tickDelta, Arm arm, ItemStack stack) {
        float var5 = mc.player.getItemUseTimeLeft() - tickDelta + 1.0F;
        float var6 = var5 / stack.getMaxUseTime(mc.player);
        if (var6 < 0.8F) {
            float y = MathHelper.abs(MathHelper.cos(var5 / 4.0F * 3.1415927F) * 0.1F);
            matrices.translate(0.0F, y, 0.0F);
        }

        float var9 = 1.0F - (float)Math.pow(var6, 27.0);
        int var8 = arm == Arm.RIGHT ? 1 : -1;
        matrices.translate(var9 * 0.6F * var8, var9 * -0.5F, var9 * 0.0F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var8 * var9 * 90.0F));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var9 * 10.0F));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var8 * var9 * 30.0F));
    }

    private boolean id_4725() {
        return this.mode.getSelected() == this.module2 || this.mode.getSelected() == this.module4;
    }

    private boolean id_8799() {
        return !this.customPosition.isEnabled();
    }

    public static SwingAnimationModule getInstance() {
        return instance;
    }

    public void renderItem(LivingEntity entity, ItemStack stack, ModelTransformationMode transformationMode, boolean leftHanded, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        if (!stack.isEmpty()) {
            mc.getItemRenderer()
                .renderItem(entity, stack, transformationMode, leftHanded, matrices, vertexConsumers, entity.getWorld(), light, OverlayTexture.DEFAULT_UV, entity.getId() + transformationMode.ordinal());
        }
    }

    private boolean id_9499() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.customPosition.isEnabled();
        }
    }

    private boolean id_4294() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.customPosition.isEnabled();
        }
    }

    private boolean id_7092() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.item360.isEnabled();
        }
    }

    private boolean id_10984() {
        return !this.customPosition.isEnabled();
    }

    private boolean id_10986() {
        return !this.item360.isEnabled();
    }

    private boolean id_9750() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.slow.isEnabled();
        }
    }

    private float id_10993(float value) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        float motionCurve = this.motionCurve.getValue();
        if (Math.abs(motionCurve - 1.0F) > 0.001F) {
            value2 = (float)Math.pow(value2, motionCurve);
        }

        if (!this.smoothMotion.isEnabled()) {
            return value2;
        }

        float var4 = this.id_6949(value2);
        float smoothAmount = MathHelper.clamp(this.smoothAmount.getValue(), 0.0F, 1.0F);
        return value2 + (var4 - value2) * smoothAmount;
    }

    public void drawHand(
        AbstractClientPlayerEntity entity, float tickDelta, float pitch, Hand hand, float value, ItemStack stack, float equipProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light
    ) {
        if (!entity.isUsingSpyglass()) {
            boolean var11 = hand == Hand.MAIN_HAND;
            Arm arm = var11 ? entity.getMainArm() : entity.getMainArm().getOpposite();
            matrices.push();
            if (stack.isOf(Items.CROSSBOW)) {
                this.drawHand(entity, tickDelta, hand, value, stack, equipProgress, matrices, vertexConsumers, light, arm, var11);
            } else {
                this.drawHand(entity, tickDelta, hand, value, stack, equipProgress, matrices, vertexConsumers, light, arm);
            }

            matrices.pop();
        }
    }

    private void drawArm(MatrixStack matrices, Arm arm, float value) {
        int var4 = arm == Arm.RIGHT ? 1 : -1;
        float var5 = MathHelper.sin(value * value * 3.1415927F);
        float var6 = MathHelper.sin(MathHelper.sqrt(value) * 3.1415927F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var4 * (45.0F + var5 * -20.0F)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var4 * var6 * -20.0F));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -80.0F));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var4 * -45.0F));
    }

    private void drawHand(
        AbstractClientPlayerEntity entity, float tickDelta, Hand hand, float value, ItemStack stack, float equipProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, Arm arm
    ) {
        boolean var11 = arm == Arm.RIGHT;
        this.drawArm(matrices, var11);
        this.drawArm(matrices, arm);
        if (entity.isUsingItem() && entity.getItemUseTimeLeft() > 0 && entity.getActiveHand() == hand) {
            this.drawArm(entity, tickDelta, arm, stack, equipProgress, matrices);
        } else if (entity.isUsingRiptide()) {
            this.applyArmOffset(matrices, arm, equipProgress);
            int var12 = var11 ? 1 : -1;
            matrices.translate(var12 * -0.4F, 0.8F, 0.3F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var12 * 65.0F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var12 * -85.0F));
        } else if (arm == mc.options.getMainArm().getValue() && this.shouldAnimate()) {
            this.drawArm(matrices, value, arm);
        } else {
            this.applySwingOffset(matrices, arm, value);
            this.applyArmOffset(matrices, arm, equipProgress);
            this.drawArm(matrices, arm, value);
        }

        this.applySpin(matrices);
        this.renderItem(entity, stack, var11 ? ModelTransformationMode.FIRST_PERSON_RIGHT_HAND : ModelTransformationMode.FIRST_PERSON_LEFT_HAND, !var11, matrices, vertexConsumers, light);
    }

    private void drawArm(MatrixStack matrices, Arm arm) {
        if (this.customPosition.isEnabled() && this.id_11004()) {
            if (arm == Arm.RIGHT) {
                matrices.translate(this.rightX.getValue(), this.rightY.getValue(), this.rightZ.getValue());
            } else {
                matrices.translate(-this.leftX.getValue(), this.leftY.getValue(), this.leftZ.getValue());
            }
        }
    }

    private void applySpin(MatrixStack matrices) {
        if (this.item360.isEnabled()) {
            float deg = (float)System.nanoTime() / 1.0E9F * this.spinSpeed.getValue() * 90.0F;
            if (this.spinAxis.getSelected() == this.y) {
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
            } else if (this.spinAxis.getSelected() == this.z) {
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(deg));
            } else {
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg));
            }
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void drawArm(AbstractClientPlayerEntity entity, float tickDelta, Arm arm, ItemStack stack, float equipProgress, MatrixStack matrices) {
        int var7 = arm == Arm.RIGHT ? 1 : -1;
        switch (stack.getUseAction().ordinal()) {
            case 1:
            case 2:
                this.applyArmOffset(matrices, arm, equipProgress);
                break;
            case 3:
            case 4:
                this.drawArm(matrices, tickDelta, arm, stack);
                this.applyArmOffset(matrices, arm, equipProgress);
                break;
            case 5:
                this.applyArmOffset(matrices, arm, equipProgress);
                matrices.translate(var7 * -0.2785682F, 0.18344387F, 0.15731531F);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-13.935F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 35.3F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -9.785F));
                float var8 = stack.getMaxUseTime(mc.player) - (mc.player.getItemUseTimeLeft() - tickDelta + 1.0F);
                float var9 = var8 / 20.0F;
                var9 = (var9 * var9 + var9 * 2.0F) / 3.0F;
                var9 = Math.min(var9, 1.0F);
                if (var9 > 0.1F) {
                    float var16 = MathHelper.sin((var8 - 0.1F) * 1.3F);
                    float var17 = var9 - 0.1F;
                    matrices.translate(0.0F, var16 * var17 * 0.004F, 0.0F);
                }

                matrices.translate(0.0F, 0.0F, var9 * 0.04F);
                matrices.scale(1.0F, 1.0F, 1.0F + var9 * 0.2F);
                matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(var7 * 45.0F));
                break;
            case 6:
                this.applyArmOffset(matrices, arm, equipProgress);
                matrices.translate(var7 * -0.5F, 0.7F, 0.1F);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-55.0F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 35.3F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -9.785F));
                float var10 = stack.getMaxUseTime(mc.player) - (mc.player.getItemUseTimeLeft() - tickDelta + 1.0F);
                float var11 = Math.min(var10 / 10.0F, 1.0F);
                if (var11 > 0.1F) {
                    float var12 = MathHelper.sin((var10 - 0.1F) * 1.3F);
                    float var13 = var11 - 0.1F;
                    matrices.translate(0.0F, var12 * var13 * 0.004F, 0.0F);
                }

                matrices.translate(0.0F, 0.0F, var11 * 0.2F);
                matrices.scale(1.0F, 1.0F, 1.0F + var11 * 0.2F);
                matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(var7 * 45.0F));
                break;
            case 7:
                this.drawArm(matrices, tickDelta, arm, stack, equipProgress);
                break;
            default:
                this.applyArmOffset(matrices, arm, equipProgress);
        }
    }

    public boolean shouldAnimate() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.onlyWithAura.isEnabled() || TargetUtil.getEntity() != null;
        }
    }

    private float id_11007(float value2, float value) {
        float var3 = 0.0F;

        if (!(value2 < 0.03F)) {
            if (this.id_8598) {
                if (value2 > 0.08F) {
                    this.id_10989 = this.id_0465;
                    this.id_0465 = (this.id_0465 + 1) % 3;
                    this.id_8598 = false;
                }
            }

            var3 = this.id_10989 * 120.0F
                + value * 120.0F;
        } else {
            this.id_8598 = true;
            var3 = this.id_0465 * 120.0F;
        }

        return var3;
    }

    private void drawArm(MatrixStack matrices, float value2, Arm arm) {
        float value = this.id_10993(value2);
        float var5 = MathHelper.sin(MathHelper.sqrt(value) * 3.1415927F);
        float var6 = (float)Math.sin(value * 3.141592653589793);
        float var7 = arm == Arm.LEFT ? -1.0F : 1.0F;
        float var8 = this.swingStrength.getValue() * 10.0F;
        if (this.mode.getSelected() == this.mode1) {
            this.applyArmOffset(matrices, arm, 0.0F);
            this.drawArm(matrices, arm, value);
        } else if (this.mode.getSelected() == this.mode2) {
            this.applyArmOffset(matrices, arm, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * -60.0F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * (110.0F + this.legacyStrength.getValue() * var5)));
        } else if (this.mode.getSelected() == this.mode3) {
            this.applyArmOffset(matrices, arm, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * (-30.0F * (1.0F - var5) - 30.0F + (this.legacyStrength.getValue() - 20.0F) * var5)));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * 110.0F));
        } else if (this.mode.getSelected() == this.mode4) {
            this.applyArmOffset(matrices, arm, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 90.0F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -30.0F));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F - this.legacyStrength.getValue() * var6 + 10.0F));
        } else if (this.mode.getSelected() == this.mode5) {
            this.applyArmOffset(matrices, arm, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(value * -360.0F));
        } else if (this.mode.getSelected() == this.module8) {
            this.applySwingOffset(matrices, arm, value);
            this.applyArmOffset(matrices, arm, 0.0F);
            this.drawArm(matrices, arm, value);
        } else {
            this.applyArmOffset(matrices, arm, 0.0F);
            if (this.downStrength.getValue() > 0.0F) {
                matrices.translate(0.0F, -this.downStrength.getValue() * 0.18F * var6, 0.0F);
            }

            if (this.mode.getSelected() == this.module1) {
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * (-45.0F + var5 * -20.0F)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * var5 * -20.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var5 * -80.0F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 45.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-var8 * var6));
            } else if (this.mode.getSelected() == this.module2) {
                matrices.translate(0.0F, 0.15F, -0.3F - this.distance.getValue());
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 90.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -60.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-this.angle.getValue() - var8 * var6));
            } else if (this.mode.getSelected() == this.module3) {
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(value * 3.1415927F - var8 * var6));
            } else if (this.mode.getSelected() == this.module4) {
                matrices.translate(0.0F, 0.15F, -0.3F - this.distance.getValue());
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 70.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -30.0F));
                matrices.scale(0.9F, 0.9F, 0.9F);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-this.angle.getValue() - var8 * var6));
            } else if (this.mode.getSelected() == this.module5) {
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 45.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -20.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * var6 * -20.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -80.0F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * -45.0F));
            } else if (this.mode.getSelected() == this.module6) {
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * (45.0F + var6 * -20.0F)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * var6 * -20.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -80.0F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * -45.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-var8 * var6));
            } else if (this.mode.getSelected() == this.module7) {
                matrices.translate(0.0F, 0.0F, this.swingStrength.getValue() * -0.1F * var6);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 75.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * (-37.5F * var6 - 60.0F)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-75.0F));
            } else if (this.mode.getSelected() == this.modeOption) {
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-360.0F * value));
            } else if (this.mode.getSelected() == this.slant) {
                matrices.translate(0.0F, 0.0F, -0.3F * var6 - this.distance.getValue() * var6);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-35.0F * var6));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * 35.0F * var6));
            } else if (this.mode.getSelected() == this.triangle) {
                float var9 = this.id_11007(value2, value);
                matrices.translate(0.0F, 0.02F * var6, -this.distance.getValue() * 0.35F * var6);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 45.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-var9));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * 10.0F * var6));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * -45.0F));
            } else if (this.mode.getSelected() == this.shift) {
                matrices.translate(var7 * 0.18F, 0.17F, -0.35F - this.distance.getValue());
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 90.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -60.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F - var8 * var6 + this.turn.getValue()));
            } else if (this.mode.getSelected() == this.breakValue) {
                matrices.translate(var7 * 0.18F, 0.17F, -0.35F - this.distance.getValue());
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 90.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * -30.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F - var8 * var6 + this.turn.getValue()));
            } else if (this.mode.getSelected() == this.lunge) {
                float var10 = this.swingStrength.getValue() * 10.0F;
                matrices.translate(var7 * (0.22F + 0.2F * var6), -0.04F + 0.1F * var6, -0.35F - this.distance.getValue() - 0.28F * var6);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * (45.0F - var6 * var10 * 0.35F)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * var6 * -var10 * 0.3F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -var10));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 30.0F));
            } else if (this.mode.getSelected() == this.spear) {
                matrices.translate(0.0F, 0.07F, -0.18F - this.distance.getValue() - var6 * 0.22F);
                matrices.scale(1.0F, 1.0F, 1.0F + var6 * this.swingStrength.getValue() * 0.03F);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 20.0F));
            } else if (this.mode.getSelected() == this.down) {
                matrices.translate(var7 * (-0.18F * var6), 0.05F + var6 * 0.18F, -0.22F - this.distance.getValue());
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 65.0F));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7 * 5.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-110.0F - 80.0F * var6));
            } else if (this.mode.getSelected() == this.jelly) {
                matrices.translate(0.0F, 0.04F, -0.2F - this.distance.getValue() - var6 * 0.2F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 35.0F));
                matrices.scale(1.0F, 1.0F, 1.0F + var6 * value * this.swingStrength.getValue() * 0.06F);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
            } else if (this.mode.getSelected() == this.shake) {
                float var11 = (float)Math.sin(value * 3.141592653589793 * 8.0) * this.swingStrength.getValue();
                matrices.translate(0.0F, 0.04F * var6, -0.2F - this.distance.getValue() * 0.5F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * (110.0F + var11)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-110.0F));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var7 * 75.0F));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(35.0F + var11));
            }
        }
    }

    private void drawArm(MatrixStack matrices, boolean var2) {
        ViewModelModule viewModelModule = ViewModelModule.getInstance();
        if (viewModelModule != null) {
            viewModelModule.drawArm(matrices, var2 ? Arm.RIGHT : Arm.LEFT);
        }
    }

    private void applySwingOffset(MatrixStack matrices, Arm arm, float value) {
        int var4 = arm == Arm.RIGHT ? 1 : -1;
        float var5 = -0.4F * MathHelper.sin(MathHelper.sqrt(value) * 3.1415927F);
        float y = 0.2F * MathHelper.sin(MathHelper.sqrt(value) * 6.2831855F);
        float z = -0.2F * MathHelper.sin(value * 3.1415927F);
        matrices.translate(var4 * var5, y, z);
    }

    private void drawHand(
        AbstractClientPlayerEntity entity,
        float tickDelta,
        Hand hand,
        float value2,
        ItemStack stack,
        float equipProgress,
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        int light,
        Arm arm,
        boolean var11
    ) {
        boolean charged = CrossbowItem.isCharged(stack);
        boolean var13 = arm == Arm.RIGHT;
        int var14 = var13 ? 1 : -1;
        this.drawArm(matrices, arm);
        if (entity.isUsingItem() && entity.getItemUseTimeLeft() > 0 && entity.getActiveHand() == hand) {
            this.applyArmOffset(matrices, arm, equipProgress);
            matrices.translate(var14 * -0.4785682F, -0.094387F, 0.05731531F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-11.935F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var14 * 65.3F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var14 * -9.785F));
            float var15 = stack.getMaxUseTime(mc.player) - (mc.player.getItemUseTimeLeft() - tickDelta + 1.0F);
            float value = var15 / CrossbowItem.getPullTime(stack, mc.player);
            value = MathHelper.clamp(value, 0.0F, 1.0F);
            if (value > 0.1F) {
                float var17 = MathHelper.sin((var15 - 0.1F) * 1.3F);
                float var18 = value - 0.1F;
                matrices.translate(0.0F, var17 * var18 * 0.004F, 0.0F);
            }

            matrices.translate(0.0F, 0.0F, value * 0.04F);
            matrices.scale(1.0F, 1.0F, 1.0F + value * 0.2F);
            matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(var14 * 45.0F));
        } else {
            this.applySwingOffset(matrices, arm, value2);
            this.applyArmOffset(matrices, arm, equipProgress);
            this.drawArm(matrices, arm, value2);
            if (charged && value2 < 0.001F && var11) {
                matrices.translate(var14 * -0.641864F, 0.0F, 0.0F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var14 * 10.0F));
            }
        }

        this.applySpin(matrices);
        this.renderItem(entity, stack, var13 ? ModelTransformationMode.FIRST_PERSON_RIGHT_HAND : ModelTransformationMode.FIRST_PERSON_LEFT_HAND, !var13, matrices, vertexConsumers, light);
    }

    private void drawArm(MatrixStack matrices, float tickDelta, Arm arm, ItemStack stack, float equipProgress) {
        this.applyArmOffset(matrices, arm, equipProgress);
        float var6 = mc.player.getItemUseTimeLeft() % 10;
        float var7 = var6 - tickDelta + 1.0F;
        float var8 = 1.0F - var7 / 10.0F;
        float deg = -15.0F + 75.0F * MathHelper.cos(var8 * 2.0F * 3.1415927F);
        if (arm != Arm.RIGHT) {
            matrices.translate(0.1, 0.83, 0.35);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-90.0F));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg));
            matrices.translate(-0.3, 0.22, 0.35);
        } else {
            matrices.translate(-0.25, 0.22, 0.35);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg));
        }
    }

    private boolean id_11004() {
        return !this.offsetsOnlyWithAura.isEnabled() || TargetUtil.getEntity() != null;
    }

    private boolean id_11010() {
        return this.mode.getSelected() == this.shift || this.mode.getSelected() == this.breakValue;
    }

    private boolean id_11011() {
        return this.mode.getSelected() == this.mode2 || this.mode.getSelected() == this.mode3 || this.mode.getSelected() == this.mode4;
    }

    private boolean id_10972() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.id_11011();
        }
    }

    private boolean id_10976() {
        return !this.id_11010();
    }

    private boolean id_10975() {
        return !this.id_4725();
    }

    private boolean id_10979() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.smoothMotion.isEnabled();
    }

    private boolean id_10982() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.customPosition.isEnabled();
        }
    }

    private boolean id_10983() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.customPosition.isEnabled();
        }
    }

    private boolean id_10981() {
        return !this.customPosition.isEnabled();
    }
}
