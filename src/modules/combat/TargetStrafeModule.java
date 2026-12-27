package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "TargetStrafe", category = ModuleCategory.COMBAT, desc = "Strafes around your Aura combat target")
public class TargetStrafeModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption matrix = new ModeOption(this.mode, "Matrix");
    private final ModeOption grim = new ModeOption(this.mode, "Grim");
    private final ModeSetting grimPoint = new ModeSetting(this, "Grim Point", this::id_7836);
    private final ModeOption cube = new ModeOption(this.grimPoint, "Cube");
    private final ModeOption center = new ModeOption(this.grimPoint, "Center");
    private final ModeOption circle = new ModeOption(this.grimPoint, "Circle");
    private final ModeSetting matrixPoint = new ModeSetting(this, "Matrix Point", this::Cls_218);
    private final ModeOption circleOption = new ModeOption(this.matrixPoint, "Circle");
    private final ModeOption cubeOption = new ModeOption(this.matrixPoint, "Cube");
    private final ModeSetting direction = new ModeSetting(this, "Direction");
    private final ModeOption clockwise = new ModeOption(this.direction, "Clockwise");
    private final ModeOption counterclockwise = new ModeOption(this.direction, "Counterclockwise");
    private final ModeOption random = new ModeOption(this.direction, "Random");
    private final BooleanSetting autoJump = new BooleanSetting(this, "Auto Jump").defaultValue(true);
    private final BooleanSetting onlyKeyPressed = new BooleanSetting(this, "Only Key Pressed").defaultValue(false);
    private final BooleanSetting inFrontOfTarget = new BooleanSetting(this, "In Front Of Target").defaultValue(false);
    private final SliderSetting grimRadius = new SliderSetting(this, "Grim Radius", this::id_4486)
        .min(0.1F)
        .max(1.5F)
        .step(0.01F)
        .defaultValue(0.87F);
    private final SliderSetting matrixRadius = new SliderSetting(this, "Matrix Radius", this::id_6474)
        .min(0.1F)
        .max(7.0F)
        .step(0.01F)
        .defaultValue(2.5F);
    private final SliderSetting matrixSpeed = new SliderSetting(this, "Matrix Speed", this::id_7847)
        .min(0.1F)
        .max(1.0F)
        .step(0.01F)
        .defaultValue(0.3F);
    private int id_0746 = 0;
    private final EventListener<MoveFixEvent> moveFixListener = this::onMoveFix;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_4660 = -134783599;
    private static final int id_7849 = -825708889;

    @Override
    public void onEnable() {
        this.id_0746 = 0;
    }

    private LivingEntity getEntity() {
        return TargetUtil.getEntity();
    }

    private Vec3d[] computePositions(Vec3d pos2, Vec3d pos, double matrixRadius) {
        return new Vec3d[]{
            new Vec3d(pos2.x - matrixRadius, pos.y, pos2.z - matrixRadius),
            new Vec3d(pos2.x - matrixRadius, pos.y, pos2.z + matrixRadius),
            new Vec3d(pos2.x + matrixRadius, pos.y, pos2.z + matrixRadius),
            new Vec3d(pos2.x + matrixRadius, pos.y, pos2.z - matrixRadius)
        };
    }

    private int getDirection() {
        if (this.counterclockwise.isSelected()) {
            return -1;
        } else if (this.random.isSelected()) {
            return System.currentTimeMillis() / 3000L % 2L == 0L ? 1 : -1;
        } else {
            return 1;
        }
    }

    private boolean id_7836() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.grim.isSelected();
        }
    }

    private boolean Cls_218() {
        return !this.matrix.isSelected();
    }

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            if (this.matrix.isSelected()) {
                LivingEntity entity = this.getEntity();
                if (entity != null
                    && entity.isAlive()
                    && !(mc.player.distanceTo(entity) > 6.0)) {
                    if (!this.onlyKeyPressed.isEnabled() || this.isPressed()) {
                        if (this.autoJump.isEnabled() && mc.player.isOnGround()) {
                            mc.player.jump();
                        }

                        Vec3d pos = mc.player.getPos();
                        Vec3d pos2 = entity.getPos();
                        double matrixRadius = this.matrixRadius.getValue();
                        int direction = this.getDirection();
                        double matrixSpeed = this.matrixSpeed.getValue();
                        if (this.inFrontOfTarget.isEnabled()) {
                            float yaw = entity.getYaw();
                            double var23 = pos2.x - Math.sin(Math.toRadians(yaw)) * matrixRadius * direction;
                            double var25 = pos2.z + Math.cos(Math.toRadians(yaw)) * matrixRadius * direction;
                            float var15 = (float)Math.toDegrees(Math.atan2(var25 - pos.z, var23 - pos.x))
                                - 90.0F;
                            mc.player
                                .setVelocity(
                                    -Math.sin(Math.toRadians(var15)) * matrixSpeed, mc.player.getVelocity().y, Math.cos(Math.toRadians(var15)) * matrixSpeed
                                );
                        } else {
                            if (this.cubeOption.isSelected()) {
                                Vec3d[] positions = this.computePositions(pos2, pos, matrixRadius);
                                if (pos.distanceTo(positions[this.id_0746]) < 0.5) {
                                    this.id_0746 = (this.id_0746 + direction + positions.length) % positions.length;
                                }

                                Vec3d position = positions[this.id_0746];
                                Vec3d position2 = position.subtract(pos).normalize();
                                float var13 = (float)Math.toDegrees(Math.atan2(position2.z, position2.x))
                                    - 90.0F;
                                mc.player
                                    .setVelocity(
                                        -Math.sin(Math.toRadians(var13)) * matrixSpeed,
                                        mc.player.getVelocity().y,
                                        Math.cos(Math.toRadians(var13)) * matrixSpeed
                                    );
                            } else {
                                double var20 = Math.atan2(pos.z - pos2.z, pos.x - pos2.x);
                                var20 += direction * matrixSpeed / Math.max(pos.distanceTo(pos2), matrixRadius);
                                double var24 = pos2.x + matrixRadius * Math.cos(var20);
                                double var14 = pos2.z + matrixRadius * Math.sin(var20);
                                float var16 = (float)Math.toDegrees(Math.atan2(var14 - pos.z, var24 - pos.x))
                                    - 90.0F;
                                mc.player
                                    .setVelocity(
                                        -Math.sin(Math.toRadians(var16)) * matrixSpeed,
                                        mc.player.getVelocity().y,
                                        Math.cos(Math.toRadians(var16)) * matrixSpeed
                                    );
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean isPressed() {
        int var6 = !mc.options.forwardKey.isPressed()
                && !mc.options.backKey.isPressed()
                && !mc.options.leftKey.isPressed()
                && !mc.options.rightKey.isPressed()
            ? 0
            : 1;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 25163;
        }

        return var6 != 0;
    }

    private boolean id_7847() {
        return !this.matrix.isSelected();
    }

    private void onMoveFix(MoveFixEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            if (this.grim.isSelected()) {
                LivingEntity entity = this.getEntity();
                if (entity != null
                    && entity.isAlive()
                    && !(mc.player.distanceTo(entity) > 6.0)) {
                    if (!this.onlyKeyPressed.isEnabled() || this.isPressed()) {
                        Vec3d pos = mc.player.getPos();
                        Vec3d pos2 = entity.getPos();
                        double grimRadius = this.grimRadius.getValue();
                        int direction = this.getDirection();
                        Vec3d position;
                        if (this.inFrontOfTarget.isEnabled()) {
                            float yaw = entity.getYaw();
                            if (this.center.isSelected()) {
                                position = pos2.add(-Math.sin(Math.toRadians(yaw)) * grimRadius * direction, 0.0, Math.cos(Math.toRadians(yaw)) * grimRadius * direction);
                            } else {
                                double var10 = Math.cos(System.currentTimeMillis() / 500.0)
                                    * grimRadius
                                    * direction;
                                position = pos2.add(
                                    -Math.sin(Math.toRadians(yaw)) * grimRadius + Math.cos(Math.toRadians(yaw)) * var10,
                                    0.0,
                                    Math.cos(Math.toRadians(yaw)) * grimRadius + Math.sin(Math.toRadians(yaw)) * var10
                                );
                            }
                        } else if (this.cube.isSelected()) {
                            Vec3d[] positions = this.computePositions(pos2, pos, grimRadius);
                            if (pos.distanceTo(positions[this.id_0746]) < 0.5) {
                                this.id_0746 = (this.id_0746 + direction + positions.length) % positions.length;
                            }

                            position = positions[this.id_0746];
                        } else if (this.circle.isSelected()) {
                            double var18 = System.currentTimeMillis() % 3600L
                                / 3600.0
                                * 4.0
                                * 3.141592653589793;
                            double var11 = direction > 0 ? var18 : 6.283185307179586 - var18;
                            position = new Vec3d(pos2.x + Math.cos(var11) * grimRadius, pos.y, pos2.z + Math.sin(var11) * grimRadius);
                        } else {
                            position = new Vec3d(pos2.x, pos.y, pos2.z);
                        }

                        Vec3d position2 = position.subtract(pos).normalize();
                        float var20 = (float)Math.toDegrees(Math.atan2(position2.z, position2.x)) - 90.0F;
                        float var21 = MathHelper.wrapDegrees(var20 - mc.player.getYaw());
                        float forward = 0.0F;
                        float strafe = 0.0F;
                        if (var21 >= -22.5F && var21 < 22.5F) {
                            forward = 1.0F;
                        } else if (var21 >= 22.5F && var21 < 67.5F) {
                            forward = 1.0F;
                            strafe = -1.0F;
                        } else if (var21 >= 67.5F
                            && var21 < 112.5F) {
                            strafe = -1.0F;
                        } else if (var21 >= 112.5F
                            && var21 < 157.5F) {
                            forward = -1.0F;
                            strafe = -1.0F;
                        } else if (var21 >= -67.5F && var21 < -22.5F) {
                            forward = 1.0F;
                            strafe = 1.0F;
                        } else if (var21 >= -112.5F && var21 < -67.5F) {
                            strafe = 1.0F;
                        } else if (var21 >= -157.5F
                            && var21 < -112.5F) {
                            forward = -1.0F;
                            strafe = 1.0F;
                        } else {
                            forward = -1.0F;
                        }

                        event.setForward(forward);
                        event.setStrafe(strafe);
                        if (this.autoJump.isEnabled() && mc.player.isOnGround()) {
                            event.setJump(true);
                        }
                    }
                }
            }
        }
    }

    private boolean id_6474() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.matrix.isSelected();
        }
    }

    private boolean id_4486() {
        int var4 = !this.grim.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 9151;
        }

        return var4 != 0;
    }
}
